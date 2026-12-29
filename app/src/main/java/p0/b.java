package p0;

import java.io.UnsupportedEncodingException;

/* JADX INFO: loaded from: classes3.dex */
public final class b extends a {
    public final String d;

    public b(String str) {
        this.d = str;
    }
    public final void a() {
        this.f8390a = (byte) 1;
        try {
            byte[] bytes = this.d.getBytes("UTF-8");
            this.c = bytes;
            this.f8391b = (byte) bytes.length;
        } catch (UnsupportedEncodingException ignored) {
        }
    }
}
