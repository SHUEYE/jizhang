package j8;

import io.objectbox.ModelBuilder;

public final class b extends c {
    public final f c;
    public final String d;
    public final ModelBuilder.EntityBuilder eb;
    private d lastProp;

    public b(f fVar, ModelBuilder.EntityBuilder eb, String str) {
        this.c = fVar;
        this.eb = eb;
        this.d = str;
    }

    private void flushLastProp() {
        if (this.lastProp != null) {
            if (this.lastProp.f6701k != 0) {
                this.lastProp.pb.flags(this.lastProp.f6701k);
                this.lastProp.f6701k = 0;
            }
            this.lastProp = null;
        }
    }

    public final void b() {
        a();
        flushLastProp();
        this.f6695b = true;
        this.eb.entityDone();
    }

    public final void d() {
        this.eb.flags(1);
    }

    public final void e(int i10, long j3) {
        a();
        this.eb.id(i10, j3);
    }

    public final void f(int i10, long j3) {
        a();
        this.eb.lastPropertyId(i10, j3);
    }

    public final d g(int i10, String str, String str2, String str3) {
        a();
        flushLastProp();
        d prop = new d(this.eb.property(str, str2, str3, i10));
        this.lastProp = prop;
        return prop;
    }

    public final void h(long j3, int i10, int i11, String str, long j4) {
        a();
        flushLastProp();
        this.eb.relation(str, i10, j3, i11, j4);
    }
}
