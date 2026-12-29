package com.cxincx.jz.core.db;

import com.cxincx.jz.entity.BudgetItemEntity;
import com.cxincx.jz.entity.BudgetItemEntity_;
import com.cxincx.jz.entity.DetailEntity;
import com.cxincx.jz.entity.DetailEntity_;
import io.objectbox.query.Query;
import io.objectbox.query.QueryBuilder;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public abstract class c {
    public static void a() {
        QueryBuilder queryBuilderL = h.n(BudgetItemEntity.class).l();
        queryBuilderL.isNull(BudgetItemEntity_.detailType);
        Query queryD = queryBuilderL.build();
        List listR = queryD.find();
        queryD.close();
        if (k0.a.C(listR)) {
            Iterator it = listR.iterator();
            while (it.hasNext()) {
                ((BudgetItemEntity) it.next()).detailType = 0;
            }
            h.n(BudgetItemEntity.class).k(listR);
            j7.c.a("Database4000UpdateFixUtil fixBudget detailType " + listR.size());
        }
    }

    public static void b() {
        QueryBuilder queryBuilderL = h.n(DetailEntity.class).l();
        queryBuilderL.startsWith(DetailEntity_.remark, "[周期]", QueryBuilder.StringOrder.CASE_SENSITIVE);
        Query queryD = queryBuilderL.build();
        List<DetailEntity> listR = queryD.find();
        queryD.close();
        if (k0.a.C(listR)) {
            for (DetailEntity detailEntity : listR) {
                detailEntity.remark = detailEntity.remark.replaceFirst("\\[周期\\]", "");
            }
            h.n(DetailEntity.class).k(listR);
            j7.c.a("Database4000UpdateFixUtil fixCycleRemark " + listR.size());
        }
    }
}
