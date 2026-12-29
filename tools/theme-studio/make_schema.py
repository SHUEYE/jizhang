"""Regenerate the documented 0.1 JSON Schemas, using only the standard library."""
from pathlib import Path
import json
R=Path(__file__).resolve().parent
def enum(*values): return {'enum':list(values)}
def text(maximum=120,minimum=1,pattern=None):
    s={'type':'string','minLength':minimum,'maxLength':maximum}
    if pattern:s['pattern']=pattern
    return s
def number(a,b,integer=False):return {'type':'integer' if integer else 'number','minimum':a,'maximum':b}
def array(items,lo=1,hi=30):return {'type':'array','items':items,'minItems':lo,'maxItems':hi,'uniqueItems':True}
def obj(props,required=None):return {'type':'object','properties':props,'required':list(props) if required is None else required}
B={'type':'boolean'}
meta=obj({'id':text(80,1,r'^(community|user)\.[a-z0-9]+(?:[.-][a-z0-9]+)*$'),'name':text(80),'author':text(80),'version':text(80),'description':text(300,0),'license':text(80),'homepage':{'anyOf':[{'const':''},text(200,1,r'^https://')]}})
colors=obj({k:text(7,7,r'^#[a-fA-F0-9]{6}$') for k in ['background','surface','soft','text','muted','accent','line','income','expense']})
column=array(enum('name','amount','share','count','average','change'),2,6)
column['allOf']=[{'contains':{'const':'name'}},{'contains':{'const':'amount'}}]
comp=obj({'id':text(60,1,r'^[a-z][a-z0-9-]{0,59}$'),'title':text(40),'type':enum('table','rank','line','bar','donut','heatmap','kpi'),
 'binding':obj({'metric':enum('expense','income','net','count','average'),'dimension':enum('day','week','month','category','account','tag','merchant','book'),'range':enum('month','quarter','year'),**{k:text(60) for k in ['book','account','category','tag']}}),
 'display':obj({'columns':column,'sort':enum('amountDesc','amountAsc','countDesc','nameAsc'),'limit':number(3,31,True),'density':enum('compact','normal'),'divider':enum('line','none','dashed'),'striped':B,'showHeader':B,'showTotal':B,'decimals':enum(0,1,2)}),
 'interaction':obj({'drilldown':B})})
comp['allOf']=[
 {'if':{'properties':{'type':{'const':'heatmap'}}},'then':{'properties':{'binding':{'properties':{'dimension':{'const':'day'},'range':{'const':'month'}}}}}},
 {'if':{'properties':{'type':{'const':'donut'}}},'then':{'properties':{'binding':{'properties':{'metric':enum('expense','income','count')}}}}},
 {'if':{'properties':{'binding':{'properties':{'metric':enum('net','average')}}}},'then':{'properties':{'display':{'properties':{'columns':{'not':{'contains':{'const':'share'}}}}}}}}
]
card=obj({'id':text(60),'name':text(24),'layout':enum('overview','receipt','columns','tabbed','ruled','strip')})
position=obj({'selected':enum(0,1),'variants':array(card,2,2)})
pages=obj({'home':obj({'layout':enum('flow','tiles','ledger','split'),'sections':array({'anyOf':[enum('balance','quickEntry','recentBills','budget'),text(67,8,r'^widget:[a-z][a-z0-9-]{0,59}$')]},1,20)}),
 'bills':obj({'layout':enum('rows','cards','timeline'),'header':enum('inline','compact','months'),'showTags':B,'showDailyAverage':B}),
 'accounts':obj({'layout':enum('grouped','tiles','rows'),'sections':array(enum('netWorth','accounts','liabilities'),1,3)}),
 'statistics':obj({'layout':enum('continuous','panels','ledger'),'components':array({'$ref':'#/$defs/component'},1,16)}),
 'entry':obj({'layout':enum('categoryFirst','amountFirst','split'),'categoryColumns':enum(4,5),'keypad':enum('flat','keys','ledger')})})
