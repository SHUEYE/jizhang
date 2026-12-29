package com.ledger.jz.detail;

import android.view.View;
import com.ledger.jz.detail.vm.DetailCreateActivityViewModel;
import com.hjq.toast.Toaster;

/* JADX INFO: loaded from: classes3.dex */
public final class s implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1420a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ DetailCreateActivity f1421b;

    public /* synthetic */ s(DetailCreateActivity detailCreateActivity, int i10) {
        this.f1420a = i10;
        this.f1421b = detailCreateActivity;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v0, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    public final void onClick(View view) {
        switch (this.f1420a) {
            case 0:
                this.f1421b.showBookList();
                break;
            case 1:
                DetailCreateActivity detailCreateActivity = this.f1421b;
                ((DetailCreateActivityViewModel) detailCreateActivity.getViewModel()).copy();
                detailCreateActivity.updateBottomBar(true);
                da.e.b().e(new k3.b());
                Toaster.show(com.ledger.jz.R.string.new_detail_copy_success);
                break;
            case 2:
                this.f1421b.showDeleteDialog();
                break;
            case 3:
                this.f1421b.executeSave(false, false, false);
                break;
            default:
                this.f1421b.executeSave(true, false, false);
                break;
        }
    }
}
