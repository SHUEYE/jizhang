package com.ledger.jz.detail.vm;

import android.os.Bundle;
import androidx.annotation.NonNull;
import com.ledger.base.activity.BaseViewModel;
import com.ledger.jz.entity.DetailEntity;
import com.ledger.jz.entity.DetailLinkEntity;
import com.ledger.jz.entity.DetailLinkEntity_;
import com.hjq.toast.Toaster;
import io.objectbox.query.Query;
import io.objectbox.query.QueryBuilder;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class DetailSplitViewModel extends BaseViewModel {
    public DetailEntity mDetailEntity;
    public double mOldAmount;
    public final List<k> mSplitModels = new ArrayList();

    public void autoUpdateAmount() {
        double dMax = Math.max(0.0d, this.mOldAmount - getSumAmount());
        if (com.ledger.jz.core.util.d.z(dMax, 0.0d)) {
            Iterator<k> it = this.mSplitModels.iterator();
            int i10 = 0;
            while (it.hasNext()) {
                if ("0.00".equals(it.next().f1601a)) {
                    i10++;
                }
            }
            if (i10 == 1) {
                for (k kVar : this.mSplitModels) {
                    if ("0.00".equals(kVar.f1601a)) {
                        kVar.f1601a = com.ledger.jz.utils.b.a(dMax);
                        return;
                    }
                }
            }
        }
    }

    public boolean canFreeUse() {
        QueryBuilder queryBuilderL = com.ledger.jz.core.db.h.n(DetailLinkEntity.class).l();
        queryBuilderL.equal(DetailLinkEntity_.name, "交易拆分", QueryBuilder.StringOrder.CASE_SENSITIVE);
        Query queryD = queryBuilderL.build();
        long jD = queryD.count();
        queryD.close();
        return jD < ((long) s5.a.q(5, -5));
    }

    public k createSplit() {
        k kVar = new k();
        double dMax = Math.max(0.0d, this.mOldAmount - getSumAmount());
        if (com.ledger.jz.core.util.d.h(dMax, this.mOldAmount)) {
            kVar.f1601a = "0.00";
        } else {
            kVar.f1601a = com.ledger.jz.utils.b.a(dMax);
        }
        kVar.c = this.mDetailEntity.itemType.getTarget();
        kVar.f1602b = this.mDetailEntity.account.getTarget();
        kVar.d = this.mDetailEntity.remark;
        return kVar;
    }

    public DetailEntity getDetailEntity() {
        return this.mDetailEntity;
    }

    public double getOldAmount() {
        return this.mOldAmount;
    }

    public List<k> getSplitModels() {
        return this.mSplitModels;
    }

    public double getSumAmount() {
        Iterator<k> it = this.mSplitModels.iterator();
        double dB = 0.0d;
        while (it.hasNext()) {
            dB += com.ledger.jz.core.util.d.B(it.next().f1601a);
        }
        return com.ledger.jz.core.util.d.A(dB);
    }
    public void loadData() {
    }

    public boolean save() {
        DetailLinkEntity detailLinkEntity;
        if (this.mSplitModels.size() < 2) {
            Toaster.show(com.ledger.jz.R.string.detail_split_error_num);
            return false;
        }
        ArrayList arrayList = new ArrayList();
        int size = this.mSplitModels.size();
        for (int i10 = 0; i10 < size; i10++) {
            k kVar = this.mSplitModels.get(i10);
            DetailEntity detailEntityClone = this.mDetailEntity.clone();
            detailEntityClone.account.setTarget(kVar.f1602b);
            detailEntityClone.itemType.setTarget(kVar.c);
            detailEntityClone.type.setTarget(kVar.c.type.getTarget());
            detailEntityClone.C(com.ledger.jz.core.util.d.B(kVar.f1601a), this.mDetailEntity.currency);
            detailEntityClone.remark = kVar.d;
            detailEntityClone.refundList = null;
            detailEntityClone.refundAmount = 0.0d;
            detailEntityClone.refundCurrencyAmount = 0.0d;
            if (i10 > 0) {
                detailEntityClone.preferentialAmount = 0.0d;
            }
            String strVerifyDetailEntity = DetailCreateActivityViewModel.verifyDetailEntity(detailEntityClone);
            if (strVerifyDetailEntity != null) {
                Toaster.show((CharSequence) ("第" + (i10 + 1) + "笔明细：" + strVerifyDetailEntity));
                return false;
            }
            arrayList.add(detailEntityClone);
        }
        if (this.mDetailEntity.link.getTarget() != null) {
            detailLinkEntity = this.mDetailEntity.link.getTarget();
        } else {
            detailLinkEntity = new DetailLinkEntity();
            detailLinkEntity.name = "交易拆分";
            com.ledger.jz.core.db.h.n(DetailLinkEntity.class).j(detailLinkEntity);
        }
        com.ledger.jz.core.db.h.I(new c1.a(this, arrayList, detailLinkEntity, 1));
        com.ledger.jz.core.db.m.h();
        return true;
    }
    public void setArguments(@NonNull Bundle bundle) {
        long j3 = bundle.getLong("init");
        if (j3 > 0) {
            DetailEntity detailEntity = (DetailEntity) com.ledger.jz.core.db.h.n(DetailEntity.class).d(j3);
            this.mDetailEntity = detailEntity;
            if (detailEntity != null) {
                this.mOldAmount = com.ledger.jz.core.util.d.A(detailEntity.h() - this.mDetailEntity.m());
                this.mSplitModels.add(createSplit());
            }
        }
    }

    public boolean verifyAmount() {
        return getSumAmount() == this.mOldAmount;
    }
}
