package com.cxincx.jz.detail.selector;

import com.cxincx.base.activity.BaseApplication;
import com.cxincx.jz.entity.AccountEntity;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AccountEntity f1486a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public double f1487b;

    public e(AccountEntity accountEntity, double d) {
        this.f1486a = accountEntity;
        this.f1487b = d;
    }

    public static double a(List list) {
        double d = 0.0d;
        if (k0.a.C(list)) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                d += ((e) it.next()).f1487b;
            }
        }
        return com.cxincx.jz.core.util.d.A(d);
    }

    public static String b(List list) {
        if (list == null || list.size() < 2) {
            return BaseApplication.f1092a.getString(com.cxincx.jz.R.string.account_multi_none);
        }
        StringBuilder sb = new StringBuilder();
        int size = list.size();
        for (int i10 = 0; i10 < size; i10++) {
            e eVar = (e) list.get(i10);
            String str = eVar.f1486a.name;
            if (str != null && str.length() > 7) {
                str = str.substring(0, 7) + "…";
            }
            sb.append(str);
            sb.append(" ");
            sb.append(com.cxincx.jz.utils.b.a(eVar.f1487b));
            if (i10 < size - 1) {
                sb.append("\n");
            }
        }
        return sb.toString();
    }
}
