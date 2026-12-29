package com.cxincx.jz.main.entry;

import android.content.Context;
import androidx.recyclerview.widget.RecyclerView;
import com.cxincx.base.activity.BaseApplication;
import com.cxincx.jz.entity.AppConfigEntity;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import t3.e;
import t3.f;
import t3.g;
import t3.h;
import t3.i;
import t3.j;

/* JADX INFO: loaded from: classes3.dex */
public abstract class d {
    public static t3.c a(Context context, int i10) {
        switch (i10) {
            case 0:
                return new t3.a(context, 7);
            case 1:
                return new t3.a(context, 9);
            case 2:
                return new t3.a(context, 6);
            case 3:
                return new t3.a(context, 11);
            case 4:
                return new t3.d(context, 1);
            case 5:
                return new t3.b(context, 3) {
                    public String c;
                    public final int c() { return com.cxincx.jz.R.drawable.ic_cash_minus; }
                    public final int d() { return 5; }
                    public final String e() { return this.c != null ? this.c : this.f9028a.getString(com.cxincx.jz.R.string.pre_speeding); }
                    public final void f() {
                        io.objectbox.query.QueryBuilder queryBuilderL = com.cxincx.jz.core.db.h.n(com.cxincx.jz.entity.DetailEntity.class).l();
                        queryBuilderL.equal(com.cxincx.jz.entity.DetailEntity_.accountBookId, com.cxincx.jz.core.state.d.s().a().id);
                        queryBuilderL.equal(com.cxincx.jz.entity.DetailEntity_.isDelete, false);
                        queryBuilderL.equal(com.cxincx.jz.entity.DetailEntity_.isPre, true);
                        queryBuilderL.equal(com.cxincx.jz.entity.DetailEntity_.detailType, 0L);
                        io.objectbox.query.Query queryD = queryBuilderL.build();
                        long jD = queryD.count();
                        queryD.close();
                        if (jD > 0) { this.c = this.f9028a.getString(com.cxincx.jz.R.string.home_pre_speeding, Long.valueOf(jD)); }
                    }
                    public final void g() { com.cxincx.jz.detail.PreActivity.start(this.f9028a, 0); }
                };
            case 6:
                return new t3.b(context, 1) {
                    public String c;
                    public final int c() { return com.cxincx.jz.R.drawable.ic_cash_plus; }
                    public final int d() { return 6; }
                    public final String e() { return this.c != null ? this.c : this.f9028a.getString(com.cxincx.jz.R.string.pre_income); }
                    public final void f() {
                        io.objectbox.query.QueryBuilder queryBuilderL = com.cxincx.jz.core.db.h.n(com.cxincx.jz.entity.DetailEntity.class).l();
                        queryBuilderL.equal(com.cxincx.jz.entity.DetailEntity_.accountBookId, com.cxincx.jz.core.state.d.s().a().id);
                        queryBuilderL.equal(com.cxincx.jz.entity.DetailEntity_.isDelete, false);
                        queryBuilderL.equal(com.cxincx.jz.entity.DetailEntity_.isPre, true);
                        queryBuilderL.equal(com.cxincx.jz.entity.DetailEntity_.detailType, 1L);
                        io.objectbox.query.Query queryD = queryBuilderL.build();
                        long jD = queryD.count();
                        queryD.close();
                        if (jD > 0) { this.c = this.f9028a.getString(com.cxincx.jz.R.string.home_pre_income, Long.valueOf(jD)); }
                    }
                    public final void g() { com.cxincx.jz.detail.PreActivity.start(this.f9028a, 1); }
                };
            case 7:
                return new t3.d(context, 0);
            case 8:
                return new h(context, 0);
            case 9:
                return new t3.a(context, 5);
            case 10:
                return new t3.a(context, 4);
            case 11:
                return new t3.a(context, 10);
            default:
                switch (i10) {
                    case 101:
                        return new t3.a(context, 2);
                    case 102:
                        return new t3.a(context, 3);
                    case 103:
                        return new t3.a(context, 1);
                    default:
                        switch (i10) {
                            case 200:
                                return new h(context, 2);
                            case 201:
                                return new h(context, 6);
                            case 202:
                                return new h(context, 3);
                            case 203:
                                return new h(context, 7);
                            case 204:
                                return new h(context, 4);
                            case 205:
                                return new h(context, 5);
                            case 206:
                                return new h(context, 1);
                            default:
                                switch (i10) {
                                    case 300:
                                        return new t3.a(context, 8);
                                    case 301:
                                        return new f(context, 2);
                                    case 302:
                                        return new e(context, 2);
                                    case 303:
                                        return new f(context, 6);
                                    case 304:
                                        return new e(context, 6);
                                    case 305:
                                        return new f(context, 5);
                                    case 306:
                                        return new e(context, 5);
                                    case 307:
                                        return new f(context, 3);
                                    case 308:
                                        return new e(context, 3);
                                    case 309:
                                        return new f(context, 4);
                                    case 310:
                                        return new e(context, 4);
                                    case 311:
                                        return new f(context, 0);
                                    case 312:
                                        return new e(context, 0);
                                    case 313:
                                        return new g(context, 0);
                                    case 314:
                                        return new g(context, 1);
                                    case 315:
                                        return new g(context, 2);
                                    case 316 /* 316 */:
                                        return new f(context, 1);
                                    case 317 /* 317 */:
                                        return new e(context, 1);
                                    default:
                                        return new t3.a(context, 0);
                                }
                        }
                }
        }
    }

