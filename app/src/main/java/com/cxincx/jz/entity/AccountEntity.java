package com.cxincx.jz.entity;

import android.content.Context;
import androidx.core.location.LocationRequestCompat;
import com.cxincx.base.activity.BaseApplication;
import io.objectbox.Property;
import io.objectbox.annotation.Entity;
import io.objectbox.query.PropertyQuery;
import io.objectbox.query.Query;
import io.objectbox.query.QueryBuilder;
import java.util.Calendar;
import java.util.Date;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
@Entity
public class AccountEntity extends com.cxincx.jz.setting.base.h {
    public static final int DELETE_STATE_DELETE = 1;
    public static final int DELETE_STATE_DELETE_NO_SHOW = 2;
    public static final int DELETE_STATE_NORMAL = 0;
    public static final int HIDE_TYPE_BALANCE_EQUAL_ZERO = 1;
    public static final int HIDE_TYPE_NORMAL = 0;
    public static final int NOTIFY_CURRENT = 1;
    public static final int NOTIFY_CURRENT_AND_3 = 2;
    public static final int NOTIFY_CURRENT_AND_7 = 3;
    public static final int NOTIFY_NONE = 0;
    public static final int REPAY_DAY_TYPE_DELAY = 1;
    public static final int REPAY_DAY_TYPE_FIX = 0;
    public static final int TYPE_BORROW = 7;
    public static final int TYPE_CASH = 0;
    public static final int TYPE_CREDIT = 2;
    public static final int TYPE_DEBIT = 1;
    public static final int TYPE_INVEST = 4;
    public static final int TYPE_NET = 3;
    public static final int TYPE_STORED = 5;
    public static final int TYPE_VIRTUAL = 6;
    public double balance;
    public double balanceCurrency;
    public int billingDate;

    @Deprecated
    public long bookId;
    public List<Long> books;
    public boolean canDelete;
    public String cardNum;
    public int currency;
    public int deleteState;
    public Date expireDate;
    public boolean expireShowOnly;
    public int hideType;
    public String icon;
    public int iconRes;
    public long id;
    public double installment;
    public boolean isDelete;
    public boolean isHide;
    public boolean isInclude;
    public boolean isNotRanking;
    public boolean isRecordNetAssets;
    public double limit;
    public double maxLimit;
    public String name;
    public int notifyType;
    public long order;
    public String otherInfo;
    public Date recentUseData;
    public String remark;
    public int repayDate;
    public int repayDateCompat;
    public int repayDayType;
    public long repayMark;
    public long shareId;
    public boolean showCreditFeeMark;
    public double sumIncome;
    public double sumIncomeCurrency;
    public double sumRepay;
    public double sumRepayCurrency;
    public double sumSpeeding;
    public double sumSpeedingCurrency;
    public int type;
    public String typeName;

    public AccountEntity() {
        this.isRecordNetAssets = true;
        this.isHide = false;
        this.hideType = 0;
        this.limit = 10000.0d;
        this.billingDate = 1;
        this.repayDate = 10;
        this.repayDayType = 0;
        this.isInclude = true;
        this.deleteState = 0;
        this.canDelete = true;
        this.notifyType = 2;
        this.bookId = 0L;
        this.isNotRanking = false;
        this.shareId = 0L;
        this.currency = 0;
        this.sumIncome = 0.0d;
        this.sumSpeeding = 0.0d;
        this.balance = 0.0d;
        this.installment = 0.0d;
        this.maxLimit = 0.0d;
        this.sumRepay = 0.0d;
        this.sumIncomeCurrency = 0.0d;
        this.sumSpeedingCurrency = 0.0d;
        this.balanceCurrency = 0.0d;
        this.sumRepayCurrency = 0.0d;
    }

    public AccountEntity(String str, int i10, int i11, long j3) {
        this(str, i10, i11, j3, true);
    }

