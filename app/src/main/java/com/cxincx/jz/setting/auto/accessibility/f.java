// Modified for the free edition: billing flows removed; bookkeeping and backup retained.
package com.cxincx.jz.setting.auto.accessibility;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.widget.EditText;
import com.cxincx.jz.core.db.m;
import com.cxincx.jz.account.vm.AccountEditViewModel;
import com.cxincx.jz.account.x;
import com.cxincx.jz.base.XXBaseActivity;
import com.cxincx.jz.base.XxActivity;
import com.cxincx.jz.chart.g;
import com.cxincx.jz.databinding.DetailCreateHandlingFeeLayoutBinding;
import com.cxincx.jz.detail.selector.AccountSelectDialog;
import com.cxincx.jz.entity.AccountEntity;
import com.cxincx.jz.entity.ConfigEntity;
import com.cxincx.jz.entity.CurrencyEntity;
import com.cxincx.jz.entity.CycleEntity;
import com.cxincx.jz.entity.ItemTypeEntity;
import com.cxincx.jz.entity.ShopEntity;
import com.cxincx.jz.entity.ShopGroupEntity;
import com.cxincx.jz.entity.SmsEntity;
import com.cxincx.jz.entity.TagEntity;
import com.cxincx.jz.entity.TagGroupEntity;
import com.cxincx.jz.main.MainActivity;
import com.cxincx.jz.main.budget.vm.BudgetEditViewModel;
import com.cxincx.jz.main.operation.OperationModel;
import com.cxincx.jz.setting.AutoNotifySettingActivity;
import com.cxincx.jz.setting.auto.AutoSettingActivity;
import com.cxincx.jz.setting.auto.AutoWidget;
import com.cxincx.jz.setting.auto.SmsActivity;
import com.cxincx.jz.setting.auto.q;
import com.cxincx.jz.setting.backup.BackupFragment;
import com.cxincx.jz.setting.backup.vm.BackupFragmentViewModel;
import com.cxincx.jz.setting.base.BaseManageActivity;
import com.cxincx.jz.setting.cycle.InstallmentCreateActivity;
import com.cxincx.jz.setting.export.k;
import com.cxincx.jz.setting.export.vm.ImportDetailViewModel;
import com.cxincx.jz.setting.shop.ShopEditActivity;
import com.cxincx.jz.setting.shop.ShopManageActivity;
import com.cxincx.jz.setting.shop.vm.ShopEditViewModel;
import com.cxincx.jz.setting.shop.vm.ShopManageViewModel;
import com.cxincx.jz.setting.tag.TagEditActivity;
import com.cxincx.jz.setting.tag.TagManageActivity;
import com.cxincx.jz.setting.tag.vm.TagEditViewModel;
import com.cxincx.jz.setting.tag.vm.TagManageViewModel;
import com.cxincx.jz.setting.type.TypeManageActivity;
import com.cxincx.jz.setting.type.vm.TypeManageViewModel;
import com.cxincx.jz.about.FreeEditionActivity;
import com.flask.colorpicker.ColorPickerView;
import com.google.android.material.textfield.TextInputEditText;
import com.hjq.permissions.Permission;
import com.hjq.permissions.XXPermissions;
import com.hjq.toast.Toaster;
import com.umeng.analytics.pro.bv;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.c0;
import kotlin.collections.z;

