package com.ledger.jz.widget;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.view.ViewCompat;
import com.ledger.jz.databinding.CommonTipWidgetLayoutBinding;
import com.google.android.material.card.MaterialCardView;
import com.google.android.material.dialog.MaterialAlertDialogBuilder;

/* JADX INFO: loaded from: classes3.dex */
public class CommonTextTipView extends MaterialCardView {
    public CommonTipWidgetLayoutBinding mBinding;
    public String mConfigName;

    public CommonTextTipView(@NonNull Context context) {
        super(context);
        init(context, null);
    }

    public CommonTextTipView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        init(context, attributeSet);
    }

    public CommonTextTipView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        init(context, attributeSet);
    }

    public void init(Context context, @Nullable AttributeSet attributeSet) {
        setClickable(true);
        setCardBackgroundColor(f6.e.b(context, a6.c.colorTertiaryContainer, ViewCompat.MEASURED_STATE_MASK));
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, com.ledger.jz.R.styleable.CommonTextTipView);
            String string = typedArrayObtainStyledAttributes.getString(com.ledger.jz.R.styleable.CommonTextTipView_text_tip_text);
            boolean z4 = typedArrayObtainStyledAttributes.getBoolean(com.ledger.jz.R.styleable.CommonTextTipView_help_enter, false);
            boolean z7 = typedArrayObtainStyledAttributes.getBoolean(com.ledger.jz.R.styleable.CommonTextTipView_text_tip_cancelable, true);
            String string2 = typedArrayObtainStyledAttributes.getString(com.ledger.jz.R.styleable.CommonTextTipView_config_key);
            int resourceId = typedArrayObtainStyledAttributes.getResourceId(com.ledger.jz.R.styleable.CommonTextTipView_tip_icon, 0);
            typedArrayObtainStyledAttributes.recycle();
            CommonTipWidgetLayoutBinding commonTipWidgetLayoutBindingInflate = CommonTipWidgetLayoutBinding.inflate(LayoutInflater.from(context));
            this.mBinding = commonTipWidgetLayoutBindingInflate;
            if (z4) {
                int iB = f6.e.b(context, a6.c.colorOnSecondaryContainer, ViewCompat.MEASURED_STATE_MASK);
                this.mBinding.tipViewTvContent.setTextColor(iB);
                setCardBackgroundColor(f6.e.b(context, a6.c.colorSecondaryContainer, ViewCompat.MEASURED_STATE_MASK));
                this.mBinding.tipViewImgIcon.setImageResource(com.ledger.jz.R.drawable.ic_help);
                this.mBinding.tipViewImgIcon.setImageTintList(ColorStateList.valueOf(iB));
                com.ledger.jz.core.util.j.e(this.mBinding.tipViewTvContent, com.ledger.jz.R.drawable.ic_arrow_right, iB);
            } else {
                if (z7) {
                    commonTipWidgetLayoutBindingInflate.tipViewImgClose.setVisibility(0);
                    this.mBinding.tipViewImgClose.setOnClickListener(new e(this, 0));
                    setOnClickListener(new e(this, 1));
                }
                if (resourceId != 0) {
                    this.mBinding.tipViewImgIcon.setImageResource(resourceId);
                } else if (!z7) {
                    this.mBinding.tipViewImgIcon.setImageResource(com.ledger.jz.R.drawable.ic_wran);
                }
            }
            this.mBinding.tipViewTvContent.setText(string);
            addView(this.mBinding.getRoot());
            if (TextUtils.isEmpty(string2) || isInEditMode()) {
                return;
            }
            autoVisibility(string2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showTipDialog() {
        MaterialAlertDialogBuilder materialAlertDialogBuilderA = com.ledger.jz.widget.dialog.d.a(getContext());
        materialAlertDialogBuilderA.setTitle(com.ledger.jz.R.string.tip);
        materialAlertDialogBuilderA.setMessage(this.mBinding.tipViewTvContent.getText());
        materialAlertDialogBuilderA.setPositiveButton(com.ledger.jz.R.string.tip_confirm, (DialogInterface.OnClickListener) null);
        materialAlertDialogBuilderA.setNegativeButton(com.ledger.jz.R.string.not_tip, (DialogInterface.OnClickListener) new l(this, 2));
        if (getContext() instanceof Activity) {
            materialAlertDialogBuilderA.show();
        } else {
            k0.a.F(materialAlertDialogBuilderA.create());
        }
    }

    public void autoVisibility(String str) {
        this.mConfigName = str;
        if (com.ledger.jz.core.state.d.b(str, false)) {
            setVisibility(8);
        } else {
            setVisibility(0);
        }
    }

    public void hide() {
        if (getVisibility() == 0) {
            String str = this.mConfigName;
            if (str != null) {
                com.ledger.jz.core.state.d.A(Boolean.TRUE, str);
            }
            setVisibility(8);
        }
    }

    public void removeCloseButton() {
        this.mBinding.tipViewImgClose.setVisibility(8);
    }

    public void setOnClickCloseButtonListener(View.OnClickListener onClickListener) {
        this.mBinding.tipViewImgClose.setOnClickListener(onClickListener);
    }

    public void setText(int i10) {
        this.mBinding.tipViewTvContent.setText(getContext().getText(i10));
    }

    public void setText(String str) {
        this.mBinding.tipViewTvContent.setText(str);
    }

    public void showCloseButton() {
        this.mBinding.tipViewImgClose.setVisibility(0);
    }
}
