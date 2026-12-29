package com.cxincx.base.activity;

import a6.h;
import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.cxincx.base.activity.BaseViewModel;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;

/* JADX INFO: loaded from: classes3.dex */
public abstract class BaseBottomSheetDialogFragment<ViewModel extends BaseViewModel> extends BottomSheetDialogFragment {
    public View mView;
    public ViewModel mViewModel;

    public <T extends View> T findViewById(int i10) {
        return (T) this.mView.findViewById(i10);
    }

    public int getColor(int i10) {
        Context activity = getActivity();
        if (activity == null) {
            activity = BaseApplication.f1092a;
        }
        return activity.getColor(i10);
    }

    public ViewModel getViewModel() {
        return this.mViewModel;
    }

    public boolean heightMatchParent() {
        return false;
    }

    public abstract View inflateLayoutView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup);

    public final void initView(View view) {
        ViewModel viewmodel = (ViewModel) initViewModel();
        this.mViewModel = viewmodel;
        if (viewmodel != null) {
            Bundle arguments = getArguments();
            if (arguments != null) {
                this.mViewModel.setArguments(arguments);
            } else {
                this.mViewModel.onNoArguments();
            }
        }
        initView(view, this.mViewModel);
        ViewModel viewmodel2 = this.mViewModel;
        if (viewmodel2 != null) {
            viewmodel2.loadData();
        }
    }

    public abstract void initView(View view, ViewModel viewmodel);

    public abstract ViewModel initViewModel();
    public View onCreateView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        Dialog dialog = getDialog();
        if (dialog != null && dialog.getWindow() != null) {
            /* EdgeToEdge handled by theme */
        }
        View viewInflateLayoutView = inflateLayoutView(layoutInflater, viewGroup);
        this.mView = viewInflateLayoutView;
        initView(viewInflateLayoutView);
        return this.mView;
    }
    @NonNull
    public void onStart() {
        super.onStart();
        Dialog dialog = getDialog();
        if (dialog == null || !heightMatchParent()) {
            return;
        }
        dialog.findViewById(h.design_bottom_sheet).getLayoutParams().height = -1;
    }
}
