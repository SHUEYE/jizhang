package com.cxincx.jz.core.db;

import com.cxincx.jz.entity.AccountEntity;
import com.cxincx.jz.entity.AccountEntity_;
import com.cxincx.jz.entity.DetailEntity;
import io.objectbox.query.Query;
import io.objectbox.query.QueryBuilder;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class n implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ long f322a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Date f323b;
    public final /* synthetic */ Date c;
    public final /* synthetic */ com.cxincx.jz.account.vm.k d;

    public n(long j3, Date date, Date date2, com.cxincx.jz.account.vm.k kVar) {
        this.f322a = j3;
        this.f323b = date;
        this.c = date2;
        this.d = kVar;
    }
    public final void run() {
        com.cxincx.jz.account.vm.k kVar;
        Date date;
        Date date2;
        QueryBuilder queryBuilderL = h.n(AccountEntity.class).l();
        queryBuilderL.equal(AccountEntity_.isDelete, false);
        queryBuilderL.equal(AccountEntity_.isRecordNetAssets, true);
        q.a(queryBuilderL, this.f322a);
        Query queryD = queryBuilderL.build();
        List listR = queryD.find();
        queryD.close();
        j8.a aVarN = h.n(DetailEntity.class);
        ArrayList arrayList = new ArrayList();
        Iterator it = listR.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            kVar = this.d;
            date = this.c;
            date2 = this.f323b;
            if (!zHasNext) {
                break;
            }
            AccountEntity accountEntity = (AccountEntity) it.next();
            arrayList.add(Long.valueOf(accountEntity.id));
            accountEntity.f(aVarN, date2, date, true);
            int i10 = accountEntity.type;
            if (i10 == 2) {
                kVar.f1230b = (accountEntity.balance * (-1.0d)) + kVar.f1230b;
            } else if (i10 == 7) {
                double d = accountEntity.balance;
                if (d >= 0.0d) {
                    kVar.f1229a += d;
                } else {
                    kVar.f1230b = (d * (-1.0d)) + kVar.f1230b;
                }
            } else {
                kVar.f1229a += accountEntity.balance;
            }
        }
        if (!com.cxincx.jz.core.state.d.s().bxNotInclude) {
            kVar.f1229a += q.k(k0.a.H(arrayList), date2, date).f327b;
        }
        kVar.c = kVar.f1229a - kVar.f1230b;
    }
}