    public AccountEntity(String str, int i10, int i11, long j3, boolean z4) {
        this.isRecordNetAssets = true;
        this.isHide = false;
        this.hideType = 0;
        this.limit = 10000.0d;
        this.billingDate = 1;
        this.repayDate = 10;
        this.repayDayType = 0;
        this.isInclude = true;
        this.deleteState = 0;
        this.notifyType = 2;
        this.bookId = 0L;
        this.isNotRanking = false;
        this.shareId = 0L;
        this.currency = 0;
        this.sumIncome = 0.0d;
        this.sumSpeeding = 0.0d;
        this.balance = 0.0d;
        this.installment = 0.0d;
        this.maxLimit = 0.0d;
        this.sumRepay = 0.0d;
        this.sumIncomeCurrency = 0.0d;
        this.sumSpeedingCurrency = 0.0d;
        this.balanceCurrency = 0.0d;
        this.sumRepayCurrency = 0.0d;
        this.name = str;
        this.type = i10;
        this.iconRes = i11;
        this.order = j3;
        this.canDelete = z4;
    }

    public static void l(Calendar calendar) {
        calendar.set(11, 0);
        calendar.set(12, 0);
        calendar.set(13, 0);
        calendar.set(14, 0);
    }

    public static int m(Calendar calendar, Calendar calendar2) {
        long timeInMillis = calendar.getTimeInMillis();
        long timeInMillis2 = calendar2.getTimeInMillis();
        if (timeInMillis < timeInMillis2) {
            return -1;
        }
        return timeInMillis > timeInMillis2 ? 1 : 0;
    }

    public static String o(String str, boolean z4) {
        return z4 ? str.replace(" ", "").replace("，", " · ").replace("剩余", "") : str;
    }
    public final long a() {
        return this.id;
    }
    public final String b() {
        return this.name;
    }
    public final long c() {
        return this.order;
    }
    public final void d() {
        this.isDelete = true;
    }
    public final void e(long j3) {
        this.order = j3;
    }

