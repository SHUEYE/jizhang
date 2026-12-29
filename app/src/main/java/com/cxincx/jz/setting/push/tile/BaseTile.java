package com.cxincx.jz.setting.push.tile;

import android.content.Intent;
import android.os.IBinder;
import android.service.quicksettings.TileService;
import androidx.annotation.RequiresApi;
import f1.b;

/* JADX INFO: loaded from: classes3.dex */
@RequiresApi(api = 24)
public class BaseTile extends TileService {
    public static void a(Intent intent) {
        if (b.p()) {
            return;
        }
        intent.addFlags(8388608);
    }
    public final IBinder onBind(Intent intent) {
        try {
            return super.onBind(intent);
        } catch (Exception e2) {
            e2.printStackTrace();
            return null;
        }
    }
}
