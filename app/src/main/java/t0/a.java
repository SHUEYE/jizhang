// Modified for the free edition: billing flows removed; bookkeeping and backup retained.
package t0;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import androidx.core.view.GravityCompat;
import androidx.core.view.ViewCompat;
import com.ledger.jz.core.db.h;
import com.ledger.jz.core.db.q;
import com.ledger.jz.entity.AccountBookEntity;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import kotlin.jvm.internal.k;
import kotlin.text.m;
import okio.ByteString;

/* JADX INFO: loaded from: classes3.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static o0.a f8999a;

    public static Class a(Type type) {
        if (type instanceof Class) {
            return (Class) type;
        }
        if (type instanceof ParameterizedType) {
            return a(((ParameterizedType) type).getRawType());
        }
        throw new IllegalArgumentException("TODO");
    }

    public static synchronized void b(Context context, String str, String str2) {
        if (context == null) {
            return;
        }
        try {
            if (!TextUtils.isEmpty(str)) {
                m.g(context, str, str2);
            }
            new Thread(new o1.c(10, str, context, false)).start();
        } catch (Throwable th) {
            throw th;
        }
    }

    

    public static boolean d(Context context, String str) {
        return false;
    }

    public static boolean e(Class cls) {
        return cls.isPrimitive() || cls.equals(String.class) || cls.equals(Integer.class) || cls.equals(Long.class) || cls.equals(Double.class) || cls.equals(Float.class) || cls.equals(Boolean.class) || cls.equals(Short.class) || cls.equals(Character.class) || cls.equals(Byte.class) || cls.equals(Void.class);
    }


    public static void h() {
        AccountBookEntity accountBookEntityA = com.ledger.jz.core.state.d.s().a();
        List<Long> list = accountBookEntityA.chartBooks;
        if (list != null && list.size() == 1 && accountBookEntityA.chartBooks.get(0).longValue() == -1 && q.c() == 1) {
            accountBookEntityA.chartBooks.clear();
            accountBookEntityA.chartBooks.add(Long.valueOf(accountBookEntityA.id));
            h.n(AccountBookEntity.class).j(accountBookEntityA);
            j7.c.a("fixChartAccount");
        }
    }

    public static String i(int i10, boolean z4) {
        return String.format(z4 ? "#%08X" : "#%06X", Integer.valueOf(i10 & (z4 ? -1 : ViewCompat.MEASURED_SIZE_MASK))).toUpperCase();
    }

    public static boolean k(View view) {
        int i10;
        if (!(view.getLayoutParams() instanceof FrameLayout.LayoutParams) || (i10 = ((FrameLayout.LayoutParams) view.getLayoutParams()).gravity) == -1) {
            i10 = GravityCompat.END;
        }
        return (GravityCompat.getAbsoluteGravity(i10, view.getLayoutDirection()) & 7) == 5;
    }


    public void f() {
    }

    public void j() {
    }

    public void m() {
    }
}
