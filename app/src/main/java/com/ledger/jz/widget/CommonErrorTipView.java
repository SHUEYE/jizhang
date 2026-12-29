package com.ledger.jz.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.ledger.base.activity.BaseApplication;
import com.ledger.jz.databinding.CommonErrorTipWidgetLayoutBinding;

/* JADX INFO: loaded from: classes3.dex */
public class CommonErrorTipView extends FrameLayout {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ int f2417b = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public CommonErrorTipWidgetLayoutBinding f2418a;

    public CommonErrorTipView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        a(context, attributeSet);
    }

    public CommonErrorTipView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        a(context, attributeSet);
    }

    public final void a(Context context, AttributeSet attributeSet) {
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, com.ledger.jz.R.styleable.CommonErrorTipView);
            String string = typedArrayObtainStyledAttributes.getString(com.ledger.jz.R.styleable.CommonErrorTipView_error_tip_text);
            boolean z4 = typedArrayObtainStyledAttributes.getBoolean(com.ledger.jz.R.styleable.CommonErrorTipView_error_tip_cancelable, true);
            typedArrayObtainStyledAttributes.recycle();
            CommonErrorTipWidgetLayoutBinding commonErrorTipWidgetLayoutBindingInflate = CommonErrorTipWidgetLayoutBinding.inflate(LayoutInflater.from(context));
            this.f2418a = commonErrorTipWidgetLayoutBindingInflate;
            if (z4) {
                commonErrorTipWidgetLayoutBindingInflate.imgCancel.setVisibility(0);
                this.f2418a.imgCancel.setOnClickListener(new d(this, 0));
            } else {
                commonErrorTipWidgetLayoutBindingInflate.imgCancel.setVisibility(8);
                TextView textView = this.f2418a.tvContent;
                textView.setPadding(textView.getPaddingLeft(), textView.getPaddingTop(), f1.b.j(BaseApplication.f1092a, 16.0f), textView.getPaddingBottom());
            }
            this.f2418a.tvContent.setText(string);
            addView(this.f2418a.getRoot());
        }
    }
    public void setOnClickListener(View.OnClickListener onClickListener) {
        this.f2418a.tvContent.setOnClickListener(onClickListener);
    }

    public void setText(int i10) {
        this.f2418a.tvContent.setText(i10);
    }

    public void setText(String str) {
        this.f2418a.tvContent.setText(str);
    }
}
