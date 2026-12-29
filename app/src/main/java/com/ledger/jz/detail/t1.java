package com.ledger.jz.detail;

import com.ledger.jz.detail.vm.DetailTemplateCreateViewModel;

/* JADX INFO: loaded from: classes3.dex */
public final class t1 implements com.ledger.jz.detail.widget.p, com.ledger.jz.detail.widget.k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1526a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ DetailTemplateCreateActivity f1527b;

    public /* synthetic */ t1(DetailTemplateCreateActivity detailTemplateCreateActivity, int i10) {
        this.f1526a = i10;
        this.f1527b = detailTemplateCreateActivity;
    }

    /* JADX DEBUG: Class process forced to load method for inline: com.ledger.jz.detail.DetailTemplateCreateActivity.h(com.ledger.jz.detail.DetailTemplateCreateActivity):com.ledger.jz.databinding.DetailTemplateCreateActivityBinding */
    /* JADX DEBUG: Multi-variable search result rejected for r0v1, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r5v1, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r5v4, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    public void a(double d, boolean z4) {
        DetailTemplateCreateActivity detailTemplateCreateActivity = this.f1527b;
        if (d == 0.0d) {
            ((DetailTemplateCreateViewModel) detailTemplateCreateActivity.getViewModel()).getTemplateEntity().handingFeeAmount = 0.0d;
            detailTemplateCreateActivity.mBinding.layoutHandlingFee.setText(detailTemplateCreateActivity.getString(com.ledger.jz.R.string.detail_create_handling_fee));
        } else {
            ((DetailTemplateCreateViewModel) detailTemplateCreateActivity.getViewModel()).getTemplateEntity().handingFeeAmount = d;
            ((DetailTemplateCreateViewModel) detailTemplateCreateActivity.getViewModel()).getTemplateEntity().outIncludeHandlingFee = z4;
            detailTemplateCreateActivity.updateHandlingFeeText();
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r1v3, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    public void b(double d) {
        switch (this.f1526a) {
            case 0:
                DetailTemplateCreateActivity detailTemplateCreateActivity = this.f1527b;
                ((DetailTemplateCreateViewModel) detailTemplateCreateActivity.getViewModel()).getTemplateEntity().interest = d;
                detailTemplateCreateActivity.updateInterestText();
                break;
            default:
                DetailTemplateCreateActivity detailTemplateCreateActivity2 = this.f1527b;
                ((DetailTemplateCreateViewModel) detailTemplateCreateActivity2.getViewModel()).getTemplateEntity().preferentialAmount = d;
                detailTemplateCreateActivity2.updatePreferentialText();
                break;
        }
    }
}
