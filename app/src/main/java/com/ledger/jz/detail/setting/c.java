package com.ledger.jz.detail.setting;

import android.app.Dialog;
import android.text.TextUtils;
import com.ledger.jz.detail.setting.vm.DetailCommonRemarkViewModel;
import com.ledger.jz.entity.CommonRemarkEntity;
import com.hjq.toast.Toaster;

/* JADX INFO: loaded from: classes3.dex */
public final class c implements com.ledger.jz.widget.dialog.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ CommonRemarkEntity f1516a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f1517b;
    public final /* synthetic */ DetailCommonRemarkManageActivity c;

    public c(DetailCommonRemarkManageActivity detailCommonRemarkManageActivity, CommonRemarkEntity commonRemarkEntity, int i10) {
        this.c = detailCommonRemarkManageActivity;
        this.f1516a = commonRemarkEntity;
        this.f1517b = i10;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v1, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    public final void f(Dialog dialog, String str) {
        if (TextUtils.isEmpty(str)) {
            Toaster.show(com.ledger.jz.R.string.setting_remark_common_hint);
            return;
        }
        dialog.dismiss();
        DetailCommonRemarkManageActivity detailCommonRemarkManageActivity = this.c;
        ((DetailCommonRemarkViewModel) detailCommonRemarkManageActivity.getViewModel()).updateRemark(this.f1516a, str);
        detailCommonRemarkManageActivity.mAdapter.notifyItemChanged(this.f1517b);
    }
}
