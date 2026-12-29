const {spawnSync}=require('node:child_process'),fs=require('node:fs'),path=require('node:path'),assert=require('node:assert/strict');
const root=path.resolve(__dirname,'..'),out=path.join(__dirname,'results'),checks=[];
fs.mkdirSync(out,{recursive:true});
function run(args,expected=0){const r=spawnSync(process.execPath,[path.join(root,'cli.mjs'),...args],{encoding:'utf8'});assert.equal(r.status,expected,r.stderr);return r}
const source=path.join(out,'cli-source.json'),theme=path.join(out,'cli-theme.jztheme'),component=path.join(out,'cli-chart.jzcomponent');
run(['init','--preset','rail','--name','代码模板','--id','user.cli-test','--out',source]);checks.push('从规范示例初始化代码模板');
run(['validate',source]);run(['build',source,'--out',theme]);assert.deepEqual(JSON.parse(fs.readFileSync(source)),JSON.parse(fs.readFileSync(theme)));checks.push('主题检查与构建往返一致');
run(['component','--type','bar','--metric','expense','--dimension','month','--range','year','--out',component]);run(['validate',component]);checks.push('生成并检查独立组件');
const bad=JSON.parse(fs.readFileSync(source));bad.pages.statistics.components[0].id=bad.pages.statistics.components[1].id;const badFile=path.join(out,'cli-invalid.json');fs.writeFileSync(badFile,JSON.stringify(bad));run(['validate',badFile],1);checks.push('拒绝重复组件ID');
bad.pages.statistics.components[0].id='fixed';bad.tokens.colors.light.text=bad.tokens.colors.light.background;fs.writeFileSync(badFile,JSON.stringify(bad));run(['validate',badFile],1);checks.push('拒绝低对比度发布');
run(['component','--type','donut','--metric','net','--out',path.join(out,'should-not-exist.jzcomponent')],1);assert.equal(fs.existsSync(path.join(out,'should-not-exist.jzcomponent')),false);checks.push('拒绝无效图表与指标组合');
fs.writeFileSync(path.join(out,'命令行验收.json'),JSON.stringify({passed:checks.length,checks,result:'PASS'},null,2));console.log('PASS',checks.length,'CLI checks');
