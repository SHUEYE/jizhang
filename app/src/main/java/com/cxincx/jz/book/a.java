package com.cxincx.jz.book;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import com.cxincx.jz.account.AccountChartActivity;
import com.cxincx.jz.base.XXBaseActivity;
import com.cxincx.jz.chart.ChartListActivity;
import com.cxincx.jz.chart.ChartSummaryDialog;
import com.cxincx.jz.chart.ChartTypePickerDialog;
import com.cxincx.jz.chart.vm.ChartListViewModel;
import com.cxincx.jz.detail.selector.AccountSelectDialog;
import com.cxincx.jz.detail.selector.BookSelectDialog;
import com.cxincx.jz.detail.selector.ShopSelectDialog;
import com.cxincx.jz.detail.selector.base.BaseManageEntitySelectDialog;
import com.cxincx.jz.detail.selector.base.BaseSelectDialog;
import com.cxincx.jz.detail.selector.base.SelectDialogWrapActivity;
import com.cxincx.jz.detail.setting.DetailCommonRemarkManageActivity;
import com.cxincx.jz.detail.setting.DetailRemarkSettingActivity;
import com.cxincx.jz.entity.CommonRemarkEntity;
import com.cxincx.jz.main.MainActivity;
import com.cxincx.jz.main.budget.BudgetActivity;
import com.cxincx.jz.main.budget.BudgetTransferActivity;
import com.cxincx.jz.main.entry.QuickEntryActivity;
import com.cxincx.jz.setting.AutoNotifySettingActivity;
import com.cxincx.jz.setting.HelpActivity;
import com.cxincx.jz.setting.SettingNotifyActivity;
import com.cxincx.jz.setting.auto.AutoDraftActivity;
import com.cxincx.jz.setting.auto.SmsFilterActivity;
import com.cxincx.jz.setting.auto.vm.AutoDraftViewModel;
import com.cxincx.jz.setting.backup.BackupDialog;
import com.cxincx.jz.setting.base.BaseEditActivity;
import com.cxincx.jz.setting.base.BaseEditViewModel;
import com.cxincx.jz.setting.bx.BxActivity;
import com.cxincx.jz.setting.bx.BxConfirmActivity;
import com.cxincx.jz.setting.currency.CurrencyEditActivity;
import com.cxincx.jz.setting.export.ExportFragment;
import com.cxincx.jz.setting.lock.LockActivity;
import com.cxincx.jz.setting.member.MemberEditActivity;
import com.cxincx.jz.setting.member.MemberIconActivity;
import com.cxincx.jz.setting.member.vm.MemberEditViewModel;
import com.cxincx.jz.setting.shop.ShopManageActivity;
import com.cxincx.jz.setting.tag.TagManageActivity;
import com.cxincx.jz.setting.type.TypeEditActivity;
import com.cxincx.jz.widget.keyboard.KeyboardDialog;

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

    /* JADX DEBUG: Class process forced to load method for inline: com.cxincx.jz.detail.selector.ShopSelectDialog.access$500(com.cxincx.jz.detail.selector.ShopSelectDialog):com.cxincx.jz.detail.selector.base.b */
    /* JADX DEBUG: Class process forced to load method for inline: com.cxincx.jz.detail.setting.DetailCommonRemarkManageActivity.k(com.cxincx.jz.detail.setting.DetailCommonRemarkManageActivity):void */
    /* JADX DEBUG: Class process forced to load method for inline: com.cxincx.jz.main.entry.QuickEntryActivity.j(com.cxincx.jz.main.entry.QuickEntryActivity):boolean */
    /* JADX DEBUG: Class process forced to load method for inline: com.cxincx.jz.setting.auto.SmsFilterActivity.h(com.cxincx.jz.setting.auto.SmsFilterActivity):void */
    /* JADX DEBUG: Class process forced to load method for inline: com.cxincx.jz.setting.bx.BxConfirmActivity.access$002(com.cxincx.jz.setting.bx.BxConfirmActivity, com.cxincx.jz.detail.selector.base.BaseSelectDialog):com.cxincx.jz.detail.selector.base.BaseSelectDialog */
    /* JADX DEBUG: Class process forced to load method for inline: com.cxincx.jz.setting.export.ExportFragment.b(com.cxincx.jz.setting.export.ExportFragment):void */
    /* JADX DEBUG: Class process forced to load method for inline: com.cxincx.jz.setting.member.MemberEditActivity.i(com.cxincx.jz.setting.member.MemberEditActivity):androidx.activity.result.ActivityResultLauncher */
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
                long jC = com.cxincx.jz.core.db.h.n(CommonRemarkEntity.class).c(0L);
                long jQ = s5.a.q(3, -3);
                DetailCommonRemarkManageActivity detailCommonRemarkManageActivity = (DetailCommonRemarkManageActivity) this.f1245b;
                if (jC >= jQ) {
                    o1.a.w(detailCommonRemarkManageActivity, 51, new com.cxincx.jz.chart.g(1, this), null, true);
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
                com.cxincx.jz.widget.dialog.d.n(budgetActivity.getActivity(), budgetActivity.getString(com.cxincx.jz.R.string.action_create), com.cxincx.jz.R.array.budget_create, new f(3, this));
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
                    quickEntryActivity.mBinding.btnEdit.setText(com.cxincx.jz.R.string.action_edit_close);
                    quickEntryActivity.updateOnEditModeChanged();
                } else {
                    quickEntryActivity.mEditMode = false;
                    quickEntryActivity.mBinding.btnEdit.setText(com.cxincx.jz.R.string.action_edit);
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
                BookSelectDialog.showDialog((Context) ((BxActivity) this.f1245b).getActivity(), false, false, (com.cxincx.jz.detail.selector.base.b) new com.cxincx.jz.main.home.f(17, this));
                break;
            case 22:
                BxConfirmActivity bxConfirmActivity = (BxConfirmActivity) this.f1245b;
                ((SelectDialogWrapActivity) bxConfirmActivity).mSelectDialog = AccountSelectDialog.showDialog(bxConfirmActivity.getActivity(), false, new com.cxincx.jz.main.home.f(18, this));
                break;
            case 23:
                ((CurrencyEditActivity) this.f1245b).showDeleteDialog();
                break;
            case 24:
                long jQ2 = com.cxincx.jz.core.db.h.q();
                long jQ3 = s5.a.q(50, -50);
                ExportFragment exportFragment = (ExportFragment) this.f1245b;
                if (jQ2 >= jQ3) {
                    o1.a.w((XXBaseActivity) exportFragment.getActivity(), 4, new com.cxincx.jz.chart.g(26, this), null, true);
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
                o1.a.w((MemberIconActivity) this.f1245b, 36, new com.cxincx.jz.chart.g(27, this), null, true);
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
