package com.cxincx.jz.account.vm;

import android.text.TextUtils;
import com.cxincx.jz.core.db.m;
import com.cxincx.jz.core.db.q;
import com.cxincx.base.activity.BaseApplication;
import com.cxincx.base.activity.BaseViewModel;
import com.cxincx.jz.entity.AccountEntity;
import com.cxincx.jz.entity.AccountEntity_;
import com.cxincx.jz.entity.ConfigEntity;
import com.cxincx.jz.entity.DetailEntity;
import com.cxincx.jz.entity.DetailEntity_;
import com.cxincx.jz.widget.appwidget.AppWidget;
import com.hjq.toast.Toaster;
import io.objectbox.Property;
import io.objectbox.query.Query;
import io.objectbox.query.QueryBuilder;
import java.util.Calendar;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class AccountEditViewModel extends BaseViewModel {
    public AccountEntity entity;
    public boolean isEditMode;
    public int mOldCurrency;
    public final String[] mRepayDate = new String[31];
    public final String[] mRepayDelay;
    public String typeName;

    public AccountEditViewModel() {
        int i10 = 0;
        while (i10 < 31) {
            int i11 = i10 + 1;
            this.mRepayDate[i10] = BaseApplication.f1092a.getString(com.cxincx.jz.R.string.account_create_credit_date, Integer.valueOf(i11));
            i10 = i11;
        }
        this.mRepayDelay = new String[28];
        int i12 = 0;
        while (i12 < 28) {
            int i13 = i12 + 1;
            this.mRepayDelay[i12] = BaseApplication.f1092a.getString(com.cxincx.jz.R.string.account_create_credit_delay, Integer.valueOf(i13));
            i12 = i13;
        }
    }

    public static void autoNotifyUpdate() {
        com.cxincx.jz.core.util.i.t(new com.cxincx.jz.core.db.e(3));
    }

    public static void deleteAccount(AccountEntity accountEntity) {
        accountEntity.isDelete = true;
        accountEntity.deleteState = 1;
        com.cxincx.jz.core.db.h.n(AccountEntity.class).j(accountEntity);
        if (accountEntity.type == 2) {
            b3.a.b(accountEntity.id);
        }
        AccountEntity target = com.cxincx.jz.core.state.d.s().defaultAccount.getTarget();
        if (target != null && target.id == accountEntity.id) {
            ConfigEntity configEntityS = com.cxincx.jz.core.state.d.s();
            configEntityS.defaultAccount.setTarget(null);
            com.cxincx.jz.core.db.h.n(ConfigEntity.class).j(configEntityS);
        }
        da.e eVarB = da.e.b();
        z2.b bVar = new z2.b();
        bVar.f9567a = accountEntity;
        eVarB.e(bVar);
        da.e.b().e(new z2.e());
        m.h();
    }

    public static String verifySomeName(String str, int i10, long j3, boolean z4, long j4) {
        QueryBuilder queryBuilderL = com.cxincx.jz.core.db.h.n(AccountEntity.class).l();
        queryBuilderL.equal(AccountEntity_.name, str, QueryBuilder.StringOrder.CASE_SENSITIVE);
        queryBuilderL.equal(AccountEntity_.type, i10);
        queryBuilderL.equal(AccountEntity_.isDelete, false);
        Query queryD = queryBuilderL.build();
        AccountEntity accountEntity = (AccountEntity) queryD.findFirst();
        queryD.close();
        if (z4) {
            if (accountEntity == null || accountEntity.id == j4) {
                return null;
            }
        } else if (accountEntity == null) {
            return null;
        }
        List<Long> list = accountEntity.books;
        if (list == null || list.contains(Long.valueOf(j3))) {
            return accountEntity.isHide ? BaseApplication.f1092a.getString(com.cxincx.jz.R.string.account_create_error_some3) : BaseApplication.f1092a.getString(com.cxincx.jz.R.string.account_create_error_some);
        }
        return accountEntity.isHide ? BaseApplication.f1092a.getString(com.cxincx.jz.R.string.account_create_error_some4) : BaseApplication.f1092a.getString(com.cxincx.jz.R.string.account_create_error_some2);
    }

    public long[] getBookIds() {
        return k0.a.H(this.entity.books);
    }

    public String getBooksName() {
        if (k0.a.B(this.entity.books)) {
            return "全部";
        }
        StringBuilder sb = new StringBuilder();
        int iMin = Math.min(3, this.entity.books.size());
        for (int i10 = 0; i10 < iMin; i10++) {
            sb.append(q.f(this.entity.books.get(i10).longValue()));
            if (i10 < iMin - 1) {
                sb.append("，");
            }
        }
        if (this.entity.books.size() > 3) {
            sb.append("等");
        }
        return sb.toString();
    }

    public AccountEntity getEntity() {
        return this.entity;
    }

    public String[] getRepayDate() {
        return this.mRepayDate;
    }

    public String[] getRepayDelay() {
        return this.mRepayDelay;
    }

    public List<AccountEntity> getShareAccountList() {
        QueryBuilder queryBuilderL = com.cxincx.jz.core.db.h.n(AccountEntity.class).l();
        queryBuilderL.equal(AccountEntity_.isDelete, false);
        queryBuilderL.equal(AccountEntity_.type, 2L);
        queryBuilderL.notEqual(AccountEntity_.id, getEntity().id);
        Property<AccountEntity> property = AccountEntity_.shareId;
        queryBuilderL.isNull(property);
        queryBuilderL.or();
        queryBuilderL.equal(property, 0L);
        Query queryD = queryBuilderL.build();
        List<AccountEntity> listR = queryD.find();
        queryD.close();
        return listR;
    }

    public String getShareAccountName() {
        if (getEntity().shareId <= 0) {
            return isLimitShared() ? "已被关联" : "无";
        }
        QueryBuilder queryBuilderL = com.cxincx.jz.core.db.h.n(AccountEntity.class).l();
        queryBuilderL.equal(AccountEntity_.isDelete, false);
        queryBuilderL.equal(AccountEntity_.id, getEntity().shareId);
        Query queryD = queryBuilderL.build();
        AccountEntity accountEntity = (AccountEntity) queryD.findFirst();
        queryD.close();
        if (accountEntity != null) {
            return accountEntity.name;
        }
        getEntity().shareId = 0L;
        return "无";
    }

    public String getTypeName() {
        return this.typeName;
    }

    public void init(long j3, double d, String str) {
        AccountEntity accountEntity = (AccountEntity) com.cxincx.jz.core.db.h.n(AccountEntity.class).d(j3);
        this.entity = accountEntity;
        accountEntity.balanceCurrency = d;
        this.isEditMode = true;
        this.mOldCurrency = accountEntity.currency;
        this.typeName = str;
    }

    public void init(String str, int i10, int i11, String str2) {
        AccountEntity accountEntity = new AccountEntity(str, i10, i11, System.currentTimeMillis());
        this.entity = accountEntity;
        accountEntity.currency = com.cxincx.jz.core.state.d.s().a().currency;
        this.isEditMode = false;
        this.mOldCurrency = this.entity.currency;
        this.typeName = str2;
    }

    public boolean isEditMode() {
        return this.isEditMode;
    }

    public boolean isLimitShared() {
        if (getEntity().id > 0 && getEntity().shareId == 0) {
            QueryBuilder queryBuilderL = com.cxincx.jz.core.db.h.n(AccountEntity.class).l();
            queryBuilderL.equal(AccountEntity_.isDelete, false);
            queryBuilderL.equal(AccountEntity_.shareId, getEntity().id);
            Query queryD = queryBuilderL.build();
            long jD = queryD.count();
            queryD.close();
            if (jD > 0) {
                return true;
            }
        }
        return false;
    }

    public boolean isShowUpdateCurrencyTip() {
        if (!isUpdateCurrency()) {
            return false;
        }
        QueryBuilder queryBuilderL = com.cxincx.jz.core.db.h.n(DetailEntity.class).l();
        queryBuilderL.equal(DetailEntity_.accountId, this.entity.id);
        queryBuilderL.or();
        queryBuilderL.equal(DetailEntity_.account2Id, this.entity.id);
        Query queryD = queryBuilderL.build();
        long jD = queryD.count();
        queryD.close();
        return jD > 0;
    }

    public boolean isUpdateCurrency() {
        return this.isEditMode && this.entity.currency != this.mOldCurrency;
    }
    public void loadData() {
    }

    public void save(String str, double d, String str2, String str3, String str4, double d7, boolean z4, int i10, boolean z7, boolean z10, boolean z11) {
        boolean[] zArr = {false};
        boolean zEquals = true ^ TextUtils.equals(str, this.entity.name);
        com.cxincx.jz.core.db.h.I(new i(this, str, str2, str3, z10, z11, str4, i10, d7, z7, d, z4, zArr));
        AccountEntity accountEntity = this.entity;
        if (accountEntity.type == 2) {
            b3.a.d(accountEntity.id, accountEntity.notifyType, (Calendar) accountEntity.g().f1029b);
        } else {
            b3.a.b(accountEntity.id);
        }
        da.e eVarB = da.e.b();
        z2.e eVar = new z2.e();
        eVar.f9571b = false;
        eVar.f9570a = zEquals;
        eVarB.e(eVar);
        da.e.b().e(new k3.g());
        AppWidget.b();
        if (zArr[0]) {
            b.n(false, this.entity);
        } else if (this.entity.type == 2) {
            autoNotifyUpdate();
        }
    }

    public void setTypeName(String str) {
        this.typeName = str;
    }

    public boolean verifySomeName(String str) {
        String strVerifySomeName = verifySomeName(str, this.entity.type, com.cxincx.jz.core.state.d.s().a().id, this.isEditMode, this.entity.id);
        if (strVerifySomeName == null) {
            return false;
        }
        Toaster.show((CharSequence) strVerifySomeName);
        return true;
    }
}
