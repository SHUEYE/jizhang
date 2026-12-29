package com.cxincx.jz.ypauth;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import c4.b;
import com.alicloud.databox.opensdk.e;
import com.umeng.analytics.pro.cl;

/* JADX INFO: loaded from: classes3.dex */
public class YPAuthActivity extends AppCompatActivity {
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        e eVar = (e) b.u().f333b;
        eVar.getClass();
        Intent intent = getIntent();
        Uri data = intent.getData();
        if (data != null) {
            eVar.b(data.getQueryParameter(cl.g), data.getQueryParameter("error"));
        } else {
            eVar.b(intent.getStringExtra(cl.g), intent.getStringExtra("error"));
        }
        finish();
    }
}