    /* JADX WARN: Code duplicated, block: B:60:0x0203  */
    /* JADX WARN: Code duplicated, block: B:61:0x0206  */
    /* JADX WARN: Code duplicated, block: B:64:0x020e  */
    /* JADX WARN: Code duplicated, block: B:65:0x0211  */
    public final void f(j8.a aVar, Date date, Date date2, boolean z4) {
        long j3;
        double dAbs = 0.0d;
        double dC;
        DetailEntity detailEntity;
        int i10;
        QueryBuilder queryBuilderL = aVar.l();
        Property<DetailEntity> property = DetailEntity_.isDelete;
        boolean z7 = false;
        queryBuilderL.equal(property, false);
        Property<DetailEntity> property2 = DetailEntity_.isPre;
        com.cxincx.jz.account.vm.e.d(queryBuilderL, property2, false, property2);
        Property<DetailEntity> property3 = DetailEntity_.detailType;
        queryBuilderL.equal(property3, 1L);
        Property<DetailEntity> property4 = DetailEntity_.accountId;
        queryBuilderL.equal(property4, this.id);
        if (this.type == 2 && z4) {
            Property<DetailEntity> property5 = DetailEntity_.installment;
            androidx.appcompat.app.f.z(queryBuilderL, property5, 0L, property5);
        }
        if (date != null && date2 != null) {
            queryBuilderL.between(DetailEntity_.time, date, date2);
        } else if (date != null) {
            queryBuilderL.greaterOrEqual(DetailEntity_.time, date);
        } else if (date2 != null) {
            queryBuilderL.lessOrEqual(DetailEntity_.time, date2);
        }
        Query queryD = queryBuilderL.build();
        Property<DetailEntity> property6 = DetailEntity_.accountAmount;
        this.sumIncomeCurrency = (queryD).property(property6).sumDouble();
        queryD.setParameter(property3, 0L);
        this.sumSpeedingCurrency = (queryD).property(property6).sumDouble();
        queryD.setParameter(property3, 4L);
        double dB = (queryD).property(property6).sumDouble();
        double d = 0.0d;
        if (dB > 0.0d) {
            this.sumIncomeCurrency += dB;
        } else {
            this.sumSpeedingCurrency = (dB * (-1.0d)) + this.sumSpeedingCurrency;
        }
        queryD.close();
        QueryBuilder queryBuilderL2 = aVar.l();
        queryBuilderL2.equal(property, false);
        com.cxincx.jz.account.vm.e.d(queryBuilderL2, property2, false, property2);
        queryBuilderL2.equal(DetailEntity_.account2Id, this.id);
        queryBuilderL2.equal(property3, 2L);
        queryBuilderL2.or();
        queryBuilderL2.equal(property3, 3L);
        if (date != null && date2 != null) {
            queryBuilderL2.between(DetailEntity_.time, date, date2);
        } else if (date != null) {
            queryBuilderL2.greaterOrEqual(DetailEntity_.time, date);
        } else if (date2 != null) {
            queryBuilderL2.lessOrEqual(DetailEntity_.time, date2);
        }
        Query queryD2 = queryBuilderL2.build();
        this.sumIncomeCurrency = (queryD2).property(DetailEntity_.accountAmount2).sumDouble() + this.sumIncomeCurrency;
        queryD2.close();
        QueryBuilder queryBuilderL3 = aVar.l();
        queryBuilderL3.equal(property, false);
        com.cxincx.jz.account.vm.e.d(queryBuilderL3, property2, false, property2);
        queryBuilderL3.equal(property4, this.id);
        queryBuilderL3.equal(property3, 2L);
        queryBuilderL3.or();
        queryBuilderL3.equal(property3, 3L);
        if (date != null && date2 != null) {
            queryBuilderL3.between(DetailEntity_.time, date, date2);
        } else if (date != null) {
            queryBuilderL3.greaterOrEqual(DetailEntity_.time, date);
        } else if (date2 != null) {
            queryBuilderL3.lessOrEqual(DetailEntity_.time, date2);
        }
        Query queryD3 = queryBuilderL3.build();
        this.sumSpeedingCurrency = (queryD3).property(property6).sumDouble() + this.sumSpeedingCurrency;
        queryD3.close();
        if (this.type == 2) {
            QueryBuilder queryBuilderL4 = com.cxincx.jz.core.db.h.n(CycleEntity.class).l();
            Property<CycleEntity> property7 = CycleEntity_.cycleType;
            queryBuilderL4.equal(property7, 1L);
            queryBuilderL4.or();
            queryBuilderL4.equal(property7, 2L);
            queryBuilderL4.equal(CycleEntity_.accountId, this.id);
            Query queryD4 = queryBuilderL4.build();
            List<CycleEntity> listR = queryD4.find();
            queryD4.close();
            if (k0.a.C(listR)) {
                long time = date == null ? 0L : com.cxincx.jz.setting.cycle.m.o(date).getTime();
                long time2 = date2 == null ? LocationRequestCompat.PASSIVE_INTERVAL : date2.getTime();
                double dB2 = 0.0d;
                for (CycleEntity cycleEntity : listR) {
                    long j4 = cycleEntity.startTime;
                    if (j4 < time || j4 >= time2) {
                        j3 = time;
                    } else {
                        if (z4) {
                            QueryBuilder queryBuilderL5 = com.cxincx.jz.core.db.h.n(DetailEntity.class).l();
                            Property<DetailEntity> property8 = DetailEntity_.detailType;
                            queryBuilderL5.equal(property8, 0L);
                            queryBuilderL5.or();
                            queryBuilderL5.equal(property8, 4L);
                            queryBuilderL5.equal(DetailEntity_.from, 3L);
                            queryBuilderL5.equal(DetailEntity_.isDelete, z7);
                            Property<DetailEntity> property9 = DetailEntity_.isPre;
                            com.cxincx.jz.account.vm.e.d(queryBuilderL5, property9, z7, property9);
                            queryBuilderL5.greater(DetailEntity_.installment, 0L);
                            j3 = time;
                            queryBuilderL5.equal(DetailEntity_.cycleId, cycleEntity.id);
                            Query queryD5 = queryBuilderL5.build();
                            double[] dArr = queryD5.property(DetailEntity_.accountAmount).findDoubles();
                            queryD5.close();
                            if (dArr != null) {
                                dAbs = 0.0d;
                                for (double d7 : dArr) {
                                    dAbs = Math.abs(d7) + dAbs;
                                }
                            }
                            if (cycleEntity.notIncludeSum) {
                                dC = 0.0d;
                            } else {
                                dC = cycleEntity.c();
                            }
                            detailEntity = cycleEntity.detailEntity;
                            if (detailEntity == null) {
                                i10 = this.currency;
                            } else {
                                i10 = detailEntity.currency;
                            }
                            dB2 += com.cxincx.jz.setting.currency.c.b(dC, i10, this.currency) + dAbs;
                        } else {
                            j3 = time;
                        }
                        dAbs = 0.0d;
                        if (cycleEntity.notIncludeSum) {
                            dC = 0.0d;
                        } else {
                            dC = cycleEntity.c();
                        }
                        detailEntity = cycleEntity.detailEntity;
                        if (detailEntity == null) {
                            i10 = this.currency;
                        } else {
                            i10 = detailEntity.currency;
                        }
                        dB2 += com.cxincx.jz.setting.currency.c.b(dC, i10, this.currency) + dAbs;
                    }
                    time = j3;
                    z7 = false;
                }
                d = dB2;
            }
        }
        this.balanceCurrency = com.cxincx.jz.core.util.d.A((this.sumIncomeCurrency - this.sumSpeedingCurrency) - d);
        this.sumIncomeCurrency = com.cxincx.jz.core.util.d.A(this.sumIncomeCurrency);
        double dA = com.cxincx.jz.core.util.d.A(this.sumSpeedingCurrency);
        this.sumSpeedingCurrency = dA;
        this.sumSpeeding = com.cxincx.jz.setting.currency.c.a(dA, this.currency);
        this.sumIncome = com.cxincx.jz.setting.currency.c.a(this.sumIncomeCurrency, this.currency);
        this.balance = com.cxincx.jz.setting.currency.c.a(this.balanceCurrency, this.currency);
    }

