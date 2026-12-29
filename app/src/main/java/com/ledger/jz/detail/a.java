package com.ledger.jz.detail;

import android.view.View;
import com.ledger.jz.detail.selector.AccountSelectDialog;
import com.ledger.jz.detail.selector.MemberSelectDialog;
import com.ledger.jz.detail.selector.ShopSelectDialog;
import com.ledger.jz.detail.selector.TagSelectDialog;
import com.ledger.jz.detail.selector.base.SelectDialogWrapActivity;
import com.ledger.jz.detail.vm.DetailBatchEditViewModel;

/* JADX INFO: loaded from: classes3.dex */
public final class a implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1290a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ DetailBatchEditActivity f1291b;

    public /* synthetic */ a(DetailBatchEditActivity detailBatchEditActivity, int i10) {
        this.f1290a = i10;
        this.f1291b = detailBatchEditActivity;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r2v3, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r3v2, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r3v5, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    public final void onClick(View view) {
        switch (this.f1290a) {
            case 0:
                long jC = com.ledger.jz.core.state.d.c();
                DetailBatchEditActivity detailBatchEditActivity = this.f1291b;
                ((SelectDialogWrapActivity) detailBatchEditActivity).mSelectDialog = MemberSelectDialog.showDialog(detailBatchEditActivity, jC, ((DetailBatchEditViewModel) detailBatchEditActivity.getViewModel()).getReplaceMemberFrom(), new i(2, this));
                break;
            case 1:
                long jC2 = com.ledger.jz.core.state.d.c();
                DetailBatchEditActivity detailBatchEditActivity2 = this.f1291b;
                ((SelectDialogWrapActivity) detailBatchEditActivity2).mSelectDialog = MemberSelectDialog.showDialog(detailBatchEditActivity2, jC2, ((DetailBatchEditViewModel) detailBatchEditActivity2.getViewModel()).getReplaceMemberTo(), new i(3, this));
                break;
            case 2:
                com.ledger.jz.widget.dialog.d.k(this.f1291b.getActivity(), com.ledger.jz.R.array.batch_tag, new f0(1, this));
                break;
            case 3:
                DetailBatchEditActivity detailBatchEditActivity3 = this.f1291b;
                ((SelectDialogWrapActivity) detailBatchEditActivity3).mSelectDialog = TagSelectDialog.showDialog(detailBatchEditActivity3.getActivity(), com.ledger.jz.core.state.d.c(), ((DetailBatchEditViewModel) detailBatchEditActivity3.getViewModel()).getReplaceTagFrom(), new i(5, this));
                break;
            case 4:
                DetailBatchEditActivity detailBatchEditActivity4 = this.f1291b;
                ((SelectDialogWrapActivity) detailBatchEditActivity4).mSelectDialog = TagSelectDialog.showDialog(detailBatchEditActivity4.getActivity(), com.ledger.jz.core.state.d.c(), ((DetailBatchEditViewModel) detailBatchEditActivity4.getViewModel()).getReplaceTagTo(), new i(6, this));
                break;
            case 5:
                DetailBatchEditActivity detailBatchEditActivity5 = this.f1291b;
                ((SelectDialogWrapActivity) detailBatchEditActivity5).mSelectDialog = ShopSelectDialog.showDialog(detailBatchEditActivity5.getActivity(), com.ledger.jz.core.state.d.c(), new i(7, this));
                break;
            case 6:
                com.ledger.jz.setting.currency.c.l(this.f1291b.getActivity(), new i(12, this));
                break;
            case 7:
                DetailBatchEditActivity detailBatchEditActivity6 = this.f1291b;
                ((SelectDialogWrapActivity) detailBatchEditActivity6).mSelectDialog = AccountSelectDialog.showDialog(detailBatchEditActivity6.getActivity(), false, new i(13, this));
                break;
            case 8:
                DetailBatchEditActivity detailBatchEditActivity7 = this.f1291b;
                ((SelectDialogWrapActivity) detailBatchEditActivity7).mSelectDialog = AccountSelectDialog.showDialog(detailBatchEditActivity7.getActivity(), false, new i(14, this));
                break;
            default:
                com.ledger.jz.widget.dialog.d.k(this.f1291b.getActivity(), com.ledger.jz.R.array.batch_member, new f0(7, this));
                break;
        }
    }
}
