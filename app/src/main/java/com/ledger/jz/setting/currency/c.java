package com.ledger.jz.setting.currency;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import com.ledger.jz.setting.auto.accessibility.f;
import com.ledger.jz.entity.AccountBookEntity;
import com.ledger.jz.entity.AccountEntity;
import com.ledger.jz.entity.CurrencyEntity;
import com.ledger.jz.entity.CurrencyEntity_;
import com.ledger.jz.entity.DetailEntity;
import com.ledger.jz.setting.auto.r;
import com.ledger.jz.setting.currency.vm.CurrencyModel;
import com.google.android.material.dialog.MaterialAlertDialogBuilder;
import io.objectbox.Property;
import io.objectbox.query.Query;
import io.objectbox.query.QueryBuilder;
import io.objectbox.relation.ToOne;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.reflect.w;
import o1.h;

/* JADX INFO: loaded from: classes3.dex */
public abstract class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static volatile HashMap f2154a;

    public static double a(double d, int i10) {
        return i(i10) ? d : com.ledger.jz.core.util.d.A(d * ((double) d(i10).f()));
    }

    public static double b(double d, int i10, int i11) {
        return i10 == i11 ? d : com.ledger.jz.core.util.d.A(a(d, i10) / ((double) d(i11).f()));
    }

    public static double c(double d, int i10) {
        return i(i10) ? d : com.ledger.jz.core.util.d.A(d / ((double) d(i10).f()));
    }

    public static CurrencyEntity d(int i10) {
        CurrencyEntity currencyEntity;
        return (i10 == 0 || (currencyEntity = (CurrencyEntity) f().get(Integer.valueOf(i10))) == null) ? CurrencyEntity.RMB : currencyEntity;
    }

    public static CurrencyModel e() {
        CurrencyModel currencyModel = (CurrencyModel) com.ledger.jz.utils.a.b(CurrencyModel.class, d3.b.c("rate"));
        try {
            CurrencyModel currencyModel2 = (CurrencyModel) com.ledger.jz.utils.a.b(CurrencyModel.class, com.ledger.jz.core.state.d.q("currency_rate_data", ""));
            if (currencyModel2 != null && k0.a.C(currencyModel2.items)) {
                if (currencyModel == null) {
                    w.E("use sp currency data, because umeng is null");
                    return currencyModel2;
                }
                if (h.l(currencyModel2.time, "yyyy-MM-dd HH:mm:ss").getTime() > h.l(currencyModel.time, "yyyy-MM-dd HH:mm:ss").getTime()) {
                    w.E("use sp currency data, because time > umeng");
                    return currencyModel2;
                }
            }
        } catch (Exception e2) {
            w.H(e2);
        }
        w.K("use umeng currency data");
        return currencyModel;
    }

    public static HashMap f() {
        if (f2154a == null) {
            synchronized (c.class) {
                try {
                    if (f2154a == null) {
                        ArrayList<CurrencyEntity> arrayListG = com.ledger.jz.core.db.h.n(CurrencyEntity.class).g();
                        if (k0.a.B(arrayListG)) {
                            arrayListG = m(false);
                        }
                        f2154a = new HashMap(arrayListG.size());
                        for (CurrencyEntity currencyEntity : arrayListG) {
                            f2154a.put(Integer.valueOf((int) currencyEntity.id), currencyEntity);
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f2154a;
    }

    public static double g(int i10, DetailEntity detailEntity) {
        if (detailEntity.currency == i10) {
            return detailEntity.currencyAmount;
        }
        if (detailEntity.baseCurrency == i10) {
            return detailEntity.baseCurrencyAmount;
        }
        return i(i10) ? detailEntity.amount : b(detailEntity.currencyAmount, detailEntity.currency, i10);
    }

    public static double h(int i10, DetailEntity detailEntity) {
        if (detailEntity.currency == i10) {
            return detailEntity.currencyAmount;
        }
        if (detailEntity.baseCurrency == i10) {
            return detailEntity.baseCurrencyAmount;
        }
        ToOne<AccountEntity> toOne = detailEntity.account;
        if (toOne != null && toOne.getTarget() != null && detailEntity.account.getTarget().currency == i10) {
            return detailEntity.accountAmount;
        }
        ToOne<AccountEntity> toOne2 = detailEntity.account2;
        return (toOne2 == null || toOne2.getTarget() == null || detailEntity.account2.getTarget().currency != i10) ? c(detailEntity.amount, i10) : detailEntity.accountAmount2;
    }

    public static boolean i(int i10) {
        return j(i10, com.ledger.jz.core.state.d.s().a());
    }

    public static boolean j(int i10, AccountBookEntity accountBookEntity) {
        if (accountBookEntity == null) {
            accountBookEntity = com.ledger.jz.core.state.d.s().a();
        }
        return accountBookEntity.currency == i10;
    }

    public static void k() {
        if (f2154a != null) {
            synchronized (c.class) {
                f2154a = null;
                f();
            }
        }
    }

    public static void l(Context context, v2.a aVar) {
        QueryBuilder queryBuilderL = com.ledger.jz.core.db.h.n(CurrencyEntity.class).l();
        queryBuilderL.equal(CurrencyEntity_.use, true);
        Property<CurrencyEntity> property = CurrencyEntity_.isDelete;
        com.ledger.jz.account.vm.e.d(queryBuilderL, property, false, property);
        queryBuilderL.notEqual(CurrencyEntity_.id, com.ledger.jz.core.state.d.s().a().currency);
        queryBuilderL.order(CurrencyEntity_.order, 0);
        Query queryD = queryBuilderL.build();
        List listR = queryD.find();
        queryD.close();
        if (com.ledger.jz.core.state.d.s().a().currency != 0) {
            listR.add(0, CurrencyEntity.RMB);
        }
        listR.add(0, d(com.ledger.jz.core.state.d.s().a().currency));
        String[] strArr = new String[listR.size()];
        int size = listR.size();
        for (int i10 = 0; i10 < size; i10++) {
            CurrencyEntity currencyEntity = (CurrencyEntity) listR.get(i10);
            strArr[i10] = currencyEntity.name + " " + currencyEntity.code;
        }
        MaterialAlertDialogBuilder materialAlertDialogBuilder = new MaterialAlertDialogBuilder(context);
        materialAlertDialogBuilder.setItems((CharSequence[]) strArr, (DialogInterface.OnClickListener) new f(11, aVar, listR));
        materialAlertDialogBuilder.setTitle(com.ledger.jz.R.string.currency_dialog_title);
        materialAlertDialogBuilder.setCancelable(true);
        materialAlertDialogBuilder.setPositiveButton(com.ledger.jz.R.string.action_cancel, (DialogInterface.OnClickListener) null);
        materialAlertDialogBuilder.setNeutralButton(com.ledger.jz.R.string.currency_label, (DialogInterface.OnClickListener) new r(context, 4));
        if (context instanceof Activity) {
            materialAlertDialogBuilder.show();
        } else {
            k0.a.F(materialAlertDialogBuilder.create());
        }
    }

    public static ArrayList m(boolean z4) {
        j7.c.a("currency updateData");
        CurrencyModel currencyModelE = e();
        if (currencyModelE == null || k0.a.B(currencyModelE.items)) {
            return new ArrayList();
        }
        ArrayList arrayList = new ArrayList(currencyModelE.items.size());
        for (CurrencyModel.Item item : currencyModelE.items) {
            CurrencyEntity currencyEntity = (CurrencyEntity) com.ledger.jz.core.db.h.n(CurrencyEntity.class).d(item.id);
            if (currencyEntity == null) {
                currencyEntity = new CurrencyEntity(item.id);
            } else if (!currencyEntity.auto) {
            }
            currencyEntity.name = item.name;
            currencyEntity.code = item.code;
            currencyEntity.rate = item.rate;
            arrayList.add(currencyEntity);
        }
        com.ledger.jz.core.db.h.n(CurrencyEntity.class).k(arrayList);
        if (z4) {
            k();
        }
        return arrayList;
    }
}
