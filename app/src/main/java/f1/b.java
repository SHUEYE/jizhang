package f1;

import android.content.Context;
import android.graphics.Point;
import android.os.Build;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.WindowManager;
import androidx.appcompat.app.f;
import com.ledger.jz.core.db.h;
import com.ledger.base.activity.BaseApplication;
import com.ledger.jz.entity.DetailEntity;
import com.ledger.jz.entity.MemberAmountEntity$Data;
import com.ledger.jz.entity.MemberAmountEntity$Item;
import com.ledger.jz.entity.MemberEntity;
import com.ledger.jz.setting.cycle.m;
import io.objectbox.relation.ToMany;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.ArrayList;
import java.util.zip.Adler32;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import com.ledger.jz.core.util.d;

/* JADX INFO: loaded from: classes3.dex */
public abstract class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static a f6239a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Object f6240b = new Object();
    public static boolean c;
    public static boolean d;

    public static a a(Context context) {
        if (context == null) {
            return null;
        }
        synchronized (f6240b) {
            try {
                String strG = f1.c.a(context).g();
                if (b1.c.b(strG)) {
                    return null;
                }
                if (strG.endsWith("\n")) {
                    strG = strG.substring(0, strG.length() - 1);
                }
                a aVar = new a();
                aVar.f6237b = "";
                aVar.c = "";
                aVar.d = "";
                aVar.f6238e = "";
                aVar.f6236a = 0L;
                long jCurrentTimeMillis = System.currentTimeMillis();
                String strA = h4.b.a();
                aVar.d = strA;
                aVar.f6237b = strA;
                aVar.f6236a = jCurrentTimeMillis;
                aVar.c = "";
                aVar.f6238e = strG;
                b(aVar);
                return aVar;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static void b(a aVar) {
        String str = ((String) aVar.f6238e) + ((String) aVar.d) + aVar.f6236a + ((String) aVar.c) + ((String) aVar.f6237b);
        if (b1.c.b(str)) {
            return;
        }
        Adler32 adler32 = new Adler32();
        adler32.reset();
        adler32.update(str.getBytes());
        adler32.getValue();
    }

    public static void c(String str, String str2) {
    }

    public static void d(Throwable th) {
        try {
            StringWriter stringWriter = new StringWriter();
            th.printStackTrace(new PrintWriter(stringWriter));
            stringWriter.toString();
        } catch (Throwable unused) {
        }
    }

    public static byte[] e(int i10) {
        return new byte[]{(byte) ((i10 >> 24) % 256), (byte) ((i10 >> 16) % 256), (byte) ((i10 >> 8) % 256), (byte) (i10 % 256)};
    }

    public static byte[] f(String str, byte[] bArr, String str2) {
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(str.getBytes(), "DESede");
            Cipher cipher = Cipher.getInstance("DESede/CBC/PKCS5Padding");
            cipher.init(2, secretKeySpec, new IvParameterSpec(m.e(cipher, str2)));
            return cipher.doFinal(bArr);
        } catch (Exception unused) {
            return null;
        }
    }

    public static byte[] g(String str, byte[] bArr, String str2) {
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(str.getBytes(), "DESede");
            Cipher cipher = Cipher.getInstance("DESede/CBC/PKCS5Padding");
            cipher.init(1, secretKeySpec, new IvParameterSpec(m.e(cipher, str2)));
            return cipher.doFinal(bArr);
        } catch (Exception unused) {
            return null;
        }
    }

    public static final void h(int i10, int i11) {
        if (i10 <= i11) {
            return;
        }
        throw new IndexOutOfBoundsException("toIndex (" + i10 + ") is greater than size (" + i11 + ").");
    }

    public static float i(float f3) {
        return f3 * BaseApplication.f1092a.getApplicationContext().getResources().getDisplayMetrics().density;
    }

    public static int j(Context context, float f3) {
        return (int) ((f3 * context.getApplicationContext().getResources().getDisplayMetrics().density) + 0.5f);
    }

    public static String k() {
        return Build.BRAND + " " + Build.MODEL;
    }

    public static int l(int i10) {
        return BaseApplication.f1092a.getResources().getDimensionPixelSize(i10);
    }

    public static int m() {
        DisplayMetrics displayMetrics = BaseApplication.f1092a.getApplicationContext().getResources().getDisplayMetrics();
        int i10 = displayMetrics.widthPixels;
        int i11 = displayMetrics.heightPixels;
        return i10 > i11 ? i11 : i10;
    }

    public static void n(long j3) {
        h.F(j3);
        h.C(j3);
        ArrayList arrayList = new ArrayList(1);
        MemberEntity memberEntity = new MemberEntity("自己", j3);
        memberEntity.isDefault = true;
        arrayList.add(memberEntity);
        h.n(MemberEntity.class).k(arrayList);
        h.E(j3);
        h.G(j3, false);
        h.y(j3, false);
        h.z(j3);
    }

    public static boolean o() {
        float f3;
        float f7;
        if (c) {
            return d;
        }
        c = true;
        d = false;
        WindowManager windowManager = (WindowManager) BaseApplication.f1092a.getSystemService("window");
        if (windowManager != null) {
            Display defaultDisplay = windowManager.getDefaultDisplay();
            Point point = new Point();
            defaultDisplay.getRealSize(point);
            int i10 = point.x;
            int i11 = point.y;
            if (i10 < i11) {
                f7 = i10;
                f3 = i11;
            } else {
                float f10 = i11;
                f3 = i10;
                f7 = f10;
            }
            if (f3 / f7 >= 1.94f) {
                d = true;
            }
        }
        return d;
    }

    public static boolean p() {
        try {
            return Build.MANUFACTURER.toLowerCase().contains("huawei") || Build.BRAND.toLowerCase().contains("huawei");
        } catch (Exception unused) {
            return false;
        }
    }

    public static boolean q() {
        int i10 = b7.a.f280l;
        return i10 == -1248529104 || i10 == 2366768;
    }

    public static String r(String str) {
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        if (str.startsWith("\"")) {
            str = str.replaceFirst("\"", "");
        }
        return str.endsWith("\"") ? f.f(1, 0, str) : str;
    }

    public static boolean s(int i10) {
        return Build.VERSION.SDK_INT >= i10;
    }

    public static void t(DetailEntity detailEntity, boolean z4) {
        double dH;
        double dM;
        ArrayList<MemberAmountEntity$Item> arrayList;
        if (detailEntity.members.size() == 0) {
            detailEntity.members.add(h.o(detailEntity.accountBook.getTarget().id));
        }
        MemberAmountEntity$Data memberAmountEntity$Data = detailEntity.memberAmount;
        if (memberAmountEntity$Data == null || (arrayList = memberAmountEntity$Data.data) == null) {
            if (z4) {
                dH = detailEntity.amount;
                dM = detailEntity.refundAmount;
            } else {
                dH = detailEntity.h();
                dM = detailEntity.m();
            }
            double d7 = dH - dM;
            double dA = com.ledger.jz.core.util.d.A(d7 / ((double) detailEntity.members.size()));
            detailEntity.members.get(0).amount = com.ledger.jz.core.util.d.A((d7 - (((double) detailEntity.members.size()) * dA)) + dA);
            for (int i10 = 1; i10 < detailEntity.members.size(); i10++) {
                detailEntity.members.get(i10).amount = dA;
            }
            return;
        }
        ToMany<MemberEntity> toMany = detailEntity.members;
        int i11 = detailEntity.currency;
        if (toMany != null) {
            for (MemberEntity memberEntity : toMany) {
                for (MemberAmountEntity$Item memberAmountEntity$Item : arrayList) {
                    if (memberEntity.id == memberAmountEntity$Item.memberId) {
                        memberEntity.isCustomAmount = memberAmountEntity$Item.custom;
                        double dA2 = memberAmountEntity$Item.amount;
                        if (z4) {
                            dA2 = com.ledger.jz.setting.currency.c.a(dA2, i11);
                        }
                        memberEntity.amount = dA2;
                        memberEntity.id = memberAmountEntity$Item.memberId;
                    }
                }
            }
        }
    }
}
