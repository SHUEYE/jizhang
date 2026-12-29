package com.ledger.jz.core.db;

import com.ledger.jz.entity.AccountBookEntity;
import com.ledger.jz.entity.AccountBookEntity_;
import com.ledger.jz.entity.AccountEntity;
import com.ledger.jz.entity.AccountEntity_;
import com.ledger.jz.entity.DetailEntity;
import com.ledger.jz.entity.DetailEntity_;
import com.ledger.jz.entity.IdListConvert;
import io.objectbox.Property;
import io.objectbox.query.Query;
import io.objectbox.query.QueryBuilder;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class j implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AccountBookEntity f314a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean[] f315b;
    public final /* synthetic */ boolean[] c;

    public j(AccountBookEntity accountBookEntity, boolean[] zArr, boolean[] zArr2) {
        this.f314a = accountBookEntity;
        this.f315b = zArr;
        this.c = zArr2;
    }
    public final void run() {
        j8.a aVarN = h.n(DetailEntity.class);
        QueryBuilder queryBuilderL = aVarN.l();
        queryBuilderL.equal(DetailEntity_.isDelete, false);
        Property<DetailEntity> property = DetailEntity_.accountBookId;
        AccountBookEntity accountBookEntity = this.f314a;
        queryBuilderL.equal(property, accountBookEntity.id);
        Query queryD = queryBuilderL.build();
        List listR = queryD.find();
        queryD.close();
        if (k0.a.C(listR)) {
            this.f315b[0] = true;
            Iterator it = listR.iterator();
            while (it.hasNext()) {
                ((DetailEntity) it.next()).isDelete = true;
            }
            aVarN.k(listR);
        }
        QueryBuilder queryBuilderL2 = h.n(AccountEntity.class).l();
        queryBuilderL2.equal(AccountEntity_.isDelete, false);
        queryBuilderL2.equal(AccountEntity_.books, IdListConvert.getIdString(accountBookEntity.id), QueryBuilder.StringOrder.CASE_SENSITIVE);
        Query queryD2 = queryBuilderL2.build();
        List<AccountEntity> listR2 = queryD2.find();
        queryD2.close();
        if (k0.a.C(listR2)) {
            for (AccountEntity accountEntity : listR2) {
                accountEntity.isDelete = true;
                accountEntity.deleteState = 1;
            }
            h.n(AccountEntity.class).k(listR2);
        }
        QueryBuilder queryBuilderL3 = h.n(AccountEntity.class).l();
        queryBuilderL3.equal(AccountEntity_.isDelete, false);
        queryBuilderL3.contains(AccountEntity_.books, IdListConvert.getIdString(accountBookEntity.id), QueryBuilder.StringOrder.CASE_SENSITIVE);
        Query queryD3 = queryBuilderL3.build();
        List listR3 = queryD3.find();
        queryD3.close();
        if (k0.a.C(listR3)) {
            Iterator it2 = listR3.iterator();
            while (it2.hasNext()) {
                ((AccountEntity) it2.next()).books.remove(Long.valueOf(accountBookEntity.id));
            }
            h.n(AccountEntity.class).k(listR3);
        }
        QueryBuilder queryBuilderL4 = h.n(AccountBookEntity.class).l();
        queryBuilderL4.notEqual(AccountBookEntity_.id, accountBookEntity.id);
        queryBuilderL4.contains(AccountBookEntity_.chartBooks, IdListConvert.getIdString(accountBookEntity.id), QueryBuilder.StringOrder.CASE_SENSITIVE);
        Query queryD4 = queryBuilderL4.build();
        List<AccountBookEntity> listR4 = queryD4.find();
        queryD4.close();
        if (k0.a.C(listR4)) {
            for (AccountBookEntity accountBookEntity2 : listR4) {
                int iIndexOf = accountBookEntity2.chartBooks.indexOf(Long.valueOf(accountBookEntity.id));
                if (iIndexOf != -1) {
                    accountBookEntity2.chartBooks.remove(iIndexOf);
                }
                if (accountBookEntity2.chartBooks.isEmpty()) {
                    accountBookEntity2.chartBooks.add(Long.valueOf(accountBookEntity2.id));
                }
                if (com.ledger.jz.core.state.d.s().a().id == accountBookEntity2.id) {
                    com.ledger.jz.core.state.d.s().a().chartBooks = accountBookEntity2.chartBooks;
                    this.c[0] = true;
                }
            }
            h.n(AccountBookEntity.class).k(listR4);
        }
        accountBookEntity.isDelete = true;
        h.n(AccountBookEntity.class).j(accountBookEntity);
    }
}
