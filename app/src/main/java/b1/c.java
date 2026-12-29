package b1;

import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes3.dex */
public abstract class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f240a = 0;

    static {
        Pattern.compile("([\t\r\n])+");
    }

    public static int a(String str) {
        if (str.length() <= 0) {
            return 0;
        }
        int i10 = 0;
        for (char c : str.toCharArray()) {
            i10 = (i10 * 31) + c;
        }
        return i10;
    }

    public static boolean b(String str) {
        return str == null || str.length() <= 0;
    }
}
