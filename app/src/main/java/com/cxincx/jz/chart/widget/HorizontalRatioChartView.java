package com.cxincx.jz.chart.widget;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.animation.DecelerateInterpolator;
import androidx.annotation.ColorInt;
import androidx.annotation.Nullable;
import com.cxincx.jz.widget.AmountTextView;
import com.github.mikephil.charting.data.PieEntry;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/**
 * Minimalist horizontal proportion bar breakdown chart (方案 D: 横向占比条).
 * Displays top categories with color dot, name, tabular amount, percentage, and rounded progress bar.
 */
public class HorizontalRatioChartView extends View {
    private int mMaxRows = 5;

    private final List<PieEntry> mItems = new ArrayList<>();
    private final List<Integer> mColors = new ArrayList<>();
    private final Paint mBarPaint = new Paint(Paint.ANTI_ALIAS_FLAG);
    private final Paint mTrackPaint = new Paint(Paint.ANTI_ALIAS_FLAG);
    private final TextPaint mNamePaint = new TextPaint(Paint.ANTI_ALIAS_FLAG);
    private final TextPaint mAmountPaint = new TextPaint(Paint.ANTI_ALIAS_FLAG);
    private final TextPaint mPercentPaint = new TextPaint(Paint.ANTI_ALIAS_FLAG);
    private final RectF mRect = new RectF();

    private double mTotalAmount = 0.0d;
    private float mAnimProgress = 1.0f;
    private ValueAnimator mAnimator;

    public HorizontalRatioChartView(Context context) {
        this(context, null);
    }

    public HorizontalRatioChartView(Context context, @Nullable AttributeSet attrs) {
        this(context, attrs, 0);
    }

    public HorizontalRatioChartView(Context context, @Nullable AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        init(context);
    }

    private void init(Context context) {
        mBarPaint.setStyle(Paint.Style.FILL);
        mTrackPaint.setStyle(Paint.Style.FILL);

        mNamePaint.setTextSize(sp(13.0f));
        mAmountPaint.setTextSize(sp(13.0f));
        mAmountPaint.setTextAlign(Paint.Align.RIGHT);
        mPercentPaint.setTextSize(sp(11.0f));
        mPercentPaint.setTextAlign(Paint.Align.RIGHT);

        Typeface font = AmountTextView.getFont();
        if (font != null) {
            mAmountPaint.setTypeface(font);
            mPercentPaint.setTypeface(font);
        }
        refreshThemeColors(context);
    }

    private void refreshThemeColors(Context context) {
        mNamePaint.setColor(com.cxincx.jz.core.util.c.d(context));
        mAmountPaint.setColor(com.cxincx.jz.core.util.c.d(context));
        mPercentPaint.setColor(com.cxincx.jz.core.util.c.f(context));
        mTrackPaint.setColor(withAlpha(com.cxincx.jz.core.util.c.f(context), 42));
    }

    public void setMaxRows(int maxRows) {
        this.mMaxRows = Math.max(1, maxRows);
    }

    public void setChartData(@Nullable List<PieEntry> entries, boolean isSpeeding, boolean animate) {
        mItems.clear();
        mColors.clear();
        mTotalAmount = 0.0d;
        refreshThemeColors(getContext());
        mColors.addAll(h3.j.d(getContext(), isSpeeding));

        if (entries != null) {
            for (PieEntry e : entries) {
                double amt = extractAmount(e);
                mTotalAmount += amt;
            }
            int limit = Math.min(mMaxRows, entries.size());
            for (int i = 0; i < limit; i++) {
                mItems.add(entries.get(i));
            }
        }

        cancelAnim();
        if (animate && !mItems.isEmpty()) {
            mAnimProgress = 0.0f;
            mAnimator = ValueAnimator.ofFloat(0.0f, 1.0f);
            mAnimator.setDuration(440L);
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
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int count = mItems.size();
        if (count == 0) {
            return;
        }
        float w = getWidth();
        float h = getHeight();
        if (w <= 0 || h <= 0) {
            return;
        }

        float padL = getPaddingLeft();
        float padR = getPaddingRight();
        float padT = Math.max(dp(8.0f), getPaddingTop());
        float padB = Math.max(dp(8.0f), getPaddingBottom());
        float availW = Math.max(dp(40.0f), w - padL - padR);
        float availH = Math.max(dp(40.0f), h - padT - padB);
        float rowH = Math.min(dp(34.0f), availH / count);
        float contentH = rowH * count;
        float startY = padT + (availH - contentH) * 0.5f;

        float dotR = dp(3.2f);
        float trackH = dp(4.5f);
        float trackR = trackH * 0.5f;
        float rightPctColW = dp(38.0f);

        for (int i = 0; i < count; i++) {
            PieEntry item = mItems.get(i);
            double amt = extractAmount(item);
            float ratio = mTotalAmount > 0.0d ? (float) Math.max(0.0d, Math.min(1.0d, amt / mTotalAmount)) : 0.0f;
            int color = mColors.isEmpty()
                    ? com.cxincx.jz.core.util.c.g(getContext())
                    : mColors.get(i % mColors.size());

            float rowTop = startY + i * rowH;
            float textBaseline = rowTop + dp(14.0f);
            float trackTop = rowTop + dp(20.0f);

            // Dot
            mBarPaint.setColor(color);
            canvas.drawCircle(padL + dotR, textBaseline - dp(4.2f), dotR, mBarPaint);

            // Right side: percentage + amount
            String pctText = String.format(Locale.US, "%.0f%%", ratio * 100.0f);
            String amtText = com.cxincx.jz.utils.b.e(amt);
            canvas.drawText(pctText, padL + availW, textBaseline, mPercentPaint);
            float amtRight = padL + availW - rightPctColW;
            canvas.drawText(amtText, amtRight, textBaseline, mAmountPaint);

            // Left side: ellipsized category name
            float nameLeft = padL + dotR * 2.0f + dp(7.0f);
            float amtW = mAmountPaint.measureText(amtText);
            float maxNameW = Math.max(dp(32.0f), amtRight - amtW - nameLeft - dp(10.0f));
            String rawLabel = item.getLabel() != null ? item.getLabel() : "";
            // Strip any pre-appended percentage from ChartViewModel if present
            String cleanLabel = stripTrailingPercent(rawLabel);
            CharSequence ellipsized = TextUtils.ellipsize(cleanLabel, mNamePaint, maxNameW, TextUtils.TruncateAt.END);
            canvas.drawText(ellipsized, 0, ellipsized.length(), nameLeft, textBaseline, mNamePaint);

            // Track background
            mRect.set(padL, trackTop, padL + availW, trackTop + trackH);
            canvas.drawRoundRect(mRect, trackR, trackR, mTrackPaint);

            // Animated colored fill
            float fillW = Math.max(trackH, availW * ratio * mAnimProgress);
            mRect.set(padL, trackTop, Math.min(padL + availW, padL + fillW), trackTop + trackH);
            canvas.drawRoundRect(mRect, trackR, trackR, mBarPaint);
        }
    }

    private static double extractAmount(PieEntry entry) {
        if (entry == null) {
            return 0.0d;
        }
        if (entry.getData() instanceof Double) {
            return Math.max(0.0d, (Double) entry.getData());
        }
        return Math.max(0.0d, entry.getValue());
    }

    private static String stripTrailingPercent(String label) {
        if (TextUtils.isEmpty(label)) {
            return "";
        }
        int lastSpace = label.lastIndexOf(' ');
        if (lastSpace > 0 && label.endsWith("%")) {
            return label.substring(0, lastSpace).trim();
        }
        return label;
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
