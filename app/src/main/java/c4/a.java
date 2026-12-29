package c4;

import a8.c;
import android.app.TimePickerDialog;
import android.content.Intent;
import android.content.SharedPreferences;
import android.text.TextUtils;
import android.view.View;
import android.widget.PopupWindow;
import com.ledger.jz.account.AccountChartActivity;
import com.ledger.jz.account.AccountDetailCheckActivity;
import com.ledger.jz.account.AccountFragment;
import com.ledger.jz.account.t;
import com.ledger.jz.account.vm.AccountFragmentViewModel;
import com.ledger.jz.base.XXBaseActivity;
import com.ledger.jz.book.BookManageActivity;
import com.ledger.jz.book.f;
import com.ledger.jz.chart.ChartSummaryDialog;
import com.ledger.jz.chart.ChartTypePickerDialog;
import com.ledger.jz.chart.vm.ChartSummaryViewModel;
import com.ledger.jz.detail.DetailCreateStarter;
import com.ledger.jz.detail.selector.AccountSelectDialog;
import com.ledger.jz.detail.selector.BookSelectDialog;
import com.ledger.jz.detail.selector.TagSelectDialog;
import com.ledger.jz.detail.selector.base.SelectDialogWrapFragment;
import com.ledger.jz.detail.selector.e;
import com.ledger.jz.entity.AppConfigEntity;
import com.ledger.jz.entity.ChartSummaryEntity;
import com.ledger.jz.entity.DetailEntity;
import com.ledger.jz.entity.TagEntity;
import com.ledger.jz.main.home.HomeFragment;
import com.ledger.jz.main.home.HomeViewModel;
import com.ledger.jz.main.home.i;
import com.ledger.jz.setting.AboutActivity;
import com.ledger.jz.setting.HomeDataSettingActivity;
import com.ledger.jz.setting.auto.AutoSettingActivity;
import com.ledger.jz.setting.auto.AutoWidget;
import com.ledger.jz.setting.backup.WebDavSettingActivity;
import com.ledger.jz.setting.bx.BxConfirmActivity;
import com.ledger.jz.setting.bx.BxWaitFragment;
import com.ledger.jz.setting.bx.vm.BxWaitViewModel;
import com.ledger.jz.setting.cycle.CycleActivity;
import com.ledger.jz.setting.cycle.CycleEditActivity;
import com.ledger.jz.setting.cycle.CycleListActivity;
import com.ledger.jz.setting.cycle.InstallmentCreateActivity;
import com.ledger.jz.setting.cycle.InstallmentDetailActivity;
import com.ledger.jz.setting.cycle.vm.CycleEditViewModel;
import com.ledger.jz.setting.cycle.vm.CycleViewModel;
import com.ledger.jz.setting.cycle.vm.InstallmentCreateViewModel;
import com.ledger.jz.setting.cycle.vm.InstallmentDetailViewModel;
import com.ledger.jz.setting.export.ImportFragment;
import com.ledger.jz.setting.export.p;
import com.ledger.jz.setting.tag.vm.TagManageViewModel;
import com.ledger.jz.setting.type.BigTypeSelectActivity;
import com.ledger.jz.setting.type.TypeEditActivity;
import com.ledger.jz.setting.type.vm.TypeEditViewModel;
import com.ledger.jz.widget.datepicker.h;
import com.google.android.material.timepicker.MaterialTimePicker;
import com.hjq.toast.Toaster;
import java.util.Calendar;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import com.ledger.jz.core.util.d;
import com.ledger.jz.core.util.g;

