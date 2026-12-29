package com.andrognito.patternlockview;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.accessibility.AccessibilityManager;
import android.view.animation.AnimationUtils;
import android.view.animation.Interpolator;
import androidx.annotation.ColorInt;
import androidx.annotation.Dimension;
import androidx.core.content.ContextCompat;
import com.ledger.jz.R;
import com.ledger.jz.setting.lock.LockActivity;
import com.hjq.toast.Toaster;
import java.io.UnsupportedEncodingException;
import java.lang.reflect.Array;
import java.math.BigInteger;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/* JADX INFO: loaded from: classes3.dex */
public class PatternLockView extends View {
    public static int H;
    public float A;
    public float B;
    public final Path C;
    public final Rect D;
    public final Rect E;
    public Interpolator F;
    public Interpolator G;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public f[][] f704a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f705b;
    public long c;
    public final float d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f706e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f707f;
    public int g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f708h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f709i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f710j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f711k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f712l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f713m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f714n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public Paint f715o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public Paint f716p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final ArrayList<r1.a> f717q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public ArrayList f718r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean[][] f719s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public float f720t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public float f721u;
    public int v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public boolean f722w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public boolean f723x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public boolean f724y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public boolean f725z;

    public static class Dot implements Parcelable {
        public static final Parcelable.Creator<Dot> CREATOR;
        public static final Dot[][] c;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f726a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f727b;

        static {
            int i10 = PatternLockView.H;
            c = (Dot[][]) Array.newInstance((Class<?>) Dot.class, i10, i10);
            for (int i11 = 0; i11 < PatternLockView.H; i11++) {
                for (int i12 = 0; i12 < PatternLockView.H; i12++) {
                    Dot[] dotArr = c[i11];
                    Dot dot = new Dot();
                    k(i11, i12);
                    dot.f726a = i11;
                    dot.f727b = i12;
                    dotArr[i12] = dot;
                }
            }
            CREATOR = new e();
        }

        public static void k(int i10, int i11) {
            if (i10 >= 0) {
                int i12 = PatternLockView.H;
                if (i10 <= i12 - 1) {
                    if (i11 < 0 || i11 > i12 - 1) {
                        StringBuilder sb = new StringBuilder("mColumn must be in range 0-");
                        sb.append(PatternLockView.H - 1);
                        throw new IllegalArgumentException(sb.toString());
                    }
                    return;
                }
            }
            StringBuilder sb2 = new StringBuilder("mRow must be in range 0-");
            sb2.append(PatternLockView.H - 1);
            throw new IllegalArgumentException(sb2.toString());
        }

