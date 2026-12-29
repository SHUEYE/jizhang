package com.cxincx.jz.detail;

import android.view.View;
import com.cxincx.jz.base.XXBaseActivity;
import com.cxincx.jz.databinding.DetailCreateFragmentBinding;
import com.cxincx.jz.detail.selector.TagSelectDialog;
import com.cxincx.jz.detail.selector.base.SelectDialogWrapFragment;
import com.cxincx.jz.detail.vm.DetailCreateFragmentViewModel;
import com.cxincx.jz.detail.vm.DetailRefundModel;
import com.hjq.toast.Toaster;
import java.util.Calendar;
import java.util.Date;

/* JADX INFO: loaded from: classes3.dex */
public final class u implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1528a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ DetailCreateFragment f1529b;

    public /* synthetic */ u(DetailCreateFragment detailCreateFragment, int i10) {
        this.f1528a = i10;
        this.f1529b = detailCreateFragment;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v1, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    public void a() {
        DetailCreateFragment detailCreateFragment = this.f1529b;
        XXBaseActivity xxActivity = detailCreateFragment.getXxActivity();
        Date borrowDate = ((DetailCreateFragmentViewModel) detailCreateFragment.getViewModel()).getBorrowDate();
        i iVar = new i(24, this);
        if (borrowDate == null) {
            com.cxincx.jz.widget.dialog.d.c(xxActivity, Calendar.getInstance(), new com.cxincx.jz.detail.widget.a(0, iVar));
        } else {
            com.cxincx.jz.widget.dialog.d.k(xxActivity, com.cxincx.jz.R.array.detail_borrow_date, new com.cxincx.jz.account.p(iVar, borrowDate, xxActivity, 3, false));
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r1v2, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r1v26, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r1v31, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r1v40, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r1v44, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r1v50, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r1v64, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r2v20, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r2v35, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r3v1, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r3v4, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r5v0, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    public final void onClick(View view) {
        switch (this.f1528a) {
            case 0:
                DetailCreateFragment detailCreateFragment = this.f1529b;
                com.cxincx.jz.widget.dialog.d.r(detailCreateFragment.getXxActivity(), ((DetailCreateFragmentViewModel) detailCreateFragment.getViewModel()).getCommonModelLiveData().getValue().c, new e(this, 1));
                break;
            case 1:
                ((DetailCreateActivity) this.f1529b.getActivity()).showRemarkDialog();
                break;
            case 2:
                DetailCreateFragment detailCreateFragment2 = this.f1529b;
                ((SelectDialogWrapFragment) detailCreateFragment2).mSelectDialog = TagSelectDialog.showDialog(detailCreateFragment2.getActivity(), ((DetailCreateFragmentViewModel) detailCreateFragment2.getViewModel()).getBookId(), ((DetailCreateFragmentViewModel) detailCreateFragment2.getViewModel()).getCommonModelLiveData().getValue().f1578f, new i(19, this));
                break;
            case 3:
                DetailCreateFragment detailCreateFragment3 = this.f1529b;
                DetailCreateFragmentBinding detailCreateFragmentBinding = detailCreateFragment3.mBinding;
                DetailCreateFragmentViewModel detailCreateFragmentViewModel = (DetailCreateFragmentViewModel) detailCreateFragment3.getViewModel();
                double dB = com.cxincx.jz.core.util.d.B(detailCreateFragmentBinding.tvAmount.getText().toString());
                if (dB <= 0.0d) {
                    Toaster.show(com.cxincx.jz.R.string.detail_create_handling_tip);
                } else {
                    double refund = detailCreateFragmentViewModel.getRefund();
                    int iB = detailCreateFragmentViewModel.getCommonModelLiveData().getValue().b();
                    long j3 = detailCreateFragmentViewModel.getAccountEntity().getValue() == null ? 0L : detailCreateFragmentViewModel.getAccountEntity().getValue().id;
                    if (refund <= 0.0d) {
                        DetailRefundModel detailRefundModel = new DetailRefundModel();
                        detailRefundModel.f1569f = iB;
                        detailRefundModel.f1566a = dB;
                        detailRefundModel.f1567b = dB;
                        detailRefundModel.d = j3;
                        detailRefundModel.c = System.currentTimeMillis();
                        detailCreateFragment3.startActivityForResult(DetailRefundActivity.create(detailCreateFragment3.getActivity(), detailCreateFragmentViewModel.getDetailType(), detailRefundModel, false, false, -1L, null), 7);
                    } else {
                        detailCreateFragment3.startActivityForResult(DetailRefundListActivity.create(detailCreateFragment3.getActivity(), detailCreateFragmentViewModel.getDetailType(), detailCreateFragmentViewModel.getRefundList(), dB, j3, iB, false, -1L, null), 7);
                    }
                }
                if (((DetailCreateFragmentViewModel) detailCreateFragment3.getViewModel()).getRefund() > 0.0d) {
                    detailCreateFragment3.mBinding.chips2.f1623m.setChecked(true);
                }
                break;
            case 4:
                if (!o1.a.f7875i && com.cxincx.jz.core.state.d.s().cc < s5.a.m()) {
                    this.f1529b.showCurrencyDialog();
                } else {
                    o1.a.w(this.f1529b.getXxActivity(), 23, new v1(5, this), null, false);
                }
                break;
            case 5:
                DetailCreateActivity detailCreateActivity = (DetailCreateActivity) this.f1529b.getActivity();
                if (detailCreateActivity != null && detailCreateActivity.getKeyboard().getVisibility() == 8) {
                    detailCreateActivity.showKeyboardDialog();
                    break;
                }
                break;
            case 6:
                if (((DetailCreateFragmentViewModel) this.f1529b.getViewModel()).isPre()) {
                    ((DetailCreateFragmentViewModel) this.f1529b.getViewModel()).setPre(false);
                    this.f1529b.updatePreText();
                } else if (!o1.a.f7875i && com.cxincx.jz.core.state.d.s().pc < s5.a.k()) {
                    ((DetailCreateFragmentViewModel) this.f1529b.getViewModel()).setPre(true);
                    this.f1529b.updatePreText();
                } else {
                    o1.a.w((XXBaseActivity) this.f1529b.getActivity(), ((DetailCreateFragmentViewModel) this.f1529b.getViewModel()).getDetailType() == 0 ? 31 : 22, new v1(7, this), null, false);
                }
                break;
            case 7:
                this.f1529b.showHandlingFeeDialog();
                break;
            case 8:
                this.f1529b.showInterestDialog();
                break;
            case 9:
                if (!((DetailCreateFragmentViewModel) this.f1529b.getViewModel()).isEditMode() && (o1.a.f7875i || com.cxincx.jz.core.state.d.s().bdc >= s5.a.q(5, -5))) {
                    o1.a.w(this.f1529b.getXxActivity(), 39, new v1(8, this), null, false);
                } else {
                    a();
                }
                break;
            case 10:
                DetailCreateFragment detailCreateFragment4 = this.f1529b;
                detailCreateFragment4.showPreferentialDialog();
                if (((DetailCreateFragmentViewModel) detailCreateFragment4.getViewModel()).getPreferential() > 0.0d) {
                    detailCreateFragment4.mBinding.chips.f1617q.setChecked(true);
                }
                break;
            case 11:
                this.f1529b.showTypeDialog();
                break;
            default:
                DetailCreateFragment detailCreateFragment5 = this.f1529b;
                com.cxincx.jz.widget.dialog.d.c(detailCreateFragment5.getXxActivity(), ((DetailCreateFragmentViewModel) detailCreateFragment5.getViewModel()).getCommonModelLiveData().getValue().c, new d(this, 1));
                break;
        }
    }
}
