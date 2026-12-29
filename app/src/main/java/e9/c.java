package e9;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes4.dex */
public final class c implements Iterator<Integer> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f6230a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f6231b;
    public boolean c;
    public int d;

    public c(int i10, int i11, int i12) {
        this.f6230a = i12;
        this.f6231b = i11;
        boolean z4 = false;
        if (i12 <= 0 ? i10 >= i11 : i10 <= i11) {
            z4 = true;
        }
        this.c = z4;
        this.d = z4 ? i10 : i11;
    }
    public final boolean hasNext() {
        return this.c;
    }
    public final Integer next() {
        return Integer.valueOf(nextInt());
    }
    public final int nextInt() {
        int i10 = this.d;
        if (i10 != this.f6231b) {
            this.d = this.f6230a + i10;
            return i10;
        }
        if (!this.c) {
            throw new NoSuchElementException();
        }
        this.c = false;
        return i10;
    }
}
