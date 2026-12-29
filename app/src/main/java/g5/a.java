package g5;

import com.cxincx.jz.entity.DetailEntity;
import com.cxincx.jz.entity.TagEntity;
import io.objectbox.query.QueryFilter;
import java.util.Iterator;

/* JADX INFO: loaded from: classes3.dex */
public final class a implements QueryFilter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ long f6309a;

    public a(long j3) {
        this.f6309a = j3;
    }

    @Override
    public final boolean keep(Object obj) {
        return b(obj);
    }

    public final boolean b(Object obj) {
        DetailEntity detailEntity = (DetailEntity) obj;
        if (!k0.a.C(detailEntity.tags)) {
            return false;
        }
        Iterator<TagEntity> it = detailEntity.tags.iterator();
        while (it.hasNext()) {
            if (it.next().id == this.f6309a) {
                return true;
            }
        }
        return false;
    }
}
