/* Theme Studio 0.1 — declarative data only. No theme scripts or remote assets. */
(function (g) {
  'use strict';
  const TYPES = {table:'数据表',rank:'排行榜',line:'折线图',bar:'柱状图',donut:'环形图',heatmap:'日历热力图',kpi:'指标卡'};
  const METRICS = {expense:'支出金额',income:'收入金额',net:'收支结余',count:'记账笔数',average:'均笔支出'};
  const DIMS = {day:'日期',week:'周',month:'月份',category:'分类',account:'账户',tag:'标签',merchant:'商家',book:'账本'};
  const COLS = {name:'分组',amount:'数值',share:'占比',count:'笔数',average:'均笔',change:'环比'};
  const PAGES = {home:'首页',bills:'账单',accounts:'账户',statistics:'统计',entry:'记账'};
  const ICONS = ['home','bills','accounts','statistics','add','menu','search','more','left','right','down','food','transit','shopping','book','close'];
  const COLORS = ['background','surface','soft','text','muted','accent','line','income','expense'];
  const LAYOUTS = ['overview','receipt','columns','tabbed','ruled','strip'];
  const clone = x => JSON.parse(JSON.stringify(x));
  function component(id, title, type='table', metric='expense', dimension='category', range='month') {
    return {id,title,type,binding:{metric,dimension,range,book:'all',account:'all',category:'all',tag:'all'},
      display:{columns:['name','amount','share','count'],sort:'amountDesc',limit:6,density:'compact',divider:'line',striped:false,showHeader:true,showTotal:true,decimals:2},
      interaction:{drilldown:true}};
  }
  function validateTheme(t) {
    const errors=[];
    function err(p,m){errors.push(p+'：'+m)}
    function obj(x,p){if(!x||typeof x!=='object'||Array.isArray(x)){err(p,'需要对象');return false}return true}
    function str(x,p,max=120,min=1){if(typeof x!=='string'||x.length<min||x.length>max)err(p,`需要 ${min}–${max} 个字符`)}
    function en(x,vals,p){if(!vals.includes(x))err(p,'不支持的选项')}
    function num(x,a,b,p){if(!Number.isFinite(x)||x<a||x>b)err(p,`范围为 ${a}–${b}`)}
    function bool(x,p){if(typeof x!=='boolean')err(p,'需要布尔值')}
    function arr(x,vals,p,min=1,max=30){if(!Array.isArray(x)||x.length<min||x.length>max||new Set(x).size!==x.length||x.some(v=>!vals.includes(v)))err(p,'列表包含不支持、重复或数量不符的项目')}
    function safeKeys(x,p,depth=0){if(depth>20){err(p,'嵌套过深');return}if(x&&typeof x==='object')for(const k of Object.keys(x)){if(['__proto__','constructor','prototype'].includes(k))err(p,'不允许的键名');safeKeys(x[k],p+'.'+k,depth+1)}}
    if(!obj(t,'theme'))return errors;
    safeKeys(t,'theme');
    en(t.format,['ledger-theme'],'format'); en(t.schemaVersion,['0.1.0'],'schemaVersion');
    if(obj(t.meta,'meta')){for(const k of ['id','name','version','author','license'])str(t.meta[k],'meta.'+k,k==='id'?80:80);
      if(!/^(community|user)\.[a-z0-9]+(?:[.-][a-z0-9]+)*$/.test(t.meta.id||''))err('meta.id','使用 community. 或 user. 开头的小写英文标识');
      str(t.meta.description,'meta.description',300,0);str(t.meta.homepage,'meta.homepage',200,0);
      if(t.meta.homepage&&!/^https:\/\//.test(t.meta.homepage))err('meta.homepage','仅支持 https 链接');}
    if(obj(t.compatibility,'compatibility')){en(t.compatibility.engine,['declarative-draft-0.1'],'compatibility.engine');en(t.compatibility.applicationImport,['pending','supported'],'compatibility.applicationImport')}
    if(obj(t.tokens,'tokens')){
      const v=t.tokens;
      if(obj(v.colors,'tokens.colors'))for(const mode of ['light','dark'])if(obj(v.colors[mode],'colors.'+mode))for(const k of COLORS)if(!/^#[a-f0-9]{6}$/i.test(v.colors[mode][k]||''))err(`colors.${mode}.${k}`,'需要 #RRGGBB 颜色');
      if(obj(v.typography,'typography')){en(v.typography.font,['system','serif','rounded'],'font');for(const [k,a,b] of [['titleSize',14,22],['bodySize',11,16],['amountSize',12,18],['captionSize',9,13]])num(v.typography[k],a,b,'typography.'+k)}
      if(obj(v.shape,'shape')){num(v.shape.radius,0,24,'radius');num(v.shape.spacing,6,20,'spacing');num(v.shape.borderWidth,0,2,'borderWidth')}
      en(v.density,['normal','compact'],'density');
    }
    if(obj(t.navigation,'navigation')){en(t.navigation.position,['top','bottom'],'navigation.position');bool(t.navigation.showIcons,'navigation.showIcons')}
    if(obj(t.pages,'pages')){
      for(const k of Object.keys(PAGES))obj(t.pages[k],'pages.'+k);
      const p=t.pages;
      if(p.home){en(p.home.layout,['flow','tiles','ledger','split'],'home.layout');arr(p.home.sections,['balance','quickEntry','recentBills','budget',...(Array.isArray(p.statistics?.components)?p.statistics.components.map(c=>'widget:'+c?.id):[])],'home.sections',1,20)}
      if(p.bills){en(p.bills.layout,['rows','cards','timeline'],'bills.layout');en(p.bills.header,['inline','compact','months'],'bills.header');bool(p.bills.showTags,'bills.showTags');bool(p.bills.showDailyAverage,'bills.showDailyAverage')}
      if(p.accounts){en(p.accounts.layout,['grouped','tiles','rows'],'accounts.layout');arr(p.accounts.sections,['netWorth','accounts','liabilities'],'accounts.sections',1,3)}
      if(p.entry){en(p.entry.layout,['categoryFirst','amountFirst','split'],'entry.layout');en(p.entry.categoryColumns,[4,5],'entry.categoryColumns');en(p.entry.keypad,['flat','keys','ledger'],'entry.keypad')}
      if(p.statistics){en(p.statistics.layout,['continuous','panels','ledger'],'statistics.layout');
        if(!Array.isArray(p.statistics.components)||p.statistics.components.length<1||p.statistics.components.length>16)err('statistics.components','需要 1–16 个统计组件');
        else {const ids=new Set();p.statistics.components.forEach((c,i)=>{const path='components['+i+']';for(const e of validateComponent(c))err(path,e);if(ids.has(c?.id))err(path,'组件标识重复');ids.add(c?.id)})}}
    }
    if(obj(t.recognition,'recognition')){const r=t.recognition;en(r.defaultPosition,['top','bottom'],'recognition.defaultPosition');bool(r.dim,'recognition.dim');
      for(const pos of ['top','bottom'])if(obj(r[pos],'recognition.'+pos)){const a=r[pos];en(a.selected,[0,1],pos+'.selected');if(!Array.isArray(a.variants)||a.variants.length!==2)err(pos+'.variants','每个位置需要两个具名样式');else a.variants.forEach((v,i)=>{if(obj(v,pos+'.variants.'+i)){str(v.id,pos+'.id',60);str(v.name,pos+'.name',24);en(v.layout,LAYOUTS,pos+'.layout')}})}}
    if(obj(t.icons,'icons')){en(t.icons.viewBox,['0 0 24 24'],'icons.viewBox');num(t.icons.strokeWidth,1,2.5,'icons.strokeWidth');en(t.icons.linecap,['round','square','butt'],'icons.linecap');if(obj(t.icons.paths,'icons.paths'))for(const k of ICONS){const d=t.icons.paths[k];if(typeof d!=='string'||d.length<1||d.length>1500||!/^\s*[Mm][MmLlHhVvCcSsQqTtAaZzEe0-9\s.,+\-]*$/.test(d))err('icons.'+k,'仅支持受限 SVG path 数据')}}
    return errors.concat(g.ThemeModules?g.ThemeModules.validate(t):[]);
  }
  function validateComponent(c){
    const errors=[];const add=m=>errors.push(m);const keys=(v,o)=>Object.keys(o).includes(v);
    if(!c||typeof c!=='object'||Array.isArray(c))return ['需要组件对象'];
    if(!/^[a-z][a-z0-9-]{0,59}$/.test(c.id||''))add('id 需要小写英文标识');
    if(typeof c.title!=='string'||!c.title.trim()||c.title.length>40)add('标题需要 1–40 个字符');
    if(!keys(c.type,TYPES))add('不支持的组件类型');
    const b=c.binding||{},d=c.display||{};
    if(!keys(b.metric,METRICS))add('不支持的指标');if(!keys(b.dimension,DIMS))add('不支持的分组维度');
    if(!['month','quarter','year'].includes(b.range))add('不支持的时间范围');
    for(const k of ['book','account','category','tag'])if(typeof b[k]!=='string'||b[k].length<1||b[k].length>60)add('筛选字段 '+k+' 无效');
    if(c.type==='heatmap'&&(b.dimension!=='day'||b.range!=='month'))add('日历热力图需要“日期 + 当前月”');
    if(c.type==='donut'&&['net','average'].includes(b.metric))add('环形图仅支持可相加的收入、支出或笔数');
    if(!Array.isArray(d.columns)||!d.columns.includes('name')||!d.columns.includes('amount')||new Set(d.columns).size!==d.columns.length||d.columns.some(k=>!keys(k,COLS)))add('表格必须包含分组和数值列，且列不可重复');
    if(['net','average'].includes(b.metric)&&d.columns?.includes('share'))add('结余和均笔不使用占比列');
    if(!['amountDesc','amountAsc','countDesc','nameAsc'].includes(d.sort))add('排序无效');
    if(!Number.isInteger(d.limit)||d.limit<3||d.limit>31)add('显示行数需要 3–31');
    if(!['normal','compact'].includes(d.density)||!['line','none','dashed'].includes(d.divider))add('表格样式无效');
    for(const k of ['striped','showHeader','showTotal'])if(typeof d[k]!=='boolean')add(k+' 需要布尔值');
    if(![0,1,2].includes(d.decimals))add('小数位需要 0–2');
    if(typeof c.interaction?.drilldown!=='boolean')add('明细跳转配置无效');
    return errors;
  }
  // Synthetic adapter. Dates use a fixed sample month; source data is never exported.
  const rows=[];
  const categories=['餐饮','购物','交通','居家','娱乐'];
  const merchants=['午间食堂','生活超市','城市交通','日用商店','周末影院'];
  for(let m=1;m<=12;m++){
    rows.push({id:`salary-${m}`,date:`2026-${String(m).padStart(2,'0')}-05`,type:'income',cents:1200000,category:'工资',account:'银行卡',tag:'固定',merchant:'工资入账',book:'日常账本'});
    for(let day=1;day<=28;day++){
      const n=(day+m)%5;const cents=([3200,12800,600,4800,3800][n]+((day*17+m*11)%20)*100);
      rows.push({id:`bill-${m}-${day}`,date:`2026-${String(m).padStart(2,'0')}-${String(day).padStart(2,'0')}`,type:'expense',cents,category:categories[n],account:day%3?'微信':'银行卡',tag:day%4?'日常':'通勤',merchant:merchants[n],book:day%7?'日常账本':'旅行账本'});
    }
  }
  const ANCHOR='2026-12-28';
  function inRange(date,range,previous=false){const m=Number(date.slice(5,7)),y=Number(date.slice(0,4));if(y!==2026)return false;
    if(range==='month')return m===(previous?11:12);if(range==='quarter')return m>=(previous?7:10)&&m<=(previous?9:12);return previous?false:true;}
  function filtered(binding,previous=false){return rows.filter(r=>inRange(r.date,binding.range,previous)&&['book','account','category','tag'].every(k=>binding[k]==='all'||r[k]===binding[k]));}
  function keyFor(r,dim,previous=false,range='month'){
    if(['day','month','week'].includes(dim)){
      const date=new Date(r.date+'T12:00:00Z');
      if(dim==='week'){const d=new Date(date);d.setUTCDate(d.getUTCDate()+4-(d.getUTCDay()||7));const year=d.getUTCFullYear(),start=new Date(Date.UTC(year,0,1));return (previous?'previous:':'')+year+'-W'+String(Math.ceil(((d-start)/86400000+1)/7)).padStart(2,'0')}
      if(previous){const day=date.getUTCDate();date.setUTCDate(1);date.setUTCMonth(date.getUTCMonth()+(range==='year'?12:range==='quarter'?3:1));const days=new Date(Date.UTC(date.getUTCFullYear(),date.getUTCMonth()+1,0)).getUTCDate();if(day>days)return null;date.setUTCDate(day)}
      return date.toISOString().slice(0,dim==='day'?10:7);
    }
    return r[dim];
  }
  function aggregate(data,dim,metric,previous=false,range='month'){const map=new Map();for(const r of data){const name=keyFor(r,dim,previous,range);if(name===null)continue;if(!map.has(name))map.set(name,{name,income:0,expense:0,incomeCount:0,expenseCount:0,ids:[]});const a=map.get(name);a[r.type]+=r.cents;a[r.type+'Count']++;a.ids.push(r.id)}
    return [...map.values()].map(a=>{const count=metric==='income'?a.incomeCount:metric==='count'||metric==='net'?a.incomeCount+a.expenseCount:a.expenseCount;
      const value=metric==='count'?count:metric==='income'?a.income/100:metric==='net'?(a.income-a.expense)/100:metric==='average'?(a.expenseCount?a.expense/a.expenseCount/100:0):a.expense/100;
      return {...a,count,value,average:count?(metric==='income'?a.income:metric==='net'?a.income-a.expense:a.expense)/100/count:0};}).filter(a=>a.count>0);}
  function query(c){const b=c.binding;const relevant=r=>b.metric==='income'?r.type==='income':['expense','average'].includes(b.metric)?r.type==='expense':true;const data=filtered(b).filter(relevant),old=aggregate(filtered(b,true).filter(relevant),b.dimension,b.metric,true,b.range);const oldMap=new Map(old.map(v=>[v.name,v.value]));
    let result=aggregate(data,b.dimension,b.metric);const total=b.metric==='average'?data.filter(v=>v.type==='expense').reduce((s,r)=>s+r.cents/100,0)/(data.filter(v=>v.type==='expense').length||1):result.reduce((s,r)=>s+r.value,0);
    result=result.map(r=>({...r,share:total>0?r.value/total*100:null,change:oldMap.has(r.name)&&oldMap.get(r.name)!==0?(r.value-oldMap.get(r.name))/Math.abs(oldMap.get(r.name))*100:null}));
    const sort=c.display.sort;
    result.sort((a,b)=>sort==='nameAsc'?a.name.localeCompare(b.name,'zh-CN'):sort==='countDesc'?b.count-a.count:sort==='amountAsc'?a.value-b.value:b.value-a.value);
    return {rows:result.slice(0,c.display.limit),all:result,total,count:data.length,records:data};
  }
  function luminance(hex){return [1,3,5].map(i=>parseInt(hex.slice(i,i+2),16)/255).map(v=>v<=.04045?v/12.92:((v+.055)/1.055)**2.4).reduce((sum,v,i)=>sum+v*[.2126,.7152,.0722][i],0)}
  function contrast(a,b){const x=luminance(a),y=luminance(b);return (Math.max(x,y)+.05)/(Math.min(x,y)+.05)}
  function onAccent(hex){return contrast(hex,'#ffffff')>=contrast(hex,'#000000')?'#ffffff':'#000000'}
  function designChecks(t){if(validateTheme(t).length)return [];const errors=[];for(const mode of ['light','dark']){const c=t.tokens.colors[mode];for(const key of ['text','muted','accent','income','expense']){const ratio=Math.min(...['background','surface','soft'].map(bg=>contrast(c[key],c[bg])));if(ratio<4.5)errors.push(`${mode==='light'?'浅色':'深色'} ${key} 与背景最低对比度 ${ratio.toFixed(2)}，需达到 4.5`)}}return errors}
  function validateDocument(x){const errors=[];if(!x||typeof x!=='object'||Array.isArray(x))return ['文件需要 JSON 对象'];
    function walk(v,depth=0){if(depth>20){errors.push('文件嵌套超过 20 层');return}if(v&&typeof v==='object')for(const k of Object.keys(v)){if(['__proto__','constructor','prototype'].includes(k))errors.push('文件含不允许的键名');walk(v[k],depth+1)}}walk(x);if(errors.length)return errors;
    if(x.format==='ledger-component'){if(x.schemaVersion!=='0.1.0')errors.push('组件版本不支持');for(const k of ['author','license'])if(typeof x.meta?.[k]!=='string'||!x.meta[k]||x.meta[k].length>80)errors.push('组件 '+k+' 无效');return errors.concat(validateComponent(x.component))}
    if(x.format==='ledger-theme-project'){if(x.schemaVersion!=='0.1.0')errors.push('工程版本不支持');const p=x.preview;if(!p||typeof p!=='object'||Array.isArray(p))errors.push('工程需要预览配置');else{if(!Object.keys(PAGES).includes(p.page))errors.push('预览页面无效');if(!['light','dark'].includes(p.color))errors.push('预览颜色模式无效');if(!['app','recognition'].includes(p.mode))errors.push('预览模式无效');if(!['top','bottom'].includes(p.cardPosition))errors.push('卡片预览位置无效');if(![0,1].includes(p.cardVariant))errors.push('卡片预览样式无效')}return errors.concat(validateTheme(x.theme))}
    return validateTheme(x);
  }
  function validateNative(t){const p=g.LEDGER_NATIVE_PROFILE;if(!p)return [];const errors=[],advanced=!!(t.pages?.home?.modules||t.pages?.accounts?.modules||t.navigation?.style||JSON.stringify(t.pages?.accounts?.sections)!=='["netWorth","accounts","liabilities"]');if(advanced&&t.compatibility?.nativeProfile!=='android-native-0.2')errors.push('模块编辑和新布局需要 android-native-0.2');const get=path=>path.split('.').reduce((o,k)=>o?.[k],t);if(t.compatibility?.nativeProfile&&!(p.acceptedProfiles||[p.id]).includes(t.compatibility.nativeProfile))errors.push('compatibility.nativeProfile：目标引擎不支持');for(const [path,values] of Object.entries(p.allowed))if(!values.includes(get(path)))errors.push(path+'：Android首版不支持此布局');for(const [path,value] of Object.entries(p.fixed))if(JSON.stringify(get(path))!==JSON.stringify(value))errors.push(path+'：Android首版需保留完整模块及顺序');return errors}
  g.ThemeCore={TYPES,METRICS,DIMS,COLS,PAGES,ICONS,COLORS,LAYOUTS,clone,component,validateTheme,validateComponent,validateDocument,validateNative,designChecks,contrast,onAccent,query,rows,ANCHOR};
})(window);
