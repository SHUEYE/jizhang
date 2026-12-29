package j8;

import io.objectbox.ModelBuilder;
import java.util.ArrayList;

public final class f {
    public final ModelBuilder mb = new ModelBuilder();
    public final ArrayList f6705b = new ArrayList();
    public final long c = 1;
    public Integer d;
    public Long f6706e;
    public Integer f6707f;
    public Long g;
    public Integer f6708h;
    public Long f6709i;

    public final b c(String str) {
        return new b(this, mb.entity(str), str);
    }

    public final byte[] a() {
        if (d != null && f6706e != null) {
            mb.lastEntityId(d, f6706e);
        }
        if (f6707f != null && g != null) {
            mb.lastIndexId(f6707f, g);
        }
        if (f6708h != null && f6709i != null) {
            mb.lastRelationId(f6708h, f6709i);
        }
        return mb.build();
    }
}
