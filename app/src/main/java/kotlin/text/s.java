package kotlin.text;

import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public abstract class s {
    public static boolean A(String str, String prefix, boolean z4) {
        kotlin.jvm.internal.k.e(str, "<this>");
        kotlin.jvm.internal.k.e(prefix, "prefix");
        return !z4 ? str.startsWith(prefix) : x(str, 0, z4, prefix, 0, prefix.length());
    }

    public static boolean u(String str, String suffix, boolean z4) {
        kotlin.jvm.internal.k.e(str, "<this>");
        kotlin.jvm.internal.k.e(suffix, "suffix");
        return !z4 ? str.endsWith(suffix) : x(str, str.length() - suffix.length(), true, suffix, 0, suffix.length());
    }

    public static boolean v(String str, String str2) {
        if (str == null) {
            return str2 == null;
        }
        return str.equalsIgnoreCase(str2);
    }


    public static final boolean x(String str, int i10, boolean z4, String other, int i11, int i12) {
        kotlin.jvm.internal.k.e(str, "<this>");
        kotlin.jvm.internal.k.e(other, "other");
        return !z4 ? str.regionMatches(i10, other, i11, i12) : str.regionMatches(z4, i10, other, i11, i12);
    }

    public static String y(String str, String str2, String str3) {
        kotlin.jvm.internal.k.e(str, "<this>");
        int iE = str.indexOf(str2, 0);
        if (iE < 0) {
            return str;
        }
        int length = str2.length();
        int i10 = length >= 1 ? length : 1;
        int length2 = str3.length() + (str.length() - length);
        if (length2 < 0) {
            throw new OutOfMemoryError();
        }
        StringBuilder sb = new StringBuilder(length2);
        int i11 = 0;
        do {
            sb.append((CharSequence) str, i11, iE);
            sb.append(str3);
            i11 = iE + length;
            if (iE >= str.length()) {
                break;
            }
            iE = str.indexOf(str2, iE + i10);
        } while (iE > 0);
        sb.append((CharSequence) str, i11, str.length());
        String string = sb.toString();
        kotlin.jvm.internal.k.d(string, "stringBuilder.append(this, i, length).toString()");
        return string;
    }

    public static boolean z(String str, int i10, String str2, boolean z4) {
        kotlin.jvm.internal.k.e(str, "<this>");
        return !z4 ? str.startsWith(str2, i10) : x(str, i10, z4, str2, 0, str2.length());
    }
}
