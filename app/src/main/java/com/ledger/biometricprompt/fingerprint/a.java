package com.ledger.biometricprompt.fingerprint;

import androidx.core.hardware.fingerprint.FingerprintManagerCompat;
import androidx.core.os.CancellationSignal;
import com.ledger.jz.base.XXBaseActivity;
import n2.f;

/* JADX INFO: loaded from: classes3.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public XXBaseActivity f1116a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public e f1117b;
    public b c;
    public CancellationSignal d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public FingerprintManagerCompat.CryptoObject f1118e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public FingerprintManagerCompat f1119f;
    public final a2.a g = new a2.a(5, this);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final FingerprintManagerCompat.AuthenticationCallback f1120h = new FingerprintManagerCompat.AuthenticationCallback() { // from class: com.ledger.biometricprompt.fingerprint.FingerprintAndrM$2
        public void onAuthenticationError(int i10, CharSequence charSequence) {
            super.onAuthenticationError(i10, charSequence);
            if (i10 != 5) {
                if (charSequence == null) {
                    charSequence = "验证失败";
                }
                a.this.f1117b.a(charSequence.toString());
            }
        }
        public void onAuthenticationFailed() {
            super.onAuthenticationFailed();
            a aVar = a.this;
            aVar.f1117b.a(aVar.f1116a.getString(f.biometricprompt_verify_failed));
            a.this.c.getClass();
        }
        public void onAuthenticationHelp(int i10, CharSequence charSequence) {
            super.onAuthenticationHelp(i10, charSequence);
            if (charSequence == null) {
                charSequence = "请重试";
            }
            a.this.f1117b.a(charSequence.toString());
        }
        public void onAuthenticationSucceeded(FingerprintManagerCompat.AuthenticationResult authenticationResult) {
            super.onAuthenticationSucceeded(authenticationResult);
            a aVar = a.this;
            aVar.f1117b.a(aVar.f1116a.getString(f.biometricprompt_verify_success));
            a.this.c.a();
            a.this.f1117b.f1125a.dismiss();
        }
    };
}
