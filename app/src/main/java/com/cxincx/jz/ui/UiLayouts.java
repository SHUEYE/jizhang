package com.cxincx.jz.ui;

import android.content.Context;
import android.content.Intent;
import android.graphics.Typeface;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.GridLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.cxincx.jz.R;
import com.cxincx.jz.account.AccountFragment;
import com.cxincx.jz.chart.ChartFragment;
import com.cxincx.jz.chart.vm.ChartViewModel;
import com.cxincx.jz.detail.DetailCreateActivity;
import com.cxincx.jz.detail.DetailListActivity;
import com.cxincx.jz.entity.ItemTypeEntity;
import com.cxincx.jz.widget.keyboard.KeyboardWidget;
import com.google.android.material.button.MaterialButton;
import com.cxincx.jz.main.home.HomeFragment;
import com.google.android.material.card.MaterialCardView;

/** Rearranges the original bound views: listeners, visibility rules and ViewModels stay intact. */
public final class UiLayouts {
    private UiLayouts(){}
    private static LinearLayout vertical(Context c){LinearLayout l=new LinearLayout(c);l.setOrientation(LinearLayout.VERTICAL);return l;}
    private static void margin(View v,int top){ViewGroup.LayoutParams p=v.getLayoutParams();if(p instanceof ViewGroup.MarginLayoutParams){((ViewGroup.MarginLayoutParams)p).topMargin=UiThemes.dp(v.getContext(),top);v.setLayoutParams(p);}}
    private static void text(TextView t,UiThemes.Palette p,boolean amount){t.setTextColor(amount?p.ink:p.muted);t.setTextSize(p.imported==null?(amount?16:11):p.imported.font(amount?"amountSize":"captionSize"));}
    private static void prepareCover(MaterialCardView card,View content,View image,UiThemes.Palette p){
        boolean cover=UiThemes.prefs(card.getContext()).getBoolean("covers",false);
        image.setVisibility(cover?View.VISIBLE:View.GONE);
        for(int i=0;i<card.getChildCount();i++){View v=card.getChildAt(i);if(v.getClass()==View.class)v.setVisibility(cover?View.VISIBLE:View.GONE);}
        card.setCardElevation(0);card.setRadius(UiThemes.dp(card.getContext(),p.radius));card.setCardBackgroundColor("grid".equals(p.id)?p.bg:p.bg);card.setStrokeWidth(0);
        ViewGroup.LayoutParams cp=content.getLayoutParams();cp.width=-1;cp.height=-2;if(cp instanceof ViewGroup.MarginLayoutParams)((ViewGroup.MarginLayoutParams)cp).topMargin=0;content.setLayoutParams(cp);
        ViewGroup.LayoutParams p0=card.getLayoutParams();p0.height=-2;card.setLayoutParams(p0);
        content.setBackground(cover?UiThemes.shape(card.getContext(),(p.bg&0x00ffffff)|0xed000000,p.radius,false):null);
    }
    private static LinearLayout numericColumn(Context c,TextView label,TextView number,TextView decimal,UiThemes.Palette p){
        UiThemes.remove(label);UiThemes.remove(number);UiThemes.remove(decimal);
        LinearLayout col=vertical(c);col.setGravity(Gravity.CENTER_VERTICAL);col.setPadding(UiThemes.dp(c,4),UiThemes.dp(c,8),UiThemes.dp(c,4),UiThemes.dp(c,8));
        text(label,p,false);text(number,p,true);label.setMaxLines(1);number.setMaxLines(1);col.addView(label,new LinearLayout.LayoutParams(-1,-2));
        LinearLayout value=new LinearLayout(c);value.setGravity(Gravity.CENTER_VERTICAL);value.addView(number,new LinearLayout.LayoutParams(-2,-2));if(decimal!=null){text(decimal,p,true);decimal.setTextSize(13);value.addView(decimal,new LinearLayout.LayoutParams(-2,-2));}col.addView(value,new LinearLayout.LayoutParams(-1,-2));return col;
    }
    public static void home(HomeFragment f){
        if(f.mBinding==null)return;f.mBinding.getRoot().setTag(R.id.ui_nav_host,"home");Context c=f.requireContext();UiThemes.Palette p=UiThemes.palette(c);
        if(UiTabBar.floating(c))f.mBinding.fab.setVisibility(View.GONE);
        prepareCover(f.mBinding.cardTop,f.mBinding.layoutTop,f.mBinding.imgTop,p);
        f.mBinding.homeSettingTip.getRoot().setVisibility(View.GONE);
        TextView[] labels={f.mBinding.tvTitle2,f.mBinding.tvTitle3,f.mBinding.tvTitle1};TextView[] values={f.mBinding.tvMonthIncome,f.mBinding.tvMonthSpeeding,f.mBinding.tvMonthBalance1};
        for(TextView label:labels)text(label,p,false);for(TextView value:values)text(value,p,true);text(f.mBinding.tvMonthBalance2,p,true);f.mBinding.tvMonthBalance2.setTextSize(13);if(p.imported!=null){values[0].setTextColor(p.income);values[1].setTextColor(p.expense);}
        if(Boolean.TRUE.equals(f.mBinding.cardTop.getTag(R.id.ui_theme_marker))){UiPackagePages.home(f);return;}
        f.mBinding.cardTop.setTag(R.id.ui_theme_marker,Boolean.TRUE);
        LinearLayout top=f.mBinding.layoutTop;
        View[] original={f.mBinding.layoutIncome,f.mBinding.layoutSpeeding,f.mBinding.layoutBalance};
        for(View v:original)UiThemes.remove(v);top.removeAllViews();top.setPadding(UiThemes.dp(c,4),UiThemes.dp(c,5),UiThemes.dp(c,4),UiThemes.dp(c,5));
        TextView title=UiThemes.text(c,"grid".equals(p.id)?"本月概览":"rail".equals(p.id)?"本月收支账簿":"本月收支",19,p.ink);title.setTypeface(null,Typeface.BOLD);title.setPadding(0,UiThemes.dp(c,8),0,UiThemes.dp(c,8));top.addView(title);
        if("grid".equals(p.id)){
            GridLayout grid=new GridLayout(c);grid.setColumnCount(2);
            for(int i=0;i<3;i++){LinearLayout block=(LinearLayout)original[i];block.setOrientation(LinearLayout.VERTICAL);reflowBlock(block,labels[i],values[i],p);block.setBackground(UiThemes.shape(c,i==1?p.soft:p.panel,15,false));GridLayout.LayoutParams lp=new GridLayout.LayoutParams(GridLayout.spec(i/2),GridLayout.spec(i%2,1f));lp.width=0;lp.height=UiThemes.dp(c,88);lp.setMargins(UiThemes.dp(c,3),UiThemes.dp(c,3),UiThemes.dp(c,3),UiThemes.dp(c,3));grid.addView(block,lp);}
            TextView add=UiThemes.text(c,"＋  记一笔",15,p.onAccent);add.setGravity(Gravity.CENTER);add.setBackground(UiThemes.shape(c,p.accent,15,false));add.setOnClickListener(v->c.startActivity(new Intent(c,DetailCreateActivity.class)));GridLayout.LayoutParams lp=new GridLayout.LayoutParams(GridLayout.spec(1),GridLayout.spec(1,1f));lp.width=0;lp.height=UiThemes.dp(c,88);lp.setMargins(UiThemes.dp(c,3),UiThemes.dp(c,3),UiThemes.dp(c,3),UiThemes.dp(c,3));grid.addView(add,lp);top.addView(grid,new LinearLayout.LayoutParams(-1,-2));
        }else if("rail".equals(p.id)){
            for(int i=0;i<3;i++){LinearLayout block=(LinearLayout)original[i];block.setOrientation(LinearLayout.HORIZONTAL);block.setGravity(Gravity.CENTER_VERTICAL);block.setPadding(UiThemes.dp(c,2),UiThemes.dp(c,9),UiThemes.dp(c,2),UiThemes.dp(c,9));View numberParent=i==2?(View)values[i].getParent():values[i];UiThemes.remove(labels[i]);UiThemes.remove(numberParent);block.removeAllViews();block.addView(labels[i],new LinearLayout.LayoutParams(0,-2,1));block.addView(numberParent,new LinearLayout.LayoutParams(-2,-2));top.addView(block,new LinearLayout.LayoutParams(-1,-2));divider(top,p);}
        }else{
            LinearLayout row=new LinearLayout(c);for(int i=0;i<3;i++){LinearLayout block=(LinearLayout)original[i];block.setOrientation(LinearLayout.VERTICAL);reflowBlock(block,labels[i],values[i],p);row.addView(block,new LinearLayout.LayoutParams(0,UiThemes.dp(c,70),1));}top.addView(row,new LinearLayout.LayoutParams(-1,-2));divider(top,p);
        }
        f.mBinding.getRoot().setBackgroundColor(p.bg);
        UiThemes.polish(f.mBinding.contentLayout);UiPackagePages.home(f);
    }
    private static void reflowBlock(LinearLayout block,TextView label,TextView value,UiThemes.Palette p){
        Context c=block.getContext();block.setPadding(UiThemes.dp(c,10),UiThemes.dp(c,10),UiThemes.dp(c,5),UiThemes.dp(c,10));block.setGravity(Gravity.CENTER_VERTICAL);ViewGroup.LayoutParams lp=label.getLayoutParams();lp.width=-1;lp.height=-2;label.setLayoutParams(lp);View valueHost=value.getParent()==block?value:(View)value.getParent();ViewGroup.LayoutParams vp=valueHost.getLayoutParams();vp.width=-2;vp.height=-2;if(vp instanceof LinearLayout.LayoutParams)((LinearLayout.LayoutParams)vp).weight=0;if(vp instanceof ViewGroup.MarginLayoutParams){((ViewGroup.MarginLayoutParams)vp).leftMargin=0;((ViewGroup.MarginLayoutParams)vp).topMargin=UiThemes.dp(c,5);}valueHost.setLayoutParams(vp);
    }
    public static void account(AccountFragment f){
        if(f.mHeaderBinding==null||f.mBinding==null)return;
        f.mBinding.getRoot().setTag(R.id.ui_nav_host,"accounts");
        if(ThemeModules.enabled(UiThemes.imported(f.requireContext()),"accounts")){UiAccountModules.attach(f);return;}
        ThemePackage custom=UiThemes.imported(f.requireContext());if(custom!=null&&"tiles".equals(ThemePackage.str(custom.page("accounts"),"layout"))&&!(f.mBinding.rvList.getLayoutManager() instanceof androidx.recyclerview.widget.GridLayoutManager)){androidx.recyclerview.widget.GridLayoutManager grid=new androidx.recyclerview.widget.GridLayoutManager(f.requireContext(),2);f.mBinding.rvList.setLayoutManager(grid);}f.mBinding.getRoot().setTag(R.id.ui_nav_host,"accounts");Context c=f.requireContext();UiThemes.Palette p=UiThemes.palette(c);String accountFamily=UiPackageStyle.pageFamily(c,"accounts",p.id);
        prepareCover(f.mHeaderBinding.cardTop,f.mHeaderBinding.layoutTop,f.mHeaderBinding.imgTop,p);
        TextView[] labels={f.mHeaderBinding.tvTitle1,f.mHeaderBinding.tvTitle2,f.mHeaderBinding.tvTitle3};TextView[] values={f.mHeaderBinding.tvBalance1,f.mHeaderBinding.tvSum,f.mHeaderBinding.tvBorrow};for(TextView t:labels)text(t,p,false);for(TextView t:values)text(t,p,true);text(f.mHeaderBinding.tvBalance2,p,true);f.mHeaderBinding.tvBalance2.setTextSize(13);f.mHeaderBinding.imgShowAmount.setImageTintList(android.content.res.ColorStateList.valueOf(p.muted));
        refreshAccountSpans(f);if(Boolean.TRUE.equals(f.mHeaderBinding.cardTop.getTag(R.id.ui_theme_marker)))return;f.mHeaderBinding.cardTop.setTag(R.id.ui_theme_marker,Boolean.TRUE);
        LinearLayout top=f.mHeaderBinding.layoutTop;LinearLayout[] cols=new LinearLayout[3];for(int i=0;i<3;i++)cols[i]=numericColumn(c,labels[i],values[i],i==0?f.mHeaderBinding.tvBalance2:null,p);top.removeAllViews();top.setPadding(UiThemes.dp(c,8),UiThemes.dp(c,12),UiThemes.dp(c,8),UiThemes.dp(c,8));
        if("rail".equals(accountFamily)){for(int i=0;i<3;i++){LinearLayout col=cols[i];col.setOrientation(LinearLayout.HORIZONTAL);View number=col.getChildAt(1);number.setLayoutParams(new LinearLayout.LayoutParams(-2,-2));LinearLayout.LayoutParams lp=new LinearLayout.LayoutParams(0,-2,1);labels[i].setLayoutParams(lp);top.addView(col,new LinearLayout.LayoutParams(-1,-2));divider(top,p);}}
        else{top.addView(cols[0],new LinearLayout.LayoutParams(-1,-2));LinearLayout row=new LinearLayout(c);for(int i=1;i<3;i++){if("grid".equals(accountFamily)){cols[i].setBackground(UiThemes.shape(c,p.panel,14,false));}LinearLayout.LayoutParams lp=new LinearLayout.LayoutParams(0,UiThemes.dp(c,76),1);lp.setMargins(UiThemes.dp(c,2),UiThemes.dp(c,6),UiThemes.dp(c,2),0);row.addView(cols[i],lp);}top.addView(row);}
        f.mBinding.getRoot().setBackgroundColor(p.bg);UiThemes.polish(f.mBinding.rvList);
    }
    public static void refreshAccountSpans(AccountFragment f){
        if(f.mAdapter==null||f.mBinding==null||!(f.mBinding.rvList.getLayoutManager() instanceof androidx.recyclerview.widget.GridLayoutManager))return;
        androidx.recyclerview.widget.GridLayoutManager grid=(androidx.recyclerview.widget.GridLayoutManager)f.mBinding.rvList.getLayoutManager();
        // Set after adapter attachment: wrapper lookups otherwise classify header-offset children twice.
        grid.setSpanSizeLookup(new androidx.recyclerview.widget.GridLayoutManager.SpanSizeLookup(){public int getSpanSize(int position){int item=position-f.mBinding.rvList.getHeaderCount();return item<0||f.mAdapter.isParentItem(item)?2:1;}});
    }
    public static void chart(ChartFragment f,ChartViewModel vm){UiStatisticsPage.attach(f,vm);}
    public static void entry(View root){
        if(root==null)return;UiThemes.Palette p=UiThemes.palette(root.getContext());String entryFamily=UiPackageStyle.pageFamily(root.getContext(),"entry",p.id);UiThemes.polish(root);View amount=root.findViewById(R.id.layout_amount);if(amount!=null&&"grid".equals(entryFamily)){amount.setBackground(UiThemes.shape(root.getContext(),p.soft,12,false));}
        View grid=root.findViewById(R.id.grid_item_type);if(grid!=null&&"grid".equals(entryFamily)&&grid.getParent() instanceof LinearLayout&&grid.getTag(R.id.ui_theme_marker)==null){LinearLayout parent=(LinearLayout)grid.getParent();parent.removeView(grid);parent.addView(grid,0);grid.setTag(R.id.ui_theme_marker,Boolean.TRUE);}
        if("rail".equals(entryFamily)){View chips=root.findViewById(R.id.chips);if(chips!=null)chips.setBackground(UiThemes.shape(root.getContext(),p.soft,3,false));}
        TextView amountText=root.findViewById(R.id.tv_amount);if(amountText!=null)amountText.setTextSize(p.imported==null?20:p.imported.font("amountSize"));
        View account=root.findViewById(R.id.layout_account);if(account!=null){account.setMinimumHeight(UiThemes.dp(root.getContext(),46));if("grid".equals(entryFamily))account.setBackground(UiThemes.shape(root.getContext(),p.panel,12,false));}
        UiPackagePages.entry(root);
        View remark=root.findViewById(R.id.layout_remark);if(remark!=null&&"rail".equals(entryFamily))remark.setBackground(UiThemes.shape(root.getContext(),p.soft,3,false));
    }
    public static void quickCategory(MaterialButton button,ItemTypeEntity item){
        Context c=button.getContext();UiThemes.Palette p=UiThemes.palette(c);boolean rail="rail".equals(p.id);
        button.setCornerRadius(UiThemes.dp(c,rail?4:"grid".equals(p.id)?12:20));button.setMinHeight(UiThemes.dp(c,rail?36:52));button.setMinimumHeight(UiThemes.dp(c,rail?36:52));button.setTextSize(11);button.setStrokeWidth(0);
        int[][] states={new int[]{android.R.attr.state_checked},new int[]{}};button.setBackgroundTintList(new android.content.res.ColorStateList(states,new int[]{p.soft,"grid".equals(p.id)?p.panel:p.bg}));button.setTextColor(new android.content.res.ColorStateList(states,new int[]{p.accent,p.muted}));
        if(!rail){button.setIconResource(l3.b.e(item.icon));button.setIconGravity(MaterialButton.ICON_GRAVITY_TEXT_TOP);button.setIconSize(UiThemes.dp(c,20));button.setIconPadding(UiThemes.dp(c,3));button.setIconTint(new android.content.res.ColorStateList(states,new int[]{p.accent,p.muted}));button.setPadding(UiThemes.dp(c,2),UiThemes.dp(c,4),UiThemes.dp(c,2),UiThemes.dp(c,4));}else button.setIcon(null);if(p.imported!=null){String name=item.name==null?"":item.name;String key=name.matches(".*(车|地铁|交通|通勤).*起?")?"transit":name.matches(".*(购物|日用|家电|服装).*起?")?"shopping":"food";button.setIcon(UiPackageStyle.icon(c,key,p.accent));button.setIconGravity(MaterialButton.ICON_GRAVITY_TEXT_TOP);button.setIconSize(UiThemes.dp(c,20));button.setCornerRadius(UiThemes.dp(c,p.radius));button.setMinHeight(UiThemes.dp(c,44));button.setTextSize(p.imported.font("bodySize"));}
    }
    public static void keyboard(KeyboardWidget keyboard){
        Context c=keyboard.getContext();UiThemes.Palette p=UiThemes.palette(c);String keyboardStyle=p.imported==null?p.id:ThemePackage.str(p.imported.page("entry"),"keypad");String keyboardFamily="flat".equals(keyboardStyle)?"plain":"keys".equals(keyboardStyle)?"grid":"ledger".equals(keyboardStyle)?"rail":keyboardStyle;com.cxincx.jz.databinding.WidgetKeyboardBinding b=keyboard.f2499a;
        MaterialButton[] digits={b.btn00,b.btn01,b.btn02,b.btn10,b.btn11,b.btn12,b.btn20,b.btn21,b.btn22,b.btnZero,b.btnDecimal};
        for(MaterialButton digit:digits){digit.setCornerRadius(UiThemes.dp(c,"plain".equals(keyboardFamily)?0:"grid".equals(keyboardFamily)?11:4));digit.setTextSize(20);digit.setBackgroundTintList(android.content.res.ColorStateList.valueOf("plain".equals(keyboardFamily)?p.bg:"grid".equals(keyboardFamily)?p.panel:p.soft));digit.setTextColor(p.ink);digit.setStrokeWidth(0);}
        b.keyboardBtnSave.setBackgroundTintList(android.content.res.ColorStateList.valueOf(p.accent));b.keyboardBtnSave.setTextColor(p.onAccent);b.keyboardBtnSave.setCornerRadius(UiThemes.dp(c,"plain".equals(keyboardFamily)?24:8));b.keyboardBtnSaveAndRecreate.setBackgroundTintList(android.content.res.ColorStateList.valueOf(p.soft));b.keyboardBtnSaveAndRecreate.setTextColor(p.accent);b.keyboardBtnClear.setBackgroundTintList(android.content.res.ColorStateList.valueOf(p.soft));b.keyboardBtnClear.setIconTint(android.content.res.ColorStateList.valueOf(p.accent));b.btnCalculate.setBackgroundTintList(android.content.res.ColorStateList.valueOf(p.soft));b.btnCalculate.setIconTint(android.content.res.ColorStateList.valueOf(p.accent));
        if("rail".equals(keyboardFamily)||Boolean.TRUE.equals(keyboard.getTag(R.id.ui_theme_marker)))return;
        keyboard.setTag(R.id.ui_theme_marker,Boolean.TRUE);
        ViewGroup grid=(ViewGroup)b.btnCalculate.getParent();int slot=grid.indexOfChild(b.btnCalculate);ViewGroup.LayoutParams old=b.btnCalculate.getLayoutParams();UiThemes.remove(b.btnCalculate);UiThemes.remove(b.keyboardBtnClear);b.keyboardBtnClear.setLayoutParams(old);grid.addView(b.keyboardBtnClear,slot);UiThemes.remove(b.keyboardBtnSave);UiThemes.remove(b.keyboardBtnSaveAndRecreate);
        ViewGroup oldSave=keyboard.findViewById(R.id.keyboard_layout_save);oldSave.setVisibility(View.GONE);ViewGroup.LayoutParams saveParams=oldSave.getLayoutParams();saveParams.width=0;oldSave.setLayoutParams(saveParams);
        LinearLayout parent=(LinearLayout)b.getRoot();LinearLayout footer=new LinearLayout(c);footer.setBaselineAligned(false);footer.setGravity(Gravity.CENTER_VERTICAL);footer.setPadding(UiThemes.dp(c,8),UiThemes.dp(c,5),UiThemes.dp(c,8),UiThemes.dp(c,8));
        footer.addView(b.btnCalculate,new LinearLayout.LayoutParams(UiThemes.dp(c,46),UiThemes.dp(c,46)));LinearLayout.LayoutParams again=new LinearLayout.LayoutParams(UiThemes.dp(c,64),UiThemes.dp(c,46));again.setMargins(UiThemes.dp(c,7),0,UiThemes.dp(c,7),0);footer.addView(b.keyboardBtnSaveAndRecreate,again);footer.addView(b.keyboardBtnSave,new LinearLayout.LayoutParams(0,UiThemes.dp(c,46),1));parent.addView(footer,new LinearLayout.LayoutParams(-1,-2));
        ViewGroup.LayoutParams numeric=b.keyboardLayoutKeyboard.getLayoutParams();if(numeric.height>UiThemes.dp(c,130))numeric.height-=UiThemes.dp(c,40);b.keyboardLayoutKeyboard.setLayoutParams(numeric);
    }
    public static void bills(DetailListActivity a){
        if(a.mBinding==null)return;UiThemes.Palette p=UiThemes.palette(a);a.mBinding.getRoot().setBackgroundColor(p.bg);UiThemes.polish(a.mBinding.getRoot());
        if(a.mHeaderBinding!=null){a.mHeaderBinding.layoutCard.setMinimumHeight(UiThemes.dp(a,76));ViewGroup.LayoutParams hp=a.mHeaderBinding.layoutCard.getLayoutParams();hp.height=-2;a.mHeaderBinding.layoutCard.setLayoutParams(hp);a.mHeaderBinding.tvLeftTitle.setTextSize(11);a.mHeaderBinding.tvCenterTitle.setTextSize(11);a.mHeaderBinding.tvRightTitle.setTextSize(11);a.mHeaderBinding.tvLeftValue.setTextSize(15);a.mHeaderBinding.tvCenterValue.setTextSize(15);a.mHeaderBinding.tvRightValue.setTextSize(15);}
        if(!a.getIntent().getBooleanExtra("UI_BILLS_TAB",false)||Boolean.TRUE.equals(a.mBinding.getRoot().getTag(R.id.ui_theme_marker)))return;
        a.mBinding.getRoot().setTag(R.id.ui_theme_marker,Boolean.TRUE);a.setTitle("账单");a.mBinding.toolbar.setNavigationIcon(R.drawable.ic_action_menu);a.mBinding.toolbar.setNavigationOnClickListener(v->UiNavigation.openMain(a,"home",true));UiNavigation.systemBars(a);
        View time=a.mTimeBinding.getRoot();if(time.getVisibility()==View.VISIBLE){UiThemes.remove(time);prepareDateRow(a,a.mTimeBinding);
            a.mBinding.appBarLayout.addView(time,new com.google.android.material.appbar.AppBarLayout.LayoutParams(-1,UiThemes.dp(a,56)));
        }
        FrameLayout content=a.findViewById(android.R.id.content);View root=a.mBinding.getRoot();UiThemes.remove(root);LinearLayout wrap=vertical(a);wrap.setFitsSystemWindows(true);wrap.setBackgroundColor(p.bg);wrap.addView(root,new LinearLayout.LayoutParams(-1,0,1));
        LinearLayout navHost=vertical(a);navHost.setId(R.id.ui_nav_container);navHost.addView(new UiTabBar(a,"bills",page->UiNavigation.openMain(a,page,false)),new LinearLayout.LayoutParams(-1,-2));
        if("rail".equals(p.id)){a.mBinding.appBarLayout.addView(navHost,1,new com.google.android.material.appbar.AppBarLayout.LayoutParams(-1,-2));TextView add=UiThemes.text(a,"＋  记一笔",14,p.onAccent);add.setGravity(Gravity.CENTER);add.setMinHeight(UiThemes.dp(a,46));add.setBackground(UiThemes.shape(a,p.accent,5,false));add.setOnClickListener(v->a.mBinding.fab.performClick());LinearLayout.LayoutParams lp=new LinearLayout.LayoutParams(-1,-2);lp.setMargins(UiThemes.dp(a,16),UiThemes.dp(a,6),UiThemes.dp(a,16),UiThemes.dp(a,8));wrap.addView(add,lp);a.mBinding.fab.setVisibility(View.GONE);}else wrap.addView(navHost,new LinearLayout.LayoutParams(-1,-2));content.addView(wrap,new FrameLayout.LayoutParams(-1,-1));
        if(a.mBinding.fab.getLayoutParams() instanceof ViewGroup.MarginLayoutParams){ViewGroup.MarginLayoutParams lp=(ViewGroup.MarginLayoutParams)a.mBinding.fab.getLayoutParams();lp.bottomMargin=UiThemes.dp(a,16);a.mBinding.fab.setLayoutParams(lp);}if(a.mBinding.rvList.getLayoutParams() instanceof ViewGroup.MarginLayoutParams){ViewGroup.MarginLayoutParams lp=(ViewGroup.MarginLayoutParams)a.mBinding.rvList.getLayoutParams();lp.bottomMargin=UiThemes.dp(a,8);a.mBinding.rvList.setLayoutParams(lp);}
    }
    public static void prepareDateRow(Context c,com.cxincx.jz.databinding.WidgetDateTitleBottomLayoutBinding binding){UiThemes.Palette p=UiThemes.palette(c);View time=binding.getRoot();
UiThemes.remove(time);time.setPadding(0,UiThemes.dp(c,8),0,UiThemes.dp(c,8));time.setBackgroundColor(p.bg);time.setElevation(0);binding.layoutTip.setVisibility(View.GONE);resize(binding.layout,40);binding.layoutButton.setGravity(Gravity.CENTER);binding.layoutButton.setPadding(UiThemes.dp(c,12),0,UiThemes.dp(c,12),0);
            com.google.android.material.button.MaterialButton date=binding.tvTitle;date.setTextSize(14);date.setGravity(Gravity.CENTER);date.setMinHeight(0);date.setMinimumHeight(0);date.setMinWidth(UiThemes.dp(c,128));date.setMinimumWidth(UiThemes.dp(c,128));date.setPadding(UiThemes.dp(c,10),0,UiThemes.dp(c,10),0);date.setInsetTop(0);date.setInsetBottom(0);date.setIconSize(UiThemes.dp(c,16));date.setIconPadding(UiThemes.dp(c,4));date.setCornerRadius(UiThemes.dp(c,9));date.setTextColor(p.ink);date.setBackgroundTintList(android.content.res.ColorStateList.valueOf(p.soft));LinearLayout.LayoutParams dateLp=new LinearLayout.LayoutParams(-2,UiThemes.dp(c,40));dateLp.setMargins(UiThemes.dp(c,10),0,UiThemes.dp(c,10),0);date.setLayoutParams(dateLp);
            for(android.widget.ImageView arrow:new android.widget.ImageView[]{binding.imgLeft,binding.imgRight}){arrow.setLayoutParams(new LinearLayout.LayoutParams(UiThemes.dp(c,40),UiThemes.dp(c,40)));arrow.setPadding(UiThemes.dp(c,10),UiThemes.dp(c,10),UiThemes.dp(c,10),UiThemes.dp(c,10));arrow.setImageTintList(android.content.res.ColorStateList.valueOf(p.ink));}
        binding.tvTitle.setMaxWidth(UiThemes.dp(c,250));binding.tvTitle.setEllipsize(android.text.TextUtils.TruncateAt.END);
    }
    private static void resize(View v,int height){if(v==null)return;ViewGroup.LayoutParams lp=v.getLayoutParams();if(lp!=null){lp.height=UiThemes.dp(v.getContext(),height);v.setLayoutParams(lp);}}
    private static void square(View v,int size){if(v==null)return;ViewGroup.LayoutParams lp=v.getLayoutParams();lp.width=UiThemes.dp(v.getContext(),size);lp.height=lp.width;v.setLayoutParams(lp);}
    public static void divider(LinearLayout parent,UiThemes.Palette p){View line=new View(parent.getContext());line.setBackgroundColor(p.edge);parent.addView(line,new LinearLayout.LayoutParams(-1,UiThemes.dp(parent.getContext(),.6f)));}
}
