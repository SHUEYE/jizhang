package com.cxincx.jz.widget;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.appcompat.widget.SwitchCompat;
import com.cxincx.base.activity.BaseApplication;
import com.google.android.material.materialswitch.MaterialSwitch;

/* JADX INFO: loaded from: classes3.dex */
public class CommonSettingSwitch extends LinearLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public TextView f2419a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public TextView f2420b;
    public MaterialSwitch c;
    public CommonTipView d;

    public CommonSettingSwitch(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        a(context, attributeSet);
    }

    public CommonSettingSwitch(Context context, @Nullable AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        a(context, attributeSet);
    }

    public final void a(Context context, AttributeSet attributeSet) {
        String string;
        int iJ = f1.b.j(context, 16.0f);
        setGravity(16);
        setOrientation(0);
        setMinimumHeight(getResources().getDimensionPixelSize(com.cxincx.jz.R.dimen.setting_item_height));
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(new int[]{R.attr.selectableItemBackground});
        setBackgroundResource(typedArrayObtainStyledAttributes.getResourceId(0, 0));
        typedArrayObtainStyledAttributes.recycle();
        String string2 = null;
        this.f2419a = new TextView(context, null, 0, com.cxincx.jz.R.style.Text_SettingItemTitle);
        this.c = new MaterialSwitch(context);
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, com.cxincx.jz.R.styleable.CommonSettingSwitch);
            int resourceId = typedArrayObtainStyledAttributes2.getResourceId(com.cxincx.jz.R.styleable.CommonSettingSwitch_cs_icon, 0);
            if (resourceId != 0) {
                ImageView imageView = new ImageView(context);
                imageView.setImageResource(resourceId);
                addView(imageView, new LinearLayoutCompat.LayoutParams(f1.b.j(BaseApplication.f1092a, 24.0f), f1.b.j(BaseApplication.f1092a, 24.0f)));
                com.cxincx.jz.core.util.j.k(f1.b.j(BaseApplication.f1092a, 16.0f), imageView);
            }
            String string3 = typedArrayObtainStyledAttributes2.getString(com.cxincx.jz.R.styleable.CommonSettingSwitch_cs_title);
            if (string3 != null) {
                this.f2419a.setText(string3);
            }
            String string4 = typedArrayObtainStyledAttributes2.getString(com.cxincx.jz.R.styleable.CommonSettingSwitch_cs_sub_title);
            if (string4 != null) {
                TextView textView = new TextView(context, null, 0, com.cxincx.jz.R.style.Text_SettingItemSubTitle);
                this.f2420b = textView;
                textView.setText(string4);
                this.f2420b.setPadding(0, f1.b.j(context, 4.0f), 0, 0);
                string = null;
            } else {
                string2 = typedArrayObtainStyledAttributes2.getString(com.cxincx.jz.R.styleable.CommonSettingSwitch_cs_tip_text);
                string = typedArrayObtainStyledAttributes2.getString(com.cxincx.jz.R.styleable.CommonSettingSwitch_cs_tip_title);
            }
            if (typedArrayObtainStyledAttributes2.getBoolean(com.cxincx.jz.R.styleable.CommonSettingSwitch_cs_click_layout, true)) {
                setOnClickListener(new d(this, 1));
            }
            if (!typedArrayObtainStyledAttributes2.getBoolean(com.cxincx.jz.R.styleable.CommonSettingSwitch_cs_switch_clickable, true)) {
                this.c.setClickable(false);
            }
            typedArrayObtainStyledAttributes2.recycle();
        } else {
            string = null;
        }
        if (this.f2420b == null) {
            int iJ2 = f1.b.j(context, 4.0f);
            setPadding(iJ, iJ2, iJ, iJ2);
            if (TextUtils.isEmpty(string2)) {
                addView(this.f2419a, new LinearLayout.LayoutParams(0, -2, 1.0f));
            } else {
                addView(this.f2419a);
                CommonTipView commonTipView = new CommonTipView(context);
                this.d = commonTipView;
                commonTipView.setTips(string, string2);
                addView(this.d);
                addView(new View(context), new LinearLayout.LayoutParams(0, 0, 1.0f));
            }
        } else {
            LinearLayout linearLayout = new LinearLayout(context);
            linearLayout.setOrientation(1);
            linearLayout.addView(this.f2419a);
            linearLayout.addView(this.f2420b);
            int iJ3 = f1.b.j(context, 12.0f);
            linearLayout.setPadding(0, iJ3, 0, iJ3);
            setPadding(iJ, 0, iJ, 0);
            addView(linearLayout, new LinearLayout.LayoutParams(0, -2, 1.0f));
        }
        addView(this.c);
        com.cxincx.jz.core.util.j.i(f1.b.j(context, 24.0f), this.c);
    }

    public String getSubTitle() {
        return this.f2420b.getText().toString();
    }

    public SwitchCompat getSwitch() {
        return this.c;
    }

    public CommonTipView getTipView() {
        return this.d;
    }

    public String getTitle() {
        return this.f2419a.getText().toString();
    }

    public TextView getTitleView() {
        return this.f2419a;
    }

    public void setChecked(boolean z4) {
        this.c.setChecked(z4);
    }

    public void setCheckedWithoutAnim(boolean z4) {
        this.c.setChecked(z4);
        this.c.jumpDrawablesToCurrentState();
    }
    public void setEnabled(boolean z4) {
        super.setEnabled(z4);
        this.c.setEnabled(z4);
    }

    public void setOnCheckedChangeListener(CompoundButton.OnCheckedChangeListener onCheckedChangeListener) {
        this.c.setOnCheckedChangeListener(onCheckedChangeListener);
    }

    public void setSubTitle(int i10) {
        this.f2420b.setText(i10);
    }

    public void setSubTitle(String str) {
        this.f2420b.setText(str);
    }

    public void setTitle(int i10) {
        this.f2419a.setText(i10);
    }

    public void setTitle(String str) {
        this.f2419a.setText(str);
    }
}
