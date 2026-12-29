package com.cxincx.jz.account.vm;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import androidx.lifecycle.MutableLiveData;
import com.cxincx.jz.core.db.q;
import com.cxincx.jz.detail.base.BaseBatchEditViewModel;
import com.cxincx.jz.entity.AccountBalanceEditEntity;
import com.cxincx.jz.entity.AccountEntity;
import com.cxincx.jz.entity.CycleEntity;
import com.cxincx.jz.entity.CycleEntity_;
import com.cxincx.jz.entity.DetailEntity;
import com.cxincx.jz.entity.DetailEntity_;
import com.cxincx.jz.entity.ItemTypeEntity;
import com.cxincx.jz.setting.cycle.m;
import com.google.android.material.dialog.MaterialAlertDialogBuilder;
import com.hjq.toast.Toaster;
import io.objectbox.Property;
import io.objectbox.query.Query;
import io.objectbox.query.QueryBuilder;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public class AccountDetailViewModel extends BaseBatchEditViewModel {
    public AccountEntity mAccountEntity;
    public l mCreditFeeInfo;
    public final MutableLiveData<List<com.cxincx.jz.detail.vm.f>> mDetailList = new MutableLiveData<>();
    public final MutableLiveData<l> mCreditFeeInfoLiveData = new MutableLiveData<>();

    /* JADX INFO: Access modifiers changed from: private */
    public void markRepay() {
        this.mAccountEntity.repayMark = System.currentTimeMillis();
        com.cxincx.jz.core.db.h.n(AccountEntity.class).j(this.mAccountEntity);
        da.e.b().e(new z2.e());
        Toaster.show(com.cxincx.jz.R.string.account_credit_repay_mark_tip);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:109:0x038b A[PHI: r22
  0x038b: PHI (r22v4 double) = (r22v1 double), (r22v5 double) binds: [B:95:0x0339, B:101:0x035a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:146:0x0487  */
    public List<com.cxincx.jz.detail.vm.f> transformData(List<DetailEntity> list) {
        int i10;
        double dB;
        long time;
        long j3 = 0L;
        int i11;
        String strJ;
        String strJ2;
        long j4;
        double dH = 0.0d;
        String strS;
        String str;
        String str2;
        ArrayList arrayList = new ArrayList();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator<DetailEntity> it = list.iterator();
        while (true) {
            i10 = 2;
            if (!it.hasNext()) {
                break;
            }
            DetailEntity next = it.next();
            next.z();
            AccountEntity accountEntity = this.mAccountEntity;
            if (accountEntity.type == 2) {
                Date date = next.time;
                Calendar calendar = Calendar.getInstance();
                calendar.setTime(date);
                int i12 = calendar.get(5);
                if (accountEntity.isInclude) {
                    if (i12 < accountEntity.billingDate) {
                        calendar.add(2, -1);
                    }
                    calendar.set(5, Math.min(calendar.getActualMaximum(5), accountEntity.billingDate));
                    str = calendar.get(1) + "-" + calendar.get(2) + "-" + calendar.get(5);
                    calendar.add(2, 1);
                    calendar.add(5, -1);
                    str2 = calendar.get(1) + "-" + calendar.get(2) + "-" + calendar.get(5);
                } else {
                    if (i12 > accountEntity.billingDate) {
                        calendar.add(2, 1);
                    }
                    calendar.set(5, Math.min(calendar.getActualMaximum(5), accountEntity.billingDate));
                    String str3 = calendar.get(1) + "-" + calendar.get(2) + "-" + calendar.get(5);
                    calendar.add(2, -1);
                    calendar.add(5, 1);
                    str = calendar.get(1) + "-" + calendar.get(2) + "-" + calendar.get(5);
                    str2 = str3;
                }
                strS = androidx.appcompat.app.f.n(str, "_", str2);
            } else {
                strS = DetailEntity.s(next.time);
            }
            if (linkedHashMap.containsKey(strS)) {
                ((List) linkedHashMap.get(strS)).add(next);
            } else {
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(next);
                linkedHashMap.put(strS, arrayList2);
            }
        }
        double dH2 = 0.0d;
        for (int size = list.size() - 1; size >= 0; size--) {
            DetailEntity detailEntity = list.get(size);
            int i13 = detailEntity.detailType;
            if (i13 == 1) {
                dH = com.cxincx.jz.setting.currency.c.h(this.mAccountEntity.currency, detailEntity);
            } else {
                if (i13 == 0) {
                    dH2 -= com.cxincx.jz.setting.currency.c.h(this.mAccountEntity.currency, detailEntity);
                } else if (i13 == 3 || i13 == 2) {
                    long j9 = detailEntity.account.getTarget().id;
                    AccountEntity accountEntity2 = this.mAccountEntity;
                    if (j9 == accountEntity2.id) {
                        dH2 -= com.cxincx.jz.setting.currency.c.h(accountEntity2.currency, detailEntity);
                    } else {
                        long j10 = detailEntity.account2.getTarget().id;
                        AccountEntity accountEntity3 = this.mAccountEntity;
                        if (j10 == accountEntity3.id) {
                            dH2 += com.cxincx.jz.setting.currency.c.h(accountEntity3.currency, detailEntity);
                        }
                    }
                } else if (i13 == 4) {
                    dH = com.cxincx.jz.setting.currency.c.h(this.mAccountEntity.currency, detailEntity);
                }
                detailEntity.balanceAmount = dH2;
            }
            dH2 += dH;
            detailEntity.balanceAmount = dH2;
        }
        Iterator it2 = linkedHashMap.entrySet().iterator();
        double d = 0.0d;
        double d7 = 0.0d;
        double d10 = 0.0d;
        while (it2.hasNext()) {
            Map.Entry entry = (Map.Entry) it2.next();
            com.cxincx.jz.detail.vm.f fVar = new com.cxincx.jz.detail.vm.f();
            List<DetailEntity> list2 = (List) entry.getValue();
            AccountEntity accountEntity4 = this.mAccountEntity;
            if (accountEntity4.type == i10) {
                Date date2 = ((DetailEntity) ((List) entry.getValue()).get(0)).time;
                Calendar calendar2 = Calendar.getInstance();
                int i14 = calendar2.get(1);
                calendar2.setTime(date2);
                int i15 = calendar2.get(5);
                if (accountEntity4.isInclude) {
                    if (i15 < accountEntity4.billingDate) {
                        calendar2.add(2, -1);
                    }
                    calendar2.set(5, Math.min(calendar2.getActualMaximum(5), accountEntity4.billingDate));
                    long timeInMillis = calendar2.getTimeInMillis();
                    strJ = calendar2.get(1) == i14 ? o1.h.j(calendar2.getTimeInMillis(), "MM.dd") : o1.h.j(calendar2.getTimeInMillis(), "yy.MM.dd");
                    calendar2.add(2, 1);
                    calendar2.add(5, -1);
                    calendar2.getTimeInMillis();
                    strJ2 = calendar2.get(1) == i14 ? o1.h.j(calendar2.getTimeInMillis(), "MM.dd") : o1.h.j(calendar2.getTimeInMillis(), "yy.MM.dd");
                    calendar2.getTimeInMillis();
                    j4 = timeInMillis;
                } else {
                    if (i15 > accountEntity4.billingDate) {
                        i11 = 1;
                        calendar2.add(2, 1);
                    } else {
                        i11 = 1;
                    }
                    calendar2.set(5, Math.min(calendar2.getActualMaximum(5), accountEntity4.billingDate));
                    calendar2.getTimeInMillis();
                    String strJ3 = calendar2.get(i11) == i14 ? o1.h.j(calendar2.getTimeInMillis(), "MM.dd") : o1.h.j(calendar2.getTimeInMillis(), "yy.MM.dd");
                    calendar2.getTimeInMillis();
                    calendar2.add(2, -1);
                    calendar2.add(5, i11);
                    long timeInMillis2 = calendar2.getTimeInMillis();
                    String strJ4 = calendar2.get(i11) == i14 ? o1.h.j(calendar2.getTimeInMillis(), "MM.dd") : o1.h.j(calendar2.getTimeInMillis(), "yy.MM.dd");
                    String str4 = strJ3;
                    strJ = strJ4;
                    strJ2 = str4;
                    j4 = timeInMillis2;
                }
                fVar.c = androidx.appcompat.app.f.n(strJ, " - ", strJ2);
                time = m.o(new Date(j4)).getTime();
            } else {
                d = d;
                fVar.c = o1.h.t(((DetailEntity) list2.get(0)).time.getTime());
                time = 0;
            }
            fVar.f1093a = list2;
            double dH3 = 0.0d;
            double dH4 = 0.0d;
            double d11 = 0.0d;
            double d12 = 0.0d;
            for (DetailEntity detailEntity2 : list2) {
                int i16 = detailEntity2.detailType;
                if (i16 == 1) {
                    dH4 = com.cxincx.jz.setting.currency.c.h(this.mAccountEntity.currency, detailEntity2) + dH4;
                } else {
                    if (i16 == 0) {
                        dH3 = com.cxincx.jz.setting.currency.c.h(this.mAccountEntity.currency, detailEntity2) + dH3;
                    } else if (i16 == 3 || i16 == 2) {
                        j3 = time;
                        long j11 = detailEntity2.account.getTarget().id;
                        AccountEntity accountEntity5 = this.mAccountEntity;
                        if (j11 == accountEntity5.id) {
                            dH3 += com.cxincx.jz.setting.currency.c.h(accountEntity5.currency, detailEntity2);
                        } else {
                            long j12 = detailEntity2.account2.getTarget().id;
                            AccountEntity accountEntity6 = this.mAccountEntity;
                            if (j12 == accountEntity6.id) {
                                dH4 = com.cxincx.jz.setting.currency.c.h(accountEntity6.currency, detailEntity2) + dH4;
                            }
                        }
                    } else if (i16 == 4) {
                        double dH5 = com.cxincx.jz.setting.currency.c.h(this.mAccountEntity.currency, detailEntity2);
                        if (!"退款".equals(detailEntity2.itemTypeName)) {
                            j3 = time;
                            if (!"账单分期".equals(detailEntity2.itemTypeName) || dH5 >= 0.0d) {
                                d11 += dH5;
                                d += dH5;
                            } else {
                                dH3 = (dH5 * (-1.0d)) + dH3;
                            }
                        } else if (dH5 > 0.0d) {
                            dH4 += dH5;
                            if (this.mAccountEntity.type == 2) {
                                j3 = time;
                                DetailEntity detailEntity3 = (DetailEntity) com.cxincx.jz.core.db.h.n(DetailEntity.class).d(detailEntity2.cycleId);
                                if (detailEntity3 != null && detailEntity3.account.getTargetId() == detailEntity2.account.getTargetId() && detailEntity3.time.getTime() >= j3) {
                                    d12 += dH5;
                                }
                            } else {
                                j3 = time;
                            }
                        } else {
                            j3 = time;
                            dH3 = (dH5 * (-1.0d)) + dH3;
                        }
                    } else {
                        j3 = time;
                    }
                    time = j3;
                }
                j3 = time;
                time = j3;
            }
            double d13 = dH4;
            fVar.d = d13;
            fVar.f1591e = dH3;
            if (this.mAccountEntity.type == 2) {
                fVar.f1592f = dH3 - d12;
            } else {
                fVar.f1592f = (d13 - dH3) + d11;
            }
            arrayList.add(fVar);
            d7 += d13;
            d10 += dH3;
            it2 = it2;
            d = d;
            i10 = 2;
        }
        double d14 = (d7 - d10) + d;
        AccountEntity accountEntity7 = this.mAccountEntity;
        accountEntity7.sumSpeedingCurrency = d10;
        accountEntity7.sumIncomeCurrency = d7;
        if (accountEntity7.type == 2) {
            QueryBuilder queryBuilderL = com.cxincx.jz.core.db.h.n(CycleEntity.class).l();
            Property<CycleEntity> property = CycleEntity_.cycleType;
            queryBuilderL.equal(property, 1L);
            queryBuilderL.or();
            queryBuilderL.equal(property, 2L);
            queryBuilderL.equal(CycleEntity_.accountId, this.mAccountEntity.id);
            Query queryD = queryBuilderL.build();
            List<CycleEntity> listR = queryD.find();
            queryD.close();
            if (k0.a.C(listR)) {
                dB = 0.0d;
                for (CycleEntity cycleEntity : listR) {
                    if (!cycleEntity.notIncludeSum) {
                        double dC = cycleEntity.c();
                        DetailEntity detailEntity4 = cycleEntity.detailEntity;
                        dB += com.cxincx.jz.setting.currency.c.b(dC, detailEntity4 == null ? this.mAccountEntity.currency : detailEntity4.currency, this.mAccountEntity.currency);
                    }
                }
                d14 -= dB;
            } else {
                dB = 0.0d;
            }
        } else {
            dB = 0.0d;
        }
        AccountEntity accountEntity8 = this.mAccountEntity;
        accountEntity8.balanceCurrency = d14;
        accountEntity8.installment = dB;
        return arrayList;
    }

    public void deleteEntity(DetailEntity detailEntity) {
        com.cxincx.jz.core.db.m.g(detailEntity, true);
    }

    public AccountEntity getAccountEntity() {
        return this.mAccountEntity;
    }
    public List<DetailEntity> getAllDetailEntity() {
        ArrayList arrayList = new ArrayList();
        List<com.cxincx.jz.detail.vm.f> value = this.mDetailList.getValue();
        if (k0.a.C(value)) {
            Iterator<com.cxincx.jz.detail.vm.f> it = value.iterator();
            while (it.hasNext()) {
                List list = it.next().f1093a;
                if (list != null) {
                    arrayList.addAll(list);
                }
            }
        }
        return arrayList;
    }

    public boolean getBalanceEditCheck() {
        AccountBalanceEditEntity accountBalanceEditEntity = (AccountBalanceEditEntity) com.cxincx.jz.core.db.h.n(AccountBalanceEditEntity.class).d(this.mAccountEntity.id);
        if (accountBalanceEditEntity == null) {
            return false;
        }
        return accountBalanceEditEntity.isCheck;
    }

    public l getCreditFeeInfo() {
        return this.mCreditFeeInfo;
    }

    public MutableLiveData<l> getCreditFeeInfoLiveData() {
        return this.mCreditFeeInfoLiveData;
    }

    public MutableLiveData<List<com.cxincx.jz.detail.vm.f>> getDetailList() {
        return this.mDetailList;
    }

    public String getExpireDay(Context context) {
        AccountEntity accountEntity = this.mAccountEntity;
        if (accountEntity == null) {
            return null;
        }
        return accountEntity.n(context, false, false);
    }

    public double getSumBalance() {
        return this.mAccountEntity.balanceCurrency;
    }

    public double getSumIncome() {
        return this.mAccountEntity.sumIncomeCurrency;
    }

    public double getSumSpeeding() {
        return this.mAccountEntity.sumSpeedingCurrency;
    }

    public void handleBalanceEdit(double d, boolean z4) {
        DetailEntity detailEntity;
        if (com.cxincx.jz.core.util.d.h(d, com.cxincx.jz.core.util.d.A(this.mAccountEntity.balanceCurrency))) {
            return;
        }
        if (z4) {
            double dA = com.cxincx.jz.core.util.d.A(d - this.mAccountEntity.balanceCurrency);
            QueryBuilder queryBuilderL = com.cxincx.jz.core.db.h.n(DetailEntity.class).l();
            queryBuilderL.equal(DetailEntity_.from, 7L);
            queryBuilderL.equal(DetailEntity_.detailType, dA < 0.0d ? 0L : 1L);
            queryBuilderL.equal(DetailEntity_.accountId, this.mAccountEntity.id);
            queryBuilderL.order(DetailEntity_.id, 1);
            Query queryD = queryBuilderL.build();
            DetailEntity detailEntity2 = (DetailEntity) queryD.findFirst();
            queryD.close();
            if (detailEntity2 != null) {
                detailEntity = detailEntity2.clone();
                detailEntity.C(Math.abs(dA), detailEntity2.currency);
            } else {
                detailEntity = new DetailEntity();
                if (dA < 0.0d) {
                    detailEntity.detailType = 0;
                    detailEntity.C(com.cxincx.jz.core.util.d.A((-1.0d) * dA), this.mAccountEntity.currency);
                } else {
                    detailEntity.detailType = 1;
                    detailEntity.C(dA, this.mAccountEntity.currency);
                }
                ItemTypeEntity itemTypeEntityS = q.s(com.cxincx.jz.core.state.d.c(), null, dA);
                detailEntity.itemType.setTarget(itemTypeEntityS);
                detailEntity.type.setTarget(itemTypeEntityS.type.getTarget());
                detailEntity.members.add(com.cxincx.jz.core.db.h.p());
                detailEntity.accountBook.setTarget(com.cxincx.jz.core.state.d.s().a());
            }
            detailEntity.time = new Date();
            detailEntity.bx = 0;
            detailEntity.account.setTarget(this.mAccountEntity);
            detailEntity.from = 7;
            detailEntity.isPre = false;
            detailEntity.isDelete = false;
            detailEntity.A();
        } else {
            com.cxincx.jz.core.db.m.i(this.mAccountEntity, d);
        }
        com.cxincx.jz.core.db.m.h();
        b.n(false, this.mAccountEntity);
    }

    public void hideAccount() {
        AccountEntity accountEntity = this.mAccountEntity;
        if (accountEntity == null) {
            return;
        }
        accountEntity.isHide = !accountEntity.isHide;
        AccountEntity accountEntity2 = (AccountEntity) com.cxincx.jz.core.db.h.n(AccountEntity.class).d(this.mAccountEntity.id);
        accountEntity2.isHide = this.mAccountEntity.isHide;
        com.cxincx.jz.core.db.h.n(AccountEntity.class).j(accountEntity2);
        z2.e eVar = new z2.e();
        eVar.f9571b = true;
        da.e.b().e(eVar);
        Toaster.show(accountEntity2.isHide ? com.cxincx.jz.R.string.account_hidden_tip_hide : com.cxincx.jz.R.string.account_hidden_tip_show);
    }

    public void init(long j3) {
        if (j3 != -1) {
            this.mAccountEntity = (AccountEntity) com.cxincx.jz.core.db.h.n(AccountEntity.class).d(j3);
        }
    }

    public void loadCreditManageFeeDataAsync() {
        com.cxincx.jz.core.util.g.a(new g(this, 1));
    }
    public void loadData() {
        if (this.mAccountEntity == null) {
            return;
        }
        com.cxincx.jz.core.util.g.a(new g(this, 0));
    }

    public void markRepay(Activity activity) {
        this.mAccountEntity.g();
        MaterialAlertDialogBuilder materialAlertDialogBuilder = new MaterialAlertDialogBuilder(activity);
        materialAlertDialogBuilder.setTitle(com.cxincx.jz.R.string.account_credit_repay_mark);
        materialAlertDialogBuilder.setMessage(com.cxincx.jz.R.string.account_mark_repay_msg);
        materialAlertDialogBuilder.setPositiveButton(com.cxincx.jz.R.string.account_credit_repay_mark, (DialogInterface.OnClickListener) new h(this, 0));
        materialAlertDialogBuilder.setNegativeButton(com.cxincx.jz.R.string.action_cancel, (DialogInterface.OnClickListener) null);
        if (this.mAccountEntity.repayMark > 0) {
            materialAlertDialogBuilder.setNeutralButton(com.cxincx.jz.R.string.account_credit_repay_mark_cancel, (DialogInterface.OnClickListener) new h(this, 1));
        }
        materialAlertDialogBuilder.setCancelable(true);
        materialAlertDialogBuilder.show();
    }

    public void saveBalanceEditCheck(boolean z4) {
        com.cxincx.jz.core.db.h.n(AccountBalanceEditEntity.class).j(new AccountBalanceEditEntity(this.mAccountEntity.id, z4));
    }
}
