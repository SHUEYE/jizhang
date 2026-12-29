package s3;

import com.cxincx.jz.core.db.h;
import com.cxincx.jz.core.db.q;
import com.cxincx.base.activity.BaseApplication;
import com.cxincx.jz.entity.BudgetItemEntity;
import com.cxincx.jz.entity.BudgetItemEntity_;
import io.objectbox.Property;
import io.objectbox.query.Query;
import io.objectbox.query.QueryBuilder;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import com.cxincx.jz.core.state.d;

/* JADX INFO: loaded from: classes3.dex */
public final class c implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8961a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f8962b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ boolean d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ArrayList f8963e;

    public c(int i10, int i11, boolean z4, boolean z7, ArrayList arrayList) {
        this.f8961a = i10;
        this.f8962b = i11;
        this.c = z4;
        this.d = z7;
        this.f8963e = arrayList;
    }
    public final void run() {
        Class cls;
        int i10;
        String string;
        long j3 = com.cxincx.jz.core.state.d.s().a().id;
        boolean z4 = this.d;
        boolean z7 = this.c;
        int i11 = this.f8962b;
        ArrayList arrayList = this.f8963e;
        int i12 = this.f8961a;
        if (i12 != -1) {
            QueryBuilder queryBuilderL = h.n(BudgetItemEntity.class).l();
            queryBuilderL.equal(BudgetItemEntity_.isRepeat, true);
            queryBuilderL.equal(BudgetItemEntity_.bookId, j3);
            cls = BudgetItemEntity.class;
            queryBuilderL.equal(BudgetItemEntity_.detailType, i11);
            if (z7) {
                queryBuilderL.equal(BudgetItemEntity_.showHome, true);
            }
            if (i12 != -2) {
                queryBuilderL.equal(BudgetItemEntity_.type, i12);
            }
            if (z4) {
                queryBuilderL.equal(BudgetItemEntity_.isHide, true);
            } else {
                Property<BudgetItemEntity> property = BudgetItemEntity_.isHide;
                queryBuilderL.isNull(property);
                queryBuilderL.or();
                queryBuilderL.equal(property, false);
            }
            Query queryD = queryBuilderL.build();
            List<BudgetItemEntity> listR = queryD.find();
            queryD.close();
            HashMap map = new HashMap();
            if (k0.a.C(listR)) {
                for (BudgetItemEntity budgetItemEntity : listR) {
                    if (map.containsKey(Integer.valueOf(budgetItemEntity.type))) {
                        ((ArrayList) map.get(Integer.valueOf(budgetItemEntity.type))).add(budgetItemEntity);
                    } else {
                        ArrayList arrayList2 = new ArrayList();
                        arrayList2.add(budgetItemEntity);
                        map.put(Integer.valueOf(budgetItemEntity.type), arrayList2);
                    }
                }
                for (Map.Entry entry : ((java.util.Map<?, ?>) map).entrySet()) {
                    if (((Integer) entry.getKey()).intValue() == 0) {
                        string = BaseApplication.f1092a.getString(i11 == 0 ? com.cxincx.jz.R.string.budget_type_month : com.cxincx.jz.R.string.budget_type_month2);
                    } else if (((Integer) entry.getKey()).intValue() == 1) {
                        string = BaseApplication.f1092a.getString(i11 == 0 ? com.cxincx.jz.R.string.budget_type_year : com.cxincx.jz.R.string.budget_type_year2);
                    } else if (((Integer) entry.getKey()).intValue() == 2) {
                        string = BaseApplication.f1092a.getString(i11 == 0 ? com.cxincx.jz.R.string.budget_type_week : com.cxincx.jz.R.string.budget_type_week2);
                    } else {
                        string = "";
                    }
                    b bVar = new b(((Integer) entry.getKey()).intValue());
                    ArrayList arrayList3 = (ArrayList) entry.getValue();
                    Collections.sort(arrayList3);
                    bVar.f1093a = arrayList3;
                    bVar.f1094b = true;
                    bVar.c = string;
                    arrayList.add(bVar);
                }
                Collections.sort(arrayList);
            }
        } else {
            cls = BudgetItemEntity.class;
        }
        if (i12 == -2 || i12 == -1) {
            QueryBuilder queryBuilderL2 = h.n(cls).l();
            queryBuilderL2.equal(BudgetItemEntity_.isRepeat, false);
            queryBuilderL2.equal(BudgetItemEntity_.bookId, j3);
            queryBuilderL2.equal(BudgetItemEntity_.detailType, i11);
            if (z7) {
                queryBuilderL2.equal(BudgetItemEntity_.showHome, true);
            }
            if (z4) {
                queryBuilderL2.equal(BudgetItemEntity_.isHide, true);
                i10 = 0;
            } else {
                Property<BudgetItemEntity> property2 = BudgetItemEntity_.isHide;
                queryBuilderL2.isNull(property2);
                queryBuilderL2.or();
                i10 = 0;
                queryBuilderL2.equal(property2, false);
            }
            Query queryD2 = queryBuilderL2.build();
            List listR2 = queryD2.find();
            queryD2.close();
            if (k0.a.C(listR2)) {
                Collections.sort(listR2);
                b bVar2 = new b(100);
                bVar2.f1093a = listR2;
                bVar2.f1094b = true;
                bVar2.c = BaseApplication.f1092a.getString(com.cxincx.jz.R.string.custom);
                arrayList.add(bVar2);
            }
        } else {
            i10 = 0;
        }
        if (k0.a.C(arrayList)) {
            int i13 = i10;
            while (i13 < arrayList.size()) {
                List list = ((b) arrayList.get(i13)).f1093a;
                for (int i14 = i10; i14 < list.size(); i14++) {
                    BudgetItemEntity budgetItemEntity2 = (BudgetItemEntity) list.get(i14);
                    budgetItemEntity2.e();
                    if (budgetItemEntity2.isDefault || o1.a.f7875i) {
                        budgetItemEntity2.speeding = q.i(budgetItemEntity2.startDate, budgetItemEntity2.endDate, k0.a.H(budgetItemEntity2.itemTypes), k0.a.H(budgetItemEntity2.accounts), k0.a.H(budgetItemEntity2.members), k0.a.H(budgetItemEntity2.shops), k0.a.H(budgetItemEntity2.tags), budgetItemEntity2.detailType, j3);
                    }
                }
                i13++;
                i10 = 0;
            }
        }
    }
}
