package com.cxincx.jz.widget;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.webkit.URLUtil;
import com.cxincx.base.activity.BaseViewModel;
import com.cxincx.base.webview.CommonWebView;
import com.cxincx.jz.base.XxLoadingActivity;
import com.cxincx.jz.databinding.CommonWebviewActivityBinding;
import com.cxincx.jz.core.util.DeviceUtil;
import kotlin.collections.c0;

/* JADX INFO: loaded from: classes3.dex */
public class CommonWebViewActivity extends XxLoadingActivity<BaseViewModel> {
    public CommonWebviewActivityBinding mBinding;
    public MenuItem mMenuBrowser;
    public MenuItem mMenuClose;

    public static void start(Context context, String str, String str2) {
        Intent intent = new Intent(context, (Class<?>) CommonWebViewActivity.class);
        intent.putExtra("init", str);
        intent.putExtra("init2", str2);
        context.startActivity(intent);
    }
    public View getAppBarLiftTargetView(View view) {
        return null;
    }
    public void initContentView() {
        CommonWebviewActivityBinding commonWebviewActivityBindingInflate = CommonWebviewActivityBinding.inflate(getLayoutInflater());
        this.mBinding = commonWebviewActivityBindingInflate;
        setContentView(commonWebviewActivityBindingInflate.getRoot());
    }
    public void initFitsSystemView(View view) {
    }
    public void initView(BaseViewModel baseViewModel) {
        boolean z4 = false;
        this.mContentView.setVisibility(0);
        if (!u2.b.d()) {
            this.mAppBarLayout.setBackgroundColor(-1);
        }
        this.mBinding.webView.setWebViewListener(new g(0, this));
        String stringExtra = getIntent().getStringExtra("init");
        if (TextUtils.isEmpty(stringExtra)) {
            this.mBinding.webView.setWebChromeClient(new h(this, 0));
        } else {
            setActionBarTitle(stringExtra);
        }
        String stringExtra2 = getIntent().getStringExtra("init2");
        CommonWebView commonWebView = this.mBinding.webView;
        commonWebView.getClass();
        if (!TextUtils.isEmpty(stringExtra2)) {
            Context context = commonWebView.getContext();
            if (context instanceof Activity) {
                Activity activity = (Activity) context;
                if (!activity.isFinishing()) {
                    z4 = !activity.isDestroyed();
                }
            }
            if (z4) {
                if (!URLUtil.isNetworkUrl(stringExtra2) || DeviceUtil.isOnline(commonWebView.getContext())) {
                    commonWebView.loadUrl(stringExtra2);
                    return;
                }
                w2.b bVar = commonWebView.f1111a;
                if (bVar != null) {
                    ((g) bVar).a(-6);
                    return;
                }
                return;
            }
        }
        w2.b bVar2 = commonWebView.f1111a;
        if (bVar2 != null) {
            ((g) bVar2).a(-12);
        }
    }
    public BaseViewModel initViewModel(Bundle bundle) {
        return null;
    }
    public boolean onBackPressedCompat() {
        if (!this.mBinding.webView.canGoBack()) {
            return false;
        }
        this.mBinding.webView.goBack();
        return true;
    }

    public void onCloseBtnUpdate(boolean z4) {
    }
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(com.cxincx.jz.R.menu.activity_menu_webview, menu);
        this.mMenuClose = menu.findItem(com.cxincx.jz.R.id.action_close);
        this.mMenuBrowser = menu.findItem(com.cxincx.jz.R.id.action_browser);
        if (URLUtil.isNetworkUrl(getIntent().getStringExtra("init2"))) {
            this.mMenuBrowser.setVisible(true);
        }
        return true;
    }
    public void onDestroy() {
        this.mBinding.webView.destroy();
        super.onDestroy();
    }
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() == com.cxincx.jz.R.id.action_close) {
            finish();
            return true;
        }
        if (menuItem.getItemId() != com.cxincx.jz.R.id.action_browser) {
            return super.onOptionsItemSelected(menuItem);
        }
        c0.j(this, this.mBinding.webView.getUrl());
        return true;
    }
    public void onPause() {
        super.onPause();
        this.mBinding.webView.onPause();
    }
    public void onResume() {
        super.onResume();
        this.mBinding.webView.onResume();
    }
}
