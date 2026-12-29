// Modified for the free edition: billing flows removed; bookkeeping and backup retained.
package l5;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.IntentFilter;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.security.keystore.KeyGenParameterSpec;
import android.security.keystore.KeyPermanentlyInvalidatedException;
import android.text.TextUtils;
import com.alicloud.databox.opensdk.AliyunpanAction;


import com.ledger.jz.entity.AccountEntity;
import com.ledger.jz.entity.ItemTypeEntity;
import com.ledger.jz.main.praise.PraiseDialog;
import com.ledger.jz.main.praise.PraiseModel;
import com.ledger.jz.setting.export.widget.ImportAccountDialog;
import com.ledger.jz.setting.export.widget.ImportTypeDialog;
import com.ledger.jz.widget.dialog.f;
import com.ledger.jz.widget.keyboard.KeyboardDialog;
import com.flask.colorpicker.ColorPickerPreference;
import com.google.android.material.textfield.TextInputLayout;
import com.hjq.permissions.OnPermissionCallback;
import com.hjq.permissions.XXPermissions;
import com.hjq.toast.Toaster;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.security.Key;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.cert.CertificateException;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import javax.crypto.Cipher;
import javax.crypto.KeyGenerator;
import kotlin.jvm.internal.k;
import org.json.JSONArray;
import org.json.JSONObject;
import v1.g;

