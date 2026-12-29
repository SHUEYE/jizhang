package s3;

/* JADX INFO: loaded from: classes3.dex */
public final class b extends com.ledger.base.adapter.a implements Comparable {
    public final int d;

    public b(int i10) {
        if (i10 == 0) {
            this.d = 1;
            return;
        }
        if (i10 == 1) {
            this.d = 2;
        } else if (i10 != 2) {
            this.d = 100;
        } else {
            this.d = 0;
        }
    }
    public final int compareTo(Object obj) {
        return this.d - ((b) obj).d;
    }
}
