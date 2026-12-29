package com.cxincx.jz.ui;

import android.content.Context;
import android.graphics.*;
import android.graphics.drawable.GradientDrawable;
import android.view.*;
import android.widget.*;
import com.google.gson.*;
import java.util.*;

/** Shared native module contract. Rows are supplied by existing account/home models. */
public final class ThemeModules {
    static final JsonObject SPEC=JsonParser.parseString(ModuleSpec.JSON).getAsJsonObject();
    private ThemeModules() {}
    public static boolean enabled(ThemePackage t,String page){return t!=null&&(t.page(page).has("modules")||"accounts".equals(page)&&!t.page(page).get("sections").toString().equals("[\"netWorth\",\"accounts\",\"liabilities\"]"));}
    static JsonObject config(ThemePackage t,String page,String key){
        JsonObject spec=SPEC.getAsJsonObject(page).getAsJsonObject(key),x=ThemePackage.obj(ThemePackage.obj(t.page(page),"modules"),key),r=new JsonObject();
        r.add("title",spec.get("title"));r.add("layout",spec.get("layout"));r.add("fields",spec.getAsJsonArray("defaults").deepCopy());r.add("labels",spec.getAsJsonObject("fields").deepCopy());
        r.addProperty("limit","recentBills".equals(key)?6:20);r.addProperty("columns","quickEntry".equals(key)?4:2);for(String b:new String[]{"titleVisible","showHeader","showIcons"})r.addProperty(b,true);
        JsonObject style=new JsonObject();style.addProperty("background","surface");style.addProperty("radius",t.shape("radius"));style.addProperty("padding",12);style.addProperty("gap",8);style.addProperty("borderWidth",t.shape("borderWidth"));style.addProperty("titleSize",16);style.addProperty("bodySize",t.font("bodySize"));style.addProperty("amountSize",t.font("amountSize"));style.addProperty("align","quickEntry".equals(key)?"center":"start");r.add("style",style);
        for(Map.Entry<String,JsonElement> e:x.entrySet())if("style".equals(e.getKey())||"labels".equals(e.getKey())){for(Map.Entry<String,JsonElement> v:e.getValue().getAsJsonObject().entrySet())r.getAsJsonObject(e.getKey()).add(v.getKey(),v.getValue().deepCopy());}else r.add(e.getKey(),e.getValue().deepCopy());return r;
    }
    static void validate(JsonObject theme,List<String> errors){
        JsonObject pages=ThemePackage.obj(theme,"pages");boolean advanced=false;
        for(Map.Entry<String,JsonElement> page:SPEC.entrySet()){
            JsonObject p=ThemePackage.obj(pages,page.getKey());if(!p.has("modules"))continue;advanced=true;JsonElement raw=p.get("modules");
            if(!raw.isJsonObject()){errors.add(page.getKey()+".modules：需要对象");continue;}
            for(Map.Entry<String,JsonElement> module:raw.getAsJsonObject().entrySet()){
                String path=page.getKey()+".modules."+module.getKey();JsonObject defs=page.getValue().getAsJsonObject();if(!defs.has(module.getKey())||!module.getValue().isJsonObject()){errors.add(path+"：不支持的模块");continue;}
                JsonObject x=module.getValue().getAsJsonObject(),spec=defs.getAsJsonObject(module.getKey());
                for(Map.Entry<String,JsonElement> e:x.entrySet())try{
                    String k=e.getKey();JsonElement v=e.getValue();
                    if("title".equals(k))text(v,40);
                    else if("layout".equals(k)){if(!spec.getAsJsonArray("layouts").contains(v))throw new IllegalArgumentException();}
                    else if("fields".equals(k)){if(!v.isJsonArray()||v.getAsJsonArray().size()==0)throw new IllegalArgumentException();Set<String> seen=new HashSet<>();for(JsonElement f:v.getAsJsonArray())if(!f.isJsonPrimitive()||!f.getAsJsonPrimitive().isString()||!spec.getAsJsonObject("fields").has(f.getAsString())||!seen.add(f.getAsString()))throw new IllegalArgumentException();}
                    else if("labels".equals(k)){if(!v.isJsonObject())throw new IllegalArgumentException();for(Map.Entry<String,JsonElement> label:v.getAsJsonObject().entrySet()){if(!spec.getAsJsonObject("fields").has(label.getKey()))throw new IllegalArgumentException();text(label.getValue(),24);}}
                    else if("limit".equals(k))number(v,1,50,true);else if("columns".equals(k))number(v,1,4,true);
                    else if(Arrays.asList("titleVisible","showHeader","showIcons").contains(k)){if(!v.isJsonPrimitive()||!v.getAsJsonPrimitive().isBoolean())throw new IllegalArgumentException();}
                    else if("style".equals(k)){if(!v.isJsonObject())throw new IllegalArgumentException();for(Map.Entry<String,JsonElement> st:v.getAsJsonObject().entrySet()){String n=st.getKey();JsonElement value=st.getValue();switch(n){case "background":choice(value,"background","surface","soft","none");break;case "align":choice(value,"start","center","end");break;case "radius":case "padding":number(value,0,24,false);break;case "gap":number(value,0,20,false);break;case "borderWidth":number(value,0,2,false);break;case "titleSize":number(value,12,22,false);break;case "bodySize":number(value,11,16,false);break;case "amountSize":number(value,12,18,false);break;default:throw new IllegalArgumentException();}}}
                    else throw new IllegalArgumentException();
                }catch(RuntimeException invalid){errors.add(path+"."+e.getKey()+"：无效的内容、布局或样式");}
            }
        }
        JsonObject accounts=ThemePackage.obj(pages,"accounts"),navigation=ThemePackage.obj(theme,"navigation");
        advanced|=accounts.has("sections")&&!accounts.get("sections").toString().equals("[\"netWorth\",\"accounts\",\"liabilities\"]");
        if(navigation.has("style")){try{choice(navigation.get("style"),"floating","standard");}catch(RuntimeException e){errors.add("navigation.style：不支持的样式");}advanced=true;}
        if(advanced&&!"android-native-0.2".equals(ThemePackage.str(ThemePackage.obj(theme,"compatibility"),"nativeProfile")))errors.add("accounts.sections/modules/navigation.style：需要 android-native-0.2 引擎");
    }
    private static void text(JsonElement v,int max){if(!v.isJsonPrimitive()||!v.getAsJsonPrimitive().isString()||v.getAsString().trim().isEmpty()||v.getAsString().length()>max)throw new IllegalArgumentException();}
    private static void choice(JsonElement v,String... values){if(!v.isJsonPrimitive()||!v.getAsJsonPrimitive().isString()||!Arrays.asList(values).contains(v.getAsString()))throw new IllegalArgumentException();}
    private static void number(JsonElement v,double min,double max,boolean integer){if(!v.isJsonPrimitive()||!v.getAsJsonPrimitive().isNumber())throw new IllegalArgumentException();double n=v.getAsDouble();if(Double.isNaN(n)||Double.isInfinite(n)||n<min||n>max||integer&&n!=Math.rint(n))throw new IllegalArgumentException();}

