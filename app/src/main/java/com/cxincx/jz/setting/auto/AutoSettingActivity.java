package com.cxincx.jz.setting.auto;

import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.provider.Settings;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.cxincx.base.activity.BaseApplication;
import com.cxincx.base.activity.BaseViewModel;
import com.cxincx.jz.base.XxSettingActivity;
import com.cxincx.jz.databinding.SettingAutoActivityBinding;
import com.cxincx.jz.entity.AccountBookEntity;
import com.cxincx.jz.entity.AppConfigEntity;
import com.cxincx.jz.setting.HelpActivity;
import com.cxincx.jz.setting.auto.service.AutoConfig;
import com.cxincx.jz.setting.auto.service.AutoService;
import com.cxincx.jz.setting.auto.service.RootAutoHelper;
import com.cxincx.jz.widget.CommonSettingSwitch;
import com.cxincx.jz.widget.CommonSettingTextView;
import com.cxincx.jz.widget.CommonTextTipView;
import com.google.android.material.dialog.MaterialAlertDialogBuilder;
import com.hjq.permissions.Permission;
import com.hjq.permissions.XXPermissions;
import java.util.Locale;

/* JADX INFO: loaded from: classes3.dex */
public class AutoSettingActivity extends XxSettingActivity<BaseViewModel> {
    public static boolean sHasShownAccessibilityDialog;
    public static boolean sHasShownOverlayDialog;
    public SettingAutoActivityBinding mBinding;

    public static boolean canUse() {
        if (o1.a.f7875i) {
            return !o1.a.m();
        }
        AutoService.p();
        return AutoService.f2064r;
    }