/* JADX INFO: loaded from: classes3.dex */
public final class a implements d, OnPermissionCallback, f, com.ledger.jz.detail.selector.base.b, w5.a, o1.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7595a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f7596b;

    public a(int i10) throws NoSuchAlgorithmException, IOException, KeyStoreException, CertificateException {
        this.f7595a = i10;
        switch (i10) {
            case 6:
                this.f7596b = new LinkedHashSet();
                break;
            case 9:
                this.f7596b = new LinkedHashMap();
                break;
            case 22:
                KeyStore keyStore = KeyStore.getInstance("AndroidKeyStore");
                this.f7596b = keyStore;
                keyStore.load(null);
                break;
            case 25:
            case 26:
            default:
                break;
        }
    }

    public /* synthetic */ a(int i10, Object obj) {
        this.f7595a = i10;
        this.f7596b = obj;
    }

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [c0.b.k():l5.a, com.rd.PageIndicatorView.initIndicatorManager(android.util.AttributeSet):void] */
    public /* synthetic */ a(int i10, boolean z4) {
        this.f7595a = i10;
    }

    public a(Context context) {
        this.f7595a = 20;
        this.f7596b = new a2.c(context, 5);
    }

    public a(String str) {
        this.f7595a = 9;
        this.f7596b = new LinkedHashMap();
        try {
            JSONArray jSONArray = new JSONArray(str);
            for (int i10 = 0; i10 < jSONArray.length(); i10++) {
                JSONArray jSONArray2 = jSONArray.getJSONArray(i10);
                ((LinkedHashMap) this.f7596b).put(jSONArray2.getString(0), jSONArray2.getString(1));
            }
        } catch (Throwable th) {
            f1.b.d(th);
        }
    }

    public a(s9.a aVar) {
        this.f7595a = 11;
        this.f7596b = new ThreadPoolExecutor(0, Integer.MAX_VALUE, 60L, TimeUnit.SECONDS, new SynchronousQueue(), aVar);
    }

    
    public void a() {
    }
    public void a(boolean z4, boolean z7) {
        ((KeyboardDialog) this.f7596b).dismiss();
    }
    public void b(int i10) {
        ((ColorPickerPreference) this.f7596b).b(i10);
    }

    /* JADX DEBUG: Class process forced to load method for inline: com.ledger.jz.main.praise.PraiseDialog.b(com.ledger.jz.main.praise.PraiseDialog):v2.a */
    public void e(Dialog dialog, TextInputLayout textInputLayout, String str) {
        Toaster.show((CharSequence) "反馈成功");
        d3.b.b("feedback_praise", "value", str != null && str.length() > 256 ? str.substring(0, 256) : str);
        d3.b.b("praise2", "value", "吐槽");
        PraiseModel praiseModelO = kotlin.text.m.o();
        praiseModelO.finish = true;
        praiseModelO.time = System.currentTimeMillis();
        com.ledger.jz.core.state.d.A(com.ledger.jz.utils.a.f(praiseModelO), "praise_data");
        PraiseDialog praiseDialog = (PraiseDialog) this.f7596b;
        if (praiseDialog.mCancelClickListener != null) {
            praiseDialog.mCancelClickListener.l(0, null);
        }
        dialog.dismiss();
    }
    public String h() {
        try {
            JSONArray jSONArray = new JSONArray();
            for (Map.Entry<?, ?> entry : ((LinkedHashMap<?, ?>) this.f7596b).entrySet()) {
                JSONArray jSONArray2 = new JSONArray();
                jSONArray2.put(entry.getKey()).put(entry.getValue());
                jSONArray.put(jSONArray2);
            }
            return jSONArray.toString();
        } catch (Throwable th) {
            f1.b.d(th);
            return new JSONArray().toString();
        }
    }

    /* JADX DEBUG: Class process forced to load method for inline: com.ledger.jz.setting.export.widget.ImportAccountDialog.b(com.ledger.jz.setting.export.widget.ImportAccountDialog):com.ledger.jz.entity.DetailEntity */
    /* JADX DEBUG: Class process forced to load method for inline: com.ledger.jz.setting.export.widget.ImportTypeDialog.a(com.ledger.jz.setting.export.widget.ImportTypeDialog):com.ledger.jz.entity.DetailEntity */
    public void j(long j3, Object obj) {
        switch (this.f7595a) {
            case 13:
                AccountEntity accountEntity = (AccountEntity) obj;
                if (j3 != -1 && accountEntity != null) {
                    ImportAccountDialog importAccountDialog = ((v4.a) this.f7596b).f9161b;
                    importAccountDialog.mDetailEntity.account.setTarget(accountEntity);
                    importAccountDialog.updateText();
                }
                break;
            case 14:
                AccountEntity accountEntity2 = (AccountEntity) obj;
                if (j3 != -1 && accountEntity2 != null) {
                    ImportAccountDialog importAccountDialog2 = ((v4.a) this.f7596b).f9161b;
                    importAccountDialog2.mDetailEntity.account2.setTarget(accountEntity2);
                    importAccountDialog2.updateText();
                }
                break;
            default:
                ItemTypeEntity itemTypeEntity = (ItemTypeEntity) obj;
                ImportTypeDialog importTypeDialog = (ImportTypeDialog) this.f7596b;
                importTypeDialog.mDetailEntity.itemType.setTarget(itemTypeEntity);
                importTypeDialog.mDetailEntity.type.setTarget(itemTypeEntity.type.getTarget());
                importTypeDialog.updateText();
                break;
        }
    }

    public Cipher k(boolean z4) throws Exception {
        KeyStore keyStore = (KeyStore) this.f7596b;
        if (!keyStore.isKeyEntry("com.ledger.biometricprompt.uitls.CipherHelper")) {
            KeyGenerator keyGenerator = KeyGenerator.getInstance("AES", "AndroidKeyStore");
            keyGenerator.init(new KeyGenParameterSpec.Builder("com.ledger.biometricprompt.uitls.CipherHelper", 3).setBlockModes("CBC").setEncryptionPaddings("PKCS7Padding").setUserAuthenticationRequired(true).build());
            keyGenerator.generateKey();
        }
        Key key = keyStore.getKey("com.ledger.biometricprompt.uitls.CipherHelper", null);
        Cipher cipher = Cipher.getInstance("AES/CBC/PKCS7Padding");
        try {
            cipher.init(3, key);
            return cipher;
        } catch (KeyPermanentlyInvalidatedException e2) {
            keyStore.deleteEntry("com.ledger.biometricprompt.uitls.CipherHelper");
            if (z4) {
                k(false);
            }
            throw new Exception("Could not create the cipher for fingerprint authentication.", e2);
        }
    }

    public void l() {
        j7.c.a("voice mRecording = true");
        x3.d dVar = (x3.d) this.f7596b;
        dVar.g = true;
        if (x3.d.a(dVar)) {
            return;
        }
        String[] stringArray = dVar.d.getResources().getStringArray(com.ledger.jz.R.array.home_voice_tip);
        dVar.f9428e.tvVoiceTip.setText(stringArray[new Random().nextInt(stringArray.length)]);
        if (!dVar.f9429f.isShowing()) {
            dVar.f9429f.show();
            j7.c.a("showVoiceOverlay");
        }
        dVar.f9428e.progressBar.setVisibility(0);
        dVar.f9428e.tvState.setText(com.ledger.jz.R.string.home_voice_recording);
        com.ledger.jz.core.util.g.a(new com.ledger.jz.core.db.e(21));
    }

    public void m(float f3, float f7, float f10) {
        z5.n nVar = (z5.n) this.f7596b;
        if (nVar.d() < nVar.f9592e || f3 < 1.0f) {
            nVar.getClass();
            nVar.f9599m.postScale(f3, f3, f7, f10);
            nVar.a();
        }
    }

    /* JADX WARN: Code duplicated, block: B:29:0x007d  */
    /* JADX WARN: Code duplicated, block: B:30:0x008a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:31:0x008c  */
    /* JADX WARN: Code duplicated, block: B:32:0x0090 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:33:0x0092  */
    /* JADX WARN: Code duplicated, block: B:34:0x0095  */
    public void n(String str) {
        boolean zStartsWith = false;
        int i10;
        String strOptString;
        x3.d dVar = (x3.d) this.f7596b;
        if (x3.d.a(dVar)) {
            return;
        }
        com.ledger.jz.account.vm.e.g("voice recognizeResult ", str);
        dVar.f9428e.tvState.setText("");
        dVar.f9428e.progressBar.setVisibility(4);
        String str2 = null;
        if (!TextUtils.isEmpty(str)) {
            if (str.contains("音频数据为空")) {
                str2 = "音频数据为空，请检查录音权限或设备是否正常";
            } else {
                try {
                    JSONObject jSONObjectOptJSONObject = new JSONObject(str).optJSONObject("Response");
                    strOptString = jSONObjectOptJSONObject.optString("Result");
                    try {
                        zStartsWith = (TextUtils.isEmpty(strOptString) && jSONObjectOptJSONObject.has("Error")) ? jSONObjectOptJSONObject.optJSONObject("Error").optString("Code").startsWith("AuthFailure") : false;
                    } catch (Exception e2) {
                        d3.b.f(e2);
                        zStartsWith = false;
                    }
                } catch (Exception e5) {
                    d3.b.f(e5);
                    strOptString = null;
                    zStartsWith = false;
                }
                str2 = strOptString;
            }
            if (!TextUtils.isEmpty(str2)) {
                new c5.a(8, this, str2).f(new Void[0]);
                return;
            }
            if (str2 != null) {
                Toaster.show((CharSequence) str2);
            } else {
                if (zStartsWith) {
                    i10 = com.ledger.jz.R.string.home_voice_not_auth;
                } else {
                    i10 = com.ledger.jz.R.string.home_voice_empty;
                }
                Toaster.show(i10);
            }
            dVar.c();
        }
        str2 = null;
        zStartsWith = false;
        if (!TextUtils.isEmpty(str2)) {
            new c5.a(8, this, str2).f(new Void[0]);
            return;
        }
        if (str2 != null) {
            Toaster.show((CharSequence) str2);
        } else {
            if (zStartsWith) {
                i10 = com.ledger.jz.R.string.home_voice_not_auth;
            } else {
                i10 = com.ledger.jz.R.string.home_voice_empty;
            }
            Toaster.show(i10);
        }
        dVar.c();
    }

    public void o() {
        ((Paint) this.f7596b).setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
    }
    public void onDenied(List list, boolean z4) {
        switch (this.f7595a) {
            case 2:
                com.ledger.jz.setting.auto.accessibility.f fVar = (com.ledger.jz.setting.auto.accessibility.f) this.f7596b;
                com.ledger.jz.main.home.f fVar2 = (com.ledger.jz.main.home.f) fVar.c;
                if (!z4) {
                    Toaster.show(com.ledger.jz.R.string.permission_location_request_failure);
                    fVar2.i(Boolean.FALSE);
                } else {
                    fVar2.i(Boolean.TRUE);
                    Toaster.show(com.ledger.jz.R.string.permission_location_denied_never);
                    XXPermissions.startPermissionActivity((Context) fVar.f259b, (List<String>) list);
                }
                break;
            default:
                if (!z4) {
                    Toaster.show(com.ledger.jz.R.string.permission_audio_request_failure);
                } else {
                    Toaster.show(com.ledger.jz.R.string.permission_audio_denied_never);
                    XXPermissions.startPermissionActivity((Activity) ((x3.c) this.f7596b).f9423b.d, (List<String>) list);
                }
                break;
        }
    }
    public void onGranted(List list, boolean z4) {
        switch (this.f7595a) {
            case 2:
                ((com.ledger.jz.main.home.f) ((com.ledger.jz.setting.auto.accessibility.f) this.f7596b).c).i(Boolean.TRUE);
                break;
            default:
                if (z4) {
                    Toaster.show(com.ledger.jz.R.string.home_voice_permission_success);
                }
                break;
        }
    }
}
