package com.bumptech.glide;

import android.app.Activity;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.DialogInterface;
import android.content.IntentFilter;
import android.os.Environment;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.app.AlertDialog;
import com.ledger.jz.detail.widget.o;
import com.ledger.jz.detail.widget.p;
import com.google.android.material.dialog.MaterialAlertDialogBuilder;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;
import com.umeng.analytics.pro.ek;
import java.io.File;
import java.io.FileInputStream;
import java.lang.reflect.InvocationTargetException;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import kotlin.collections.z;

/* JADX INFO: loaded from: classes.dex */
public abstract class d {
    public static com.alicloud.databox.opensdk.j a() {
        return null;
    }

    public static String b(String str) {
        byte[] bArrDoFinal;
        try {
            byte[] bArrC = c();
            byte[] bytes = str.getBytes();
            SecretKeySpec secretKeySpec = new SecretKeySpec(bArrC, "AES");
            Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
            cipher.init(1, secretKeySpec, new IvParameterSpec(e()));
            bArrDoFinal = cipher.doFinal(bytes);
        } catch (Exception unused) {
            bArrDoFinal = null;
        }
        if (bArrDoFinal == null) {
            return null;
        }
        StringBuffer stringBuffer = new StringBuffer(bArrDoFinal.length * 2);
        for (byte b10 : bArrDoFinal) {
            stringBuffer.append("0123456789ABCDEF".charAt((b10 >> 4) & 15));
            stringBuffer.append("0123456789ABCDEF".charAt(b10 & ek.f5203m));
        }
        return stringBuffer.toString();
    }

    public static byte[] c() {
        return z.d(new byte[]{33, 83, -50, -89, -84, -114, 80, 99, 10, 63, 22, -65, -11, 30, 101, -118});
    }

    public static String d(String str) {
        try {
            System.clearProperty(str);
        } catch (Throwable unused) {
        }
        if (!com.ledger.jz.account.vm.b.c("")) {
            return "";
        }
        String strQ = androidx.appcompat.app.f.q(new StringBuilder(".SystemConfig"), File.separator, str);
        try {
            if (com.ledger.jz.account.vm.b.b()) {
                File file = new File(Environment.getExternalStorageDirectory().getAbsolutePath(), strQ);
                if (file.exists()) {
                    file.delete();
                    return "";
                }
            }
        } catch (Exception unused2) {
        }
        return null;
    }

    public static byte[] e() {
        try {
            return z.d(com.ledger.jz.setting.cycle.m.f("IUQSvE6r1TfFPdPEjfklLw==".getBytes("UTF-8")));
        } catch (Exception unused) {
            return new byte[16];
        }
    }

