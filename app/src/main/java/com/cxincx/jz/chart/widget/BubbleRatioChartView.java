package com.cxincx.jz.chart.widget;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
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
 * Proportional bubble cluster breakdown chart (气泡图).
 * Displays top up to 5 categories as cleanly packed proportional circles
 * with category name & percentage inside, using the app's native palette.
 */
public class BubbleRatioChartView extends View {
    private static final int MAX_BUBBLES = 5;

    private final List<PieEntry> mItems = new ArrayList<>();
    private final List<Integer> mColors = new ArrayList<>();
    private final Paint mBubblePaint = new Paint(Paint.ANTI_ALIAS_FLAG);
    private final TextPaint mNamePaint = new TextPaint(Paint.ANTI_ALIAS_FLAG);
    private final TextPaint mPctPaint = new TextPaint(Paint.ANTI_ALIAS_FLAG);

    private double mTotalAmount = 0.0d;
    private float mAnimProgress = 1.0f;
    private ValueAnimator mAnimator;

    public BubbleRatioChartView(Context context) {
        this(context, null);
    }

    public BubbleRatioChartView(Context context, @Nullable AttributeSet attrs) {
        this(context, attrs, 0);
    }

    public BubbleRatioChartView(Context context, @Nullable AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        init();
    }

    private void init() {
        mBubblePaint.setStyle(Paint.Style.FILL);
        mNamePaint.setColor(Color.WHITE);
        mNamePaint.setTextAlign(Paint.Align.CENTER);
        mNamePaint.setFakeBoldText(true);

        mPctPaint.setColor(Color.WHITE);
        mPctPaint.setTextAlign(Paint.Align.CENTER);
        Typeface font = AmountTextView.getFont();
        if (font != null) {
            mPctPaint.setTypeface(font);
        }
    }

    public void setChartData(@Nullable List<PieEntry> entries, boolean isSpeeding, boolean animate) {
        mItems.clear();
        mColors.clear();
        mTotalAmount = 0.0d;
        mColors.addAll(h3.j.d(getContext(), isSpeeding));

        if (entries != null) {
            for (PieEntry e : entries) {
                mTotalAmount += extractAmount(e);
            }
            int limit = Math.min(MAX_BUBBLES, entries.size());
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
        float w = getWidth() - getPaddingLeft() - getPaddingRight();
        float h = getHeight() - getPaddingTop() - getPaddingBottom();
        if (w <= 0 || h <= 0) {
            return;
        }
        float ox = getPaddingLeft();
        float oy = getPaddingTop();

        // Normalized bubble centers & radius scale factors tailored for 1..5 items so circles never overlap
        float[][] layout = buildLayout(count, w, h);

        for (int i = 0; i < count; i++) {
            PieEntry item = mItems.get(i);
            double amt = extractAmount(item);
            float ratio = mTotalAmount > 0.0d ? (float) (amt / mTotalAmount) : 0.0f;
            int color = mColors.isEmpty() ? com.cxincx.jz.core.util.c.g(getContext()) : mColors.get(i % mColors.size());

            float cx = ox + layout[i][0];
            float cy = oy + layout[i][1];
            float r = layout[i][2] * (0.45f + 0.55f * mAnimProgress);

            mBubblePaint.setColor(withAlpha(color, 228));
            canvas.drawCircle(cx, cy, r, mBubblePaint);

            if (mAnimProgress > 0.4f && r >= dp(18.0f)) {
                float nameSize = r >= dp(42.0f) ? sp(13.0f) : (r >= dp(28.0f) ? sp(11.0f) : sp(9.5f));
                float pctSize = r >= dp(42.0f) ? sp(11.5f) : (r >= dp(28.0f) ? sp(10.0f) : sp(8.8f));
                mNamePaint.setTextSize(nameSize);
                mPctPaint.setTextSize(pctSize);
                mNamePaint.setAlpha(245);
                mPctPaint.setAlpha(215);

                String cleanName = stripTrailingPercent(item.getLabel() != null ? item.getLabel() : "");
                float maxTextW = r * 1.68f;
                CharSequence ellipName = TextUtils.ellipsize(cleanName, mNamePaint, maxTextW, TextUtils.TruncateAt.END);
                String pctStr = String.format(Locale.US, "%.0f%%", ratio * 100.0f);

                canvas.drawText(ellipName, 0, ellipName.length(), cx, cy - dp(2.0f), mNamePaint);
                canvas.drawText(pctStr, cx, cy + pctSize + dp(1.5f), mPctPaint);
            }
        }
    }

    private float[][] buildLayout(int count, float w, float h) {
        float unit = Math.min(w * 0.42f, h * 0.46f);
        if (count == 1) {
            return new float[][]{{w * 0.50f, h * 0.50f, unit * 0.92f}};
        }
        if (count == 2) {
            return new float[][]{
                    {w * 0.37f, h * 0.50f, unit * 0.88f},
                    {w * 0.67f, h * 0.52f, unit * 0.64f}
            };
        }
        if (count == 3) {
            return new float[][]{
                    {w * 0.34f, h * 0.50f, unit * 0.86f},
                    {w * 0.64f, h * 0.35f, unit * 0.56f},
                    {w * 0.65f, h * 0.72f, unit * 0.45f}
            };
        }
        if (count == 4) {
            return new float[][]{
                    {w * 0.31f, h * 0.50f, unit * 0.84f},
                    {w * 0.59f, h * 0.34f, unit * 0.54f},
                    {w * 0.60f, h * 0.73f, unit * 0.43f},
                    {w * 0.79f, h * 0.54f, unit * 0.39f}
            };
        }
        // 5 items
        return new float[][]{
                {w * 0.30f, h * 0.50f, unit * 0.82f},
                {w * 0.57f, h * 0.34f, unit * 0.52f},
                {w * 0.58f, h * 0.74f, unit * 0.41f},
                {w * 0.78f, h * 0.62f, unit * 0.38f},
                {w * 0.77f, h * 0.26f, unit * 0.34f}
        };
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
