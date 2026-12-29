package com.ledger.jz.setting.recycle;

import android.content.DialogInterface;
import com.ledger.jz.setting.recycle.vm.RecycleForBookViewModel;

/* JADX INFO: loaded from: classes3.dex */
public final class h implements DialogInterface.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2319a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ RecycleForBookActivity f2320b;

    public /* synthetic */ h(RecycleForBookActivity recycleForBookActivity, int i10) {
        this.f2319a = i10;
        this.f2320b = recycleForBookActivity;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r1v4, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r2v1, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    public final void onClick(DialogInterface dialogInterface, int i10) {
        switch (this.f2319a) {
            case 0:
                RecycleForBookActivity recycleForBookActivity = this.f2320b;
                ((RecycleForBookViewModel) recycleForBookActivity.getViewModel()).delete(recycleForBookActivity);
                break;
            default:
                ((RecycleForBookViewModel) this.f2320b.getViewModel()).rollback();
                break;
        }
    }
}
