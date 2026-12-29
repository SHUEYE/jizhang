package com.cxincx.jz.detail.scheme;

import android.net.Uri;
import android.os.Bundle;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import com.hjq.toast.Toaster;
import o1.a;
import com.cxincx.jz.core.state.d;

/* JADX INFO: loaded from: classes3.dex */
public class SchemeActivity extends AppCompatActivity {
    public boolean canFreeUse() {
        return a.f7875i || d.s().usc < s5.a.r();
    }
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        if (!d.b("open_url_scheme", false)) {
            Toaster.show(com.cxincx.jz.R.string.scheme_error_no_open);
            finish();
            return;
        }
        try {
            Uri data = getIntent().getData();
            if (data != null) {
                if (canFreeUse()) {
                    com.cxincx.jz.core.state.l.q(this, data);
                } else {
                    Toaster.show(com.cxincx.jz.R.string.scheme_vip);
                }
            }
        } catch (Exception e2) {
            Toaster.show((CharSequence) e2.toString());
        }
        finish();
    }
}
