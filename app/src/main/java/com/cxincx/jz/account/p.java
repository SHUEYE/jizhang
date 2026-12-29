package com.cxincx.jz.account;

import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import androidx.fragment.app.FragmentActivity;
import com.cxincx.base.activity.BaseApplication;
import com.cxincx.jz.base.XXBaseActivity;
import com.cxincx.jz.databinding.DialogQuickSyncBinding;
import com.cxincx.jz.detail.DetailCreateFragment;
import com.cxincx.jz.detail.DetailTemplateCreateActivity;
import com.cxincx.jz.detail.location.LocationEditActivity;
import com.cxincx.jz.detail.vm.DetailCreateFragmentViewModel;
import com.cxincx.jz.detail.vm.DetailTemplateViewModel;
import com.cxincx.jz.entity.AccountBookEntity;
import com.cxincx.jz.entity.AppConfigEntity;
import com.cxincx.jz.entity.DetailEntity;
import com.cxincx.jz.entity.LocationEntity;
import com.cxincx.jz.main.MainActivity;
import com.cxincx.jz.setting.AutoNotifySettingActivity;
import com.cxincx.jz.setting.backup.BackupActivity;
import com.cxincx.jz.setting.backup.manager.QuickSyncManager$Data;
import com.cxincx.jz.setting.backup.worker.BackupService;
import com.cxincx.jz.setting.cycle.CycleEditActivity;
import com.cxincx.jz.setting.cycle.vm.CycleViewModel;
import com.hjq.toast.Toaster;
import java.util.Calendar;
import java.util.Date;
import java.util.HashSet;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class p implements DialogInterface.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1179a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f1180b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ p(Object obj, Object obj2, Object obj3, int i10) {
        this.f1179a = i10;
        this.d = obj;
        this.f1180b = obj2;
        this.c = obj3;
    }

    public /* synthetic */ p(Object obj, Object obj2, Object obj3, int i10, boolean z4) {
        this.f1179a = i10;
        this.f1180b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    /* JADX DEBUG: Class process forced to load method for inline: com.cxincx.jz.setting.AutoNotifySettingActivity.h(com.cxincx.jz.setting.AutoNotifySettingActivity):com.cxincx.jz.databinding.SettingAutoNotifyActivityBinding */
    public final void onClick(DialogInterface dialogInterface, int i10) {
        int i11 = 3;
        int i12 = 4;
        int i13 = 0;
        int i14 = 2;
        int i15 = 1;
        switch (this.f1179a) {
            case 0:
                ((AccountDetailActivity) ((r) ((b) this.d).f1137b).f1186b).saveBalance((String) this.f1180b, ((boolean[]) this.c)[0]);
                break;
            case 1:
                com.cxincx.jz.detail.v vVar = (com.cxincx.jz.detail.v) this.d;
                LocationEntity locationEntity = (LocationEntity) this.f1180b;
                DetailCreateFragment detailCreateFragment = vVar.c;
                if (i10 == 0) {
                    FragmentActivity activity = detailCreateFragment.getActivity();
                    double d = locationEntity.latitude;
                    double d7 = locationEntity.longitude;
                    try {
                        Intent intent = new Intent("android.intent.action.VIEW");
                        intent.setData(Uri.parse("geo:" + d + "," + d7));
                        activity.startActivity(intent);
                    } catch (Exception unused) {
                        Toaster.show((CharSequence) "请先安装地图应用，如高德地图、百度地图等");
                        return;
                    }
                    break;
                } else {
                    String[] strArr = (String[]) this.c;
                    int length = strArr.length;
                    DetailCreateFragmentViewModel detailCreateFragmentViewModel = vVar.f1534b;
                    if (length != 4 || i10 != 1) {
                        if ((strArr.length == 3 && i10 == 1) || (strArr.length == 4 && i10 == 2)) {
                            LocationEditActivity.startForResult(detailCreateFragment, locationEntity.id, 10);
                            break;
                        } else if ((strArr.length == 3 && i10 == 2) || (strArr.length == 4 && i10 == 3)) {
                            com.cxincx.jz.detail.vm.c value = detailCreateFragmentViewModel.getCommonModelLiveData().getValue();
                            value.f1583l = null;
                            detailCreateFragmentViewModel.getCommonModelLiveData().setValue(value);
                            break;
                        }
                    } else {
                        com.cxincx.jz.core.state.d.d = !com.cxincx.jz.core.state.d.d;
                        com.cxincx.jz.core.util.g.a(new com.cxincx.jz.core.db.e(7));
                        detailCreateFragmentViewModel.getCommonModelLiveData().setValue(detailCreateFragmentViewModel.getCommonModelLiveData().getValue());
                        break;
                    }
                }
                break;
            case 2:
                com.cxincx.jz.detail.base.l lVar = (com.cxincx.jz.detail.base.l) this.d;
                lVar.c.migrate(lVar.f1330a, (HashSet) this.f1180b, (AccountBookEntity) this.c);
                break;
            case 3:
                if (i10 != 0) {
                    Calendar calendar = Calendar.getInstance();
                    calendar.setTime((Date) this.c);
                    com.cxincx.jz.widget.dialog.d.c((XXBaseActivity) this.d, calendar, new com.cxincx.jz.detail.widget.a(i15, this));
                } else {
                    ((com.cxincx.jz.detail.i) this.f1180b).i(null);
                }
                break;
            case 4:
                DetailEntity detailEntity = (DetailEntity) this.f1180b;
                if (i10 != 0) {
                    k0.a.G((Context) this.d, detailEntity.borrowDate, true, new a2.a(15, this));
                } else {
                    detailEntity.borrowDate = null;
                    ((com.cxincx.jz.main.home.f) this.c).i(null);
                }
                break;
            case 5:
                XXBaseActivity xXBaseActivity = (XXBaseActivity) this.f1180b;
                DetailEntity detailEntity2 = (DetailEntity) this.c;
                String str = ((String[]) this.d)[i10];
                if (xXBaseActivity.getString(com.cxincx.jz.R.string.detail_option_create_refund_speeding).equals(str)) {
                    com.cxincx.jz.account.vm.b.v(xXBaseActivity, xXBaseActivity.getString(com.cxincx.jz.R.string.detail_relink_refund), new com.cxincx.jz.detail.widget.q(detailEntity2, xXBaseActivity, i12));
                } else if (xXBaseActivity.getString(com.cxincx.jz.R.string.detail_option_create_pre_speeding).equals(str)) {
                    com.cxincx.jz.account.vm.b.v(xXBaseActivity, xXBaseActivity.getString(com.cxincx.jz.R.string.detail_relink_pre, "应付结算", "应付款"), new com.cxincx.jz.detail.widget.q(detailEntity2, xXBaseActivity, 5));
                } else if (xXBaseActivity.getString(com.cxincx.jz.R.string.detail_option_create_refund_income).equals(str)) {
                    com.cxincx.jz.account.vm.b.v(xXBaseActivity, xXBaseActivity.getString(com.cxincx.jz.R.string.detail_relink_refund), new com.cxincx.jz.detail.widget.q(detailEntity2, xXBaseActivity, 6));
                } else if (xXBaseActivity.getString(com.cxincx.jz.R.string.detail_option_create_bx).equals(str)) {
                    com.cxincx.jz.account.vm.b.v(xXBaseActivity, xXBaseActivity.getString(com.cxincx.jz.R.string.detail_relink_bx), new com.cxincx.jz.detail.widget.q(detailEntity2, xXBaseActivity, i13));
                } else if (xXBaseActivity.getString(com.cxincx.jz.R.string.detail_option_create_pre_income).equals(str)) {
                    com.cxincx.jz.account.vm.b.v(xXBaseActivity, xXBaseActivity.getString(com.cxincx.jz.R.string.detail_relink_pre, "应收结算", "应收款"), new com.cxincx.jz.detail.widget.q(detailEntity2, xXBaseActivity, i15));
                } else if (!xXBaseActivity.getString(com.cxincx.jz.R.string.detail_option_create_cycle).equals(str)) {
                    if (!xXBaseActivity.getString(com.cxincx.jz.R.string.detail_option_create_template).equals(str)) {
                        if (xXBaseActivity.getString(com.cxincx.jz.R.string.detail_option_enter_cycle).equals(str)) {
                            xXBaseActivity.startActivity(CycleEditActivity.create(xXBaseActivity, detailEntity2.cycleId));
                        }
                    } else if (!o1.a.f7875i && DetailTemplateViewModel.getAllCount() < s5.a.q(2, -2)) {
                        DetailTemplateCreateActivity.start(xXBaseActivity, detailEntity2);
                    } else {
                        o1.a.w(xXBaseActivity, 24, new com.cxincx.jz.detail.widget.q(xXBaseActivity, detailEntity2, i11), null, true);
                    }
                } else if (!CycleViewModel.isNeedVip()) {
                    xXBaseActivity.startActivity(CycleEditActivity.create(xXBaseActivity, detailEntity2));
                } else {
                    o1.a.w(xXBaseActivity, 8, new com.cxincx.jz.detail.widget.q(xXBaseActivity, detailEntity2, i14), null, true);
                }
                break;
            case 6:
                AutoNotifySettingActivity autoNotifySettingActivity = ((com.cxincx.jz.setting.s) this.d).f2331b;
                autoNotifySettingActivity.mBinding.layoutBook.setText(((String[]) this.f1180b)[i10]);
                if (i10 == 0) {
                    com.cxincx.jz.core.state.d.f9455k = -1L;
                    AppConfigEntity.d(-1L, "auto_notify_book");
                } else {
                    long j3 = ((AccountBookEntity) ((List) this.c).get(i10 - 1)).id;
                    com.cxincx.jz.core.state.d.f9455k = j3;
                    AppConfigEntity.d(Long.valueOf(j3), "auto_notify_book");
                }
                autoNotifySettingActivity.sendBroadcast(new Intent((com.cxincx.jz.BuildConfig.APPLICATION_ID + ".auto.action.UPDATE")));
                break;
            case 7:
                ((com.cxincx.jz.setting.auto.o) this.d).f2052b.mBinding.tvBookName.setText(((String[]) this.f1180b)[i10]);
                if (i10 == 0) {
                    com.cxincx.jz.core.state.d.f9450h = 0L;
                    AppConfigEntity.d(0L, "auto_book");
                } else if (i10 != 1) {
                    long j4 = ((AccountBookEntity) ((List) this.c).get(i10 - 2)).id;
                    com.cxincx.jz.core.state.d.f9450h = j4;
                    AppConfigEntity.d(Long.valueOf(j4), "auto_book");
                } else {
                    com.cxincx.jz.core.state.d.f9450h = -1L;
                    AppConfigEntity.d(-1L, "auto_book");
                }
                break;
            default:
                boolean zIsChecked = ((DialogQuickSyncBinding) this.f1180b).rbImport.isChecked();
                XXBaseActivity xXBaseActivity2 = (XXBaseActivity) this.c;
                if (zIsChecked) {
                    QuickSyncManager$Data quickSyncManager$Data = (QuickSyncManager$Data) this.d;
                    if (h4.b.M(xXBaseActivity2, quickSyncManager$Data.name)) {
                        o1.a.v(Long.valueOf(quickSyncManager$Data.time));
                        com.cxincx.jz.setting.backup.backend.c.k(BaseApplication.f1092a.getSharedPreferences("jz_webdav", 0).getString("type", "webdav")).f(xXBaseActivity2, new i4.a(quickSyncManager$Data));
                    }
                } else {
                    o1.a.v(Long.valueOf(System.currentTimeMillis()));
                    BackupService.c(xXBaseActivity2, false, false, true);
                }
                if (xXBaseActivity2 instanceof MainActivity) {
                    ((MainActivity) xXBaseActivity2).mQuickSyncDialog = null;
                } else if (xXBaseActivity2 instanceof BackupActivity) {
                    ((BackupActivity) xXBaseActivity2).mBinding.switchQuickSync.setChecked(true);
                }
                break;
        }
    }
}
