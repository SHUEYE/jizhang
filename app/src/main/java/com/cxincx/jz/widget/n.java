package com.cxincx.jz.widget;

import com.cxincx.jz.base.XXBaseActivity;
import com.hjq.toast.Toaster;
import java.io.File;

/* JADX INFO: loaded from: classes3.dex */
public final class n implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2511a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f2512b;
    public final /* synthetic */ XXBaseActivity c;

    public n(XXBaseActivity xXBaseActivity, String str) {
        this.f2511a = 0;
        this.c = xXBaseActivity;
        this.f2512b = str;
    }

    public n(String str, XXBaseActivity xXBaseActivity) {
        this.f2511a = 1;
        this.f2512b = str;
        this.c = xXBaseActivity;
    }
    public final void run() {
        XXBaseActivity xXBaseActivity = this.c;
        String str = this.f2512b;
        switch (this.f2511a) {
            case 0:
                try {
                    File file = com.bumptech.glide.Glide.with(xXBaseActivity.getApplicationContext()).downloadOnly().load(str).submit().get();
                    File file2 = new File(c0.b.g(), "jz_" + h1.a.p());
                    t2.a.b(file, file2, false);
                    t2.a.e(file2.getPath());
                    Toaster.show(com.cxincx.jz.R.string.save_success);
                } catch (Exception e2) {
                    e2.printStackTrace();
                    return;
                }
                break;
            default:
                try {
                    File file3 = new File(c0.b.g(), "jz_" + h1.a.p());
                    t2.a.b(new File(h1.a.r(str)), file3, false);
                    t2.a.e(file3.getPath());
                    Toaster.show(com.cxincx.jz.R.string.save_success);
                } catch (Exception e5) {
                    e5.printStackTrace();
                    Toaster.show((CharSequence) xXBaseActivity.getString(com.cxincx.jz.R.string.detail_photo_save_camera_fail, e5.toString()));
                }
                break;
        }
    }
}
