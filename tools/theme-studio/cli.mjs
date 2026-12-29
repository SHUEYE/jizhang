#!/usr/bin/env node
/** Dependency-free authoring CLI. Node.js 18+. Theme files never execute code. */
import fs from 'node:fs';
import path from 'node:path';
import vm from 'node:vm';
import {fileURLToPath} from 'node:url';
const root=path.dirname(fileURLToPath(import.meta.url));
const context=vm.createContext({window:{LEDGER_NATIVE_PROFILE:JSON.parse(fs.readFileSync(path.join(root,'native-profile.json'),'utf8'))}});
context.window.LEDGER_MODULE_SPEC=JSON.parse(fs.readFileSync(path.join(root,'module-spec.json'),'utf8'));vm.runInContext(fs.readFileSync(path.join(root,'src/module-core.js'),'utf8'),context);vm.runInContext(fs.readFileSync(path.join(root,'src/core.js'),'utf8'),context);
const C=context.window.ThemeCore;
const args=process.argv.slice(2),cmd=args.shift();
function option(name,fallback){const i=args.indexOf('--'+name);return i>=0?args[i+1]:fallback}
function read(file){if(!file)throw Error('请指定文件');const buf=fs.readFileSync(file);if(buf.length>524288)throw Error('文件超过 512 KB');return JSON.parse(buf.toString('utf8'))}
function write(file,obj){if(!file)throw Error('请指定 --out 路径');fs.mkdirSync(path.dirname(path.resolve(file)),{recursive:true});fs.writeFileSync(file,JSON.stringify(obj,null,2)+'\n');console.log('已生成：'+file)}
function check(x){const errors=C.validateDocument(x);if(errors.length)return errors;if(x.format==='ledger-component')return errors;const t=x.format==='ledger-theme-project'?x.theme:x;return [...C.designChecks(t),...(option('target','android')==='android'?C.validateNative(t):[])]}

try{
 switch(cmd){
 case 'validate':{const x=read(args[0]),errors=check(x);if(errors.length)throw Error(errors.join('\n'));console.log('PASS：格式、组件组合与基础对比度检查通过。');console.log('仍需人工设计验收及应用接入验收，见 docs/主题设计标准.md');break}
 case 'init':{const themes=JSON.parse(fs.readFileSync(path.join(root,'presets.json'),'utf8'));const i={plain:0,grid:1,rail:2}[option('preset','plain')];if(i===undefined)throw Error('--preset 使用 plain/grid/rail');const t=themes[i];t.meta.name=option('name','我的主题');t.meta.id=option('id','user.my-theme');t.meta.author=option('author','主题作者');if(option('target','android')==='android'){t.compatibility.applicationImport='supported';t.compatibility.nativeProfile='android-native-0.2'}else{t.compatibility.applicationImport='pending';delete t.compatibility.nativeProfile}const errors=check(t);if(errors.length)throw Error(errors.join('\n'));write(option('out'),t);break}
 case 'build':{const x=read(args[0]),errors=check(x);if(errors.length)throw Error(errors.join('\n'));const t=x.format==='ledger-theme-project'?x.theme:x;if(t.format!=='ledger-theme')throw Error('build 需要主题或主题工程');if(option('target','android')==='android'){t.compatibility.applicationImport='supported';t.compatibility.nativeProfile='android-native-0.2'}else{t.compatibility.applicationImport='pending';delete t.compatibility.nativeProfile}write(option('out'),t);break}
 case 'component':{const c=C.component(option('id','my-component'),option('name','我的统计组件'),option('type','table'),option('metric','expense'),option('dimension','category'),option('range','month'));
  if(c.type==='heatmap'){c.binding.dimension='day';c.binding.range='month';c.display.sort='nameAsc';c.display.limit=31}if(['net','average'].includes(c.binding.metric))c.display.columns=c.display.columns.filter(k=>k!=='share');const x={format:'ledger-component',schemaVersion:'0.1.0',meta:{author:option('author','主题作者'),license:option('license','MIT')},component:c};const errors=check(x);if(errors.length)throw Error(errors.join('\n'));write(option('out'),x);break}
 default:console.log(`记账主题工坊 CLI · 0.3

node cli.mjs init --preset plain --name "我的主题" --id user.my-theme --out my-theme.json
node cli.mjs validate my-theme.json
node cli.mjs build my-theme.json --out 我的主题.jztheme
node cli.mjs component --type bar --metric expense --dimension month --range year --out 年支出.jzcomponent

图表类型：table/rank/line/bar/donut/heatmap/kpi
指标：expense/income/net/count/average
分组：day/week/month/category/account/tag/merchant/book
主题为声明式 JSON；复杂界面扩展请阅读 docs/代码创作与扩展.md。`);
 }
}catch(error){console.error('FAIL：'+error.message);process.exitCode=1}
