package com.ledger.jz.core.db;

import com.ledger.jz.entity.DetailEntity;
import com.ledger.jz.entity.DetailEntity_;
import com.ledger.jz.entity.ItemTypeEntity;
import com.ledger.jz.entity.ItemTypeEntity_;
import io.objectbox.query.Query;
import io.objectbox.query.QueryBuilder;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class g implements Runnable {
    public final void run() {
        QueryBuilder queryBuilderL = h.n(ItemTypeEntity.class).l();
        queryBuilderL.equal(ItemTypeEntity_.detailType, 2L);
        queryBuilderL.equal(ItemTypeEntity_.name, "信用卡还款", QueryBuilder.StringOrder.CASE_SENSITIVE);
        List listR = queryBuilderL.build().find();
        if (k0.a.C(listR)) {
            Iterator it = listR.iterator();
            while (it.hasNext()) {
                ((ItemTypeEntity) it.next()).name = "信用还款";
            }
            h.n(ItemTypeEntity.class).k(listR);
        }
        QueryBuilder queryBuilderL2 = h.n(DetailEntity.class).l();
        queryBuilderL2.equal(DetailEntity_.detailType, 2L);
        queryBuilderL2.equal(DetailEntity_.itemTypeName, "信用卡还款", QueryBuilder.StringOrder.CASE_SENSITIVE);
        Query queryD = queryBuilderL2.build();
        List listR2 = queryD.find();
        queryD.close();
        if (k0.a.C(listR2)) {
            Iterator it2 = listR2.iterator();
            while (it2.hasNext()) {
                ((DetailEntity) it2.next()).itemTypeName = "信用还款";
            }
            h.n(DetailEntity.class).k(listR2);
        }
    }
}
