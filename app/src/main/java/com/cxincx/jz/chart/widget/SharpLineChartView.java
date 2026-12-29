package com.cxincx.jz.chart.widget;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.DashPathEffect;
import android.graphics.Paint;
import android.graphics.Path;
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
 * Crisp Swiss/financial straight polyline chart (金融直折线).
 * No area fill; clean straight segments, hollow node rings, subtle horizontal guides,
 * vertical dashed drop-line and solid highlight dot on the active point.
 */
public class SharpLineChartView extends View {
    private final List<Entry> mEntries = new ArrayList<>();
    private final Paint mLinePaint = new Paint(Paint.ANTI_ALIAS_FLAG);
    private final Paint mNodeFillPaint = new Paint(Paint.ANTI_ALIAS_FLAG);
    private final Paint mNodeStrokePaint = new Paint(Paint.ANTI_ALIAS_FLAG);
    private final Paint mGuidePaint = new Paint(Paint.ANTI_ALIAS_FLAG);
    private final Paint mDropPaint = new Paint(Paint.ANTI_ALIAS_FLAG);
    private final Paint mValuePaint = new Paint(Paint.ANTI_ALIAS_FLAG);
    private final Paint mLabelPaint = new Paint(Paint.ANTI_ALIAS_FLAG);
    private final Path mPath = new Path();

    @ColorInt
    private int mAccentColor;
    @ColorInt
    private int mSurfaceColor;
    @ColorInt
    private int mPrimaryTextColor;
    @ColorInt
    private int mSecondaryTextColor;
    private int mActiveIndex = -1;
    private float mAnimProgress = 1.0f;
    private boolean mInteractive = false;
    private ValueAnimator mAnimator;

    public SharpLineChartView(Context context) {
        this(context, null);
    }

    public SharpLineChartView(Context context, @Nullable AttributeSet attrs) {
        this(context, attrs, 0);
    }

    public SharpLineChartView(Context context, @Nullable AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        init(context);
    }

    private void init(Context context) {
        mAccentColor = context.getColor(com.cxincx.jz.R.color.line_chart_blue);
        refreshThemeColors(context);

        mLinePaint.setStyle(Paint.Style.STROKE);
        mLinePaint.setStrokeWidth(dp(2.0f));
        mLinePaint.setStrokeJoin(Paint.Join.ROUND);
        mLinePaint.setStrokeCap(Paint.Cap.ROUND);

        mNodeFillPaint.setStyle(Paint.Style.FILL);
        mNodeStrokePaint.setStyle(Paint.Style.STROKE);
        mNodeStrokePaint.setStrokeWidth(dp(1.9f));

        mGuidePaint.setStyle(Paint.Style.STROKE);
        mGuidePaint.setStrokeWidth(dp(0.8f));

        mDropPaint.setStyle(Paint.Style.STROKE);
        mDropPaint.setStrokeWidth(dp(1.0f));
        mDropPaint.setPathEffect(new DashPathEffect(new float[]{dp(3.0f), dp(3.0f)}, 0.0f));

        mValuePaint.setTextAlign(Paint.Align.CENTER);
        mValuePaint.setTextSize(sp(11.5f));
        Typeface font = AmountTextView.getFont();
        if (font != null) {
            mValuePaint.setTypeface(font);
        }

        mLabelPaint.setTextAlign(Paint.Align.CENTER);
        mLabelPaint.setTextSize(sp(11.0f));
    }

    private void refreshThemeColors(Context context) {
        mSurfaceColor = com.cxincx.jz.core.util.c.h(context);
        mPrimaryTextColor = com.cxincx.jz.core.util.c.d(context);
        mSecondaryTextColor = com.cxincx.jz.core.util.c.f(context);
        mGuidePaint.setColor(withAlpha(mSecondaryTextColor, 38));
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
        refreshThemeColors(getContext());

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
            float padH = dp(18.0f);
            float availW = Math.max(1.0f, getWidth() - padH * 2.0f);
            float rel = (event.getX() - padH) / availW;
            int idx = Math.max(0, Math.min(mEntries.size() - 1, Math.round(rel * Math.max(1, mEntries.size() - 1))));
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

        float padH = dp(18.0f);
        float topArea = dp(26.0f);
        float bottomArea = dp(26.0f);
        float plotTop = topArea;
        float plotBottom = Math.max(plotTop + dp(20.0f), h - bottomArea);
        float plotHeight = plotBottom - plotTop;

        // 3 subtle horizontal guide lines
        canvas.drawLine(padH, plotTop, w - padH, plotTop, mGuidePaint);
        canvas.drawLine(padH, plotTop + plotHeight * 0.5f, w - padH, plotTop + plotHeight * 0.5f, mGuidePaint);
        canvas.drawLine(padH, plotBottom, w - padH, plotBottom, mGuidePaint);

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

        float availW = w - padH * 2.0f;
        float[] xs = new float[count];
        float[] ys = new float[count];
        for (int i = 0; i < count; i++) {
            xs[i] = count == 1 ? (w * 0.5f) : (padH + availW * i / (count - 1));
            float val = mEntries.get(i).getY();
            float offset = (val / totalSpan) * plotHeight * mAnimProgress;
            ys[i] = Math.max(plotTop, Math.min(plotBottom, zeroY - offset));
        }

        // Straight polyline
        if (count >= 2) {
            mPath.reset();
            mPath.moveTo(xs[0], ys[0]);
            for (int i = 1; i < count; i++) {
                mPath.lineTo(xs[i], ys[i]);
            }
            mLinePaint.setColor(mAccentColor);
            canvas.drawPath(mPath, mLinePaint);
        }

        // Nodes + active drop line + label
        boolean drawAllNodes = count <= 14;
        float ringR = dp(3.3f);
        float activeR = dp(4.8f);
        mNodeStrokePaint.setColor(mAccentColor);

        for (int i = 0; i < count; i++) {
            boolean isActive = (i == mActiveIndex);
            if (isActive) {
                mDropPaint.setColor(withAlpha(mAccentColor, 130));
                canvas.drawLine(xs[i], ys[i], xs[i], plotBottom, mDropPaint);

                mNodeFillPaint.setColor(mAccentColor);
                canvas.drawCircle(xs[i], ys[i], activeR, mNodeFillPaint);

                float val = mEntries.get(i).getY();
                if (Math.abs(val) >= 0.005f) {
                    String valText = ChartStyleConfig.formatCompactAmount(val);
                    mValuePaint.setColor(mPrimaryTextColor);
                    float textHalf = mValuePaint.measureText(valText) * 0.5f;
                    float clampedX = Math.max(padH + textHalf, Math.min(w - padH - textHalf, xs[i]));
                    float textY = Math.max(dp(14.0f), ys[i] - dp(10.0f));
                    canvas.drawText(valText, clampedX, textY, mValuePaint);
                }
            } else if (drawAllNodes) {
                mNodeFillPaint.setColor(mSurfaceColor);
                canvas.drawCircle(xs[i], ys[i], ringR, mNodeFillPaint);
                canvas.drawCircle(xs[i], ys[i], ringR, mNodeStrokePaint);
            }

            String label = extractLabel(mEntries.get(i));
            if (!TextUtils.isEmpty(label)) {
                mLabelPaint.setColor(isActive ? mPrimaryTextColor : mSecondaryTextColor);
                mLabelPaint.setFakeBoldText(isActive);
                float half = mLabelPaint.measureText(label) * 0.5f;
                float clampedLabelX = Math.max(half + dp(4.0f), Math.min(w - half - dp(4.0f), xs[i]));
                canvas.drawText(label, clampedLabelX, h - dp(7.0f), mLabelPaint);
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
