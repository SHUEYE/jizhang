package com.ledger.jz.detail.setting;

import android.content.DialogInterface;
import com.ledger.jz.detail.setting.vm.DetailCommonRemarkViewModel;
import com.ledger.jz.entity.CommonRemarkEntity;

/* JADX INFO: loaded from: classes3.dex */
public final class d implements DialogInterface.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1518a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ DetailCommonRemarkManageActivity f1519b;

    public d(DetailCommonRemarkManageActivity detailCommonRemarkManageActivity, int i10) {
        this.f1519b = detailCommonRemarkManageActivity;
        this.f1518a = i10;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    public final void onClick(DialogInterface dialogInterface, int i10) {
        DetailCommonRemarkManageActivity detailCommonRemarkManageActivity = this.f1519b;
        DetailCommonRemarkManageActivity.Adapter adapter = detailCommonRemarkManageActivity.mAdapter;
        int i11 = this.f1518a;
        CommonRemarkEntity item = adapter.getItem(i11);
        if (item != null) {
            ((DetailCommonRemarkViewModel) detailCommonRemarkManageActivity.getViewModel()).deleteRemark(item);
            detailCommonRemarkManageActivity.mAdapter.getData().remove(i11);
            detailCommonRemarkManageActivity.mAdapter.notifyItemRemoved(i11);
        }
    }
}
