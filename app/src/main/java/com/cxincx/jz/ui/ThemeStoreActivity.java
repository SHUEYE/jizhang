package com.cxincx.jz.ui;

import android.content.Intent;
import android.graphics.BitmapFactory;
import android.graphics.Typeface;
import android.os.Bundle;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.cxincx.jz.R;
import com.cxincx.jz.detail.DetailCreateActivity;
import com.cxincx.jz.detail.DetailListActivity;
import com.cxincx.jz.main.MainActivity;
import com.cxincx.jz.setting.backup.BackupActivity;
import com.cxincx.jz.setting.export.ExportImportHomeActivity;
import com.google.android.material.appbar.MaterialToolbar;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.google.android.material.dialog.MaterialAlertDialogBuilder;
import com.google.android.material.materialswitch.MaterialSwitch;
import java.io.IOException;
import java.io.InputStream;

/** Local, native theme catalog. Applying a layout never replaces or reinitializes ledger data. */
public final class ThemeStoreActivity extends AppCompatActivity {
    private LinearLayout list;
    private ScrollView scrollView;
    private ThemeImportViewModel imports;
    private java.util.List<ThemePackage> imported=new java.util.ArrayList<>();
    private static final int IMPORT_THEME=6241;
    private boolean mine;
    private boolean firstResume=true;
    private UiThemes.Palette palette;
    private static final String[] PAGES={"home","bills","accounts","stats","entry","recognition_top","recognition_bottom"};
    private static final String[] PAGE_NAMES={"首页","账单","账户","统计","记账","顶部卡片","底部卡片"};
    @Override public void onCreate(Bundle state){UiThemes.overlay(this);super.onCreate(state);if(state!=null)mine=state.getBoolean("mine");imports=new androidx.lifecycle.ViewModelProvider(this).get(ThemeImportViewModel.class);
        imports.themes.observe(this,values->{imported=values;render();});
        imports.events.observe(this,event->{if(event==null||event.serial<=imports.consumed)return;imports.consumed=event.serial;if("error".equals(event.type)){new MaterialAlertDialogBuilder(this).setTitle("主题未导入").setMessage(event.message+"\n当前主题保持不变。").setPositiveButton("知道了",null).show();}
            else if("preview".equals(event.type))importPreview(event.key);
            else if("apply".equals(event.type)){if(!applyTheme(event.key))return;render();Toast.makeText(this,"主题已导入并应用",Toast.LENGTH_SHORT).show();}
            else {if("changed".equals(event.type))UiThemes.notifyChange();render();Toast.makeText(this,event.message==null?"已加入主题商店":event.message,Toast.LENGTH_SHORT).show();}});
        render();imports.refresh();if(state!=null&&imports.pending!=null)getWindow().getDecorView().post(()->importPreview(imports.pending));}
    @Override protected void onSaveInstanceState(Bundle out){super.onSaveInstanceState(out);out.putBoolean("mine",mine);}
    @Override public void onResume(){super.onResume();if(firstResume){firstResume=false;return;}if(list!=null)render();}
    private LinearLayout column(){LinearLayout l=new LinearLayout(this);l.setOrientation(LinearLayout.VERTICAL);return l;}
    private int dp(float n){return UiThemes.dp(this,n);}
    private LinearLayout.LayoutParams lp(int w,int h){return new LinearLayout.LayoutParams(w<0?w:dp(w),h<0?h:dp(h));}
    private TextView text(String value,float size,int color){return UiThemes.text(this,value,size,color);}
    private TextView button(String label,boolean primary,View.OnClickListener click){TextView t=text(label,13,primary?palette.onAccent:palette.accent);t.setGravity(Gravity.CENTER);t.setPadding(dp(14),dp(11),dp(14),dp(11));t.setMinHeight(dp(44));t.setBackground(UiThemes.shape(this,primary?palette.accent:palette.soft,10,false));t.setOnClickListener(click);return t;}
    private void gap(LinearLayout l,int n){l.addView(new View(this),lp(1,n));}
    private void render(){
        final int previousScroll=scrollView==null?0:scrollView.getScrollY();
        UiThemes.overlay(this);palette=UiThemes.palette(this);UiNavigation.systemBars(this);LinearLayout root=column();root.setBackgroundColor(palette.bg);root.setPadding(0,statusInset(),0,bottomInset());
        MaterialToolbar bar=new MaterialToolbar(this);bar.setTitle("主题商店");bar.setSubtitle("内置主题与本地创作");bar.getMenu().add("导入主题").setShowAsAction(android.view.MenuItem.SHOW_AS_ACTION_IF_ROOM);bar.setOnMenuItemClickListener(item->{pickTheme();return true;});bar.setNavigationIcon(R.drawable.ic_action_back);bar.setNavigationIconTint(palette.ink);bar.setNavigationOnClickListener(v->finish());bar.setTitleTextColor(palette.ink);bar.setSubtitleTextColor(palette.muted);root.addView(bar,lp(-1,64));
        ScrollView scroll=new ScrollView(this);scrollView=scroll;scroll.setFillViewport(true);list=column();list.setPadding(dp(18),dp(12),dp(18),dp(24));scroll.addView(list);root.addView(scroll,new LinearLayout.LayoutParams(-1,0,1));setContentView(root);
        String trial=UiThemes.trial();if(trial!=null){LinearLayout banner=column();banner.setPadding(dp(14),dp(12),dp(14),dp(12));banner.setBackground(UiThemes.shape(this,palette.soft,12,false));banner.addView(text("正在试用「"+UiThemes.name(trial)+"」",14,palette.ink));gap(banner,8);LinearLayout actions=new LinearLayout(this);actions.addView(button("应用主题",true,v->{applyTheme(trial);render();}),new LinearLayout.LayoutParams(0,-2,1));TextView cancel=button("结束试用",false,v->{UiThemes.cancelTrial();render();});LinearLayout.LayoutParams c=new LinearLayout.LayoutParams(0,-2,1);c.leftMargin=dp(8);actions.addView(cancel,c);banner.addView(actions);list.addView(banner);gap(list,18);}
        TextView heading=text("换一种记账的感觉",23,palette.ink);heading.setTypeface(null,Typeface.BOLD);list.addView(heading);gap(list,5);list.addView(text("三套内置布局，也可导入工坊制作的主题。",12,palette.muted));gap(list,17);
        LinearLayout tabs=new LinearLayout(this);for(int i=0;i<2;i++){final boolean target=i==1;TextView t=button(i==0?"发现主题":"我的收藏",mine==target,v->{if(mine!=target&&scrollView!=null)scrollView.scrollTo(0,0);mine=target;render();});LinearLayout.LayoutParams p=new LinearLayout.LayoutParams(0,-2,1);if(i>0)p.leftMargin=dp(8);tabs.addView(t,p);}list.addView(tabs);gap(list,16);
        java.util.List<UiThemeCatalog.Entry> catalog=UiThemeCatalog.entries(this,imported,mine);
        for(UiThemeCatalog.Entry entry:catalog){list.addView(themeCard(entry));gap(list,14);}
        if(catalog.isEmpty()){
            TextView empty=text(mine?"还没有收藏的主题":"暂无主题，可从右上角导入。",14,palette.muted);
            empty.setPadding(dp(10),dp(28),dp(10),dp(28));empty.setGravity(Gravity.CENTER);list.addView(empty);
        }

        scroll.post(()->scroll.scrollTo(0,previousScroll));
    }
    private boolean applyTheme(String id){try{UiThemes.apply(this,id);return true;}catch(RuntimeException e){new MaterialAlertDialogBuilder(this).setTitle("无法应用主题").setMessage(e.getMessage()).setPositiveButton("知道了",null).show();return false;}}
    private void pickTheme(){if(Boolean.TRUE.equals(imports.busy.getValue())){Toast.makeText(this,"正在处理主题，请稍候",Toast.LENGTH_SHORT).show();return;}Intent intent=new Intent(Intent.ACTION_OPEN_DOCUMENT).setType("*/*").addCategory(Intent.CATEGORY_OPENABLE);startActivityForResult(intent,IMPORT_THEME);}
    @Override protected void onActivityResult(int request,int result,Intent data){super.onActivityResult(request,result,data);if(request==IMPORT_THEME&&result==RESULT_OK&&data!=null&&data.getData()!=null)imports.open(data.getData());}
    private void importPreview(String key){if(ThemePackages.get(this,key)!=null)packageDetails(key,true);}
    private void packageDetails(String key,boolean pending){ThemePackage t=ThemePackages.get(this,key);if(t==null){Toast.makeText(this,"主题文件已失效，请重新导入",Toast.LENGTH_SHORT).show();return;}String info=t.author+" · "+t.version+" · "+t.license+"\n"+t.description+"\n\n格式、图标、组件组合与基础对比度检查通过。\n使用当前账本进行原生预览。";ThemePackage old=ThemePackages.get(this,t.id);if(pending&&old!=null)info+="\n同标识主题将更新，保留上一版供恢复。";
        MaterialAlertDialogBuilder details=new MaterialAlertDialogBuilder(this).setTitle(t.name).setMessage(info).setNeutralButton("预览页面",(d,w)->choosePreview(key)).setPositiveButton(pending?"导入并应用":"使用",(d,w)->{if(pending)imports.install(key,true);else{applyTheme(key);render();}}).setNegativeButton(pending?"仅导入":"关闭",(d,w)->{if(pending)imports.install(key,false);});
        details.show();}
    private void choosePreview(String key){
        ThemePackage theme=ThemePackages.get(this,key);boolean previous=theme!=null&&!key.startsWith("preview:")&&ThemePackages.hasPrevious(this,theme.id);
        String[] labels=previous?java.util.Arrays.copyOf(PAGE_NAMES,PAGE_NAMES.length+1):PAGE_NAMES;
        if(previous)labels[PAGE_NAMES.length]="恢复上一版";
        new MaterialAlertDialogBuilder(this).setTitle(previous?"预览与版本":"选择原生预览页面").setItems(labels,(dialog,which)->{
            if(which==PAGE_NAMES.length){new MaterialAlertDialogBuilder(this).setTitle("恢复上一版主题？").setMessage("将恢复该主题上次保存的配置，账本数据保留。").setNegativeButton("取消",null).setPositiveButton("恢复",(confirm,index)->imports.restore(theme.id)).show();return;}
            UiThemes.beginTrial(key);if(which>=5){UiAutoDashboard.preview(this,which==5);return;}
            Intent intent=which==4?new Intent(this,DetailCreateActivity.class):new Intent(this,MainActivity.class).addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP|Intent.FLAG_ACTIVITY_SINGLE_TOP).putExtra("UI_PREVIEW_PAGE",PAGES[which]);startActivity(intent);
        }).setNegativeButton("返回",(d,w)->packageDetails(key,key.startsWith("preview:"))).show();
    }
    private View themeCard(UiThemeCatalog.Entry entry){
        String id=entry.key;boolean active=UiThemes.selected(this).equals(id);
        LinearLayout card=column();card.setBackground(UiThemes.shape(this,palette.panel,16,true));card.setPadding(dp(14),dp(15),dp(14),dp(12));
        View.OnClickListener inspect=v->{if(entry.theme==null)details(id);else packageDetails(id,false);};
        card.setOnClickListener(inspect);card.setContentDescription(entry.name()+" · 查看预览");
        LinearLayout info=new LinearLayout(this);LinearLayout copy=column();
        TextView name=text(entry.name(),20,palette.ink);name.setTypeface(null,Typeface.BOLD);name.setOnClickListener(inspect);copy.addView(name);gap(copy,4);
        copy.addView(text(entry.theme==null?description(id):"五个页面 · 上下识别卡片",11,palette.muted));info.addView(copy,new LinearLayout.LayoutParams(0,-2,1));
        TextView status=text(active?"使用中":entry.theme==null?"内置":"导入",11,palette.accent);status.setPadding(dp(9),dp(6),dp(9),dp(6));status.setBackground(UiThemes.shape(this,palette.soft,6,false));info.addView(status);card.addView(info);gap(card,12);
        LinearLayout previews=new LinearLayout(this);
        for(String page:new String[]{"home","stats"}){
            View cover=entry.theme==null?preview(id,page):new UiThemeCover(this,entry.theme,"stats".equals(page));
            cover.setOnClickListener(inspect);LinearLayout.LayoutParams params=new LinearLayout.LayoutParams(0,dp(180),1);params.setMargins(dp(4),0,dp(4),0);previews.addView(cover,params);
        }
        card.addView(previews);gap(card,10);LinearLayout actions=new LinearLayout(this);
        TextView favorite=button(UiThemes.isFavorite(this,entry.favoriteKey())?"★ 已收藏":"☆ 收藏",false,v->{UiThemes.favorite(this,entry.favoriteKey());render();});favorite.setContentDescription(entry.name()+" · 收藏");
        actions.addView(favorite,new LinearLayout.LayoutParams(0,-2,1));
        TextView use=button(active?"使用中":"使用",true,v->{if(applyTheme(id)){render();Toast.makeText(this,"已使用「"+entry.name()+"」",Toast.LENGTH_SHORT).show();}});use.setEnabled(!active);use.setAlpha(active?.65f:1f);use.setContentDescription(entry.name()+" · "+(active?"使用中":"使用"));
        LinearLayout.LayoutParams useParams=new LinearLayout.LayoutParams(0,-2,1.3f);useParams.setMargins(dp(7),0,dp(7),0);actions.addView(use,useParams);
        TextView delete=button("删除",false,v->deleteTheme(entry));delete.setTextColor(palette.expense);delete.setContentDescription(entry.name()+" · 删除");actions.addView(delete,new LinearLayout.LayoutParams(0,-2,1));card.addView(actions);return card;
    }
    private void deleteTheme(UiThemeCatalog.Entry entry){
        String message=entry.theme==null?"内置主题将从列表隐藏，账本数据保留。删除正在使用的主题后回到默认留白；以后可通过导入主题文件重新添加。":"删除此主题文件，账本数据保留。正在使用时将回到默认留白。";
        new MaterialAlertDialogBuilder(this).setTitle("删除「"+entry.name()+"」？").setMessage(message).setNegativeButton("取消",null).setPositiveButton("删除",(d,w)->{
            if(entry.theme==null){UiThemeCatalog.hideBuiltin(this,entry.key);render();}else imports.remove(entry.key);
        }).show();
    }
    private ImageView preview(String id,String page){return preview(id,page,180);}
    private ImageView preview(String id,String page,int height){ImageView image=new ImageView(this);image.setScaleType(ImageView.ScaleType.FIT_CENTER);image.setBackground(UiThemes.shape(this,palette.soft,8,false));image.setContentDescription(UiThemes.name(id)+PAGE_NAMES[java.util.Arrays.asList(PAGES).indexOf(page)]+"界面预览");UiPreviewBitmaps.load(this,image,id,page,height);return image;}
    private void details(String id){
        BottomSheetDialog dialog=new BottomSheetDialog(this);ScrollView scroll=new ScrollView(this);LinearLayout body=column();body.setPadding(dp(20),dp(20),dp(20),dp(24));scroll.addView(body);body.addView(text(UiThemes.name(id),23,palette.ink));gap(body,6);body.addView(text(description(id)+" · 首页 / 账单 / 账户 / 统计 / 记账 / 识别卡片",11,palette.muted));gap(body,13);
        final int[] selected={0};LinearLayout picker=new LinearLayout(this);ImageView image=preview(id,PAGES[0],340);TextView[] tabs=new TextView[PAGES.length];for(int i=0;i<PAGES.length;i++){final int index=i;tabs[i]=button(PAGE_NAMES[i],false,v->{selected[0]=index;loadImage(image,id,PAGES[index]);for(int k=0;k<PAGES.length;k++)tabs[k].setAlpha(k==index?1:.55f);});tabs[i].setTextSize(11);tabs[i].setPadding(dp(2),dp(8),dp(2),dp(8));tabs[i].setAlpha(i==0?1:.55f);LinearLayout.LayoutParams p=new LinearLayout.LayoutParams(0,-2,1);p.setMargins(dp(2),0,dp(2),0);picker.addView(tabs[i],p);}body.addView(picker);gap(body,10);body.addView(image,lp(-1,340));gap(body,10);
        TextView features=text("支出、收入、转账、借贷及附加字段保留。\n卡片样式："+UiCardPreferences.name(id,0)+" / "+UiCardPreferences.name(id,1)+"，在自动记账中分别选择顶部和底部。",12,palette.muted);features.setLineSpacing(dp(4),1);body.addView(features);gap(body,17);
        body.addView(button("在应用中试用当前页面",false,v->{dialog.dismiss();UiThemes.beginTrial(id);if(selected[0]>=5){UiAutoDashboard.preview(this,selected[0]==5);render();return;}Intent intent;if(selected[0]==4)intent=new Intent(this,DetailCreateActivity.class);else{intent=new Intent(this,MainActivity.class);intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP|Intent.FLAG_ACTIVITY_SINGLE_TOP);intent.putExtra("UI_PREVIEW_PAGE",PAGES[selected[0]]);}startActivity(intent);}),lp(-1,-2));gap(body,9);
        body.addView(button("应用「"+UiThemes.name(id)+"」",true,v->{if(!applyTheme(id))return;dialog.dismiss();render();Toast.makeText(this,"已应用「"+UiThemes.name(id)+"」",Toast.LENGTH_SHORT).show();}),lp(-1,-2));dialog.setContentView(scroll);dialog.show();
    }
    private void loadImage(ImageView image,String id,String page){Object size=image.getTag(R.id.ui_image_height);UiPreviewBitmaps.load(this,image,id,page,size instanceof Integer?(Integer)size:340);image.setContentDescription(UiThemes.name(id)+" · "+page);}

    public static String description(String id){return "grid".equals(id)?"模块工作台 · 轻快几何":"rail".equals(id)?"纵向账簿 · 顶部导航":"原生列表 · 连续留白";}
    private int statusInset(){int id=getResources().getIdentifier("status_bar_height","dimen","android");return id==0?0:getResources().getDimensionPixelSize(id);}
    private int bottomInset(){int id=getResources().getIdentifier("navigation_bar_height","dimen","android");return id==0?0:getResources().getDimensionPixelSize(id);}
}
