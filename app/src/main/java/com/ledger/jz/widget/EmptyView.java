package com.ledger.jz.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.airbnb.lottie.LottieAnimationView;
import com.ledger.base.activity.BaseApplication;

/* JADX INFO: loaded from: classes3.dex */
public class EmptyView extends LinearLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public TextView f2424a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public LottieAnimationView f2425b;

    public EmptyView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        a(attributeSet);
    }

    public EmptyView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        a(attributeSet);
    }

    public final void a(AttributeSet attributeSet) {
        String string;
        String string2;
        setOrientation(1);
        setGravity(17);
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, com.ledger.jz.R.styleable.EmptyView);
            string = typedArrayObtainStyledAttributes.getString(com.ledger.jz.R.styleable.EmptyView_text);
            string2 = typedArrayObtainStyledAttributes.getString(com.ledger.jz.R.styleable.EmptyView_anim);
            typedArrayObtainStyledAttributes.recycle();
        } else {
            string = null;
            string2 = null;
        }
        LottieAnimationView lottieAnimationView = new LottieAnimationView(getContext());
        this.f2425b = lottieAnimationView;
        lottieAnimationView.setRepeatMode(1);
        this.f2425b.setRepeatCount(-1);
        if (string2 != null) {
            this.f2425b.setAnimation(string2);
        } else {
            this.f2425b.setAnimation("anim/empty.json");
        }
        addView(this.f2425b, -1, f1.b.j(BaseApplication.f1092a, 200.0f));
        this.f2425b.playAnimation();
        TextView textView = new TextView(getContext(), null, 0, com.ledger.jz.R.style.Text_EmptyTip);
        this.f2424a = textView;
        if (string != null) {
            textView.setText(string);
        } else {
            textView.setText(com.ledger.jz.R.string.home_empty_tip);
        }
        this.f2424a.setGravity(17);
        ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(-1, -2);
        marginLayoutParams.topMargin = f1.b.j(BaseApplication.f1092a, 16.0f);
        addView(this.f2424a, marginLayoutParams);
    }

    public void setText(int i10) {
        this.f2424a.setText(i10);
    }
}
