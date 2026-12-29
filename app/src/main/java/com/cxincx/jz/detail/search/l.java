package com.cxincx.jz.detail.search;

import android.view.View;
import com.cxincx.jz.detail.search.vm.SearchFilterViewModel;
import com.cxincx.jz.detail.search.vm.SearchViewModel;

/* JADX INFO: loaded from: classes3.dex */
public final class l implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1444a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f1445b;

    public /* synthetic */ l(int i10, Object obj) {
        this.f1444a = i10;
        this.f1445b = obj;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r5v18, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    public final void onClick(View view) {
        switch (this.f1444a) {
            case 0:
                ((SearchFilterActivity) this.f1445b).onChipClick(1);
                break;
            case 1:
                ((SearchFilterActivity) this.f1445b).onChipClick(7);
                break;
            case 2:
                ((SearchFilterActivity) this.f1445b).onChipClick(30);
                break;
            case 3:
                ((SearchFilterActivity) this.f1445b).onChipClick(90);
                break;
            case 4:
                ((SearchFilterActivity) this.f1445b).onChipClick(180);
                break;
            case 5:
                ((SearchFilterActivity) this.f1445b).onChipClick(365);
                break;
            case 6:
                ((SearchFilterActivity) this.f1445b).onChipClick(-1);
                break;
            case 7:
                ((SearchFilterActivity) this.f1445b).onChipClick(view);
                break;
            case 8:
                ((SearchFilterActivity) this.f1445b).onChipClick(view);
                break;
            case 9:
                ((SearchFilterActivity) this.f1445b).onChipClick(view);
                break;
            case 10:
                int i10 = com.cxincx.jz.core.state.d.s().sxc;
                int iN = s5.a.n();
                SearchFilterActivity searchFilterActivity = (SearchFilterActivity) this.f1445b;
                if (i10 >= iN) {
                    o1.a.w(searchFilterActivity, 16, new p(this), null, false);
                } else {
                    searchFilterActivity.save(((SearchFilterViewModel) searchFilterActivity.getViewModel()).getFilterModel());
                }
                break;
            default:
                ((SearchViewModel) this.f1445b).clearHistory();
                break;
        }
    }
}
