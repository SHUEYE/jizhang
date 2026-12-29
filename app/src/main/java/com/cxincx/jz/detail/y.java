package com.cxincx.jz.detail;

import com.cxincx.jz.detail.vm.DetailCreateFragmentViewModel;
import com.cxincx.jz.entity.ItemTypeEntity;

/* JADX INFO: loaded from: classes3.dex */
public final class y implements com.cxincx.jz.detail.selector.base.b, com.cxincx.jz.detail.widget.p, com.cxincx.jz.detail.widget.k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1679a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ DetailCreateFragment f1680b;

    public /* synthetic */ y(DetailCreateFragment detailCreateFragment, int i10) {
        this.f1679a = i10;
        this.f1680b = detailCreateFragment;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v1, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r5v1, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r5v3, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    public void a(double d, boolean z4) {
        DetailCreateFragment detailCreateFragment = this.f1680b;
        if (d == 0.0d) {
            ((DetailCreateFragmentViewModel) detailCreateFragment.getViewModel()).setHandlingFee(0.0d);
            detailCreateFragment.mBinding.chips.f1618r.setText(detailCreateFragment.getString(com.cxincx.jz.R.string.detail_create_handling_fee));
        } else {
            ((DetailCreateFragmentViewModel) detailCreateFragment.getViewModel()).setHandlingFee(d);
            ((DetailCreateFragmentViewModel) detailCreateFragment.getViewModel()).setOutIncludeHandlingFee(z4);
            detailCreateFragment.updateHandlingFeeText();
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r1v2, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    public void b(double d) {
        switch (this.f1679a) {
            case 1:
                DetailCreateFragment detailCreateFragment = this.f1680b;
                ((DetailCreateFragmentViewModel) detailCreateFragment.getViewModel()).setPreferential(d);
                detailCreateFragment.updatePreferentialText();
                break;
            default:
                DetailCreateFragment detailCreateFragment2 = this.f1680b;
                ((DetailCreateFragmentViewModel) detailCreateFragment2.getViewModel()).setInterest(d);
                detailCreateFragment2.updateInterestText();
                break;
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r4v0, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    public void j(long j3, Object obj) {
        ItemTypeEntity itemTypeEntity = (ItemTypeEntity) obj;
        if (j3 <= 0) {
            return;
        }
        DetailCreateFragment detailCreateFragment = this.f1680b;
        ((DetailCreateFragmentViewModel) detailCreateFragment.getViewModel()).setSelectTypeFromUser(true);
        detailCreateFragment.mItemTypeAdapter.c.setValue(itemTypeEntity);
    }
}