    public static String f(String str) {
        try {
            byte[] bArrC = c();
            int length = str.length() / 2;
            byte[] bArr = new byte[length];
            for (int i10 = 0; i10 < length; i10++) {
                int i11 = i10 * 2;
                bArr[i10] = Integer.valueOf(str.substring(i11, i11 + 2), 16).byteValue();
            }
            SecretKeySpec secretKeySpec = new SecretKeySpec(bArrC, "AES");
            Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
            cipher.init(2, secretKeySpec, new IvParameterSpec(e()));
            return new String(cipher.doFinal(bArr));
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:81:0x00ba A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:82:0x00bc A[ORIG_RETURN, RETURN] */
    public static String g(int i10, String str) {
        boolean z4;
        int i11;
        int i12 = 2;
        if (i10 != 2 && i10 != 0) {
            if (i10 == 4) {
                return "UTF-16 LE";
            }
            return null;
        }
        boolean z7 = false;
        try {
            FileInputStream fileInputStream = new FileInputStream(str);
            try {
                byte[] bArr = new byte[4096];
                byte[] bArr2 = new byte[4];
                int i13 = 0;
                while (true) {
                    int i14 = fileInputStream.read(bArr);
                    z4 = true;
                    int i15 = -1;
                    if (i14 == -1) {
                        break;
                    }
                    int i16 = i13 + i14;
                    byte[] bArr3 = new byte[i16];
                    System.arraycopy(bArr2, 0, bArr3, 0, i13);
                    System.arraycopy(bArr, 0, bArr3, i13, i14);
                    int i17 = 0;
                    while (true) {
                        if (i17 < i16) {
                            byte b10 = bArr3[i17];
                            if ((b10 & 128) == 0) {
                                i11 = 1;
                            } else if ((b10 & 224) == 192) {
                                i11 = i12;
                            } else if ((b10 & 240) != 224) {
                                if ((b10 & 248) != 240) {
                                    break;
                                }
                                i11 = 4;
                            } else {
                                i11 = 3;
                            }
                            if (i11 <= i16 - i17) {
                                for (int i18 = 1; i18 < i11; i18++) {
                                    if ((bArr3[i17 + i18] & 192) != 128) {
                                        break;
                                    }
                                }
                                i17 += i11;
                                i12 = 2;
                            }
                        }
                        i15 = i17;
                        break;
                    }
                    i13 = i16 - i15;
                    if (i13 > 0) {
                        System.arraycopy(bArr3, i15, bArr2, 0, i13);
                    }
                    i12 = 2;
                    if (z7) {
                        return null;
                    }
                    return "GBK";
                }
                if (i13 != 0 && i13 != 0) {
                    byte b11 = bArr2[0];
                    if ((b11 & 128) != 0) {
                        if ((b11 & 224) != 192 && (b11 & 240) != 224 && (b11 & 248) != 240) {
                            z4 = false;
                        } else {
                            for (int i19 = 1; i19 < i13; i19++) {
                                if ((bArr2[i19] & 192) != 128) {
                                    z4 = false;
                                    break;
                                }
                            }
                        }
                    }
                }
                fileInputStream.close();
                z7 = z4;
            } catch (Throwable th) {
                try {
                    fileInputStream.close();
                    throw th;
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                    throw th;
                }
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        if (z7) {
            return null;
        }
        return "GBK";
    }

    public static final int h(int i10, int i11, int i12) {
        if (i12 > 0) {
            if (i10 < i11) {
                int i13 = i11 % i12;
                if (i13 < 0) {
                    i13 += i12;
                }
                int i14 = i10 % i12;
                if (i14 < 0) {
                    i14 += i12;
                }
                int i15 = (i13 - i14) % i12;
                if (i15 < 0) {
                    i15 += i12;
                }
                return i11 - i15;
            }
        } else {
            if (i12 >= 0) {
                throw new IllegalArgumentException("Step is zero.");
            }
            if (i10 > i11) {
                int i16 = -i12;
                int i17 = i10 % i16;
                if (i17 < 0) {
                    i17 += i16;
                }
                int i18 = i11 % i16;
                if (i18 < 0) {
                    i18 += i16;
                }
                int i19 = (i17 - i18) % i16;
                if (i19 < 0) {
                    i19 += i16;
                }
                return i19 + i11;
            }
        }
        return i11;
    }

    public static boolean i() {
        try {
            return Class.forName("android.os.Looper").getDeclaredMethod("getMainLooper", null).invoke(null, null) != null;
        } catch (ClassNotFoundException | IllegalAccessException | NoSuchMethodException | InvocationTargetException unused) {
            return false;
        }
    }

    public static void j(ContextWrapper contextWrapper, BroadcastReceiver broadcastReceiver, IntentFilter intentFilter) {
        if (f1.b.s(33)) {
            contextWrapper.registerReceiver(broadcastReceiver, intentFilter, 2);
        } else {
            contextWrapper.registerReceiver(broadcastReceiver, intentFilter);
        }
    }

    public static void k(Context context, double d, double d7, p pVar) {
        MaterialAlertDialogBuilder materialAlertDialogBuilder = new MaterialAlertDialogBuilder(context);
        View viewInflate = LayoutInflater.from(context).inflate(com.ledger.jz.R.layout.detail_interest_dialog, (ViewGroup) null);
        TextInputEditText textInputEditText = (TextInputEditText) viewInflate.findViewById(com.ledger.jz.R.id.edt);
        TextInputLayout textInputLayout = (TextInputLayout) viewInflate.findViewById(com.ledger.jz.R.id.input);
        textInputEditText.addTextChangedListener(new com.ledger.jz.detail.widget.f(context, textInputLayout, d));
        if (com.ledger.jz.core.state.d.b("interest_dialog_type", false)) {
            if (d7 > 0.0d) {
                textInputEditText.setText(com.ledger.jz.utils.b.i(d - d7));
                textInputEditText.setSelection(textInputEditText.getText().length());
            } else {
                textInputEditText.setText("");
            }
            textInputLayout.setHint(com.ledger.jz.R.string.detail_create_interest_hint2);
            materialAlertDialogBuilder.setTitle(com.ledger.jz.R.string.detail_create_interest_title2);
        } else {
            if (d7 > 0.0d) {
                textInputEditText.setText(com.ledger.jz.utils.b.i(d7));
                textInputEditText.setSelection(textInputEditText.getText().length());
            } else {
                textInputEditText.setText("");
            }
            textInputLayout.setHint(com.ledger.jz.R.string.detail_create_interest_hint);
            materialAlertDialogBuilder.setTitle(com.ledger.jz.R.string.detail_create_interest_title);
        }
        textInputEditText.setSelectAllOnFocus(true);
        z.p(textInputEditText, context, 200, false);
        materialAlertDialogBuilder.setView(viewInflate);
        materialAlertDialogBuilder.setPositiveButton(com.ledger.jz.R.string.action_confirm, (DialogInterface.OnClickListener) null);
        materialAlertDialogBuilder.setNegativeButton(com.ledger.jz.R.string.action_cancel, (DialogInterface.OnClickListener) null);
        materialAlertDialogBuilder.setNeutralButton(com.ledger.jz.R.string.action_toggle, (DialogInterface.OnClickListener) null);
        materialAlertDialogBuilder.setCancelable(true);
        AlertDialog alertDialogCreate = materialAlertDialogBuilder.create();
        if (context instanceof Activity) {
            alertDialogCreate.show();
        } else {
            k0.a.F(alertDialogCreate);
        }
        alertDialogCreate.getButton(-3).setOnClickListener(new com.ledger.jz.detail.widget.n(textInputLayout, alertDialogCreate, textInputEditText, 0));
        alertDialogCreate.getButton(-1).setOnClickListener(new o(d, textInputEditText, textInputLayout, context, pVar, alertDialogCreate));
    }
}
