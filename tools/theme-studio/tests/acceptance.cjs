/* Browser acceptance against real files and user actions, with synthetic data. */
const fs=require('node:fs'),path=require('node:path'),assert=require('node:assert/strict'),{pathToFileURL}=require('node:url');
const {chromium}=require(process.env.PLAYWRIGHT_MODULE||'playwright');
const root=path.resolve(__dirname,'..'),out=path.join(__dirname,'results');fs.mkdirSync(out,{recursive:true});
const checks=[],errors=[],network=[];let browser;
async function check(name,fn){await fn();checks.push({name,result:'PASS'});console.log('PASS',name)}
(async()=>{
 browser=await chromium.launch({headless:true,...(process.env.BROWSER_EXE?{executablePath:process.env.BROWSER_EXE}:{})});
 const page=await browser.newPage({viewport:{width:1460,height:1000},acceptDownloads:true});
 page.on('pageerror',e=>errors.push(String(e)));page.on('request',r=>{if(/^https?:/.test(r.url()))network.push(r.url())});
 await page.goto(pathToFileURL(path.join(root,'主题制作工具.html')).href);await page.waitForFunction(()=>window.themeStudio);
 await check('三套规范示例、五个页面与浅深色渲染',async()=>{
  const names=[];
  for(let i=0;i<3;i++){
   await page.evaluate(i=>themeStudio.loadPreset(i),i);const t=await page.evaluate(()=>themeStudio.getTheme());names.push(t.meta.name);
   assert.deepEqual(await page.evaluate(()=>themeStudio.validate(themeStudio.getTheme())),[]);
   for(const color of ['light','dark']){
    await page.locator(`#color-modes [data-color="${color}"]`).click();
    for(const p of ['home','bills','accounts','statistics','entry']){
     await page.evaluate(p=>themeStudio.setPage(p),p);assert.equal(await page.locator('#phone [data-current-page]').getAttribute('data-current-page'),p);
     const ok=await page.locator('#phone .p-header').evaluate(e=>Array.from(e.children).every(c=>{const a=c.getBoundingClientRect(),b=e.getBoundingClientRect();return a.left>=b.left-1&&a.right<=b.right+1}));assert.equal(ok,true,'header bounds');
    }
   }
  }
  assert.deepEqual(names,['留白','方格','序列']);
 });
 await check('上下两种位置与各两个具名卡片，共十二种组合',async()=>{
  for(let i=0;i<3;i++){
   await page.evaluate(i=>themeStudio.loadPreset(i),i);await page.locator('[data-tab="cards"]').click();
   for(const pos of ['top','bottom']){
    await page.locator(`[data-pos="${pos}"]`).click();
    for(const variant of ['0','1']){await page.selectOption('#card-choice',variant);assert.equal(await page.locator('#phone .r-card').count(),1);assert.equal(await page.locator('#phone .r-actions button').count(),3);
     const inBounds=await page.locator('#phone .r-card').evaluate(e=>{const a=e.getBoundingClientRect(),p=e.closest('.phone').getBoundingClientRect();return a.top>=p.top&&a.bottom<=p.bottom&&a.left>=p.left&&a.right<=p.right});assert.equal(inBounds,true)}
   }
  }
 });
 await check('手动修改主题后撤销、重做及草稿恢复',async()=>{
  await page.evaluate(()=>themeStudio.loadPreset(0));await page.locator('[data-tab="base"]').click();
  const name=page.locator('[data-path="meta.name"]');await name.fill('玩家手作');await name.press('Tab');assert.equal((await page.evaluate(()=>themeStudio.getTheme())).meta.name,'玩家手作');
  await page.click('#undo');assert.equal((await page.evaluate(()=>themeStudio.getTheme())).meta.name,'留白');await page.click('#redo');assert.equal((await page.evaluate(()=>themeStudio.getTheme())).meta.name,'玩家手作');
  await page.waitForTimeout(400);await page.reload();await page.waitForFunction(()=>window.themeStudio);assert.equal((await page.evaluate(()=>themeStudio.getTheme())).meta.name,'玩家手作');
 });
 await check('七种统计组件可切换，非法组合有约束',async()=>{
  await page.evaluate(()=>{themeStudio.loadPreset(0);themeStudio.setPage('statistics')});await page.locator('[data-tab="layout"]').click();
  for(const type of ['table','rank','line','bar','donut','heatmap','kpi']){
   await page.selectOption('[data-path="pages.statistics.components.0.type"]',type);
   assert.deepEqual(await page.evaluate(()=>themeStudio.validate(themeStudio.getTheme())),[]);assert.equal(await page.locator('#phone [data-widget="category"]').count(),1);
  }
  await page.selectOption('[data-path="pages.statistics.components.0.type"]','donut');await page.selectOption('[data-path="pages.statistics.components.0.binding.metric"]','net');assert.equal((await page.evaluate(()=>themeStudio.getTheme())).pages.statistics.components[0].binding.metric,'expense');
 });
 await check('统计金额、筛选、均笔和明细来自相同记录',async()=>{
  const result=await page.evaluate(()=>{
   const c=ThemeCore.component('query','检查');const expense=ThemeCore.query(c);c.binding.metric='income';const income=ThemeCore.query(c);c.binding.metric='net';c.display.columns=['name','amount'];const net=ThemeCore.query(c);c.binding.metric='average';const avg=ThemeCore.query(c);
   c.binding.metric='expense';Object.assign(c.binding,{book:'旅行账本',account:'微信',category:'餐饮'});const filtered=ThemeCore.query(c);
   return {expense:expense.total,expenseCount:expense.count,income:income.total,incomeCount:income.count,net:net.total,average:avg.total,filtered:filtered.total,filteredCount:filtered.count,recordTypes:filtered.records.map(r=>r.type)};
  });
  assert.equal(result.expense,1636);assert.equal(result.expenseCount,28);assert.equal(result.income,12000);assert.equal(result.incomeCount,1);assert.equal(result.net,10364);assert.ok(Math.abs(result.average-1636/28)<1e-8);assert.equal(result.filtered,40);assert.equal(result.filteredCount,1);assert.deepEqual(result.recordTypes,['expense']);
  await page.evaluate(()=>{themeStudio.loadPreset(0);themeStudio.setPage('statistics')});await page.locator('#phone tr[data-drill]').first().click();assert.equal(await page.locator('dialog.detail-dialog').count(),1);await page.locator('[data-dialog-close]').click();
 });
 await check('表格列顺序、行距与分隔线生效，可放到首页',async()=>{
  await page.evaluate(()=>{themeStudio.set('pages.statistics.components.0.display.columns',['name','count','amount']);themeStudio.set('pages.statistics.components.0.display.density','normal');themeStudio.set('pages.statistics.components.0.display.divider','dashed');themeStudio.set('pages.home.sections',['widget:category','balance','quickEntry'])});
  assert.deepEqual(await page.locator('#phone [data-widget="category"] th').allTextContents(),['分组','笔数','支出金额']);assert.equal(await page.locator('#phone table.normal.divider-dashed').count(),1);
  await page.evaluate(()=>themeStudio.setPage('home'));assert.equal(await page.locator('#phone .p-body>div>section').first().getAttribute('data-widget'),'category');
 });
 await check('绘制图标并应用到主题配置',async()=>{
  await page.locator('[data-tab="icons"]').click();const box=await page.locator('#draw-icon').boundingBox();for(const [x,y] of [[.3,.3],[.5,.6],[.7,.3]])await page.mouse.click(box.x+box.width*x,box.y+box.height*y);await page.click('#draw-apply');const d=(await page.evaluate(()=>themeStudio.getTheme())).icons.paths.home;assert.match(d,/^M/);assert.equal(d.split('L').length,3);
 });
 await check('代码编辑和手动制作双向同步，错误代码不破坏预览',async()=>{
  await page.click('#code');const t=await page.evaluate(()=>themeStudio.getTheme());t.meta.name='代码创作';await page.fill('#code-editor',JSON.stringify(t,null,2));await page.locator('[data-code-apply]').click();assert.equal((await page.evaluate(()=>themeStudio.getTheme())).meta.name,'代码创作');
  await page.fill('#code-editor','{broken');await page.locator('[data-code-apply]').click();assert.equal((await page.evaluate(()=>themeStudio.getTheme())).meta.name,'代码创作');assert.equal(await page.locator('#code-errors.error').count(),1);
  await page.fill('#code-editor',JSON.stringify(t));await page.selectOption('#snippet-type','heatmap');await page.locator('[data-code-snippet]').click();await page.locator('[data-code-apply]').click();assert.equal((await page.evaluate(()=>themeStudio.getTheme())).pages.statistics.components.length,7);
  await page.screenshot({path:path.join(out,'主题工坊-代码工作台.png')});await page.locator('[data-code-close]').click();await page.locator('[data-tab="base"]').click();assert.equal(await page.locator('[data-path="meta.name"]').inputValue(),'代码创作');
 });
 await check('主题下载与真实文件导入往返',async()=>{
  const wait=page.waitForEvent('download');await page.click('#export');const download=await wait,file=path.join(out,download.suggestedFilename());await download.saveAs(file);const t=JSON.parse(fs.readFileSync(file,'utf8'));assert.equal(t.meta.name,'代码创作');assert.equal(t.pages.statistics.components.length,7);assert.equal(JSON.stringify(t).includes('salary-'),false);
  await page.evaluate(()=>themeStudio.loadPreset(1));await page.locator('#file-input').setInputFiles(file);await page.waitForFunction(()=>themeStudio.getTheme().meta.name==='代码创作');assert.equal(await page.locator('#issues.error').count(),0);
 });
 await check('独立组件在另一主题中复用，并跟随其配色',async()=>{
  await page.evaluate(()=>{themeStudio.setPage('statistics')});await page.locator('[data-tab="layout"]').click();const wait=page.waitForEvent('download');await page.click('#export-component');const download=await wait,file=path.join(out,download.suggestedFilename());await download.saveAs(file);
  const exported=JSON.parse(fs.readFileSync(file,'utf8'));await page.evaluate(()=>themeStudio.loadPreset(1));const colors=(await page.evaluate(()=>themeStudio.getTheme())).tokens.colors;
  await page.locator('#file-input').setInputFiles(file);await page.waitForFunction(()=>themeStudio.getTheme().pages.statistics.components.length===7);const t=await page.evaluate(()=>themeStudio.getTheme());assert.deepEqual(t.tokens.colors,colors);assert.deepEqual(t.pages.statistics.components[6].binding,exported.component.binding);assert.deepEqual(t.pages.statistics.components[6].display,exported.component.display);
 });
 await check('工程文件恢复主题及预览状态',async()=>{
  await page.locator('#color-modes [data-color="dark"]').click();await page.evaluate(()=>themeStudio.setPage('accounts'));const wait=page.waitForEvent('download');await page.click('#project');const d=await wait,file=path.join(out,d.suggestedFilename());await d.saveAs(file);await page.locator('#color-modes [data-color="light"]').click();await page.evaluate(()=>themeStudio.setPage('home'));await page.locator('#file-input').setInputFiles(file);await page.waitForFunction(()=>themeStudio.getState().page==='accounts'&&themeStudio.getState().color==='dark');
 });
 await check('不支持版本、坏文件、危险路径、重复ID、错误引用均拒绝',async()=>{
  const result=await page.evaluate(()=>{
   const original=JSON.stringify(themeStudio.getTheme()),variants=[];let t=themeStudio.getTheme();t.schemaVersion='99';variants.push(JSON.stringify(t));t=themeStudio.getTheme();delete t.pages.entry;variants.push(JSON.stringify(t));t=themeStudio.getTheme();t.icons.paths.home='<svg onload="alert(1)">';variants.push(JSON.stringify(t));t=themeStudio.getTheme();t.pages.statistics.components[1].id=t.pages.statistics.components[0].id;variants.push(JSON.stringify(t));t=themeStudio.getTheme();t.pages.home.sections=['widget:missing'];variants.push(JSON.stringify(t));variants.push('{bad','null','{"__proto__":{}}','x'.repeat(524289));
   let rejected=0;for(const text of variants){try{themeStudio.importText(text)}catch(_){rejected++}if(JSON.stringify(themeStudio.getTheme())!==original)throw Error('state changed')}
   return {rejected,total:variants.length};
  });assert.equal(result.rejected,result.total);
 });
 await check('基础视觉检查阻止低对比度主题发布',async()=>{
  await page.evaluate(()=>{const t=themeStudio.getTheme();t.tokens.colors.light.text=t.tokens.colors.light.background;themeStudio.importText(JSON.stringify(t))});assert.equal(await page.locator('#export').isDisabled(),true);assert.match(await page.locator('#issues').textContent(),/对比度/);await page.evaluate(()=>themeStudio.loadPreset(0));
 });
 await check('主题商店本地载入和移除',async()=>{
  await page.click('#shop');assert.ok(await page.locator('.shop-grid article').count()>=4);await page.locator('[data-shop-load="2"]').click();assert.equal((await page.evaluate(()=>themeStudio.getTheme())).meta.name,'序列');await page.click('#shop');const n=await page.locator('.shop-grid article').count();await page.locator('[data-shop-delete]').first().click();assert.equal(await page.locator('.shop-grid article').count(),n-1);await page.screenshot({path:path.join(out,'主题工坊-主题商店.png')});await page.locator('[data-shop-close]').click();
 });
 await check('窄屏界面与代码工作台没有横向页面溢出',async()=>{
  await page.setViewportSize({width:390,height:844});await page.evaluate(()=>themeStudio.setPage('bills'));assert.equal(await page.evaluate(()=>document.documentElement.scrollWidth<=innerWidth),true);await page.click('#code');const overflow=await page.locator('.code-dialog').evaluate(e=>e.scrollWidth>e.clientWidth+1);assert.equal(overflow,false);await page.locator('[data-code-close]').click();await page.setViewportSize({width:1460,height:1000});
 });
 await check('Android能力检查与完整草案模式可切换',async()=>{
  await page.evaluate(()=>{themeStudio.loadPreset(0);themeStudio.set('pages.home.layout','split')});assert.equal(await page.locator('#export').isDisabled(),true);assert.match(await page.locator('#issues').textContent(),/Android/);await page.selectOption('#native-target','draft');assert.equal(await page.locator('#export').isEnabled(),true);await page.selectOption('#native-target','android');assert.equal(await page.locator('#export').isDisabled(),true);await page.evaluate(()=>themeStudio.set('pages.home.layout','flow'));assert.equal(await page.locator('#export').isEnabled(),true);
 });
 await check('没有脚本错误和网络请求',async()=>{assert.deepEqual(errors,[]);assert.deepEqual(network,[])});
 await page.evaluate(()=>{themeStudio.loadPreset(0);themeStudio.setPage('statistics')});await page.locator('#color-modes [data-color="light"]').click();await page.locator('[data-tab="layout"]').click();await page.screenshot({path:path.join(out,'主题工坊-桌面.png')});
 const report={checks,passed:checks.length,pageErrors:errors,networkRequests:network,limits:'HTML制作工具验收；未验证Android导入、原生业务与真实自动识别服务。'};
 fs.writeFileSync(path.join(out,'验收结果.json'),JSON.stringify(report,null,2));await browser.close();
})().catch(async e=>{console.error(e);fs.writeFileSync(path.join(out,'验收失败.json'),JSON.stringify({checks,error:String(e),pageErrors:errors},null,2));await browser?.close();process.exitCode=1});
