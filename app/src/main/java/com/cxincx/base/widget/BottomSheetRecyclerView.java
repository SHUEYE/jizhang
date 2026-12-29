package com.cxincx.base.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.yanzhenjie.recyclerview.SwipeRecyclerView;

/* JADX INFO: loaded from: classes3.dex */
public class BottomSheetRecyclerView extends SwipeRecyclerView {
    public int currentCount;
    public int interceptCount;
    public boolean isFromActivity;
    public int itemHeightDp;
    public boolean needIntercept;

    public BottomSheetRecyclerView(Context context) {
        super(context);
        this.needIntercept = false;
        this.interceptCount = -1;
    }

    public BottomSheetRecyclerView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.needIntercept = false;
        this.interceptCount = -1;
    }

    public BottomSheetRecyclerView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.needIntercept = false;
        this.interceptCount = -1;
    }
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (this.currentCount > this.interceptCount && this.needIntercept) {
            getParent().getParent().getParent().getParent().getParent().requestDisallowInterceptTouchEvent(true);
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public void setCurrentCount(int i10) {
        this.currentCount = i10;
    }

    public void setLayoutManager(BottomSheetDialog bottomSheetDialog, RecyclerView.LayoutManager layoutManager, int i10, boolean z4) {
        setLayoutManager(layoutManager);
        this.isFromActivity = z4;
        this.itemHeightDp = i10;
        bottomSheetDialog.getBehavior().addBottomSheetCallback(new a(this));
        updateInterceptCount();
    }

    public void updateInterceptCount() {
        post(new a8.c(15, this));
    }
}