    public static boolean openAccessibilitySetting(Context context) {
        if (!canUse() || !com.cxincx.jz.core.state.d.g || !AppConfigEntity.a("auto_setting", true) || k0.a.y(context)) {
            return false;
        }
        d3.b.a("auto_open_setting");
        MaterialAlertDialogBuilder materialAlertDialogBuilder = new MaterialAlertDialogBuilder(context);
        materialAlertDialogBuilder.setTitle(com.cxincx.jz.R.string.auto_switch_setting_toast_title);
        materialAlertDialogBuilder.setMessage(com.cxincx.jz.R.string.auto_switch_setting_toast);
        materialAlertDialogBuilder.setPositiveButton(com.cxincx.jz.R.string.auto_permission_auto_go, (DialogInterface.OnClickListener) new r(context, 1));
        materialAlertDialogBuilder.setNegativeButton(com.cxincx.jz.R.string.action_cancel, (DialogInterface.OnClickListener) null);
        materialAlertDialogBuilder.setNeutralButton(com.cxincx.jz.R.string.auto_device_doc, (DialogInterface.OnClickListener) new r(context, 2));
        materialAlertDialogBuilder.setCancelable(true);
        materialAlertDialogBuilder.show();
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void openAutoService() {
        boolean zCanDrawOverlays;
        if (isFinishingOrDestroyed()) {
            return;
        }
        if (AutoConfig.getInstance().getSupportPackages() == null) {
            startActivity(new Intent(this, (Class<?>) AutoConfigActivity.class));
            return;
        }
        try {
            zCanDrawOverlays = Settings.canDrawOverlays(getActivity());
        } catch (Exception unused) {
            zCanDrawOverlays = false;
        }
        if (!zCanDrawOverlays) {
            showOverlayDialog(this);
        } else if (k0.a.y(getActivity())) {
            this.mBinding.switchAuto.setChecked(true);
        } else {
            showAccessibilityDialog();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void openSms() {
        boolean zCanDrawOverlays;
        try {
            zCanDrawOverlays = Settings.canDrawOverlays(getActivity());
        } catch (Exception unused) {
            zCanDrawOverlays = false;
        }
        if (!zCanDrawOverlays) {
            showOverlayDialog(this);
        } else if (XXPermissions.isGranted(getActivity(), Permission.RECEIVE_SMS)) {
            this.mBinding.switchSms.setChecked(true);
        } else {
            com.cxincx.jz.widget.dialog.d.g(getActivity(), com.cxincx.jz.R.string.permission_tip_title, com.cxincx.jz.R.string.sms_permission_tip, com.cxincx.jz.R.string.tip_confirm, new q(this, 0));
        }
    }

    public void showAccessibilityDialog() {
        if (sHasShownAccessibilityDialog) {
            this.mBinding.switchAuto.setChecked(true);
            kotlin.collections.c0.h(getActivity());
            return;
        }
        MaterialAlertDialogBuilder materialAlertDialogBuilder = new MaterialAlertDialogBuilder(this);
        materialAlertDialogBuilder.setTitle(com.cxincx.jz.R.string.permission_tip_title);
        if (b7.a.f280l == 1583864138) {
            materialAlertDialogBuilder.setMessage(com.cxincx.jz.R.string.auto_permission_auto_harmony);
        } else {
            materialAlertDialogBuilder.setMessage(com.cxincx.jz.R.string.auto_permission_auto);
        }
        materialAlertDialogBuilder.setPositiveButton(com.cxincx.jz.R.string.auto_permission_auto_go, (DialogInterface.OnClickListener) new q(this, 1));
        materialAlertDialogBuilder.setNegativeButton(com.cxincx.jz.R.string.action_cancel, (DialogInterface.OnClickListener) null);
        materialAlertDialogBuilder.setCancelable(false);
        materialAlertDialogBuilder.show();
    }

    public static void showOverlayDialog(Context context) {
        if (sHasShownOverlayDialog) {
            kotlin.collections.c0.k(context);
            return;
        }
        MaterialAlertDialogBuilder materialAlertDialogBuilder = new MaterialAlertDialogBuilder(context);
        materialAlertDialogBuilder.setTitle(com.cxincx.jz.R.string.permission_tip_title);
        materialAlertDialogBuilder.setMessage(com.cxincx.jz.R.string.auto_permission_overlay);
        materialAlertDialogBuilder.setPositiveButton(com.cxincx.jz.R.string.auto_permission_overlay_go, (DialogInterface.OnClickListener) new r(context, 0));
        materialAlertDialogBuilder.setNegativeButton(com.cxincx.jz.R.string.action_cancel, (DialogInterface.OnClickListener) null);
        materialAlertDialogBuilder.setCancelable(false);
        materialAlertDialogBuilder.show();
    }
    public void initContentView() {
        SettingAutoActivityBinding settingAutoActivityBindingInflate = SettingAutoActivityBinding.inflate(getLayoutInflater());
        this.mBinding = settingAutoActivityBindingInflate;
        setContentView(settingAutoActivityBindingInflate.getRoot());
    }
    public void initView(BaseViewModel baseViewModel) {
        int i10 = 0;
        this.mBinding.tvType.setOnClickListener(new o(this, 3));
        this.mBinding.layoutDevice.setOnClickListener(new o(this, 9));
        this.mBinding.tvDraft.setOnClickListener(new o(this, 10));
        this.mBinding.tvConfig.setOnClickListener(new o(this, 11));
        this.mBinding.layoutSmsFilter.setOnClickListener(new o(this, 12));
        this.mBinding.layoutRemark.setText(getResources().getStringArray(com.cxincx.jz.R.array.auto_remark)[com.cxincx.jz.core.state.d.S]);
        this.mBinding.layoutRemark.setOnClickListener(new o(this, 13));
        if (com.cxincx.jz.core.state.d.M) {
            this.mBinding.layoutTag.setVisibility(8);
            this.mBinding.switchChannelTag.setVisibility(8);
        } else {
            this.mBinding.layoutTag.setText(getResources().getStringArray(com.cxincx.jz.R.array.auto_tag)[com.cxincx.jz.core.state.d.T]);
            this.mBinding.layoutTag.setOnClickListener(new o(this, 14));
            this.mBinding.switchChannelTag.setChecked(com.cxincx.jz.core.state.d.N);
            this.mBinding.switchChannelTag.setOnCheckedChangeListener(new p(6));
        }
        if (com.cxincx.jz.core.state.d.L) {
            this.mBinding.layoutShop.setVisibility(8);
        } else {
            this.mBinding.layoutShop.setText(getResources().getStringArray(com.cxincx.jz.R.array.auto_tag)[com.cxincx.jz.core.state.d.U]);
            this.mBinding.layoutShop.setOnClickListener(new o(this, 15));
        }
        if (com.cxincx.jz.core.state.d.K) {
            this.mBinding.layoutMember.setVisibility(8);
        } else {
            String[] strArr = {getString(com.cxincx.jz.R.string.auto_book_default), getString(com.cxincx.jz.R.string.auto_book_default2)};
            this.mBinding.layoutMember.setText(strArr[com.cxincx.jz.core.state.d.V]);
            this.mBinding.layoutMember.setOnClickListener(new c4.a(10, this, strArr));
        }
        this.mBinding.layoutHelp.setOnClickListener(new o(this, 0));
        CommonTextTipView commonTextTipView = this.mBinding.tvCn;
        try {
            Locale locale = BaseApplication.f1092a.getResources().getConfiguration().locale;
            i10 = (locale.getLanguage().equalsIgnoreCase(new Locale("zh").getLanguage()) && "CN".equalsIgnoreCase(locale.getCountry())) ? 8 : 0;
        } catch (Exception unused) {
        }
        commonTextTipView.setVisibility(i10);
        this.mBinding.switchAuto.setChecked(com.cxincx.jz.core.state.d.g);
        android.widget.CompoundButton.OnCheckedChangeListener autoListener = new com.cxincx.jz.detail.selector.h(4, this);
        this.mBinding.switchAuto.setOnCheckedChangeListener((button,checked)->{autoListener.onCheckedChanged(button,checked);this.mBinding.getRoot().post(()->com.cxincx.jz.ui.UiAutoDashboard.refresh(this));});
        this.mBinding.switchSms.setChecked(com.cxincx.jz.core.state.d.b("open_sms", false));
        android.widget.CompoundButton.OnCheckedChangeListener smsListener = new com.cxincx.jz.detail.setting.f(29);
        this.mBinding.switchSms.setOnCheckedChangeListener((button,checked)->{smsListener.onCheckedChanged(button,checked);this.mBinding.getRoot().post(()->com.cxincx.jz.ui.UiAutoDashboard.refresh(this));});
        this.mBinding.switchShowRepeat.setChecked(com.cxincx.jz.core.state.d.f9459o);
        this.mBinding.switchShowRepeat.setOnCheckedChangeListener(new p(0));
        this.mBinding.switchSmsClip.setChecked(com.cxincx.jz.core.state.d.b("open_sms_clip", false));
        this.mBinding.switchSmsClip.setOnCheckedChangeListener(new p(1));
        this.mBinding.switchCommonType.setChecked(AppConfigEntity.a("auto_show_common_type", true));
        this.mBinding.switchCommonType.setOnCheckedChangeListener(new p(2));
        this.mBinding.switchBalanceTip.setChecked(AppConfigEntity.a("auto_show_balance_tip", true));
        this.mBinding.switchBalanceTip.setOnCheckedChangeListener(new p(3));
        this.mBinding.switchAuto.setOnClickListener(new o(this, 1));
        this.mBinding.layoutNotify.setOnClickListener(new o(this, 2));
        this.mBinding.switchSms.setOnClickListener(new o(this, 4));
        this.mBinding.switchOpenSetting.setChecked(AppConfigEntity.a("auto_setting", true));
        this.mBinding.switchOpenSetting.setOnCheckedChangeListener(new p(4));
        this.mBinding.tvDetail.setOnClickListener(new o(this, 5));
        this.mBinding.tvDetailSms.setOnClickListener(new o(this, 6));
        this.mBinding.tvAccount.setOnClickListener(new o(this, 7));
        boolean z4 = com.cxincx.jz.core.state.d.I;
        if (z4) {
            this.mBinding.tvBookName.setVisibility(8);
        } else {
            long j3 = z4 ? com.cxincx.jz.core.state.d.s().a().id : com.cxincx.jz.core.state.d.f9450h;
            if (j3 > 0) {
                AccountBookEntity accountBookEntity = (AccountBookEntity) com.cxincx.jz.core.db.h.n(AccountBookEntity.class).d(j3);
                if (accountBookEntity == null || accountBookEntity.isDelete) {
                    com.cxincx.jz.core.state.d.f9450h = 0L;
                    AppConfigEntity.d(0L, "auto_book");
                    this.mBinding.tvBookName.setText(com.cxincx.jz.R.string.auto_book_default_cur);
                } else {
                    this.mBinding.tvBookName.setText(accountBookEntity.name);
                }
            } else if (j3 == -1) {
                this.mBinding.tvBookName.setText(com.cxincx.jz.R.string.auto_book_default);
            } else {
                this.mBinding.tvBookName.setText(com.cxincx.jz.R.string.auto_book_default_cur);
            }
            this.mBinding.tvBookName.setOnClickListener(new o(this, 8));
        }
        this.mBinding.switchRemoveRecent.setChecked(com.cxincx.jz.core.state.d.f9460p);
        this.mBinding.switchRemoveRecent.setOnCheckedChangeListener(new p(5));

        LinearLayout parent = (LinearLayout) this.mBinding.layoutNotify.getParent();
        int insertIndex = parent.indexOfChild(this.mBinding.layoutNotify) + 1;
        int vPad = f1.b.j(this, 12.0f);

        CommonSettingTextView styleItem = new CommonSettingTextView(this, null);
        styleItem.setTag("auto_card_style_row");
        styleItem.setTitle("识别卡片设置");
        styleItem.setText("");
        styleItem.removeView(styleItem.f2422b);
        TextView styleSub = new TextView(this, null, 0, com.cxincx.jz.R.style.Text_SettingItemSubTitle);
        styleSub.setText("自定义自动记账弹出卡片的样式与外观");
        styleSub.setPadding(0, f1.b.j(this, 4.0f), 0, 0);
        styleItem.d = styleSub;
        LinearLayout styleTitleBox = new LinearLayout(this);
        styleTitleBox.setOrientation(LinearLayout.VERTICAL);
        styleTitleBox.addView(styleItem.f2422b, new LinearLayout.LayoutParams(LinearLayout.LayoutParams.WRAP_CONTENT, LinearLayout.LayoutParams.WRAP_CONTENT));
        styleTitleBox.addView(styleSub, new LinearLayout.LayoutParams(LinearLayout.LayoutParams.WRAP_CONTENT, LinearLayout.LayoutParams.WRAP_CONTENT));
        styleTitleBox.setPadding(0, vPad, 0, vPad);
        styleItem.addView(styleTitleBox, 1, new LinearLayout.LayoutParams(0, LinearLayout.LayoutParams.WRAP_CONTENT, 1.0f));
        com.cxincx.jz.core.util.j.e(styleItem.c, com.cxincx.jz.R.drawable.ic_arrow_right, com.cxincx.jz.core.util.c.e(this));
        styleItem.setOnClickListener(new android.view.View.OnClickListener() {
            @Override
            public void onClick(android.view.View v) {
                startActivity(new Intent(AutoSettingActivity.this, AutoCardSettingActivity.class));
            }
        });
        parent.addView(styleItem, insertIndex, new LinearLayout.LayoutParams(LinearLayout.LayoutParams.MATCH_PARENT, LinearLayout.LayoutParams.WRAP_CONTENT));

        CommonSettingTextView aiItem = new CommonSettingTextView(this, null);
        aiItem.setTag("ai_auto_row");
        aiItem.setTitle("AI 识别设置");
        aiItem.setText("");
        aiItem.removeView(aiItem.f2422b);
        TextView aiSub = new TextView(this, null, 0, com.cxincx.jz.R.style.Text_SettingItemSubTitle);
        aiSub.setText("配置大模型接口，辅助解析复杂账单页面");
        aiSub.setPadding(0, f1.b.j(this, 4.0f), 0, 0);
        aiItem.d = aiSub;
        LinearLayout aiTitleBox = new LinearLayout(this);
        aiTitleBox.setOrientation(LinearLayout.VERTICAL);
        aiTitleBox.addView(aiItem.f2422b, new LinearLayout.LayoutParams(LinearLayout.LayoutParams.WRAP_CONTENT, LinearLayout.LayoutParams.WRAP_CONTENT));
        aiTitleBox.addView(aiSub, new LinearLayout.LayoutParams(LinearLayout.LayoutParams.WRAP_CONTENT, LinearLayout.LayoutParams.WRAP_CONTENT));
        aiTitleBox.setPadding(0, vPad, 0, vPad);
        aiItem.addView(aiTitleBox, 1, new LinearLayout.LayoutParams(0, LinearLayout.LayoutParams.WRAP_CONTENT, 1.0f));
        com.cxincx.jz.core.util.j.e(aiItem.c, com.cxincx.jz.R.drawable.ic_arrow_right, com.cxincx.jz.core.util.c.e(this));
        aiItem.setOnClickListener(new android.view.View.OnClickListener() {
            @Override
            public void onClick(android.view.View v) {
                startActivity(new Intent(AutoSettingActivity.this, AutoAiSettingActivity.class));
            }
        });
        parent.addView(aiItem, insertIndex + 1, new LinearLayout.LayoutParams(LinearLayout.LayoutParams.MATCH_PARENT, LinearLayout.LayoutParams.WRAP_CONTENT));
        OcrSettingHelper.addOcrRow(this, parent, insertIndex + 2, vPad);

        CommonSettingTextView notifyBillItem = new CommonSettingTextView(this, null);
        notifyBillItem.setTag("notify_bill_row");
        notifyBillItem.setTitle("通知栏识别设置");
        notifyBillItem.setText("");
        notifyBillItem.removeView(notifyBillItem.f2422b);
        TextView notifyBillSub = new TextView(this, null, 0, com.cxincx.jz.R.style.Text_SettingItemSubTitle);
        notifyBillSub.setText("监听微信、支付宝及银行动账通知，不受页面改版影响");
        notifyBillSub.setPadding(0, f1.b.j(this, 4.0f), 0, 0);
        notifyBillItem.d = notifyBillSub;
        LinearLayout notifyBillTitleBox = new LinearLayout(this);
        notifyBillTitleBox.setOrientation(LinearLayout.VERTICAL);
        notifyBillTitleBox.addView(notifyBillItem.f2422b, new LinearLayout.LayoutParams(LinearLayout.LayoutParams.WRAP_CONTENT, LinearLayout.LayoutParams.WRAP_CONTENT));
        notifyBillTitleBox.addView(notifyBillSub, new LinearLayout.LayoutParams(LinearLayout.LayoutParams.WRAP_CONTENT, LinearLayout.LayoutParams.WRAP_CONTENT));
        notifyBillTitleBox.setPadding(0, vPad, 0, vPad);
        notifyBillItem.addView(notifyBillTitleBox, 1, new LinearLayout.LayoutParams(0, LinearLayout.LayoutParams.WRAP_CONTENT, 1.0f));
        com.cxincx.jz.core.util.j.e(notifyBillItem.c, com.cxincx.jz.R.drawable.ic_arrow_right, com.cxincx.jz.core.util.c.e(this));
        notifyBillItem.setOnClickListener(new android.view.View.OnClickListener() {
            @Override
            public void onClick(android.view.View v) {
                startActivity(new Intent(AutoSettingActivity.this, AutoNotificationSettingActivity.class));
            }
        });
        parent.addView(notifyBillItem, insertIndex + 3, new LinearLayout.LayoutParams(LinearLayout.LayoutParams.MATCH_PARENT, LinearLayout.LayoutParams.WRAP_CONTENT));
        com.cxincx.jz.ui.UiAutoDashboard.arrange(this);
    }
    @Override public void onResume() { super.onResume(); com.cxincx.jz.ui.UiAutoDashboard.refresh(this); }
    public BaseViewModel initViewModel(Bundle bundle) {
        return null;
    }
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(com.cxincx.jz.R.menu.common_action_menu_info_circle, menu);
        return true;
    }
    public boolean onOptionsItemSelected(@NonNull MenuItem menuItem) {
        if (menuItem.getItemId() != com.cxincx.jz.R.id.action_info) {
            return super.onOptionsItemSelected(menuItem);
        }
        HelpActivity.start(getActivity(), "file:///android_asset/support/auto/index.html");
        return true;
    }
    public void onStart() {
        super.onStart();
        RootAutoHelper.enable(this);
        if (this.mBinding.switchAuto.c.isChecked() && (!canUse() || !k0.a.y(this))) {
            this.mBinding.switchAuto.setChecked(false);
        }
        if (this.mBinding.switchSms.c.isChecked()) {
            if (canUse() && com.cxincx.jz.core.state.d.b("open_sms", false)) {
                return;
            }
            this.mBinding.switchSms.setChecked(false);
        }
    }
}
