package com.rd.animation.type;

import android.animation.Animator;
import android.animation.ValueAnimator;

/* JADX INFO: loaded from: classes4.dex */
public abstract class a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final k7.b f4147b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f4146a = 350;
    public Animator c = a();

    public a(k7.b bVar) {
        this.f4147b = bVar;
    }

    public abstract Animator a();

    public final void b(long j3) {
        this.f4146a = j3;
        Animator animator = this.c;
        if (animator instanceof ValueAnimator) {
            animator.setDuration(j3);
        }
    }

    public final void c() {
        Animator animator = this.c;
        if (animator == null || animator.isRunning()) {
            return;
        }
        this.c.start();
    }
}
