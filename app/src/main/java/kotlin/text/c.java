package kotlin.text;

import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes2.dex */
public abstract class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Charset f7288a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static volatile Charset f7289b;
    public static volatile Charset c;

    static {
        Charset charsetForName = Charset.forName("UTF-8");
        kotlin.jvm.internal.k.d(charsetForName, "forName(\"UTF-8\")");
        f7288a = charsetForName;
        kotlin.jvm.internal.k.d(Charset.forName("UTF-16"), "forName(\"UTF-16\")");
        kotlin.jvm.internal.k.d(Charset.forName("UTF-16BE"), "forName(\"UTF-16BE\")");
        kotlin.jvm.internal.k.d(Charset.forName("UTF-16LE"), "forName(\"UTF-16LE\")");
        kotlin.jvm.internal.k.d(Charset.forName("US-ASCII"), "forName(\"US-ASCII\")");
        kotlin.jvm.internal.k.d(Charset.forName("ISO-8859-1"), "forName(\"ISO-8859-1\")");
    }
}
