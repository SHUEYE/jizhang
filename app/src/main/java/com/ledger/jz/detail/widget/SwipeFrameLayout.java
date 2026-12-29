package com.ledger.jz.detail.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public class SwipeFrameLayout extends FrameLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public w f1630a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f1631b;
    public float c;
    public boolean d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f1632e;

    public SwipeFrameLayout(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.d = false;
        this.f1632e = false;
        setClickable(true);
        setFocusable(true);
    }

    public SwipeFrameLayout(@NonNull Context context, @Nullable AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.d = false;
        this.f1632e = false;
        setClickable(true);
        setFocusable(true);
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0060  */
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (!this.f1632e) {
            int actionMasked = motionEvent.getActionMasked();
            if (actionMasked == 0) {
                this.f1631b = motionEvent.getX();
                this.c = motionEvent.getY();
                this.d = true;
                this.f1632e = false;
                getParent().requestDisallowInterceptTouchEvent(true);
            } else if (actionMasked == 1) {
                this.d = false;
                this.f1632e = false;
                getParent().requestDisallowInterceptTouchEvent(false);
            } else if (actionMasked != 2) {
                if (actionMasked == 3) {
                    this.d = false;
                    this.f1632e = false;
                    getParent().requestDisallowInterceptTouchEvent(false);
                }
            } else if (this.d) {
                float x2 = motionEvent.getX() - this.f1631b;
                float y3 = motionEvent.getY() - this.c;
                float fAbs = Math.abs(x2);
                float fAbs2 = Math.abs(y3);
                if (fAbs > 100.0f && fAbs > fAbs2 && Math.toDegrees(Math.atan2(fAbs2, fAbs)) < 30.0d) {
                    this.f1632e = true;
                    this.d = false;
                    w wVar = this.f1630a;
                    if (wVar != null) {
                        if (x2 > 0.0f) {
                            wVar.c();
                            return true;
                        }
                        wVar.e();
                    }
                }
            }
            return super.onInterceptTouchEvent(motionEvent);
        }
        return true;
    }
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getActionMasked() == 1 || motionEvent.getActionMasked() == 3) {
            this.d = false;
            this.f1632e = false;
            getParent().requestDisallowInterceptTouchEvent(false);
        }
        if (this.f1632e) {
            return true;
        }
        return super.onTouchEvent(motionEvent);
    }

    public void setOnSwipeListener(w wVar) {
        this.f1630a = wVar;
    }
}
