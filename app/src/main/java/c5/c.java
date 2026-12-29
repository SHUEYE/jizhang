package c5;

import com.ledger.jz.core.db.h;
import com.ledger.jz.base.XXBaseActivity;
import com.ledger.jz.setting.recycle.vm.RecycleForDetailViewModel;
import com.ledger.jz.widget.appwidget.AppWidget;
import com.hjq.toast.Toaster;
import da.e;
import java.util.HashSet;
import k3.g;

/* JADX INFO: loaded from: classes3.dex */
public final class c extends com.ledger.jz.core.db.a {
    public final /* synthetic */ int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ XXBaseActivity f338e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ RecycleForDetailViewModel f339f;

    public /* synthetic */ c(RecycleForDetailViewModel recycleForDetailViewModel, XXBaseActivity xXBaseActivity, int i10) {
        this.d = i10;
        this.f339f = recycleForDetailViewModel;
        this.f338e = xXBaseActivity;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v2, resolved type: T */
    /* JADX DEBUG: Multi-variable search result rejected for r0v6, resolved type: T */
    /* JADX WARN: Multi-variable type inference failed */
    public final Object d(Object[] objArr) {
        switch (this.d) {
            case 0:
                RecycleForDetailViewModel recycleForDetailViewModel = this.f339f;
                HashSet hashSet = (HashSet) recycleForDetailViewModel.mSelectSet.getValue();
                h.I(new b(hashSet, 0));
                hashSet.clear();
                recycleForDetailViewModel.mSelectSet.postValue(hashSet);
                e.b().e(new b5.a());
                break;
            default:
                RecycleForDetailViewModel recycleForDetailViewModel2 = this.f339f;
                HashSet hashSet2 = (HashSet) recycleForDetailViewModel2.mSelectSet.getValue();
                h.I(new b(hashSet2, 1));
                hashSet2.clear();
                recycleForDetailViewModel2.mSelectSet.postValue(hashSet2);
                e.b().e(new b5.a());
                break;
        }
        return null;
    }
    public final void m(Object obj) {
        switch (this.d) {
            case 0:
                this.f338e.dismissLoadingDialog();
                Toaster.show(com.ledger.jz.R.string.recycle_delete_success);
                e.b().e(new g());
                this.f339f.loadData();
                break;
            default:
                this.f338e.dismissLoadingDialog();
                Toaster.show(com.ledger.jz.R.string.recycle_rollback_success);
                this.f339f.loadData();
                e.b().e(new g());
                AppWidget.b();
                break;
        }
    }
}
