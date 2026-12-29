"""Optional independent Schema check: python -m pip install jsonschema first."""
from pathlib import Path
import json
from jsonschema import Draft202012Validator
R=Path(__file__).resolve().parent.parent
schemas={k:json.loads((R/f'{k}.schema.json').read_text(encoding='utf-8')) for k in ['theme','component','project']}
for schema in schemas.values():Draft202012Validator.check_schema(schema)
files=list((R/'examples').glob('*'))
for p in files:
    data=json.loads(p.read_text(encoding='utf-8'))
    kind={'ledger-theme':'theme','ledger-component':'component','ledger-theme-project':'project'}[data['format']]
    Draft202012Validator(schemas[kind]).validate(data)
print(f'PASS: 3 Schemas, {len(files)} examples')
