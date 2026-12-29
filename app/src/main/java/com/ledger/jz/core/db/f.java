package com.ledger.jz.core.db;

import com.ledger.jz.entity.DetailEntity;
import com.ledger.jz.entity.DetailEntity_;
import com.ledger.jz.entity.ItemTypeEntity;
import com.ledger.jz.entity.ItemTypeEntity_;
import io.objectbox.Property;
import io.objectbox.query.Query;
import io.objectbox.query.QueryBuilder;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class f implements Runnable {
    public final void run() {
        QueryBuilder queryBuilderL = h.n(DetailEntity.class).l();
        queryBuilderL.equal(DetailEntity_.detailType, 2L);
        Property<DetailEntity> property = DetailEntity_.itemTypeName;
        QueryBuilder.StringOrder stringOrder = QueryBuilder.StringOrder.CASE_SENSITIVE;
        queryBuilderL.equal(property, "存钱", stringOrder);
        queryBuilderL.or();
        queryBuilderL.equal(property, "取钱", stringOrder);
        Query queryD = queryBuilderL.build();
        List<DetailEntity> listR = queryD.find();
        queryD.close();
        if (k0.a.C(listR)) {
            for (DetailEntity detailEntity : listR) {
                ItemTypeEntity itemTypeEntityU = q.u("账户互转", 2, false, detailEntity.accountBook.getTargetId(), null);
                if (itemTypeEntityU != null) {
                    detailEntity.itemType.setTarget(itemTypeEntityU);
                    detailEntity.type.setTarget(itemTypeEntityU.type.getTarget());
                    detailEntity.A();
                }
            }
        }
        QueryBuilder queryBuilderL2 = h.n(ItemTypeEntity.class).l();
        queryBuilderL2.equal(ItemTypeEntity_.detailType, 2L);
        queryBuilderL2.equal(ItemTypeEntity_.name, "取钱", QueryBuilder.StringOrder.CASE_SENSITIVE);
        Query queryD2 = queryBuilderL2.build();
        List listR2 = queryD2.find();
        if (k0.a.C(listR2)) {
            Iterator it = listR2.iterator();
            while (it.hasNext()) {
                ((ItemTypeEntity) it.next()).name = "理财买入";
            }
            h.n(ItemTypeEntity.class).k(listR2);
        }
        queryD2.setParameter(ItemTypeEntity_.name, "存钱");
        List listR3 = queryD2.find();
        queryD2.close();
        if (k0.a.C(listR3)) {
            Iterator it2 = listR3.iterator();
            while (it2.hasNext()) {
                ((ItemTypeEntity) it2.next()).name = "理财赎回";
            }
            h.n(ItemTypeEntity.class).k(listR3);
        }
    }
}
