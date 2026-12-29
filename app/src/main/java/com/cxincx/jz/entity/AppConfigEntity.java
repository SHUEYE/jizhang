package com.cxincx.jz.entity;

import io.objectbox.annotation.Entity;
import io.objectbox.query.Query;
import io.objectbox.query.QueryBuilder;

/* JADX INFO: loaded from: classes3.dex */
@Entity
public class AppConfigEntity {
    public long id;
    public String key;
    public String value;

    public static boolean a(String str, boolean z4) {
        return Boolean.parseBoolean(c(str, String.valueOf(z4)));
    }

    public static int b(String str, int i10) {
        return Integer.parseInt(c(str, String.valueOf(i10)));
    }

    public static String c(String str, String str2) {
        String str3;
        QueryBuilder queryBuilderL = com.cxincx.jz.core.db.h.n(AppConfigEntity.class).l();
        queryBuilderL.equal(AppConfigEntity_.key, str, QueryBuilder.StringOrder.CASE_SENSITIVE);
        Query queryD = queryBuilderL.build();
        AppConfigEntity appConfigEntity = (AppConfigEntity) queryD.findFirst();
        queryD.close();
        return (appConfigEntity == null || (str3 = appConfigEntity.value) == null) ? str2 : str3;
    }

    public static void d(Object obj, String str) {
        QueryBuilder queryBuilderL = com.cxincx.jz.core.db.h.n(AppConfigEntity.class).l();
        queryBuilderL.equal(AppConfigEntity_.key, str, QueryBuilder.StringOrder.CASE_SENSITIVE);
        Query queryD = queryBuilderL.build();
        AppConfigEntity appConfigEntity = (AppConfigEntity) queryD.findFirst();
        queryD.close();
        if (appConfigEntity == null) {
            appConfigEntity = new AppConfigEntity();
            appConfigEntity.key = str;
        }
        if (obj == null) {
            appConfigEntity.value = null;
        } else {
            appConfigEntity.value = String.valueOf(obj);
        }
        com.cxincx.jz.core.db.h.n(AppConfigEntity.class).j(appConfigEntity);
    }
}
