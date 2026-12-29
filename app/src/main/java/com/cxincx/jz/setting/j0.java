package com.cxincx.jz.setting;

import android.view.View;
import com.cxincx.jz.base.XXBaseActivity;
import com.hjq.toast.Toaster;

/* JADX INFO: loaded from: classes3.dex */
public final class j0 implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2291a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ HelpActivity f2292b;

    public /* synthetic */ j0(HelpActivity helpActivity, int i10) {
        this.f2291a = i10;
        this.f2292b = helpActivity;
    }
    public final void onClick(View view) {
        switch (this.f2291a) {
            case 0:
                Toaster.showLong(com.cxincx.jz.R.string.setting_feedback_wx_info);
                HelpActivity helpActivity = this.f2292b;
                XXBaseActivity<?> activity = helpActivity.getActivity();
                try {
                    activity.startActivity(activity.getPackageManager().getLaunchIntentForPackage("com.tencent.mm"));
                } catch (Exception e2) {
                    e2.printStackTrace();
                }
                helpActivity.mFeedbackDialog.dismiss();
                break;
            default:
                HelpActivity helpActivity2 = this.f2292b;
                com.cxincx.jz.utils.a.e(helpActivity2.getActivity());
                helpActivity2.mFeedbackDialog.dismiss();
                break;
        }
    }
}
