import test from 'node:test';
import assert from 'node:assert/strict';
import fs from 'node:fs';
import os from 'node:os';
import path from 'node:path';
import { scan } from './scan-publication.mjs';

function fixture(t){const root=fs.mkdtempSync(path.join(os.tmpdir(),'jizhang-scan-'));t.after(()=>fs.rmSync(root,{recursive:true,force:true}));return root;}
test('detects credentials and forbidden files without returning their values',t=>{
  const root=fixture(t),secret='sk-'+ 'z'.repeat(30);
  fs.writeFileSync(path.join(root,'Example.java'),'String token="'+secret+'";');
  fs.writeFileSync(path.join(root,'release.jks'),'test fixture');
  const findings=scan(root);
  assert.ok(findings.some(f=>f.rule==='API_SECRET'));
  assert.ok(findings.some(f=>f.rule==='LOCAL_ONLY_FILE'));
  assert.ok(!JSON.stringify(findings).includes(secret));
});
test('allows blank examples but catches filled example secrets',t=>{
  const root=fixture(t),file=path.join(root,'private.properties.example');
  fs.writeFileSync(file,'release.storePassword=\nlegacy.service.baseUrl=https://example.invalid\n');
  assert.deepEqual(scan(root),[]);
  fs.appendFileSync(file,'wechat.app.id.1=nonempty-test-value\n');
  assert.ok(scan(root).some(f=>f.rule==='NONEMPTY_PRIVATE_EXAMPLE'));
});
test('ignores build products while checking the publication tree',t=>{
  const root=fixture(t);
  fs.mkdirSync(path.join(root,'app','build'),{recursive:true});
  fs.writeFileSync(path.join(root,'app','build','debug.apk'),'test fixture');
  assert.deepEqual(scan(root),[]);
});
