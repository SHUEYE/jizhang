package com.cxincx.jz.detail;

import android.app.ActivityOptions;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.cxincx.jz.base.XXBaseActivity;
import com.cxincx.jz.detail.selector.AccountSelectDialog;
import com.cxincx.jz.detail.selector.MemberSelectDialog;
import com.cxincx.jz.detail.selector.ShopSelectDialog;
import com.cxincx.jz.detail.selector.base.SelectDialogWrapFragment;
import com.cxincx.jz.detail.vm.DetailCreateFragmentViewModel;
import com.cxincx.jz.entity.CycleEntity;
import com.cxincx.jz.entity.DetailEntity;
import com.cxincx.jz.entity.LocationEntity;
import com.cxincx.jz.setting.cycle.InstallmentDetailActivity;
import com.hjq.toast.Toaster;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes3.dex */
public final class v implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1533a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ DetailCreateFragmentViewModel f1534b;
    public final /* synthetic */ DetailCreateFragment c;

    public /* synthetic */ v(DetailCreateFragment detailCreateFragment, DetailCreateFragmentViewModel detailCreateFragmentViewModel, int i10) {
        this.f1533a = i10;
        this.c = detailCreateFragment;
        this.f1534b = detailCreateFragmentViewModel;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r10v56, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    public final void onClick(View view) {
        String[] stringArray;
        switch (this.f1533a) {
            case 0:
                DetailCreateFragment detailCreateFragment = this.c;
                XXBaseActivity xXBaseActivity = (XXBaseActivity) detailCreateFragment.getActivity();
                DetailCreateFragmentViewModel detailCreateFragmentViewModel = this.f1534b;
                ((SelectDialogWrapFragment) detailCreateFragment).mSelectDialog = MemberSelectDialog.showDialog(xXBaseActivity, detailCreateFragmentViewModel.getMemberAmountItem(), detailCreateFragmentViewModel.getCommonModelLiveData().getValue().a() - detailCreateFragmentViewModel.getRefund(), detailCreateFragmentViewModel.getBookId(), new i(18, this));
                break;
            case 1:
                DetailCreateFragment detailCreateFragment2 = this.c;
                ((SelectDialogWrapFragment) detailCreateFragment2).mSelectDialog = ShopSelectDialog.showDialog(detailCreateFragment2.getActivity(), this.f1534b.getBookId(), new i(20, this));
                break;
            case 2:
                DetailCreateFragment detailCreateFragment3 = this.c;
                if (detailCreateFragment3.getActivity() != null) {
                    DetailCreateFragmentViewModel detailCreateFragmentViewModel2 = this.f1534b;
                    ArrayList arrayList = detailCreateFragmentViewModel2.getCommonModelLiveData().getValue().f1577e;
                    if (!k0.a.B(arrayList)) {
                        detailCreateFragment3.startActivityForResult(DetailPhotoActivity.create(detailCreateFragment3.getActivity(), arrayList, detailCreateFragmentViewModel2.getDetailPhotoAutoDeleter()), 8, ActivityOptions.makeScaleUpAnimation(detailCreateFragment3.mBinding.imgCamera, 0, 0, detailCreateFragment3.mBinding.imgCamera.getWidth(), detailCreateFragment3.mBinding.imgCamera.getHeight()).toBundle());
                    } else {
                        XXBaseActivity xxActivity = detailCreateFragment3.getXxActivity();
                        if (!o1.a.f7875i && s5.a.c()) {
                            com.cxincx.jz.widget.dialog.d.k(xxActivity, com.cxincx.jz.R.array.detail_photo_select_items, new com.cxincx.jz.widget.l(xxActivity, 0));
                        } else {
                            o1.a.w(xxActivity, 13, new com.cxincx.jz.widget.m(xxActivity, 2), null, false);
                        }
                    }
                    break;
                }
                break;
            case 3:
                DetailCreateFragmentViewModel detailCreateFragmentViewModel3 = this.f1534b;
                if (!detailCreateFragmentViewModel3.isPre()) {
                    boolean zIsEditMode = detailCreateFragmentViewModel3.isEditMode();
                    DetailCreateFragment detailCreateFragment4 = this.c;
                    if (!zIsEditMode) {
                        ((DetailCreateActivity) detailCreateFragment4.getActivity()).executeSave(false, true, false);
                    } else {
                        DetailEntity editEntity = detailCreateFragmentViewModel3.getEditEntity();
                        if (editEntity.from != 3 || editEntity.installment <= 0) {
                            ((DetailCreateActivity) detailCreateFragment4.getActivity()).executeSave(false, true, false);
                        } else if (com.cxincx.jz.core.db.h.n(CycleEntity.class).d(editEntity.cycleId) != null) {
                            InstallmentDetailActivity.start(detailCreateFragment4.getActivity(), editEntity.cycleId);
                        } else {
                            detailCreateFragment4.mBinding.chips2.f1624n.setText(detailCreateFragment4.getString(com.cxincx.jz.R.string.cycle_installment_none));
                            editEntity.installment = 0;
                            ((DetailCreateActivity) detailCreateFragment4.getActivity()).executeSave(false, true, false);
                        }
                    }
                } else {
                    Toaster.show(com.cxincx.jz.R.string.detail_pre_not_support_installment);
                }
                break;
            case 4:
                LocationEntity locationEntity = this.f1534b.getCommonModelLiveData().getValue().f1583l;
                if (locationEntity != null) {
                    boolean zIsEmpty = TextUtils.isEmpty(locationEntity.address);
                    DetailCreateFragment detailCreateFragment5 = this.c;
                    if (zIsEmpty || TextUtils.isEmpty(locationEntity.addressDetail) || TextUtils.equals(locationEntity.address, locationEntity.addressDetail)) {
                        stringArray = detailCreateFragment5.getResources().getStringArray(com.cxincx.jz.R.array.detail_location2);
                    } else {
                        stringArray = detailCreateFragment5.getResources().getStringArray(com.cxincx.jz.R.array.detail_location);
                        if (com.cxincx.jz.core.state.d.d) {
                            stringArray[1] = detailCreateFragment5.getString(com.cxincx.jz.R.string.detail_location_item);
                        }
                    }
                    com.cxincx.jz.widget.dialog.d.l(detailCreateFragment5.getActivity(), stringArray, new com.cxincx.jz.account.p(this, locationEntity, stringArray, 1));
                } else {
                    Toaster.show(com.cxincx.jz.R.string.error_context_null);
                }
                break;
            case 5:
                if (this.f1534b.getBxState() == 2) {
                    com.cxincx.jz.widget.dialog.d.g(this.c.getActivity(), com.cxincx.jz.R.string.bx_finish_tip_title, com.cxincx.jz.R.string.bx_finish_tip_msg, com.cxincx.jz.R.string.bx_finish_tip_btn, new f0(9, this));
                } else if (this.f1534b.getBxState() != 0) {
                    this.f1534b.setBxState(0);
                    this.c.updateBxText();
                } else if (!o1.a.f7875i && s5.a.b()) {
                    this.f1534b.setBxState(1);
                    this.c.updateBxText();
                } else {
                    o1.a.w((XXBaseActivity) this.c.getActivity(), 2, new v1(6, this), null, false);
                }
                break;
            case 6:
                Context context = this.c.getContext();
                DetailCreateFragmentViewModel detailCreateFragmentViewModel4 = this.f1534b;
                com.bumptech.glide.c.l(context, detailCreateFragmentViewModel4.isNotIncludeSpeedingIncome(), detailCreateFragmentViewModel4.isNotIncludeBudget(), new i(21, this));
                break;
            case 7:
                DetailCreateFragmentViewModel detailCreateFragmentViewModel5 = this.f1534b;
                boolean z4 = (detailCreateFragmentViewModel5.isCycleMode() || detailCreateFragmentViewModel5.isInstallmentMode()) ? false : true;
                DetailCreateFragment detailCreateFragment6 = this.c;
                ((SelectDialogWrapFragment) detailCreateFragment6).mSelectDialog = AccountSelectDialog.showDialog(detailCreateFragment6.getActivity(), detailCreateFragmentViewModel5.getAccountShowType(true), detailCreateFragmentViewModel5.getBookId(), z4 ? new com.cxincx.jz.detail.selector.f(detailCreateFragmentViewModel5.getMultiAccountModels(), detailCreateFragmentViewModel5.getCommonModelLiveData().getValue().a()) : null, new i(23, this));
                break;
            case 8:
                DetailCreateFragmentViewModel detailCreateFragmentViewModel6 = this.f1534b;
                boolean z7 = (detailCreateFragmentViewModel6.isCycleMode() || detailCreateFragmentViewModel6.isInstallmentMode()) ? false : true;
                DetailCreateFragment detailCreateFragment7 = this.c;
                ((SelectDialogWrapFragment) detailCreateFragment7).mSelectDialog = AccountSelectDialog.showDialog(detailCreateFragment7.getActivity(), detailCreateFragmentViewModel6.getAccountShowType(true), detailCreateFragmentViewModel6.getBookId(), z7 ? new com.cxincx.jz.detail.selector.f(detailCreateFragmentViewModel6.getMultiAccountModels(), detailCreateFragmentViewModel6.getCommonModelLiveData().getValue().a()) : null, new i(25, this));
                break;
            case 9:
                DetailCreateFragment detailCreateFragment8 = this.c;
                FragmentActivity activity = detailCreateFragment8.getActivity();
                DetailCreateFragmentViewModel detailCreateFragmentViewModel7 = this.f1534b;
                ((SelectDialogWrapFragment) detailCreateFragment8).mSelectDialog = AccountSelectDialog.showDialog(activity, detailCreateFragmentViewModel7.getAccountShowType(false), detailCreateFragmentViewModel7.getBookId(), new i(26, this));
                break;
            default:
                if (this.f1534b.getMultiAccountModels().getValue() != null) {
                    Toaster.show(com.cxincx.jz.R.string.detail_multi_account_transfer);
                } else {
                    ((DetailCreateFragmentViewModel) this.c.getViewModel()).swapAccount();
                }
                break;
        }
    }
}
