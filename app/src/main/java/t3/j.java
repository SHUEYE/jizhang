package t3;

import com.ledger.jz.detail.PreActivity;
import com.ledger.jz.entity.DetailEntity;
import com.ledger.jz.entity.DetailEntity_;
import io.objectbox.query.Query;
import io.objectbox.query.QueryBuilder;

/* JADX INFO: loaded from: classes3.dex */
public final class j extends b {
    public String c;
    public final int c() {
        return com.ledger.jz.R.drawable.ic_cash_minus;
    }
    public final int d() {
        return 5;
    }
    public final String e() {
        String str = this.c;
        if (str != null) {
            return str;
        }
        return this.f9028a.getString(com.ledger.jz.R.string.pre_speeding);
    }
    public final void f() {
        QueryBuilder queryBuilderL = com.ledger.jz.core.db.h.n(DetailEntity.class).l();
        queryBuilderL.equal(DetailEntity_.accountBookId, com.ledger.jz.core.state.d.s().a().id);
        queryBuilderL.equal(DetailEntity_.isDelete, false);
        queryBuilderL.equal(DetailEntity_.isPre, true);
        queryBuilderL.equal(DetailEntity_.detailType, 0L);
        Query queryD = queryBuilderL.build();
        long jD = queryD.count();
        queryD.close();
        if (jD > 0) {
            this.c = this.f9028a.getString(com.ledger.jz.R.string.home_pre_speeding, Long.valueOf(jD));
        }
    }
    public final void g() {
        PreActivity.start(this.f9028a, 0);
    }
}