    public static ArrayList b(Context context, boolean z4) {
        HomeQuickEntryConfig homeQuickEntryConfig = (HomeQuickEntryConfig) com.cxincx.jz.utils.a.b(HomeQuickEntryConfig.class, AppConfigEntity.c("home_quick_entry", null));
        if (homeQuickEntryConfig == null || k0.a.B(homeQuickEntryConfig.list)) {
            homeQuickEntryConfig = new HomeQuickEntryConfig();
            ArrayList<Integer> arrayList = new ArrayList<>();
            homeQuickEntryConfig.list = arrayList;
            arrayList.add(4);
            homeQuickEntryConfig.list.add(7);
            homeQuickEntryConfig.list.add(6);
            homeQuickEntryConfig.list.add(5);
        }
        ArrayList arrayList2 = new ArrayList();
        for (Integer num : homeQuickEntryConfig.list) {
            if (num.intValue() != -1 && num.intValue() != 8) {
                t3.c cVarA = a(context, num.intValue());
                if (z4) {
                    cVarA.f();
                }
                arrayList2.add(cVarA);
            }
        }
        if (z4) {
            arrayList2.add(new t3.a(context, 0));
        }
        return arrayList2;
    }

    public static int c() {
        int iM = f1.b.m() - f1.b.j(BaseApplication.f1092a, 16.0f);
        float fI = f1.b.i(68.0f);
        float f3 = iM / fI;
        int i10 = (int) f3;
        j7.c.a("quick entry getSpanCount " + iM + " / " + fI + " = " + f3 + " " + i10);
        return Math.max(4, i10);
    }

    public static boolean d(RecyclerView.ViewHolder viewHolder, RecyclerView.ViewHolder viewHolder2, QuickEntryAdapter quickEntryAdapter) {
        if (viewHolder.getItemViewType() != viewHolder2.getItemViewType()) {
            return false;
        }
        int adapterPosition = viewHolder.getAdapterPosition();
        int adapterPosition2 = viewHolder2.getAdapterPosition();
        List<t3.c> data = quickEntryAdapter.getData();
        t3.c cVar = data.get(adapterPosition);
        t3.c cVar2 = data.get(adapterPosition2);
        if (cVar.d() == -1 || cVar2.d() == -1) {
            return false;
        }
        Collections.swap(data, adapterPosition, adapterPosition2);
        quickEntryAdapter.notifyItemMoved(adapterPosition, adapterPosition2);
        return true;
    }

    public static void e(List list) {
        if (list != null) {
            ArrayList<Integer> arrayList = new ArrayList<>(list.size());
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(Integer.valueOf(((t3.c) it.next()).d()));
            }
            HomeQuickEntryConfig homeQuickEntryConfig = new HomeQuickEntryConfig();
            homeQuickEntryConfig.list = arrayList;
            AppConfigEntity.d(com.cxincx.jz.utils.a.f(homeQuickEntryConfig), "home_quick_entry");
        }
    }
}
