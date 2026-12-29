package com.flask.colorpicker;

import android.content.Context;
import android.content.DialogInterface;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.preference.Preference;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import androidx.appcompat.app.AlertDialog;
import l5.a;
import v5.b;
import v5.e;
import v5.f;
import v5.g;
import w5.d;

/* JADX INFO: loaded from: classes3.dex */
public class ColorPickerPreference extends Preference {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f2565a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f2566b;
    public boolean c;
    public int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ColorPickerView.WHEEL_TYPE f2567e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f2568f;
    public boolean g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f2569h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public String f2570i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public String f2571j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public ImageView f2572k;

    public ColorPickerPreference(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.d = 0;
        a(context, attributeSet);
    }

    public ColorPickerPreference(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.d = 0;
        a(context, attributeSet);
    }

    public final void a(Context context, AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, v5.g.ColorPickerPreference);
        try {
            this.f2565a = typedArrayObtainStyledAttributes.getBoolean(v5.g.ColorPickerPreference_alphaSlider, false);
            this.f2566b = typedArrayObtainStyledAttributes.getBoolean(v5.g.ColorPickerPreference_lightnessSlider, false);
            this.c = typedArrayObtainStyledAttributes.getBoolean(v5.g.ColorPickerPreference_border, true);
            this.f2568f = typedArrayObtainStyledAttributes.getInt(v5.g.ColorPickerPreference_density, 8);
            this.f2567e = ColorPickerView.WHEEL_TYPE.indexOf(typedArrayObtainStyledAttributes.getInt(v5.g.ColorPickerPreference_wheelType, 0));
            this.d = typedArrayObtainStyledAttributes.getInt(v5.g.ColorPickerPreference_initialColor, -1);
            this.g = typedArrayObtainStyledAttributes.getBoolean(v5.g.ColorPickerPreference_pickerColorEdit, true);
            String string = typedArrayObtainStyledAttributes.getString(v5.g.ColorPickerPreference_pickerTitle);
            this.f2569h = string;
            if (string == null) {
                this.f2569h = "Choose color";
            }
            String string2 = typedArrayObtainStyledAttributes.getString(v5.g.ColorPickerPreference_pickerButtonCancel);
            this.f2570i = string2;
            if (string2 == null) {
                this.f2570i = "cancel";
            }
            String string3 = typedArrayObtainStyledAttributes.getString(v5.g.ColorPickerPreference_pickerButtonOk);
            this.f2571j = string3;
            if (string3 == null) {
                this.f2571j = "ok";
            }
            typedArrayObtainStyledAttributes.recycle();
            setWidgetLayoutResource(f.color_widget);
        } catch (Throwable th) {
            typedArrayObtainStyledAttributes.recycle();
            throw th;
        }
    }

    public final void b(int i10) {
        if (callChangeListener(Integer.valueOf(i10))) {
            this.d = i10;
            persistInt(i10);
            notifyChanged();
        }
    }
    public final void onBindView(View view) {
        int iArgb;
        super.onBindView(view);
        if (isEnabled()) {
            iArgb = this.d;
        } else {
            int i10 = this.d;
            iArgb = Color.argb(Color.alpha(i10), Math.max((int) (Color.red(i10) * 0.5f), 0), Math.max((int) (Color.green(i10) * 0.5f), 0), Math.max((int) (Color.blue(i10) * 0.5f), 0));
        }
        ImageView imageView = (ImageView) view.findViewById(e.color_indicator);
        this.f2572k = imageView;
        Drawable drawable = imageView.getDrawable();
        b bVar = (drawable == null || !(drawable instanceof b)) ? null : (b) drawable;
        if (bVar == null) {
            bVar = new b(iArgb);
        }
        this.f2572k.setImageDrawable(bVar);
    }
    public final void onClick() {
        w5.b bVarB = w5.b.b(getContext());
        String str = this.f2569h;
        AlertDialog.Builder builder = bVarB.f9230a;
        builder.setTitle(str);
        bVarB.f9237k[0] = Integer.valueOf(this.d);
        bVarB.f9235i = this.c;
        bVarB.c.setRenderer(w5.d.a(this.f2567e));
        bVarB.c.setDensity(this.f2568f);
        bVarB.f9236j = this.g;
        bVarB.f9230a.setPositiveButton(this.f2571j, new com.ledger.jz.setting.auto.accessibility.f(27, bVarB, new a(16, this), false));
        builder.setNegativeButton(this.f2570i, (DialogInterface.OnClickListener) null);
        boolean z4 = this.f2565a;
        if (!z4 && !this.f2566b) {
            bVarB.g = false;
            bVarB.f9234h = false;
        } else if (!z4) {
            bVarB.g = true;
            bVarB.f9234h = false;
        } else if (!this.f2566b) {
            bVarB.g = false;
            bVarB.f9234h = true;
        }
        bVarB.a().show();
    }
    public final void onSetInitialValue(boolean z4, Object obj) {
        b(z4 ? getPersistedInt(0) : ((Integer) obj));
    }
}
