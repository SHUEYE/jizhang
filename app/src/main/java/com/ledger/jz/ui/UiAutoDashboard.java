package com.ledger.jz.ui;

import android.Manifest;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.graphics.Typeface;
import android.os.Build;
import android.provider.Settings;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import com.ledger.jz.R;
import com.ledger.jz.databinding.SettingAutoActivityBinding;
import com.ledger.jz.entity.AppConfigEntity;
import com.ledger.jz.entity.AutoDraftEntity;
import com.ledger.jz.entity.AutoDraftEntity_;
import com.ledger.jz.setting.auto.*;
import com.ledger.jz.setting.auto.parser.ParserModel;
import com.ledger.jz.setting.auto.service.BillNotificationListenerService;
import com.ledger.jz.setting.auto.service.NotificationBillParser;
import com.google.android.material.button.MaterialButton;
import io.objectbox.query.Query;
import io.objectbox.query.QueryBuilder;
import java.util.ArrayList;

/** Organizes existing controls and exposes real permission state without enabling services. */
public final class UiAutoDashboard {
    private UiAutoDashboard(){}
    public static void compact(com.ledger.jz.base.XxSettingActivity<?> a){View child=a.mRootBinding.appBarLayout.getChildAt(0);if(child instanceof com.google.android.material.appbar.CollapsingToolbarLayout){((com.google.android.material.appbar.CollapsingToolbarLayout)child).setTitleEnabled(false);ViewGroup.LayoutParams lp=child.getLayoutParams();lp.height=UiThemes.dp(a,56);child.setLayoutParams(lp);}a.mToolbar.setTitle(a.getTitle());a.mRootBinding.appBarLayout.setExpanded(false,false);}
    private static LinearLayout column(Context c){LinearLayout v=new LinearLayout(c);v.setOrientation(LinearLayout.VERTICAL);return v;}
    private static TextView title(Context c,String text,UiThemes.Palette p){TextView t=UiThemes.text(c,text,16,p.ink);t.setTypeface(null,Typeface.BOLD);t.setPadding(UiThemes.dp(c,4),UiThemes.dp(c,18),0,UiThemes.dp(c,9));return t;}
    private static void group(LinearLayout host,String label,View... views){Context c=host.getContext();UiThemes.Palette p=UiThemes.palette(c);host.addView(title(c,label,p));LinearLayout box=column(c);box.setBackground(UiThemes.shape(c,p.panel,p.radius,true));for(View view:views){if(view==null)continue;UiThemes.remove(view);box.addView(view,new LinearLayout.LayoutParams(-1,-2));}host.addView(box,new LinearLayout.LayoutParams(-1,-2));}
    public static void arrange(AutoSettingActivity a){
        SettingAutoActivityBinding b=a.mBinding;LinearLayout host=(LinearLayout)((ViewGroup)b.getRoot()).getChildAt(0);if(host.getTag(R.id.ui_theme_marker)!=null)return;
        View card=host.findViewWithTag("auto_card_style_row"),ai=host.findViewWithTag("ai_auto_row"),ocr=host.findViewWithTag(OcrSettingHelper.ROW_TAG),notify=host.findViewWithTag("notify_bill_row");
        ArrayList<View> original=new ArrayList<>();for(int i=0;i<host.getChildCount();i++)original.add(host.getChildAt(i));host.removeAllViews();host.setTag(R.id.ui_theme_marker,Boolean.TRUE);host.setPadding(UiThemes.dp(a,14),UiThemes.dp(a,8),UiThemes.dp(a,14),UiThemes.dp(a,24));UiThemes.Palette p=UiThemes.palette(a);host.setBackgroundColor(p.bg);
        TextView heading=title(a,"自动记账工作台",p);heading.setTextSize(22);host.addView(heading);TextView description=UiThemes.text(a,"识别账单 → 核对字段 → 保存或存草稿",12,p.muted);description.setPadding(UiThemes.dp(a,4),0,0,UiThemes.dp(a,14));host.addView(description);
        LinearLayout status=column(a);status.setTag("ui_auto_status");status.setPadding(UiThemes.dp(a,13),UiThemes.dp(a,12),UiThemes.dp(a,13),UiThemes.dp(a,12));status.setBackground(UiThemes.shape(a,p.soft,p.radius,false));host.addView(status,new LinearLayout.LayoutParams(-1,-2));
        group(host,"待核对与记录",b.tvDraft,b.tvDetail,b.tvDetailSms);
        group(host,"识别来源",b.switchAuto,notify,ocr,b.switchSms,b.tvConfig,b.layoutSmsFilter,b.switchSmsClip,ai);
        group(host,"核对卡片与默认填写",card,b.switchCommonType,b.tvBookName,b.tvType,b.tvAccount,b.layoutRemark,b.layoutMember,b.layoutShop,b.layoutTag,b.switchChannelTag,b.switchBalanceTip);
        group(host,"提醒与运行",b.layoutNotify,b.switchOpenSetting,b.switchShowRepeat,b.switchRemoveRecent,b.layoutDevice,b.layoutHelp);
        // Keep every additional original row, including locale-specific help, reachable.
        for(View v:original)if(v.getParent()==null&&!(v instanceof TextView))host.addView(v,new LinearLayout.LayoutParams(-1,-2));
        refresh(a);
    }
    public static String state(boolean enabled,boolean permission){return !enabled?"未开启":permission?"已就绪":"待授权";}
    public static void refresh(AutoSettingActivity a){
        if(a.mBinding==null)return;View found=a.mBinding.getRoot().findViewWithTag("ui_auto_status");if(!(found instanceof LinearLayout))return;LinearLayout status=(LinearLayout)found;status.removeAllViews();UiThemes.Palette p=UiThemes.palette(a);
        boolean overlay=Settings.canDrawOverlays(a),access=k0.a.y(a),listener=BillNotificationListenerService.isNotificationAccessGranted(a),sms=ContextCompat.checkSelfPermission(a,Manifest.permission.RECEIVE_SMS)==PackageManager.PERMISSION_GRANTED;
        status.addView(UiThemes.text(a,"来源状态",12,p.ink));LinearLayout row=new LinearLayout(a);row.setPadding(0,UiThemes.dp(a,9),0,UiThemes.dp(a,9));String[] labels={"页面识别", "通知识别", "短信识别"};String[] values={state(com.ledger.jz.core.state.d.g,overlay&&access),state(AppConfigEntity.a(NotificationBillParser.KEY_NOTIFY_ENABLE,false),overlay&&listener),state(AppConfigEntity.a("open_sms",false),overlay&&sms)};
        for(int i=0;i<3;i++){LinearLayout col=column(a);col.addView(UiThemes.text(a,labels[i],11,p.muted));col.addView(UiThemes.text(a,values[i],13,p.ink));row.addView(col,new LinearLayout.LayoutParams(0,-2,1));}status.addView(row);
        String permissions="悬浮窗 "+(overlay?"✓":"未授权")+"  ·  无障碍 "+(access?"✓":"未授权")+"  ·  通知使用权 "+(listener?"✓":"未授权");TextView details=UiThemes.text(a,permissions,11,p.muted);details.setLineSpacing(UiThemes.dp(a,3),1);status.addView(details);
        long unread=0;try{QueryBuilder<AutoDraftEntity> qb=com.ledger.jz.core.db.h.n(AutoDraftEntity.class).l();qb.equal(AutoDraftEntity_.read,false);Query<AutoDraftEntity> q=qb.build();try{unread=q.count();}finally{q.close();}}catch(RuntimeException ignored){}
        TextView drafts=UiThemes.text(a,"未读草稿 "+unread+" 笔  ·  截屏识别 "+(Build.VERSION.SDK_INT<30?"需 Android 11+":overlay&&access?"权限齐备":"待授权"),11,p.muted);drafts.setPadding(0,UiThemes.dp(a,7),0,0);status.addView(drafts);
    }
    public static void previewSettings(Activity a,LinearLayout host){UiCardSettings.add(a,host);}
    public static void preview(Activity a){preview(a,null);}
    public static void preview(Activity a,Boolean top){
        NotificationBillParser.ParsedNotification parsed=new NotificationBillParser.ParsedNotification("com.tencent.mm",0,18.5,"现金","示例咖啡店","界面样例，不是真实交易");ParserModel pm=NotificationBillParser.toParserModel(parsed);if(pm==null)return;pm.channel="通知识别 · 示例";AutoWidget widget=new AutoWidget(a,pm,0,0,"com.tencent.mm",null);widget.uiPreview=true;widget.uiPreviewTop=top;widget.show();
    }
}
