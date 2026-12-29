package com.bumptech.glide.manager;

import android.content.DialogInterface;
import android.os.Handler;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.app.AlertDialog;
import androidx.core.hardware.fingerprint.FingerprintManagerCompat;
import androidx.core.os.CancellationSignal;
import com.cxincx.jz.R;
import com.cxincx.jz.base.XXBaseActivity;
import com.google.android.material.dialog.MaterialAlertDialogBuilder;
import javax.crypto.Cipher;

public final class t {
    public final int f1028a;
    public Object f1029b;
    public boolean c;
    public Object d;

    public t(int i10) {
        this.f1028a = i10;
    }

    public t(XXBaseActivity xXBaseActivity) {
        this.f1028a = 2;
        this.d = xXBaseActivity;
    }

    public com.cxincx.biometricprompt.fingerprint.e a() {
        Cipher cipherK;
        com.cxincx.biometricprompt.fingerprint.e eVar = new com.cxincx.biometricprompt.fingerprint.e();
        com.cxincx.biometricprompt.fingerprint.a aVar = new com.cxincx.biometricprompt.fingerprint.a();
        try {
            try {
                cipherK = new l5.a(22).k(true);
            } catch (Exception e2) {
                e2.printStackTrace();
                cipherK = null;
            }
            aVar.f1118e = new FingerprintManagerCompat.CryptoObject(cipherK);
        } catch (Exception e5) {
            e5.printStackTrace();
        }
        com.cxincx.biometricprompt.fingerprint.b bVar = (com.cxincx.biometricprompt.fingerprint.b) this.f1029b;
        XXBaseActivity xXBaseActivity = (XXBaseActivity) this.d;
        if (!FingerprintManagerCompat.from(xXBaseActivity).isHardwareDetected()) {
            bVar.k();
        } else if (FingerprintManagerCompat.from(xXBaseActivity).hasEnrolledFingerprints()) {
            boolean z4 = this.c;
            com.cxincx.biometricprompt.fingerprint.b bVar2 = (com.cxincx.biometricprompt.fingerprint.b) this.f1029b;
            aVar.f1116a = xXBaseActivity;
            aVar.c = bVar2;
            aVar.f1119f = FingerprintManagerCompat.from(xXBaseActivity);
            CancellationSignal cancellationSignal = new CancellationSignal();
            aVar.d = cancellationSignal;
            cancellationSignal.setOnCancelListener(() -> {
                if (aVar.f1117b != null && aVar.f1117b.f1125a != null) {
                    aVar.f1117b.f1125a.dismiss();
                }
            });
            aVar.f1119f.authenticate(aVar.f1118e, 0, aVar.d, aVar.f1120h, (Handler) null);
            MaterialAlertDialogBuilder materialAlertDialogBuilder = new MaterialAlertDialogBuilder(xXBaseActivity);
            View viewInflate = LayoutInflater.from(xXBaseActivity).inflate(R.layout.biometricprompt_layout_fingerprint_dialog, (ViewGroup) null);
            a2.a aVar2 = aVar.g;
            materialAlertDialogBuilder.setPositiveButton(R.string.biometricprompt_cancel, (DialogInterface.OnClickListener) new com.cxincx.biometricprompt.fingerprint.c(aVar2, 0));
            if (z4) {
                materialAlertDialogBuilder.setNeutralButton(R.string.biometricprompt_pwd, (DialogInterface.OnClickListener) new com.cxincx.biometricprompt.fingerprint.c(aVar2, 1));
            }
            materialAlertDialogBuilder.setOnDismissListener((DialogInterface.OnDismissListener) new com.cxincx.biometricprompt.fingerprint.d(0, aVar2));
            materialAlertDialogBuilder.setTitle(R.string.biometricprompt_fingerprint_verification);
            materialAlertDialogBuilder.setView(viewInflate);
            materialAlertDialogBuilder.setCancelable(false);
            AlertDialog alertDialogCreate = materialAlertDialogBuilder.create();
            com.cxincx.biometricprompt.fingerprint.e eVar2 = new com.cxincx.biometricprompt.fingerprint.e();
            eVar2.f1125a = alertDialogCreate;
            aVar.f1117b = eVar2;
            alertDialogCreate.show();
            eVar.f1125a = aVar.f1117b.f1125a;
        } else {
            bVar.d();
        }
        return eVar;
    }
}
