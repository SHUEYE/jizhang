package com.cxincx.jz.setting;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import androidx.core.app.NotificationCompat;
import com.cxincx.base.activity.BaseApplication;
import com.cxincx.base.activity.BaseViewModel;
import com.cxincx.jz.base.XxActivity;
import com.cxincx.jz.databinding.SettingAboutActivityBinding;
import com.cxincx.jz.setting.update.VersionModel;
import com.hjq.permissions.Permission;
import com.hjq.permissions.XXPermissions;
import com.hjq.toast.Toaster;
import java.util.LinkedList;

/* JADX INFO: loaded from: classes3.dex */
public class AboutActivity extends XxActivity<BaseViewModel> {
    public SettingAboutActivityBinding mBinding;

    /* JADX INFO: Access modifiers changed from: private */
    public void openLog() {
        if (XXPermissions.isGranted(getActivity(), Permission.MANAGE_EXTERNAL_STORAGE)) {
            openLogSuccess();
        } else {
            XXPermissions.with(this).permission(Permission.MANAGE_EXTERNAL_STORAGE).request(new b(this));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void openLogSuccess() {
        Toaster.show((CharSequence) "已开启日志输出");
        com.cxincx.jz.core.state.d.A(Boolean.TRUE, "write_log");
        kotlin.reflect.w.F(true, true);
        showLog();
    }

    public void showLog() {
        if (!com.cxincx.jz.core.state.d.b("write_log", false)) {
            this.mBinding.layoutLog.setVisibility(8);
            return;
        }
        this.mBinding.layoutLog.setVisibility(0);
        this.mBinding.tvLog.setText(getString(com.cxincx.jz.R.string.setting_about_log, "Build " + o1.h.y(1784107449536L) + " Release"));
        this.mBinding.btnCloseLog.setOnClickListener(new a(this, 3));
    }

    public static void start(Context context) {
        context.startActivity(new Intent(context, (Class<?>) AboutActivity.class));
    }
    public View getAppBarLiftTargetView(View view) {
        return this.mBinding.scrollView;
    }
    public void initContentView() {
        SettingAboutActivityBinding settingAboutActivityBindingInflate = SettingAboutActivityBinding.inflate(getLayoutInflater());
        this.mBinding = settingAboutActivityBindingInflate;
        setContentView(settingAboutActivityBindingInflate.getRoot());
    }

    /* JADX DEBUG: Multi-variable search result rejected for r2v2, resolved type: java.lang.Object[] */
    /* JADX DEBUG: Multi-variable search result rejected for r2v3, resolved type: java.lang.Object[] */
    /* JADX WARN: Multi-variable type inference failed */
    public void initView(BaseViewModel baseViewModel) {
        this.mBinding.tvIcp.setVisibility(View.GONE);
        this.mBinding.scrollView.removeAllViews();
        this.mBinding.scrollView.addView(com.cxincx.jz.ui.UiReleaseNotes.content(this));
        setTitle("更新说明");
    }
    public BaseViewModel initViewModel(Bundle bundle) {
        return null;
    }
}
