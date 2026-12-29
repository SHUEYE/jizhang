package com.ledger.jz.setting;

import android.view.MotionEvent;
import android.view.View;

/* JADX INFO: loaded from: classes3.dex */
public final class b0 implements View.OnTouchListener {
    public DetailActionSettingActivity _outer() { return this.f2099a._outer(); }

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ DetailActionSettingActivity.ViewHolder f2099a;

    public b0(DetailActionSettingActivity.ViewHolder viewHolder) {
        this.f2099a = viewHolder;
    }
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            o1.a.w(this.f2099a._outer(), 43, new a0(this), null, false);
        }
        return false;
    }
}
