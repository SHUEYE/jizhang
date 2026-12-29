package com.ledger.jz.widget.keyboard;

import android.animation.ValueAnimator;
import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.annotation.Nullable;
import androidx.appcompat.app.f;
import androidx.exifinterface.media.ExifInterface;
import com.ledger.base.activity.BaseApplication;
import com.ledger.jz.databinding.WidgetKeyboardBinding;
import com.google.android.material.button.MaterialButton;
import com.hjq.toast.Toaster;
import com.umeng.commonsdk.statistics.SdkVersion;
import f1.b;
import java.math.BigDecimal;
import java.math.RoundingMode;
import l5.c;
import l5.d;
import l5.e;
import com.ledger.jz.core.util.j;

/* JADX INFO: loaded from: classes3.dex */
public class KeyboardWidget extends FrameLayout implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final WidgetKeyboardBinding f2499a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public e f2500b;
    public d c;
    public String d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f2501e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f2502f;
    public boolean g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f2503h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f2504i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public String f2505j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public String f2506k;

    public KeyboardWidget(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public KeyboardWidget(Context context, @Nullable AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.d = "0";
        this.f2502f = 0;
        this.g = false;
        this.f2503h = false;
        this.f2504i = false;
        WidgetKeyboardBinding widgetKeyboardBindingInflate = WidgetKeyboardBinding.inflate(LayoutInflater.from(context), this, false);
        this.f2499a = widgetKeyboardBindingInflate;
        this.g = com.ledger.jz.core.state.d.C;
        if (com.ledger.jz.core.state.d.D) {
            j.m(b.j(BaseApplication.f1092a, 256.0f), widgetKeyboardBindingInflate.keyboardLayoutKeyboard);
            LinearLayout linearLayout = this.f2499a.keyboardLayoutCalculate;
            int iJ = b.j(BaseApplication.f1092a, 56.0f);
            ViewGroup.LayoutParams layoutParams = linearLayout.getLayoutParams();
            if (layoutParams.width != iJ) {
                layoutParams.width = iJ;
                linearLayout.setLayoutParams(layoutParams);
            }
        }
        addView(this.f2499a.getRoot());
        if (com.ledger.jz.core.state.d.B) {
            this.f2499a.btn00.setText("7");
            this.f2499a.btn01.setText("8");
            this.f2499a.btn02.setText("9");
            this.f2499a.btn10.setText("4");
            this.f2499a.btn11.setText("5");
            this.f2499a.btn12.setText("6");
            this.f2499a.btn20.setText(SdkVersion.MINI_VERSION);
            this.f2499a.btn21.setText(ExifInterface.GPS_MEASUREMENT_2D);
            this.f2499a.btn22.setText(ExifInterface.GPS_MEASUREMENT_3D);
        }
        this.f2499a.keyboardTvDisplay.setVisibility(8);
        this.f2499a.keyboardTvDisplay.setAlpha(0.0f);
        this.f2499a.btn00.setOnClickListener(this);
        this.f2499a.btn01.setOnClickListener(this);
        this.f2499a.btn02.setOnClickListener(this);
        this.f2499a.btn10.setOnClickListener(this);
        this.f2499a.btn11.setOnClickListener(this);
        this.f2499a.btn12.setOnClickListener(this);
        this.f2499a.btn20.setOnClickListener(this);
        this.f2499a.btn21.setOnClickListener(this);
        this.f2499a.btn22.setOnClickListener(this);
        this.f2499a.btnZero.setOnClickListener(this);
        this.f2499a.btnDecimal.setOnClickListener(this);
        this.f2499a.keyboardBtnSaveAndRecreate.setOnClickListener(this);
        this.f2499a.keyboardBtnSave.setOnClickListener(this);
        this.f2499a.keyboardBtnClear.setOnClickListener(this);
        this.f2499a.btnCalculate.setOnClickListener(this);
        this.f2499a.btnCalculate1.setOnClickListener(this);
        this.f2499a.btnCalculate2.setOnClickListener(this);
        this.f2499a.btnCalculate3.setOnClickListener(this);
        this.f2499a.btnCalculate4.setOnClickListener(this);
        this.f2499a.keyboardBtnClear.setOnLongClickListener(new com.ledger.jz.setting.d(2, this));
        a();
        com.ledger.jz.ui.UiLayouts.keyboard(this);
    }

    public final void a() {
        if (this.f2499a != null) {
            if (this.g) {
                h(false);
            } else {
                e(false);
            }
        }
    }

    public final void b(boolean z4) {
        try {
            String string = this.f2499a.keyboardTvDisplay.getText().toString();
            if (TextUtils.isEmpty(string)) {
                if (z4) {
                    c(0.0d);
                    d();
                    if (this.g) {
                        return;
                    }
                    e(true);
                    return;
                }
                return;
            }
            double dF = c4.b.f(string);
            if (!z4) {
                i(com.ledger.jz.utils.b.i(dF));
                return;
            }
            if (this.f2502f != 1 && dF < 0.0d) {
                Toaster.show(com.ledger.jz.R.string.common_error_amount_negative);
                return;
            }
            if (Math.abs(dF) > 9.99999999999E9d) {
                Toaster.show(com.ledger.jz.R.string.common_error_amount_max);
                return;
            }
            c(dF);
            d();
            if (this.g) {
                return;
            }
            e(true);
        } catch (Exception e2) {
            e2.printStackTrace();
            Toaster.show(com.ledger.jz.R.string.calculate_error);
        }
    }

    public final void c(double d) {
        d dVar;
        String strI = com.ledger.jz.utils.b.i(d);
        if (TextUtils.isEmpty(strI) || "-".equals(strI)) {
            strI = "0";
        }
        j(strI);
        if (this.f2502f == 0 || (dVar = this.c) == null) {
            return;
        }
        dVar.a(false, false);
    }

    public final void d() {
        if (this.f2504i) {
            this.f2504i = false;
            this.f2503h = false;
            this.f2499a.keyboardBtnSave.setIcon(null);
            this.f2499a.keyboardBtnSaveAndRecreate.setIcon(null);
            this.f2499a.keyboardBtnSave.setText(this.f2505j);
            this.f2499a.keyboardBtnSaveAndRecreate.setText(this.f2506k);
            this.f2499a.keyboardBtnSave.setContentDescription(null);
            this.f2499a.keyboardBtnSaveAndRecreate.setContentDescription(null);
            ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(this.f2499a.keyboardTvDisplay.getHeight(), 0);
            valueAnimatorOfInt.setDuration(200L);
            valueAnimatorOfInt.setInterpolator(new AccelerateDecelerateInterpolator());
            valueAnimatorOfInt.addUpdateListener(new l5.b(this, 3));
            this.f2499a.keyboardTvDisplay.animate().alpha(0.0f).setDuration(200L).setInterpolator(new AccelerateDecelerateInterpolator()).start();
            valueAnimatorOfInt.addListener(new c(this, 1));
            valueAnimatorOfInt.start();
        }
    }

    public final void e(boolean z4) {
        if (!z4) {
            this.f2499a.keyboardLayoutCalculate.setVisibility(8);
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.f2499a.keyboardLayoutCalculate.getLayoutParams();
            layoutParams.width = 0;
            this.f2499a.keyboardLayoutCalculate.setLayoutParams(layoutParams);
            return;
        }
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(this.f2499a.keyboardLayoutCalculate.getWidth(), 0);
        valueAnimatorOfInt.setDuration(200L);
        valueAnimatorOfInt.setInterpolator(new AccelerateDecelerateInterpolator());
        valueAnimatorOfInt.addUpdateListener(new l5.b(this, 1));
        this.f2499a.keyboardLayoutCalculate.animate().alpha(0.0f).setDuration(200L).setInterpolator(new AccelerateDecelerateInterpolator()).start();
        valueAnimatorOfInt.addListener(new c(this, 0));
        valueAnimatorOfInt.start();
    }

    public final void f(char c) {
        String str = "0";
        if (this.f2504i) {
            String string = this.f2499a.keyboardTvDisplay.getText().toString();
            if (c == '.') {
                if (TextUtils.isEmpty(string)) {
                    string = "0";
                } else if (string.charAt(string.length() - 1) == '.') {
                    return;
                }
            }
            if (!c4.b.w(c)) {
                str = string;
            } else if (!TextUtils.isEmpty(string)) {
                char cCharAt = string.charAt(string.length() - 1);
                if (c4.b.w(cCharAt)) {
                    if (cCharAt == c) {
                        return;
                    } else {
                        string = f.f(1, 0, string);
                    }
                }
                str = string;
            }
            i(str + c);
            return;
        }
        String strValueOf = String.valueOf(c);
        try {
            String str2 = this.d;
            if ("-".equals(str2)) {
                if (".".equals(strValueOf)) {
                    strValueOf = "-0.";
                } else {
                    strValueOf = str2 + strValueOf;
                }
            } else if (str2.length() != 1 || !str2.equals("0")) {
                strValueOf = str2 + strValueOf;
            } else if (".".equals(strValueOf)) {
                strValueOf = "0.";
            }
            if (strValueOf.startsWith("-") && strValueOf.length() > 2) {
                String strSubstring = strValueOf.substring(1);
                if (strValueOf.charAt(1) == '0') {
                    if (c == '0') {
                        if (!strSubstring.contains(".")) {
                            if (strSubstring.equals("0")) {
                                return;
                            }
                            if (strSubstring.startsWith("0")) {
                                return;
                            }
                        }
                    }
                }
            }
            if (strValueOf.matches("^(\\-?)[0-9]*\\.?[0-9]{0,2}$|^\\-$")) {
                if (!"-".equals(strValueOf)) {
                    String strSubstring2 = strValueOf.contains(".") ? strValueOf.substring(0, strValueOf.indexOf(".")) : strValueOf;
                    if (strSubstring2.startsWith("-")) {
                        strSubstring2 = strSubstring2.substring(1);
                    }
                    if (!TextUtils.isEmpty(strSubstring2) && strSubstring2.length() > 10) {
                        return;
                    }
                }
                j(strValueOf);
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public final void g() {
        if (this.f2504i) {
            return;
        }
        this.f2504i = true;
        this.f2503h = true;
        this.f2505j = this.f2499a.keyboardBtnSave.getText().toString();
        this.f2506k = this.f2499a.keyboardBtnSaveAndRecreate.getText().toString();
        this.f2499a.keyboardBtnSave.setIconResource(com.ledger.jz.R.drawable.ic_action_save);
        this.f2499a.keyboardBtnSaveAndRecreate.setIconResource(com.ledger.jz.R.drawable.ic_cal_equal);
        this.f2499a.keyboardBtnSave.setText("");
        this.f2499a.keyboardBtnSaveAndRecreate.setText("");
        this.f2499a.keyboardBtnSave.setContentDescription("确定");
        this.f2499a.keyboardBtnSaveAndRecreate.setContentDescription("等于");
        String str = (!"0".equals(this.d) || TextUtils.isEmpty(this.f2501e)) ? this.d : this.f2501e;
        if (TextUtils.isEmpty(str) || "0".equals(str)) {
            i("");
        } else {
            i(str);
        }
        this.f2499a.keyboardTvDisplay.setVisibility(0);
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(0, (int) (getResources().getDisplayMetrics().density * 44.0f));
        valueAnimatorOfInt.setDuration(200L);
        valueAnimatorOfInt.setInterpolator(new AccelerateDecelerateInterpolator());
        valueAnimatorOfInt.addUpdateListener(new l5.b(this, 2));
        this.f2499a.keyboardTvDisplay.setAlpha(0.0f);
        this.f2499a.keyboardTvDisplay.animate().alpha(1.0f).setDuration(200L).setInterpolator(new AccelerateDecelerateInterpolator()).start();
        valueAnimatorOfInt.start();
    }

    public String getValue() {
        return (!"0".equals(this.d) || TextUtils.isEmpty(this.f2501e)) ? this.d : this.f2501e;
    }

    public final void h(boolean z4) {
        this.f2499a.keyboardLayoutCalculate.setVisibility(0);
        int i10 = (int) ((com.ledger.jz.core.state.d.D ? 56 : 48) * getResources().getDisplayMetrics().density);
        if (!z4) {
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.f2499a.keyboardLayoutCalculate.getLayoutParams();
            layoutParams.width = i10;
            this.f2499a.keyboardLayoutCalculate.setLayoutParams(layoutParams);
            this.f2499a.keyboardLayoutCalculate.setAlpha(1.0f);
            return;
        }
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(0, i10);
        valueAnimatorOfInt.setDuration(200L);
        valueAnimatorOfInt.setInterpolator(new AccelerateDecelerateInterpolator());
        valueAnimatorOfInt.addUpdateListener(new l5.b(this, 0));
        this.f2499a.keyboardLayoutCalculate.setAlpha(0.0f);
        this.f2499a.keyboardLayoutCalculate.animate().alpha(1.0f).setDuration(200L).setInterpolator(new AccelerateDecelerateInterpolator()).start();
        valueAnimatorOfInt.start();
    }

    public final void i(String str) {
        this.f2499a.keyboardTvDisplay.setText(str);
    }

    public final void j(String str) {
        this.d = str;
        this.f2501e = null;
        if (this.f2500b != null) {
            if (TextUtils.isEmpty(str)) {
                str = "0.00";
            } else if ("-".equals(str)) {
                str = "-";
            } else {
                boolean z4 = false;
                if (str.startsWith("-")) {
                    String strSubstring = str.substring(1);
                    if (TextUtils.isEmpty(strSubstring) ? false : strSubstring.matches("^(0+\\.?0*|\\.0+)$")) {
                        z4 = true;
                    }
                }
                if (z4) {
                    str = "-0.00";
                } else {
                    try {
                        str = new BigDecimal(str).setScale(2, RoundingMode.HALF_UP).toString();
                    } catch (Exception unused) {
                    }
                }
            }
            this.f2500b.c(str);
        }
    }
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        a();
    }
    public final void onClick(View view) {
        d dVar;
        if (com.ledger.jz.core.state.d.f9449f) {
            j.b(view);
        }
        int id = view.getId();
        if (id == com.ledger.jz.R.id.keyboard_btn_clear) {
            if (this.f2504i) {
                String string = this.f2499a.keyboardTvDisplay.getText().toString();
                if (TextUtils.isEmpty(string)) {
                    return;
                }
                String strF = f.f(1, 0, string);
                if (strF.endsWith(".")) {
                    strF = f.f(1, 0, strF);
                }
                i(strF);
                return;
            }
            String strI = (!"0".equals(this.d) || TextUtils.isEmpty(this.f2501e)) ? this.d : com.ledger.jz.utils.b.i(com.ledger.jz.core.util.d.C(this.f2501e));
            if ("0".equals(strI) || "-".equals(strI)) {
                j("0");
                return;
            } else {
                if (TextUtils.isEmpty(strI)) {
                    return;
                }
                String strF2 = f.f(1, 0, strI);
                if (strF2.endsWith(".")) {
                    strF2 = f.f(1, 0, strF2);
                }
                j(TextUtils.isEmpty(strF2) ? "0" : strF2);
                return;
            }
        }
        if (id == com.ledger.jz.R.id.keyboard_btn_save) {
            if (this.f2504i) {
                b(true);
                return;
            }
            d dVar2 = this.c;
            if (dVar2 != null) {
                dVar2.a(false, false);
                return;
            }
            return;
        }
        if (id == com.ledger.jz.R.id.btn_calculate) {
            if (!this.g) {
                if (this.f2504i) {
                    d();
                    e(true);
                    return;
                } else {
                    g();
                    h(true);
                    return;
                }
            }
            boolean z4 = this.f2499a.keyboardLayoutCalculate.getVisibility() == 0;
            if (this.f2504i) {
                d();
                e(true);
                return;
            } else if (z4) {
                e(true);
                return;
            } else {
                g();
                h(true);
                return;
            }
        }
        if (id != com.ledger.jz.R.id.keyboard_btn_save_and_recreate) {
            if (id != com.ledger.jz.R.id.btn_calculate_1 && id != com.ledger.jz.R.id.btn_calculate_2 && id != com.ledger.jz.R.id.btn_calculate_3 && id != com.ledger.jz.R.id.btn_calculate_4) {
                f(((MaterialButton) view).getText().toString().charAt(0));
                return;
            }
            char cCharAt = view.getTag().toString().charAt(0);
            if (this.f2504i) {
                f(cCharAt);
                return;
            }
            if (this.f2499a.keyboardLayoutCalculate.getVisibility() != 0) {
                h(true);
            }
            g();
            String strI2 = this.d;
            if ("0".equals(strI2) && !TextUtils.isEmpty(this.f2501e)) {
                strI2 = com.ledger.jz.utils.b.i(com.ledger.jz.core.util.d.C(this.f2501e));
            }
            i(strI2 + cCharAt);
            return;
        }
        if (this.f2504i) {
            b(false);
            return;
        }
        int i10 = this.f2502f;
        if (i10 == 2) {
            j("0");
            return;
        }
        if (i10 != 1) {
            if ((i10 == 0 || i10 == 3) && (dVar = this.c) != null) {
                dVar.a(true, false);
                return;
            }
            return;
        }
        String str = this.d;
        if ("0".equals(str)) {
            j("-");
        } else if ("-".equals(str)) {
            j("0");
        } else {
            j(str.startsWith("-") ? str.substring(1) : "-".concat(str));
        }
    }

    public void setBtnSaveText(int i10) {
        this.f2499a.keyboardBtnSave.setText(i10);
    }

    public void setInitValue(String str) {
        this.f2501e = str;
    }

    public void setKbOnConfirmListener(d dVar) {
        this.c = dVar;
    }

    public void setKbOnTextChangeListener(e eVar) {
        this.f2500b = eVar;
    }

    public void setShowOperatorByDefault(boolean z4) {
        if (this.g != z4) {
            this.g = z4;
            a();
        }
    }

    public void setType(int i10) {
        this.f2502f = i10;
        if (i10 == 1) {
            this.f2499a.keyboardBtnSaveAndRecreate.setVisibility(0);
            this.f2499a.keyboardBtnSaveAndRecreate.setText("+/-");
            this.f2499a.keyboardBtnSaveAndRecreate.setTextSize(1, 20.0f);
        } else if (i10 == 2) {
            this.f2499a.keyboardBtnSaveAndRecreate.setVisibility(0);
            this.f2499a.keyboardBtnSaveAndRecreate.setText(com.ledger.jz.R.string.action_clear);
            this.f2499a.keyboardBtnSaveAndRecreate.setTextSize(1, 14.0f);
        } else if (i10 != 3) {
            this.f2499a.keyboardBtnSaveAndRecreate.setVisibility(0);
            this.f2499a.keyboardBtnSaveAndRecreate.setText(com.ledger.jz.R.string.action_save_restart);
            this.f2499a.keyboardBtnSaveAndRecreate.setTextSize(1, 14.0f);
        } else {
            this.f2499a.keyboardBtnSaveAndRecreate.setVisibility(0);
            this.f2499a.keyboardBtnSaveAndRecreate.setText(com.ledger.jz.R.string.action_delete);
            this.f2499a.keyboardBtnSaveAndRecreate.setTextColor(getContext().getColor(com.ledger.jz.R.color.md_theme_error));
            this.f2499a.keyboardBtnSaveAndRecreate.setTextSize(1, 14.0f);
        }
    }

    public void setValue(String str) {
        this.d = str;
        if (!this.f2503h || TextUtils.isEmpty(this.f2499a.keyboardTvDisplay.getText())) {
            return;
        }
        String string = this.f2499a.keyboardTvDisplay.getText().toString();
        if (TextUtils.isEmpty(string) || !c4.b.w(string.charAt(string.length() - 1))) {
            return;
        }
        StringBuilder sbV = f.v(str);
        sbV.append(string.substring(string.length() - 1));
        i(sbV.toString());
    }
}
