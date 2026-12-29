package com.cxincx.jz.setting.cycle;

import com.cxincx.jz.detail.search.SearchFilterSelectActivity;
import com.cxincx.jz.setting.cycle.vm.CycleViewModel;

/* JADX INFO: loaded from: classes3.dex */
public final class a implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2157a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ CycleActivity f2158b;

    public /* synthetic */ a(CycleActivity cycleActivity, int i10) {
        this.f2157a = i10;
        this.f2158b = cycleActivity;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v4, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    public final void run() {
        switch (this.f2157a) {
            case 0:
                CycleActivity cycleActivity = this.f2158b;
                cycleActivity.startActivity(CycleEditActivity.create(cycleActivity.getActivity(), -1L));
                break;
            case 1:
                CycleActivity cycleActivity2 = this.f2158b;
                cycleActivity2.startActivity(FamilyCardActivity.create(cycleActivity2.getActivity(), -1L));
                break;
            default:
                CycleActivity cycleActivity3 = this.f2158b;
                cycleActivity3.mBookLauncher.launch(SearchFilterSelectActivity.create(cycleActivity3.getActivity(), ((CycleViewModel) cycleActivity3.getViewModel()).getBook(), com.cxincx.jz.R.string.book, (long[]) null, 0));
                break;
        }
    }
}
