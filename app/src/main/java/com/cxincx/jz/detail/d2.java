package com.cxincx.jz.detail;

import android.view.View;
import com.cxincx.jz.detail.selector.AccountSelectDialog;
import com.cxincx.jz.detail.selector.base.SelectDialogWrapActivity;

/* JADX INFO: loaded from: classes3.dex */
public final class d2 implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1346a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ PreIncomeConfirmActivity f1347b;

    public /* synthetic */ d2(PreIncomeConfirmActivity preIncomeConfirmActivity, int i10) {
        this.f1346a = i10;
        this.f1347b = preIncomeConfirmActivity;
    }
    public final void onClick(View view) {
        switch (this.f1346a) {
            case 0:
                PreIncomeConfirmActivity preIncomeConfirmActivity = this.f1347b;
                ((SelectDialogWrapActivity) preIncomeConfirmActivity).mSelectDialog = AccountSelectDialog.showDialog(preIncomeConfirmActivity.getActivity(), false, new DetailO1(this, 10));
                break;
            default:
                this.f1347b.save();
                break;
        }
    }
}
