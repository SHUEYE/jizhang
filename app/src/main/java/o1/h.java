package o1;

import android.content.Context;
import android.graphics.Rect;
import android.preference.PreferenceManager;
import android.text.TextUtils;
import android.view.View;
import com.cxincx.base.activity.BaseApplication;
import java.net.ProtocolException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import kotlin.text.s;
import okhttp3.Protocol;

/* JADX INFO: loaded from: classes3.dex */
public abstract class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static String f7886a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static String[] f7887b;
    public static boolean c;

    public static String a(Context context) {
        String packageName;
        if (TextUtils.isEmpty(f7886a)) {
            try {
                packageName = context.getApplicationContext().getPackageName();
            } catch (Throwable th) {
                f1.b.d(th);
                packageName = "";
            }
            f7886a = (packageName + "0000000000000000000000000000").substring(0, 24);
        }
        return f7886a;
    }




    public static final String e(Number number, Number number2) {
        return "Random range is empty: [" + number + ", " + number2 + ").";
    }

    public static final int g(Context context, float f3) {
        return (int) ((f3 * context.getResources().getDisplayMetrics().density) + 0.5f);
    }

    public static String h(long j3, boolean z4, boolean z7, boolean z10) {
        String strP;
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(j3);
        Calendar calendar2 = Calendar.getInstance();
        calendar2.set(11, 0);
        calendar2.set(13, 0);
        calendar2.set(12, 0);
        calendar2.set(14, 0);
        long timeInMillis = calendar2.getTimeInMillis();
        long j4 = timeInMillis - 86400000;
        long j9 = 86400000 + timeInMillis;
        boolean z11 = c;
        if (z11 && j3 >= timeInMillis && j3 < j9) {
            strP = "今天";
        } else if (z11 && j3 < timeInMillis && j3 >= j4) {
            strP = "昨天";
        } else if (z7 || calendar.get(1) == calendar2.get(1)) {
            strP = (!z10 || calendar.get(2) <= calendar2.get(2)) ? p(j3) : v(j3);
        } else {
            strP = v(j3);
        }
        if (!z4) {
            return strP;
        }
        if (f7887b == null) {
            f7887b = BaseApplication.f1092a.getResources().getStringArray(n2.b.base_week_arr);
        }
        return androidx.appcompat.app.f.n(strP, " ", f7887b[calendar.get(7) - 1]);
    }

    public static String i(Date date, Date date2) {
        Calendar calendar = Calendar.getInstance();
        int i10 = calendar.get(1);
        calendar.setTime(date);
        String strJ = calendar.get(1) == i10 ? j(calendar.getTimeInMillis(), "MM.dd") : j(calendar.getTimeInMillis(), "yy.MM.dd");
        calendar.setTime(date2);
        return androidx.appcompat.app.f.n(strJ, " - ", calendar.get(1) == i10 ? j(calendar.getTimeInMillis(), "MM.dd") : j(calendar.getTimeInMillis(), "yy.MM.dd"));
    }

    public static String j(long j3, String str) {
        return new SimpleDateFormat(str, Locale.getDefault()).format(Long.valueOf(j3));
    }

    public static String k(int i10, int i11) {
        return String.format(Locale.getDefault(), "%04d-%02d", i10, i11);
    }

    public static Date l(String str, String str2) {
        return m(str, str2, Locale.getDefault());
    }

    public static Date m(String str, String str2, Locale locale) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            return new SimpleDateFormat(str2, locale).parse(str);
        } catch (Exception unused) {
            return null;
        }
    }

    public static String n(long j3) {
        return new SimpleDateFormat("HH:mm", Locale.getDefault()).format(Long.valueOf(j3));
    }

    public static String o(long j3) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(j3);
        return (calendar.get(2) + 1) + "月";
    }

    public static String p(long j3) {
        return new SimpleDateFormat("MM-dd", Locale.getDefault()).format(Long.valueOf(j3));
    }

    public static String q(Calendar calendar) {
        Calendar calendar2 = Calendar.getInstance();
        Calendar calendar3 = (Calendar) calendar.clone();
        calendar3.set(1, calendar2.get(1));
        calendar3.set(2, calendar2.get(2));
        calendar3.set(5, calendar2.get(5));
        int timeInMillis = (int) ((calendar.getTimeInMillis() - calendar3.getTimeInMillis()) / 86400000);
        if (timeInMillis == 0) {
            return "今天";
        }
        if (timeInMillis == 1) {
            return "明天";
        }
        if (timeInMillis == 2) {
            return "后天";
        }
        if (timeInMillis <= 0) {
            return androidx.appcompat.app.f.p(new StringBuilder(), "天前", -timeInMillis);
        }
        return timeInMillis + "天后";
    }

    public static String r(long j3) {
        return new SimpleDateFormat("yyyy", Locale.getDefault()).format(Long.valueOf(j3));
    }

    public static String s(long j3) {
        return new SimpleDateFormat("yyyy年", Locale.getDefault()).format(Long.valueOf(j3));
    }

    public static String t(long j3) {
        return new SimpleDateFormat("yyyy-MM", Locale.getDefault()).format(Long.valueOf(j3));
    }

    public static String u(long j3) {
        return new SimpleDateFormat("yyyy年M月", Locale.getDefault()).format(Long.valueOf(j3));
    }

    public static String v(long j3) {
        return new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()).format(Long.valueOf(j3));
    }

    public static String w(long j3) {
        return new SimpleDateFormat("yyyy年M月d日", Locale.getDefault()).format(Long.valueOf(j3));
    }

    public static String x(long j3) {
        return new SimpleDateFormat("yyyy-MM-dd HH:mm", Locale.getDefault()).format(Long.valueOf(j3));
    }

    public static String y(long j3) {
        return new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.getDefault()).format(Long.valueOf(j3));
    }

    public static com.cxincx.jz.main.home.h z(String statusLine) throws ProtocolException {
        Protocol protocol;
        int i10;
        String strSubstring;
        kotlin.jvm.internal.k.e(statusLine, "statusLine");
        if (s.A(statusLine, "HTTP/1.", false)) {
            i10 = 9;
            if (statusLine.length() < 9 || statusLine.charAt(8) != ' ') {
                throw new ProtocolException(kotlin.jvm.internal.k.i(statusLine, "Unexpected status line: "));
            }
            int iCharAt = statusLine.charAt(7) - '0';
            if (iCharAt == 0) {
                protocol = Protocol.HTTP_1_0;
            } else {
                if (iCharAt != 1) {
                    throw new ProtocolException(kotlin.jvm.internal.k.i(statusLine, "Unexpected status line: "));
                }
                protocol = Protocol.HTTP_1_1;
            }
        } else {
            if (!s.A(statusLine, "ICY ", false)) {
                throw new ProtocolException(kotlin.jvm.internal.k.i(statusLine, "Unexpected status line: "));
            }
            protocol = Protocol.HTTP_1_0;
            i10 = 4;
        }
        int i11 = i10 + 3;
        if (statusLine.length() < i11) {
            throw new ProtocolException(kotlin.jvm.internal.k.i(statusLine, "Unexpected status line: "));
        }
        try {
            String strSubstring2 = statusLine.substring(i10, i11);
            kotlin.jvm.internal.k.d(strSubstring2, "this as java.lang.String…ing(startIndex, endIndex)");
            int i12 = Integer.parseInt(strSubstring2);
            if (statusLine.length() <= i11) {
                strSubstring = "";
            } else {
                if (statusLine.charAt(i11) != ' ') {
                    throw new ProtocolException(kotlin.jvm.internal.k.i(statusLine, "Unexpected status line: "));
                }
                strSubstring = statusLine.substring(i10 + 4);
                kotlin.jvm.internal.k.d(strSubstring, "this as java.lang.String).substring(startIndex)");
            }
            return new com.cxincx.jz.main.home.h(protocol, i12, strSubstring);
        } catch (NumberFormatException unused) {
            throw new ProtocolException(kotlin.jvm.internal.k.i(statusLine, "Unexpected status line: "));
        }
    }

    public abstract List f(String str, List list);
}
