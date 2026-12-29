package com.rd;

import android.animation.Animator;
import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.TypedArray;
import android.database.DataSetObserver;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RectF;
import android.os.Handler;
import android.os.Looper;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Pair;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.text.TextUtilsCompat;
import androidx.vectordrawable.graphics.drawable.PathInterpolatorCompat;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;
import com.cxincx.jz.setting.recycle.j;
import com.cxincx.jz.R;
import com.rd.animation.type.AnimationType;
import com.rd.draw.data.Orientation;
import com.rd.draw.data.PositionSavedState;
import com.rd.draw.data.RtlMode;
import k7.a;
import k7.b;
import o7.e;
import o7.f;
import o7.g;
import o7.h;
import t7.c;

/* JADX INFO: loaded from: classes4.dex */
public class PageIndicatorView extends View implements ViewPager.OnPageChangeListener, a, ViewPager.OnAdapterChangeListener, View.OnTouchListener {
    private static final Handler HANDLER = new Handler(Looper.getMainLooper());
    private Runnable idleRunnable;
    private boolean isInteractionEnabled;
    private b manager;
    private DataSetObserver setObserver;
    private ViewPager viewPager;

    public PageIndicatorView(Context context) {
        super(context);
        this.idleRunnable = new j(25, this);
        init(null);
    }

