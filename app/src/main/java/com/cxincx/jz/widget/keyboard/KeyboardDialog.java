package com.cxincx.jz.widget.keyboard;

import a6.c;
import android.content.Context;
import android.content.res.ColorStateList;
import android.view.LayoutInflater;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.core.view.ViewCompat;
import com.cxincx.base.activity.BaseBottomSheetDialog;
import com.cxincx.base.activity.BaseViewModel;
import com.cxincx.jz.databinding.WidgetKeyboardDialogBinding;
import com.cxincx.jz.utils.b;
import l5.a;
import l5.d;
import l5.e;

/* JADX INFO: loaded from: classes3.dex */
public class KeyboardDialog extends BaseBottomSheetDialog<BaseViewModel> {
    public boolean mBalanceEditCheck;
    public WidgetKeyboardDialogBinding mBinding;
    public String mInitValue;
    public d mKbOnConfirmListener;
    public e mKbOnTextChangeListener;
    public double mOldAmount;
    public boolean mShowBalanceEdit;
    public boolean mSupportNegative;

    public KeyboardDialog(@NonNull Context context) {
        super(context, null);
        this.mSupportNegative = true;
        this.mShowBalanceEdit = false;
        this.mBalanceEditCheck = false;
    }

    public KeyboardWidget getKeyboard() {
        WidgetKeyboardDialogBinding widgetKeyboardDialogBinding = this.mBinding;
        if (widgetKeyboardDialogBinding == null) {
            return null;
        }
        return widgetKeyboardDialogBinding.keyboard;
    }
    public View inflateLayoutView(@NonNull LayoutInflater layoutInflater) {
        WidgetKeyboardDialogBinding widgetKeyboardDialogBindingInflate = WidgetKeyboardDialogBinding.inflate(layoutInflater);
        this.mBinding = widgetKeyboardDialogBindingInflate;
        return widgetKeyboardDialogBindingInflate.getRoot();
    }
    public void initView(View view, BaseViewModel baseViewModel) {
        this.mBinding.keyboard.setType(this.mSupportNegative ? 1 : 2);
        this.mBinding.keyboard.setInitValue(this.mInitValue);
        KeyboardWidget keyboardWidget = this.mBinding.keyboard;
        ColorStateList colorStateListValueOf = ColorStateList.valueOf(f6.e.b(keyboardWidget.getContext(), c.colorSurfaceContainer, ViewCompat.MEASURED_STATE_MASK));
        keyboardWidget.f2499a.btn00.setBackgroundTintList(colorStateListValueOf);
        keyboardWidget.f2499a.btn01.setBackgroundTintList(colorStateListValueOf);
        keyboardWidget.f2499a.btn02.setBackgroundTintList(colorStateListValueOf);
        keyboardWidget.f2499a.btn10.setBackgroundTintList(colorStateListValueOf);
        keyboardWidget.f2499a.btn11.setBackgroundTintList(colorStateListValueOf);
        keyboardWidget.f2499a.btn12.setBackgroundTintList(colorStateListValueOf);
        keyboardWidget.f2499a.btn20.setBackgroundTintList(colorStateListValueOf);
        keyboardWidget.f2499a.btn21.setBackgroundTintList(colorStateListValueOf);
        keyboardWidget.f2499a.btn22.setBackgroundTintList(colorStateListValueOf);
        keyboardWidget.f2499a.btnCalculate.setBackgroundTintList(colorStateListValueOf);
        keyboardWidget.f2499a.btnZero.setBackgroundTintList(colorStateListValueOf);
        keyboardWidget.f2499a.btnDecimal.setBackgroundTintList(colorStateListValueOf);
        this.mBinding.keyboard.setBtnSaveText(com.cxincx.jz.R.string.action_confirm);
        this.mBinding.keyboard.setKbOnConfirmListener(new a(0, this));
        this.mBinding.keyboard.setKbOnTextChangeListener(this.mKbOnTextChangeListener);
        if (this.mShowBalanceEdit) {
            this.mBinding.ckbLayout.setVisibility(0);
            this.mBinding.ckb.setChecked(this.mBalanceEditCheck);
            this.mBinding.tvOldAmount.setText("(原金额 " + b.e(this.mOldAmount) + ")");
        }
        setOnDismissListener(new com.cxincx.biometricprompt.fingerprint.d(3, this));
    }
    public BaseViewModel initViewModel() {
        return null;
    }

    public void setInitValue(double d) {
        this.mInitValue = b.a(d);
    }

    public void setInitValue(String str) {
        this.mInitValue = str;
    }

    public void setKbOnConfirmListener(d dVar) {
        this.mKbOnConfirmListener = dVar;
    }

    public void setKbOnTextChangeListener(e eVar) {
        WidgetKeyboardDialogBinding widgetKeyboardDialogBinding = this.mBinding;
        if (widgetKeyboardDialogBinding == null) {
            this.mKbOnTextChangeListener = eVar;
        } else {
            widgetKeyboardDialogBinding.keyboard.setKbOnTextChangeListener(this.mKbOnTextChangeListener);
        }
    }

    public void setShowBalanceEdit(boolean z4, boolean z7, double d) {
        this.mShowBalanceEdit = z4;
        this.mBalanceEditCheck = z7;
        this.mOldAmount = d;
    }

    public void setSupportNegative(boolean z4) {
        this.mSupportNegative = z4;
    }
}
