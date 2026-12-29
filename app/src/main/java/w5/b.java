package w5;

import android.content.Context;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.text.InputFilter;
import android.view.View;
import android.widget.EditText;
import android.widget.LinearLayout;
import androidx.appcompat.app.AlertDialog;
import com.flask.colorpicker.ColorPickerView;
import com.flask.colorpicker.slider.AlphaSlider;
import com.flask.colorpicker.slider.LightnessSlider;
import java.util.ArrayList;
import v5.f;

/* JADX INFO: loaded from: classes3.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public AlertDialog.Builder f9230a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public LinearLayout f9231b;
    public ColorPickerView c;
    public LightnessSlider d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public AlphaSlider f9232e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public EditText f9233f;
    public boolean g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f9234h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f9235i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f9236j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Integer[] f9237k;

    public static b b(Context context) {
        b bVar = new b();
        bVar.g = true;
        bVar.f9234h = true;
        bVar.f9235i = true;
        bVar.f9236j = false;
        bVar.f9237k = new Integer[]{null, null, null, null, null};
        int dimension = (int) (context.getResources().getDimension(v5.d.default_slider_margin) + 0.5f);
        int dimension2 = (int) (context.getResources().getDimension(v5.d.default_margin_top) + 0.5f);
        AlertDialog.Builder builder = new AlertDialog.Builder(context, 0);
        bVar.f9230a = builder;
        LinearLayout linearLayout = new LinearLayout(context);
        bVar.f9231b = linearLayout;
        linearLayout.setOrientation(1);
        linearLayout.setGravity(1);
        linearLayout.setPadding(dimension, dimension2, dimension, 0);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, 0);
        layoutParams.weight = 1.0f;
        ColorPickerView colorPickerView = new ColorPickerView(context, null);
        colorPickerView.f2576f = 8;
        colorPickerView.g = 1.0f;
        colorPickerView.f2577h = 1.0f;
        colorPickerView.f2578i = new Integer[]{null, null, null, null, null};
        colorPickerView.f2579j = 0;
        Paint paint = (Paint) c0.b.k().f7596b;
        paint.setColor(0);
        colorPickerView.f2582m = paint;
        Paint paint2 = (Paint) c0.b.k().f7596b;
        paint2.setColor(0);
        colorPickerView.f2583n = paint2;
        colorPickerView.f2584o = (Paint) c0.b.k().f7596b;
        colorPickerView.f2586q = new ArrayList();
        colorPickerView.f2587r = new ArrayList();
        colorPickerView.v = new v5.c(colorPickerView);
        colorPickerView.c(context, null);
        bVar.c = colorPickerView;
        linearLayout.addView(colorPickerView, layoutParams);
        builder.setView(linearLayout);
        return bVar;
    }

    public final AlertDialog a() {
        int i10 = 0;
        AlertDialog.Builder builder = this.f9230a;
        Context context = builder.getContext();
        Integer[] numArr = this.f9237k;
        Integer numValueOf = 0;
        int i11 = 0;
        while (i11 < numArr.length && numArr[i11] != null) {
            i11++;
            numValueOf = Integer.valueOf(i11 / 2);
        }
        int iIntValue = numValueOf.intValue();
        ColorPickerView colorPickerView = this.c;
        colorPickerView.f2578i = numArr;
        colorPickerView.f2579j = iIntValue;
        Integer num = numArr[iIntValue];
        if (num == null) {
            num = -1;
        }
        colorPickerView.d(num.intValue(), true);
        colorPickerView.setShowBorder(this.f9235i);
        boolean z4 = this.g;
        LinearLayout linearLayout = this.f9231b;
        if (z4) {
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, (int) (context.getResources().getDimension(v5.d.default_slider_height) + 0.5f));
            LightnessSlider lightnessSlider = new LightnessSlider(context, null);
            lightnessSlider.f2611l = (Paint) c0.b.k().f7596b;
            lightnessSlider.f2612m = (Paint) c0.b.k().f7596b;
            l5.a aVarK = c0.b.k();
            Paint paint = (Paint) aVarK.f7596b;
            paint.setColor(-1);
            PorterDuff.Mode mode = PorterDuff.Mode.CLEAR;
            aVarK.o();
            lightnessSlider.f2613n = paint;
            this.d = lightnessSlider;
            lightnessSlider.setLayoutParams(layoutParams);
            linearLayout.addView(this.d);
            colorPickerView.setLightnessSlider(this.d);
            LightnessSlider lightnessSlider2 = this.d;
            Integer numValueOf2 = 0;
            int i12 = 0;
            while (i12 < numArr.length && numArr[i12] != null) {
                i12++;
                numValueOf2 = Integer.valueOf(i12 / 2);
            }
            lightnessSlider2.setColor(numArr[numValueOf2.intValue()].intValue());
            this.d.setShowBorder(this.f9235i);
        }
        if (this.f9234h) {
            LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, (int) (context.getResources().getDimension(v5.d.default_slider_height) + 0.5f));
            AlphaSlider alphaSlider = new AlphaSlider(context, null);
            alphaSlider.f2602l = (Paint) c0.b.k().f7596b;
            alphaSlider.f2603m = (Paint) c0.b.k().f7596b;
            alphaSlider.f2604n = (Paint) c0.b.k().f7596b;
            l5.a aVarK2 = c0.b.k();
            Paint paint2 = (Paint) aVarK2.f7596b;
            paint2.setColor(-1);
            PorterDuff.Mode mode2 = PorterDuff.Mode.CLEAR;
            aVarK2.o();
            alphaSlider.f2605o = paint2;
            alphaSlider.f2606p = (Paint) c0.b.k().f7596b;
            this.f9232e = alphaSlider;
            alphaSlider.setLayoutParams(layoutParams2);
            linearLayout.addView(this.f9232e);
            colorPickerView.setAlphaSlider(this.f9232e);
            AlphaSlider alphaSlider2 = this.f9232e;
            Integer numValueOf3 = 0;
            int i13 = 0;
            while (i13 < numArr.length && numArr[i13] != null) {
                i13++;
                numValueOf3 = Integer.valueOf(i13 / 2);
            }
            alphaSlider2.setColor(numArr[numValueOf3.intValue()].intValue());
            this.f9232e.setShowBorder(this.f9235i);
        }
        if (this.f9236j) {
            LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-2, -2);
            EditText editText = (EditText) View.inflate(context, f.color_edit, null);
            this.f9233f = editText;
            editText.setFilters(new InputFilter[]{new InputFilter.AllCaps()});
            this.f9233f.setSingleLine();
            this.f9233f.setVisibility(8);
            this.f9233f.setFilters(new InputFilter[]{new InputFilter.LengthFilter(this.f9234h ? 9 : 7)});
            linearLayout.addView(this.f9233f, layoutParams3);
            EditText editText2 = this.f9233f;
            Integer numValueOf4 = 0;
            while (i10 < numArr.length && numArr[i10] != null) {
                i10++;
                numValueOf4 = Integer.valueOf(i10 / 2);
            }
            editText2.setText(t0.a.i(numArr[numValueOf4.intValue()].intValue(), this.f9234h));
            colorPickerView.setColorEdit(this.f9233f);
        }
        return builder.create();
    }
}
