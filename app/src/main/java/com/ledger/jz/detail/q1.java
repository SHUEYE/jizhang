package com.ledger.jz.detail;

import android.view.View;
import com.ledger.jz.detail.selector.TagSelectDialog;
import com.ledger.jz.detail.selector.base.SelectDialogWrapActivity;
import com.ledger.jz.detail.vm.DetailTemplateCreateViewModel;

/* JADX INFO: loaded from: classes3.dex */
public final class q1 implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1413a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ DetailTemplateCreateActivity f1414b;

    public /* synthetic */ q1(DetailTemplateCreateActivity detailTemplateCreateActivity, int i10) {
        this.f1413a = i10;
        this.f1414b = detailTemplateCreateActivity;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r3v0, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    public final void onClick(View view) {
        switch (this.f1413a) {
            case 0:
                this.f1414b.showInterestDialog();
                break;
            case 1:
                this.f1414b.showPreferentialDialog();
                break;
            case 2:
                this.f1414b.showHandlingFeeDialog();
                break;
            case 3:
                this.f1414b.showDeleteDialog();
                break;
            case 4:
                this.f1414b.save();
                break;
            default:
                DetailTemplateCreateActivity detailTemplateCreateActivity = this.f1414b;
                ((SelectDialogWrapActivity) detailTemplateCreateActivity).mSelectDialog = TagSelectDialog.showDialog(detailTemplateCreateActivity.getActivity(), ((DetailTemplateCreateViewModel) detailTemplateCreateActivity.getViewModel()).getTemplateEntity().bookId, ((DetailTemplateCreateViewModel) detailTemplateCreateActivity.getViewModel()).getTemplateEntity().tags, new DetailO1(this, 8));
                break;
        }
    }
}
