package com.cxincx.base.activity;

import android.app.Application;
import com.cxincx.jz.setting.auto.service.RootAutoHelper;

/* JADX INFO: loaded from: classes3.dex */
public abstract class BaseApplication extends Application {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static BaseApplication f1092a;

    public abstract void a();
    public final void onCreate() {
        super.onCreate();
        f1092a = this;
        a();
        RootAutoHelper.enable(this);
    }
}
