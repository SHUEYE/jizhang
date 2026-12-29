package com.alicloud.databox.opensdk.auth;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.appcompat.app.f;
import java.security.SecureRandom;
import java.util.Arrays;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.z;
import kotlin.jvm.internal.k;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f499a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final o0.a f500b;
    public b c;
    public final String d;

    public a(Context context) {
        String strQ;
        String strQ2;
        this.f499a = context;
        this.f500b = new o0.a(21, context, "PKCE");
        byte[] bArr = new byte[30];
        new SecureRandom().nextBytes(bArr);
        b9.b aliyunpanPKCECredentials$Companion$toHex$1 = new b9.b() { // from class: com.alicloud.databox.opensdk.auth.AliyunpanPKCECredentials$Companion$toHex$1
            public final CharSequence invoke(byte b10) {
                return String.format("%02x", Arrays.copyOf(new Object[]{Byte.valueOf(b10)}, 1));
            }
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                return invoke(((Number) obj).byteValue());
            }
        };
        StringBuilder sb = new StringBuilder();
        sb.append((CharSequence) "");
        int i10 = 0;
        for (int i11 = 0; i11 < 30; i11++) {
            byte b10 = bArr[i11];
            i10++;
            if (i10 > 1) {
                sb.append((CharSequence) "");
            }
            if (aliyunpanPKCECredentials$Companion$toHex$1 != null) {
                sb.append((CharSequence) aliyunpanPKCECredentials$Companion$toHex$1.invoke(Byte.valueOf(b10)));
            } else {
                sb.append((CharSequence) String.valueOf((int) b10));
            }
        }
        sb.append((CharSequence) "");
        String string = sb.toString();
        k.d(string, "joinTo(StringBuilder(), …ed, transform).toString()");
        this.d = string;
        o0.a dataStoreControl = this.f500b;
        k.e(dataStoreControl, "dataStoreControl");
        String strQ3 = o0.a.q(dataStoreControl, "access_token");
        b bVar = null;
        if (strQ3 != null && (strQ = o0.a.q(dataStoreControl, "refresh_token")) != null && (strQ2 = o0.a.q(dataStoreControl, "expired")) != null) {
            try {
                bVar = new b(strQ3, strQ, Long.parseLong(strQ2));
            } catch (Exception unused) {
            }
        }
        this.c = bVar;
    }

    public final void a(JSONObject jsonObject) throws JSONException {
        k.e(jsonObject, "jsonObject");
        String accessToken = jsonObject.getString("access_token");
        String refreshToken = jsonObject.getString("refresh_token");
        long j3 = (jsonObject.getLong("expires_in") * ((long) 1000)) + System.currentTimeMillis();
        k.d(accessToken, "accessToken");
        k.d(refreshToken, "refreshToken");
        b bVar = new b(accessToken, refreshToken, j3);
        o0.a dataStoreControl = this.f500b;
        k.e(dataStoreControl, "dataStoreControl");
        Map mapK = z.k(new Pair("access_token", accessToken), new Pair("refresh_token", refreshToken), new Pair("expired", Long.valueOf(j3)));
        SharedPreferences.Editor editorEdit = dataStoreControl.t((Context) dataStoreControl.f7869b).edit();
        for (Map.Entry entry : ((java.util.Map<?, ?>) mapK).entrySet()) {
            editorEdit.putString(f.C("sdk_user_", (String) entry.getKey()), entry.getValue().toString());
        }
        editorEdit.apply();
        this.c = bVar;
    }
}
