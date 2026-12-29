package com.ledger.jz.setting.export;

import android.content.DialogInterface;
import com.ledger.jz.entity.ImportBillEntity;
import com.ledger.jz.setting.export.vm.ImportManageViewModel;

/* JADX INFO: loaded from: classes3.dex */
public final class r implements DialogInterface.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2267a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean[] f2268b;
    public final /* synthetic */ ImportManageActivity c;

    public r(ImportManageActivity importManageActivity, int i10, boolean[] zArr) {
        this.c = importManageActivity;
        this.f2267a = i10;
        this.f2268b = zArr;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    public final void onClick(DialogInterface dialogInterface, int i10) {
        ImportManageActivity importManageActivity = this.c;
        ImportManageActivity.Adapter adapter = importManageActivity.mAdapter;
        int i11 = this.f2267a;
        ImportBillEntity item = adapter.getItem(i11);
        if (item != null) {
            ((ImportManageViewModel) importManageActivity.getViewModel()).delete(item, this.f2268b[0]);
            importManageActivity.mAdapter.getData().remove(i11);
            importManageActivity.mAdapter.notifyItemRemoved(i11);
        }
    }
}
