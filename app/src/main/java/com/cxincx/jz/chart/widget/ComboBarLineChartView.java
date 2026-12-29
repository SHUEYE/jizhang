package com.cxincx.jz.chart.widget;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.DecelerateInterpolator;
import androidx.annotation.ColorInt;
import androidx.annotation.Nullable;
import com.cxincx.jz.chart.ChartStyleConfig;
import com.cxincx.jz.widget.AmountTextView;
import com.github.mikephil.charting.data.Entry;
import java.util.ArrayList;
import java.util.List;

/**
 * Minimalist Material 3 Bar + Smooth Line combo chart (柱线混合图).
 * Subtle translucent background bars + smooth cubic trend curve + glowing active point.
 * Supports both non-negative series (支出/收入) and signed series (结余).
 */
public class ComboBarLineChartView extends View {
    private final List<Entry> mEntries = new ArrayList<>();
    private final Paint mBarPaint = new Paint(Paint.ANTI_ALIAS_FLAG);
    private final Paint mLinePaint = new Paint(Paint.ANTI_ALIAS_FLAG);
    private final Paint mDotPaint = new Paint(Paint.ANTI_ALIAS_FLAG);
    private final Paint mHaloPaint = new Paint(Paint.ANTI_ALIAS_FLAG);
    private final Paint mValuePaint = new Paint(Paint.ANTI_ALIAS_FLAG);
    private final Paint mLabelPaint = new Paint(Paint.ANTI_ALIAS_FLAG);
    private final Paint mAxisPaint = new Paint(Paint.ANTI_ALIAS_FLAG);
    private final Path mLinePath = new Path();
    private final RectF mRect = new RectF();

    @ColorInt
    private int mAccentColor;
    @ColorInt
    private int mPrimaryTextColor;
    @ColorInt
    private int mSecondaryTextColor;
    private int mActiveIndex = -1;
    private float mAnimProgress = 1.0f;
    private boolean mInteractive = false;
    private ValueAnimator mAnimator;

    public ComboBarLineChartView(Context context) {
        this(context, null);
    }

    public ComboBarLineChartView(Context context, @Nullable AttributeSet attrs) {
        this(context, attrs, 0);
    }

    public ComboBarLineChartView(Context context, @Nullable AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        init(context);
    }

    private void init(Context context) {
        mAccentColor = context.getColor(com.cxincx.jz.R.color.line_chart_blue);
        mPrimaryTextColor = com.cxincx.jz.core.util.c.d(context);
        mSecondaryTextColor = com.cxincx.jz.core.util.c.f(context);

        mBarPaint.setStyle(Paint.Style.FILL);
        mLinePaint.setStyle(Paint.Style.STROKE);
        mLinePaint.setStrokeCap(Paint.Cap.ROUND);
        mLinePaint.setStrokeJoin(Paint.Join.ROUND);
        mLinePaint.setStrokeWidth(dp(2.2f));

        mDotPaint.setStyle(Paint.Style.FILL);
        mHaloPaint.setStyle(Paint.Style.FILL);

        mValuePaint.setTextAlign(Paint.Align.CENTER);
        mValuePaint.setTextSize(sp(11.5f));
        Typeface font = AmountTextView.getFont();
        if (font != null) {
            mValuePaint.setTypeface(font);
        }

        mLabelPaint.setTextAlign(Paint.Align.CENTER);
        mLabelPaint.setTextSize(sp(11.0f));

        mAxisPaint.setStyle(Paint.Style.STROKE);
        mAxisPaint.setStrokeWidth(dp(1.0f));
        mAxisPaint.setColor(withAlpha(mSecondaryTextColor, 55));
    }

    public void setInteractive(boolean interactive) {
        this.mInteractive = interactive;
    }

    public void setChartData(@Nullable List<Entry> entries, @ColorInt int accentColor, boolean animate) {
        mEntries.clear();
        if (entries != null) {
            mEntries.addAll(entries);
        }
        mAccentColor = accentColor;
        mPrimaryTextColor = com.cxincx.jz.core.util.c.d(getContext());
        mSecondaryTextColor = com.cxincx.jz.core.util.c.f(getContext());
        mAxisPaint.setColor(withAlpha(mSecondaryTextColor, 55));

        mActiveIndex = mEntries.size() - 1;
        if (mActiveIndex >= 0 && Math.abs(mEntries.get(mActiveIndex).getY()) < 0.005f) {
            float maxAbs = 0.0f;
            for (int i = 0; i < mEntries.size(); i++) {
                float abs = Math.abs(mEntries.get(i).getY());
                if (abs > maxAbs) {
                    maxAbs = abs;
                    mActiveIndex = i;
                }
            }
        }

        cancelAnim();
        if (animate && !mEntries.isEmpty()) {
            mAnimProgress = 0.0f;
            mAnimator = ValueAnimator.ofFloat(0.0f, 1.0f);
            mAnimator.setDuration(420L);
            mAnimator.setInterpolator(new DecelerateInterpolator(1.6f));
            mAnimator.addUpdateListener(a -> {
                mAnimProgress = (Float) a.getAnimatedValue();
                invalidate();
            });
            mAnimator.start();
        } else {
            mAnimProgress = 1.0f;
            invalidate();
        }
    }

    @Override
    public boolean onTouchEvent(MotionEvent event) {
        if (!mInteractive || mEntries.isEmpty()) {
            return super.onTouchEvent(event);
        }
        int action = event.getActionMasked();
        if (action == MotionEvent.ACTION_DOWN || action == MotionEvent.ACTION_MOVE) {
            float padH = dp(12.0f);
            float availW = Math.max(1.0f, getWidth() - padH * 2.0f);
            float rel = (event.getX() - padH) / availW;
            int idx = Math.max(0, Math.min(mEntries.size() - 1, (int) (rel * mEntries.size())));
            if (idx != mActiveIndex) {
                mActiveIndex = idx;
                invalidate();
            }
            return true;
        }
        return true;
    }

