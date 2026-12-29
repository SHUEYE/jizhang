package com.ledger.jz.book;

import android.content.DialogInterface;
import android.text.TextUtils;
import com.ledger.jz.book.vm.BookEditViewModel;
import com.ledger.jz.detail.DetailBatchEditActivity;
import com.ledger.jz.detail.DetailLinkActivity;
import com.ledger.jz.detail.d0;
import com.ledger.jz.detail.location.LocationEditActivity;
import com.ledger.jz.detail.location.vm.LocationEditViewModel;
import com.ledger.jz.detail.v1;
import com.ledger.jz.detail.vm.DetailBatchEditViewModel;
import com.ledger.jz.entity.AccountBookEntity;
import com.ledger.jz.entity.ConfigEntity;
import com.ledger.jz.entity.DetailEntity;
import com.ledger.jz.setting.auto.s;
import com.ledger.jz.setting.export.ExportFragment;
import com.ledger.jz.setting.export.ImportDetailActivity;
import com.ledger.jz.setting.export.vm.ExportViewModel;
import com.ledger.jz.setting.export.vm.ImportDetailViewModel;
import com.ledger.jz.setting.type.TypeManageActivity;
import com.ledger.jz.setting.type.vm.TypeManageViewModel;
import com.ledger.jz.widget.appwidget.AppWidget;
import com.google.android.material.dialog.MaterialAlertDialogBuilder;
import com.hjq.toast.Toaster;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import kotlin.collections.z;

/* JADX INFO: loaded from: classes3.dex */
public final class d extends com.ledger.jz.core.db.a {
    public final /* synthetic */ int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f1250e;

    public /* synthetic */ d(int i10, Object obj) {
        this.d = i10;
        this.f1250e = obj;
    }

