package com.ledger.jz.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.core.content.res.ResourcesCompat;

/* JADX INFO: loaded from: classes3.dex */
public class AmountTextView extends AppCompatTextView {
    public static Typeface sCustomFont;
    public static Typeface sCustomLightFont;

    public AmountTextView(@NonNull Context context) {
        super(context);
        init(null);
    }

    public AmountTextView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        init(attributeSet);
    }

    public AmountTextView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        init(attributeSet);
    }

    public String getAmountDescription(CharSequence charSequence) {
        if (TextUtils.isEmpty(charSequence)) {
            return null;
        }
        String strReplace = charSequence.toString().replace(",", "");
        if (strReplace.startsWith("-")) {
            return "负" + strReplace.substring(1);
        }
        if (!strReplace.startsWith(".")) {
            return strReplace;
        }
        return "点" + strReplace.substring(1);
    }

    public static Typeface getFont() {
        return com.ledger.jz.core.state.d.c ? Typeface.DEFAULT : sCustomFont;
    }

    public static Typeface getLightFont() {
        return com.ledger.jz.core.state.d.c ? Typeface.DEFAULT : sCustomLightFont;
    }

    public void init(AttributeSet attributeSet) {
        boolean z4 = false;
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, com.ledger.jz.R.styleable.AmountTextView);
            z4 = typedArrayObtainStyledAttributes.getBoolean(com.ledger.jz.R.styleable.AmountTextView_lightFont, false);
            typedArrayObtainStyledAttributes.recycle();
        }
        if (com.ledger.jz.core.state.d.c) {
            setTypeface(Typeface.DEFAULT);
        } else if (z4) {
            setTypeface(sCustomLightFont);
        } else {
            setTypeface(sCustomFont);
        }
    }

    public static void initFont(Context context) {
        try {
            sCustomFont = ResourcesCompat.getFont(context, com.ledger.jz.R.font.font);
        } catch (Exception unused) {
            sCustomFont = Typeface.DEFAULT;
        }
        try {
            sCustomLightFont = ResourcesCompat.getFont(context, com.ledger.jz.R.font.font_light);
        } catch (Exception unused2) {
            sCustomLightFont = Typeface.DEFAULT;
        }
    }
    public void setText(CharSequence charSequence, TextView.BufferType bufferType) {
        super.setText(charSequence, bufferType);
        setContentDescription(getAmountDescription(charSequence));
    }
}
