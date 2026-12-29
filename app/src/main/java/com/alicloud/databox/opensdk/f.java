package com.alicloud.databox.opensdk;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import com.umeng.commonsdk.statistics.SdkVersion;
import java.util.Arrays;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes3.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f512a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final AliyunpanClientConfig$AppLevel f513b;
    public final String c;
    public final com.alicloud.databox.opensdk.auth.a d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f514e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Lazy f515f = LazyKt.lazy(new Function0<String>() {
        @Override
        public String invoke() {
            try {
                Context context = f.this.f512a;
                PackageInfo packageInfo = context.getPackageManager().getPackageInfo(context.getPackageName(), 0);
                String str = packageInfo.packageName;
                kotlin.jvm.internal.k.d(str, "packageInfo.packageName");
                String[] parts = str.split("\\.");
                String objC0 = parts.length > 0 ? parts[parts.length - 1] : str;
                String str2 = packageInfo.versionName;
                String str3 = packageInfo.packageName;
                return String.format("%s/%s (%s; build:%s; Android %s) AliyunpanSDK/%s", Arrays.copyOf(new Object[]{objC0, str2, str3, SdkVersion.MINI_VERSION, Build.VERSION.RELEASE, "0.2.3"}, 6));
            } catch (PackageManager.NameNotFoundException e) {
                return "AliyunpanSDK/0.2.3";
            }
        }
    });

    public f(Context context, AliyunpanClientConfig$AppLevel aliyunpanClientConfig$AppLevel, String str, c8.d dVar, com.alicloud.databox.opensdk.auth.a aVar, String str2) {
        this.f512a = context;
        this.f513b = aliyunpanClientConfig$AppLevel;
        this.c = str;
        this.d = aVar;
        this.f514e = str2;
    }
}
