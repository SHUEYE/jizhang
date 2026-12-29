package com.cxincx.jz.setting.auto.accessibility;

import com.cxincx.jz.core.db.h;
import com.cxincx.jz.core.db.q;
import com.cxincx.jz.entity.AccountEntity;
import com.cxincx.jz.entity.ConfigEntity;
import com.cxincx.jz.entity.DetailEntity;
import com.cxincx.jz.setting.auto.service.AutoService;

/* JADX INFO: loaded from: classes3.dex */
public final class a extends com.cxincx.jz.core.db.a {
    public final /* synthetic */ AutoService d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f246e;

    public a(AutoService autoService, boolean z4) {
        this.d = autoService;
        this.f246e = z4;
    }

    public static String s(int i10) {
        if (i10 >= 0) {
            return ConfigEntity.TYPE.get(Integer.valueOf(i10)) + " " + com.cxincx.jz.utils.b.g(q.o(i10, com.cxincx.jz.core.state.d.I ? -1L : com.cxincx.jz.core.state.d.f9455k));
        }
        if (i10 == -2) {
            AccountEntity accountEntityK = q.K(com.cxincx.jz.core.state.d.I ? -1L : com.cxincx.jz.core.state.d.f9455k);
            return accountEntityK == null ? "无信用账户" : accountEntityK.name;
        }
        if (i10 != -1) {
            AccountEntity accountEntity = (AccountEntity) h.n(AccountEntity.class).d((i10 * (-1)) - 100);
            if (accountEntity != null && !accountEntity.isDelete) {
                accountEntity.f(h.n(DetailEntity.class), null, null, false);
                return accountEntity.name + " " + com.cxincx.jz.utils.b.e(accountEntity.balanceCurrency);
            }
        }
        return null;
    }
    public final Object d(Object[] objArr) {
        com.cxincx.jz.core.state.d.s();
        return new String[]{s(com.cxincx.jz.core.state.d.f9451i), s(com.cxincx.jz.core.state.d.f9453j)};
    }
    public final void m(Object obj) {
        String[] strArr = (String[]) obj;
        b.f247a = strArr[0];
        b.f248b = strArr[1];
        b.c(this.d, this.f246e);
    }
}