theme=obj({'format':{'const':'ledger-theme'},'schemaVersion':{'const':'0.1.0'},'meta':meta,'compatibility':obj({'engine':{'const':'declarative-draft-0.1'},'applicationImport':enum('pending','supported')}),
 'tokens':obj({'colors':obj({'light':colors,'dark':colors}),'typography':obj({'font':enum('system','serif','rounded'),'titleSize':number(14,22),'bodySize':number(11,16),'amountSize':number(12,18),'captionSize':number(9,13)}),'shape':obj({'radius':number(0,24),'spacing':number(6,20),'borderWidth':number(0,2)}),'density':enum('normal','compact')}),
 'navigation':obj({'position':enum('top','bottom'),'showIcons':B}),'pages':pages,
 'recognition':obj({'defaultPosition':enum('top','bottom'),'dim':B,'top':position,'bottom':position}),
 'icons':obj({'viewBox':{'const':'0 0 24 24'},'strokeWidth':number(1,2.5),'linecap':enum('round','square','butt'),'paths':obj({k:text(1500,1,r'^\s*[Mm][MmLlHhVvCcSsQqTtAaZzEe0-9\s.,+\-]*$') for k in ['home','bills','accounts','statistics','add','menu','search','more','left','right','down','food','transit','shopping','book','close']})})})
# Optional native module configuration, shared with the visual editor.
spec=json.loads((R/'module-spec.json').read_text(encoding='utf-8'))
module_style=obj({'background':enum('background','surface','soft','none'),'radius':number(0,24),'padding':number(0,24),'gap':number(0,20),'borderWidth':number(0,2),'titleSize':number(12,22),'bodySize':number(11,16),'amountSize':number(12,18),'align':enum('start','center','end')},[])
module_style['additionalProperties']=False
for page,items in spec.items():
    configs={}
    for key,definition in items.items():
        labels=obj({field:text(24) for field in definition['fields']},[]);labels['additionalProperties']=False
        config=obj({'title':text(40),'layout':enum(*definition['layouts']),'fields':array(enum(*definition['fields']),1,len(definition['fields'])),'labels':labels,'limit':number(1,50,True),'columns':number(1,4,True),'titleVisible':B,'showHeader':B,'showIcons':B,'style':module_style},[]);config['additionalProperties']=False;configs[key]=config
    modules=obj(configs,[]);modules['additionalProperties']=False;pages['properties'][page]['properties']['modules']=modules
navigation=theme['properties']['navigation'];navigation['properties']['style']=enum('floating','standard')
theme['properties']['compatibility']['properties']['nativeProfile']=enum('android-native-0.1','android-native-0.2')
theme['$defs']={'component':comp}
component_file=obj({'format':{'const':'ledger-component'},'schemaVersion':{'const':'0.1.0'},'meta':obj({'author':text(80),'license':text(80)}),'component':{'$ref':'#/$defs/component'}})
component_file['$defs']={'component':comp}
project=obj({'format':{'const':'ledger-theme-project'},'schemaVersion':{'const':'0.1.0'},'theme':theme,'preview':obj({'page':enum('home','bills','accounts','statistics','entry'),'color':enum('light','dark'),'mode':enum('app','recognition'),'cardPosition':enum('top','bottom'),'cardVariant':enum(0,1)})})
# Local $refs inside the nested theme resolve against the project document root.
project['$defs']={'component':comp}
for name,schema,title in [('theme',theme,'记账主题草案 0.1'),('component',component_file,'独立统计组件 0.1'),('project',project,'主题工坊工程 0.1')]:
    schema={'$schema':'https://json-schema.org/draft/2020-12/schema','title':title,**schema}
    (R/(name+'.schema.json')).write_text(json.dumps(schema,ensure_ascii=False,indent=2),encoding='utf-8')
print('Wrote theme, component and project schemas')
