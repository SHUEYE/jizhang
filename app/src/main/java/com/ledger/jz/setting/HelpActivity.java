// Modified for source publication: local configuration and missing-configuration handling.
package com.ledger.jz.setting;

import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.webkit.URLUtil;
import com.ledger.jz.databinding.SettingFeedbackDialogBinding;
import com.ledger.jz.widget.CommonWebViewActivity;
import com.google.android.material.dialog.MaterialAlertDialogBuilder;

/* JADX INFO: loaded from: classes3.dex */
public class HelpActivity extends CommonWebViewActivity {
    public Dialog mFeedbackDialog;
    public MenuItem mFeedbackMenu;

    public void dismissFeedbackDialog() {
        Dialog dialog = this.mFeedbackDialog;
        if (dialog == null || !dialog.isShowing()) {
            return;
        }
        this.mFeedbackDialog.dismiss();
        this.mFeedbackDialog = null;
    }

    public void showFeedbackDialog() {
        SettingFeedbackDialogBinding settingFeedbackDialogBindingInflate = SettingFeedbackDialogBinding.inflate(getLayoutInflater());
        MaterialAlertDialogBuilder materialAlertDialogBuilder = new MaterialAlertDialogBuilder(this);
        materialAlertDialogBuilder.setView((View) settingFeedbackDialogBindingInflate.getRoot());
        this.mFeedbackDialog = materialAlertDialogBuilder.create();
        settingFeedbackDialogBindingInflate.layoutWx.setOnClickListener(new j0(this, 0));
        settingFeedbackDialogBindingInflate.layoutCoolapk.setOnClickListener(new j0(this, 1));
        this.mFeedbackDialog.show();
    }

    public static void start(Context context) {
        start(context, "file:///android_asset/support/index.html");
    }

    public static void start(Context context, String str) {
        Intent intent = new Intent(context, (Class<?>) HelpActivity.class);
        intent.putExtra("init2", str);
        context.startActivity(intent);
    }
    public void onCloseBtnUpdate(boolean z4) {
        if (z4) {
            this.mFeedbackMenu.setShowAsAction(0);
        } else {
            this.mFeedbackMenu.setShowAsAction(2);
        }
    }
    public boolean onCreateOptionsMenu(Menu menu) {
        super.onCreateOptionsMenu(menu);
        getMenuInflater().inflate(com.ledger.jz.R.menu.activity_menu_help, menu);
        this.mMenuBrowser.setVisible(true);
        this.mFeedbackMenu = menu.findItem(com.ledger.jz.R.id.action_feedback);
        return true;
    }
    public void onDestroy() {
        super.onDestroy();
        dismissFeedbackDialog();
    }
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() == com.ledger.jz.R.id.action_feedback) {
            showFeedbackDialog();
            return true;
        }
        if (menuItem.getItemId() != com.ledger.jz.R.id.action_browser) {
            return super.onOptionsItemSelected(menuItem);
        }
        String url = this.mBinding.webView.getUrl();
        if (URLUtil.isAssetUrl(url)) {
            url = url.replace("file:///android_asset/support/", (com.ledger.jz.BuildConfig.LEGACY_SERVICE_BASE_URL + "/support/"));
        }
        kotlin.collections.c0.j(this, url);
        return true;
    }
    public void setActionBarTitle(String str) {
        if (str != null && str.contains(" · 记账")) {
            str = str.substring(0, str.indexOf(" · 记账"));
        }
        super.setActionBarTitle(str);
    }
}
