package com.cxincx.jz.core.util;

import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import androidx.core.util.Pair;
import com.cxincx.jz.entity.AccountBookEntity;
import com.cxincx.jz.entity.BudgetItemEntity;
import com.cxincx.jz.entity.BudgetItemEntity_;
import com.cxincx.jz.entity.CycleEntity;
import com.cxincx.jz.entity.CycleEntity_;
import com.cxincx.jz.entity.DetailEntity;
import com.cxincx.jz.entity.MemberEntity;
import com.cxincx.jz.entity.MemberEntity_;
import com.cxincx.jz.entity.ShopEntity;
import com.cxincx.jz.entity.ShopEntity_;
import com.cxincx.jz.entity.ShopGroupEntity;
import io.objectbox.Property;
import io.objectbox.query.Query;
import io.objectbox.query.QueryBuilder;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Result;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.jvm.internal.k;
import kotlin.reflect.w;

/* JADX INFO: loaded from: classes3.dex */
public abstract class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static volatile Handler f8655a;

    public static float a(float f3) {
        return f3 <= 0.04045f ? f3 / 12.92f : (float) Math.pow((f3 + 0.055f) / 1.055f, 2.4000000953674316d);
    }

    public static float b(float f3) {
        return f3 <= 0.0031308f ? f3 * 12.92f : (float) ((Math.pow(f3, 0.4166666567325592d) * 1.0549999475479126d) - 0.054999999701976776d);
    }



    public static final boolean e(char c, char c10, boolean z4) {
        if (c == c10) {
            return true;
        }
        if (!z4) {
            return false;
        }
        char upperCase = Character.toUpperCase(c);
        char upperCase2 = Character.toUpperCase(c10);
        return upperCase == upperCase2 || Character.toLowerCase(upperCase) == Character.toLowerCase(upperCase2);
    }

    public static int f(float f3, int i10, int i11) {
        if (i10 == i11) {
            return i10;
        }
        float f7 = ((i10 >> 24) & 255) / 255.0f;
        float f10 = ((i11 >> 24) & 255) / 255.0f;
        float fA = a(((i10 >> 16) & 255) / 255.0f);
        float fA2 = a(((i10 >> 8) & 255) / 255.0f);
        float fA3 = a((i10 & 255) / 255.0f);
        float fA4 = a(((i11 >> 16) & 255) / 255.0f);
        float fA5 = a(((i11 >> 8) & 255) / 255.0f);
        float fA6 = a((i11 & 255) / 255.0f);
        float fB = androidx.appcompat.app.f.b(f10, f7, f3, f7);
        float fB2 = androidx.appcompat.app.f.b(fA4, fA, f3, fA);
        float fB3 = androidx.appcompat.app.f.b(fA5, fA2, f3, fA2);
        float fB4 = androidx.appcompat.app.f.b(fA6, fA3, f3, fA3);
        float fB5 = b(fB2) * 255.0f;
        float fB6 = b(fB3) * 255.0f;
        return Math.round(b(fB4) * 255.0f) | (Math.round(fB5) << 16) | (Math.round(fB * 255.0f) << 24) | (Math.round(fB6) << 8);
    }

    public static void g() {
        for (AccountBookEntity accountBookEntity : (List<AccountBookEntity>) com.cxincx.jz.core.db.h.n(AccountBookEntity.class).g()) {
            QueryBuilder queryBuilderL = com.cxincx.jz.core.db.h.n(BudgetItemEntity.class).l();
            queryBuilderL.equal(BudgetItemEntity_.isDefault, true);
            queryBuilderL.equal(BudgetItemEntity_.bookId, accountBookEntity.id);
            Query queryD = queryBuilderL.build();
            boolean z4 = queryD.count() == 0;
            queryD.close();
            if (z4) {
                com.cxincx.jz.core.db.h.n(BudgetItemEntity.class).j(BudgetItemEntity.c(accountBookEntity.id, false));
                j7.c.a("fixBudget book id " + accountBookEntity.id);
            }
        }
    }

    public static void h() {
        QueryBuilder queryBuilderL = com.cxincx.jz.core.db.h.n(CycleEntity.class).l();
        Property<CycleEntity> property = CycleEntity_.bookId;
        queryBuilderL.isNull(property);
        queryBuilderL.or();
        queryBuilderL.equal(property, 0L);
        Query queryD = queryBuilderL.build();
        List listR = queryD.find();
        queryD.close();
        if (k0.a.C(listR)) {
            for (int i10 = 0; i10 < listR.size(); i10++) {
                CycleEntity cycleEntity = (CycleEntity) listR.get(i10);
                cycleEntity.j();
                if (cycleEntity.order == 0) {
                    cycleEntity.order = cycleEntity.id;
                }
                DetailEntity detailEntity = cycleEntity.detailEntity;
                if (detailEntity != null && detailEntity.accountBook.getTarget() != null) {
                    cycleEntity.bookId = cycleEntity.detailEntity.accountBook.getTarget().id;
                }
            }
            com.cxincx.jz.core.db.h.n(CycleEntity.class).k(listR);
            w.E("fixCycleBook");
        }
        QueryBuilder queryBuilderL2 = com.cxincx.jz.core.db.h.n(CycleEntity.class).l();
        Property<CycleEntity> property2 = CycleEntity_.order;
        queryBuilderL2.isNull(property2);
        queryBuilderL2.or();
        queryBuilderL2.equal(property2, 0L);
        Query queryD2 = queryBuilderL2.build();
        List listR2 = queryD2.find();
        queryD2.close();
        if (k0.a.C(listR2)) {
            for (int i11 = 0; i11 < listR2.size(); i11++) {
                CycleEntity cycleEntity2 = (CycleEntity) listR2.get(i11);
                cycleEntity2.order = cycleEntity2.id;
            }
            com.cxincx.jz.core.db.h.n(CycleEntity.class).k(listR2);
            w.E("fixBudgetOrder");
        }
    }

    public static void i() {
        QueryBuilder queryBuilderL = com.cxincx.jz.core.db.h.n(MemberEntity.class).l();
        queryBuilderL.isNull(MemberEntity_.icon);
        Query queryD = queryBuilderL.build();
        List<MemberEntity> listR = queryD.find();
        queryD.close();
        if (k0.a.C(listR)) {
            for (MemberEntity memberEntity : listR) {
                memberEntity.icon = com.cxincx.jz.core.db.h.s(memberEntity.name);
            }
            com.cxincx.jz.core.db.h.n(MemberEntity.class).k(listR);
            j7.c.a("fixMemberIcon");
        }
    }

    public static void j() {
        if (com.cxincx.jz.core.db.h.n(ShopGroupEntity.class).c(1L) == 0) {
            for (AccountBookEntity accountBookEntity : (List<AccountBookEntity>) com.cxincx.jz.core.db.h.n(AccountBookEntity.class).g()) {
                ShopGroupEntity shopGroupEntity = new ShopGroupEntity();
                shopGroupEntity.bookId = accountBookEntity.id;
                shopGroupEntity.name = "默认分组";
                com.cxincx.jz.core.db.h.n(ShopGroupEntity.class).j(shopGroupEntity);
                QueryBuilder queryBuilderL = com.cxincx.jz.core.db.h.n(ShopEntity.class).l();
                queryBuilderL.equal(ShopEntity_.bookId, accountBookEntity.id);
                Query queryD = queryBuilderL.build();
                List listR = queryD.find();
                queryD.close();
                if (k0.a.C(listR)) {
                    Iterator it = listR.iterator();
                    while (it.hasNext()) {
                        ((ShopEntity) it.next()).group.setTarget(shopGroupEntity);
                    }
                    com.cxincx.jz.core.db.h.n(ShopEntity.class).k(listR);
                }
            }
            w.E("fixShopGroup");
        }
    }



    public static Handler m() {
        if (f8655a == null) {
            synchronized (i.class) {
                try {
                    if (f8655a == null) {
                        f8655a = new Handler(Looper.getMainLooper());
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f8655a;
    }






    public static final boolean s(char c) {
        return Character.isWhitespace(c) || Character.isSpaceChar(c);
    }

    public static void t(Runnable runnable) {
        if (Looper.getMainLooper() == Looper.myLooper()) {
            runnable.run();
        } else {
            m().post(runnable);
        }
    }


}
