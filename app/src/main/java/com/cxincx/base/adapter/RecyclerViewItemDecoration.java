package com.cxincx.base.adapter;

import android.graphics.Canvas;
import android.graphics.DashPathEffect;
import android.graphics.Paint;
import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: classes3.dex */
public class RecyclerViewItemDecoration extends RecyclerView.ItemDecoration {
    public int mHeight;
    public boolean mIsStroke;
    public int mLPadding;
    public Paint mPaint;
    public int mRPadding;
    public int mStrokeWidth;

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x0007: CONSTRUCTOR (r8v0 int), (0 int), (0 int), (0 int), false, (0 int) A[MD:(int, int, int, int, boolean, int):void (m)] call: com.cxincx.base.adapter.RecyclerViewItemDecoration.<init>(int, int, int, int, boolean, int):void type: THIS */
    public /* synthetic */ RecyclerViewItemDecoration(int i10) {
        this(i10, 0, 0, 0, false, 0);
    }

    public RecyclerViewItemDecoration(int i10, int i11, int i12, int i13, boolean z4, int i14) {
        this.mHeight = i10;
        this.mLPadding = i11;
        this.mRPadding = i12;
        this.mIsStroke = z4;
        this.mStrokeWidth = i14;
        Paint paint = new Paint();
        this.mPaint = paint;
        paint.setColor(i13);
        if (this.mIsStroke) {
            this.mPaint.setStyle(Paint.Style.STROKE);
            this.mPaint.setAntiAlias(true);
            this.mPaint.setStrokeWidth(this.mHeight);
            Paint paint2 = this.mPaint;
            int i15 = this.mStrokeWidth;
            paint2.setPathEffect(new DashPathEffect(new float[]{i15, i15}, 0.0f));
        }
    }
    public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.State state) {
        rect.set(0, 0, 0, this.mHeight);
    }
    public void onDrawOver(Canvas canvas, RecyclerView recyclerView, RecyclerView.State state) {
        int childCount = recyclerView.getChildCount();
        for (int i10 = 0; i10 < childCount - 1; i10++) {
            View childAt = recyclerView.getChildAt(i10);
            int bottom = childAt.getBottom();
            int i11 = this.mHeight + bottom;
            int left = childAt.getLeft() + this.mLPadding;
            int right = childAt.getRight() - this.mRPadding;
            canvas.save();
            canvas.drawRect(left, bottom, right, i11, this.mPaint);
            canvas.restore();
        }
    }
}
