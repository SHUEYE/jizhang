// Modified for the free edition: billing flows removed; bookkeeping and backup retained.
package com.cxincx.jz.detail;

import android.view.View;
import com.cxincx.jz.base.XXBaseActivity;
import com.cxincx.jz.detail.vm.DetailCreateActivityViewModel;
import com.cxincx.jz.entity.TemplateEntity;
import com.cxincx.jz.about.FreeEditionInfo;
import com.hjq.toast.Toaster;

/* JADX INFO: loaded from: classes3.dex */
public final class w1 implements com.yanzhenjie.recyclerview.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ DetailTemplateFragment f1611a;

    public w1(DetailTemplateFragment detailTemplateFragment) {
        this.f1611a = detailTemplateFragment;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v2, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    public final void e(int i10, View view) {
        TemplateEntity item = this.f1611a.mAdapter.getItem(i10);
        if (item.needVip) {
            FreeEditionInfo.showDialog((XXBaseActivity) this.f1611a.getActivity(), 24);
            return;
        }
        int i11 = item.detailType;
        if (i11 == 0) {
            if (item.bx == 1 && !o1.a.f7875i && !s5.a.b()) {
                FreeEditionInfo.showDialog((XXBaseActivity) this.f1611a.getActivity(), 2);
                Toaster.show(com.cxincx.jz.R.string.template_bx_no_vip);
                return;
            } else if (item.isPre && !o1.a.f7875i && com.cxincx.jz.core.state.d.s().pc >= s5.a.k()) {
                FreeEditionInfo.showDialog((XXBaseActivity) this.f1611a.getActivity(), 31);
                Toaster.show(com.cxincx.jz.R.string.template_pre_speeding_no_vip);
                return;
            }
        } else if (i11 == 1 && item.isPre && !o1.a.f7875i && com.cxincx.jz.core.state.d.s().pc >= s5.a.k()) {
            FreeEditionInfo.showDialog((XXBaseActivity) this.f1611a.getActivity(), 22);
            Toaster.show(com.cxincx.jz.R.string.template_pre_no_vip);
            return;
        }
        this.f1611a.dismissAllowingStateLoss();
        if (this.f1611a.mCallback != null) {
            d3.b.a("template");
            p pVar = (p) this.f1611a.mCallback;
            DetailCreateActivity detailCreateActivity = pVar.f1406b;
            detailCreateActivity.mBinding.viewpager.setCurrentItem(item.detailType, true ^ item.isAuto);
            ((DetailCreateActivityViewModel) detailCreateActivity.getViewModel()).useTemplate(item);
            if (item.isAuto) {
                detailCreateActivity.mBinding.viewpager.post(new v1(3, pVar));
            }
        }
    }
}
