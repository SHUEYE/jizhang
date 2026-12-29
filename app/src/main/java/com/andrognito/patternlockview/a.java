package com.andrognito.patternlockview;

/* JADX INFO: loaded from: classes3.dex */
public final class a implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ f f731a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ PatternLockView f732b;

    public a(PatternLockView patternLockView, f fVar) {
        this.f732b = patternLockView;
        this.f731a = fVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        PatternLockView patternLockView = this.f732b;
        patternLockView.j(patternLockView.f712l, patternLockView.f711k, patternLockView.f713m, patternLockView.F, this.f731a, null);
    }
}