    public final com.bumptech.glide.manager.t g() {
        return h(Calendar.getInstance(), false);
    }

    public final com.bumptech.glide.manager.t h(Calendar calendar, boolean z4) {
        l(calendar);
        com.bumptech.glide.manager.t tVar = new com.bumptech.glide.manager.t(3);
        Calendar calendar2 = (Calendar) calendar.clone();
        l(calendar2);
        int iMin = Math.min(this.billingDate, calendar2.getActualMaximum(5));
        if (calendar.get(5) >= iMin) {
            calendar2.set(5, iMin);
        } else {
            calendar2.add(2, -1);
            calendar2.set(5, Math.min(this.billingDate, calendar2.getActualMaximum(5)));
        }
        Calendar calendarK = k(calendar2);
        if (m(calendar, calendarK) > 0) {
            calendar2 = (Calendar) calendar2.clone();
            calendar2.add(2, 1);
            calendarK = k(calendar2);
        }
        tVar.d = calendar2;
        tVar.f1029b = calendarK;
        int iM = m(calendar, calendar2);
        boolean z7 = !this.isInclude ? iM <= 0 : iM < 0;
        tVar.c = z7;
        if (!z4 && z7) {
            long j3 = this.repayMark;
            if (j3 > 0 && j3 > 0) {
                Calendar calendar3 = Calendar.getInstance();
                calendar3.setTimeInMillis(j3);
                l(calendar3);
                if (m(calendar3, calendar2) >= 0 && m(calendar3, calendarK) <= 0) {
                    Calendar calendar4 = (Calendar) calendar2.clone();
                    calendar4.add(2, 1);
                    Calendar calendarK2 = k(calendar4);
                    tVar.d = calendar4;
                    tVar.f1029b = calendarK2;
                    tVar.c = false;
                }
            }
        }
        return tVar;
    }

