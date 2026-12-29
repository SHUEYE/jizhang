package com.flask.colorpicker;

import a2.e;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.util.AttributeSet;
import android.view.View;
import android.widget.EditText;
import androidx.core.view.ViewCompat;
import com.flask.colorpicker.slider.AlphaSlider;
import com.flask.colorpicker.slider.LightnessSlider;
import java.util.ArrayList;
import java.util.Iterator;
import v5.a;
import v5.c;
import v5.g;
import w5.d;
import x5.b;

/* JADX INFO: loaded from: classes3.dex */
public class ColorPickerView extends View {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Bitmap f2573a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Canvas f2574b;
    public Bitmap c;
    public Canvas d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f2575e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f2576f;
    public float g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f2577h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Integer[] f2578i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f2579j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Integer f2580k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public Integer f2581l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public Paint f2582m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public Paint f2583n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public Paint f2584o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public a f2585p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public ArrayList f2586q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public ArrayList f2587r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public LightnessSlider f2588s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public AlphaSlider f2589t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public EditText f2590u;
    public c v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public b f2591w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public int f2592x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public int f2593y;

    public enum WHEEL_TYPE {
        FLOWER,
        CIRCLE;

        public static WHEEL_TYPE indexOf(int i10) {
            if (i10 != 0 && i10 == 1) {
                return CIRCLE;
            }
            return FLOWER;
        }
    }

