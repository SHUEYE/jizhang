package com.cxincx.jz.account.vm;

import com.cxincx.jz.core.db.m;
import com.cxincx.jz.entity.AccountEntity;
import com.cxincx.jz.entity.DetailEntity;
import com.cxincx.jz.entity.DetailEntity_;
import io.objectbox.query.Query;
import io.objectbox.query.QueryBuilder;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class i implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f1217a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f1218b;
    public final /* synthetic */ String c;
    public final /* synthetic */ boolean d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f1219e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f1220f;
    public final /* synthetic */ int g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ double f1221h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ boolean f1222i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ double f1223j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ boolean f1224k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ boolean[] f1225l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ AccountEditViewModel f1226m;

    public i(AccountEditViewModel accountEditViewModel, String str, String str2, String str3, boolean z4, boolean z7, String str4, int i10, double d, boolean z10, double d7, boolean z11, boolean[] zArr) {
        this.f1226m = accountEditViewModel;
        this.f1217a = str;
        this.f1218b = str2;
        this.c = str3;
        this.d = z4;
        this.f1219e = z7;
        this.f1220f = str4;
        this.g = i10;
        this.f1221h = d;
        this.f1222i = z10;
        this.f1223j = d7;
        this.f1224k = z11;
        this.f1225l = zArr;
    }
    public final void run() {
        AccountEditViewModel accountEditViewModel = this.f1226m;
        accountEditViewModel.entity.name = this.f1217a;
        accountEditViewModel.entity.remark = this.f1218b;
        accountEditViewModel.entity.cardNum = this.c;
        accountEditViewModel.entity.isRecordNetAssets = this.d;
        accountEditViewModel.entity.isNotRanking = this.f1219e;
        accountEditViewModel.entity.otherInfo = this.f1220f;
        accountEditViewModel.entity.hideType = this.g;
        int i10 = accountEditViewModel.entity.type;
        double dA = this.f1223j;
        if (i10 == 2) {
            accountEditViewModel.entity.limit = this.f1221h;
            accountEditViewModel.entity.isInclude = this.f1222i;
            dA = com.cxincx.jz.core.util.d.A(dA * (-1.0d));
        }
        if (accountEditViewModel.entity.hideType == 1) {
            accountEditViewModel.entity.isHide = com.cxincx.jz.core.util.d.h(dA, 0.0d);
        } else {
            accountEditViewModel.entity.isHide = this.f1224k;
        }
        j7.c.a("set account hide " + accountEditViewModel.entity.isHide);
        com.cxincx.jz.core.db.h.n(AccountEntity.class).j(accountEditViewModel.entity);
        boolean zIsUpdateCurrency = accountEditViewModel.isUpdateCurrency();
        boolean[] zArr = this.f1225l;
        if (zIsUpdateCurrency) {
            QueryBuilder queryBuilderL = com.cxincx.jz.core.db.h.n(DetailEntity.class).l();
            queryBuilderL.equal(DetailEntity_.accountId, accountEditViewModel.entity.id);
            queryBuilderL.or();
            queryBuilderL.equal(DetailEntity_.account2Id, accountEditViewModel.entity.id);
            queryBuilderL.filter(obj -> new a2.a(8, this).b(obj));
            Query queryD = queryBuilderL.build();
            List<DetailEntity> listR = queryD.find();
            queryD.close();
            if (k0.a.C(listR)) {
                for (DetailEntity detailEntity : listR) {
                    if (detailEntity.account.getTarget() != null && detailEntity.account.getTarget().id == accountEditViewModel.entity.id) {
                        detailEntity.accountAmount = com.cxincx.jz.setting.currency.c.g(accountEditViewModel.entity.currency, detailEntity);
                    }
                    if (detailEntity.account2.getTarget() != null && detailEntity.account2.getTarget().id == accountEditViewModel.entity.id) {
                        detailEntity.accountAmount2 = com.cxincx.jz.setting.currency.c.g(accountEditViewModel.entity.currency, detailEntity);
                    }
                }
                com.cxincx.jz.core.db.h.n(DetailEntity.class).k(listR);
                zArr[0] = true;
            }
        }
        if (com.cxincx.jz.core.util.d.h(dA, com.cxincx.jz.core.util.d.A(accountEditViewModel.entity.balanceCurrency))) {
            return;
        }
        m.i(accountEditViewModel.entity, dA);
        zArr[0] = true;
    }
}
