package com.ledger.base.activity;

import android.content.Intent;
import android.os.Bundle;
import android.view.MenuItem;
import androidx.activity.OnBackPressedCallback;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.annotation.Nullable;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;

/* JADX INFO: loaded from: classes3.dex */
public abstract class BaseActivity extends AppCompatActivity {
    public BaseFragment mCurFragment;
    public boolean isFirstStart = true;
    public boolean mHasPaused = false;

    public void addFragment(int i10, BaseFragment baseFragment, String str) {
        if (baseFragment == null) {
            return;
        }
        FragmentTransaction fragmentTransactionBeginTransaction = getSupportFragmentManager().beginTransaction();
        fragmentTransactionBeginTransaction.add(i10, baseFragment, str);
        fragmentTransactionBeginTransaction.commitAllowingStateLoss();
    }

    public void changeFragment(int i10, BaseFragment baseFragment, String str) {
        if (baseFragment != this.mCurFragment) {
            FragmentTransaction fragmentTransactionBeginTransaction = getSupportFragmentManager().beginTransaction();
            BaseFragment baseFragment2 = this.mCurFragment;
            if (baseFragment2 != null) {
                baseFragment2.onHide();
                fragmentTransactionBeginTransaction.hide(this.mCurFragment);
            }
            if (baseFragment.isAdded()) {
                baseFragment.onShow();
                fragmentTransactionBeginTransaction.show(baseFragment);
            } else {
                fragmentTransactionBeginTransaction.add(i10, baseFragment, str);
                fragmentTransactionBeginTransaction.setTransition(0);
            }
            fragmentTransactionBeginTransaction.commitAllowingStateLoss();
            this.mCurFragment = baseFragment;
        }
    }

    public BaseActivity getActivity() {
        return this;
    }

    public BaseFragment getCurrentFragment() {
        return this.mCurFragment;
    }

    public boolean getDisplayHomeAsUpEnabled() {
        return true;
    }

    public void initActionBar() {
        ActionBar supportActionBar = getSupportActionBar();
        if (supportActionBar != null) {
            supportActionBar.setDisplayHomeAsUpEnabled(getDisplayHomeAsUpEnabled());
        }
    }

    public void initActivityResultCallback() {
    }

    public void initBackPressedCallback() {
        getOnBackPressedDispatcher().addCallback(this, new OnBackPressedCallback(true) { // from class: com.ledger.base.activity.BaseActivity.1
            public void handleOnBackPressed() {
                if (BaseActivity.this.notifyFragmentOnBackPressed() || BaseActivity.this.onBackPressedCompat()) {
                    return;
                }
                setEnabled(false);
                BaseActivity.this.performBackPressed();
            }
        });
    }

    public abstract void initContentView();

    public void initStatusBar() {
    }

    public void initTheme() {
    }

    public abstract void initView(Bundle bundle);

    public boolean isFinishingOrDestroyed() {
        return isFinishing() || isDestroyed();
    }

    public boolean isFirstStart() {
        return this.isFirstStart;
    }

    public boolean isPaused() {
        return this.mHasPaused;
    }

    public boolean notifyFragmentOnBackPressed() {
        for (Fragment fragment : getSupportFragmentManager().getFragments()) {
            if (fragment.isVisible()) {
                if ((fragment instanceof BaseFragment) && ((BaseFragment) fragment).onBackPressed()) {
                    return true;
                }
                for (Fragment fragment2 : fragment.getChildFragmentManager().getFragments()) {
                    if ((fragment2 instanceof BaseFragment) && fragment2.isVisible() && ((BaseFragment) fragment2).onBackPressed()) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public boolean onBackPressedCompat() {
        return false;
    }
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        initTheme();
        initContentView();
        initStatusBar();
        initView(bundle);
        initActionBar();
        initActivityResultCallback();
        initBackPressedCallback();
    }
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() != 16908332 || !getDisplayHomeAsUpEnabled()) {
            return super.onOptionsItemSelected(menuItem);
        }
        performBackPressed();
        return true;
    }
    public void onPause() {
        super.onPause();
        this.mHasPaused = true;
    }
    public void onResume() {
        super.onResume();
        this.mHasPaused = false;
        if (this.isFirstStart) {
            this.isFirstStart = false;
        }
    }

    public void performBackPressed() {
        getOnBackPressedDispatcher().onBackPressed();
    }

    public ActivityResultLauncher<Intent> registerForActivityResult(BaseActivityResultCallback baseActivityResultCallback) {
        return registerForActivityResult(new ActivityResultContracts.StartActivityForResult(), baseActivityResultCallback);
    }

    public void removeFragment(BaseFragment baseFragment) {
        if (baseFragment == null) {
            return;
        }
        FragmentTransaction fragmentTransactionBeginTransaction = getSupportFragmentManager().beginTransaction();
        fragmentTransactionBeginTransaction.remove(baseFragment);
        fragmentTransactionBeginTransaction.commitAllowingStateLoss();
    }

    public void replaceFragment(int i10, BaseFragment baseFragment, String str) {
        if (baseFragment == null) {
            return;
        }
        FragmentTransaction fragmentTransactionBeginTransaction = getSupportFragmentManager().beginTransaction();
        fragmentTransactionBeginTransaction.replace(i10, baseFragment, str);
        fragmentTransactionBeginTransaction.commitAllowingStateLoss();
    }

    public void setActionBarSubtitle(int i10) {
        ActionBar supportActionBar = getSupportActionBar();
        if (supportActionBar != null) {
            supportActionBar.setSubtitle(i10);
        }
    }

    public void setActionBarSubtitle(String str) {
        ActionBar supportActionBar = getSupportActionBar();
        if (supportActionBar != null) {
            supportActionBar.setSubtitle(str);
        }
    }

    public void setActionBarTitle(int i10) {
        ActionBar supportActionBar = getSupportActionBar();
        if (supportActionBar != null) {
            supportActionBar.setTitle(i10);
        }
    }

    public void setActionBarTitle(String str) {
        ActionBar supportActionBar = getSupportActionBar();
        if (supportActionBar != null) {
            supportActionBar.setTitle(str);
        }
    }
}
