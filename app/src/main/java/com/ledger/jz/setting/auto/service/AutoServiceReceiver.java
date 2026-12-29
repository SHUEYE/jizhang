package com.ledger.jz.setting.auto.service;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.net.Uri;
import com.ledger.jz.setting.auto.accessibility.b;
import com.hjq.toast.Toaster;
import kotlin.reflect.w;
import n3.a;
import com.ledger.jz.core.util.d;

/* JADX INFO: loaded from: classes3.dex */
public class AutoServiceReceiver extends BroadcastReceiver {
    public final void onReceive(Context context, Intent intent) {
        if (intent.getAction() != null && (context instanceof AutoService)) {
            if ((com.ledger.jz.BuildConfig.APPLICATION_ID + ".auto.action.CLOSE").equals(intent.getAction())) {
                try {
                    ((AutoService) context).o();
                    return;
                } catch (Exception e2) {
                    e2.printStackTrace();
                    return;
                }
            }
            if (!((com.ledger.jz.BuildConfig.APPLICATION_ID + ".auto.action.PAUSE")).equals(intent.getAction())) {
                if ((com.ledger.jz.BuildConfig.APPLICATION_ID + ".auto.action.UPDATE").equals(intent.getAction())) {
                    try {
                        ((AutoService) context).q();
                        return;
                    } catch (Exception e5) {
                        e5.printStackTrace();
                        return;
                    }
                }
                if (OcrCaptureHelper.ACTION_OCR_CAPTURE.equals(intent.getAction())) {
                    try {
                        OcrCaptureHelper.captureAndRecognize((AutoService) context);
                        return;
                    } catch (Exception e12) {
                        e12.printStackTrace();
                        return;
                    }
                }
                if ((com.ledger.jz.BuildConfig.APPLICATION_ID + ".auto.action.SCHEME").equals(intent.getAction())) {
                    try {
                        a _a = new a();
                        _a.f7764b = (ContextWrapper) context;
                        _a.f7763a = (Uri) intent.getParcelableExtra("init");
                        ((AutoService) context).n(_a.h(), false, "scheme", null);
                        return;
                    } catch (Exception e10) {
                        Toaster.show((CharSequence) e10.toString());
                        return;
                    }
                }
                return;
            }
            if (d.x(200)) {
                return;
            }
            try {
                AutoService autoService = (AutoService) context;
                autoService.getClass();
                boolean z4 = !AutoService.f2065s;
                AutoService.f2065s = z4;
                b.c(autoService, z4);
                if (AutoService.f2065s) {
                    w.K("[auto]pause reset");
                    autoService.m();
                    AutoService.l();
                }
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
    }
}
