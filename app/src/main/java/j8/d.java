package j8;

import io.objectbox.ModelBuilder;

public final class d extends c {
    public int f6701k;
    public final ModelBuilder.PropertyBuilder pb;

    public d(ModelBuilder.PropertyBuilder pb) {
        this.pb = pb;
    }

    public final void b(int i10) {
        a();
        this.pb.flags(i10);
    }

    public final void c(int i10, long j3) {
        a();
        this.pb.id(i10, j3);
    }

    public final void d(int i10, long j3) {
        a();
        this.pb.indexId(i10, j3);
    }
}
