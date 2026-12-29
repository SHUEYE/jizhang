import fs from 'node:fs';
import { inflateRawSync } from 'node:zlib';

if(!process.argv[2])throw new Error('Usage: node tools/check-free-apk.mjs PATH_TO_APK');
const zip=fs.readFileSync(process.argv[2]);let end=-1;
for(let i=zip.length-22;i>=Math.max(0,zip.length-65557);i--)if(zip.readUInt32LE(i)===0x06054b50){end=i;break;}
if(end<0)throw new Error('ZIP directory not found');
const count=zip.readUInt16LE(end+10);let at=zip.readUInt32LE(end+16);const descriptors=new Set();let dexFiles=0,purchaseAssets=0;
function ulebEnd(buffer,offset){while(buffer[offset++]&0x80){}return offset;}
for(let entry=0;entry<count;entry++){
  if(zip.readUInt32LE(at)!==0x02014b50)throw new Error('Invalid ZIP directory');
  const method=zip.readUInt16LE(at+10),size=zip.readUInt32LE(at+20),nameLen=zip.readUInt16LE(at+28),extraLen=zip.readUInt16LE(at+30),commentLen=zip.readUInt16LE(at+32),local=zip.readUInt32LE(at+42);
  const name=zip.toString('utf8',at+46,at+46+nameLen);at+=46+nameLen+extraLen+commentLen;
  if(name.startsWith('assets/support/pay/'))purchaseAssets++;
  if(!/^classes\d*\.dex$/.test(name))continue;
  const start=local+30+zip.readUInt16LE(local+26)+zip.readUInt16LE(local+28),packed=zip.subarray(start,start+size);
  const dex=method===0?packed:method===8?inflateRawSync(packed):null;
  if(!dex||dex.toString('ascii',0,3)!=='dex')throw new Error('Invalid DEX');
  dexFiles++;
  const stringsAt=dex.readUInt32LE(60),typesAt=dex.readUInt32LE(68),classes=dex.readUInt32LE(96),classesAt=dex.readUInt32LE(100);
  for(let i=0;i<classes;i++){
    const type=dex.readUInt32LE(classesAt+i*32),stringIndex=dex.readUInt32LE(typesAt+type*4),stringOffset=dex.readUInt32LE(stringsAt+stringIndex*4),begin=ulebEnd(dex,stringOffset),finish=dex.indexOf(0,begin);
    descriptors.add(dex.toString('utf8',begin,finish));
  }
}
if(!dexFiles)throw new Error('No DEX files');
const bannedPrefixes=['Lcom/alipay/','Lcom/tencent/mm/opensdk/','Lcom/ledger/jz/z/pay/','Lcom/ledger/jz/z/ui/'];
const found=[...descriptors].filter(name=>bannedPrefixes.some(prefix=>name.startsWith(prefix)));
const required=['Lcom/ledger/jz/about/FreeEditionActivity;','Lcom/ledger/jz/setting/auto/service/AutoService;','Lcom/ledger/jz/setting/backup/worker/BackupDatabaseCopy;','Lcom/ledger/jz/setting/backup/worker/BackupUploadTask;'];
const missing=required.filter(name=>!descriptors.has(name));
const status=found.length||missing.length||purchaseAssets?'FAIL':'PASS';
console.log(JSON.stringify({status,dexFiles,definedClasses:descriptors.size,purchaseSdkOrScreenClasses:found,missingRequiredClasses:missing,purchaseHelpAssets:purchaseAssets},null,2));
process.exitCode=status==='PASS'?0:1;
