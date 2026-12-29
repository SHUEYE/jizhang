package com.cxincx.jz.entity;

import io.objectbox.annotation.Entity;
import io.objectbox.query.Query;
import io.objectbox.query.QueryBuilder;

/* JADX INFO: loaded from: classes3.dex */
@Entity
public class DbFixEntity {
    public boolean fix;
    public long id;
    public String key;

    public static boolean a(String str) {
        QueryBuilder queryBuilderL = com.cxincx.jz.core.db.h.n(DbFixEntity.class).l();
        queryBuilderL.equal(DbFixEntity_.key, str, QueryBuilder.StringOrder.CASE_SENSITIVE);
        Query queryD = queryBuilderL.build();
        DbFixEntity dbFixEntity = (DbFixEntity) queryD.findFirst();
        queryD.close();
        return dbFixEntity != null && dbFixEntity.fix;
    }

    public static void b(String str) {
        QueryBuilder queryBuilderL = com.cxincx.jz.core.db.h.n(DbFixEntity.class).l();
        queryBuilderL.equal(DbFixEntity_.key, str, QueryBuilder.StringOrder.CASE_SENSITIVE);
        Query queryD = queryBuilderL.build();
        DbFixEntity dbFixEntity = (DbFixEntity) queryD.findFirst();
        queryD.close();
        if (dbFixEntity == null) {
            dbFixEntity = new DbFixEntity();
            dbFixEntity.key = str;
        }
        dbFixEntity.fix = true;
        com.cxincx.jz.core.db.h.n(DbFixEntity.class).j(dbFixEntity);
    }
}
