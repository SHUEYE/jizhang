// Modified for source publication: local configuration and missing-configuration handling.
package com.cxincx.jz.setting;

import android.R;
import android.view.View;
import android.view.animation.AnimationUtils;
import com.cxincx.jz.widget.CommonWebViewActivity;

/* JADX INFO: loaded from: classes3.dex */
public final class a implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2007a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ AboutActivity f2008b;

    public /* synthetic */ a(AboutActivity aboutActivity, int i10) {
        this.f2007a = i10;
        this.f2008b = aboutActivity;
    }
    public final void onClick(View view) {
        switch (this.f2007a) {
            case 0:
                AboutActivity aboutActivity = this.f2008b;
                CommonWebViewActivity.start(aboutActivity.getActivity(), aboutActivity.mBinding.tvAgreement.getText().toString(), (com.cxincx.jz.BuildConfig.LEGACY_SERVICE_BASE_URL + "/agreement/index.html"));
                break;
            case 1:
                AboutActivity aboutActivity2 = this.f2008b;
                CommonWebViewActivity.start(aboutActivity2.getActivity(), aboutActivity2.mBinding.tvPrivacy.getText().toString(), (com.cxincx.jz.BuildConfig.LEGACY_SERVICE_BASE_URL + "/privacy/index.html"));
                break;
            case 2:
                AboutActivity aboutActivity3 = this.f2008b;
                CommonWebViewActivity.start(aboutActivity3.getActivity(), aboutActivity3.mBinding.tvUserAgreement.getText().toString(), (com.cxincx.jz.BuildConfig.LEGACY_SERVICE_BASE_URL + "/user/index.html"));
                break;
            case 3:
                com.cxincx.jz.core.state.d.A(Boolean.FALSE, "write_log");
                kotlin.reflect.w.F(false, true);
                this.f2008b.mBinding.layoutLog.setVisibility(8);
                break;
            case 4:
                kotlin.collections.c0.j(this.f2008b.getActivity(), "https://beian.miit.gov.cn/");
                break;
            case 5:
                CommonWebViewActivity.start(this.f2008b.getActivity(), "更新日志", (com.cxincx.jz.BuildConfig.LEGACY_SERVICE_BASE_URL + "/change-log/"));
                break;
            case 6:
                com.cxincx.jz.core.state.d.B(new com.cxincx.jz.main.home.f(1, this));
                break;
            case 7:
                com.cxincx.jz.utils.a.e(this.f2008b.getActivity());
                break;
            default:
                AboutActivity aboutActivity4 = this.f2008b;
                if (aboutActivity4.mBinding.imgWx.getVisibility() == 0) {
                    aboutActivity4.mBinding.imgWx.setVisibility(8);
                } else {
                    aboutActivity4.mBinding.imgWx.setVisibility(0);
                    aboutActivity4.mBinding.imgWx.startAnimation(AnimationUtils.loadAnimation(aboutActivity4.getActivity(), R.anim.fade_in));
                    com.cxincx.jz.account.vm.b.i(aboutActivity4.getString(com.cxincx.jz.R.string.app_name));
                }
                break;
        }
    }
}
