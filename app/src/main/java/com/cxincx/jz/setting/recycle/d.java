package com.cxincx.jz.setting.recycle;

import android.content.DialogInterface;
import com.cxincx.jz.setting.recycle.vm.RecycleForAccountViewModel;

/* JADX INFO: loaded from: classes3.dex */
public final class d implements DialogInterface.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2313a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ RecycleForAccountActivity f2314b;

    public /* synthetic */ d(RecycleForAccountActivity recycleForAccountActivity, int i10) {
        this.f2313a = i10;
        this.f2314b = recycleForAccountActivity;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r1v3, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r1v6, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    public final void onClick(DialogInterface dialogInterface, int i10) {
        switch (this.f2313a) {
            case 0:
                ((RecycleForAccountViewModel) this.f2314b.getViewModel()).delete();
                break;
            default:
                ((RecycleForAccountViewModel) this.f2314b.getViewModel()).rollback();
                break;
        }
    }
}
