package com.cxincx.jz.setting;

import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.cxincx.base.activity.BaseViewModel;
import com.cxincx.jz.base.XxActivity;
import com.cxincx.jz.databinding.SettingAppWidgetDataActivityBinding;
import com.cxincx.jz.entity.AccountBookEntity;
import com.cxincx.jz.entity.ConfigEntity;
import com.cxincx.jz.widget.appwidget.AppWidget;
import com.hjq.toast.Toaster;

/* JADX INFO: loaded from: classes3.dex */
public class AppWidgetDataSettingActivity extends XxActivity<BaseViewModel> {
    public SettingAppWidgetDataActivityBinding mBinding;
    public ConfigEntity.DataConfig mDataConfig;

    public static Intent create(Context context, double d, double d7, double d10) {
        Intent intent = new Intent(context, (Class<?>) AppWidgetDataSettingActivity.class);
        intent.putExtra("init", d);
        intent.putExtra("init2", d7);
        intent.putExtra("init3", d10);
        return intent;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handle() {
        if (!this.mDataConfig.equals(com.cxincx.jz.core.state.d.s().f())) {
            com.cxincx.jz.core.state.d.s().l(this.mDataConfig);
            AppWidget.c(true, true);
            Toaster.show(com.cxincx.jz.R.string.save_success);
        }
        finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void save() {
        if (com.cxincx.jz.core.state.d.A) {
            handle();
        } else {
            o1.a.w(this, 7, new com.cxincx.jz.chart.g(4, this), null, true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showItems(DialogInterface.OnClickListener onClickListener) {
        com.cxincx.jz.widget.dialog.d.o(this, ConfigEntity.k(), true, onClickListener);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateAction() {
        int i10 = this.mDataConfig.action;
        if (i10 == 1) {
            this.mBinding.tvAction.setText(com.cxincx.jz.R.string.setting_action_app);
        } else if (i10 == 2) {
            this.mBinding.tvAction.setText(com.cxincx.jz.R.string.setting_action_both);
        } else {
            this.mBinding.tvAction.setText(com.cxincx.jz.R.string.setting_action_add);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateStyle() {
        int color;
        String[] stringArray = getResources().getStringArray(com.cxincx.jz.R.array.setting_style_widget);
        int i10 = this.mDataConfig.style;
        if (i10 == 1) {
            this.mBinding.imgBg.setImageResource(com.cxincx.jz.R.drawable.bg_app_widget_dark);
            color = getColor(n2.c.white_70);
            this.mBinding.tvStyle.setText(stringArray[1]);
        } else if (i10 == 0) {
            this.mBinding.imgBg.setImageResource(com.cxincx.jz.R.drawable.bg_app_widget);
            color = getColor(com.cxincx.jz.R.color.app_widget_text_secondary);
            this.mBinding.tvStyle.setText(stringArray[0]);
        } else {
            this.mBinding.tvStyle.setText(stringArray[2]);
            this.mBinding.imgBg.setImageResource(com.cxincx.jz.R.drawable.bg_app_widget_auto);
            color = getColor(com.cxincx.jz.R.color.app_widget_auto_text_sub);
        }
        if (this.mDataConfig.style == 2) {
            this.mBinding.ckbColor.setEnabled(false);
            this.mBinding.tvLeftValue.setTextColor(getColor(com.cxincx.jz.R.color.app_widget_auto_text));
            this.mBinding.tvCenterValue.setTextColor(getColor(com.cxincx.jz.R.color.app_widget_auto_text));
            this.mBinding.tvRightValue.setTextColor(getColor(com.cxincx.jz.R.color.app_widget_auto_text));
        } else {
            this.mBinding.ckbColor.setEnabled(true);
            TextView textView = this.mBinding.tvLeftValue;
            ConfigEntity.DataConfig dataConfig = this.mDataConfig;
            textView.setTextColor(dataConfig.getTextColor(this, dataConfig.f1789a1));
            TextView textView2 = this.mBinding.tvCenterValue;
            ConfigEntity.DataConfig dataConfig2 = this.mDataConfig;
            textView2.setTextColor(dataConfig2.getTextColor(this, dataConfig2.f1790a2));
            TextView textView3 = this.mBinding.tvRightValue;
            ConfigEntity.DataConfig dataConfig3 = this.mDataConfig;
            textView3.setTextColor(dataConfig3.getTextColor(this, dataConfig3.a3));
        }
        this.mBinding.tvLeftTitle.setTextColor(color);
        this.mBinding.tvCenterTitle.setTextColor(color);
        this.mBinding.tvRightTitle.setTextColor(color);
    }
    public View getAppBarLiftTargetView(View view) {
        return null;
    }
    public void initContentView() {
        SettingAppWidgetDataActivityBinding settingAppWidgetDataActivityBindingInflate = SettingAppWidgetDataActivityBinding.inflate(getLayoutInflater());
        this.mBinding = settingAppWidgetDataActivityBindingInflate;
        setContentView(settingAppWidgetDataActivityBindingInflate.getRoot());
    }
    public void initFitsSystemView(View view) {
        u2.b.b(0, this.mBinding.bottomBar);
    }
    public void initView(BaseViewModel baseViewModel) {
        this.mBinding.seekbar.addOnChangeListener(new g(this));
        this.mBinding.seekbar.setValue(this.mDataConfig.alpha);
        this.mBinding.tvLeftTitle.setText(this.mDataConfig.getA1Name());
        this.mBinding.tvCenterTitle.setText(this.mDataConfig.getA2Name());
        this.mBinding.tvRightTitle.setText(this.mDataConfig.getA3Name());
        this.mBinding.tvType1.setText(this.mDataConfig.getA1Name());
        this.mBinding.tvType2.setText(this.mDataConfig.getA2Name());
        this.mBinding.tvType3.setText(this.mDataConfig.getA3Name());
        updateStyle();
        updateAction();
        this.mBinding.ckbColor.setChecked(this.mDataConfig.color);
        this.mBinding.ckbColor.setOnCheckedChangeListener(new h(this));
        this.mBinding.ckbMatch.setChecked(this.mDataConfig.match);
        this.mBinding.ckbMatch.setOnCheckedChangeListener(new i(this));
        this.mBinding.tvStyle.setOnClickListener(new e(this, 1));
        this.mBinding.tvAction.setOnClickListener(new e(this, 2));
        this.mBinding.tvType1.setOnClickListener(new e(this, 3));
        this.mBinding.tvType2.setOnClickListener(new e(this, 4));
        this.mBinding.tvType3.setOnClickListener(new e(this, 5));
        if (com.cxincx.jz.core.state.d.I) {
            this.mBinding.layoutBook.setVisibility(8);
        } else {
            long book = this.mDataConfig.getBook();
            if (book > 0) {
                AccountBookEntity accountBookEntity = (AccountBookEntity) com.cxincx.jz.core.db.h.n(AccountBookEntity.class).d(book);
                if (accountBookEntity == null || accountBookEntity.isDelete) {
                    this.mDataConfig.book = 0L;
                    this.mBinding.layoutBook.setText(com.cxincx.jz.R.string.auto_book_default_cur);
                } else {
                    this.mBinding.layoutBook.setText(accountBookEntity.name);
                }
            } else {
                this.mBinding.layoutBook.setText(com.cxincx.jz.R.string.auto_book_default_cur);
            }
            this.mBinding.layoutBook.setOnClickListener(new e(this, 6));
        }
        this.mBinding.btnSave.setOnClickListener(new e(this, 0));
        new f(this).f(new Void[0]);
    }
    public BaseViewModel initViewModel(Bundle bundle) {
        this.mDataConfig = new ConfigEntity.DataConfig(com.cxincx.jz.core.state.d.s().f());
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
        HelpActivity.start(getActivity(), "file:///android_asset/support/common/widget.html");
        return true;
    }
}
