package com.cxincx.jz.widget;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.ColorInt;
import androidx.annotation.DrawableRes;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public class CommonSettingTextView extends LinearLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ImageView f2421a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public TextView f2422b;
    public TextView c;
    public TextView d;

    public CommonSettingTextView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        a(context, attributeSet);
    }

    public CommonSettingTextView(Context context, @Nullable AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        a(context, attributeSet);
    }

    public final void a(Context context, AttributeSet attributeSet) {
        String string;
        int iJ = f1.b.j(context, 16.0f);
        int iJ2 = f1.b.j(context, 12.0f);
        int iJ3 = f1.b.j(context, 8.0f);
        setGravity(16);
        setOrientation(0);
        setMinimumHeight(getResources().getDimensionPixelSize(com.cxincx.jz.R.dimen.setting_item_height));
        setPadding(iJ, 0, 0, 0);
        this.f2421a = new ImageView(context);
        int iJ4 = f1.b.j(context, 24.0f);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(iJ4, iJ4);
        layoutParams.gravity = 16;
        this.f2421a.setLayoutParams(layoutParams);
        this.f2421a.setVisibility(8);
        String string2 = null;
        this.f2422b = new TextView(context, null, 0, com.cxincx.jz.R.style.Text_SettingItemTitle);
        TextView textView = new TextView(context, null, 0, com.cxincx.jz.R.style.Text_SettingItemValue);
        this.c = textView;
        textView.setCompoundDrawablePadding(f1.b.j(context, 2.0f));
        this.c.setGravity(21);
        this.c.setMaxLines(1);
        this.c.setEllipsize(TextUtils.TruncateAt.END);
        this.c.setPadding(iJ, iJ, iJ, iJ);
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, com.cxincx.jz.R.styleable.CommonSettingTextView);
            int resourceId = typedArrayObtainStyledAttributes.getResourceId(com.cxincx.jz.R.styleable.CommonSettingTextView_icon_src, 0);
            int color = typedArrayObtainStyledAttributes.getColor(com.cxincx.jz.R.styleable.CommonSettingTextView_icon_tint, 0);
            int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(com.cxincx.jz.R.styleable.CommonSettingTextView_icon_size, iJ4);
            int dimensionPixelSize2 = typedArrayObtainStyledAttributes.getDimensionPixelSize(com.cxincx.jz.R.styleable.CommonSettingTextView_icon_padding, iJ);
            boolean z4 = typedArrayObtainStyledAttributes.getBoolean(com.cxincx.jz.R.styleable.CommonSettingTextView_show_icon, false);
            String string3 = typedArrayObtainStyledAttributes.getString(com.cxincx.jz.R.styleable.CommonSettingTextView_title_text);
            if (string3 != null) {
                this.f2422b.setText(string3);
            }
            String string4 = typedArrayObtainStyledAttributes.getString(com.cxincx.jz.R.styleable.CommonSettingTextView_value_text);
            if (string4 != null) {
                this.c.setText(string4);
            }
            String string5 = typedArrayObtainStyledAttributes.getString(com.cxincx.jz.R.styleable.CommonSettingTextView_value_hint);
            if (string5 != null) {
                this.c.setHint(string5);
            }
            String string6 = typedArrayObtainStyledAttributes.getString(com.cxincx.jz.R.styleable.CommonSettingTextView_sub_title_text);
            if (string6 != null) {
                TextView textView2 = new TextView(context, null, 0, com.cxincx.jz.R.style.Text_SettingItemSubTitle);
                this.d = textView2;
                textView2.setText(string6);
                this.d.setPadding(0, f1.b.j(context, 4.0f), 0, 0);
                string = null;
            } else {
                string2 = typedArrayObtainStyledAttributes.getString(com.cxincx.jz.R.styleable.CommonSettingTextView_ct_tip_text);
                string = typedArrayObtainStyledAttributes.getString(com.cxincx.jz.R.styleable.CommonSettingTextView_ct_tip_title);
            }
            if (typedArrayObtainStyledAttributes.getBoolean(com.cxincx.jz.R.styleable.CommonSettingTextView_ct_popup_mode, false)) {
                com.cxincx.jz.core.util.j.e(this.c, com.cxincx.jz.R.drawable.ic_arrow_up_down, com.cxincx.jz.core.util.c.e(context));
            } else if (!z4) {
                com.cxincx.jz.core.util.j.e(this.c, com.cxincx.jz.R.drawable.ic_arrow_right, com.cxincx.jz.core.util.c.e(context));
            }
            if (typedArrayObtainStyledAttributes.getBoolean(com.cxincx.jz.R.styleable.CommonSettingTextView_value_is_amount, false)) {
                this.c.setTypeface(AmountTextView.getFont());
            }
            typedArrayObtainStyledAttributes.recycle();
            if (z4 && resourceId != 0) {
                this.f2421a.setVisibility(0);
                this.f2421a.setImageResource(resourceId);
                LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(dimensionPixelSize, dimensionPixelSize);
                layoutParams2.gravity = 16;
                this.f2421a.setLayoutParams(layoutParams2);
                if (color != 0) {
                    this.f2421a.setColorFilter(color, PorterDuff.Mode.SRC_IN);
                } else {
                    this.f2421a.setColorFilter(com.cxincx.jz.core.util.c.e(context), PorterDuff.Mode.SRC_IN);
                }
            }
            iJ3 = dimensionPixelSize2;
        } else {
            string = null;
        }
        LinearLayout.LayoutParams layoutParams3 = (LinearLayout.LayoutParams) this.f2421a.getLayoutParams();
        layoutParams3.rightMargin = iJ3;
        this.f2421a.setLayoutParams(layoutParams3);
        addView(this.f2421a);
        if (this.d != null) {
            LinearLayout linearLayout = new LinearLayout(context);
            linearLayout.setOrientation(1);
            linearLayout.addView(this.f2422b);
            linearLayout.addView(this.d);
            linearLayout.setPadding(0, iJ2, 0, iJ2);
            addView(linearLayout, new LinearLayout.LayoutParams(0, -2, 1.0f));
        } else if (TextUtils.isEmpty(string2)) {
            addView(this.f2422b, new LinearLayout.LayoutParams(0, -2, 1.0f));
        } else {
            addView(this.f2422b);
            CommonTipView commonTipView = new CommonTipView(context);
            if (string == null) {
                string = this.f2422b.getText().toString();
            }
            commonTipView.setTips(string, string2);
            addView(commonTipView);
            addView(new View(context), new LinearLayout.LayoutParams(0, 0, 1.0f));
        }
        addView(this.c);
    }

    public ImageView getIconView() {
        return this.f2421a;
    }

    public String getSubTitle() {
        return this.d.getText().toString();
    }

    public String getText() {
        return this.c.getText().toString();
    }

    public String getTitle() {
        return this.f2422b.getText().toString();
    }

    public void setIconResource(@DrawableRes int i10) {
        this.f2421a.setVisibility(0);
        this.f2421a.setImageResource(i10);
    }

    public void setIconSize(int i10) {
        int iJ = f1.b.j(getContext(), i10);
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.f2421a.getLayoutParams();
        layoutParams.width = iJ;
        layoutParams.height = iJ;
        this.f2421a.setLayoutParams(layoutParams);
    }

    public void setIconTint(@ColorInt int i10) {
        this.f2421a.setColorFilter(i10, PorterDuff.Mode.SRC_IN);
    }

    public void setIconVisible(boolean z4) {
        this.f2421a.setVisibility(z4 ? 0 : 8);
    }
    public void setOnClickListener(@Nullable View.OnClickListener onClickListener) {
        super.setOnClickListener(onClickListener);
        if (getBackground() == null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(new int[]{R.attr.selectableItemBackground});
            setBackgroundResource(typedArrayObtainStyledAttributes.getResourceId(0, 0));
            typedArrayObtainStyledAttributes.recycle();
        }
    }
    public void setOnLongClickListener(@Nullable View.OnLongClickListener onLongClickListener) {
        super.setOnLongClickListener(onLongClickListener);
        if (getBackground() == null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(new int[]{R.attr.selectableItemBackground});
            setBackgroundResource(typedArrayObtainStyledAttributes.getResourceId(0, 0));
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public void setSubTitle(int i10) {
        setSubTitle(getContext().getString(i10));
    }

    public void setSubTitle(CharSequence charSequence) {
        if (TextUtils.isEmpty(charSequence)) {
            this.d.setVisibility(8);
        } else {
            this.d.setVisibility(0);
        }
        this.d.setText(charSequence);
    }

    public void setText(int i10) {
        this.c.setText(i10);
    }

    public void setText(CharSequence charSequence) {
        this.c.setText(charSequence);
    }

    public void setTitle(int i10) {
        this.f2422b.setText(i10);
    }

    public void setTitle(CharSequence charSequence) {
        this.f2422b.setText(charSequence);
    }
}
