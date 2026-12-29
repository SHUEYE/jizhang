package com.ledger.jz.book;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import com.ledger.jz.account.AccountChartActivity;
import com.ledger.jz.base.XXBaseActivity;
import com.ledger.jz.chart.ChartListActivity;
import com.ledger.jz.chart.ChartSummaryDialog;
import com.ledger.jz.chart.ChartTypePickerDialog;
import com.ledger.jz.chart.vm.ChartListViewModel;
import com.ledger.jz.detail.selector.AccountSelectDialog;
import com.ledger.jz.detail.selector.BookSelectDialog;
import com.ledger.jz.detail.selector.ShopSelectDialog;
import com.ledger.jz.detail.selector.base.BaseManageEntitySelectDialog;
import com.ledger.jz.detail.selector.base.BaseSelectDialog;
import com.ledger.jz.detail.selector.base.SelectDialogWrapActivity;
import com.ledger.jz.detail.setting.DetailCommonRemarkManageActivity;
import com.ledger.jz.detail.setting.DetailRemarkSettingActivity;
import com.ledger.jz.entity.CommonRemarkEntity;
import com.ledger.jz.main.MainActivity;
import com.ledger.jz.main.budget.BudgetActivity;
import com.ledger.jz.main.budget.BudgetTransferActivity;
import com.ledger.jz.main.entry.QuickEntryActivity;
import com.ledger.jz.setting.AutoNotifySettingActivity;
import com.ledger.jz.setting.HelpActivity;
import com.ledger.jz.setting.SettingNotifyActivity;
import com.ledger.jz.setting.auto.AutoDraftActivity;
import com.ledger.jz.setting.auto.SmsFilterActivity;
import com.ledger.jz.setting.auto.vm.AutoDraftViewModel;
import com.ledger.jz.setting.backup.BackupDialog;
import com.ledger.jz.setting.base.BaseEditActivity;
import com.ledger.jz.setting.base.BaseEditViewModel;
import com.ledger.jz.setting.bx.BxActivity;
import com.ledger.jz.setting.bx.BxConfirmActivity;
import com.ledger.jz.setting.currency.CurrencyEditActivity;
import com.ledger.jz.setting.export.ExportFragment;
import com.ledger.jz.setting.lock.LockActivity;
import com.ledger.jz.setting.member.MemberEditActivity;
import com.ledger.jz.setting.member.MemberIconActivity;
import com.ledger.jz.setting.member.vm.MemberEditViewModel;
import com.ledger.jz.setting.shop.ShopManageActivity;
import com.ledger.jz.setting.tag.TagManageActivity;
import com.ledger.jz.setting.type.TypeEditActivity;
import com.ledger.jz.widget.keyboard.KeyboardDialog;

