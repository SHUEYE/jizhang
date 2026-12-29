package h3;

import com.ledger.jz.entity.DetailEntity_;
import io.objectbox.query.QueryBuilder;

/* JADX INFO: loaded from: classes3.dex */
public abstract class b {
    public static QueryBuilder a(QueryBuilder queryBuilder, long[] jArr) {
        if (com.ledger.jz.utils.a.f2408b) {
            queryBuilder.equal(DetailEntity_.accountBookId, -1L);
            return queryBuilder;
        }
        if (jArr == null) {
            return queryBuilder;
        }
        queryBuilder.in(DetailEntity_.accountBookId, jArr);
        return queryBuilder;
    }
}
