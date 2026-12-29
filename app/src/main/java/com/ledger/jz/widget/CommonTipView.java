package com.ledger.jz.widget;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatImageView;

/* JADX INFO: loaded from: classes3.dex */
public class CommonTipView extends AppCompatImageView {
    public CommonTipView(@NonNull Context context) {
        super(context);
        init(context, null);
    }

    public CommonTipView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        init(context, attributeSet);
    }

    public CommonTipView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        init(context, attributeSet);
    }

    public void init(Context context, @Nullable AttributeSet attributeSet) {
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, com.ledger.jz.R.styleable.CommonTipView);
            String string = typedArrayObtainStyledAttributes.getString(com.ledger.jz.R.styleable.CommonTipView_tip_text);
            String string2 = typedArrayObtainStyledAttributes.getString(com.ledger.jz.R.styleable.CommonTipView_tip_title);
            typedArrayObtainStyledAttributes.recycle();
            setTips(string2, string);
        }
        int iJ = f1.b.j(context, 8.0f);
        setPadding(iJ, iJ, iJ, iJ);
        setImageResource(com.ledger.jz.R.drawable.ic_help);
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(new int[]{R.attr.selectableItemBackgroundBorderless});
        setBackgroundResource(typedArrayObtainStyledAttributes2.getResourceId(0, 0));
        typedArrayObtainStyledAttributes2.recycle();
    }

    public void setTips(String str) {
        setTips(null, str);
    }

    public void setTips(String str, String str2) {
        setOnClickListener(new com.ledger.jz.detail.widget.i(this, str, str2, 2));
    }
}
