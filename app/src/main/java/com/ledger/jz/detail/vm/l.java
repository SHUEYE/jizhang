package com.ledger.jz.detail.vm;

import android.text.TextUtils;
import com.ledger.jz.entity.DetailEntity;
import com.ledger.jz.entity.DetailEntity_;
import com.ledger.jz.entity.DetailLinkEntity_;
import com.ledger.jz.entity.LocationEntity;
import com.ledger.jz.entity.LocationEntity_;
import io.objectbox.Property;
import io.objectbox.query.Query;
import io.objectbox.query.QueryBuilder;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class l implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ PreFragmentViewModel f1604a;

    public l(PreFragmentViewModel preFragmentViewModel) {
        this.f1604a = preFragmentViewModel;
    }
    public final void run() {
        QueryBuilder queryBuilderL = com.ledger.jz.core.db.h.n(DetailEntity.class).l();
        Property<DetailEntity> property = DetailEntity_.accountBookId;
        PreFragmentViewModel preFragmentViewModel = this.f1604a;
        queryBuilderL.equal(property, preFragmentViewModel.mBookId);
        queryBuilderL.equal(DetailEntity_.isDelete, false);
        queryBuilderL.equal(DetailEntity_.isPre, true);
        queryBuilderL.equal(DetailEntity_.detailType, preFragmentViewModel.mDetailType);
        if (preFragmentViewModel.mFilterModel != null && !preFragmentViewModel.mFilterModel.l()) {
            if (preFragmentViewModel.mFilterModel.c != -1.0d || preFragmentViewModel.mFilterModel.d != -1.0d) {
                double d = preFragmentViewModel.mFilterModel.d;
                if (preFragmentViewModel.mFilterModel.d == -1.0d) {
                    d = Double.MAX_VALUE;
                }
                queryBuilderL.between(DetailEntity_.amount, preFragmentViewModel.mFilterModel.c, d);
            }
            if (preFragmentViewModel.mFilterModel.f1455a != null || preFragmentViewModel.mFilterModel.f1456b != null) {
                if (preFragmentViewModel.mFilterModel.f1455a == null) {
                    queryBuilderL.lessOrEqual(DetailEntity_.time, preFragmentViewModel.mFilterModel.f1456b);
                } else if (preFragmentViewModel.mFilterModel.f1456b == null) {
                    queryBuilderL.greaterOrEqual(DetailEntity_.time, preFragmentViewModel.mFilterModel.f1455a);
                } else {
                    queryBuilderL.between(DetailEntity_.time, preFragmentViewModel.mFilterModel.f1455a, preFragmentViewModel.mFilterModel.f1456b);
                }
            }
            if (preFragmentViewModel.mFilterModel.g != null) {
                queryBuilderL.in(DetailEntity_.from, preFragmentViewModel.mFilterModel.g);
            }
            if (preFragmentViewModel.mFilterModel.f1459h != null) {
                queryBuilderL.in(DetailEntity_.itemTypeId, preFragmentViewModel.mFilterModel.f1459h);
            }
            if (preFragmentViewModel.mFilterModel.f1460i != null) {
                queryBuilderL.in(DetailEntity_.accountId, preFragmentViewModel.mFilterModel.f1460i);
                queryBuilderL.or();
                queryBuilderL.in(DetailEntity_.account2Id, preFragmentViewModel.mFilterModel.f1460i);
            }
            if (preFragmentViewModel.mFilterModel.f1463l != null) {
                queryBuilderL.in(DetailEntity_.shopId, preFragmentViewModel.mFilterModel.f1463l);
            }
            if (preFragmentViewModel.mFilterModel.f1465n != null) {
                queryBuilderL.in(DetailEntity_.currency, preFragmentViewModel.mFilterModel.f1465n);
            }
            if (preFragmentViewModel.mFilterModel.f1468q != null) {
                queryBuilderL.equal(DetailEntity_.isReimbursement, preFragmentViewModel.mFilterModel.k());
            }
            if (preFragmentViewModel.mFilterModel.f1474x) {
                Property<DetailEntity> property2 = DetailEntity_.img;
                queryBuilderL.notNull(property2);
                queryBuilderL.notEqual(property2, "{\"s\":[]}", QueryBuilder.StringOrder.CASE_SENSITIVE);
            }
            if (!TextUtils.isEmpty(preFragmentViewModel.mFilterModel.f1457e)) {
                for (String str : preFragmentViewModel.mFilterModel.f1457e.split(" ")) {
                    if (!TextUtils.isEmpty(str)) {
                        queryBuilderL.contains(DetailEntity_.remark, str, QueryBuilder.StringOrder.CASE_INSENSITIVE);
                    }
                }
            }
            if (!TextUtils.isEmpty(preFragmentViewModel.mFilterModel.v)) {
                QueryBuilder queryBuilderB = queryBuilderL.link(DetailEntity_.location);
                Property<LocationEntity> property3 = LocationEntity_.address;
                String str2 = preFragmentViewModel.mFilterModel.v;
                QueryBuilder.StringOrder stringOrder = QueryBuilder.StringOrder.CASE_INSENSITIVE;
                queryBuilderB.contains(property3, str2, stringOrder);
                queryBuilderB.or();
                queryBuilderB.contains(LocationEntity_.addressDetail, preFragmentViewModel.mFilterModel.v, stringOrder);
            }
            if (!TextUtils.isEmpty(preFragmentViewModel.mFilterModel.f1473w)) {
                queryBuilderL.link(DetailEntity_.link).contains(DetailLinkEntity_.name, preFragmentViewModel.mFilterModel.f1473w, QueryBuilder.StringOrder.CASE_INSENSITIVE);
            }
            if (preFragmentViewModel.mFilterModel.f1469r) {
                queryBuilderL.equal(DetailEntity_.isNotInclude, true);
            }
            if (preFragmentViewModel.mFilterModel.f1462k != null || preFragmentViewModel.mFilterModel.f1461j != null) {
                queryBuilderL.filter(new h(this, 1));
            }
        }
        queryBuilderL.order(DetailEntity_.time, 1);
        queryBuilderL.order(DetailEntity_.id, 1);
        Query queryD = queryBuilderL.build();
        List listR = queryD.find();
        queryD.close();
        if (!k0.a.C(listR)) {
            preFragmentViewModel.mLiveData.postValue(null);
            return;
        }
        Iterator it = listR.iterator();
        while (it.hasNext()) {
            ((DetailEntity) it.next()).z();
        }
        preFragmentViewModel.mLiveData.postValue(preFragmentViewModel.transformData(listR));
    }
}
