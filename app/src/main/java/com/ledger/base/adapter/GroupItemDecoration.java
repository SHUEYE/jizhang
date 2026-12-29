package com.ledger.base.adapter;

import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.View;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: classes3.dex */
public class GroupItemDecoration extends RecyclerView.ItemDecoration {
    public GroupRecyclerAdapter mAdapter;
    public Drawable mChildDivider;
    public Drawable mGroupDivider;
    public Drawable mTitleDivider;
    public boolean mFirstDividerEnabled = true;
    public final Rect mBounds = new Rect();

    public GroupItemDecoration(GroupRecyclerAdapter groupRecyclerAdapter) {
        this.mAdapter = groupRecyclerAdapter;
    }

    @Nullable
    public Drawable getDividerDrawable(int i10) {
        int i11 = g.f1101a[this.mAdapter.getItemType(i10).ordinal()];
        if (i11 == 1) {
            return this.mGroupDivider;
        }
        if (i11 == 2) {
            return this.mTitleDivider;
        }
        if (i11 != 3) {
            return null;
        }
        return this.mChildDivider;
    }
    public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.State state) {
        int viewLayoutPosition = ((RecyclerView.LayoutParams) view.getLayoutParams()).getViewLayoutPosition();
        if (this.mFirstDividerEnabled || viewLayoutPosition != 0) {
            Drawable dividerDrawable = getDividerDrawable(viewLayoutPosition);
            if (dividerDrawable != null) {
                rect.top = dividerDrawable.getIntrinsicHeight();
            }
            view.setTag(n2.d.item_divider, dividerDrawable);
        }
    }
    public void onDraw(Canvas canvas, RecyclerView recyclerView, RecyclerView.State state) {
        int width;
        int paddingLeft;
        if (recyclerView.getLayoutManager() == null) {
            return;
        }
        canvas.save();
        if (recyclerView.getClipToPadding()) {
            paddingLeft = recyclerView.getPaddingLeft();
            width = recyclerView.getWidth() - recyclerView.getPaddingRight();
            canvas.clipRect(paddingLeft, recyclerView.getPaddingTop(), width, recyclerView.getHeight() - recyclerView.getPaddingBottom());
        } else {
            width = recyclerView.getWidth();
            paddingLeft = 0;
        }
        int childCount = recyclerView.getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = recyclerView.getChildAt(i10);
            recyclerView.getDecoratedBoundsWithMargins(childAt, this.mBounds);
            Object tag = childAt.getTag(n2.d.item_divider);
            if (tag != null && (tag instanceof Drawable)) {
                Drawable drawable = (Drawable) tag;
                drawable.setBounds(paddingLeft, Math.round(childAt.getTranslationX()) + this.mBounds.top, width, drawable.getIntrinsicHeight() + this.mBounds.top);
                drawable.draw(canvas);
            }
        }
        canvas.restore();
    }
    public void onDrawOver(Canvas canvas, RecyclerView recyclerView, RecyclerView.State state) {
        super.onDrawOver(canvas, recyclerView, state);
    }

    public void setChildDivider(Drawable drawable) {
        this.mChildDivider = drawable;
    }

    public void setFirstDividerEnabled(boolean z4) {
        this.mFirstDividerEnabled = z4;
    }

    public void setGroupDivider(Drawable drawable) {
        this.mGroupDivider = drawable;
    }

    public void setTitleDivider(Drawable drawable) {
        this.mTitleDivider = drawable;
    }
}
