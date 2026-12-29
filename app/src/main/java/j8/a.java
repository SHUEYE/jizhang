package j8;

import io.objectbox.Box;
import io.objectbox.BoxStore;
import io.objectbox.query.QueryBuilder;
import java.util.ArrayList;
import java.util.Collection;

@SuppressWarnings({"unchecked", "rawtypes"})
public final class a<T> {
    public final BoxStore f6682a;
    public final Class<T> f6683b;
    public final Box<T> box;

    public a(BoxStore boxStore, Class<T> cls) {
        this.f6682a = boxStore;
        this.f6683b = cls;
        this.box = boxStore.boxFor(cls);
    }

    public final void a(T entity) {
        this.box.attach(entity);
    }

    public final long c(long maxCount) {
        return this.box.count(maxCount);
    }

    public final T d(long id) {
        return this.box.get(id);
    }

    public final ArrayList<T> e(long[] ids) {
        return new ArrayList<>(this.box.get(ids));
    }

    public final ArrayList<T> g() {
        return new ArrayList<>(this.box.getAll());
    }

    public final long j(T entity) {
        return this.box.put(entity);
    }

    public final void k(Collection<T> entities) {
        if (entities != null && !entities.isEmpty()) {
            this.box.put(entities);
        }
    }

    public final QueryBuilder<T> l() {
        return this.box.query();
    }

    public final void o(long id) {
        this.box.remove(id);
    }

    public final void p(T entity) {
        this.box.remove(entity);
    }

    public final void q(Collection<T> entities) {
        if (entities != null && !entities.isEmpty()) {
            this.box.remove(entities);
        }
    }

    public final void r() {
        this.box.removeAll();
    }
}
