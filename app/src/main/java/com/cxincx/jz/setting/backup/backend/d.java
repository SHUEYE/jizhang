package com.cxincx.jz.setting.backup.backend;

import com.cxincx.jz.entity.AccountBookEntity;
import com.cxincx.jz.entity.AccountBookEntity_;
import com.cxincx.jz.entity.AccountEntity;
import com.cxincx.jz.entity.AccountEntity_;
import com.cxincx.jz.entity.BudgetItemEntity;
import com.cxincx.jz.entity.BudgetItemEntity_;
import com.cxincx.jz.entity.CycleEntity;
import com.cxincx.jz.entity.CycleEntity_;
import com.cxincx.jz.entity.DetailEntity;
import com.cxincx.jz.entity.DetailEntity_;
import com.cxincx.jz.entity.ItemTypeEntity;
import com.cxincx.jz.entity.ItemTypeEntity_;
import com.cxincx.jz.entity.MemberEntity;
import com.cxincx.jz.entity.MemberEntity_;
import com.cxincx.jz.entity.ShopEntity;
import com.cxincx.jz.entity.ShopEntity_;
import com.cxincx.jz.entity.TypeEntity;
import com.cxincx.jz.entity.TypeEntity_;
import io.objectbox.Property;
import io.objectbox.query.Query;
import io.objectbox.query.QueryBuilder;

/* JADX INFO: loaded from: classes3.dex */
public abstract class d {
    public static boolean a(String str) {
        QueryBuilder queryBuilderL = com.cxincx.jz.core.db.h.n(DetailEntity.class).l();
        Property<DetailEntity> property = DetailEntity_.img;
        QueryBuilder.StringOrder stringOrder = QueryBuilder.StringOrder.CASE_SENSITIVE;
        queryBuilderL.contains(property, str, stringOrder);
        Query queryD = queryBuilderL.build();
        boolean z4 = queryD.count() > 0;
        queryD.close();
        if (!z4) {
            QueryBuilder queryBuilderL2 = com.cxincx.jz.core.db.h.n(ItemTypeEntity.class).l();
            queryBuilderL2.equal(ItemTypeEntity_.icon, str, stringOrder);
            Query queryD2 = queryBuilderL2.build();
            boolean z7 = queryD2.count() > 0;
            queryD2.close();
            if (!z7) {
                QueryBuilder queryBuilderL3 = com.cxincx.jz.core.db.h.n(TypeEntity.class).l();
                queryBuilderL3.equal(TypeEntity_.icon, str, stringOrder);
                Query queryD3 = queryBuilderL3.build();
                boolean z10 = queryD3.count() > 0;
                queryD3.close();
                if (!z10) {
                    QueryBuilder queryBuilderL4 = com.cxincx.jz.core.db.h.n(AccountEntity.class).l();
                    queryBuilderL4.equal(AccountEntity_.icon, str, stringOrder);
                    Query queryD4 = queryBuilderL4.build();
                    boolean z11 = queryD4.count() > 0;
                    queryD4.close();
                    if (!z11) {
                        QueryBuilder queryBuilderL5 = com.cxincx.jz.core.db.h.n(AccountBookEntity.class).l();
                        queryBuilderL5.equal(AccountBookEntity_.icon, str, stringOrder);
                        Query queryD5 = queryBuilderL5.build();
                        boolean z12 = queryD5.count() > 0;
                        queryD5.close();
                        if (!z12) {
                            QueryBuilder queryBuilderL6 = com.cxincx.jz.core.db.h.n(BudgetItemEntity.class).l();
                            queryBuilderL6.equal(BudgetItemEntity_.icon, str, stringOrder);
                            Query queryD6 = queryBuilderL6.build();
                            boolean z13 = queryD6.count() > 0;
                            queryD6.close();
                            if (!z13) {
                                QueryBuilder queryBuilderL7 = com.cxincx.jz.core.db.h.n(CycleEntity.class).l();
                                queryBuilderL7.contains(CycleEntity_.data, str, stringOrder);
                                Query queryD7 = queryBuilderL7.build();
                                boolean z14 = queryD7.count() > 0;
                                queryD7.close();
                                if (!z14) {
                                    QueryBuilder queryBuilderL8 = com.cxincx.jz.core.db.h.n(MemberEntity.class).l();
                                    queryBuilderL8.equal(MemberEntity_.icon, str, stringOrder);
                                    Query queryD8 = queryBuilderL8.build();
                                    boolean z15 = queryD8.count() > 0;
                                    queryD8.close();
                                    if (!z15) {
                                        QueryBuilder queryBuilderL9 = com.cxincx.jz.core.db.h.n(ShopEntity.class).l();
                                        queryBuilderL9.equal(ShopEntity_.icon, str, stringOrder);
                                        Query queryD9 = queryBuilderL9.build();
                                        boolean z16 = queryD9.count() > 0;
                                        queryD9.close();
                                        if (!z16) {
                                            return false;
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        return true;
    }
}
