package t3;

import android.content.Context;
import android.content.Intent;
import com.cxincx.jz.entity.CycleEntity;
import com.cxincx.jz.entity.CycleEntity_;
import com.cxincx.jz.entity.DetailEntity;
import com.cxincx.jz.entity.DetailEntity_;
import com.cxincx.jz.setting.bx.BxActivity;
import com.cxincx.jz.setting.cycle.CycleActivity;
import io.objectbox.Property;
import io.objectbox.query.Query;
import io.objectbox.query.QueryBuilder;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class d extends c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f9029b;
    public String c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ d(Context context, int i10) {
        super(context);
        this.f9029b = i10;
    }
    public final int a() {
        switch (this.f9029b) {
            case 0:
                return this.f9028a.getColor(com.cxincx.jz.R.color.type_13);
            default:
                return this.f9028a.getColor(com.cxincx.jz.R.color.type_9);
        }
    }
    public final int b() {
        switch (this.f9029b) {
            case 0:
                return this.f9028a.getColor(com.cxincx.jz.R.color.on_type_13);
            default:
                return this.f9028a.getColor(com.cxincx.jz.R.color.on_type_9);
        }
    }
    public final int c() {
        switch (this.f9029b) {
            case 0:
                return com.cxincx.jz.R.drawable.ic_menu_bx;
            default:
                return com.cxincx.jz.R.drawable.ic_menu_cycle;
        }
    }
    public final int d() {
        switch (this.f9029b) {
            case 0:
                return 7;
            default:
                return 4;
        }
    }
    public final String e() {
        switch (this.f9029b) {
            case 0:
                String str = this.c;
                if (str != null) {
                    return str;
                }
                return this.f9028a.getString(com.cxincx.jz.R.string.bx_action_name);
            default:
                String str2 = this.c;
                if (str2 != null) {
                    return str2;
                }
                return this.f9028a.getString(com.cxincx.jz.R.string.cycle_title);
        }
    }
    public final void f() {
        int i10 = 0;
        switch (this.f9029b) {
            case 0:
                QueryBuilder queryBuilderL = com.cxincx.jz.core.db.h.n(DetailEntity.class).l();
                queryBuilderL.equal(DetailEntity_.isDelete, false);
                Property<DetailEntity> property = DetailEntity_.isPre;
                com.cxincx.jz.account.vm.e.d(queryBuilderL, property, false, property);
                queryBuilderL.equal(DetailEntity_.accountBookId, com.cxincx.jz.core.state.d.s().a().id);
                queryBuilderL.equal(DetailEntity_.detailType, 0L);
                queryBuilderL.equal(DetailEntity_.bx, 1L);
                Query queryD = queryBuilderL.build();
                long jD = queryD.count();
                queryD.close();
                if (jD > 0) {
                    this.c = this.f9028a.getString(com.cxincx.jz.R.string.home_bx, Long.valueOf(jD));
                }
                break;
            default:
                QueryBuilder queryBuilderL2 = com.cxincx.jz.core.db.h.n(CycleEntity.class).l();
                queryBuilderL2.equal(CycleEntity_.isPause, false);
                queryBuilderL2.equal(CycleEntity_.bookId, com.cxincx.jz.core.state.d.c());
                Query queryD2 = queryBuilderL2.build();
                List listR = queryD2.find();
                queryD2.close();
                Iterator it = listR.iterator();
                while (it.hasNext()) {
                    if (!((CycleEntity) it.next()).i()) {
                        i10++;
                    }
                }
                if (i10 > 0) {
                    this.c = i10 + "个任务";
                }
                break;
        }
    }
    public final void g() {
        switch (this.f9029b) {
            case 0:
                h(new Intent(this.f9028a, (Class<?>) BxActivity.class));
                break;
            default:
                h(new Intent(this.f9028a, (Class<?>) CycleActivity.class));
                break;
        }
    }
}
