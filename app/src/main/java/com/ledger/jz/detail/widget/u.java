package com.ledger.jz.detail.widget;

import android.text.TextUtils;
import com.ledger.base.activity.BaseApplication;
import com.ledger.jz.entity.CommonRemarkEntity;
import com.ledger.jz.entity.CommonRemarkEntity_;
import com.ledger.jz.entity.DetailEntity;
import com.ledger.jz.entity.DetailEntity_;
import io.objectbox.Property;
import io.objectbox.query.Query;
import io.objectbox.query.QueryBuilder;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class u extends com.ledger.jz.core.db.a {
    public final /* synthetic */ DetailRemarkDialog d;

    public u(DetailRemarkDialog detailRemarkDialog) {
        this.d = detailRemarkDialog;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0075  */
    public final Object d(Object[] objArr) {
        ArrayList arrayList;
        String str = (objArr != null && objArr.length > 0 && objArr[0] != null) ? objArr[0].toString() : "";
        int i10 = this.d.mDetailType;
        if (com.ledger.jz.core.state.d.Z) {
            QueryBuilder queryBuilderL = com.ledger.jz.core.db.h.n(CommonRemarkEntity.class).l();
            queryBuilderL.order(CommonRemarkEntity_.order, 1);
            if (!TextUtils.isEmpty(str)) {
                for (String str2 : str.split(" ")) {
                    if (!TextUtils.isEmpty(str2)) {
                        queryBuilderL.contains(CommonRemarkEntity_.remark, str2, QueryBuilder.StringOrder.CASE_INSENSITIVE);
                    }
                }
                queryBuilderL.notEqual(CommonRemarkEntity_.remark, str, QueryBuilder.StringOrder.CASE_INSENSITIVE);
            }
            Query queryD = queryBuilderL.build();
            List listR = queryD.find();
            queryD.close();
            if (listR.isEmpty()) {
                arrayList = null;
            } else {
                arrayList = new ArrayList();
                Iterator it = listR.iterator();
                while (it.hasNext()) {
                    arrayList.add(((CommonRemarkEntity) it.next()).remark);
                }
            }
        } else {
            arrayList = null;
        }
        if (com.ledger.jz.core.state.d.X && (!TextUtils.isEmpty(str) || !com.ledger.jz.core.state.d.Y)) {
            QueryBuilder queryBuilderL2 = com.ledger.jz.core.db.h.n(DetailEntity.class).l();
            queryBuilderL2.equal(DetailEntity_.isDelete, false);
            if (i10 >= 0 && i10 <= 3) {
                queryBuilderL2.equal(DetailEntity_.detailType, i10);
            }
            if (TextUtils.isEmpty(str)) {
                queryBuilderL2.notIn(DetailEntity_.from, new int[]{3, 5, 7});
                Property<DetailEntity> property = DetailEntity_.remark;
                queryBuilderL2.notNull(property);
                queryBuilderL2.notEqual(property, "", QueryBuilder.StringOrder.CASE_INSENSITIVE);
            } else {
                for (String str3 : str.split(" ")) {
                    if (!TextUtils.isEmpty(str3)) {
                        queryBuilderL2.contains(DetailEntity_.remark, str3, QueryBuilder.StringOrder.CASE_INSENSITIVE);
                    }
                }
                queryBuilderL2.notEqual(DetailEntity_.remark, str, QueryBuilder.StringOrder.CASE_INSENSITIVE);
            }
            queryBuilderL2.order(DetailEntity_.id, 1);
            Query queryD2 = queryBuilderL2.build();
            List<DetailEntity> listS = queryD2.find(0L, 50L);
            queryD2.close();
            if (k0.a.C(listS)) {
                LinkedHashSet linkedHashSet = new LinkedHashSet();
                for (DetailEntity detailEntity : listS) {
                    String str4 = detailEntity.remark;
                    if (str4 != null) {
                        if (!str4.contains("可报销") || (!detailEntity.remark.contains("实际报销") && !detailEntity.remark.contains("分批报销"))) {
                            if ((!detailEntity.remark.contains("的应收款") && !detailEntity.remark.contains("的应付款")) || !detailEntity.remark.contains("年") || !detailEntity.remark.contains("月")) {
                                if (detailEntity.from != 2 || ((!detailEntity.remark.contains("银行") && !detailEntity.remark.contains("农信") && !detailEntity.remark.contains("信合") && !detailEntity.remark.contains("农金")) || (!detailEntity.remark.contains("【") && !detailEntity.remark.contains("[")))) {
                                }
                            }
                        }
                    }
                    linkedHashSet.add(detailEntity.remark);
                }
                ArrayList arrayList2 = new ArrayList(linkedHashSet);
                if (arrayList == null) {
                    return arrayList2;
                }
                arrayList.addAll(arrayList2);
            }
        }
        return arrayList;
    }
    public final void m(Object obj) {
        List list = (List) obj;
        boolean zB = k0.a.B(list);
        DetailRemarkDialog detailRemarkDialog = this.d;
        if (zB) {
            detailRemarkDialog.mBinding.cardHistory.setVisibility(8);
            return;
        }
        detailRemarkDialog.mBinding.cardHistory.setVisibility(0);
        com.ledger.jz.core.util.j.m(f1.b.j(BaseApplication.f1092a, Math.min(list.size() * 56, 224)), detailRemarkDialog.mBinding.rvHistory);
        if (detailRemarkDialog.mHistoryAdapter != null) {
            detailRemarkDialog.mHistoryAdapter.updateData(list);
            return;
        }
        detailRemarkDialog.mHistoryAdapter = new DetailRemarkDialog.HistoryAdapter(detailRemarkDialog.getContext(), list);
        detailRemarkDialog.mHistoryAdapter.setOnItemClickListener(new a2.a(22, this));
        detailRemarkDialog.mBinding.rvHistory.setAdapter(detailRemarkDialog.mHistoryAdapter);
    }
}
