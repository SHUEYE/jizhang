package s3;

import com.ledger.jz.core.db.h;
import com.ledger.jz.core.db.q;
import com.ledger.jz.detail.vm.DetailQueryModel;
import com.ledger.jz.entity.BudgetItemEntity;
import com.ledger.jz.setting.cycle.m;
import java.util.Date;
import com.ledger.jz.core.state.d;

/* JADX INFO: loaded from: classes3.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public BudgetItemEntity f8960a;

    public final DetailQueryModel a() {
        DetailQueryModel detailQueryModel = new DetailQueryModel();
        detailQueryModel.c = false;
        detailQueryModel.f1565z = false;
        detailQueryModel.d = false;
        detailQueryModel.A = true;
        BudgetItemEntity budgetItemEntity = this.f8960a;
        int i10 = budgetItemEntity.detailType;
        if (i10 != 2) {
            detailQueryModel.f1554n = i10;
        } else {
            detailQueryModel.f1555o = new int[]{0, 1};
        }
        detailQueryModel.f1548h = budgetItemEntity.startDate;
        detailQueryModel.f1549i = budgetItemEntity.endDate;
        detailQueryModel.f1544a = budgetItemEntity.name;
        detailQueryModel.f1552l = k0.a.H(budgetItemEntity.itemTypes);
        detailQueryModel.f1562w = k0.a.H(this.f8960a.accounts);
        detailQueryModel.f1557q = k0.a.H(this.f8960a.members);
        detailQueryModel.f1561u = k0.a.H(this.f8960a.tags);
        detailQueryModel.f1559s = k0.a.H(this.f8960a.shops);
        return detailQueryModel;
    }

    public final BudgetItemEntity b() {
        BudgetItemEntity budgetItemEntity = (BudgetItemEntity) h.n(BudgetItemEntity.class).d(this.f8960a.id);
        this.f8960a = budgetItemEntity;
        budgetItemEntity.e();
        BudgetItemEntity budgetItemEntity2 = this.f8960a;
        budgetItemEntity2.speeding = q.i(budgetItemEntity2.startDate, budgetItemEntity2.endDate, k0.a.H(budgetItemEntity2.itemTypes), k0.a.H(this.f8960a.accounts), k0.a.H(this.f8960a.members), k0.a.H(this.f8960a.shops), k0.a.H(this.f8960a.tags), this.f8960a.detailType, d.c());
        Date date = new Date();
        this.f8960a.todaySpeeding = q.i(m.o(date), m.n(date), k0.a.H(this.f8960a.itemTypes), k0.a.H(this.f8960a.accounts), k0.a.H(this.f8960a.members), k0.a.H(this.f8960a.shops), k0.a.H(this.f8960a.tags), this.f8960a.detailType, d.c());
        return this.f8960a;
    }
}
