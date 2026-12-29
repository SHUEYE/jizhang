package com.cxincx.jz.setting.push.tile;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import com.cxincx.jz.entity.AppConfigEntity;
import com.cxincx.jz.setting.auto.OcrSettingHelper;
import com.cxincx.jz.setting.auto.service.OcrCaptureHelper;

public class OcrTriggerActivity extends Activity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        final Context appCtx = getApplicationContext();
        OcrCaptureHelper.warmUp();
        int delayMs = 400;
        try {
            delayMs = AppConfigEntity.b(OcrSettingHelper.KEY_OCR_DELAY_MS, 400);
            if (delayMs < 200) delayMs = 300;
            if (delayMs > 1500) delayMs = 900;
        } catch (Throwable ignored) {
        }
        finish();
        overridePendingTransition(0, 0);
        new Handler(Looper.getMainLooper()).postDelayed(new Runnable() {
            @Override
            public void run() {
                Intent cap = new Intent(OcrCaptureHelper.ACTION_OCR_CAPTURE);
                cap.setPackage(appCtx.getPackageName());
                appCtx.sendBroadcast(cap);
            }
        }, (long) delayMs);
    }
}