    public static final class Row {
        public final Map<String,CharSequence> values=new LinkedHashMap<>();public Runnable action;public View icon;public double progress=Double.NaN;
        public Row put(String key,CharSequence value){values.put(key,value==null?"":value);return this;}
    }
    private static final Set<String> MONEY=new HashSet<>(Arrays.asList("income","expense","net","netWorth","assets","liabilities","amount","balance","used","total","remaining","percent","detail"));
    public static View render(Context c,ThemePackage theme,String page,String key,List<Row> data,boolean hidden){return new Render(c,theme,config(theme,page,key),key,hidden).build(data);}
    private static final class Render {
        final Context c;final UiThemes.Palette p;final JsonObject config,style;final String key,layout,font;final boolean hidden;
        Render(Context c,ThemePackage theme,JsonObject config,String key,boolean hidden){this.c=c;this.p=UiThemes.palette(c);this.config=config;this.style=config.getAsJsonObject("style");this.key=key;this.hidden=hidden;this.font=ThemePackage.str(ThemePackage.obj(theme.section("tokens"),"typography"),"font");layout=config.get("layout").getAsString();}
        int dp(float v){return UiThemes.dp(c,v);}float n(String k){return style.get(k).getAsFloat();}LinearLayout col(){LinearLayout x=new LinearLayout(c);x.setOrientation(1);return x;}
        TextView text(CharSequence value,boolean amount){TextView v=UiThemes.text(c,"",n(amount?"amountSize":"bodySize"),p.ink);v.setText(value);v.setTypeface("serif".equals(font)?Typeface.SERIF:Typeface.create("rounded".equals(font)?"sans-serif-rounded":"sans-serif",Typeface.NORMAL));v.setGravity("center".equals(style.get("align").getAsString())?Gravity.CENTER:"end".equals(style.get("align").getAsString())?Gravity.END:Gravity.START);v.setPadding(dp(4),dp(5),dp(4),dp(5));return v;}
        CharSequence value(Row row,String field){return hidden&&MONEY.contains(field)?"•••":row.values.containsKey(field)?row.values.get(field):"—";}
        String label(String field){return config.getAsJsonObject("labels").get(field).getAsString();}
        void click(View view,Row row){if(row.action!=null){view.setOnClickListener(v->row.action.run());view.setFocusable(true);}}
        View build(List<Row> source){
            LinearLayout box=col();box.setTag(com.cxincx.jz.R.id.ui_module_style,true);int padding=dp(n("padding"));box.setPadding(padding,padding,padding,padding);
            String token=style.get("background").getAsString();int background="none".equals(token)?Color.TRANSPARENT:"surface".equals(token)?p.panel:"soft".equals(token)?p.soft:p.bg;
            GradientDrawable bg=UiThemes.shape(c,background,n("radius"),false);bg.setStroke(dp(n("borderWidth")),p.edge);box.setBackground(bg);
            LinearLayout.LayoutParams outer=new LinearLayout.LayoutParams(-1,-2);outer.bottomMargin=dp(n("gap"));box.setLayoutParams(outer);
            if(config.get("titleVisible").getAsBoolean()){TextView title=text(config.get("title").getAsString(),false);title.setTextSize(n("titleSize"));title.setTypeface(title.getTypeface(),Typeface.BOLD);box.addView(title);}
            List<Row> rows=source.subList(0,Math.min(source.size(),config.get("limit").getAsInt()));List<String> fields=new ArrayList<>();for(JsonElement f:config.getAsJsonArray("fields"))fields.add(f.getAsString());
            if(rows.isEmpty()){box.addView(text("暂无数据",false));return box;}
            if("balance".equals(key)||"netWorth".equals(key)){
                List<View> cells=new ArrayList<>();for(String field:fields){LinearLayout cell=col();cell.addView(text(label(field),false));TextView amount=text(value(rows.get(0),field),true);amount.setTextColor("income".equals(field)?p.income:"expense".equals(field)?p.expense:p.ink);cell.addView(amount);cells.add(cell);}grid(box,cells,"list".equals(layout)?1:"row".equals(layout)?fields.size():config.get("columns").getAsInt());return box;
            }
            if("quickEntry".equals(key)){List<View> buttons=new ArrayList<>();for(Row row:rows){String action=row.values.get("action").toString();if(!fields.contains(action))continue;TextView button=text(label(action),false);button.setGravity("center".equals(style.get("align").getAsString())?Gravity.CENTER:"end".equals(style.get("align").getAsString())?Gravity.END|Gravity.CENTER_VERTICAL:Gravity.START|Gravity.CENTER_VERTICAL);button.setMinHeight(dp(48));if(config.get("showIcons").getAsBoolean()){android.graphics.drawable.Drawable icon=UiPackageStyle.icon(c,"entry".equals(action)?"add":"statistics".equals(action)?"statistics":action,p.accent);if(icon!=null){icon.setBounds(0,0,dp(20),dp(20));button.setCompoundDrawables(null,icon,null,null);}}click(button,row);buttons.add(button);}grid(box,buttons,"list".equals(layout)?1:"row".equals(layout)?buttons.size():config.get("columns").getAsInt());return box;}
            if("table".equals(layout)){
                HorizontalScrollView scroll=new HorizontalScrollView(c);LinearLayout table=col();scroll.setFillViewport(true);scroll.addView(table);box.addView(scroll);
                if(config.get("showHeader").getAsBoolean()){LinearLayout head=new LinearLayout(c);head.setBackgroundColor(p.soft);for(String field:fields)head.addView(text(label(field),false),new LinearLayout.LayoutParams(dp(100),-2,1));table.addView(head);}
                for(Row row:rows){LinearLayout line=new LinearLayout(c);for(String field:fields)line.addView(text(value(row,field),MONEY.contains(field)),new LinearLayout.LayoutParams(dp(100),-2,1));click(line,row);table.addView(line);}return box;
            }
            List<View> cells=new ArrayList<>();for(Row row:rows){
                if("list".equals(layout)){
                    LinearLayout line=new LinearLayout(c);line.setGravity(Gravity.CENTER_VERTICAL);line.setMinimumHeight(dp(52));line.setPadding(dp(3),dp(4),dp(3),dp(4));
                    if(config.get("showIcons").getAsBoolean()&&row.icon!=null){UiThemes.remove(row.icon);LinearLayout.LayoutParams image=new LinearLayout.LayoutParams(dp(22),dp(22));image.rightMargin=dp(8);line.addView(row.icon,image);}
                    LinearLayout copy=col(),primary=new LinearLayout(c);primary.setBaselineAligned(false);for(int i=0;i<Math.min(2,fields.size());i++){String field=fields.get(i);primary.addView(text(value(row,field),MONEY.contains(field)&&!"detail".equals(field)),new LinearLayout.LayoutParams(i==0?0:-2,-2,i==0?1:0));}copy.addView(primary);
                    if(fields.size()>2){android.text.SpannableStringBuilder secondary=new android.text.SpannableStringBuilder();for(int i=2;i<fields.size();i++){if(i>2)secondary.append(" · ");secondary.append(value(row,fields.get(i)));}TextView meta=text(secondary,false);meta.setTextColor(p.muted);meta.setMaxLines(3);meta.setEllipsize(android.text.TextUtils.TruncateAt.END);copy.addView(meta);}
                    line.addView(copy,new LinearLayout.LayoutParams(0,-2,1));click(line,row);cells.add(line);continue;
                }
                LinearLayout cell=col();int gap=dp(n("gap"));cell.setPadding(gap/2,gap/2,gap/2,gap/2);if("cards".equals(layout))cell.setBackground(UiThemes.shape(c,p.soft,n("radius"),false));if(config.get("showIcons").getAsBoolean()&&row.icon!=null){UiThemes.remove(row.icon);cell.addView(row.icon,new LinearLayout.LayoutParams(dp(22),dp(22)));}
                for(String field:fields){TextView v=text(value(row,field),MONEY.contains(field)&&!"detail".equals(field));if(!Arrays.asList("name","category","merchant").contains(field))v.setContentDescription(label(field)+"："+v.getText());cell.addView(v);}
                if(!hidden&&("progress".equals(layout)||"ring".equals(layout))){View progress="ring".equals(layout)?new Ring(c,row.progress,p.accent):bar(row.progress);cell.addView(progress,new LinearLayout.LayoutParams(-1,dp("ring".equals(layout)?76:8)));}
                cell.setMinimumHeight(dp(44));click(cell,row);cells.add(cell);
            }grid(box,cells,"cards".equals(layout)?config.get("columns").getAsInt():1);return box;
        }
        View bar(double value){ProgressBar bar=new ProgressBar(c,null,android.R.attr.progressBarStyleHorizontal);bar.setProgressTintList(android.content.res.ColorStateList.valueOf(p.accent));bar.setMax(1000);bar.setProgress(Double.isNaN(value)?0:(int)Math.max(0,Math.min(1000,value*10)));return bar;}
        void grid(LinearLayout host,List<View> cells,int columns){columns=Math.max(1,columns);LinearLayout row=null;for(int i=0;i<cells.size();i++){if(i%columns==0){row=new LinearLayout(c);row.setBaselineAligned(false);host.addView(row);}LinearLayout.LayoutParams lp=new LinearLayout.LayoutParams(0,-2,1);lp.setMargins(dp(2),dp(2),dp(2),dp(2));row.addView(cells.get(i),lp);}if(row!=null)for(int i=cells.size()%columns;i>0&&i<columns;i++)row.addView(new View(c),new LinearLayout.LayoutParams(0,1,1));}
    }
    static final class Ring extends View {
        final double value;final int color;final Paint paint=new Paint(Paint.ANTI_ALIAS_FLAG);
        Ring(Context c,double value,int color){super(c);this.value=value;this.color=color;}
        @Override protected void onDraw(Canvas c){float size=Math.min(getWidth(),getHeight())-12,x=(getWidth()-size)/2,y=6;paint.setStyle(Paint.Style.STROKE);paint.setStrokeWidth(UiThemes.dp(getContext(),6));paint.setColor((color&0xffffff)|0x22000000);c.drawOval(x,y,x+size,y+size,paint);paint.setColor(color);c.drawArc(x,y,x+size,y+size,-90,Double.isNaN(value)?0:(float)Math.max(0,Math.min(360,value*3.6)),false,paint);}
    }
}
