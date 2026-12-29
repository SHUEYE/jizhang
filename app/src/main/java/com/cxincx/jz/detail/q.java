package com.cxincx.jz.detail;

import android.content.DialogInterface;
import com.cxincx.jz.detail.vm.DetailCreateActivityViewModel;

/* JADX INFO: loaded from: classes3.dex */
public final class q implements DialogInterface.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1410a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ DetailCreateActivity f1411b;

    public /* synthetic */ q(DetailCreateActivity detailCreateActivity, int i10) {
        this.f1410a = i10;
        this.f1411b = detailCreateActivity;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r2v2, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    public final void onClick(DialogInterface dialogInterface, int i10) {
        switch (this.f1410a) {
            case 0:
                this.f1411b.executeSave(false, false, false);
                break;
            case 1:
                this.f1411b.finish();
                break;
            case 2:
                this.f1411b.finish();
                break;
            default:
                DetailCreateActivity detailCreateActivity = this.f1411b;
                ((DetailCreateActivityViewModel) detailCreateActivity.getViewModel()).delete();
                detailCreateActivity.finish();
                break;
        }
    }
}