    public PageIndicatorView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.idleRunnable = new j(25, this);
        init(attributeSet);
    }

    public PageIndicatorView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.idleRunnable = new j(25, this);
        init(attributeSet);
    }

    @TargetApi(21)
    public PageIndicatorView(Context context, AttributeSet attributeSet, int i10, int i11) {
        super(context, attributeSet, i10, i11);
        this.idleRunnable = new j(25, this);
        init(attributeSet);
    }

    private int adjustPosition(int i10) {
        int i11 = this.manager.f7192a.v().f8926q - 1;
        if (i10 < 0) {
            return 0;
        }
        return i10 > i11 ? i11 : i10;
    }

    private void displayWithAnimation() {
        animate().cancel();
        animate().alpha(1.0f).setDuration(250L);
    }

    @Nullable
    private ViewPager findViewPager(@NonNull ViewGroup viewGroup, int i10) {
        View viewFindViewById;
        if (viewGroup.getChildCount() > 0 && (viewFindViewById = viewGroup.findViewById(i10)) != null && (viewFindViewById instanceof ViewPager)) {
            return (ViewPager) viewFindViewById;
        }
        return null;
    }

    private void findViewPager(@Nullable ViewParent viewParent) {
        if (viewParent == null || !(viewParent instanceof ViewGroup) || ((ViewGroup) viewParent).getChildCount() <= 0) {
            return;
        }
        ViewPager viewPagerFindViewPager = findViewPager((ViewGroup) viewParent, this.manager.f7192a.v().f8930u);
        if (viewPagerFindViewPager != null) {
            setViewPager(viewPagerFindViewPager);
        } else {
            findViewPager(viewParent.getParent());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void hideWithAnimation() {
        animate().cancel();
        animate().alpha(0.0f).setDuration(250L);
    }

    private void init(@Nullable AttributeSet attributeSet) {
        setupId();
        initIndicatorManager(attributeSet);
        if (this.manager.f7192a.v().f8923n) {
            startIdleRunnable();
        }
    }

    /* JADX WARN: Code duplicated, block: B:47:0x01eb A[PHI: r7
  0x01eb: PHI (r7v21 float) = (r7v17 float), (r7v18 float) binds: [B:46:0x01e9, B:49:0x01f1] A[DONT_GENERATE, DONT_INLINE]] */
    private void initIndicatorManager(@Nullable AttributeSet attributeSet) {
        int i10;
        b bVar = new b();
        bVar.c = this;
        c4.b bVar2 = new c4.b(22, false);
        r7.a aVar = new r7.a();
        bVar2.f333b = aVar;
        c4.b bVar3 = new c4.b(23, false);
        bVar3.d = aVar;
        s7.a aVar2 = new s7.a();
        Paint paint = new Paint();
        paint.setStyle(Paint.Style.FILL);
        paint.setAntiAlias(true);
        t7.a aVar3 = new t7.a(paint, aVar);
        Paint paint2 = new Paint();
        aVar3.c = paint2;
        Paint.Style style = Paint.Style.STROKE;
        paint2.setStyle(style);
        paint2.setAntiAlias(true);
        paint2.setStrokeWidth(aVar.g);
        aVar2.f8978a = aVar3;
        aVar2.f8979b = new t7.b(paint, aVar);
        aVar2.c = new t7.b(paint, aVar);
        aVar2.d = new t7.a(paint, aVar);
        aVar2.f8980e = new t7.b(paint, aVar);
        t7.a aVar4 = new t7.a(paint, aVar);
        Paint paint3 = new Paint();
        aVar4.c = paint3;
        paint3.setStyle(style);
        paint3.setAntiAlias(true);
        aVar2.f8981f = aVar4;
        aVar2.g = new c(paint, aVar);
        aVar2.f8982h = new t7.b(paint, aVar);
        aVar2.f8983i = new t7.b(paint, aVar);
        aVar2.f8984j = new t7.b(paint, aVar);
        bVar3.c = aVar2;
        bVar2.c = bVar3;
        bVar2.d = new Object();
        r7.a aVar5 = (r7.a) bVar2.f333b;
        bVar.f7192a = bVar2;
        r7.a aVarV = bVar2.v();
        l5.a aVar6 = new l5.a(1, false);
        m7.b bVar4 = new m7.b();
        m7.c cVar = new m7.c();
        cVar.f7668j = bVar;
        bVar4.f7658a = cVar;
        bVar4.f7659b = bVar;
        bVar4.d = aVarV;
        aVar6.f7596b = bVar4;
        bVar.f7193b = aVar6;
        this.manager = bVar;
        int[] pivAttrs = new int[]{
            R.attr.piv_animationDuration,
            R.attr.piv_animationType,
            R.attr.piv_autoVisibility,
            R.attr.piv_count,
            R.attr.piv_dynamicCount,
            R.attr.piv_fadeOnIdle,
            R.attr.piv_idleDuration,
            R.attr.piv_interactiveAnimation,
            R.attr.piv_orientation,
            R.attr.piv_padding,
            R.attr.piv_radius,
            R.attr.piv_rtl_mode,
            R.attr.piv_scaleFactor,
            R.attr.piv_select,
            R.attr.piv_selectedColor,
            R.attr.piv_strokeWidth,
            R.attr.piv_unselectedColor,
            R.attr.piv_viewPager
        };
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, pivAttrs, 0, 0);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(17, -1);
        boolean z4 = typedArrayObtainStyledAttributes.getBoolean(2, true);
        boolean z7 = typedArrayObtainStyledAttributes.getBoolean(4, false);
        int i11 = typedArrayObtainStyledAttributes.getInt(3, -1);
        if (i11 == -1) {
            i11 = 3;
        }
        int i12 = typedArrayObtainStyledAttributes.getInt(13, 0);
        if (i12 < 0) {
            i12 = 0;
        } else if (i11 > 0 && i12 > (i10 = i11 - 1)) {
            i12 = i10;
        }
        aVar5.f8930u = resourceId;
        aVar5.f8921l = z4;
        aVar5.f8922m = z7;
        aVar5.f8926q = i11;
        aVar5.f8927r = i12;
        aVar5.f8928s = i12;
        aVar5.f8929t = i12;
        int color = typedArrayObtainStyledAttributes.getColor(16, Color.parseColor("#33ffffff"));
        int color2 = typedArrayObtainStyledAttributes.getColor(14, Color.parseColor("#ffffff"));
        aVar5.f8918i = color;
        aVar5.f8919j = color2;
        boolean z10 = typedArrayObtainStyledAttributes.getBoolean(7, false);
        long j3 = typedArrayObtainStyledAttributes.getInt(0, 350);
        if (j3 < 0) {
            j3 = 0;
        }
        int i13 = 1;
        AnimationType animationType = AnimationType.NONE;
        switch (typedArrayObtainStyledAttributes.getInt(i13, animationType.ordinal())) {
            case 1:
                animationType = AnimationType.COLOR;
                break;
            case 2:
                animationType = AnimationType.SCALE;
                break;
            case 3:
                animationType = AnimationType.WORM;
                break;
            case 4:
                animationType = AnimationType.SLIDE;
                break;
            case 5:
                animationType = AnimationType.FILL;
                break;
            case 6:
                animationType = AnimationType.THIN_WORM;
                break;
            case 7:
                animationType = AnimationType.DROP;
                break;
            case 8:
                animationType = AnimationType.SWAP;
                break;
            case 9:
                animationType = AnimationType.SCALE_DOWN;
                break;
        }
        int i14 = 11;
        RtlMode rtlMode = RtlMode.Off;
        int i15 = typedArrayObtainStyledAttributes.getInt(i14, rtlMode.ordinal());
        if (i15 == 0) {
            rtlMode = RtlMode.On;
        } else if (i15 != 1) {
            rtlMode = i15 != 2 ? RtlMode.Auto : RtlMode.Auto;
        }
        boolean z11 = typedArrayObtainStyledAttributes.getBoolean(5, false);
        long j4 = typedArrayObtainStyledAttributes.getInt(6, PathInterpolatorCompat.MAX_NUM_POINTS);
        aVar5.f8925p = j3;
        aVar5.f8920k = z10;
        aVar5.f8931w = animationType;
        aVar5.f8932x = rtlMode;
        aVar5.f8923n = z11;
        aVar5.f8924o = j4;
        int i16 = 8;
        Orientation orientation = Orientation.HORIZONTAL;
        if (typedArrayObtainStyledAttributes.getInt(i16, orientation.ordinal()) != 0) {
            orientation = Orientation.VERTICAL;
        }
        int dimension = (int) typedArrayObtainStyledAttributes.getDimension(10, t0.c.i(6));
        if (dimension < 0) {
            dimension = 0;
        }
        int dimension2 = (int) typedArrayObtainStyledAttributes.getDimension(9, t0.c.i(8));
        if (dimension2 < 0) {
            dimension2 = 0;
        }
        float f3 = typedArrayObtainStyledAttributes.getFloat(12, 0.7f);
        float f7 = 0.3f;
        if (f3 < 0.3f) {
            f3 = f7;
        } else {
            f7 = 1.0f;
            if (f3 > 1.0f) {
                f3 = f7;
            }
        }
        int dimension3 = (int) typedArrayObtainStyledAttributes.getDimension(15, t0.c.i(1));
        if (dimension3 > dimension) {
            dimension3 = dimension;
        }
        int i17 = aVar5.a() == AnimationType.FILL ? dimension3 : 0;
        aVar5.f8913a = dimension;
        aVar5.v = orientation;
        aVar5.f8914b = dimension2;
        aVar5.f8917h = f3;
        aVar5.g = i17;
        typedArrayObtainStyledAttributes.recycle();
        r7.a aVarV2 = this.manager.f7192a.v();
        aVarV2.c = getPaddingLeft();
        aVarV2.d = getPaddingTop();
        aVarV2.f8915e = getPaddingRight();
        aVarV2.f8916f = getPaddingBottom();
        this.isInteractionEnabled = aVarV2.f8920k;
    }

    private boolean isRtl() {
        int[] iArr = k7.c.f7194a;
        r7.a aVarV = this.manager.f7192a.v();
        if (aVarV.f8932x == null) {
            aVarV.f8932x = RtlMode.Off;
        }
        int i10 = iArr[aVarV.f8932x.ordinal()];
        if (i10 != 1) {
            return i10 == 3 && TextUtilsCompat.getLayoutDirectionFromLocale(getContext().getResources().getConfiguration().locale) == 1;
        }
        return true;
    }

    private boolean isViewMeasured() {
        return (getMeasuredHeight() == 0 && getMeasuredWidth() == 0) ? false : true;
    }

    private void onPageScroll(int i10, float f3) {
        r7.a aVarV = this.manager.f7192a.v();
        AnimationType animationTypeA = aVarV.a();
        boolean z4 = aVarV.f8920k;
        if (isViewMeasured() && z4 && animationTypeA != AnimationType.NONE) {
            boolean zIsRtl = isRtl();
            int i11 = aVarV.f8926q;
            int i12 = aVarV.f8927r;
            if (zIsRtl) {
                i10 = (i11 - 1) - i10;
            }
            boolean z7 = true;
            if (i10 < 0) {
                i10 = 0;
            } else {
                int i13 = i11 - 1;
                if (i10 > i13) {
                    i10 = i13;
                }
            }
            boolean z10 = i10 > i12;
            if (!zIsRtl ? i10 + 1 >= i12 : i10 - 1 >= i12) {
                z7 = false;
            }
            if (z10 || z7) {
                aVarV.f8927r = i10;
                i12 = i10;
            }
            float f7 = 1.0f;
            if (i12 != i10 || f3 == 0.0f) {
                f3 = 1.0f - f3;
            } else {
                i10 = zIsRtl ? i10 - 1 : i10 + 1;
            }
            if (f3 <= 1.0f) {
                f7 = f3 < 0.0f ? 0.0f : f3;
            }
            Pair pair = new Pair(Integer.valueOf(i10), Float.valueOf(f7));
            setProgress(((Integer) pair.first).intValue(), ((Float) pair.second).floatValue());
        }
    }

    private void onPageSelect(int i10) {
        r7.a aVarV = this.manager.f7192a.v();
        boolean zIsViewMeasured = isViewMeasured();
        int i11 = aVarV.f8926q;
        if (zIsViewMeasured) {
            if (isRtl()) {
                i10 = (i11 - 1) - i10;
            }
            setSelection(i10);
        }
    }

    private void registerSetObserver() {
        ViewPager viewPager;
        if (this.setObserver != null || (viewPager = this.viewPager) == null || viewPager.getAdapter() == null) {
            return;
        }
        this.setObserver = new DataSetObserver() {
            @Override
            public void onChanged() {
                updateState();
            }
        };
        try {
            this.viewPager.getAdapter().registerDataSetObserver(this.setObserver);
        } catch (IllegalStateException e2) {
            e2.printStackTrace();
        }
    }

    private void setupId() {
        if (getId() == -1) {
            setId(View.generateViewId());
        }
    }

    private void startIdleRunnable() {
        Handler handler = HANDLER;
        handler.removeCallbacks(this.idleRunnable);
        handler.postDelayed(this.idleRunnable, this.manager.f7192a.v().f8924o);
    }

    private void stopIdleRunnable() {
        HANDLER.removeCallbacks(this.idleRunnable);
        displayWithAnimation();
    }

    private void unRegisterSetObserver() {
        ViewPager viewPager;
        if (this.setObserver == null || (viewPager = this.viewPager) == null || viewPager.getAdapter() == null) {
            return;
        }
        try {
            this.viewPager.getAdapter().unregisterDataSetObserver(this.setObserver);
            this.setObserver = null;
        } catch (IllegalStateException e2) {
            e2.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateState() {
        com.rd.animation.type.a aVar;
        Animator animator;
        ViewPager viewPager = this.viewPager;
        if (viewPager == null || viewPager.getAdapter() == null) {
            return;
        }
        int count = this.viewPager.getAdapter().getCount();
        int currentItem = isRtl() ? (count - 1) - this.viewPager.getCurrentItem() : this.viewPager.getCurrentItem();
        this.manager.f7192a.v().f8927r = currentItem;
        this.manager.f7192a.v().f8928s = currentItem;
        this.manager.f7192a.v().f8929t = currentItem;
        this.manager.f7192a.v().f8926q = count;
        m7.b bVar = (m7.b) this.manager.f7193b.f7596b;
        if (bVar != null && (aVar = bVar.c) != null && (animator = aVar.c) != null && animator.isStarted()) {
            aVar.c.end();
        }
        updateVisibility();
        requestLayout();
    }

    private void updateVisibility() {
        if (this.manager.f7192a.v().f8921l) {
            int i10 = this.manager.f7192a.v().f8926q;
            int visibility = getVisibility();
            if (visibility != 0 && i10 > 1) {
                setVisibility(0);
            } else {
                if (visibility == 4 || i10 > 1) {
                    return;
                }
                setVisibility(4);
            }
        }
    }

    public void clearSelection() {
        Animator animator;
        r7.a aVarV = this.manager.f7192a.v();
        aVarV.f8920k = false;
        aVarV.f8929t = -1;
        aVarV.f8928s = -1;
        aVarV.f8927r = -1;
        m7.b bVar = (m7.b) this.manager.f7193b.f7596b;
        if (bVar != null) {
            com.rd.animation.type.a aVar = bVar.c;
            if (aVar != null && (animator = aVar.c) != null && animator.isStarted()) {
                aVar.c.end();
            }
            bVar.f7661f = false;
            bVar.f7660e = 0.0f;
            bVar.a();
        }
    }

    public long getAnimationDuration() {
        return this.manager.f7192a.v().f8925p;
    }

    public int getCount() {
        return this.manager.f7192a.v().f8926q;
    }

    public int getPadding() {
        return this.manager.f7192a.v().f8914b;
    }

    public int getRadius() {
        return this.manager.f7192a.v().f8913a;
    }

    public float getScaleFactor() {
        return this.manager.f7192a.v().f8917h;
    }

    public int getSelectedColor() {
        return this.manager.f7192a.v().f8919j;
    }

    public int getSelection() {
        return this.manager.f7192a.v().f8927r;
    }

    public int getStrokeWidth() {
        return this.manager.f7192a.v().g;
    }

    public int getUnselectedColor() {
        return this.manager.f7192a.v().f8918i;
    }
    public void onAdapterChanged(@NonNull ViewPager viewPager, @Nullable PagerAdapter pagerAdapter, @Nullable PagerAdapter pagerAdapter2) {
        DataSetObserver dataSetObserver;
        if (this.manager.f7192a.v().f8922m) {
            if (pagerAdapter != null && (dataSetObserver = this.setObserver) != null) {
                pagerAdapter.unregisterDataSetObserver(dataSetObserver);
                this.setObserver = null;
            }
            registerSetObserver();
        }
        updateState();
    }
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        findViewPager(getParent());
    }
    public void onDetachedFromWindow() {
        unRegisterSetObserver();
        super.onDetachedFromWindow();
    }

    /* JADX WARN: Code duplicated, block: B:58:0x0119 A[PHI: r12
  0x0119: PHI (r12v11 int) = (r12v7 int), (r12v8 int), (r12v7 int) binds: [B:62:0x0122, B:66:0x012a, B:57:0x0117] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:69:0x0139  */
    /* JADX WARN: Code duplicated, block: B:70:0x0141  */
    public void onDraw(Canvas canvas) {
        int i10;
        int i11;
        r7.a aVar;
        int i12;
        int i13;
        int i14;
        Paint paint;
        c4.b bVar = (c4.b) this.manager.f7192a.c;
        r7.a aVar2 = (r7.a) bVar.d;
        int i15 = aVar2.f8926q;
        int i16 = 0;
        while (i16 < i15) {
            Orientation orientationB = aVar2.b();
            Orientation orientation = Orientation.HORIZONTAL;
            if (orientationB == orientation) {
                i10 = t0.b.i(aVar2, i16);
            } else {
                i10 = aVar2.f8913a;
                if (aVar2.a() == AnimationType.DROP) {
                    i10 *= 3;
                }
            }
            int i17 = i10 + aVar2.c;
            if (aVar2.b() == orientation) {
                i11 = aVar2.f8913a;
                if (aVar2.a() == AnimationType.DROP) {
                    i11 *= 3;
                }
            } else {
                i11 = t0.b.i(aVar2, i16);
            }
            int i18 = i11 + aVar2.d;
            boolean z4 = aVar2.f8920k;
            int i19 = aVar2.f8927r;
            boolean z7 = (z4 && (i16 == i19 || i16 == aVar2.f8928s)) | (!z4 && (i16 == i19 || i16 == aVar2.f8929t));
            s7.a aVar3 = (s7.a) bVar.c;
            aVar3.f8985k = i16;
            aVar3.f8986l = i17;
            aVar3.f8987m = i18;
            if (((n7.a) bVar.f333b) == null || !z7) {
                aVar = aVar2;
                i12 = i15;
                i13 = i16;
                aVar3.a(canvas, z7);
            } else {
                switch (aVar2.a().ordinal() + 1) {
                    case 1:
                        aVar = aVar2;
                        i12 = i15;
                        i13 = i16;
                        aVar3.a(canvas, true);
                        continue;
                    case 2:
                        aVar = aVar2;
                        i12 = i15;
                        i13 = i16;
                        n7.a aVar4 = (n7.a) bVar.f333b;
                        t7.b bVar2 = aVar3.f8979b;
                        if (bVar2 == null) {
                            continue;
                        } else {
                            int i20 = aVar3.f8985k;
                            int i21 = aVar3.f8986l;
                            int i22 = aVar3.f8987m;
                            if (aVar4 instanceof o7.a) {
                                o7.a aVar5 = (o7.a) aVar4;
                                r7.a aVar6 = (r7.a) bVar2.f17b;
                                float f3 = aVar6.f8913a;
                                int i23 = aVar6.f8919j;
                                int i24 = aVar6.f8927r;
                                int i25 = aVar6.f8928s;
                                int i26 = aVar6.f8929t;
                                if (aVar6.f8920k) {
                                    if (i20 == i25) {
                                        i23 = aVar5.f7907a;
                                    } else if (i20 == i24) {
                                        i23 = aVar5.f7908b;
                                    }
                                } else if (i20 == i24) {
                                    i23 = aVar5.f7907a;
                                } else if (i20 == i26) {
                                    i23 = aVar5.f7908b;
                                }
                                Paint paint2 = (Paint) bVar2.f16a;
                                paint2.setColor(i23);
                                canvas.drawCircle(i21, i22, f3, paint2);
                            }
                        }
                        break;
                    case 3:
                        aVar = aVar2;
                        i12 = i15;
                        i13 = i16;
                        n7.a aVar7 = (n7.a) bVar.f333b;
                        t7.b bVar3 = aVar3.c;
                        if (bVar3 == null) {
                            continue;
                        } else {
                            int i27 = aVar3.f8985k;
                            int i28 = aVar3.f8986l;
                            int i29 = aVar3.f8987m;
                            if (aVar7 instanceof o7.d) {
                                o7.d dVar = (o7.d) aVar7;
                                r7.a aVar8 = (r7.a) bVar3.f17b;
                                float f7 = aVar8.f8913a;
                                int i30 = aVar8.f8919j;
                                int i31 = aVar8.f8927r;
                                int i32 = aVar8.f8928s;
                                int i33 = aVar8.f8929t;
                                if (aVar8.f8920k) {
                                    if (i27 == i32) {
                                        f7 = dVar.c;
                                        i30 = dVar.f7907a;
                                    } else if (i27 == i31) {
                                        f7 = dVar.d;
                                        i30 = dVar.f7908b;
                                    }
                                } else if (i27 == i31) {
                                    f7 = dVar.c;
                                    i30 = dVar.f7907a;
                                } else if (i27 == i33) {
                                    f7 = dVar.d;
                                    i30 = dVar.f7908b;
                                }
                                Paint paint3 = (Paint) bVar3.f16a;
                                paint3.setColor(i30);
                                canvas.drawCircle(i28, i29, f7, paint3);
                            }
                        }
                        break;
                    case 4:
                        aVar = aVar2;
                        i12 = i15;
                        i13 = i16;
                        n7.a aVar9 = (n7.a) bVar.f333b;
                        t7.a aVar10 = aVar3.d;
                        if (aVar10 == null) {
                            continue;
                        } else {
                            int i34 = aVar3.f8986l;
                            int i35 = aVar3.f8987m;
                            if (aVar9 instanceof h) {
                                h hVar = (h) aVar9;
                                int i36 = hVar.f7916a;
                                int i37 = hVar.f7917b;
                                r7.a aVar11 = (r7.a) aVar10.f17b;
                                int i38 = aVar11.f8913a;
                                int i39 = aVar11.f8918i;
                                int i40 = aVar11.f8919j;
                                Orientation orientationB2 = aVar11.b();
                                RectF rectF = (RectF) aVar10.c;
                                if (orientationB2 == orientation) {
                                    rectF.left = i36;
                                    rectF.right = i37;
                                    rectF.top = i35 - i38;
                                    rectF.bottom = i35 + i38;
                                } else {
                                    rectF.left = i34 - i38;
                                    rectF.right = i34 + i38;
                                    rectF.top = i36;
                                    rectF.bottom = i37;
                                }
                                Paint paint4 = (Paint) aVar10.f16a;
                                paint4.setColor(i39);
                                float f10 = i34;
                                float f11 = i35;
                                float f12 = i38;
                                canvas.drawCircle(f10, f11, f12, paint4);
                                paint4.setColor(i40);
                                canvas.drawRoundRect(rectF, f12, f12, paint4);
                            }
                        }
                        break;
                    case 5:
                        aVar = aVar2;
                        i12 = i15;
                        i13 = i16;
                        n7.a aVar12 = (n7.a) bVar.f333b;
                        t7.b bVar4 = aVar3.f8980e;
                        if (bVar4 == null) {
                            continue;
                        } else {
                            int i41 = aVar3.f8986l;
                            int i42 = aVar3.f8987m;
                            if (aVar12 instanceof e) {
                                int i43 = ((e) aVar12).f7913a;
                                r7.a aVar13 = (r7.a) bVar4.f17b;
                                int i44 = aVar13.f8918i;
                                int i45 = aVar13.f8919j;
                                int i46 = aVar13.f8913a;
                                Paint paint5 = (Paint) bVar4.f16a;
                                paint5.setColor(i44);
                                float f13 = i41;
                                float f14 = i42;
                                float f15 = i46;
                                canvas.drawCircle(f13, f14, f15, paint5);
                                paint5.setColor(i45);
                                if (aVar13.b() != orientation) {
                                    canvas.drawCircle(f13, i43, f15, paint5);
                                } else {
                                    canvas.drawCircle(i43, f14, f15, paint5);
                                }
                            }
                        }
                        break;
                    case 6:
                        aVar = aVar2;
                        i12 = i15;
                        i13 = i16;
                        n7.a aVar14 = (n7.a) bVar.f333b;
                        t7.a aVar15 = aVar3.f8981f;
                        if (aVar15 == null) {
                            continue;
                        } else {
                            int i47 = aVar3.f8985k;
                            int i48 = aVar3.f8986l;
                            int i49 = aVar3.f8987m;
                            if (aVar14 instanceof o7.c) {
                                o7.c cVar = (o7.c) aVar14;
                                r7.a aVar16 = (r7.a) aVar15.f17b;
                                int i50 = aVar16.f8918i;
                                float f16 = aVar16.f8913a;
                                int i51 = aVar16.g;
                                int i52 = aVar16.f8927r;
                                int i53 = aVar16.f8928s;
                                int i54 = aVar16.f8929t;
                                if (aVar16.f8920k) {
                                    if (i47 == i53) {
                                        i50 = cVar.f7907a;
                                        f16 = cVar.c;
                                        i51 = cVar.f7911e;
                                    } else if (i47 == i52) {
                                        i50 = cVar.f7908b;
                                        f16 = cVar.d;
                                        i51 = cVar.f7912f;
                                    }
                                } else if (i47 == i52) {
                                    i50 = cVar.f7907a;
                                    f16 = cVar.c;
                                    i51 = cVar.f7911e;
                                } else if (i47 == i54) {
                                    i50 = cVar.f7908b;
                                    f16 = cVar.d;
                                    i51 = cVar.f7912f;
                                }
                                Paint paint6 = (Paint) aVar15.c;
                                paint6.setColor(i50);
                                paint6.setStrokeWidth(aVar16.g);
                                float f17 = i48;
                                float f18 = i49;
                                canvas.drawCircle(f17, f18, aVar16.f8913a, paint6);
                                paint6.setStrokeWidth(i51);
                                canvas.drawCircle(f17, f18, f16, paint6);
                            }
                        }
                        break;
                    case 7:
                        aVar = aVar2;
                        i12 = i15;
                        i13 = i16;
                        n7.a aVar17 = (n7.a) bVar.f333b;
                        c cVar2 = aVar3.g;
                        if (cVar2 == null) {
                            continue;
                        } else {
                            int i55 = aVar3.f8986l;
                            int i56 = aVar3.f8987m;
                            if (aVar17 instanceof g) {
                                g gVar = (g) aVar17;
                                int i57 = gVar.f7916a;
                                int i58 = gVar.f7917b;
                                int i59 = gVar.c / 2;
                                r7.a aVar18 = (r7.a) cVar2.f17b;
                                int i60 = aVar18.f8913a;
                                int i61 = aVar18.f8918i;
                                int i62 = aVar18.f8919j;
                                Orientation orientationB3 = aVar18.b();
                                RectF rectF2 = (RectF) cVar2.c;
                                if (orientationB3 == orientation) {
                                    rectF2.left = i57;
                                    rectF2.right = i58;
                                    rectF2.top = i56 - i59;
                                    rectF2.bottom = i59 + i56;
                                } else {
                                    rectF2.left = i55 - i59;
                                    rectF2.right = i59 + i55;
                                    rectF2.top = i57;
                                    rectF2.bottom = i58;
                                }
                                Paint paint7 = (Paint) cVar2.f16a;
                                paint7.setColor(i61);
                                float f19 = i55;
                                float f20 = i56;
                                float f21 = i60;
                                canvas.drawCircle(f19, f20, f21, paint7);
                                paint7.setColor(i62);
                                canvas.drawRoundRect(rectF2, f21, f21, paint7);
                            }
                        }
                        break;
                    case 8:
                        aVar = aVar2;
                        i12 = i15;
                        i13 = i16;
                        n7.a aVar19 = (n7.a) bVar.f333b;
                        t7.b bVar5 = aVar3.f8982h;
                        if (bVar5 == null) {
                            continue;
                        } else {
                            int i63 = aVar3.f8986l;
                            int i64 = aVar3.f8987m;
                            if (aVar19 instanceof o7.b) {
                                o7.b bVar6 = (o7.b) aVar19;
                                r7.a aVar20 = (r7.a) bVar5.f17b;
                                int i65 = aVar20.f8918i;
                                int i66 = aVar20.f8919j;
                                float f22 = aVar20.f8913a;
                                Paint paint8 = (Paint) bVar5.f16a;
                                paint8.setColor(i65);
                                canvas.drawCircle(i63, i64, f22, paint8);
                                paint8.setColor(i66);
                                if (aVar20.b() != orientation) {
                                    canvas.drawCircle(bVar6.f7910b, bVar6.f7909a, bVar6.c, paint8);
                                } else {
                                    canvas.drawCircle(bVar6.f7909a, bVar6.f7910b, bVar6.c, paint8);
                                }
                            }
                        }
                        break;
                    case 9:
                        n7.a aVar21 = (n7.a) bVar.f333b;
                        t7.b bVar7 = aVar3.f8983i;
                        if (bVar7 != null) {
                            int i67 = aVar3.f8985k;
                            int i68 = aVar3.f8986l;
                            int i69 = aVar3.f8987m;
                            if (aVar21 instanceof f) {
                                f fVar = (f) aVar21;
                                r7.a aVar22 = (r7.a) bVar7.f17b;
                                int i70 = aVar22.f8919j;
                                int i71 = aVar22.f8918i;
                                int i72 = aVar22.f8913a;
                                int i73 = aVar22.f8927r;
                                aVar = aVar2;
                                int i74 = aVar22.f8928s;
                                i12 = i15;
                                int i75 = aVar22.f8929t;
                                i13 = i16;
                                int i76 = fVar.f7914a;
                                if (!aVar22.f8920k) {
                                    if (i67 != i75) {
                                        if (i67 == i73) {
                                            i14 = fVar.f7915b;
                                            i70 = i71;
                                        }
                                        i70 = i71;
                                        i14 = i76;
                                    } else {
                                        i14 = i76;
                                    }
                                    paint = (Paint) bVar7.f16a;
                                    paint.setColor(i70);
                                    if (aVar22.b() == orientation) {
                                        canvas.drawCircle(i68, i14, i72, paint);
                                    } else {
                                        canvas.drawCircle(i14, i69, i72, paint);
                                    }
                                } else {
                                    if (i67 != i74) {
                                        if (i67 == i73) {
                                            i14 = fVar.f7915b;
                                            i70 = i71;
                                        }
                                        i70 = i71;
                                        i14 = i76;
                                    } else {
                                        i14 = i76;
                                    }
                                    paint = (Paint) bVar7.f16a;
                                    paint.setColor(i70);
                                    if (aVar22.b() == orientation) {
                                        canvas.drawCircle(i68, i14, i72, paint);
                                    } else {
                                        canvas.drawCircle(i14, i69, i72, paint);
                                    }
                                }
                                break;
                            }
                        }
                        break;
                    case 10:
                        n7.a aVar23 = (n7.a) bVar.f333b;
                        t7.b bVar8 = aVar3.f8984j;
                        if (bVar8 != null) {
                            int i77 = aVar3.f8985k;
                            int i78 = aVar3.f8986l;
                            int i79 = aVar3.f8987m;
                            if (aVar23 instanceof o7.d) {
                                o7.d dVar2 = (o7.d) aVar23;
                                r7.a aVar24 = (r7.a) bVar8.f17b;
                                float f23 = aVar24.f8913a;
                                int i80 = aVar24.f8919j;
                                int i81 = aVar24.f8927r;
                                int i82 = aVar24.f8928s;
                                int i83 = aVar24.f8929t;
                                if (aVar24.f8920k) {
                                    if (i77 == i82) {
                                        f23 = dVar2.c;
                                        i80 = dVar2.f7907a;
                                    } else if (i77 == i81) {
                                        f23 = dVar2.d;
                                        i80 = dVar2.f7908b;
                                    }
                                } else if (i77 == i81) {
                                    f23 = dVar2.c;
                                    i80 = dVar2.f7907a;
                                } else if (i77 == i83) {
                                    f23 = dVar2.d;
                                    i80 = dVar2.f7908b;
                                }
                                Paint paint9 = (Paint) bVar8.f16a;
                                paint9.setColor(i80);
                                canvas.drawCircle(i78, i79, f23, paint9);
                            }
                        }
                        break;
                }
                aVar = aVar2;
                i12 = i15;
                i13 = i16;
            }
            i16 = i13 + 1;
            aVar2 = aVar;
            i15 = i12;
        }
    }
    public void onIndicatorUpdated() {
        invalidate();
    }
    public void onMeasure(int i10, int i11) {
        int i12;
        int i13;
        c4.b bVar = this.manager.f7192a;
        r7.a aVar = (r7.a) bVar.f333b;
        int mode = View.MeasureSpec.getMode(i10);
        int size = View.MeasureSpec.getSize(i10);
        int mode2 = View.MeasureSpec.getMode(i11);
        int size2 = View.MeasureSpec.getSize(i11);
        int i14 = aVar.f8926q;
        int i15 = aVar.f8913a;
        int i16 = aVar.g;
        int i17 = aVar.f8914b;
        int i18 = aVar.c;
        int i19 = aVar.d;
        int i20 = aVar.f8915e;
        int i21 = aVar.f8916f;
        int i22 = i15 * 2;
        Orientation orientationB = aVar.b();
        if (i14 != 0) {
            i13 = (i22 * i14) + (i16 * 2 * i14) + ((i14 - 1) * i17);
            i12 = i22 + i16;
            if (orientationB != Orientation.HORIZONTAL) {
                i13 = i12;
                i12 = i13;
            }
        } else {
            i12 = 0;
            i13 = 0;
        }
        if (aVar.a() == AnimationType.DROP) {
            if (orientationB == Orientation.HORIZONTAL) {
                i12 *= 2;
            } else {
                i13 *= 2;
            }
        }
        Orientation orientation = Orientation.HORIZONTAL;
        int i23 = i13 + i18 + i20;
        int i24 = i12 + i19 + i21;
        if (mode != 1073741824) {
            size = mode == Integer.MIN_VALUE ? Math.min(i23, size) : i23;
        }
        if (mode2 != 1073741824) {
            size2 = mode2 == Integer.MIN_VALUE ? Math.min(i24, size2) : i24;
        }
        if (size < 0) {
            size = 0;
        }
        Pair pair = new Pair(Integer.valueOf(size), Integer.valueOf(size2 >= 0 ? size2 : 0));
        setMeasuredDimension(((Integer) pair.first).intValue(), ((Integer) pair.second).intValue());
    }
    public void onPageScrollStateChanged(int i10) {
        if (i10 == 0) {
            this.manager.f7192a.v().f8920k = this.isInteractionEnabled;
        }
    }
    public void onPageScrolled(int i10, float f3, int i11) {
        onPageScroll(i10, f3);
    }
    public void onPageSelected(int i10) {
        onPageSelect(i10);
    }
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof PositionSavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        r7.a aVarV = this.manager.f7192a.v();
        PositionSavedState positionSavedState = (PositionSavedState) parcelable;
        aVarV.f8927r = positionSavedState.f4171a;
        aVarV.f8928s = positionSavedState.f4172b;
        aVarV.f8929t = positionSavedState.c;
        super.onRestoreInstanceState(positionSavedState.getSuperState());
    }
    public Parcelable onSaveInstanceState() {
        r7.a aVarV = this.manager.f7192a.v();
        PositionSavedState positionSavedState = new PositionSavedState(super.onSaveInstanceState());
        positionSavedState.f4171a = aVarV.f8927r;
        positionSavedState.f4172b = aVarV.f8928s;
        positionSavedState.c = aVarV.f8929t;
        return positionSavedState;
    }
    public boolean onTouch(View view, MotionEvent motionEvent) {
        if (!this.manager.f7192a.v().f8923n) {
            return false;
        }
        int action = motionEvent.getAction();
        if (action == 0) {
            stopIdleRunnable();
        } else if (action == 1) {
            startIdleRunnable();
        }
        return false;
    }
    @SuppressLint({"ClickableViewAccessibility"})
    public boolean onTouchEvent(MotionEvent motionEvent) {
        ((c4.b) this.manager.f7192a.c).getClass();
        if (motionEvent != null && motionEvent.getAction() == 1) {
            motionEvent.getX();
            motionEvent.getY();
        }
        return true;
    }

    public void releaseViewPager() {
        ViewPager viewPager = this.viewPager;
        if (viewPager != null) {
            viewPager.removeOnPageChangeListener(this);
            this.viewPager.removeOnAdapterChangeListener(this);
            this.viewPager = null;
        }
    }

    public void setAnimationDuration(long j3) {
        this.manager.f7192a.v().f8925p = j3;
    }

    public void setAnimationType(@Nullable AnimationType animationType) {
        this.manager.a(null);
        if (animationType != null) {
            this.manager.f7192a.v().f8931w = animationType;
        } else {
            this.manager.f7192a.v().f8931w = AnimationType.NONE;
        }
        invalidate();
    }

    public void setAutoVisibility(boolean z4) {
        if (!z4) {
            setVisibility(0);
        }
        this.manager.f7192a.v().f8921l = z4;
        updateVisibility();
    }

    public void setClickListener(@Nullable Object bVar) {
        ((c4.b) this.manager.f7192a.c).getClass();
    }

    public void setCount(int i10) {
        if (i10 < 0 || this.manager.f7192a.v().f8926q == i10) {
            return;
        }
        this.manager.f7192a.v().f8926q = i10;
        updateVisibility();
        requestLayout();
    }

    public void setDynamicCount(boolean z4) {
        this.manager.f7192a.v().f8922m = z4;
        if (z4) {
            registerSetObserver();
        } else {
            unRegisterSetObserver();
        }
    }

    public void setFadeOnIdle(boolean z4) {
        this.manager.f7192a.v().f8923n = z4;
        if (z4) {
            startIdleRunnable();
        } else {
            stopIdleRunnable();
        }
    }

    public void setIdleDuration(long j3) {
        this.manager.f7192a.v().f8924o = j3;
        if (this.manager.f7192a.v().f8923n) {
            startIdleRunnable();
        } else {
            stopIdleRunnable();
        }
    }

    public void setInteractiveAnimation(boolean z4) {
        this.manager.f7192a.v().f8920k = z4;
        this.isInteractionEnabled = z4;
    }

    public void setOrientation(@Nullable Orientation orientation) {
        if (orientation != null) {
            this.manager.f7192a.v().v = orientation;
            requestLayout();
        }
    }

    public void setPadding(float f3) {
        if (f3 < 0.0f) {
            f3 = 0.0f;
        }
        this.manager.f7192a.v().f8914b = (int) f3;
        invalidate();
    }

    public void setPadding(int i10) {
        if (i10 < 0) {
            i10 = 0;
        }
        this.manager.f7192a.v().f8914b = t0.c.i(i10);
        invalidate();
    }

    public void setProgress(int i10, float f3) {
        r7.a aVarV = this.manager.f7192a.v();
        if (aVarV.f8920k) {
            int i11 = aVarV.f8926q;
            if (i11 <= 0 || i10 < 0) {
                i10 = 0;
            } else {
                int i12 = i11 - 1;
                if (i10 > i12) {
                    i10 = i12;
                }
            }
            if (f3 < 0.0f) {
                f3 = 0.0f;
            } else if (f3 > 1.0f) {
                f3 = 1.0f;
            }
            if (f3 == 1.0f) {
                aVarV.f8929t = aVarV.f8927r;
                aVarV.f8927r = i10;
            }
            aVarV.f8928s = i10;
            m7.b bVar = (m7.b) this.manager.f7193b.f7596b;
            if (bVar != null) {
                bVar.f7661f = true;
                bVar.f7660e = f3;
                bVar.a();
            }
        }
    }

    public void setRadius(float f3) {
        if (f3 < 0.0f) {
            f3 = 0.0f;
        }
        this.manager.f7192a.v().f8913a = (int) f3;
        invalidate();
    }

    public void setRadius(int i10) {
        if (i10 < 0) {
            i10 = 0;
        }
        this.manager.f7192a.v().f8913a = t0.c.i(i10);
        invalidate();
    }

    public void setRtlMode(@Nullable RtlMode rtlMode) {
        r7.a aVarV = this.manager.f7192a.v();
        if (rtlMode == null) {
            aVarV.f8932x = RtlMode.Off;
        } else {
            aVarV.f8932x = rtlMode;
        }
        if (this.viewPager == null) {
            return;
        }
        int currentItem = aVarV.f8927r;
        if (isRtl()) {
            currentItem = (aVarV.f8926q - 1) - currentItem;
        } else {
            ViewPager viewPager = this.viewPager;
            if (viewPager != null) {
                currentItem = viewPager.getCurrentItem();
            }
        }
        aVarV.f8929t = currentItem;
        aVarV.f8928s = currentItem;
        aVarV.f8927r = currentItem;
        invalidate();
    }

    /* JADX WARN: Code duplicated, block: B:4:0x0006 A[PHI: r0
  0x0006: PHI (r0v5 float) = (r0v0 float), (r0v1 float) binds: [B:3:0x0004, B:6:0x000d] A[DONT_GENERATE, DONT_INLINE]] */
    public void setScaleFactor(float f3) {
        float f7 = 1.0f;
        if (f3 > 1.0f) {
            f3 = f7;
        } else {
            f7 = 0.3f;
            if (f3 < 0.3f) {
                f3 = f7;
            }
        }
        this.manager.f7192a.v().f8917h = f3;
    }

    public void setSelected(int i10) {
        r7.a aVarV = this.manager.f7192a.v();
        AnimationType animationTypeA = aVarV.a();
        aVarV.f8931w = AnimationType.NONE;
        setSelection(i10);
        aVarV.f8931w = animationTypeA;
    }

    public void setSelectedColor(int i10) {
        this.manager.f7192a.v().f8919j = i10;
        invalidate();
    }

    public void setSelection(int i10) {
        Animator animator;
        r7.a aVarV = this.manager.f7192a.v();
        int iAdjustPosition = adjustPosition(i10);
        int i11 = aVarV.f8927r;
        if (iAdjustPosition == i11 || iAdjustPosition == aVarV.f8928s) {
            return;
        }
        aVarV.f8920k = false;
        aVarV.f8929t = i11;
        aVarV.f8928s = iAdjustPosition;
        aVarV.f8927r = iAdjustPosition;
        m7.b bVar = (m7.b) this.manager.f7193b.f7596b;
        if (bVar != null) {
            com.rd.animation.type.a aVar = bVar.c;
            if (aVar != null && (animator = aVar.c) != null && animator.isStarted()) {
                aVar.c.end();
            }
            bVar.f7661f = false;
            bVar.f7660e = 0.0f;
            bVar.a();
        }
    }

    public void setStrokeWidth(float f3) {
        int i10 = this.manager.f7192a.v().f8913a;
        if (f3 < 0.0f) {
            f3 = 0.0f;
        } else {
            float f7 = i10;
            if (f3 > f7) {
                f3 = f7;
            }
        }
        this.manager.f7192a.v().g = (int) f3;
        invalidate();
    }

    public void setStrokeWidth(int i10) {
        int i11 = t0.c.i(i10);
        int i12 = this.manager.f7192a.v().f8913a;
        if (i11 < 0) {
            i11 = 0;
        } else if (i11 > i12) {
            i11 = i12;
        }
        this.manager.f7192a.v().g = i11;
        invalidate();
    }

    public void setUnselectedColor(int i10) {
        this.manager.f7192a.v().f8918i = i10;
        invalidate();
    }

    @SuppressLint({"ClickableViewAccessibility"})
    public void setViewPager(@Nullable ViewPager viewPager) {
        releaseViewPager();
        if (viewPager == null) {
            return;
        }
        this.viewPager = viewPager;
        viewPager.addOnPageChangeListener(this);
        this.viewPager.addOnAdapterChangeListener(this);
        this.viewPager.setOnTouchListener(this);
        this.manager.f7192a.v().f8930u = this.viewPager.getId();
        setDynamicCount(this.manager.f7192a.v().f8922m);
        updateState();
    }
}