/* JADX INFO: loaded from: classes3.dex */
public final class f implements DialogInterface.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f258a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f259b;
    public final /* synthetic */ Object c;

    public /* synthetic */ f(int i10, Object obj, Object obj2) {
        this.f258a = i10;
        this.f259b = obj;
        this.c = obj2;
    }

    public /* synthetic */ f(int i10, Object obj, Object obj2, boolean z4) {
        this.f258a = i10;
        this.c = obj;
        this.f259b = obj2;
    }

    /* JADX DEBUG: Class process forced to load method for inline: com.cxincx.jz.account.AccountEditActivity.h(com.cxincx.jz.account.AccountEditActivity):com.cxincx.jz.databinding.AccountCreateActivityBinding */
    /* JADX DEBUG: Class process forced to load method for inline: com.cxincx.jz.setting.backup.BackupFragment.access$100(com.cxincx.jz.setting.backup.BackupFragment):com.cxincx.jz.base.XXBaseActivity */
    /* JADX DEBUG: Class process forced to load method for inline: com.cxincx.jz.setting.shop.ShopManageActivity.access$1700(com.cxincx.jz.setting.shop.ShopManageActivity):com.cxincx.jz.setting.base.BaseManageChildAdapter */
    /* JADX DEBUG: Class process forced to load method for inline: com.cxincx.jz.setting.tag.TagManageActivity.access$1700(com.cxincx.jz.setting.tag.TagManageActivity):com.cxincx.jz.setting.base.BaseManageChildAdapter */
    /* JADX DEBUG: Class process forced to load method for inline: com.cxincx.jz.setting.type.TypeManageActivity.access$1600(com.cxincx.jz.setting.type.TypeManageActivity):com.cxincx.jz.setting.base.BaseManageChildAdapter */
    /* JADX DEBUG: Multi-variable search result rejected for r0v28, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r0v38, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r5v105, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r5v78, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r5v92, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r6v28, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r6v32, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r6v43, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r6v50, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r6v62, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r6v72, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r6v78, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    public final void onClick(DialogInterface dialogInterface, int i10) {
        switch (this.f258a) {
            case 0:
                if (!o1.a.f7875i && AutoSettingActivity.canUse()) {
                    SmsActivity.parse((XxActivity) this.f259b, (SmsEntity) this.c, 1);
                } else {
                    o1.a.w((XxActivity) this.f259b, 0, new a8.c(3, this), null, true);
                }
                break;
            case 1:
                x xVar = (x) this.c;
                if (i10 == 0) {
                    xVar.f1237b.getEntity().shareId = 0L;
                } else {
                    AccountEntity accountEntity = (AccountEntity) ((List) this.f259b).get(i10 - 1);
                    if (accountEntity.currency != xVar.f1237b.getEntity().currency) {
                        Toaster.show(com.cxincx.jz.R.string.account_create_credit_limit_share_currency);
                    } else {
                        xVar.f1237b.getEntity().shareId = accountEntity.id;
                    }
                }
                xVar.c.mBinding.tvLimitShare.setText(xVar.f1237b.getShareAccountName());
                break;
            case 2:
                AccountEditViewModel.deleteAccount((AccountEntity) this.f259b);
                ((Activity) this.c).finish();
                break;
            case 3:
                z.i(((DetailCreateHandlingFeeLayoutBinding) this.f259b).edt, (Context) this.c);
                break;
            case 4:
                z.i((TextInputEditText) this.f259b, (Context) this.c);
                break;
            case 5:
                com.cxincx.jz.main.budget.d dVar = (com.cxincx.jz.main.budget.d) this.c;
                BudgetEditViewModel budgetEditViewModel = dVar.f1974b;
                budgetEditViewModel.getEntity().isRepeat = i10 < ((String[]) this.f259b).length - 1;
                if (budgetEditViewModel.getEntity().isRepeat) {
                    budgetEditViewModel.getEntity().type = i10;
                }
                dVar.c.updateRepeat();
                break;
            case 6:
                AutoNotifySettingActivity autoNotifySettingActivity = (AutoNotifySettingActivity) this.c;
                DialogInterface.OnClickListener onClickListener = (DialogInterface.OnClickListener) this.f259b;
                if (i10 == 0) {
                    com.cxincx.jz.widget.dialog.d.o(autoNotifySettingActivity.getActivity(), ConfigEntity.k(), true, onClickListener);
                } else if (i10 == 1) {
                    AccountSelectDialog.showDialog(autoNotifySettingActivity.getActivity(), 0, com.cxincx.jz.core.state.d.c(), new com.cxincx.jz.main.home.f(2, this));
                } else if (i10 != 2) {
                    onClickListener.onClick(null, -1);
                } else {
                    onClickListener.onClick(null, -2);
                }
                break;
            case 7:
                XXPermissions.startPermissionActivity((Activity) ((q) ((com.cxincx.jz.main.home.f) this.c).f2000b).f2059b.getActivity(), (List<String>) this.f259b);
                break;
            case 8:
                String[] strArr = (String[]) this.f259b;
                int length = strArr.length - 1;
                AutoWidget autoWidget = (AutoWidget) this.c;
                if (i10 < length) {
                    autoWidget.vm.f6127b.remark = strArr[i10];
                } else {
                    autoWidget.vm.f6127b.remark = "";
                }
                autoWidget.mBinding.tvRemark.setText(autoWidget.vm.f6127b.remark);
                autoWidget.updateTypeOnRemarkChanged(autoWidget.vm.f6127b.remark);
                break;
            case 9:
                Charset charset = StandardCharsets.UTF_8;
                String str = (String) this.f259b;
                int length2 = str.getBytes(charset).length;
                ArrayList arrayList = new ArrayList();
                if (length2 <= 256) {
                    arrayList.add(str);
                } else {
                    int length3 = str.length() / 2;
                    String s1 = str.substring(0, length3);
                    String s2 = str.substring(length3);
                    arrayList.add(s1.length() > 256 ? s1.substring(0, 256) : s1);
                    arrayList.add(s2.length() > 256 ? s2.substring(0, 256) : s2);
                }
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    d3.b.b("sms2", bv.aC + com.bumptech.glide.c.c((Context) this.c), (String) it.next());
                }
                Toaster.show(com.cxincx.jz.R.string.sms_fail_btn_complete);
                break;
            case 10:
                if (!com.cxincx.jz.core.util.d.x(2000)) {
                    com.cxincx.jz.setting.backup.e eVar = (com.cxincx.jz.setting.backup.e) this.c;
                    boolean zIsLocal = ((BackupFragmentViewModel) eVar.f2109a.getViewModel()).isLocal();
                    BackupFragment backupFragment = eVar.f2109a;
                    if (!zIsLocal) {
                        o1.a.w(backupFragment.getXxActivity(), 5, new g(18, this), null, true);
                    } else {
                        ((BackupFragmentViewModel) backupFragment.getViewModel()).getManager().f(backupFragment.getXxActivity(), (i4.a) this.f259b);
                        backupFragment.dismiss();
                    }
                } else {
                    Toaster.show(com.cxincx.jz.R.string.event_progressing);
                }
                break;
            case 11:
                ((v2.a) this.f259b).l(i10, (CurrencyEntity) ((List) this.c).get(i10));
                break;
            case 12:
                m.f((CycleEntity) this.f259b, ((boolean[]) this.c)[0]);
                break;
            case 13:
                InstallmentCreateActivity installmentCreateActivity = (InstallmentCreateActivity) this.c;
                if (i10 != 0) {
                    installmentCreateActivity.save();
                } else {
                    installmentCreateActivity.startPreview((CycleEntity) this.f259b);
                }
                break;
            case 14:
                com.cxincx.jz.book.d dVar2 = (com.cxincx.jz.book.d) this.c;
                ((ImportDetailViewModel) ((k) dVar2.f1250e).f2255b.getViewModel()).setErrorMode(true);
                k kVar = (k) dVar2.f1250e;
                if (kVar.f2255b.mBinding.ckbAll.isChecked()) {
                    kVar.f2255b.mBinding.ckbAll.setChecked(false);
                } else {
                    ((ImportDetailViewModel) kVar.f2255b.getViewModel()).selectNone();
                }
                ((ImportDetailViewModel) kVar.f2255b.getViewModel()).getLiveData().setValue(((s4.b) this.f259b).d);
                break;
            case 15:
                ShopGroupEntity shopGroupEntity = (ShopGroupEntity) ((List) this.f259b).get(i10);
                ShopEditActivity shopEditActivity = (ShopEditActivity) this.c;
                ((ShopEditViewModel) shopEditActivity.getViewModel()).getEntity().group.setTarget(shopGroupEntity);
                shopEditActivity.mBinding.tvType.setText(shopGroupEntity.name);
                break;
            case 16:
                ShopManageActivity shopManageActivity = (ShopManageActivity) this.c;
                ShopManageViewModel shopManageViewModel = (ShopManageViewModel) shopManageActivity.getViewModel();
                ShopEntity shopEntity = (ShopEntity) this.f259b;
                shopManageViewModel.deleteTag(shopEntity);
                ((BaseManageActivity) shopManageActivity).mAdapter.getData().remove(shopEntity);
                ((BaseManageActivity) shopManageActivity).mAdapter.notifyDataSetChanged();
                Toaster.show(com.cxincx.jz.R.string.delete_success);
                break;
            case 17:
                ((ShopManageViewModel) ((ShopManageActivity) this.c).getViewModel()).group(((ShopGroupEntity) ((List) this.f259b).get(i10)).id);
                break;
            case 18:
                TagGroupEntity tagGroupEntity = (TagGroupEntity) ((List) this.f259b).get(i10);
                TagEditActivity tagEditActivity = (TagEditActivity) this.c;
                ((TagEditViewModel) tagEditActivity.getViewModel()).getEntity().group.setTarget(tagGroupEntity);
                tagEditActivity.mBinding.tvType.setText(tagGroupEntity.name);
                break;
            case 19:
                TagManageActivity tagManageActivity = (TagManageActivity) this.c;
                TagManageViewModel tagManageViewModel = (TagManageViewModel) tagManageActivity.getViewModel();
                TagEntity tagEntity = (TagEntity) this.f259b;
                tagManageViewModel.deleteTag(tagEntity);
                ((BaseManageActivity) tagManageActivity).mAdapter.getData().remove(tagEntity);
                ((BaseManageActivity) tagManageActivity).mAdapter.notifyDataSetChanged();
                Toaster.show(com.cxincx.jz.R.string.delete_success);
                break;
            case 20:
                ((TagManageViewModel) ((TagManageActivity) this.c).getViewModel()).group(((TagGroupEntity) ((List) this.f259b).get(i10)).id);
                break;
            case 21:
                TypeManageActivity typeManageActivity = (TypeManageActivity) this.c;
                TypeManageViewModel typeManageViewModel = (TypeManageViewModel) typeManageActivity.getViewModel();
                ItemTypeEntity itemTypeEntity = (ItemTypeEntity) this.f259b;
                typeManageViewModel.deleteItemType(itemTypeEntity);
                ((BaseManageActivity) typeManageActivity).mAdapter.getData().remove(itemTypeEntity);
                ((BaseManageActivity) typeManageActivity).mAdapter.notifyDataSetChanged();
                Toaster.show(com.cxincx.jz.R.string.delete_success);
                break;
            case 22:
                z.i((TextInputEditText) this.f259b, (XXBaseActivity) this.c);
                break;
            case 23:
                z.i((EditText) this.f259b, (Context) this.c);
                break;
            case 24:
                com.cxincx.jz.setting.backup.backend.g gVar = (com.cxincx.jz.setting.backup.backend.g) this.c;
                gVar.getClass();
                XXBaseActivity xXBaseActivity = (XXBaseActivity) this.f259b;
                XXPermissions.with(xXBaseActivity).permission(Permission.MANAGE_EXTERNAL_STORAGE).request(new j7.d(18, gVar, xXBaseActivity));
                break;
            case 25:
                XXPermissions.with((XXBaseActivity) this.f259b).permission(Permission.ACCESS_FINE_LOCATION, Permission.ACCESS_COARSE_LOCATION).request(new l5.a(2, this));
                break;
            case 26:
                OperationModel operationModel = (OperationModel) this.c;
                int i11 = operationModel.action;
                String str2 = operationModel.data;
                MainActivity mainActivity = (MainActivity) this.f259b;
                if (i11 == 1) {
                    mainActivity.startActivity(new Intent(mainActivity, (Class<?>) FreeEditionActivity.class));
                } else if (i11 == 2) {
                    c0.j(mainActivity, str2);
                } else if (i11 == 3) {
                    String strC = d3.b.c("weibo");
                    try {
                        Intent intent = new Intent();
                        intent.setAction("android.intent.action.VIEW");
                        intent.addCategory("android.intent.category.DEFAULT");
                        intent.setData(Uri.parse("sinaweibo://userinfo?uid=" + strC));
                        mainActivity.startActivity(intent);
                    } catch (Exception unused) {
                        c0.j(mainActivity, "https://weibo.com/u/" + strC);
                    }
                }
                d3.b.b("click_operation", "value", operationModel.title);
                break;
            default:
                ColorPickerView colorPickerView = ((w5.b) this.c).c;
                int selectedColor = colorPickerView.getSelectedColor();
                colorPickerView.getAllColors();
                ((w5.a) this.f259b).b(selectedColor);
                break;
        }
    }
}
