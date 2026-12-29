package com.ledger.jz.book;

import com.ledger.jz.book.vm.BookEditViewModel;

/* JADX INFO: loaded from: classes3.dex */
public final class c implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1248a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f1249b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ BookEditActivity d;

    public /* synthetic */ c(BookEditActivity bookEditActivity, String str, boolean z4, int i10) {
        this.f1248a = i10;
        this.d = bookEditActivity;
        this.f1249b = str;
        this.c = z4;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v2, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    public final void run() {
        switch (this.f1248a) {
            case 0:
                ((BookEditViewModel) this.d.getViewModel()).save(this.f1249b, this.c);
                break;
            default:
                this.d.saveAndClose(new a8.c(29, this), true);
                break;
        }
    }
}
