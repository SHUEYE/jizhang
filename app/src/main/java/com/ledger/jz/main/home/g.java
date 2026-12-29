package com.ledger.jz.main.home;

/* JADX INFO: loaded from: classes3.dex */
public final class g implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2001a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ HomeFragment f2002b;

    public /* synthetic */ g(HomeFragment homeFragment, int i10) {
        this.f2001a = i10;
        this.f2002b = homeFragment;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v2, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r0v5, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    public final void run() {
        switch (this.f2001a) {
            case 0:
                ((HomeViewModel) this.f2002b.getViewModel()).loadRecentList();
                break;
            default:
                ((HomeViewModel) this.f2002b.getViewModel()).loadRecentList();
                break;
        }
    }
}
