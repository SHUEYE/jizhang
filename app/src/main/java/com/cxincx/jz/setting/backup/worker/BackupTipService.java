package com.cxincx.jz.setting.backup.worker;

import android.content.Context;
import android.content.Intent;
import androidx.core.content.ContextCompat;
import com.cxincx.base.service.BaseForegroundService;
import d3.b;
import da.e;
import da.k;
import kotlin.collections.c0;
import kotlin.reflect.w;
import org.greenrobot.eventbus.ThreadMode;

/* JADX INFO: loaded from: classes3.dex */
public class BackupTipService extends BaseForegroundService {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ int f2117b = 0;

    public static void b(Context context, boolean z4) {
        try {
            Intent intent = new Intent(context, (Class<?>) BackupTipService.class);
            intent.putExtra("init", z4);
            ContextCompat.startForegroundService(context, intent);
        } catch (Exception e2) {
            b.f(e2);
        }
    }
    public final void a(Intent intent) {
        if (intent == null) {
            stopSelf();
            return;
        }
        try {
            startForeground(-6, c0.p(intent.getBooleanExtra("init", false)));
        } catch (SecurityException e2) {
            w.H(e2);
        } catch (Exception e5) {
            b.f(e5);
        }
    }
    public final void onCreate() {
        super.onCreate();
        e.b().i(this);
    }
    public final void onDestroy() {
        e.b().k(this);
        super.onDestroy();
    }

    @k(threadMode = ThreadMode.MAIN)
    public void onEvent(k4.b bVar) {
        stopSelf();
    }
}
