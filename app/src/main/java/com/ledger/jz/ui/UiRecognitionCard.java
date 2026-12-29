package com.ledger.jz.ui;

import android.content.Context;
import android.graphics.Typeface;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.widget.GridLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import com.ledger.jz.R;
import com.ledger.jz.databinding.AutoWidgetLayoutBinding;
import com.ledger.jz.setting.auto.AutoWidget;
import com.google.android.material.button.MaterialButton;

/** Presentation only. Reuses the recognition form, live fields and original save/draft callbacks. */
public final class UiRecognitionCard {
    private UiRecognitionCard(){}
    private static LinearLayout column(Context c){LinearLayout v=new LinearLayout(c);v.setOrientation(LinearLayout.VERTICAL);return v;}
    private static void size(View v,int height){ViewGroup.LayoutParams lp=v.getLayoutParams();lp.height=UiThemes.dp(v.getContext(),height);v.setLayoutParams(lp);}
    public static void apply(AutoWidget widget){UiRecognitionComposer.apply(widget);}
    public static void render(AutoWidgetLayoutBinding b,String source,boolean preview,boolean existing,boolean allowDraft,boolean commonType){UiRecognitionComposer.render(b,source,preview,existing,allowDraft,commonType,false,UiCardPreferences.get(b.getRoot().getContext(),UiThemes.effective(b.getRoot().getContext()),false),null);}
    static void renderLegacy(AutoWidgetLayoutBinding b,String source,boolean preview,boolean existing,boolean allowDraft,boolean commonType){
        Context c=b.getRoot().getContext();UiThemes.Palette p=UiThemes.palette(c);boolean grid="grid".equals(p.id),rail="rail".equals(p.id);
        b.layoutCard.setBackground(UiThemes.shape(c,p.bg,grid?22:rail?4:12,rail));b.layoutCard.setElevation(UiThemes.dp(c,grid?5:0));b.layoutCard.setClipToOutline(true);
        b.tvAmount.setTextSize(rail?18:20);b.tvAmount.setTextColor(p.ink);b.tvType.setTextSize(14);b.tvType.setTextColor(p.ink);b.tvBook.setTextSize(12);b.tvBook.setTextColor(p.muted);b.tvTip.setTextSize(11);
        b.tvAccount.setTextSize(13);b.tvAccount2.setTextSize(13);b.tvRemark.setTextSize(13);
        TextView dragHint=b.tvDragTip.findViewById(R.id.tip_view_tv_content);dragHint.setText("下滑暂收卡片，轻触可再次展开");dragHint.setTextSize(11);dragHint.setMaxLines(1);dragHint.setPadding(0,UiThemes.dp(c,6),UiThemes.dp(c,6),UiThemes.dp(c,6));
        MaterialButton[] actions={b.btnCancel,b.btnDraft,b.btnSave};for(MaterialButton action:actions){action.setTextSize(13);action.setMinHeight(UiThemes.dp(c,44));action.setCornerRadius(UiThemes.dp(c,grid?12:rail?3:7));}
        b.btnSave.setBackgroundTintList(android.content.res.ColorStateList.valueOf(p.accent));b.btnSave.setTextColor(p.onAccent);b.btnCancel.setTextColor(p.muted);b.btnDraft.setTextColor(p.accent);
        if(allowDraft)b.btnDraft.setVisibility(View.VISIBLE);
        if(Boolean.TRUE.equals(b.layoutCreate.getTag(R.id.ui_theme_marker)))return;
        b.layoutCreate.setTag(R.id.ui_theme_marker,Boolean.TRUE);
        b.imgLogo.setVisibility(View.VISIBLE);b.imgLogo.setImageResource(R.drawable.ic_logo);ViewGroup.LayoutParams logo=b.imgLogo.getLayoutParams();logo.width=UiThemes.dp(c,26);logo.height=UiThemes.dp(c,26);b.imgLogo.setLayoutParams(logo);
        // Keep confirmation actions visible while the original fields remain scrollable.
        ViewGroup scroll=(ViewGroup)b.layoutCreate.getParent().getParent();UiThemes.remove(b.btnLayout);b.layoutCard.addView(b.btnLayout,new LinearLayout.LayoutParams(-1,-2));
        if(scroll.getLayoutParams() instanceof LinearLayout.LayoutParams&&!existing){LinearLayout.LayoutParams sp=new LinearLayout.LayoutParams(-1,0,1);scroll.setLayoutParams(sp);ViewGroup.LayoutParams cp=b.layoutCard.getLayoutParams();if(cp!=null){cp.height=Math.min(UiThemes.dp(c,540),(int)(c.getResources().getDisplayMetrics().heightPixels*.76f));b.layoutCard.setLayoutParams(cp);}}
        LinearLayout host=b.layoutCreate;
        if(commonType&&!existing){int index=host.indexOfChild(b.rvList);TextView categories=UiThemes.text(c,"常用分类  展开 ▾",11,p.accent);categories.setPadding(UiThemes.dp(c,16),UiThemes.dp(c,7),UiThemes.dp(c,16),UiThemes.dp(c,7));categories.setMinHeight(UiThemes.dp(c,36));b.rvList.setVisibility(View.GONE);categories.setOnClickListener(v->{boolean expand=b.rvList.getVisibility()!=View.VISIBLE;b.rvList.setVisibility(expand?View.VISIBLE:View.GONE);categories.setText(expand?"常用分类  收起 ▴":"常用分类  展开 ▾");});host.addView(categories,index);}
        TextView heading=UiThemes.text(c,preview?"示例预览 · 不写入账本":existing?"已有账目 · 核对记录":"识别结果 · 请核对",13,p.accent);heading.setTypeface(null,Typeface.BOLD);heading.setPadding(UiThemes.dp(c,16),UiThemes.dp(c,10),UiThemes.dp(c,16),UiThemes.dp(c,8));host.addView(heading,0);
        TextView origin=UiThemes.text(c,"来源："+(source==null||source.isEmpty()?"自动识别":source),11,p.muted);origin.setPadding(UiThemes.dp(c,16),0,UiThemes.dp(c,16),UiThemes.dp(c,8));host.addView(origin,1);
        if(!existing){
            ViewGroup old=(ViewGroup)b.layoutType.getParent();int slot=host.indexOfChild(old);UiThemes.remove(b.layoutType);UiThemes.remove(b.tvAmount);if(old.getChildCount()==0)UiThemes.remove(old);
            LinearLayout value=column(c);value.setPadding(UiThemes.dp(c,14),UiThemes.dp(c,9),UiThemes.dp(c,14),UiThemes.dp(c,9));value.addView(UiThemes.text(c,"交易金额",11,p.muted));value.addView(b.tvAmount,new LinearLayout.LayoutParams(-1,UiThemes.dp(c,42)));b.tvAmount.setGravity(Gravity.START|Gravity.CENTER_VERTICAL);
            LinearLayout category=column(c);category.setPadding(UiThemes.dp(c,grid?10:2),UiThemes.dp(c,9),UiThemes.dp(c,grid?10:2),UiThemes.dp(c,9));TextView label=UiThemes.text(c,rail?"02 / 类别":"类别",11,p.muted);label.setPadding(UiThemes.dp(c,14),0,0,0);category.addView(label);category.addView(b.layoutType,new LinearLayout.LayoutParams(-1,UiThemes.dp(c,42)));
            if(grid){GridLayout fields=new GridLayout(c);fields.setColumnCount(2);View[] tiles={value,category};for(int i=0;i<2;i++){tiles[i].setBackground(UiThemes.shape(c,i==0?p.soft:p.panel,14,false));GridLayout.LayoutParams lp=new GridLayout.LayoutParams(GridLayout.spec(0),GridLayout.spec(i,1f));lp.width=0;lp.height=UiThemes.dp(c,88);lp.setMargins(UiThemes.dp(c,4),UiThemes.dp(c,4),UiThemes.dp(c,4),UiThemes.dp(c,8));fields.addView(tiles[i],lp);}fields.setPadding(UiThemes.dp(c,8),0,UiThemes.dp(c,8),0);host.addView(fields,slot,new LinearLayout.LayoutParams(-1,-2));b.layoutAccount.setBackground(UiThemes.shape(c,p.soft,10,false));}
            else{LinearLayout fields=column(c);value.getChildAt(0).setVisibility(View.VISIBLE);if(rail)((TextView)value.getChildAt(0)).setText("01 / 金额");{value.setOrientation(LinearLayout.HORIZONTAL);value.getChildAt(0).setVisibility(View.VISIBLE);value.getChildAt(0).setLayoutParams(new LinearLayout.LayoutParams(0,-2,1));b.tvAmount.setLayoutParams(new LinearLayout.LayoutParams(UiThemes.dp(c,152),UiThemes.dp(c,44)));b.tvAmount.setGravity(Gravity.END|Gravity.CENTER_VERTICAL);}fields.addView(value);UiLayouts.divider(fields,p);if(rail){category.setOrientation(LinearLayout.HORIZONTAL);label.setLayoutParams(new LinearLayout.LayoutParams(UiThemes.dp(c,88),-2));b.layoutType.setLayoutParams(new LinearLayout.LayoutParams(0,UiThemes.dp(c,44),1));}fields.addView(category);if(rail)UiLayouts.divider(fields,p);host.addView(fields,slot,new LinearLayout.LayoutParams(-1,-2));}
            if(rail){UiThemes.remove(b.tab);host.addView(b.tab,host.indexOfChild((View)b.tvRemark.getParent())+1,new LinearLayout.LayoutParams(-1,UiThemes.dp(c,40)));}
        }
        if(grid){LinearLayout actionsRow=new LinearLayout(c);actionsRow.setBaselineAligned(false);UiThemes.remove(b.btnCancel);UiThemes.remove(b.btnDraft);UiThemes.remove(b.btnSave);b.btnLayout.setOrientation(LinearLayout.VERTICAL);actionsRow.addView(b.btnCancel,new LinearLayout.LayoutParams(0,UiThemes.dp(c,44),1));actionsRow.addView(b.btnDraft,new LinearLayout.LayoutParams(0,UiThemes.dp(c,44),1));b.btnLayout.addView(actionsRow,new LinearLayout.LayoutParams(-1,-2));b.btnLayout.addView(b.btnSave,new LinearLayout.LayoutParams(-1,UiThemes.dp(c,46)));}
        UiThemes.polish(b.getRoot());
    }
}