    public final void i() {
        Query queryD;
        if (this.type == 2) {
            this.maxLimit = this.limit;
            if (this.shareId > 0) {
                QueryBuilder queryBuilderL = com.cxincx.jz.core.db.h.n(AccountEntity.class).l();
                queryBuilderL.equal(AccountEntity_.isDelete, false);
                queryBuilderL.equal(AccountEntity_.shareId, this.shareId);
                queryBuilderL.or();
                queryBuilderL.equal(AccountEntity_.id, this.shareId);
                queryD = queryBuilderL.build();
            } else {
                QueryBuilder queryBuilderL2 = com.cxincx.jz.core.db.h.n(AccountEntity.class).l();
                queryBuilderL2.equal(AccountEntity_.isDelete, false);
                queryBuilderL2.equal(AccountEntity_.shareId, this.id);
                queryD = queryBuilderL2.build();
            }
            List<AccountEntity> listR = queryD.find();
            queryD.close();
            if (listR.size() >= 1) {
                Iterator it = listR.iterator();
                while (it.hasNext()) {
                    double d = ((AccountEntity) it.next()).limit;
                    if (d > this.maxLimit) {
                        this.maxLimit = d;
                    }
                }
                for (AccountEntity accountEntity : listR) {
                    if (accountEntity.id != this.id) {
                        accountEntity.f(com.cxincx.jz.core.db.h.n(DetailEntity.class), null, null, false);
                        this.maxLimit += accountEntity.balanceCurrency;
                    }
                }
            }
        }
    }

    public final void j() {
        double d = 0.0d;
        int i10 = 2;
        if (this.type != 2) {
            return;
        }
        com.bumptech.glide.manager.t tVarG = g();
        Calendar calendarP = tVarG.c ? (Calendar) tVarG.d : p((Calendar) tVarG.d);
        if (!this.isInclude) {
            calendarP.add(5, 1);
        }
        Date time = calendarP.getTime();
        QueryBuilder queryBuilderL = com.cxincx.jz.core.db.h.n(DetailEntity.class).l();
        queryBuilderL.equal(DetailEntity_.isDelete, false);
        Property<DetailEntity> property = DetailEntity_.isPre;
        com.cxincx.jz.account.vm.e.d(queryBuilderL, property, false, property);
        queryBuilderL.greaterOrEqual(DetailEntity_.time, time);
        queryBuilderL.equal(DetailEntity_.accountId, this.id);
        queryBuilderL.or();
        queryBuilderL.equal(DetailEntity_.account2Id, this.id);
        queryBuilderL.filter(obj -> new a2.a(23, this).b(obj));
        Query queryD = queryBuilderL.build();
        List<DetailEntity> listR = queryD.find();
        queryD.close();
        double d7 = 0.0d;
        double dH = 0.0d;
        double d10 = 0.0d;
        for (DetailEntity detailEntity : listR) {
            int i11 = detailEntity.detailType;
            if (i11 == 0) {
                dH += com.cxincx.jz.setting.currency.c.h(this.currency, detailEntity);
            } else {
                if (i11 == 3 || i11 == i10) {
                    d = d7;
                    if (detailEntity.account.getTarget().id == this.id) {
                        dH += com.cxincx.jz.setting.currency.c.h(this.currency, detailEntity);
                    }
                } else if (i11 == 4) {
                    double dH2 = com.cxincx.jz.setting.currency.c.h(this.currency, detailEntity);
                    if (!"退款".equals(detailEntity.itemTypeName)) {
                        d = d7;
                        if ("账单分期".equals(detailEntity.itemTypeName) && dH2 < d) {
                            dH += dH2 * (-1.0d);
                        }
                    } else if (dH2 > d7) {
                        d = d7;
                        DetailEntity detailEntity2 = (DetailEntity) com.cxincx.jz.core.db.h.n(DetailEntity.class).d(detailEntity.cycleId);
                        if (detailEntity2 != null && detailEntity2.account.getTargetId() == this.id && detailEntity2.time.getTime() >= time.getTime()) {
                            d10 += dH2;
                        }
                    } else {
                        d = d7;
                        dH += dH2 * (-1.0d);
                    }
                }
                d7 = d;
                i10 = 2;
            }
            d = d7;
            d7 = d;
            i10 = 2;
        }
        f(com.cxincx.jz.core.db.h.n(DetailEntity.class), null, null, false);
        double dMax = Math.max(com.cxincx.jz.core.util.d.A((this.sumSpeedingCurrency - this.sumIncomeCurrency) - (dH - d10)), d7);
        this.sumRepayCurrency = dMax;
        this.sumRepay = com.cxincx.jz.setting.currency.c.a(dMax, this.currency);
    }

