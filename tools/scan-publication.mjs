import fs from 'node:fs';
import path from 'node:path';
import { pathToFileURL } from 'node:url';

const ignored = new Set(['.git','.gradle','.kotlin','build','node_modules']);
const textExtensions = new Set(['.java','.xml','.gradle','.properties','.pro','.html','.json','.js','.mjs','.css','.py','.md','.txt','.yml','.yaml']);
const rules = [
  ['PRIVATE_KEY', /-----BEGIN (?:RSA |EC |OPENSSH )?PRIVATE KEY-----/g],
  ['API_SECRET', /\bsk-[A-Za-z0-9_-]{20,}\b/g],
  ['EMBEDDED_KEY_CANDIDATE', /\bMII[A-Za-z0-9+/=]{600,}/g],
  ['SIGNING_PASSWORD_LITERAL', /\b(?:storePassword|keyPassword)\s+["'][^"'\r\n]+["']/g],
  ['PERSONAL_WINDOWS_PATH', /[A-Za-z]:\\(?:Users|微信)\\[^\r\n"']+/g],
];

export function scan(root) {
  const findings=[];
  function visit(dir) {
    for (const item of fs.readdirSync(dir,{withFileTypes:true})) {
      const full=path.join(dir,item.name),relative=path.relative(root,full).replaceAll('\\','/');
      if(item.isDirectory()) { if(!ignored.has(item.name))visit(full);continue; }
      if(/\.(?:jks|keystore|p12|pfx|apk|aab|apks|log)$/i.test(item.name) || ['local.properties','private.properties','.env'].includes(item.name) || (/^\.env\./.test(item.name)&&item.name!=='.env.example')) {
        findings.push({rule:'LOCAL_ONLY_FILE',path:relative,line:0});
      }
      if(item.name==='private.properties.example') {
        fs.readFileSync(full,'utf8').split(/\r?\n/).forEach((line,i)=>{
          const m=line.match(/^([^#=]+)=(.*)$/);
          if(m && m[2].trim() && !['legacy.service.baseUrl','wechat.scheme'].includes(m[1]))findings.push({rule:'NONEMPTY_PRIVATE_EXAMPLE',path:relative,line:i+1});
        });
      }
      if(!textExtensions.has(path.extname(full))||fs.statSync(full).size>5_000_000)continue;
      const text=fs.readFileSync(full,'utf8');
      for(const [rule,pattern] of rules){
        pattern.lastIndex=0;
        for(const match of text.matchAll(pattern))findings.push({rule,path:relative,line:text.slice(0,match.index).split('\n').length});
      }
    }
  }
  visit(path.resolve(root));return findings;
}

if(process.argv[1] && import.meta.url===pathToFileURL(path.resolve(process.argv[1])).href){
  const root=path.resolve(process.argv[2]||'.');
  const findings=scan(root);
  // Report locations only, never candidate credential values.
  console.log(JSON.stringify({status:findings.length?'FAIL':'PASS',findings},null,2));
  process.exitCode=findings.length?1:0;
}
