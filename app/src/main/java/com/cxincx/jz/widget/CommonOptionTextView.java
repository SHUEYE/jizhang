package com.cxincx.jz.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import com.cxincx.jz.databinding.CommonOptionTextviewBinding;
import com.google.android.material.card.MaterialCardView;

/* JADX INFO: loaded from: classes3.dex */
public class CommonOptionTextView extends MaterialCardView {
    public CommonOptionTextviewBinding mBinding;
    public int mOptionPosition;

    public CommonOptionTextView(Context context) {
        super(context);
        this.mOptionPosition = 3;
        init(context, null);
    }

    public CommonOptionTextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mOptionPosition = 3;
        init(context, attributeSet);
    }

    public CommonOptionTextView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.mOptionPosition = 3;
        init(context, attributeSet);
    }

    public void init(Context context, AttributeSet attributeSet) {
        this.mBinding = CommonOptionTextviewBinding.inflate(LayoutInflater.from(context), this, true);
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, com.cxincx.jz.R.styleable.CommonOptionTextView);
            this.mOptionPosition = typedArrayObtainStyledAttributes.getInt(com.cxincx.jz.R.styleable.CommonOptionTextView_optionPosition, 3);
            String string = typedArrayObtainStyledAttributes.getString(com.cxincx.jz.R.styleable.CommonOptionTextView_optionTitle);
            if (string != null) {
                this.mBinding.commonOptionTvTitle.setText(string);
            }
            String string2 = typedArrayObtainStyledAttributes.getString(com.cxincx.jz.R.styleable.CommonOptionTextView_optionValue);
            if (string2 != null) {
                this.mBinding.commonOptionTvValue.setText(string2);
            }
            String string3 = typedArrayObtainStyledAttributes.getString(com.cxincx.jz.R.styleable.CommonOptionTextView_optionHint);
            if (string3 != null) {
                this.mBinding.commonOptionTvValue.setHint(string3);
            }
            if (typedArrayObtainStyledAttributes.getBoolean(com.cxincx.jz.R.styleable.CommonOptionTextView_optionValueIsAmount, false)) {
                this.mBinding.commonOptionTvValue.setTypeface(AmountTextView.getFont());
            }
            typedArrayObtainStyledAttributes.recycle();
        }
        float dimension = context.getResources().getDimension(com.cxincx.jz.R.dimen.card_radius);
        int i10 = this.mOptionPosition;
        if (i10 == 4) {
            setRadius(0.0f);
            setCardBackgroundColor(0);
        } else {
            if (i10 == 3) {
                setRadius(dimension);
                return;
            }
            if (i10 == 0) {
                com.cxincx.jz.core.util.j.c(this, dimension, dimension, 0.0f, 0.0f);
            } else if (i10 == 2) {
                com.cxincx.jz.core.util.j.c(this, 0.0f, 0.0f, dimension, dimension);
            } else {
                setRadius(0.0f);
            }
        }
    }

    public String getText() {
        return this.mBinding.commonOptionTvValue.getText().toString();
    }

    public String getTitle() {
        return this.mBinding.commonOptionTvTitle.getText().toString();
    }

    public void setHint(int i10) {
        this.mBinding.commonOptionTvValue.setHint(i10);
    }

    public void setHint(CharSequence charSequence) {
        this.mBinding.commonOptionTvValue.setHint(charSequence);
    }

    public void setText(int i10) {
        this.mBinding.commonOptionTvValue.setText(i10);
    }

    public void setText(CharSequence charSequence) {
        this.mBinding.commonOptionTvValue.setText(charSequence);
    }

    public void setTextColor(int i10) {
        this.mBinding.commonOptionTvValue.setTextColor(i10);
    }

    public void setTitle(int i10) {
        this.mBinding.commonOptionTvTitle.setText(i10);
    }

    public void setTitle(CharSequence charSequence) {
        this.mBinding.commonOptionTvTitle.setText(charSequence);
    }
}
