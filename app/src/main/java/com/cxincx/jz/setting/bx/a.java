package com.cxincx.jz.setting.bx;

/* JADX INFO: loaded from: classes3.dex */
public final class a implements l5.d, l5.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ BxConfirmActivity f2130a;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [com.cxincx.jz.setting.bx.BxConfirmActivity.initView(com.cxincx.jz.setting.bx.vm.BxConfirmViewModel):void] */
    public /* synthetic */ a(BxConfirmActivity bxConfirmActivity) {
        this.f2130a = bxConfirmActivity;
    }
    public void a(boolean z4, boolean z7) {
        BxConfirmActivity bxConfirmActivity = this.f2130a;
        bxConfirmActivity.save(com.cxincx.jz.core.util.d.B(bxConfirmActivity.mBinding.tvBxAmount.getText().toString()), bxConfirmActivity.mBinding.ckbFinish.isChecked());
    }
    public void c(String str) {
        BxConfirmActivity bxConfirmActivity = this.f2130a;
        bxConfirmActivity.mBinding.tvBxAmount.setText(str);
        bxConfirmActivity.updateFinishCkb(com.cxincx.jz.core.util.d.B(str));
    }
}
