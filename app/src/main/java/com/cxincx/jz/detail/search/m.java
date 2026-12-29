package com.cxincx.jz.detail.search;

import com.cxincx.jz.entity.CommonFilterEntity;

/* JADX INFO: loaded from: classes3.dex */
public final class m implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ CommonFilterEntity f1446a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ n f1447b;

    public m(n nVar, CommonFilterEntity commonFilterEntity) {
        this.f1447b = nVar;
        this.f1446a = commonFilterEntity;
    }

    /* JADX DEBUG: Class process forced to load method for inline: com.cxincx.jz.detail.search.SearchFilterActivity.m(com.cxincx.jz.detail.search.SearchFilterActivity, com.cxincx.jz.entity.CommonFilterEntity):void */
    public final void run() {
        this.f1447b.f1448a.saveCommon(this.f1446a);
    }
}
