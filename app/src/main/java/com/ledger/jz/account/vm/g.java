package com.ledger.jz.account.vm;

import com.ledger.jz.entity.DetailEntity;
import com.ledger.jz.entity.DetailEntity_;
import io.objectbox.Property;
import io.objectbox.query.Query;
import io.objectbox.query.QueryBuilder;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class g implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1213a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ AccountDetailViewModel f1214b;

    public /* synthetic */ g(AccountDetailViewModel accountDetailViewModel, int i10) {
        this.f1213a = i10;
        this.f1214b = accountDetailViewModel;
    }
    public final void run() {
        switch (this.f1213a) {
            case 0:
                AccountDetailViewModel accountDetailViewModel = this.f1214b;
                accountDetailViewModel.mAccountEntity.i();
                QueryBuilder queryBuilderL = com.ledger.jz.core.db.h.n(DetailEntity.class).l();
                queryBuilderL.equal(DetailEntity_.isDelete, false);
                Property<DetailEntity> property = DetailEntity_.isPre;
                e.d(queryBuilderL, property, false, property);
                queryBuilderL.equal(DetailEntity_.accountId, accountDetailViewModel.mAccountEntity.id);
                queryBuilderL.or();
                queryBuilderL.equal(DetailEntity_.account2Id, accountDetailViewModel.mAccountEntity.id);
                queryBuilderL.filter(obj -> new a2.a(7, this).b(obj));
                queryBuilderL.order(DetailEntity_.time, 1);
                queryBuilderL.order(DetailEntity_.id, 1);
                Query queryD = queryBuilderL.build();
                List listR = queryD.find();
                queryD.close();
                accountDetailViewModel.mAccountEntity.j();
                accountDetailViewModel.mCreditFeeInfo = accountDetailViewModel.mAccountEntity.s();
                accountDetailViewModel.mDetailList.postValue(accountDetailViewModel.transformData(listR));
                break;
            default:
                AccountDetailViewModel accountDetailViewModel2 = this.f1214b;
                accountDetailViewModel2.mCreditFeeInfo = accountDetailViewModel2.mAccountEntity.s();
                accountDetailViewModel2.mCreditFeeInfoLiveData.postValue(accountDetailViewModel2.mCreditFeeInfo);
                break;
        }
    }
}