    public final Calendar k(Calendar calendar) {
        Calendar calendar2 = (Calendar) calendar.clone();
        if (this.repayDayType == 0) {
            calendar2.set(5, Math.min(this.repayDate, calendar2.getActualMaximum(5)));
            if (calendar2.getTimeInMillis() <= calendar.getTimeInMillis()) {
                calendar2.add(2, 1);
                calendar2.set(5, Math.min(this.repayDate, calendar2.getActualMaximum(5)));
            }
        } else {
            calendar2.add(5, this.repayDate);
        }
        l(calendar2);
        return calendar2;
    }

    public final String n(Context context, boolean z4, boolean z7) {
        if (this.expireDate == null) {
            return null;
        }
        Date date = new Date();
        if (date.getTime() > com.cxincx.jz.setting.cycle.m.n(this.expireDate).getTime()) {
            return "<font color='" + com.cxincx.jz.core.util.c.b(context) + "'>" + o(context.getString(com.cxincx.jz.R.string.account_create_expire_tip2, o1.h.v(this.expireDate.getTime())), z4) + "</font>";
        }
        int iJ = com.cxincx.jz.setting.cycle.m.j(date, this.expireDate) - 1;
        if (this.expireShowOnly && iJ >= 100 && !z7) {
            return null;
        }
        if (iJ == 0) {
            return "<font color='" + com.cxincx.jz.core.util.c.b(context) + "'>" + o(context.getString(com.cxincx.jz.R.string.account_create_expire_tip3, o1.h.v(this.expireDate.getTime())), z4) + "</font>";
        }
        return "<font color='" + com.cxincx.jz.core.util.c.j(context) + "'>" + o(context.getString(com.cxincx.jz.R.string.account_create_expire_tip, o1.h.v(this.expireDate.getTime()), Integer.valueOf(iJ)), z4) + "</font>";
    }

    public final Calendar p(Calendar calendar) {
        Calendar calendar2 = Calendar.getInstance();
        calendar2.setTimeInMillis(calendar.getTimeInMillis());
        calendar2.add(2, -1);
        calendar2.set(5, Math.min(calendar2.getActualMaximum(5), this.billingDate));
        l(calendar2);
        return calendar2;
    }

    public final long q() {
        com.bumptech.glide.manager.t tVarH = h(Calendar.getInstance(), true);
        Calendar calendar = (Calendar) tVarH.f1029b;
        if (!tVarH.c) {
            return calendar.getTimeInMillis();
        }
        Calendar calendar2 = (Calendar) ((Calendar) tVarH.d).clone();
        calendar2.add(2, 1);
        return k(calendar2).getTimeInMillis();
    }

    public final String r() {
        if (this.typeName == null) {
            int i10 = this.type;
            if (i10 < 0 || i10 > 7) {
                AccountGroupEntity accountGroupEntity = (AccountGroupEntity) com.cxincx.jz.core.db.h.n(AccountGroupEntity.class).d(this.type);
                this.typeName = accountGroupEntity == null ? "" : accountGroupEntity.name;
            } else {
                this.typeName = BaseApplication.f1092a.getResources().getStringArray(com.cxincx.jz.R.array.account_type_name)[this.type];
            }
        }
        return this.typeName;
    }

