package com.cxincx.jz.setting.export;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.Toolbar;
import androidx.fragment.app.FragmentManager;
import com.cxincx.base.activity.BaseViewModel;
import com.cxincx.jz.base.XxActivity;
import com.cxincx.jz.databinding.SettingBackupActivityBinding;
import com.cxincx.jz.setting.HelpActivity;
import com.hjq.toast.Toaster;
import com.ogaclejapan.smarttablayout.utils.v4.FragmentPagerItemAdapter;
import com.ogaclejapan.smarttablayout.utils.v4.FragmentPagerItems;

/* JADX INFO: loaded from: classes3.dex */
public class ExportImportHomeActivity extends XxActivity<BaseViewModel> {
    public SettingBackupActivityBinding mBinding;
    public String mImportPath;

    public void handleIntent(Intent intent) {
        this.mImportPath = null;
        if (intent != null) {
            if (!"android.intent.action.SEND".equals(intent.getAction())) {
                if ("android.intent.action.VIEW".equals(intent.getAction())) {
                    handleUri(intent.getData());
                }
            } else {
                if (intent.getClipData() == null || intent.getClipData().getItemCount() <= 0) {
                    return;
                }
                handleUri(intent.getClipData().getItemAt(0).getUri());
            }
        }
    }

    public void handleUri(Uri uri) {
        if (uri != null) {
            if (s4.d.c(uri.getPath())) {
                try {
                    try {
                    this.mImportPath = com.cxincx.jz.core.state.d.g(this, uri);
                } catch (Throwable _t) {
                    throw new RuntimeException(_t);
                }
                } catch (Throwable _t) {
                    throw new RuntimeException(_t);
                }
            } else {
                Toaster.showLong(com.cxincx.jz.R.string.setting_import_file_error);
            }
        }
    }

    public static void start(Context context, boolean z4) {
        Intent intent = new Intent(context, (Class<?>) ExportImportHomeActivity.class);
        if (z4) {
            intent.putExtra("init", 1);
        }
        context.startActivity(intent);
    }

    public String getImportPath() {
        return this.mImportPath;
    }
    public void initContentView() {
        SettingBackupActivityBinding settingBackupActivityBindingInflate = SettingBackupActivityBinding.inflate(getLayoutInflater());
        this.mBinding = settingBackupActivityBindingInflate;
        setContentView(settingBackupActivityBindingInflate.getRoot());
    }
    public void initView(BaseViewModel baseViewModel) {
        setSupportActionBar((Toolbar) findViewById(com.cxincx.jz.R.id.toolbar));
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        i7.b bVarWith = FragmentPagerItems.with(this);
        bVarWith.b(ImportFragment.class, com.cxincx.jz.R.string.setting_export_import);
        bVarWith.b(ExportFragment.class, com.cxincx.jz.R.string.setting_export_export);
        FragmentPagerItemAdapter fragmentPagerItemAdapter = new FragmentPagerItemAdapter(supportFragmentManager, bVarWith.f6501a);
        this.mBinding.viewpager.setOffscreenPageLimit(2);
        this.mBinding.viewpager.setAdapter(fragmentPagerItemAdapter);
        SettingBackupActivityBinding settingBackupActivityBinding = this.mBinding;
        settingBackupActivityBinding.tabs.setupWithViewPager(settingBackupActivityBinding.viewpager);
        this.mBinding.viewpager.setCurrentItem(getIntent().getIntExtra("init", 0));
    }
    public BaseViewModel initViewModel(Bundle bundle) {
        return null;
    }
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        handleIntent(getIntent());
    }
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(com.cxincx.jz.R.menu.common_action_menu_info_circle, menu);
        return true;
    }
    public void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        handleIntent(intent);
        da.e.b().e(new q4.a());
        if (this.mImportPath == null || this.mBinding.viewpager.getCurrentItem() == 0) {
            return;
        }
        this.mBinding.viewpager.setCurrentItem(0);
    }
    public boolean onOptionsItemSelected(@NonNull MenuItem menuItem) {
        if (menuItem.getItemId() != com.cxincx.jz.R.id.action_info) {
            return super.onOptionsItemSelected(menuItem);
        }
        HelpActivity.start(getActivity(), "file:///android_asset/support/common/import.html");
        return true;
    }
    public boolean useSystemActionBar() {
        return false;
    }
}