    public ColorPickerView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f2576f = 8;
        this.g = 1.0f;
        this.f2577h = 1.0f;
        this.f2578i = new Integer[]{null, null, null, null, null};
        this.f2579j = 0;
        Paint paint = (Paint) c0.b.k().f7596b;
        paint.setColor(0);
        this.f2582m = paint;
        Paint paint2 = (Paint) c0.b.k().f7596b;
        paint2.setColor(0);
        this.f2583n = paint2;
        this.f2584o = (Paint) c0.b.k().f7596b;
        this.f2586q = new ArrayList();
        this.f2587r = new ArrayList();
        this.v = new c(this);
        c(context, attributeSet);
    }

    public ColorPickerView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f2576f = 8;
        this.g = 1.0f;
        this.f2577h = 1.0f;
        this.f2578i = new Integer[]{null, null, null, null, null};
        this.f2579j = 0;
        Paint paint = (Paint) c0.b.k().f7596b;
        paint.setColor(0);
        this.f2582m = paint;
        Paint paint2 = (Paint) c0.b.k().f7596b;
        paint2.setColor(0);
        this.f2583n = paint2;
        this.f2584o = (Paint) c0.b.k().f7596b;
        this.f2586q = new ArrayList();
        this.f2587r = new ArrayList();
        this.v = new c(this);
        c(context, attributeSet);
    }

    private void setColorPreviewColor(int i10) {
    }

    private void setColorText(int i10) {
        EditText editText = this.f2590u;
        if (editText == null) {
            return;
        }
        editText.setText(t0.a.i(i10, this.f2589t != null));
    }

    private void setColorToSliders(int i10) {
        LightnessSlider lightnessSlider = this.f2588s;
        if (lightnessSlider != null) {
            lightnessSlider.setColor(i10);
        }
        AlphaSlider alphaSlider = this.f2589t;
        if (alphaSlider != null) {
            alphaSlider.setColor(i10);
        }
    }

    private void setHighlightedColor(int i10) {
        throw null;
    }

    public final void a(int i10, int i11) {
        ArrayList arrayList = this.f2586q;
        if (arrayList == null || i10 == i11) {
            return;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            if (it.next() != null) {
                throw new ClassCastException();
            }
            try {
                throw null;
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }

    public final a b(int i10) {
        float[] fArr = new float[3];
        Color.colorToHSV(i10, fArr);
        char c = 1;
        char c10 = 0;
        double d = 3.141592653589793d;
        double d7 = 180.0d;
        double dCos = Math.cos((((double) fArr[0]) * 3.141592653589793d) / 180.0d) * ((double) fArr[1]);
        double dSin = Math.sin((((double) fArr[0]) * 3.141592653589793d) / 180.0d) * ((double) fArr[1]);
        a aVar = null;
        double d10 = Double.MAX_VALUE;
        for (Object obj : (ArrayList) ((e) this.f2591w).f17b) {
            a aVar2 = (a) obj;
            char c11 = c;
            float[] fArr2 = aVar2.c;
            char c12 = c10;
            double d11 = d;
            double d12 = d7;
            double dCos2 = Math.cos((((double) fArr2[c12]) * d11) / d12) * ((double) fArr2[c11]);
            double dSin2 = Math.sin((((double) fArr2[c12]) * d11) / d12) * ((double) fArr2[c11]);
            double d13 = dCos - dCos2;
            double d14 = dSin - dSin2;
            double d15 = (d14 * d14) + (d13 * d13);
            if (d15 < d10) {
                d10 = d15;
                aVar = aVar2;
            }
            c = c11;
            c10 = c12;
            d = d11;
            d7 = d12;
        }
        return aVar;
    }

    public final void c(Context context, AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, v5.g.ColorPickerPreference);
        this.f2576f = typedArrayObtainStyledAttributes.getInt(v5.g.ColorPickerPreference_density, 10);
        this.f2580k = Integer.valueOf(typedArrayObtainStyledAttributes.getInt(v5.g.ColorPickerPreference_initialColor, -1));
        this.f2581l = Integer.valueOf(typedArrayObtainStyledAttributes.getInt(v5.g.ColorPickerPreference_pickerColorEditTextColor, -1));
        e eVarA = w5.d.a(WHEEL_TYPE.indexOf(typedArrayObtainStyledAttributes.getInt(v5.g.ColorPickerPreference_wheelType, 0)));
        this.f2592x = typedArrayObtainStyledAttributes.getResourceId(v5.g.ColorPickerPreference_alphaSliderView, 0);
        this.f2593y = typedArrayObtainStyledAttributes.getResourceId(v5.g.ColorPickerPreference_lightnessSliderView, 0);
        setRenderer(eVarA);
        setDensity(this.f2576f);
        d(this.f2580k, true);
        typedArrayObtainStyledAttributes.recycle();
    }

    public final void d(int i10, boolean z4) {
        float[] fArr = new float[3];
        Color.colorToHSV(i10, fArr);
        this.f2577h = Color.alpha(i10) / 255.0f;
        this.g = fArr[2];
        this.f2578i[this.f2579j] = Integer.valueOf(i10);
        this.f2580k = Integer.valueOf(i10);
        setColorPreviewColor(i10);
        setColorToSliders(i10);
        if (this.f2590u != null && z4) {
            setColorText(i10);
        }
        this.f2585p = b(i10);
    }

    public final void e() {
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        if (measuredHeight < measuredWidth) {
            measuredWidth = measuredHeight;
        }
        if (measuredWidth <= 0) {
            return;
        }
        Bitmap bitmap = this.f2573a;
        if (bitmap == null || bitmap.getWidth() != measuredWidth) {
            this.f2573a = Bitmap.createBitmap(measuredWidth, measuredWidth, Bitmap.Config.ARGB_8888);
            this.f2574b = new Canvas(this.f2573a);
            this.f2584o.setShader(c0.b.d(26));
        }
        Bitmap bitmap2 = this.c;
        if (bitmap2 == null || bitmap2.getWidth() != measuredWidth) {
            this.c = Bitmap.createBitmap(measuredWidth, measuredWidth, Bitmap.Config.ARGB_8888);
            this.d = new Canvas(this.c);
        }
        Canvas canvas = this.f2574b;
        PorterDuff.Mode mode = PorterDuff.Mode.CLEAR;
        canvas.drawColor(0, mode);
        this.d.drawColor(0, mode);
        if (this.f2591w != null) {
            float width = this.f2574b.getWidth() / 2.0f;
            int i10 = this.f2576f;
            float f3 = (width - 1.5374999f) - (width / i10);
            float f7 = (f3 / (i10 - 1)) / 2.0f;
            e eVar = (e) this.f2591w;
            if (((x5.a) eVar.f16a) == null) {
                eVar.f16a = new x5.a();
            }
            x5.a aVar = (x5.a) eVar.f16a;
            aVar.f9430a = i10;
            aVar.f9431b = f3;
            aVar.c = f7;
            aVar.d = 1.5374999f;
            aVar.f9432e = this.f2577h;
            aVar.f9433f = this.g;
            aVar.g = this.f2574b;
            eVar.f16a = aVar;
            ((ArrayList) eVar.f17b).clear();
            this.f2591w.a();
        }
        invalidate();
    }

    public Integer[] getAllColors() {
        return this.f2578i;
    }

    public int getSelectedColor() {
        int iHSVToColor;
        a aVar = this.f2585p;
        if (aVar != null) {
            int i10 = aVar.f9166e;
            float[] fArr = {0.0f, 0.0f, this.g};
            Color.colorToHSV(i10, fArr);
            iHSVToColor = Color.HSVToColor(fArr);
        } else {
            iHSVToColor = 0;
        }
        return (iHSVToColor & ViewCompat.MEASURED_SIZE_MASK) | (Math.round(this.f2577h * 255.0f) << 24);
    }
    public final void onDraw(Canvas canvas) {
        a aVar;
        super.onDraw(canvas);
        canvas.drawColor(0);
        float width = ((canvas.getWidth() / 1.025f) / this.f2576f) / 2.0f;
        if (this.f2573a == null || (aVar = this.f2585p) == null) {
            return;
        }
        Paint paint = this.f2582m;
        paint.setColor(Color.HSVToColor(aVar.a(this.g)));
        paint.setAlpha((int) (this.f2577h * 255.0f));
        Canvas canvas2 = this.d;
        a aVar2 = this.f2585p;
        float f3 = 4.0f + width;
        canvas2.drawCircle(aVar2.f9164a, aVar2.f9165b, f3, this.f2584o);
        Canvas canvas3 = this.d;
        a aVar3 = this.f2585p;
        canvas3.drawCircle(aVar3.f9164a, aVar3.f9165b, f3, paint);
        l5.a aVarK = c0.b.k();
        Paint paint2 = (Paint) aVarK.f7596b;
        paint2.setColor(-1);
        paint2.setStyle(Paint.Style.STROKE);
        paint2.setStrokeWidth(0.5f * width);
        PorterDuff.Mode mode = PorterDuff.Mode.CLEAR;
        aVarK.o();
        this.f2583n = paint2;
        if (this.f2575e) {
            Canvas canvas4 = this.f2574b;
            a aVar4 = this.f2585p;
            canvas4.drawCircle(aVar4.f9164a, aVar4.f9165b, (paint2.getStrokeWidth() / 2.0f) + width, this.f2583n);
        }
        canvas.drawBitmap(this.f2573a, 0.0f, 0.0f, (Paint) null);
        Canvas canvas5 = this.d;
        a aVar5 = this.f2585p;
        canvas5.drawCircle(aVar5.f9164a, aVar5.f9165b, (this.f2583n.getStrokeWidth() / 2.0f) + width, this.f2583n);
        canvas.drawBitmap(this.c, 0.0f, 0.0f, (Paint) null);
    }
    public final void onLayout(boolean z4, int i10, int i11, int i12, int i13) {
        super.onLayout(z4, i10, i11, i12, i13);
        if (this.f2592x != 0) {
            setAlphaSlider((AlphaSlider) getRootView().findViewById(this.f2592x));
        }
        if (this.f2593y != 0) {
            setLightnessSlider((LightnessSlider) getRootView().findViewById(this.f2593y));
        }
        e();
        this.f2585p = b(this.f2580k);
    }
    public final void onMeasure(int i10, int i11) {
        super.onMeasure(i10, i11);
        int mode = View.MeasureSpec.getMode(i10);
        if (mode != 0) {
            i10 = (mode == Integer.MIN_VALUE || mode == 1073741824) ? View.MeasureSpec.getSize(i10) : 0;
        }
        int mode2 = View.MeasureSpec.getMode(i11);
        if (mode2 != 0) {
            i11 = (mode2 == Integer.MIN_VALUE || mode2 == 1073741824) ? View.MeasureSpec.getSize(i11) : 0;
        }
        if (i11 < i10) {
            i10 = i11;
        }
        setMeasuredDimension(i10, i10);
    }
    public final void onSizeChanged(int i10, int i11, int i12, int i13) {
        super.onSizeChanged(i10, i11, i12, i13);
        e();
    }

    /* JADX WARN: Code restructure failed: missing block: B:6:0x000b, code lost:
    
        if (r0 != 2) goto L22;
     */
    // Verified restoration copied from java-methods/com/flask/colorpicker/ColorPickerView.java; raw DEX member names.
    // Restoration source copied from java-methods/com/flask/colorpicker/ColorPickerView.java; raw DEX member names. See current build validation report.
    public final boolean onTouchEvent(android.view.MotionEvent event) {
    int action = event.getAction();
    if (action == 0 || action == 2) {
        int previousColor = getSelectedColor();
        float x = event.getX();
        float y = event.getY();
        java.util.Iterator iterator = ((java.util.ArrayList) ((a2.e) this.f2591w).f17b).iterator();
        v5.a nearest = null;
        double shortest = Double.MAX_VALUE;
        while (iterator.hasNext()) {
            v5.a circle = (v5.a) iterator.next();
            double dx = (double) (circle.f9164a - x);
            double dy = (double) (circle.f9165b - y);
            double distance = dy * dy + dx * dx;
            if (shortest > distance) {
                nearest = circle;
                shortest = distance;
            }
        }
        this.f2585p = nearest;
        int selectedColor = getSelectedColor();
        this.a(previousColor, selectedColor);
        this.f2580k = Integer.valueOf(selectedColor);
        this.setColorToSliders(selectedColor);
        this.e();
        this.invalidate();
        return true;
    }
    if (action == 1) {
        int selectedColor = getSelectedColor();
        java.util.ArrayList listeners = this.f2587r;
        if (listeners != null) {
            java.util.Iterator iterator = listeners.iterator();
            while (iterator.hasNext()) {
                if (iterator.next() != null) {
                    throw new ClassCastException();
                }
                try {
                    throw (NullPointerException) null;
                } catch (Exception error) {
                    error.printStackTrace();
                }
            }
        }
        this.setColorToSliders(selectedColor);
        this.setColorText(selectedColor);
        this.setColorPreviewColor(selectedColor);
        this.invalidate();
    }
    return true;
}
    public final void onWindowFocusChanged(boolean z4) {
        super.onWindowFocusChanged(z4);
        e();
        this.f2585p = b(this.f2580k);
    }

    public void setAlphaSlider(AlphaSlider alphaSlider) {
        this.f2589t = alphaSlider;
        if (alphaSlider != null) {
            alphaSlider.setColorPicker(this);
            this.f2589t.setColor(getSelectedColor());
        }
    }

    public void setAlphaValue(float f3) {
        Integer num;
        int selectedColor = getSelectedColor();
        this.f2577h = f3;
        int iHSVToColor = Color.HSVToColor(Math.round(f3 * 255.0f), this.f2585p.a(this.g));
        this.f2580k = Integer.valueOf(iHSVToColor);
        EditText editText = this.f2590u;
        if (editText != null) {
            editText.setText(t0.a.i(iHSVToColor, this.f2589t != null));
        }
        LightnessSlider lightnessSlider = this.f2588s;
        if (lightnessSlider != null && (num = this.f2580k) != null) {
            lightnessSlider.setColor(num);
        }
        a(selectedColor, this.f2580k);
        e();
        invalidate();
    }

    public void setColorEdit(EditText editText) {
        this.f2590u = editText;
        if (editText != null) {
            editText.setVisibility(0);
            this.f2590u.addTextChangedListener(this.v);
            setColorEditTextColor(this.f2581l);
        }
    }

    public void setColorEditTextColor(int i10) {
        this.f2581l = Integer.valueOf(i10);
        EditText editText = this.f2590u;
        if (editText != null) {
            editText.setTextColor(i10);
        }
    }

    public void setDensity(int i10) {
        this.f2576f = Math.max(2, i10);
        invalidate();
    }

    public void setLightness(float f3) {
        Integer num;
        int selectedColor = getSelectedColor();
        this.g = f3;
        if (this.f2585p != null) {
            int iHSVToColor = Color.HSVToColor(Math.round(this.f2577h * 255.0f), this.f2585p.a(f3));
            this.f2580k = Integer.valueOf(iHSVToColor);
            EditText editText = this.f2590u;
            if (editText != null) {
                editText.setText(t0.a.i(iHSVToColor, this.f2589t != null));
            }
            AlphaSlider alphaSlider = this.f2589t;
            if (alphaSlider != null && (num = this.f2580k) != null) {
                alphaSlider.setColor(num);
            }
            a(selectedColor, this.f2580k);
            e();
            invalidate();
        }
    }

    public void setLightnessSlider(LightnessSlider lightnessSlider) {
        this.f2588s = lightnessSlider;
        if (lightnessSlider != null) {
            lightnessSlider.setColorPicker(this);
            this.f2588s.setColor(getSelectedColor());
        }
    }

    public void setRenderer(b bVar) {
        this.f2591w = bVar;
        invalidate();
    }

    public void setSelectedColor(int i10) {
        Integer[] numArr = this.f2578i;
        if (numArr == null || numArr.length < i10) {
            return;
        }
        this.f2579j = i10;
        setHighlightedColor(i10);
        Integer num = this.f2578i[i10];
        if (num == null) {
            return;
        }
        d(num, true);
        e();
        invalidate();
    }

    public void setShowBorder(boolean z4) {
        this.f2575e = z4;
    }
}
