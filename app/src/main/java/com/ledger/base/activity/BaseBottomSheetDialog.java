package com.ledger.base.activity;

import a6.h;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.Window;
import android.view.inputmethod.InputMethodManager;
import androidx.activity.OnBackPressedCallback;
import androidx.annotation.NonNull;
import com.ledger.base.activity.BaseViewModel;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialog;

/* JADX INFO: loaded from: classes3.dex */
public abstract class BaseBottomSheetDialog<ViewModel extends BaseViewModel> extends BottomSheetDialog {
    public final Bundle mArgument;
    public View mView;
    public ViewModel mViewModel;

    public BaseBottomSheetDialog(@NonNull Context context, Bundle bundle) {
        super(context);
        this.mArgument = bundle;
    }

    public boolean checkViewModel(ViewModel viewmodel) {
        return true;
    }

    public void disableHideable() {
        View viewFindViewById = getDelegate().findViewById(h.design_bottom_sheet);
        if (viewFindViewById != null) {
            BottomSheetBehavior.from(viewFindViewById).setHideable(false);
            getOnBackPressedDispatcher().addCallback(new OnBackPressedCallback(true) { // from class: com.ledger.base.activity.BaseBottomSheetDialog.1
                public void handleOnBackPressed() {
                    BaseBottomSheetDialog.this.dismiss();
                }
            });
        }
    }
    public void dismiss() {
        try {
            InputMethodManager inputMethodManager = (InputMethodManager) getContext().getSystemService("input_method");
            View currentFocus = getWindow() != null ? getWindow().getCurrentFocus() : null;
            if (currentFocus != null && inputMethodManager != null) {
                inputMethodManager.hideSoftInputFromWindow(currentFocus.getWindowToken(), 2);
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        super.dismiss();
    }

    public Bundle getArguments() {
        return this.mArgument;
    }

    public int getColor(int i10) {
        return getContext().getColor(i10);
    }

    public Context getRealContext() {
        Context context = getContext();
        return (!(context instanceof Activity) && (context instanceof ContextThemeWrapper)) ? ((ContextThemeWrapper) context).getBaseContext() : context;
    }

    public String getString(int i10) {
        return getContext().getString(i10);
    }

    public String getString(int i10, Object... objArr) {
        return getContext().getString(i10, objArr);
    }

    public ViewModel getViewModel() {
        return this.mViewModel;
    }

    public abstract View inflateLayoutView(@NonNull LayoutInflater layoutInflater);

    public abstract void initView(View view, ViewModel viewmodel);

    public abstract ViewModel initViewModel();

    public boolean isDefaultMatchParentHeight() {
        return false;
    }

    public boolean isFromActivity() {
        return getRealContext() instanceof Activity;
    }
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (getWindow() != null) {
            /* EdgeToEdge handled by theme */
        }
        View viewInflateLayoutView = inflateLayoutView(LayoutInflater.from(getContext()));
        this.mView = viewInflateLayoutView;
        setContentView(viewInflateLayoutView);
        ViewModel viewmodel = (ViewModel) initViewModel();
        this.mViewModel = viewmodel;
        if (viewmodel != null) {
            Bundle bundle2 = this.mArgument;
            if (bundle2 != null) {
                viewmodel.setArguments(bundle2);
            } else {
                viewmodel.onNoArguments();
            }
        }
        if (!checkViewModel(this.mViewModel)) {
            dismiss();
            return;
        }
        initView(this.mView, this.mViewModel);
        ViewModel viewmodel2 = this.mViewModel;
        if (viewmodel2 != null) {
            viewmodel2.loadData();
        }
    }
    public void onStart() {
        View viewFindViewById;
        super.onStart();
        if (!isDefaultMatchParentHeight() || (viewFindViewById = findViewById(h.design_bottom_sheet)) == null) {
            return;
        }
        viewFindViewById.getLayoutParams().height = -1;
    }

    public void setSoftInputAdjustNothing() {
        Window window = getWindow();
        if (window != null) {
            window.setSoftInputMode(48);
        }
    }
    public void show() {
        Window window;
        if (!isFromActivity() && (window = getWindow()) != null) {
            if (Build.VERSION.SDK_INT >= 26) {
                window.setType(2038);
            } else {
                window.setType(2003);
            }
        }
        super.show();
    }

    public void startActivity(Intent intent) {
        getContext().startActivity(intent);
    }
}
