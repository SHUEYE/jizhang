package com.ledger.jz.detail;

import android.view.View;
import com.ledger.jz.base.XXBaseActivity;
import com.ledger.jz.detail.selector.TypeSelectDialog;
import com.ledger.jz.detail.selector.base.SelectDialogWrapActivity;
import com.ledger.jz.detail.vm.DetailBatchEditViewModel;
import java.util.Calendar;

/* JADX INFO: loaded from: classes3.dex */
public final class b implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1307a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ DetailBatchEditViewModel f1308b;
    public final /* synthetic */ DetailBatchEditActivity c;

    public /* synthetic */ b(DetailBatchEditActivity detailBatchEditActivity, DetailBatchEditViewModel detailBatchEditViewModel, int i10) {
        this.f1307a = i10;
        this.c = detailBatchEditActivity;
        this.f1308b = detailBatchEditViewModel;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v13, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r0v8, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    public final void onClick(View view) {
        switch (this.f1307a) {
            case 0:
                com.ledger.jz.widget.dialog.d.k(this.c.getActivity(), com.ledger.jz.R.array.batch_budget_items, new f0(2, this));
                break;
            case 1:
                com.ledger.jz.widget.dialog.d.k(this.c.getActivity(), com.ledger.jz.R.array.batch_include_items, new f0(3, this));
                break;
            case 2:
                com.ledger.jz.widget.dialog.d.k(this.c.getActivity(), com.ledger.jz.R.array.batch_bx_items, new f0(4, this));
                break;
            case 3:
                com.ledger.jz.widget.dialog.d.k(this.c.getActivity(), com.ledger.jz.R.array.batch_refund_items, new f0(5, this));
                break;
            case 4:
                this.f1308b.reset();
                this.c.updateAll();
                break;
            case 5:
                com.ledger.jz.widget.dialog.d.k(this.c.getActivity(), com.ledger.jz.R.array.batch_remark, new f0(6, this));
                break;
            case 6:
                com.ledger.jz.widget.dialog.d.j(this.c.getActivity(), com.ledger.jz.R.string.batch_replace_1, this.f1308b.getReplaceRemarkFrom(), com.ledger.jz.R.string.batch_replace_hint, -1, new i(9, this));
                break;
            case 7:
                com.ledger.jz.widget.dialog.d.j(this.c.getActivity(), com.ledger.jz.R.string.batch_replace_2, this.f1308b.getReplaceRemarkTo(), com.ledger.jz.R.string.batch_replace_hint, -1, new i(10, this));
                break;
            case 8:
                boolean zIsChanged = this.f1308b.isChanged();
                DetailBatchEditActivity detailBatchEditActivity = this.c;
                if (!zIsChanged) {
                    detailBatchEditActivity.finish();
                } else {
                    detailBatchEditActivity.save();
                }
                break;
            case 9:
                DetailBatchEditActivity detailBatchEditActivity2 = this.c;
                Calendar date = ((DetailBatchEditViewModel) detailBatchEditActivity2.getViewModel()).getDate();
                if (date == null) {
                    date = Calendar.getInstance();
                }
                com.ledger.jz.widget.dialog.d.c(detailBatchEditActivity2.getActivity(), date, new d(this, 0));
                break;
            case 10:
                DetailBatchEditActivity detailBatchEditActivity3 = this.c;
                Calendar time = ((DetailBatchEditViewModel) detailBatchEditActivity3.getViewModel()).getTime();
                if (time == null) {
                    time = Calendar.getInstance();
                }
                com.ledger.jz.widget.dialog.d.r(detailBatchEditActivity3.getActivity(), time, new e(this, 0));
                break;
            default:
                DetailBatchEditActivity detailBatchEditActivity4 = this.c;
                XXBaseActivity<?> activity = detailBatchEditActivity4.getActivity();
                DetailBatchEditViewModel detailBatchEditViewModel = this.f1308b;
                ((SelectDialogWrapActivity) detailBatchEditActivity4).mSelectDialog = TypeSelectDialog.showDialog(activity, detailBatchEditViewModel.getDetailType(), com.ledger.jz.core.state.d.s().a().id, detailBatchEditViewModel.getCurrentSelectTypeId(), new i(11, this));
                break;
        }
    }
}
