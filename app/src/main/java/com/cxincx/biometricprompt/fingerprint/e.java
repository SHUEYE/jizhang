package com.cxincx.biometricprompt.fingerprint;

import android.text.TextUtils;
import androidx.appcompat.app.AlertDialog;

/* JADX INFO: loaded from: classes3.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public AlertDialog f1125a;

    public void a(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        AlertDialog alertDialog = this.f1125a;
        if (alertDialog.isShowing()) {
            alertDialog.setTitle(str);
        }
    }
}