    @Override
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int count = mEntries.size();
        if (count == 0) {
            return;
        }
        float w = getWidth();
        float h = getHeight();
        if (w <= 0 || h <= 0) {
            return;
        }

        float padH = dp(12.0f);
        float topArea = dp(26.0f);
        float bottomArea = dp(26.0f);
        float plotTop = topArea;
        float plotBottom = Math.max(plotTop + dp(20.0f), h - bottomArea);
        float plotHeight = plotBottom - plotTop;

        float maxPos = 0.0f;
        float minNeg = 0.0f;
        for (Entry e : mEntries) {
            float y = e.getY();
            if (y > maxPos) maxPos = y;
            if (y < minNeg) minNeg = y;
        }
        boolean hasNegative = minNeg < -0.005f;
        float totalSpan = hasNegative ? (maxPos - minNeg) : maxPos;
        if (totalSpan < 0.01f) {
            totalSpan = 1.0f;
        }

        float zeroY = hasNegative
                ? plotTop + (maxPos / totalSpan) * plotHeight
                : plotBottom;

        if (hasNegative) {
            canvas.drawLine(padH, zeroY, w - padH, zeroY, mAxisPaint);
        }

        float availW = w - padH * 2.0f;
        float slotW = availW / count;
        float barW = Math.min(dp(20.0f), Math.max(dp(6.0f), slotW * 0.40f));
        float barR = Math.min(dp(6.0f), barW * 0.5f);
        float minBarH = dp(4.0f);

        float[] xs = new float[count];
        float[] ys = new float[count];

        // 1. Subtle background bars
        for (int i = 0; i < count; i++) {
            Entry e = mEntries.get(i);
            float val = e.getY();
            float cx = padH + slotW * (i + 0.5f);
            float rawH = (Math.abs(val) / totalSpan) * plotHeight * mAnimProgress;
            float tipY = (val >= 0.0f)
                    ? Math.max(plotTop, zeroY - rawH)
                    : Math.min(plotBottom, zeroY + rawH);
            xs[i] = cx;
            ys[i] = tipY;

            boolean isActive = (i == mActiveIndex);
            float barH = Math.abs(val) < 0.005f ? minBarH : Math.max(minBarH, rawH);
            float top = (val >= 0.0f) ? Math.max(plotTop, zeroY - barH) : zeroY;
            float bottom = (val >= 0.0f) ? zeroY : Math.min(plotBottom, zeroY + barH);

            mBarPaint.setColor(withAlpha(mAccentColor, isActive ? 88 : 34));
            mRect.set(cx - barW * 0.5f, top, cx + barW * 0.5f, bottom);
            float r = Math.min(barR, (bottom - top) * 0.5f);
            canvas.drawRoundRect(mRect, r, r, mBarPaint);
        }

        // 2. Smooth cubic trend curve
        if (count >= 2) {
            mLinePath.reset();
            mLinePath.moveTo(xs[0], ys[0]);
            for (int i = 0; i < count - 1; i++) {
                float midX = (xs[i] + xs[i + 1]) * 0.5f;
                mLinePath.cubicTo(midX, ys[i], midX, ys[i + 1], xs[i + 1], ys[i + 1]);
            }
            mLinePaint.setColor(mAccentColor);
            canvas.drawPath(mLinePath, mLinePaint);
        }

        // 3. Active glowing dot + value label + bottom X labels
        for (int i = 0; i < count; i++) {
            Entry e = mEntries.get(i);
            boolean isActive = (i == mActiveIndex);
            if (isActive) {
                mHaloPaint.setColor(withAlpha(mAccentColor, 56));
                canvas.drawCircle(xs[i], ys[i], dp(8.5f), mHaloPaint);
                mDotPaint.setColor(mAccentColor);
                canvas.drawCircle(xs[i], ys[i], dp(4.3f), mDotPaint);

                float val = e.getY();
                if (Math.abs(val) >= 0.005f) {
                    String valText = ChartStyleConfig.formatCompactAmount(val);
                    mValuePaint.setColor(mPrimaryTextColor);
                    float textHalf = mValuePaint.measureText(valText) * 0.5f;
                    float clampedX = Math.max(padH + textHalf, Math.min(w - padH - textHalf, xs[i]));
                    float textY = (val >= 0.0f)
                            ? Math.max(dp(14.0f), ys[i] - dp(11.0f))
                            : Math.max(dp(14.0f), zeroY - dp(8.0f));
                    canvas.drawText(valText, clampedX, textY, mValuePaint);
                }
            }

            String label = extractLabel(e);
            if (!TextUtils.isEmpty(label)) {
                mLabelPaint.setColor(isActive ? mPrimaryTextColor : mSecondaryTextColor);
                mLabelPaint.setFakeBoldText(isActive);
                canvas.drawText(label, xs[i], h - dp(7.0f), mLabelPaint);
            }
        }
    }

    private static String extractLabel(Entry e) {
        if (e != null && e.getData() instanceof h3.h) {
            return ((h3.h) e.getData()).f6333b;
        }
        return "";
    }

    private void cancelAnim() {
        if (mAnimator != null) {
            mAnimator.cancel();
            mAnimator = null;
        }
    }

    @Override
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        cancelAnim();
    }

    private float dp(float v) {
        return v * getResources().getDisplayMetrics().density;
    }

    private float sp(float v) {
        return v * getResources().getDisplayMetrics().scaledDensity;
    }

    private static int withAlpha(@ColorInt int color, int alpha) {
        return (color & 0x00FFFFFF) | ((Math.max(0, Math.min(255, alpha))) << 24);
    }
}
