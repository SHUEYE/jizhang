package com.ledger.jz.detail;

import android.content.DialogInterface;
import android.content.Intent;
import com.ledger.jz.base.XXBaseActivity;
import com.ledger.jz.detail.selector.MemberSelectDialog;
import com.ledger.jz.detail.selector.TagSelectDialog;
import com.ledger.jz.detail.selector.base.SelectDialogWrapActivity;
import com.ledger.jz.detail.vm.DetailBatchEditViewModel;
import com.ledger.jz.detail.vm.DetailRefundModel;
import com.ledger.jz.detail.vm.DetailSplitViewModel;
import com.ledger.jz.detail.widget.DetailRemarkDialog;
import com.hjq.permissions.Permission;
import com.hjq.permissions.XXPermissions;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes3.dex */
public final class f0 implements DialogInterface.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1357a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f1358b;

    public /* synthetic */ f0(int i10, Object obj) {
        this.f1357a = i10;
        this.f1358b = obj;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v15, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r0v17, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r0v2, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r0v4, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r11v14, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r11v18, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r11v43, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r11v6, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r2v1, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    public final void onClick(DialogInterface dialogInterface, int i10) {
        switch (this.f1357a) {
            case 0:
                h0 h0Var = (h0) this.f1358b;
                h0Var.f1370b.setSortByAmount(i10);
                h0Var.c.mHeaderBinding.tvSort.setText(h0Var.f1370b.getSortText());
                break;
            case 1:
                DetailBatchEditActivity detailBatchEditActivity = ((a) this.f1358b).f1291b;
                if (i10 != 2) {
                    ((DetailBatchEditViewModel) detailBatchEditActivity.getViewModel()).setReplaceTag(false);
                    ((DetailBatchEditViewModel) detailBatchEditActivity.getViewModel()).setAddTag(i10 == 0);
                    detailBatchEditActivity.updateTag();
                    ((SelectDialogWrapActivity) detailBatchEditActivity).mSelectDialog = TagSelectDialog.showDialog(detailBatchEditActivity.getActivity(), com.ledger.jz.core.state.d.c(), ((DetailBatchEditViewModel) detailBatchEditActivity.getViewModel()).getTagEntityList(), new i(4, this));
                } else {
                    ((DetailBatchEditViewModel) detailBatchEditActivity.getViewModel()).setReplaceTag(true);
                    detailBatchEditActivity.updateTag();
                }
                break;
            case 2:
                b bVar = (b) this.f1358b;
                bVar.f1308b.setBudget(i10 - 1);
                bVar.c.updateBudget();
                break;
            case 3:
                b bVar2 = (b) this.f1358b;
                bVar2.f1308b.setIncludeSpeeding(i10 - 1);
                bVar2.c.updateIncludeSpeeding();
                break;
            case 4:
                b bVar3 = (b) this.f1358b;
                bVar3.f1308b.setBx(i10 - 1);
                bVar3.c.updateBx();
                break;
            case 5:
                b bVar4 = (b) this.f1358b;
                bVar4.f1308b.setRefund(i10 - 1);
                bVar4.c.updateRefund();
                break;
            case 6:
                b bVar5 = (b) this.f1358b;
                DetailBatchEditActivity detailBatchEditActivity2 = bVar5.c;
                DetailBatchEditViewModel detailBatchEditViewModel = bVar5.f1308b;
                if (i10 == 0) {
                    detailBatchEditViewModel.setReplaceRemark(false);
                    detailBatchEditViewModel.setAddRemark(true);
                    com.ledger.jz.widget.dialog.d.j(detailBatchEditActivity2.getActivity(), com.ledger.jz.R.string.batch_remark_add_title, detailBatchEditViewModel.getAddRemarkStr(), com.ledger.jz.R.string.batch_remark_add_hint, 1000, new i(8, this));
                } else if (i10 == 1) {
                    detailBatchEditViewModel.setReplaceRemark(false);
                    detailBatchEditViewModel.setAddRemark(false);
                    detailBatchEditActivity2.updateRemark();
                    DetailRemarkDialog.show(detailBatchEditActivity2.getActivity(), detailBatchEditViewModel.getRemark(), detailBatchEditViewModel.getDetailType(), new c(0, this));
                } else if (i10 == 2) {
                    detailBatchEditViewModel.setReplaceRemark(true);
                    detailBatchEditViewModel.setAddRemark(false);
                    detailBatchEditActivity2.updateRemark();
                    detailBatchEditActivity2.mBinding.svContent.post(new v1(1, this));
                }
                break;
            case 7:
                DetailBatchEditActivity detailBatchEditActivity3 = ((a) this.f1358b).f1291b;
                if (i10 != 2) {
                    ((DetailBatchEditViewModel) detailBatchEditActivity3.getViewModel()).setReplaceMember(false);
                    ((DetailBatchEditViewModel) detailBatchEditActivity3.getViewModel()).setAddMember(i10 == 0);
                    detailBatchEditActivity3.updateMember();
                    ((SelectDialogWrapActivity) detailBatchEditActivity3).mSelectDialog = MemberSelectDialog.showDialog(detailBatchEditActivity3, com.ledger.jz.core.state.d.c(), ((DetailBatchEditViewModel) detailBatchEditActivity3.getViewModel()).getMemberEntityList(), new i(15, this));
                } else {
                    ((DetailBatchEditViewModel) detailBatchEditActivity3.getViewModel()).setReplaceMember(true);
                    detailBatchEditActivity3.updateMember();
                }
                break;
            case 8:
                w wVar = (w) this.f1358b;
                ArrayList arrayList = wVar.f1607a.getDetailPhotoAutoDeleter().f1600a;
                if (arrayList != null) {
                    arrayList.clear();
                    j7.c.a("DetailPhotoAutoDeleter removeAll");
                }
                com.ledger.jz.detail.vm.c value = wVar.f1607a.getCommonModelLiveData().getValue();
                value.f1577e = null;
                wVar.f1607a.getCommonModelLiveData().setValue(value);
                break;
            case 9:
                v vVar = (v) this.f1358b;
                vVar.f1534b.setBxState(1);
                vVar.c.updateBxText();
                break;
            case 10:
                DetailPhotoActivity detailPhotoActivity = (DetailPhotoActivity) this.f1358b;
                String str = (String) detailPhotoActivity.mList.get(detailPhotoActivity.mBinding.viewpager.getCurrentItem());
                if (i10 != 0) {
                    XXBaseActivity<?> activity = detailPhotoActivity.getActivity();
                    if (!XXPermissions.isGranted(activity, Permission.MANAGE_EXTERNAL_STORAGE)) {
                        com.ledger.jz.widget.dialog.d.g(activity, com.ledger.jz.R.string.permission_tip_title, com.ledger.jz.R.string.detail_photo_save_permission_tip, com.ledger.jz.R.string.tip_confirm, new com.ledger.jz.setting.export.a(activity, str, 1));
                    } else if (!str.startsWith("http")) {
                        com.ledger.jz.core.util.g.a(new com.ledger.jz.widget.n(str, activity));
                    } else {
                        com.ledger.jz.core.util.g.a(new com.ledger.jz.widget.n(activity, str));
                    }
                } else if (!str.startsWith("http")) {
                    kotlin.collections.c0.m(detailPhotoActivity.getActivity(), h1.a.r(str));
                } else {
                    new c5.a(1, this, str).f(new Void[0]);
                }
                break;
            case 11:
                Intent intent = new Intent();
                DetailRefundModel detailRefundModel = new DetailRefundModel();
                detailRefundModel.f1567b = 0.0d;
                detailRefundModel.f1571i = 0.0d;
                intent.putExtra("result", detailRefundModel);
                DetailRefundActivity detailRefundActivity = (DetailRefundActivity) this.f1358b;
                detailRefundActivity.setResult(-1, intent);
                detailRefundActivity.performBackPressed();
                break;
            default:
                DetailSplitActivity detailSplitActivity = (DetailSplitActivity) this.f1358b;
                if (((DetailSplitViewModel) detailSplitActivity.getViewModel()).save()) {
                    detailSplitActivity.finish();
                }
                break;
        }
    }
}
