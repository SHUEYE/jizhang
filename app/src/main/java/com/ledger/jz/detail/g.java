package com.ledger.jz.detail;

import android.content.Context;
import android.view.View;
import com.ledger.jz.detail.selector.AccountSelectDialog;
import com.ledger.jz.detail.selector.BookSelectDialog;
import com.ledger.jz.detail.selector.base.SelectDialogWrapActivity;
import com.ledger.jz.detail.vm.DetailCreateFragmentViewModel;
import com.ledger.jz.detail.vm.DetailRefundListViewModel;
import com.ledger.jz.detail.vm.DetailRefundModel;
import com.ledger.jz.detail.vm.PreIncomeConfirmViewModel;
import com.ledger.jz.entity.ItemTypeEntity;
import com.haibin.calendarview.Calendar;
import com.haibin.calendarview.CalendarView;
import com.hjq.toast.Toaster;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes3.dex */
public final class g implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1362a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f1363b;

    public /* synthetic */ g(int i10, Object obj) {
        this.f1362a = i10;
        this.f1363b = obj;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v10, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r1v12, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r2v11, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r2v15, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r2v18, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r2v6, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    public final void onClick(View view) {
        switch (this.f1362a) {
            case 0:
                CalendarView calendarView = ((DetailCalendarActivity) this.f1363b).mHeaderBinding.calendar;
                com.haibin.calendarview.v vVar = calendarView.f4034a;
                if (calendarView.a(vVar.h0)) {
                    Calendar calendarB = vVar.b();
                    com.haibin.calendarview.k kVar = vVar.f4109n0;
                    if (kVar != null && ((h) kVar).b(calendarB)) {
                        vVar.f4109n0.getClass();
                    } else {
                        Calendar calendarB2 = vVar.b();
                        vVar.f4117r0 = calendarB2;
                        vVar.f4119s0 = calendarB2;
                        vVar.e();
                        calendarView.f4037f.getClass();
                        if (calendarView.f4035b.getVisibility() == 0) {
                            calendarView.f4035b.scrollToCurrent(false);
                            calendarView.c.updateSelected(vVar.f4119s0, false);
                        } else {
                            calendarView.c.scrollToCurrent(false);
                        }
                        calendarView.f4036e.scrollToYear(vVar.h0.getYear(), false);
                    }
                    break;
                }
                break;
            case 1:
                Integer num = (Integer) view.getTag(com.ledger.jz.R.id.grid_item_type);
                if (num != null) {
                    int iIntValue = num.intValue();
                    b0 b0Var = (b0) this.f1363b;
                    ItemTypeEntity itemTypeEntity = (ItemTypeEntity) b0Var.getItem(iIntValue);
                    ((DetailCreateFragmentViewModel) b0Var.d.getViewModel()).setSelectTypeFromUser(true);
                    b0Var.c.setValue(itemTypeEntity);
                }
                break;
            case 2:
                DetailRefundActivity detailRefundActivity = (DetailRefundActivity) this.f1363b;
                ((SelectDialogWrapActivity) detailRefundActivity).mSelectDialog = AccountSelectDialog.showDialog(detailRefundActivity.getActivity(), false, new i(29, this));
                break;
            case 3:
                DetailRefundListActivity detailRefundListActivity = (DetailRefundListActivity) this.f1363b;
                double max = ((DetailRefundListViewModel) detailRefundListActivity.getViewModel()).getMax() - ((DetailRefundListViewModel) detailRefundListActivity.getViewModel()).getSum();
                if (max > 0.0d) {
                    ArrayList<DetailRefundModel> refundModels = ((DetailRefundListViewModel) detailRefundListActivity.getViewModel()).getRefundModels();
                    if (refundModels == null || refundModels.size() == 0 || ((DetailRefundListViewModel) detailRefundListActivity.getViewModel()).canFreeUse()) {
                        detailRefundListActivity.add(max);
                    } else {
                        o1.a.w(detailRefundListActivity, ((DetailRefundListViewModel) detailRefundListActivity.getViewModel()).getType() == 0 ? 20 : 29, new z0(this, max), null, false);
                    }
                } else {
                    Toaster.show(com.ledger.jz.R.string.detail_refund_tip_no_need);
                }
                break;
            case 4:
                ((DetailTemplateFragment) this.f1363b).dismissAllowingStateLoss();
                break;
            case 5:
                BookSelectDialog.showDialog((Context) ((PreActivity) this.f1363b).getActivity(), false, false, (com.ledger.jz.detail.selector.base.b) new DetailO1(this, 9));
                break;
            default:
                Toaster.show(((PreIncomeConfirmViewModel) this.f1363b).isPreSpeeding() ? com.ledger.jz.R.string.pre_amount_speeding_not_support : com.ledger.jz.R.string.pre_amount_income_not_support);
                break;
        }
    }
}
