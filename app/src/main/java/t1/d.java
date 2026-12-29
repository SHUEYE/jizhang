package t1;

import java.io.ByteArrayOutputStream;
import java.io.UnsupportedEncodingException;

/* JADX INFO: loaded from: classes3.dex */
public final class d extends ByteArrayOutputStream {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ e f9021a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(e eVar, int i10) {
        super(i10);
        this.f9021a = eVar;
    }
    public final String toString() {
        int i10 = this.count;
        if (i10 > 0 && this.buf[i10 - 1] == 13) {
            i10--;
        }
        try {
            return new String(this.buf, 0, i10, this.f9021a.f9023b.name());
        } catch (UnsupportedEncodingException e2) {
            throw new AssertionError(e2);
        }
    }
}