/* JADX INFO: loaded from: classes3.dex */
public final class a implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1244a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f1245b;

    public /* synthetic */ a(int i10, Object obj) {
        this.f1244a = i10;
        this.f1245b = obj;
    }

    /* JADX DEBUG: Class process forced to load method for inline: com.ledger.jz.detail.selector.ShopSelectDialog.access$500(com.ledger.jz.detail.selector.ShopSelectDialog):com.ledger.jz.detail.selector.base.b */
    /* JADX DEBUG: Class process forced to load method for inline: com.ledger.jz.detail.setting.DetailCommonRemarkManageActivity.k(com.ledger.jz.detail.setting.DetailCommonRemarkManageActivity):void */
    /* JADX DEBUG: Class process forced to load method for inline: com.ledger.jz.main.entry.QuickEntryActivity.j(com.ledger.jz.main.entry.QuickEntryActivity):boolean */
    /* JADX DEBUG: Class process forced to load method for inline: com.ledger.jz.setting.auto.SmsFilterActivity.h(com.ledger.jz.setting.auto.SmsFilterActivity):void */
    /* JADX DEBUG: Class process forced to load method for inline: com.ledger.jz.setting.bx.BxConfirmActivity.access$002(com.ledger.jz.setting.bx.BxConfirmActivity, com.ledger.jz.detail.selector.base.BaseSelectDialog):com.ledger.jz.detail.selector.base.BaseSelectDialog */
    /* JADX DEBUG: Class process forced to load method for inline: com.ledger.jz.setting.export.ExportFragment.b(com.ledger.jz.setting.export.ExportFragment):void */
    /* JADX DEBUG: Class process forced to load method for inline: com.ledger.jz.setting.member.MemberEditActivity.i(com.ledger.jz.setting.member.MemberEditActivity):androidx.activity.result.ActivityResultLauncher */
    /* JADX DEBUG: Multi-variable search result rejected for r0v40, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r0v5, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r0v7, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r1v20, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r5v43, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    public final void onClick(View view) {
        switch (this.f1244a) {
            case 0:
                o1.a.w((BookCoverActivity) this.f1245b, 19, new a8.c(27, this), null, true);
                break;
            case 1:
                BookCoverActivity.start(((BookEditActivity) this.f1245b).getActivity(), 0);
                break;
            case 2:
                HelpActivity.start(((BookTemplateActivity) this.f1245b).getActivity(), "file:///android_asset/support/common/book.html");
                break;
            case 3:
                ChartListActivity chartListActivity = (ChartListActivity) this.f1245b;
                ((ChartListViewModel) chartListActivity.getViewModel()).toggleAssetsPie();
                chartListActivity.updatePieChart(((ChartListViewModel) chartListActivity.getViewModel()).getLiveData().getValue());
                break;
            case 4:
                ((ChartSummaryDialog) this.f1245b).dismiss();
                break;
            case 5:
                ChartTypePickerDialog chartTypePickerDialog = (ChartTypePickerDialog) this.f1245b;
                chartTypePickerDialog.dismiss();
                chartTypePickerDialog.getContext().startActivity(new Intent(chartTypePickerDialog.getContext(), (Class<?>) AccountChartActivity.class));
                break;
            case 6:
                ((AccountSelectDialog) this.f1245b).showChildItemEditActivity();
                break;
            case 7:
                BookSelectDialog bookSelectDialog = (BookSelectDialog) this.f1245b;
                ((BaseManageEntitySelectDialog) bookSelectDialog).mListener.j(-1L, null);
                bookSelectDialog.dismiss();
                break;
            case 8:
                ShopSelectDialog shopSelectDialog = (ShopSelectDialog) this.f1245b;
                ((BaseManageEntitySelectDialog) shopSelectDialog).mListener.j(0L, null);
                shopSelectDialog.dismiss();
                break;
            case 9:
                ((BaseSelectDialog) this.f1245b).dismiss();
                break;
            case 10:
                long jC = com.ledger.jz.core.db.h.n(CommonRemarkEntity.class).c(0L);
                long jQ = s5.a.q(3, -3);
                DetailCommonRemarkManageActivity detailCommonRemarkManageActivity = (DetailCommonRemarkManageActivity) this.f1245b;
                if (jC >= jQ) {
                    o1.a.w(detailCommonRemarkManageActivity, 51, new com.ledger.jz.chart.g(1, this), null, true);
                } else {
                    detailCommonRemarkManageActivity.addRemark();
                }
                break;
            case 11:
                DetailRemarkSettingActivity detailRemarkSettingActivity = (DetailRemarkSettingActivity) this.f1245b;
                detailRemarkSettingActivity.startActivity(new Intent(detailRemarkSettingActivity.getActivity(), (Class<?>) DetailCommonRemarkManageActivity.class));
                break;
            case 12:
                LockActivity.start(((MainActivity) this.f1245b).getActivity(), false);
                break;
            case 13:
                BudgetActivity budgetActivity = (BudgetActivity) this.f1245b;
                com.ledger.jz.widget.dialog.d.n(budgetActivity.getActivity(), budgetActivity.getString(com.ledger.jz.R.string.action_create), com.ledger.jz.R.array.budget_create, new f(3, this));
                break;
            case 14:
                BudgetTransferActivity budgetTransferActivity = (BudgetTransferActivity) this.f1245b;
                KeyboardDialog keyboardDialog = new KeyboardDialog(budgetTransferActivity.getActivity());
                keyboardDialog.setInitValue(budgetTransferActivity.mBinding.tvAmount.getText().toString());
                keyboardDialog.setSupportNegative(false);
                keyboardDialog.setKbOnTextChangeListener(new a2.a(29, this));
                keyboardDialog.show();
                break;
            case 15:
                QuickEntryActivity quickEntryActivity = (QuickEntryActivity) this.f1245b;
                if (!quickEntryActivity.mEditMode) {
                    quickEntryActivity.mEditMode = true;
                    quickEntryActivity.mBinding.btnEdit.setText(com.ledger.jz.R.string.action_edit_close);
                    quickEntryActivity.updateOnEditModeChanged();
                } else {
                    quickEntryActivity.mEditMode = false;
                    quickEntryActivity.mBinding.btnEdit.setText(com.ledger.jz.R.string.action_edit);
                    quickEntryActivity.updateOnEditModeChanged();
                }
                break;
            case 16:
                SettingNotifyActivity settingNotifyActivity = (SettingNotifyActivity) this.f1245b;
                settingNotifyActivity.startActivity(new Intent(settingNotifyActivity.getActivity(), (Class<?>) AutoNotifySettingActivity.class));
                break;
            case 17:
                ((AutoDraftViewModel) ((AutoDraftActivity) this.f1245b).getViewModel()).readAll();
                break;
            case 18:
                ((SmsFilterActivity) this.f1245b).save();
                break;
            case 19:
                ((BackupDialog) this.f1245b).dismissAllowingStateLoss();
                break;
            case 20:
                BaseEditActivity baseEditActivity = (BaseEditActivity) this.f1245b;
                baseEditActivity.onClickSave((BaseEditViewModel) baseEditActivity.getViewModel());
                break;
            case 21:
                BookSelectDialog.showDialog((Context) ((BxActivity) this.f1245b).getActivity(), false, false, (com.ledger.jz.detail.selector.base.b) new com.ledger.jz.main.home.f(17, this));
                break;
            case 22:
                BxConfirmActivity bxConfirmActivity = (BxConfirmActivity) this.f1245b;
                ((SelectDialogWrapActivity) bxConfirmActivity).mSelectDialog = AccountSelectDialog.showDialog(bxConfirmActivity.getActivity(), false, new com.ledger.jz.main.home.f(18, this));
                break;
            case 23:
                ((CurrencyEditActivity) this.f1245b).showDeleteDialog();
                break;
            case 24:
                long jQ2 = com.ledger.jz.core.db.h.q();
                long jQ3 = s5.a.q(50, -50);
                ExportFragment exportFragment = (ExportFragment) this.f1245b;
                if (jQ2 >= jQ3) {
                    o1.a.w((XXBaseActivity) exportFragment.getActivity(), 4, new com.ledger.jz.chart.g(26, this), null, true);
                } else {
                    exportFragment.onClickExport();
                }
                break;
            case 25:
                MemberEditActivity memberEditActivity = (MemberEditActivity) this.f1245b;
                Intent intent = new Intent(memberEditActivity.getActivity(), (Class<?>) MemberIconActivity.class);
                intent.putExtra("init", ((MemberEditViewModel) memberEditActivity.getViewModel()).getEntity().icon);
                memberEditActivity.mImageLauncher.launch(intent);
                break;
            case 26:
                o1.a.w((MemberIconActivity) this.f1245b, 36, new com.ledger.jz.chart.g(27, this), null, true);
                break;
            case 27:
                ((ShopManageActivity) this.f1245b).showBatchGroupDialog();
                break;
            case 28:
                ((TagManageActivity) this.f1245b).showBatchGroupDialog();
                break;
            default:
                h1.a.w(((TypeEditActivity) this.f1245b).getActivity(), false);
                break;
        }
    }
}