    public final com.cxincx.jz.account.vm.l s() {
        double dB;
        if (this.type != 2) {
            return null;
        }
        long j3 = this.id;
        QueryBuilder queryBuilderL = com.cxincx.jz.core.db.h.n(CreditManageFeeEntity.class).l();
        queryBuilderL.equal(CreditManageFeeEntity_.accountId, j3);
        Query queryD = queryBuilderL.build();
        CreditManageFeeEntity creditManageFeeEntity = (CreditManageFeeEntity) queryD.findFirst();
        queryD.close();
        if (creditManageFeeEntity == null) {
            return null;
        }
        com.cxincx.jz.account.vm.l lVar = new com.cxincx.jz.account.vm.l();
        if (creditManageFeeEntity.startTime != null && System.currentTimeMillis() < creditManageFeeEntity.startTime.getTime()) {
            lVar.f1232a = true;
            return lVar;
        }
        Date dateA = creditManageFeeEntity.a();
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(dateA);
        calendar.add(1, 1);
        calendar.add(5, -1);
        Date dateN = com.cxincx.jz.setting.cycle.m.n(calendar.getTime());
        QueryBuilder queryBuilderL2 = com.cxincx.jz.core.db.h.n(DetailEntity.class).l();
        queryBuilderL2.equal(DetailEntity_.isDelete, false);
        queryBuilderL2.equal(DetailEntity_.accountId, this.id);
        Property<DetailEntity> property = DetailEntity_.detailType;
        queryBuilderL2.notEqual(property, 4L);
        queryBuilderL2.notEqual(property, 1L);
        Property<DetailEntity> property2 = DetailEntity_.isPre;
        com.cxincx.jz.account.vm.e.d(queryBuilderL2, property2, false, property2);
        queryBuilderL2.between(DetailEntity_.time, dateA, dateN);
        if (creditManageFeeEntity.type == 0) {
            queryBuilderL2.between(DetailEntity_.currencyRate, 0L, 0L);
            queryBuilderL2.notEqual(DetailEntity_.from, 3L);
            queryBuilderL2.or();
            queryBuilderL2.lessOrEqual(DetailEntity_.installment, 1L);
        }
        Query queryD2 = queryBuilderL2.build();
        int i10 = creditManageFeeEntity.type;
        if (i10 == 0) {
            long jD = queryD2.count();
            if (jD >= ((int) creditManageFeeEntity.value)) {
                lVar.f1232a = true;
            } else {
                lVar.f1233b = BaseApplication.f1092a.getString(com.cxincx.jz.R.string.credit_fee_info_count, o1.h.v(dateN.getTime()), Long.valueOf(((long) ((int) creditManageFeeEntity.value)) - jD));
            }
        } else if (i10 == 1) {
            if (com.cxincx.jz.setting.currency.c.i(this.currency)) {
                dB = (queryD2).property(DetailEntity_.amount).sumDouble();
            } else {
                List listR = queryD2.find();
                int i11 = this.currency;
                double dH = 0.0d;
                if (!k0.a.B(listR)) {
                    Iterator it = listR.iterator();
                    while (it.hasNext()) {
                        dH += com.cxincx.jz.setting.currency.c.h(i11, (DetailEntity) it.next());
                    }
                }
                dB = dH;
            }
            if (dB >= creditManageFeeEntity.value) {
                lVar.f1232a = true;
            } else {
                lVar.f1233b = BaseApplication.f1092a.getString(com.cxincx.jz.R.string.credit_fee_info_amount, o1.h.v(dateN.getTime()), com.cxincx.jz.utils.b.e(creditManageFeeEntity.value - dB));
            }
        } else if (i10 == 2) {
            List listR2 = queryD2.find();
            HashSet hashSet = new HashSet();
            Iterator it2 = listR2.iterator();
            while (it2.hasNext()) {
                hashSet.add(o1.h.t(((DetailEntity) it2.next()).time.getTime()));
            }
            if (hashSet.size() >= ((int) creditManageFeeEntity.value)) {
                lVar.f1232a = true;
            } else {
                lVar.f1233b = BaseApplication.f1092a.getString(com.cxincx.jz.R.string.credit_fee_info_month, o1.h.v(dateN.getTime()), Integer.valueOf(((int) creditManageFeeEntity.value) - hashSet.size()));
            }
        }
        queryD2.close();
        return lVar;
    }
}
