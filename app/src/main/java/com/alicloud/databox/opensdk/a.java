package com.alicloud.databox.opensdk;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import androidx.localbroadcastmanager.content.LocalBroadcastManager;

/* JADX INFO: loaded from: classes3.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final IntentFilter f498a = new IntentFilter();

    static {
        for (AliyunpanAction aliyunpanAction : AliyunpanAction.values()) {
            f498a.addAction(aliyunpanAction.name());
        }
        f498a.setPriority(1000);
    }

    public static void a(Context context, AliyunpanAction action, String str) {
        kotlin.jvm.internal.k.e(context, "context");
        kotlin.jvm.internal.k.e(action, "action");
        Intent intent = new Intent(action.name());
        if (str != null && str.length() != 0) {
            intent.putExtra("message", str);
        }
        LocalBroadcastManager.getInstance(context).sendBroadcast(intent);
    }
}
