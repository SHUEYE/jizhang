package com.cxincx.jz.book;

import com.cxincx.jz.entity.AccountBookEntity;

/* JADX INFO: loaded from: classes3.dex */
public final class j implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AccountBookEntity f1258a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ k f1259b;

    public j(k kVar, AccountBookEntity accountBookEntity) {
        this.f1259b = kVar;
        this.f1258a = accountBookEntity;
    }
    public final void run() {
        this.f1259b._outer().changeBook(this.f1258a.id);
    }
}