    /* JADX DEBUG: Class process forced to load method for inline: com.ledger.jz.detail.location.LocationEditActivity.h(com.ledger.jz.detail.location.LocationEditActivity):com.ledger.jz.databinding.LocationEditActivityBinding */
    /* JADX DEBUG: Multi-variable search result rejected for r0v9, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r3v1, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r7v15, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r7v20, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r7v29, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r7v3, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r7v34, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r7v64, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    public final Object d(Object[] objArr) {
        String str;
        String str2;
        int i10;
        Object obj = this.f1250e;
        switch (this.d) {
            case 0:
                AccountBookEntity editEntity = ((BookEditViewModel) ((e) obj).f1252b.getViewModel()).getEditEntity();
                boolean[] zArr = {false};
                boolean[] zArr2 = {false};
                com.ledger.jz.core.db.h.I(new com.ledger.jz.core.db.j(editEntity, zArr, zArr2));
                da.e.b().e(new e3.b());
                if (zArr2[0]) {
                    da.e.b().e(new k3.g());
                }
                if (zArr[0]) {
                    da.e.b().e(new k3.g(2));
                    AppWidget.b();
                }
                return null;
            case 1:
                ((BookEditViewModel) ((e) ((f) obj).f1254b).f1252b.getViewModel()).deleteDetail();
                return null;
            case 2:
                return Boolean.valueOf(((DetailBatchEditViewModel) ((DetailBatchEditActivity) ((v1) obj).f1538b).getViewModel()).save());
            case 3:
                com.ledger.jz.core.db.h.I(new v1(9, this));
                return null;
            case 4:
                com.ledger.jz.core.db.h.I(new v1(10, this));
                return null;
            case 5:
                return ((ExportViewModel) ((ExportFragment) obj).getViewModel()).export();
            case 6:
                ImportDetailActivity importDetailActivity = ((com.ledger.jz.setting.export.k) obj).f2255b;
                if (!((ImportDetailViewModel) importDetailActivity.getViewModel()).isErrorMode() && ((i10 = s4.a.d) == 2 || i10 == 1)) {
                    ConfigEntity configEntityS = com.ledger.jz.core.state.d.s();
                    int i11 = configEntityS.ic + 1;
                    configEntityS.ic = i11;
                    if (i11 <= s5.a.o()) {
                        com.ledger.jz.core.db.h.n(ConfigEntity.class).j(configEntityS);
                    }
                }
                LinkedHashSet<DetailEntity> value = ((ImportDetailViewModel) importDetailActivity.getViewModel()).getSelectSet().getValue();
                s4.b bVar = new s4.b();
                bVar.f8969b = 0;
                bVar.f8968a = 0;
                bVar.c = new HashSet();
                bVar.d = new ArrayList();
                if (value != null) {
                    com.ledger.jz.core.db.h.I(new o1.c(8, value, bVar, false));
                    int i12 = s4.a.d;
                    int i13 = bVar.f8968a;
                    if (i12 == 1) {
                        str = "wx";
                    } else {
                        str = i12 == 2 ? "ali" : "custom";
                    }
                    d3.b.b("import", "value", str);
                    if (i13 >= 0 && i13 < 1000) {
                        str2 = "0_1000";
                    } else if (i13 >= 1000 && i13 < 3000) {
                        str2 = "1000_3000";
                    } else if (i13 >= 3000 && i13 < 5000) {
                        str2 = "3000_5000";
                    } else if (i13 >= 5000 && i13 < 10000) {
                        str2 = "5000_10000";
                    } else if (i13 >= 10000 && i13 < 20000) {
                        str2 = "10000_20000";
                    } else if (i13 >= 20000 && i13 < 30000) {
                        str2 = "20000_30000";
                    } else if (i13 < 30000 || i13 >= 50000) {
                        str2 = (i13 < 50000 || i13 >= 100000) ? "100000_max" : "50000_100000";
                    } else {
                        str2 = "30000_50000";
                    }
                    d3.b.b("import_count", "value", str2);
                    if (bVar.f8968a > 0) {
                        da.e.b().e(new k3.g());
                        AppWidget.b();
                    }
                }
                return bVar;
            case 7:
                ((TypeManageViewModel) ((TypeManageActivity) ((s) obj).f2063b).getViewModel()).resetType();
                return null;
            default:
                LocationEditActivity locationEditActivity = (LocationEditActivity) ((com.ledger.jz.setting.type.g) obj).f2376b;
                ((LocationEditViewModel) locationEditActivity.getViewModel()).save(androidx.appcompat.app.f.k(locationEditActivity.mBinding.edtName), androidx.appcompat.app.f.k(locationEditActivity.mBinding.edtName2), locationEditActivity.mBinding.ckbBatch.isChecked());
                return null;
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r11v32, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r1v5, resolved type: java.lang.Object[] */
    /* JADX WARN: Multi-variable type inference failed */
    public final void m(Object obj) {
        String string;
        int i10 = 0;
        int i11 = 1;
        Object obj2 = this.f1250e;
        switch (this.d) {
            case 0:
                e eVar = (e) obj2;
                eVar.f1252b.dismissLoadingDialog();
                eVar.f1252b.finish();
                break;
            case 1:
                ((e) ((f) obj2).f1254b).f1252b.dismissLoadingDialog();
                Toaster.show(com.ledger.jz.R.string.book_clear_detail_success);
                break;
            case 2:
                v1 v1Var = (v1) obj2;
                ((DetailBatchEditActivity) v1Var.f1538b).dismissLoadingDialog();
                if (((Boolean) obj).booleanValue()) {
                    ((DetailBatchEditActivity) v1Var.f1538b).finish();
                }
                break;
            case 3:
                DetailLinkActivity detailLinkActivity = ((d0) obj2).c;
                detailLinkActivity.dismissLoadingDialog();
                da.e.b().e(new k3.g(5));
                Toaster.show(com.ledger.jz.R.string.detail_link_off_success);
                detailLinkActivity.finish();
                break;
            case 4:
                DetailLinkActivity detailLinkActivity2 = ((d0) obj2).c;
                detailLinkActivity2.dismissLoadingDialog();
                da.e.b().e(new k3.g(5));
                AppWidget.b();
                Toaster.show(com.ledger.jz.R.string.detail_link_copy_success);
                detailLinkActivity2.finish();
                break;
            case 5:
                String str = (String) obj;
                ExportFragment exportFragment = (ExportFragment) obj2;
                exportFragment.getXxActivity().dismissLoadingDialog();
                if (!TextUtils.isEmpty(str)) {
                    d3.b.b("export", "is_success", "true");
                    ExportFragment.showExportSuccessDialog(exportFragment.getXxActivity(), str);
                } else {
                    Toaster.show(com.ledger.jz.R.string.setting_export_failure);
                    d3.b.b("export", "is_success", "false");
                }
                break;
            case 6:
                s4.b bVar = (s4.b) obj;
                ImportDetailActivity importDetailActivity = ((com.ledger.jz.setting.export.k) obj2).f2255b;
                importDetailActivity.dismissLoadingDialog();
                MaterialAlertDialogBuilder materialAlertDialogBuilder = new MaterialAlertDialogBuilder(importDetailActivity.getActivity());
                materialAlertDialogBuilder.setTitle(com.ledger.jz.R.string.import_finish_title);
                if (bVar.f8969b == 0) {
                    string = importDetailActivity.getString(com.ledger.jz.R.string.import_finish_msg1, Integer.valueOf(bVar.f8968a));
                    materialAlertDialogBuilder.setPositiveButton(com.ledger.jz.R.string.tip_confirm, (DialogInterface.OnClickListener) new com.ledger.jz.setting.export.l(this, i10));
                } else {
                    int i12 = com.ledger.jz.R.string.import_finish_msg2;
                    Integer numValueOf = Integer.valueOf(bVar.f8968a);
                    Integer numValueOf2 = Integer.valueOf(bVar.f8969b);
                    StringBuilder sb = new StringBuilder();
                    Iterator it = bVar.c.iterator();
                    while (it.hasNext()) {
                        sb.append((String) it.next());
                        sb.append("\n");
                    }
                    String string2 = importDetailActivity.getString(i12, numValueOf, numValueOf2, sb.toString());
                    materialAlertDialogBuilder.setPositiveButton(com.ledger.jz.R.string.import_finish_btn, (DialogInterface.OnClickListener) new com.ledger.jz.setting.auto.accessibility.f(14, this, bVar, false));
                    materialAlertDialogBuilder.setNegativeButton(com.ledger.jz.R.string.import_exit, (DialogInterface.OnClickListener) new com.ledger.jz.setting.export.l(this, i11));
                    string = string2;
                }
                materialAlertDialogBuilder.setMessage((CharSequence) string);
                materialAlertDialogBuilder.setCancelable(true);
                materialAlertDialogBuilder.show();
                break;
            case 7:
                s sVar = (s) obj2;
                ((TypeManageActivity) sVar.f2063b).dismissLoadingDialog();
                ((TypeManageViewModel) ((TypeManageActivity) sVar.f2063b).getViewModel()).loadData();
                break;
            default:
                com.ledger.jz.setting.type.g gVar = (com.ledger.jz.setting.type.g) obj2;
                ((LocationEditActivity) gVar.f2376b).dismissLoadingDialog();
                LocationEditActivity locationEditActivity = (LocationEditActivity) gVar.f2376b;
                z.h(locationEditActivity);
                locationEditActivity.setResult(-1);
                locationEditActivity.finish();
                break;
        }
    }
}
