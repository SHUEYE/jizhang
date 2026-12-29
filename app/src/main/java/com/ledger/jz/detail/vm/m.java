package com.ledger.jz.detail.vm;

import android.text.TextUtils;
import com.ledger.jz.entity.DetailEntity;
import java.util.ArrayList;
import java.util.Date;
import java.util.LinkedHashSet;

/* JADX INFO: loaded from: classes3.dex */
public final class m implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean f1605a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ double f1606b;
    public final /* synthetic */ PreIncomeConfirmViewModel c;

    public m(PreIncomeConfirmViewModel preIncomeConfirmViewModel, boolean z4, double d) {
        this.c = preIncomeConfirmViewModel;
        this.f1605a = z4;
        this.f1606b = d;
    }
    public final void run() {
        String string;
        PreIncomeConfirmViewModel preIncomeConfirmViewModel = this.c;
        boolean z4 = false;
        DetailEntity detailEntity = (DetailEntity) preIncomeConfirmViewModel.mList.get(0);
        int size = preIncomeConfirmViewModel.mList.size();
        String str = null;
        double d = this.f1606b;
        if (size > 1 && this.f1605a) {
            DetailEntity detailEntityClone = detailEntity.clone();
            detailEntityClone.isPre = false;
            detailEntityClone.C(d, detailEntity.currency);
            detailEntityClone.preferentialAmount = 0.0d;
            detailEntityClone.account.setTarget(preIncomeConfirmViewModel.mAccountEntity);
            detailEntityClone.time = new Date(preIncomeConfirmViewModel.mDate.getTime());
            ArrayList arrayList = new ArrayList();
            LinkedHashSet<String> linkedHashSet = new LinkedHashSet();
            for (DetailEntity detailEntity2 : preIncomeConfirmViewModel.mList) {
                detailEntity2.z();
                DetailPhotoModel detailPhotoModel = detailEntity2.photo;
                if (detailPhotoModel != null && k0.a.C(detailPhotoModel.f1543s)) {
                    arrayList.addAll(detailEntity2.photo.f1543s);
                }
                if (!TextUtils.isEmpty(detailEntity2.remark)) {
                    linkedHashSet.add(detailEntity2.remark);
                }
            }
            if (!linkedHashSet.isEmpty()) {
                StringBuilder sb = new StringBuilder();
                for (String str2 : linkedHashSet) {
                    if (z4) {
                        sb.append("\n");
                    } else {
                        z4 = true;
                    }
                    sb.append(str2);
                }
                detailEntityClone.remark = sb.toString();
            }
            if (k0.a.B(arrayList)) {
                detailEntityClone.img = null;
            } else {
                detailEntityClone.img = DetailPhotoModel.b(arrayList);
            }
            StringBuilder sb2 = new StringBuilder("合并结算");
            sb2.append(preIncomeConfirmViewModel.mList.size());
            sb2.append("笔");
            sb2.append(preIncomeConfirmViewModel.isPreSpeeding() ? "应付款" : "应收款");
            String string2 = sb2.toString();
            if (TextUtils.isEmpty(detailEntityClone.remark)) {
                detailEntityClone.remark = string2;
            } else {
                StringBuilder sbW = androidx.appcompat.app.f.w(string2, "\n");
                sbW.append(detailEntityClone.remark);
                detailEntityClone.remark = sbW.toString();
            }
            detailEntityClone.A();
            com.ledger.jz.core.db.h.n(DetailEntity.class).q(preIncomeConfirmViewModel.mList);
            return;
        }
        if (preIncomeConfirmViewModel.mList.size() == 1 && com.ledger.jz.core.util.d.z(d, detailEntity.h())) {
            if (d < detailEntity.h()) {
                DetailEntity detailEntityClone2 = detailEntity.clone();
                detailEntityClone2.C(detailEntity.h() - d, detailEntity.currency);
                detailEntityClone2.preferentialAmount = 0.0d;
                detailEntityClone2.A();
                StringBuilder sb3 = new StringBuilder();
                sb3.append(com.ledger.jz.utils.b.b(detailEntity.h(), detailEntity.currency));
                sb3.append("，");
                sb3.append(preIncomeConfirmViewModel.isPreSpeeding() ? "已付款" : "已收款");
                sb3.append(com.ledger.jz.utils.b.b(d, detailEntity.currency));
                sb3.append("，剩余");
                sb3.append(preIncomeConfirmViewModel.isPreSpeeding() ? "应付" : "应收");
                sb3.append(com.ledger.jz.utils.b.b(detailEntityClone2.h(), detailEntityClone2.currency));
                string = sb3.toString();
            } else {
                string = null;
            }
            detailEntity.C(d, detailEntity.currency);
            detailEntity.memberAmount = null;
            str = string;
        }
        long time = preIncomeConfirmViewModel.mDate.getTime();
        int i10 = 0;
        for (DetailEntity detailEntity3 : preIncomeConfirmViewModel.mList) {
            detailEntity3.isPre = false;
            StringBuilder sb4 = new StringBuilder();
            sb4.append(o1.h.w(detailEntity3.time.getTime()));
            sb4.append(preIncomeConfirmViewModel.isPreSpeeding() ? "的应付款" : "的应收款");
            String string3 = sb4.toString();
            if (str != null) {
                string3 = androidx.appcompat.app.f.m(string3, str);
            }
            if (detailEntity3.remark == null) {
                detailEntity3.remark = string3;
            } else {
                detailEntity3.remark += "\n\n" + string3;
            }
            detailEntity3.account.setTarget(preIncomeConfirmViewModel.mAccountEntity);
            detailEntity3.time = new Date(((long) i10) + time);
            detailEntity3.C(detailEntity3.currencyAmount, detailEntity3.currency);
            detailEntity3.A();
            i10++;
        }
    }
}
