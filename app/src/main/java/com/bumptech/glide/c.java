package com.bumptech.glide;

import android.app.Activity;
import android.app.ActivityManager;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.text.TextUtils;
import com.cxincx.jz.core.db.q;
import com.cxincx.jz.base.XxActivity;
import com.cxincx.jz.entity.BudgetItemEntity;
import com.cxincx.jz.entity.BudgetItemEntity_;
import com.cxincx.jz.main.MainActivity;
import io.objectbox.query.Query;
import io.objectbox.query.QueryBuilder;
import java.util.Calendar;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import kotlin.reflect.w;

/* JADX INFO: loaded from: classes.dex */
public abstract class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static String f751a;


    public static long b(long j3, long j4, long j9) {
        if (j4 <= j9) {
            if (j3 < j4) {
                return j4;
            }
            return j3 > j9 ? j9 : j3;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + j9 + " is less than minimum " + j4 + '.');
    }

    public static int c(Context context) {
        try {
            return context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionCode;
        } catch (Exception e2) {
            e2.printStackTrace();
            return -1;
        }
    }

    public static String d(ContextWrapper contextWrapper) {
        Exception e2;
        String str;
        try {
            str = contextWrapper.getPackageManager().getPackageInfo(contextWrapper.getPackageName(), 0).versionName;
            if (str != null) {
                try {
                    if (str.length() > 0) {
                        return str;
                    }
                } catch (Exception e5) {
                    e2 = e5;
                    e2.printStackTrace();
                    return str;
                }
            }
            return "";
        } catch (Exception e10) {
            e2 = e10;
            str = "";
            return str;
        }
    }

    public static double e(int i10) {
        if ((i10 & 2) != 0) {
            double d = i10 >> 2;
            return (i10 & 1) != 0 ? d / 100.0d : d;
        }
        double dLongBitsToDouble = Double.longBitsToDouble(((long) (i10 & (-4))) << 32);
        return (i10 & 1) != 0 ? dLongBitsToDouble / 100.0d : dLongBitsToDouble;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */

    public static int g() {
        try {
            String strC = d3.b.c("vlt");
            if (TextUtils.isEmpty(strC)) {
                return 100;
            }
            return Integer.parseInt(strC);
        } catch (Exception unused) {
            return 100;
        }
    }

    public static void h(XxActivity xxActivity) {
        boolean zMoveTaskToBack;
        j7.c.a("moveTaskToBack");
        try {
            zMoveTaskToBack = xxActivity.moveTaskToBack(true);
        } catch (Exception e2) {
            e2.printStackTrace();
            zMoveTaskToBack = false;
        }
        if (zMoveTaskToBack) {
            return;
        }
        j7.c.a("moveTaskToBack failure, use startHome");
        try {
            Intent intent = new Intent();
            intent.setAction("android.intent.action.MAIN");
            intent.setFlags(268435456);
            intent.addCategory("android.intent.category.HOME");
            xxActivity.startActivity(intent);
        } catch (Exception unused) {
            j7.c.a("startHome failure, finish");
            xxActivity.finish();
        }
    }

    public static void i(Runnable runnable, int i10) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        runnable.run();
        long jAbs = ((long) i10) - Math.abs(System.currentTimeMillis() - jCurrentTimeMillis);
        if (jAbs > 0) {
            try {
                j7.c.a("sleep " + jAbs);
                Thread.sleep(jAbs);
            } catch (InterruptedException unused) {
            }
        }
    }

    public static void j() {
        Date dateP;
        Date dateM;
        QueryBuilder queryBuilderL = com.cxincx.jz.core.db.h.n(BudgetItemEntity.class).l();
        int i10 = 1;
        queryBuilderL.equal(BudgetItemEntity_.isRepeat, true);
        queryBuilderL.equal(BudgetItemEntity_.isCarryOver, true);
        queryBuilderL.less(BudgetItemEntity_.nextCarryOverTime, new Date());
        Query queryD = queryBuilderL.build();
        List<BudgetItemEntity> listR = queryD.find();
        queryD.close();
        if (k0.a.C(listR)) {
            long _cycleM;
            try {
                _cycleM = com.cxincx.jz.setting.cycle.m.m();
            } catch (Throwable _t) {
                throw new RuntimeException(_t);
            }
            if (Math.abs(System.currentTimeMillis() - _cycleM) > 108000000) {
                w.x("time error, skip execute budget");
                return;
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            for (BudgetItemEntity budgetItemEntity : listR) {
                while (budgetItemEntity.nextCarryOverTime <= jCurrentTimeMillis) {
                    Calendar calendar = Calendar.getInstance();
                    calendar.setTimeInMillis(budgetItemEntity.nextCarryOverTime);
                    budgetItemEntity.nextCarryOverTime = budgetItemEntity.a(calendar.getTimeInMillis());
                    int i11 = budgetItemEntity.type;
                    if (i11 == i10) {
                        calendar.add(i10, -1);
                        Date time = calendar.getTime();
                        Calendar calendar2 = Calendar.getInstance();
                        calendar2.setTime(time);
                        dateP = com.cxincx.jz.core.util.d.w(calendar2, false);
                        dateM = com.cxincx.jz.core.util.d.v(time);
                    } else if (i11 == 2) {
                        calendar.add(5, -7);
                        Date time2 = calendar.getTime();
                        dateP = com.cxincx.jz.core.util.d.s(time2);
                        dateM = com.cxincx.jz.core.util.d.r(time2);
                    } else {
                        calendar.add(2, -1);
                        Date time3 = calendar.getTime();
                        dateP = com.cxincx.jz.core.util.d.p(time3);
                        dateM = com.cxincx.jz.core.util.d.m(time3);
                    }
                    Date date = dateM;
                    Date date2 = dateP;
                    long timeInMillis = calendar.getTimeInMillis();
                    long j3 = jCurrentTimeMillis;
                    double d = budgetItemEntity.carryOverAmount + budgetItemEntity.amount;
                    budgetItemEntity.carryOverAmount = ((budgetItemEntity.isRepeat ? timeInMillis <= budgetItemEntity.transferValidTime ? budgetItemEntity.transferAmount : 0.0d : budgetItemEntity.transferAmount) + d) - q.i(date2, date, k0.a.H(budgetItemEntity.itemTypes), k0.a.H(budgetItemEntity.accounts), k0.a.H(budgetItemEntity.members), k0.a.H(budgetItemEntity.shops), k0.a.H(budgetItemEntity.tags), budgetItemEntity.detailType, budgetItemEntity.bookId);
                    jCurrentTimeMillis = j3;
                    i10 = 1;
                }
            }
            o1.a.t();
            com.cxincx.jz.core.db.h.n(BudgetItemEntity.class).k(listR);
            da.e.b().e(new r3.a());
            o1.a.c = false;
        }
    }

    public static void k(MainActivity mainActivity, boolean z4) {
        try {
            Iterator<ActivityManager.AppTask> it = ((ActivityManager) mainActivity.getSystemService("activity")).getAppTasks().iterator();
            while (it.hasNext()) {
                it.next().setExcludeFromRecents(z4);
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public static void l(Context context, boolean z4, boolean z7, com.cxincx.jz.detail.widget.m mVar) {
        v0.b bVar = new v0.b(context);
        boolean[] zArr = {z4, z7};
        int i10 = com.cxincx.jz.R.array.detail_include_setting;
        bVar.d = context.getString(com.cxincx.jz.R.string.detail_include_setting2);
        com.cxincx.jz.detail.widget.l lVar = new com.cxincx.jz.detail.widget.l(0, mVar);
        bVar.c = context.getResources().getStringArray(i10);
        bVar.f9150e = zArr;
        bVar.g = lVar;
        bVar.f9151f = context.getString(com.cxincx.jz.R.string.action_close);
        if (context instanceof Activity) {
            bVar.e().show();
        } else {
            k0.a.F(bVar.e());
        }
    }

    public static e9.b m(e9.d dVar, int i10) {
        kotlin.jvm.internal.k.e(dVar, "<this>");
        boolean z4 = i10 > 0;
        Integer numValueOf = Integer.valueOf(i10);
        if (z4) {
            if (dVar.c <= 0) {
                i10 = -i10;
            }
            return new e9.b(dVar.f6228a, dVar.f6229b, i10);
        }
        throw new IllegalArgumentException("Step must be positive, was: " + numValueOf + '.');
    }

    public static e9.d n(int i10, int i11) {
        if (i11 > Integer.MIN_VALUE) {
            return new e9.d(i10, i11 - 1, 1);
        }
        e9.d dVar = e9.d.d;
        return e9.d.d;
    }
}
