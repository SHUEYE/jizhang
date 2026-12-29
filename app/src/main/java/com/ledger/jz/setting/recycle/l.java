package com.ledger.jz.setting.recycle;

import android.content.DialogInterface;
import com.ledger.jz.setting.recycle.vm.RecycleForDetailViewModel;

/* JADX INFO: loaded from: classes3.dex */
public final class l implements DialogInterface.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2326a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ RecycleForDetailActivity f2327b;

    public /* synthetic */ l(RecycleForDetailActivity recycleForDetailActivity, int i10) {
        this.f2326a = i10;
        this.f2327b = recycleForDetailActivity;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r2v1, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r2v3, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    public final void onClick(DialogInterface dialogInterface, int i10) {
        switch (this.f2326a) {
            case 0:
                RecycleForDetailActivity recycleForDetailActivity = this.f2327b;
                ((RecycleForDetailViewModel) recycleForDetailActivity.getViewModel()).delete(recycleForDetailActivity);
                break;
            default:
                RecycleForDetailActivity recycleForDetailActivity2 = this.f2327b;
                ((RecycleForDetailViewModel) recycleForDetailActivity2.getViewModel()).rollback(recycleForDetailActivity2);
                break;
        }
    }
}
