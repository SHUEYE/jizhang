package com.cxincx.base.activity;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentTransaction;
import com.hjq.toast.Toaster;

/* JADX INFO: loaded from: classes3.dex */
public abstract class BaseFragment extends Fragment {
    public boolean isFirstStart = true;
    public boolean mHasPaused = true;
    public View mView;

    public void addFragment(int i10, BaseFragment baseFragment, String str) {
        if (baseFragment == null) {
            return;
        }
        FragmentTransaction fragmentTransactionBeginTransaction = getChildFragmentManager().beginTransaction();
        fragmentTransactionBeginTransaction.add(i10, baseFragment, str);
        fragmentTransactionBeginTransaction.commitAllowingStateLoss();
    }

    public <T extends View> T findViewById(int i10) {
        return (T) this.mView.findViewById(i10);
    }

    public BaseActivity getBaseActivity() {
        return (BaseActivity) getActivity();
    }

    public int getColor(int i10) {
        Context activity = getActivity();
        if (activity == null) {
            activity = BaseApplication.f1092a;
        }
        return activity.getColor(i10);
    }

    public ActionBar getSupportActionBar() {
        AppCompatActivity appCompatActivity = (AppCompatActivity) getActivity();
        if (appCompatActivity == null) {
            return null;
        }
        return appCompatActivity.getSupportActionBar();
    }

    public abstract View inflateLayoutView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup);

    public abstract void initView(View view);

    public boolean isActivityFinishing() {
        FragmentActivity activity = getActivity();
        return activity == null || activity.isFinishing();
    }

    public boolean isFirstStart() {
        return this.isFirstStart;
    }

    public boolean isPaused() {
        return this.mHasPaused;
    }

    public boolean isShowing() {
        return (isPaused() || isHidden()) ? false : true;
    }

    public boolean onBackPressed() {
        return false;
    }
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
    }
    @Nullable
    public View onCreateView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        setContentView(inflateLayoutView(layoutInflater, viewGroup));
        initView(this.mView);
        return this.mView;
    }
    public void onDestroy() {
        super.onDestroy();
    }

    public void onHide() {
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

    public void onShow() {
    }

    public void removeFragment(BaseFragment baseFragment) {
        if (baseFragment == null) {
            return;
        }
        FragmentTransaction fragmentTransactionBeginTransaction = getChildFragmentManager().beginTransaction();
        fragmentTransactionBeginTransaction.remove(baseFragment);
        fragmentTransactionBeginTransaction.commitAllowingStateLoss();
    }

    public void replaceFragment(int i10, BaseFragment baseFragment, String str) {
        if (baseFragment == null) {
            return;
        }
        FragmentTransaction fragmentTransactionBeginTransaction = getChildFragmentManager().beginTransaction();
        fragmentTransactionBeginTransaction.replace(i10, baseFragment, str);
        fragmentTransactionBeginTransaction.commitAllowingStateLoss();
    }

    public void setContentView(View view) {
        this.mView = view;
    }

    public void setSupportActionBar(Toolbar toolbar) {
        AppCompatActivity appCompatActivity = (AppCompatActivity) getActivity();
        if (appCompatActivity != null) {
            appCompatActivity.setSupportActionBar(toolbar);
        }
    }
    public void startActivityForResult(Intent intent, int i10) {
        if (getActivity() != null) {
            super.startActivityForResult(intent, i10);
        } else {
            Toaster.show((CharSequence) "遇到点小问题，请您重新打开该界面");
        }
    }
}
