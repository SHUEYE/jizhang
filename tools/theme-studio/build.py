"""Build a self-contained local HTML file. Python standard library only."""
from pathlib import Path
import base64, json, argparse

ROOT=Path(__file__).resolve().parent
def build(target):
    target=Path(target);target.parent.mkdir(parents=True,exist_ok=True)
    css='\n'.join((ROOT/'src'/p).read_text(encoding='utf-8') for p in ['studio.css','components.css'])
    js='\n'.join((ROOT/'src'/p).read_text(encoding='utf-8') for p in ['module-core.js','core.js','studio.js'])
    presets=json.loads((ROOT/'presets.json').read_text(encoding='utf-8'))
    brand='data:image/webp;base64,'+base64.b64encode((ROOT/'src/brand.webp').read_bytes()).decode('ascii')
    html=(ROOT/'src/shell.html').read_text(encoding='utf-8')
    for token,text in {'__CSS__':css,'__BRAND__':brand,'__PRESETS__':'window.LEDGER_MODULE_SPEC='+json.dumps(json.loads((ROOT/'module-spec.json').read_text(encoding='utf-8')),ensure_ascii=False)+';window.LEDGER_PRESETS='+json.dumps(presets,ensure_ascii=False).replace('<','\\u003c')+';window.LEDGER_NATIVE_PROFILE='+json.dumps(json.loads((ROOT/'native-profile.json').read_text(encoding='utf-8')),ensure_ascii=False)+';window.STUDIO_BRAND='+json.dumps(brand)+';','__SCRIPT__':js}.items():
        html=html.replace(token,text)
    target.write_text(html,encoding='utf-8')
    print('Built',target.name, target.stat().st_size,'bytes')
if __name__=='__main__':
    parser=argparse.ArgumentParser();parser.add_argument('--out',default=str(ROOT/'主题制作工具.html'));args=parser.parse_args();build(args.out)
