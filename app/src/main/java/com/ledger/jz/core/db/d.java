package com.ledger.jz.core.db;

import com.ledger.jz.entity.AccountBookEntity;
import com.ledger.jz.entity.AccountGroupEntity;
import com.ledger.jz.entity.AppConfigEntity;
import com.ledger.jz.entity.ConfigEntity;
import com.ledger.jz.entity.CurrencyEntity;
import com.ledger.jz.entity.DbFixEntity;
import com.ledger.jz.entity.PraiseEntity;
import com.ledger.jz.entity.SearchHistoryEntity;
import kotlin.reflect.w;

/* JADX INFO: loaded from: classes3.dex */
public final class d implements n8.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f307a;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [com.ledger.jz.core.db.h.x(android.app.Application):void, io.objectbox.query.n.<init>(io.objectbox.query.Query, j8.a):void] */
    public /* synthetic */ d(int i10) {
        this.f307a = i10;
    }
    public final void b(Object obj) {
        switch (this.f307a) {
            case 0:
                Class cls = (Class) obj;
                long jCurrentTimeMillis = System.currentTimeMillis();
                if (com.ledger.jz.core.state.d.x() && jCurrentTimeMillis != o1.a.f7872e && !o1.a.c && Math.abs(jCurrentTimeMillis - o1.a.d) >= 2000) {
                    if (ConfigEntity.class == cls || AppConfigEntity.class == cls || AccountGroupEntity.class == cls || SearchHistoryEntity.class == cls || PraiseEntity.class == cls || CurrencyEntity.class == cls || AccountBookEntity.class == cls || DbFixEntity.class == cls || cls.getSimpleName().contains("Map")) {
                        w.t("QuickSyncManager", "ignore ".concat(cls.getSimpleName()));
                    } else {
                        w.t("QuickSyncManager", "updateDbChanged " + cls.getSimpleName() + " " + jCurrentTimeMillis);
                        com.ledger.jz.core.state.d.A(Long.valueOf(jCurrentTimeMillis), "quick_sync_time");
                        o1.a.f7872e = jCurrentTimeMillis;
                    }
                    break;
                }
                break;
            default:
                break;
        }
    }
}
