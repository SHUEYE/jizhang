package com.cxincx.jz.core.util;

import android.text.TextUtils;
import com.cxincx.jz.setting.cycle.m;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.lang.reflect.Method;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.Result;
import kotlin.reflect.w;

/* JADX INFO: loaded from: classes3.dex */
public abstract class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static long f8646a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static Method f8647b;

    public static double A(double d) {
        try {
            return new BigDecimal(d).setScale(2, RoundingMode.HALF_UP).doubleValue();
        } catch (Exception unused) {
            return 0.0d;
        }
    }

    public static double B(String str) {
        if (TextUtils.isEmpty(str)) {
            return 0.0d;
        }
        try {
            return new BigDecimal(str).setScale(2, RoundingMode.HALF_UP).doubleValue();
        } catch (Exception unused) {
            return 0.0d;
        }
    }

    public static double C(String str) {
        if (TextUtils.isEmpty(str)) {
            return 0.0d;
        }
        try {
            return Double.parseDouble(str);
        } catch (Exception unused) {
            return 0.0d;
        }
    }

    public static int D(String str) {
        if (TextUtils.isEmpty(str)) {
            return 0;
        }
        try {
            return Integer.parseInt(str);
        } catch (Exception unused) {
            return 0;
        }
    }



    public static float G(float f3, float f7, float f10, int i10) {
        return i10 > 0 ? (f10 / 2.0f) + f7 : f3;
    }

    public static float d(float f3, float f7, int i10) {
        return (Math.max(0, i10 - 1) * f7) + f3;
    }

    public static float e(float f3, float f7, int i10) {
        return i10 > 0 ? (f7 / 2.0f) + f3 : f3;
    }


    public static double g(double d, double d7) {
        return new BigDecimal(Double.toString(d)).divide(new BigDecimal(Double.toString(d7)), 4, 4).doubleValue();
    }

    public static boolean h(double d, double d7) {
        return A(Math.abs(d - d7)) < 0.01d;
    }

    public static String i(String str) {
        if (str != null && !str.isEmpty()) {
            try {
                String strReplace = str.replace(",", "");
                Matcher matcher = Pattern.compile("\\d+\\.\\d+").matcher(strReplace);
                if (matcher.find()) {
                    return matcher.group();
                }
                StringBuilder sb = new StringBuilder();
                boolean z4 = false;
                for (char c : strReplace.toCharArray()) {
                    if (c < '0' || c > '9') {
                        if (c != '.') {
                            if (sb.length() != 0) {
                                break;
                            }
                        } else if (sb.length() != 0) {
                            if (z4) {
                                break;
                            }
                            sb.append(c);
                            z4 = true;
                        }
                    } else {
                        sb.append(c);
                    }
                }
                String string = sb.toString();
                if (string.endsWith(".")) {
                    string = string.substring(0, string.length() - 1);
                }
                if (string.isEmpty()) {
                    return null;
                }
                return string;
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
        return null;
    }

    public static int j() {
        Calendar calendar = Calendar.getInstance();
        int iD = com.cxincx.jz.core.state.d.s().d();
        if (iD == 1) {
            return Math.max(1, calendar.get(5));
        }
        int i10 = calendar.get(5);
        if (i10 >= iD) {
            return (i10 - iD) + 1;
        }
        calendar.add(2, -1);
        return Math.max(1, (calendar.getActualMaximum(5) - iD) + 1 + i10);
    }

    public static Date k() {
        return m(new Date());
    }

    public static Date l(Calendar calendar, boolean z4) {
        calendar.set(11, 23);
        calendar.set(12, 59);
        calendar.set(13, 59);
        calendar.set(14, 999);
        int iD = com.cxincx.jz.core.state.d.s().d();
        if (iD <= 1 || iD > 28) {
            calendar.set(5, calendar.getActualMaximum(5));
        } else {
            int i10 = calendar.get(5);
            calendar.set(5, iD - 1);
            if (z4 || i10 >= iD) {
                calendar.add(2, 1);
            }
        }
        return calendar.getTime();
    }

    public static Date m(Date date) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(date);
        return l(calendar, false);
    }

    public static Date n() {
        return p(new Date());
    }

    public static Date o(Calendar calendar, boolean z4) {
        calendar.set(11, 0);
        calendar.set(12, 0);
        calendar.set(13, 0);
        calendar.set(14, 0);
        int iD = com.cxincx.jz.core.state.d.s().d();
        if (iD <= 1 || iD > 28) {
            calendar.set(5, 1);
        } else {
            int i10 = calendar.get(5);
            if (!z4 && i10 < iD) {
                calendar.add(2, -1);
            }
            calendar.set(5, iD);
        }
        return calendar.getTime();
    }

    public static Date p(Date date) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(date);
        return o(calendar, false);
    }

    public static int q() {
        Calendar calendar = Calendar.getInstance();
        int i10 = calendar.get(5);
        int iD = com.cxincx.jz.core.state.d.s().d();
        if (iD != 1) {
            return i10 < iD ? iD - i10 : Math.max(1, (calendar.getActualMaximum(5) - i10) + iD);
        }
        return Math.max(1, (calendar.getActualMaximum(5) + 1) - i10);
    }

    public static Date r(Date date) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(s(date));
        calendar.add(7, 6);
        return m.n(calendar.getTime());
    }

    public static Date s(Date date) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(date);
        int iE = ((com.cxincx.jz.core.state.d.s().e() + 1) % 7) - (calendar.get(7) - 1);
        if (iE > 0) {
            iE -= 7;
        }
        calendar.add(5, iE);
        return m.o(calendar.getTime());
    }


    public static Date u(Calendar calendar, boolean z4) {
        Calendar calendar2 = Calendar.getInstance();
        calendar2.setTime(calendar.getTime());
        int iD = com.cxincx.jz.core.state.d.s().d();
        calendar.set(2, 11);
        calendar.set(5, calendar.getActualMaximum(5));
        calendar.set(11, 23);
        calendar.set(12, 59);
        calendar.set(13, 59);
        calendar.set(14, 999);
        if (iD > 1) {
            calendar.add(5, iD - 1);
            if (!z4 && calendar2.get(2) == 0 && calendar2.get(5) < iD) {
                calendar.add(1, -1);
            }
        }
        return calendar.getTime();
    }

    public static Date v(Date date) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(date);
        return u(calendar, false);
    }

    public static Date w(Calendar calendar, boolean z4) {
        long timeInMillis = calendar.getTimeInMillis();
        calendar.set(2, 0);
        calendar.set(5, com.cxincx.jz.core.state.d.s().d());
        calendar.set(11, 0);
        calendar.set(12, 0);
        calendar.set(13, 0);
        calendar.set(14, 0);
        if (!z4 && timeInMillis < calendar.getTimeInMillis()) {
            calendar.add(1, -1);
        }
        return calendar.getTime();
    }

    public static synchronized boolean x(int i10) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j3 = f8646a;
        if (jCurrentTimeMillis >= j3 && jCurrentTimeMillis - j3 < i10) {
            return true;
        }
        f8646a = jCurrentTimeMillis;
        return false;
    }


    public static boolean z(double d, double d7) {
        return A(Math.abs(d - d7)) >= 0.01d;
    }
}
