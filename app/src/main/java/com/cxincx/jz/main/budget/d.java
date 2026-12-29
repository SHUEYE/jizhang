package com.cxincx.jz.main.budget;

import android.view.View;
import com.cxincx.jz.detail.search.SearchFilterSelectActivity;
import com.cxincx.jz.main.budget.vm.BudgetEditViewModel;
import com.cxincx.jz.widget.keyboard.KeyboardDialog;
import kotlin.collections.z;

/* JADX INFO: loaded from: classes3.dex */
public final class d implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1973a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ BudgetEditViewModel f1974b;
    public final /* synthetic */ BudgetEditActivity c;

    public /* synthetic */ d(BudgetEditActivity budgetEditActivity, BudgetEditViewModel budgetEditViewModel, int i10) {
        this.f1973a = i10;
        this.c = budgetEditActivity;
        this.f1974b = budgetEditViewModel;
    }
    public final void onClick(View view) {
        int i10 = 3;
        int i11 = 5;
        boolean z4 = true;
        BudgetEditViewModel budgetEditViewModel = this.f1974b;
        BudgetEditActivity budgetEditActivity = this.c;
        boolean z7 = false;
        switch (this.f1973a) {
            case 0:
                budgetEditActivity.startActivityForResult(SearchFilterSelectActivity.create(budgetEditActivity.getActivity(), budgetEditViewModel.getShopIds(), com.cxincx.jz.R.string.detail_shop_title, new long[]{budgetEditViewModel.getEntity().bookId}, 0), 4);
                break;
            case 1:
                z.h(budgetEditActivity.getActivity());
                KeyboardDialog keyboardDialog = new KeyboardDialog(budgetEditActivity.getActivity());
                keyboardDialog.setInitValue(budgetEditActivity.mBinding.tvAmount.getText().toString());
                if (!budgetEditViewModel.isEditMode() && budgetEditViewModel.getEntity().detailType != 2) {
                    z4 = false;
                }
                keyboardDialog.setSupportNegative(z4);
                keyboardDialog.setKbOnTextChangeListener(new a2.a(24, this));
                keyboardDialog.show();
                break;
            case 2:
                String[] stringArray = budgetEditActivity.getResources().getStringArray(com.cxincx.jz.R.array.budget_create_repeat);
                com.cxincx.jz.widget.dialog.d.l(budgetEditActivity.getActivity(), stringArray, new com.cxincx.jz.setting.auto.accessibility.f(i11, this, stringArray, z7));
                break;
            case 3:
                com.cxincx.jz.widget.dialog.d.d(budgetEditActivity, com.cxincx.jz.R.string.budget_create_start, budgetEditViewModel.getEntity().startDate, new a2.a(26, this));
                break;
            case 4:
                com.cxincx.jz.widget.dialog.d.d(budgetEditActivity, com.cxincx.jz.R.string.budget_create_end, budgetEditViewModel.getEntity().endDate, new a2.a(27, this));
                break;
            case 5:
                if (budgetEditViewModel.getEntity().detailType != 2) {
                    i10 = budgetEditViewModel.getEntity().detailType == 1 ? 2 : 1;
                }
                budgetEditActivity.startActivityForResult(SearchFilterSelectActivity.create(budgetEditActivity.getActivity(), budgetEditViewModel.getTypeIds(), com.cxincx.jz.R.string.detail_filter_type, new long[]{budgetEditViewModel.getEntity().bookId}, i10), 0);
                break;
            case 6:
                budgetEditActivity.startActivityForResult(SearchFilterSelectActivity.create(budgetEditActivity.getActivity(), budgetEditViewModel.getAccountIds(), com.cxincx.jz.R.string.detail_filter_account, new long[]{budgetEditViewModel.getEntity().bookId}, 0), 2);
                break;
            case 7:
                budgetEditActivity.startActivityForResult(SearchFilterSelectActivity.create(budgetEditActivity.getActivity(), budgetEditViewModel.getMemberIds(), com.cxincx.jz.R.string.detail_filter_member, new long[]{budgetEditViewModel.getEntity().bookId}, 0), 3);
                break;
            default:
                budgetEditActivity.startActivityForResult(SearchFilterSelectActivity.create(budgetEditActivity.getActivity(), budgetEditViewModel.getTagIds(), com.cxincx.jz.R.string.detail_filter_tag, new long[]{budgetEditViewModel.getEntity().bookId}, 0), 5);
                break;
        }
    }
}
