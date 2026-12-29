package t3;

import com.cxincx.jz.detail.PreActivity;
import com.cxincx.jz.entity.DetailEntity;
import com.cxincx.jz.entity.DetailEntity_;
import io.objectbox.query.Query;
import io.objectbox.query.QueryBuilder;

/* JADX INFO: loaded from: classes3.dex */
public final class i extends b {
    public String c;
    public final int c() {
        return com.cxincx.jz.R.drawable.ic_cash_plus;
    }
    public final int d() {
        return 6;
    }
    public final String e() {
        String str = this.c;
        if (str != null) {
            return str;
        }
        return this.f9028a.getString(com.cxincx.jz.R.string.pre_income);
    }
    public final void f() {
        QueryBuilder queryBuilderL = com.cxincx.jz.core.db.h.n(DetailEntity.class).l();
        queryBuilderL.equal(DetailEntity_.accountBookId, com.cxincx.jz.core.state.d.s().a().id);
        queryBuilderL.equal(DetailEntity_.isDelete, false);
        queryBuilderL.equal(DetailEntity_.isPre, true);
        queryBuilderL.equal(DetailEntity_.detailType, 1L);
        Query queryD = queryBuilderL.build();
        long jD = queryD.count();
        queryD.close();
        if (jD > 0) {
            this.c = this.f9028a.getString(com.cxincx.jz.R.string.home_pre_income, Long.valueOf(jD));
        }
    }
    public final void g() {
        PreActivity.start(this.f9028a, 1);
    }
}
