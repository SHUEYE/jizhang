package com.cxincx.jz.setting.push;

import android.app.Activity;
import android.os.Bundle;

/* JADX INFO: loaded from: classes3.dex */
public class OpenAppActivity extends Activity {
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (isTaskRoot()) {
            try {
                startActivity(getPackageManager().getLaunchIntentForPackage(getPackageName()));
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
        finish();
    }
}