        public static synchronized Dot l(int i10, int i11) {
            k(i10, i11);
            return c[i10][i11];
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof Dot)) {
                return super.equals(obj);
            }
            Dot dot = (Dot) obj;
            return this.f727b == dot.f727b && this.f726a == dot.f726a;
        }

        public final int hashCode() {
            return (this.f726a * 31) + this.f727b;
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("(Row = ");
            sb.append(this.f726a);
            sb.append(", Col = ");
            return androidx.appcompat.app.f.p(sb, ")", this.f727b);
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i10) {
            parcel.writeInt(this.f727b);
            parcel.writeInt(this.f726a);
        }
    }

    public static class SavedState extends View.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new g();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f728a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f729b;
        public final boolean c;
        public final boolean d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final boolean f730e;

        public SavedState(Parcel parcel) {
            super(parcel);
            this.f728a = parcel.readString();
            this.f729b = parcel.readInt();
            this.c = ((Boolean) parcel.readValue(null)).booleanValue();
            this.d = ((Boolean) parcel.readValue(null)).booleanValue();
            this.f730e = ((Boolean) parcel.readValue(null)).booleanValue();
        }

        public SavedState(Parcelable parcelable, String str, int i10, boolean z4, boolean z7, boolean z10) {
            super(parcelable);
            this.f728a = str;
            this.f729b = i10;
            this.c = z4;
            this.d = z7;
            this.f730e = z10;
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i10) {
            super.writeToParcel(parcel, i10);
            parcel.writeString(this.f728a);
            parcel.writeInt(this.f729b);
            parcel.writeValue(Boolean.valueOf(this.c));
            parcel.writeValue(Boolean.valueOf(this.d));
            parcel.writeValue(Boolean.valueOf(this.f730e));
        }
    }

    public PatternLockView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.d = 0.6f;
        this.f720t = -1.0f;
        this.f721u = -1.0f;
        this.v = 0;
        this.f722w = true;
        this.f723x = false;
        this.f724y = true;
        this.f725z = false;
        this.C = new Path();
        this.D = new Rect();
        this.E = new Rect();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, k.PatternLockView);
        try {
            H = typedArrayObtainStyledAttributes.getInt(k.PatternLockView_dotCount, 3);
            this.f706e = typedArrayObtainStyledAttributes.getBoolean(k.PatternLockView_aspectRatioEnabled, false);
            this.f707f = typedArrayObtainStyledAttributes.getInt(k.PatternLockView_aspectRatio, 0);
            this.f710j = (int) typedArrayObtainStyledAttributes.getDimension(k.PatternLockView_pathWidth, getContext().getResources().getDimension(i.pattern_lock_path_width));
            this.g = typedArrayObtainStyledAttributes.getColor(k.PatternLockView_normalStateColor, ContextCompat.getColor(getContext(), h.white));
            this.f709i = typedArrayObtainStyledAttributes.getColor(k.PatternLockView_correctStateColor, ContextCompat.getColor(getContext(), h.white));
            this.f708h = typedArrayObtainStyledAttributes.getColor(k.PatternLockView_wrongStateColor, ContextCompat.getColor(getContext(), h.pomegranate));
            this.f711k = (int) typedArrayObtainStyledAttributes.getDimension(k.PatternLockView_dotNormalSize, getContext().getResources().getDimension(i.pattern_lock_dot_size));
            this.f712l = (int) typedArrayObtainStyledAttributes.getDimension(k.PatternLockView_dotSelectedSize, getContext().getResources().getDimension(i.pattern_lock_dot_selected_size));
            this.f713m = typedArrayObtainStyledAttributes.getInt(k.PatternLockView_dotAnimationDuration, 190);
            this.f714n = typedArrayObtainStyledAttributes.getInt(k.PatternLockView_pathEndAnimationDuration, 100);
            typedArrayObtainStyledAttributes.recycle();
            int i10 = H;
            this.f705b = i10 * i10;
            this.f718r = new ArrayList(this.f705b);
            int i11 = H;
            this.f719s = (boolean[][]) Array.newInstance((Class<?>) Boolean.TYPE, i11, i11);
            int i12 = H;
            this.f704a = (f[][]) Array.newInstance((Class<?>) f.class, i12, i12);
            for (int i13 = 0; i13 < H; i13++) {
                for (int i14 = 0; i14 < H; i14++) {
                    f[][] fVarArr = this.f704a;
                    fVarArr[i13][i14] = new f();
                    fVarArr[i13][i14].f741a = this.f711k;
                }
            }
            this.f717q = new ArrayList();
            g();
        } catch (Throwable th) {
            typedArrayObtainStyledAttributes.recycle();
            throw th;
        }
    }

    public final void a(Dot dot) {
        PatternLockView patternLockView;
        boolean[] zArr = this.f719s[dot.f726a];
        int i10 = dot.f727b;
        zArr[i10] = true;
        this.f718r.add(dot);
        if (this.f723x) {
            patternLockView = this;
        } else {
            f[][] fVarArr = this.f704a;
            int i11 = dot.f726a;
            f fVar = fVarArr[i11][i10];
            j(this.f711k, this.f712l, this.f713m, this.G, fVar, new a(this, fVar));
            float f3 = this.f720t;
            float f7 = this.f721u;
            float fD = d(i10);
            float fE = e(i11);
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            patternLockView = this;
            valueAnimatorOfFloat.addUpdateListener(new b(this, fVar, f3, fD, f7, fE));
            valueAnimatorOfFloat.addListener(new c(0, fVar));
            valueAnimatorOfFloat.setInterpolator(patternLockView.F);
            valueAnimatorOfFloat.setDuration(patternLockView.f714n);
            valueAnimatorOfFloat.start();
            fVar.d = valueAnimatorOfFloat;
        }
        announceForAccessibility(getContext().getString(j.message_pattern_dot_added));
        for (r1.a aVar : patternLockView.f717q) {
        }
    }

    public final void b() {
        for (int i10 = 0; i10 < H; i10++) {
            for (int i11 = 0; i11 < H; i11++) {
                this.f719s[i10][i11] = false;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:14:0x002c  */
    public final Dot c(float f3, float f7) {
        Dot dotL;
        float f10 = this.B;
        float f11 = this.d;
        float f12 = f10 * f11;
        float fB = androidx.appcompat.app.f.B(f10, f12, 2.0f, getPaddingTop());
        int i10 = 0;
        int i11 = 0;
        while (true) {
            if (i11 >= H) {
                i11 = -1;
                break;
            }
            float f13 = (i11 * f10) + fB;
            if (f7 >= f13 && f7 <= f13 + f12) {
                break;
            }
            i11++;
        }
        Dot dotL2 = null;
        if (i11 < 0) {
            dotL = null;
        } else {
            float f14 = this.A;
            float f15 = f11 * f14;
            float fB2 = androidx.appcompat.app.f.B(f14, f15, 2.0f, getPaddingLeft());
            while (true) {
                if (i10 >= H) {
                    i10 = -1;
                    break;
                }
                float f16 = (i10 * f14) + fB2;
                if (f3 >= f16 && f3 <= f16 + f15) {
                    break;
                }
                i10++;
            }
            if (i10 >= 0 && !this.f719s[i11][i10]) {
                dotL = Dot.l(i11, i10);
            } else {
                dotL = null;
            }
        }
        if (dotL == null) {
            return null;
        }
        ArrayList arrayList = this.f718r;
        if (!arrayList.isEmpty()) {
            Dot dot = (Dot) androidx.appcompat.app.f.d(arrayList, 1);
            int i12 = dot.f726a;
            int i13 = dotL.f726a - i12;
            int i14 = dotL.f727b;
            int i15 = dot.f727b;
            int i16 = i14 - i15;
            if (Math.abs(i13) == 2 && Math.abs(i16) != 1) {
                i12 = (i13 > 0 ? 1 : -1) + dot.f726a;
            }
            if (Math.abs(i16) == 2 && Math.abs(i13) != 1) {
                i15 += i16 > 0 ? 1 : -1;
            }
            dotL2 = Dot.l(i12, i15);
        }
        if (dotL2 != null && !this.f719s[dotL2.f726a][dotL2.f727b]) {
            a(dotL2);
        }
        a(dotL);
        if (this.f724y) {
            performHapticFeedback(1, 3);
        }
        return dotL;
    }

    public final float d(int i10) {
        float paddingLeft = getPaddingLeft();
        float f3 = this.A;
        return (f3 / 2.0f) + (i10 * f3) + paddingLeft;
    }

    public final float e(int i10) {
        float paddingTop = getPaddingTop();
        float f3 = this.B;
        return (f3 / 2.0f) + (i10 * f3) + paddingTop;
    }

    public final int f(boolean z4) {
        if (!z4 || this.f723x || this.f725z) {
            return this.g;
        }
        int i10 = this.v;
        if (i10 == 2) {
            return this.f708h;
        }
        if (i10 == 0 || i10 == 1) {
            return this.f709i;
        }
        throw new IllegalStateException("Unknown view mode " + this.v);
    }

    public final void g() {
        setClickable(true);
        Paint paint = new Paint();
        this.f716p = paint;
        paint.setAntiAlias(true);
        this.f716p.setDither(true);
        this.f716p.setColor(this.g);
        this.f716p.setStyle(Paint.Style.STROKE);
        this.f716p.setStrokeJoin(Paint.Join.ROUND);
        this.f716p.setStrokeCap(Paint.Cap.ROUND);
        this.f716p.setStrokeWidth(this.f710j);
        Paint paint2 = new Paint();
        this.f715o = paint2;
        paint2.setAntiAlias(true);
        this.f715o.setDither(true);
        if (isInEditMode()) {
            return;
        }
        this.F = AnimationUtils.loadInterpolator(getContext(), 17563661);
        this.G = AnimationUtils.loadInterpolator(getContext(), 17563662);
    }

    public int getAspectRatio() {
        return this.f707f;
    }

    public int getCorrectStateColor() {
        return this.f709i;
    }

    public int getDotAnimationDuration() {
        return this.f713m;
    }

    public int getDotCount() {
        return H;
    }

    public int getDotNormalSize() {
        return this.f711k;
    }

    public int getDotSelectedSize() {
        return this.f712l;
    }

    public int getNormalStateColor() {
        return this.g;
    }

    public int getPathEndAnimationDuration() {
        return this.f714n;
    }

    public int getPathWidth() {
        return this.f710j;
    }

    public List<Dot> getPattern() {
        return (List) this.f718r.clone();
    }

    public int getPatternSize() {
        return this.f705b;
    }

    public int getPatternViewMode() {
        return this.v;
    }

    public int getWrongStateColor() {
        return this.f708h;
    }

    public final void h() {
        announceForAccessibility(getContext().getString(j.message_pattern_started));
        for (r1.a aVar : this.f717q) {
            if (aVar != null) {
                ((w4.a) aVar).f9224a.mBinding.tvSubTitle.setVisibility(4);
            }
        }
    }

    public final void i() {
        this.f718r.clear();
        b();
        this.v = 0;
        invalidate();
    }

    public final void j(float f3, float f7, long j3, Interpolator interpolator, f fVar, a aVar) {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(f3, f7);
        valueAnimatorOfFloat.addUpdateListener(new d(this, fVar));
        if (aVar != null) {
            valueAnimatorOfFloat.addListener(new c(1, aVar));
        }
        valueAnimatorOfFloat.setInterpolator(interpolator);
        valueAnimatorOfFloat.setDuration(j3);
        valueAnimatorOfFloat.start();
    }

    /* JADX WARN: Code duplicated, block: B:33:0x0110  */
    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        ArrayList arrayList = this.f718r;
        int size = arrayList.size();
        boolean[][] zArr = this.f719s;
        if (this.v == 1) {
            int iElapsedRealtime = ((int) (SystemClock.elapsedRealtime() - this.c)) % ((size + 1) * 700);
            int i10 = iElapsedRealtime / 700;
            b();
            for (int i11 = 0; i11 < i10; i11++) {
                Dot dot = (Dot) arrayList.get(i11);
                zArr[dot.f726a][dot.f727b] = true;
            }
            if (i10 > 0 && i10 < size) {
                float f3 = (iElapsedRealtime % 700) / 700.0f;
                Dot dot2 = (Dot) arrayList.get(i10 - 1);
                float fD = d(dot2.f727b);
                float fE = e(dot2.f726a);
                Dot dot3 = (Dot) arrayList.get(i10);
                float fD2 = (d(dot3.f727b) - fD) * f3;
                float fE2 = (e(dot3.f726a) - fE) * f3;
                this.f720t = fD + fD2;
                this.f721u = fE + fE2;
            }
            invalidate();
        }
        Path path = this.C;
        path.rewind();
        int i12 = 0;
        while (true) {
            float f7 = 1.0f;
            float f10 = 0.0f;
            if (i12 >= H) {
                break;
            }
            float fE3 = e(i12);
            int i13 = 0;
            while (i13 < H) {
                f fVar = this.f704a[i12][i13];
                float fD3 = d(i13);
                float f11 = fVar.f741a * f7;
                this.f715o.setColor(f(zArr[i12][i13]));
                this.f715o.setAlpha((int) 255.0f);
                canvas.drawCircle((int) fD3, ((int) fE3) + f10, f11 / 2.0f, this.f715o);
                i13++;
                f7 = 1.0f;
                f10 = 0.0f;
            }
            i12++;
        }
        if (this.f723x) {
            return;
        }
        this.f716p.setColor(f(true));
        int i14 = 0;
        float f12 = 0.0f;
        float f13 = 0.0f;
        boolean z4 = false;
        while (i14 < size) {
            Dot dot4 = (Dot) arrayList.get(i14);
            boolean[] zArr2 = zArr[dot4.f726a];
            int i15 = dot4.f727b;
            if (!zArr2[i15]) {
                break;
            }
            float fD4 = d(i15);
            int i16 = dot4.f726a;
            float fE4 = e(i16);
            if (i14 != 0) {
                f fVar2 = this.f704a[i16][i15];
                path.rewind();
                path.moveTo(f12, f13);
                float f14 = fVar2.f742b;
                if (f14 != Float.MIN_VALUE) {
                    float f15 = fVar2.c;
                    if (f15 != Float.MIN_VALUE) {
                        path.lineTo(f14, f15);
                    } else {
                        path.lineTo(fD4, fE4);
                    }
                } else {
                    path.lineTo(fD4, fE4);
                }
                canvas.drawPath(path, this.f716p);
            }
            i14++;
            z4 = true;
            f12 = fD4;
            f13 = fE4;
        }
        if ((this.f725z || this.v == 1) && z4) {
            path.rewind();
            path.moveTo(f12, f13);
            path.lineTo(this.f720t, this.f721u);
            Paint paint = this.f716p;
            float f16 = this.f720t - f12;
            float f17 = this.f721u - f13;
            paint.setAlpha((int) (Math.min(1.0f, Math.max(0.0f, ((((float) Math.sqrt((f17 * f17) + (f16 * f16))) / this.A) - 0.3f) * 4.0f)) * 255.0f));
            canvas.drawPath(path, this.f716p);
        }
    }

    @Override // android.view.View
    public final boolean onHoverEvent(MotionEvent motionEvent) {
        if (((AccessibilityManager) getContext().getSystemService("accessibility")).isTouchExplorationEnabled()) {
            int action = motionEvent.getAction();
            if (action == 7) {
                motionEvent.setAction(2);
            } else if (action == 9) {
                motionEvent.setAction(0);
            } else if (action == 10) {
                motionEvent.setAction(1);
            }
            onTouchEvent(motionEvent);
            motionEvent.setAction(action);
        }
        return super.onHoverEvent(motionEvent);
    }

    @Override // android.view.View
    public final void onMeasure(int i10, int i11) {
        super.onMeasure(i10, i11);
        if (this.f706e) {
            int suggestedMinimumWidth = getSuggestedMinimumWidth();
            int size = View.MeasureSpec.getSize(i10);
            int mode = View.MeasureSpec.getMode(i10);
            if (mode == Integer.MIN_VALUE) {
                suggestedMinimumWidth = Math.max(size, suggestedMinimumWidth);
            } else if (mode != 0) {
                suggestedMinimumWidth = size;
            }
            int suggestedMinimumHeight = getSuggestedMinimumHeight();
            int size2 = View.MeasureSpec.getSize(i11);
            int mode2 = View.MeasureSpec.getMode(i11);
            if (mode2 == Integer.MIN_VALUE) {
                suggestedMinimumHeight = Math.max(size2, suggestedMinimumHeight);
            } else if (mode2 != 0) {
                suggestedMinimumHeight = size2;
            }
            int i12 = this.f707f;
            if (i12 == 0) {
                suggestedMinimumWidth = Math.min(suggestedMinimumWidth, suggestedMinimumHeight);
                suggestedMinimumHeight = suggestedMinimumWidth;
            } else if (i12 == 1) {
                suggestedMinimumHeight = Math.min(suggestedMinimumWidth, suggestedMinimumHeight);
            } else {
                if (i12 != 2) {
                    throw new IllegalStateException("Unknown aspect ratio");
                }
                suggestedMinimumWidth = Math.min(suggestedMinimumWidth, suggestedMinimumHeight);
            }
            setMeasuredDimension(suggestedMinimumWidth, suggestedMinimumHeight);
        }
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        ArrayList<Dot> arrayList = new ArrayList();
        int i10 = 0;
        while (true) {
            String str = savedState.f728a;
            if (i10 >= str.length()) {
                break;
            }
            int numericValue = Character.getNumericValue(str.charAt(i10));
            arrayList.add(Dot.l(numericValue / getDotCount(), numericValue % getDotCount()));
            i10++;
        }
        this.f718r.clear();
        this.f718r.addAll(arrayList);
        b();
        for (Dot dot : arrayList) {
            this.f719s[dot.f726a][dot.f727b] = true;
        }
        setViewMode(0);
        this.v = savedState.f729b;
        this.f722w = savedState.c;
        this.f723x = savedState.d;
        this.f724y = savedState.f730e;
    }

    private static String patternToString(PatternLockView view, List<Dot> pattern) {
        if (pattern == null) {
            return "";
        }
        int patternSize = pattern.size();
        StringBuilder sb = new StringBuilder();
        int dotCount = view.getDotCount();
        for (int i = 0; i < patternSize; i++) {
            Dot dot = pattern.get(i);
            sb.append((dot.f726a * dotCount) + dot.f727b);
        }
        return sb.toString();
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        return new SavedState(super.onSaveInstanceState(), patternToString(this, this.f718r), this.v, this.f722w, this.f723x, this.f724y);
    }

    @Override // android.view.View
    public final void onSizeChanged(int i10, int i11, int i12, int i13) {
        this.A = ((i10 - getPaddingLeft()) - getPaddingRight()) / H;
        this.B = ((i11 - getPaddingTop()) - getPaddingBottom()) / H;
    }

    /* JADX WARN: Code duplicated, block: B:37:0x009d  */
    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z4;
        ArrayList<r1.a> arrayList = this.f717q;
        boolean z7 = true;
        int i10 = 0;
        if (this.f722w && isEnabled()) {
            int action = motionEvent.getAction();
            if (action == 0) {
                i();
                float x2 = motionEvent.getX();
                float y3 = motionEvent.getY();
                Dot dotC = c(x2, y3);
                if (dotC != null) {
                    this.f725z = true;
                    this.v = 0;
                    h();
                } else {
                    this.f725z = false;
                    announceForAccessibility(getContext().getString(j.message_pattern_cleared));
                    for (r1.a aVar : arrayList) {
                    }
                }
                if (dotC != null) {
                    float fD = d(dotC.f727b);
                    float fE = e(dotC.f726a);
                    float f3 = this.A / 2.0f;
                    float f7 = this.B / 2.0f;
                    invalidate((int) (fD - f3), (int) (fE - f7), (int) (fD + f3), (int) (fE + f7));
                }
                this.f720t = x2;
                this.f721u = y3;
                return true;
            }
            if (action == 1) {
                int i11 = 1;
                if (!this.f718r.isEmpty()) {
                    this.f725z = false;
                    for (int i12 = 0; i12 < H; i12++) {
                        for (int i13 = 0; i13 < H; i13++) {
                            f fVar = this.f704a[i12][i13];
                            ValueAnimator valueAnimator = fVar.d;
                            if (valueAnimator != null) {
                                valueAnimator.cancel();
                                fVar.f742b = Float.MIN_VALUE;
                                fVar.c = Float.MIN_VALUE;
                            }
                        }
                    }
                    announceForAccessibility(getContext().getString(j.message_pattern_detected));
                    ArrayList arrayList2 = this.f718r;
                    for (r1.a aVar2 : arrayList) {
                        if (aVar2 != null) {
                            int size = arrayList2.size();
                            LockActivity lockActivity = ((w4.a) aVar2).f9224a;
                            if (size < 4) {
                                lockActivity.showError(R.string.lock_tip);
                                lockActivity.mBinding.lockView.i();
                            } else {
                                PatternLockView patternLockView = lockActivity.mBinding.lockView;
                                String lowerCase = null;
                                try {
                                    MessageDigest messageDigest = MessageDigest.getInstance("MD5");
                                    messageDigest.update(patternToString(patternLockView, arrayList2).getBytes("UTF-8"));
                                    byte[] bArrDigest = messageDigest.digest();
                                    lowerCase = String.format((Locale) null, "%0" + (bArrDigest.length * 2) + "x", new BigInteger(i11, bArrDigest)).toLowerCase();
                                } catch (UnsupportedEncodingException | NoSuchAlgorithmException unused) {
                                }
                                if (lockActivity.mCurrentType == 1) {
                                    lockActivity.mCurrentType = 2;
                                    lockActivity.mTemp = lowerCase;
                                    lockActivity.mBinding.lockView.i();
                                    lockActivity.updateState();
                                } else if (lockActivity.mCurrentType != 2) {
                                    String strN = com.ledger.jz.core.state.d.n();
                                    if (strN == null || lowerCase.equals(strN)) {
                                        com.ledger.jz.core.state.l.C();
                                        lockActivity.finishActivity();
                                        if (strN == null) {
                                            Toaster.show(R.string.lock_no_vip);
                                        }
                                    } else {
                                        lockActivity.showError(R.string.lock_error);
                                        lockActivity.mBinding.lockView.i();
                                    }
                                } else if (lowerCase.equals(lockActivity.mTemp)) {
                                    com.ledger.jz.core.state.l.C();
                                    com.ledger.jz.core.state.d.E = lowerCase;
                                    com.ledger.jz.core.state.d.A(lowerCase, "lock");
                                    lockActivity.showCreateSuccess();
                                } else {
                                    lockActivity.showError(R.string.lock_create_error);
                                    lockActivity.mBinding.lockView.i();
                                }
                            }
                        }
                        i11 = 1;
                    }
                    invalidate();
                }
                return true;
            }
            if (action == 2) {
                float f10 = this.f710j;
                int historySize = motionEvent.getHistorySize();
                Rect rect = this.E;
                rect.setEmpty();
                boolean z10 = false;
                while (i10 < historySize + 1) {
                    float historicalX = i10 < historySize ? motionEvent.getHistoricalX(i10) : motionEvent.getX();
                    float historicalY = i10 < historySize ? motionEvent.getHistoricalY(i10) : motionEvent.getY();
                    Dot dotC2 = c(historicalX, historicalY);
                    int size2 = this.f718r.size();
                    if (dotC2 != null && size2 == 1) {
                        this.f725z = z7;
                        h();
                    }
                    float fAbs = Math.abs(historicalX - this.f720t);
                    float fAbs2 = Math.abs(historicalY - this.f721u);
                    if (fAbs <= 0.0f) {
                        z4 = z10;
                        if (fAbs2 > 0.0f) {
                            z4 = z7;
                        }
                    } else {
                        z4 = z7;
                    }
                    if (this.f725z && size2 > 0) {
                        Dot dot = (Dot) this.f718r.get(size2 - 1);
                        float fD2 = d(dot.f727b);
                        float fE2 = e(dot.f726a);
                        float fMin = Math.min(fD2, historicalX) - f10;
                        float fMax = Math.max(fD2, historicalX) + f10;
                        float fMin2 = Math.min(fE2, historicalY) - f10;
                        float fMax2 = Math.max(fE2, historicalY) + f10;
                        if (dotC2 != null) {
                            float f11 = this.A * 0.5f;
                            float f12 = this.B * 0.5f;
                            float fD3 = d(dotC2.f727b);
                            float fE3 = e(dotC2.f726a);
                            fMin = Math.min(fD3 - f11, fMin);
                            fMax = Math.max(fD3 + f11, fMax);
                            fMin2 = Math.min(fE3 - f12, fMin2);
                            fMax2 = Math.max(fE3 + f12, fMax2);
                        }
                        rect.union(Math.round(fMin), Math.round(fMin2), Math.round(fMax), Math.round(fMax2));
                    }
                    i10++;
                    z10 = z4;
                }
                boolean z11 = z7;
                this.f720t = motionEvent.getX();
                this.f721u = motionEvent.getY();
                if (!z10) {
                    return z11;
                }
                Rect rect2 = this.D;
                rect2.union(rect);
                invalidate(rect2);
                rect2.set(rect);
                return z11;
            }
            if (action == 3) {
                this.f725z = false;
                i();
                announceForAccessibility(getContext().getString(j.message_pattern_cleared));
                for (r1.a aVar3 : arrayList) {
                }
                return true;
            }
        }
        return false;
    }

    public void setAspectRatio(int i10) {
        this.f707f = i10;
        requestLayout();
    }

    public void setAspectRatioEnabled(boolean z4) {
        this.f706e = z4;
        requestLayout();
    }

    public void setCorrectStateColor(@ColorInt int i10) {
        this.f709i = i10;
    }

    public void setDotAnimationDuration(int i10) {
        this.f713m = i10;
        invalidate();
    }

    public void setDotCount(int i10) {
        H = i10;
        this.f705b = i10 * i10;
        this.f718r = new ArrayList(this.f705b);
        int i11 = H;
        this.f719s = (boolean[][]) Array.newInstance((Class<?>) Boolean.TYPE, i11, i11);
        int i12 = H;
        this.f704a = (f[][]) Array.newInstance((Class<?>) f.class, i12, i12);
        for (int i13 = 0; i13 < H; i13++) {
            for (int i14 = 0; i14 < H; i14++) {
                f[][] fVarArr = this.f704a;
                fVarArr[i13][i14] = new f();
                fVarArr[i13][i14].f741a = this.f711k;
            }
        }
        requestLayout();
        invalidate();
    }

    public void setDotNormalSize(@Dimension int i10) {
        this.f711k = i10;
        for (int i11 = 0; i11 < H; i11++) {
            for (int i12 = 0; i12 < H; i12++) {
                f[][] fVarArr = this.f704a;
                fVarArr[i11][i12] = new f();
                fVarArr[i11][i12].f741a = this.f711k;
            }
        }
        invalidate();
    }

    public void setDotSelectedSize(@Dimension int i10) {
        this.f712l = i10;
    }

    public void setEnableHapticFeedback(boolean z4) {
        this.f724y = z4;
    }

    public void setInStealthMode(boolean z4) {
        this.f723x = z4;
    }

    public void setInputEnabled(boolean z4) {
        this.f722w = z4;
    }

    public void setNormalStateColor(@ColorInt int i10) {
        this.g = i10;
    }

    public void setPathEndAnimationDuration(int i10) {
        this.f714n = i10;
    }

    public void setPathWidth(@Dimension int i10) {
        this.f710j = i10;
        g();
        invalidate();
    }

    public void setTactileFeedbackEnabled(boolean z4) {
        this.f724y = z4;
    }

    public void setViewMode(int i10) {
        this.v = i10;
        if (i10 == 1) {
            if (this.f718r.size() == 0) {
                throw new IllegalStateException("you must have a pattern to animate if you want to set the display mode to animate");
            }
            this.c = SystemClock.elapsedRealtime();
            Dot dot = (Dot) this.f718r.get(0);
            this.f720t = d(dot.f727b);
            this.f721u = e(dot.f726a);
            b();
        }
        invalidate();
    }

    public void setWrongStateColor(@ColorInt int i10) {
        this.f708h = i10;
    }
}