/* JADX INFO: loaded from: classes3.dex */
public final class a implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f328a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f329b;
    public final /* synthetic */ Object c;

    public /* synthetic */ a(int i10, Object obj, Object obj2) {
        this.f328a = i10;
        this.c = obj;
        this.f329b = obj2;
    }

    public /* synthetic */ a(int i10, Object obj, Object obj2, boolean z4) {
        this.f328a = i10;
        this.f329b = obj;
        this.c = obj2;
    }

    public a(PopupWindow popupWindow, v2.a aVar, View view) {
        this.f328a = 20;
        this.f329b = popupWindow;
        this.c = aVar;
    }

    /* JADX DEBUG: Class process forced to load method for inline: com.ledger.jz.chart.ChartSummaryDialog.b(com.ledger.jz.chart.ChartSummaryDialog):com.ledger.jz.databinding.ChartSummaryDialogBinding */
    /* JADX DEBUG: Class process forced to load method for inline: com.ledger.jz.chart.ChartTypePickerDialog.d(com.ledger.jz.chart.ChartTypePickerDialog, int):void */
    /* JADX DEBUG: Class process forced to load method for inline: com.ledger.jz.main.home.HomeFragment.b(com.ledger.jz.main.home.HomeFragment):com.ledger.jz.databinding.MainHomeFragmentBinding */
    /* JADX DEBUG: Class process forced to load method for inline: com.ledger.jz.setting.backup.WebDavSettingActivity.h(com.ledger.jz.setting.backup.WebDavSettingActivity):com.ledger.jz.databinding.BackupWebLoginActivityBinding */
    /* JADX DEBUG: Multi-variable search result rejected for r0v53, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r2v17, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r9v33, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    public final void onClick(View view) {
        LinkedList linkedList;
        switch (this.f328a) {
            case 0:
                if (!d.x(300)) {
                    Toaster.show(com.ledger.jz.R.string.auto_draft_save_success);
                    g.a(new c(5, this));
                    ((AutoWidget) ((b) this.c).f333b).hide();
                    break;
                }
                break;
            case 1:
                o1.a.w((AccountChartActivity) this.c, 25, new com.ledger.jz.account.d(1, this), null, true);
                break;
            case 2:
                com.ledger.jz.widget.dialog.d.k(((AccountDetailCheckActivity) this.c).getActivity(), com.ledger.jz.R.array.account_reconciliation, new t(0, this));
                break;
            case 3:
                if (!com.ledger.jz.core.state.d.I && AppConfigEntity.a("click_cover_to_book", false)) {
                    AccountFragment accountFragment = (AccountFragment) this.c;
                    accountFragment.startActivity(BookManageActivity.create(accountFragment.getActivity(), false, false));
                } else {
                    AccountFragmentViewModel accountFragmentViewModel = (AccountFragmentViewModel) this.f329b;
                    accountFragmentViewModel.setHideAmount(!accountFragmentViewModel.isHideAmount());
                }
                break;
            case 4:
                ChartSummaryViewModel chartSummaryViewModel = (ChartSummaryViewModel) this.f329b;
                ChartSummaryEntity entity = chartSummaryViewModel.getEntity();
                ChartSummaryDialog chartSummaryDialog = (ChartSummaryDialog) this.c;
                entity.value = chartSummaryDialog.mBinding.edtValue.getText().toString().trim();
                chartSummaryViewModel.save();
                if (chartSummaryDialog.mListener != null) {
                    chartSummaryDialog.mListener.i(Boolean.TRUE);
                }
                chartSummaryDialog.dismiss();
                break;
            case 5:
                ChartTypePickerDialog chartTypePickerDialog = (ChartTypePickerDialog) this.c;
                chartTypePickerDialog.dismiss();
                chartTypePickerDialog.mCurrent = ((Integer) ((Map.Entry) this.f329b).getValue()).intValue();
                if (chartTypePickerDialog.mClickListener != null) {
                    chartTypePickerDialog.mClickListener.l(0, Integer.valueOf(chartTypePickerDialog.mCurrent));
                }
                break;
            case 6:
                AccountSelectDialog accountSelectDialog = (AccountSelectDialog) this.c;
                List list = (List) accountSelectDialog.mMultiAccounts.getValue();
                if (list != null) {
                    e eVar = (e) this.f329b;
                    if (list.contains(eVar)) {
                        list.remove(eVar);
                        accountSelectDialog.mMultiAccounts.setValue(list);
                        accountSelectDialog.updateMultiView();
                    }
                }
                break;
            case 7:
                ((TagManageViewModel) ((TagSelectDialog) this.c).getViewModel()).removeTag((TagEntity) this.f329b);
                break;
            case 8:
                HomeFragment homeFragment = (HomeFragment) this.c;
                if (homeFragment.mBinding.homeSettingTip.getRoot().getVisibility() == 0) {
                    homeFragment.mBinding.homeSettingTip.getRoot().setVisibility(8);
                    com.ledger.jz.core.state.d.A(Boolean.TRUE, "show_home_setting_tip");
                }
                if (!com.ledger.jz.core.state.d.I && AppConfigEntity.a("click_cover_to_book", false)) {
                    homeFragment.startActivity(BookManageActivity.create(homeFragment.getActivity(), false, false));
                } else {
                    i value = ((HomeViewModel) this.f329b).getMonthDataModel().getValue();
                    homeFragment.startActivity(value != null ? HomeDataSettingActivity.create(homeFragment.getActivity(), value.c, value.f2006b, value.f2005a) : HomeDataSettingActivity.create(homeFragment.getActivity(), 0.0d, 0.0d, 0.0d));
                }
                break;
            case 9:
                XXBaseActivity<?> activity = ((AboutActivity) this.c).getActivity();
                String str = (String) this.f329b;
                try {
                    Intent intent = new Intent("android.intent.action.SEND");
                    intent.setType("message/rfc822");
                    intent.putExtra("android.intent.extra.EMAIL", new String[]{str});
                    activity.startActivity(Intent.createChooser(intent, "请选择邮件客户端"));
                } catch (Exception unused) {
                    com.ledger.jz.account.vm.b.i(str);
                    return;
                }
                break;
            case 10:
                com.ledger.jz.widget.dialog.d.l(((AutoSettingActivity) this.c).getActivity(), (String[]) this.f329b, new f(27, this));
                break;
            case 11:
                WebDavSettingActivity webDavSettingActivity = (WebDavSettingActivity) this.c;
                String strK = androidx.appcompat.app.f.k(webDavSettingActivity.mBinding.tvUrl);
                String strK2 = androidx.appcompat.app.f.k(webDavSettingActivity.mBinding.tvUsername);
                String strK3 = androidx.appcompat.app.f.k(webDavSettingActivity.mBinding.tvPassword);
                if (TextUtils.isEmpty(strK)) {
                    Toaster.show(com.ledger.jz.R.string.backup_web_url_hint);
                } else if (TextUtils.isEmpty(strK2)) {
                    Toaster.show(com.ledger.jz.R.string.backup_web_username_hint);
                } else if (!TextUtils.isEmpty(strK3)) {
                    i4.d dVar = (i4.d) this.f329b;
                    SharedPreferences.Editor editorEdit = dVar.f6494a.edit();
                    editorEdit.putString("type", "webdav");
                    editorEdit.apply();
                    SharedPreferences.Editor editorEdit2 = dVar.f6494a.edit();
                    editorEdit2.putString("url", strK);
                    editorEdit2.apply();
                    dVar.j(strK2);
                    dVar.i(strK3);
                    webDavSettingActivity.verify();
                } else {
                    Toaster.show(webDavSettingActivity.mJGY ? com.ledger.jz.R.string.backup_web_password_hint_gjy : com.ledger.jz.R.string.backup_web_password_hint);
                }
                break;
            case 12:
                HashSet<DetailEntity> value2 = ((BxWaitViewModel) this.f329b).getSelectSet().getValue();
                if (!value2.isEmpty()) {
                    BxWaitFragment bxWaitFragment = (BxWaitFragment) this.c;
                    BxConfirmActivity.start(bxWaitFragment.getContext(), value2, ((BxWaitViewModel) bxWaitFragment.getViewModel()).getBxParams(), ((BxWaitViewModel) bxWaitFragment.getViewModel()).getBookId());
                }
                break;
            case 13:
                boolean zIsAccountMode = ((CycleViewModel) this.f329b).isAccountMode();
                CycleActivity cycleActivity = (CycleActivity) this.c;
                if (!zIsAccountMode) {
                    com.ledger.jz.widget.dialog.d.n(cycleActivity.getActivity(), cycleActivity.getString(com.ledger.jz.R.string.action_create), com.ledger.jz.R.array.cycle_create, new com.ledger.jz.setting.cycle.b(this, 1));
                } else {
                    com.ledger.jz.widget.dialog.d.n(cycleActivity.getActivity(), cycleActivity.getString(com.ledger.jz.R.string.action_create), com.ledger.jz.R.array.cycle_create2, new com.ledger.jz.setting.cycle.b(this, 0));
                }
                break;
            case 14:
                CycleEditActivity cycleEditActivity = (CycleEditActivity) this.c;
                cycleEditActivity.startActivityForResult(DetailCreateStarter.createForCycle(cycleEditActivity.getActivity(), ((CycleEditViewModel) this.f329b).getCycleDetailModel(), false, -1L), 0);
                break;
            case 15:
                InstallmentCreateActivity installmentCreateActivity = (InstallmentCreateActivity) this.c;
                XXBaseActivity<?> activity2 = installmentCreateActivity.getActivity();
                InstallmentCreateViewModel installmentCreateViewModel = (InstallmentCreateViewModel) this.f329b;
                installmentCreateActivity.startActivityForResult(DetailCreateStarter.createForCycle(activity2, installmentCreateViewModel.getCycleDetailModel(), true, installmentCreateViewModel.getAccountId()), 0);
                break;
            case 16:
                CycleListActivity.start(((InstallmentDetailActivity) this.c).getActivity(), ((InstallmentDetailViewModel) this.f329b).getCycleId());
                break;
            case 17:
                ImportFragment importFragment = (ImportFragment) this.c;
                ((SelectDialogWrapFragment) importFragment).mSelectDialog = BookSelectDialog.showDialog(importFragment.getActivity(), false, new p(0, this));
                break;
            case 18:
                TypeEditActivity typeEditActivity = (TypeEditActivity) this.c;
                typeEditActivity.startActivityForResult(BigTypeSelectActivity.create(typeEditActivity.getActivity(), ((TypeEditViewModel) this.f329b).getTypeEntity().detailType), 0);
                break;
            case 19:
                ((PopupWindow) this.c).dismiss();
                com.ledger.jz.account.vm.b.i((String) this.f329b);
                break;
            case 20:
                ((PopupWindow) this.f329b).dismiss();
                String strT = com.ledger.jz.account.vm.b.t();
                if (!TextUtils.isEmpty(strT)) {
                    String strI = d.i(strT);
                    if (com.ledger.jz.setting.auto.billparser.e.t(strI)) {
                        ((v2.a) this.c).l(0, strI);
                    }
                }
                Toaster.show(com.ledger.jz.R.string.detail_amount_paste_error);
                break;
            case 21:
                ((com.ledger.jz.widget.datepicker.g) this.c).f2464a.dismiss();
                Calendar calendar = Calendar.getInstance();
                int i10 = calendar.get(1);
                Calendar calendar2 = (Calendar) this.f329b;
                calendar2.set(1, i10);
                calendar2.set(2, calendar.get(2));
                da.e.b().e(new h(calendar2, false));
                break;
            case 22:
                MaterialTimePicker materialTimePicker = (MaterialTimePicker) this.c;
                ((TimePickerDialog.OnTimeSetListener) this.f329b).onTimeSet(null, materialTimePicker.getHour(), materialTimePicker.getMinute());
                break;
            default:
                long jCurrentTimeMillis = System.currentTimeMillis();
                while (true) {
                    linkedList = (LinkedList) this.f329b;
                    if (!linkedList.isEmpty() && jCurrentTimeMillis - ((Long) linkedList.peek()).longValue() > 3000) {
                        linkedList.poll();
                    } else {
                        break;
                    }
                }
                linkedList.offer(Long.valueOf(jCurrentTimeMillis));
                if (linkedList.size() >= 5) {
                    linkedList.clear();
                    ((com.ledger.jz.setting.b) this.c).f2098a.openLog();
                }
                break;
        }
    }
}
