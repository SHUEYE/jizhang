package t0;

import androidx.appcompat.app.f;
import com.cxincx.jz.core.db.h;
import com.cxincx.jz.core.db.q;
import com.cxincx.base.activity.BaseApplication;
import com.cxincx.jz.entity.BudgetItemEntity;
import com.cxincx.jz.entity.BudgetItemEntity_;
import com.rd.animation.type.AnimationType;
import com.rd.draw.data.Orientation;
import io.objectbox.query.Query;
import io.objectbox.query.QueryBuilder;
import java.io.File;
import java.io.UnsupportedEncodingException;
import java.lang.reflect.InvocationTargetException;
import java.nio.charset.Charset;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import kotlin.jvm.internal.k;
import net.lingala.zip4j.exception.ZipException;

/* JADX INFO: loaded from: classes3.dex */
public abstract class b {
    public static final boolean a(int i10, int i11, int i12, byte[] a3, byte[] bArr) {
        k.e(a3, "a");
        for (int i13 = 0; i13 < i12; i13++) {
            if (a3[i13 + i10] != bArr[i13 + i11]) {
                return false;
            }
        }
        return true;
    }

    public static final void b(long j3, long j4, long j9) {
        if ((j4 | j9) < 0 || j4 > j3 || j3 - j4 < j9) {
            throw new ArrayIndexOutOfBoundsException("size=" + j3 + " offset=" + j4 + " byteCount=" + j9);
        }
    }


    public static void d() {
        QueryBuilder queryBuilderL = h.n(BudgetItemEntity.class).l();
        queryBuilderL.isNull(BudgetItemEntity_.groupId);
        Query queryD = queryBuilderL.build();
        List<BudgetItemEntity> listR = queryD.find();
        queryD.close();
        if (!k0.a.C(listR)) {
            j7.c.a("fixBudgetGroup none");
            return;
        }
        j7.c.a("fixBudgetGroup " + listR.size());
        for (BudgetItemEntity budgetItemEntity : listR) {
            budgetItemEntity.group.setTarget(q.p(budgetItemEntity.bookId));
        }
        h.n(BudgetItemEntity.class).k(listR);
    }

    public static int e(r7.a aVar, int i10) {
        int i11;
        int i12;
        if (aVar == null) {
            return 0;
        }
        Orientation orientationB = aVar.b();
        Orientation orientation = Orientation.HORIZONTAL;
        if (orientationB == orientation) {
            if (aVar.b() == orientation) {
                i12 = i(aVar, i10);
            } else {
                i12 = aVar.f8913a;
                if (aVar.a() == AnimationType.DROP) {
                    i12 *= 3;
                }
            }
            return i12 + aVar.c;
        }
        if (aVar.b() == orientation) {
            i11 = aVar.f8913a;
            if (aVar.a() == AnimationType.DROP) {
                i11 *= 3;
            }
        } else {
            i11 = i(aVar, i10);
        }
        return i11 + aVar.d;
    }

    public static o9.e g(o9.k kVar, String str) throws ZipException {
        return null;
    }


    public static int i(r7.a aVar, int i10) {
        int i11 = aVar.f8926q;
        int i12 = aVar.f8913a;
        int i13 = aVar.g;
        int i14 = aVar.f8914b;
        int i15 = 0;
        for (int i16 = 0; i16 < i11; i16++) {
            int i17 = i13 / 2;
            int i18 = i12 + i17 + i15;
            if (i10 == i16) {
                return i18;
            }
            i15 = i12 + i14 + i17 + i18;
        }
        return aVar.a() == AnimationType.DROP ? (i12 * 2) + i15 : i15;
    }

    public static String j() {
        StringBuilder sb = new StringBuilder();
        sb.append(BaseApplication.f1092a.getFilesDir().getPath());
        return f.q(sb, File.separator, "images");
    }

    public static String k() {
        String str = new SimpleDateFormat("yyyyMMdd_HHmmss", Locale.getDefault()).format(new Date()) + ".jpg";
        StringBuilder sb = new StringBuilder();
        sb.append(j());
        return f.q(sb, File.separator, str);
    }

    public static void l(String str) {
        try {
            Class<?> cls = Class.forName(str);
            try {
                throw new RuntimeException("Expected instanceof GlideModule, but found: " + cls.getDeclaredConstructor(null).newInstance(null));
            } catch (IllegalAccessException e2) {
                m(cls, e2);
                throw null;
            } catch (InstantiationException e5) {
                m(cls, e5);
                throw null;
            } catch (NoSuchMethodException e10) {
                m(cls, e10);
                throw null;
            } catch (InvocationTargetException e11) {
                m(cls, e11);
                throw null;
            }
        } catch (ClassNotFoundException e12) {
            throw new IllegalArgumentException("Unable to find GlideModule implementation", e12);
        }
    }

    public static void m(Class cls, ReflectiveOperationException reflectiveOperationException) {
        throw new RuntimeException("Unable to instantiate GlideModule implementation for " + cls, reflectiveOperationException);
    }

    public void f(Object d0Var, float f3, float f7) {
    }
}
