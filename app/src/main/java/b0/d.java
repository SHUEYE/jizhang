package b0;

import a8.e;
import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkRequest;
import android.os.Handler;
import android.os.Looper;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.webkit.JavascriptInterface;
import android.webkit.WebView;
import com.umeng.analytics.pro.cl;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.net.Inet4Address;
import java.net.Inet6Address;
import java.net.InetAddress;
import java.net.NetworkInterface;
import java.security.InvalidKeyException;
import java.security.KeyFactory;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.security.interfaces.RSAPublicKey;
import java.security.spec.X509EncodedKeySpec;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.Iterator;
import javax.crypto.Cipher;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public WeakReference f235a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public WeakReference f236b;
    public WeakReference c;
    public String d;

    public static String a() {
        StringBuilder sb = new StringBuilder();
        ArrayList<String> arrayList = new ArrayList();
        try {
            Enumeration<NetworkInterface> networkInterfaces = NetworkInterface.getNetworkInterfaces();
            if (networkInterfaces == null) {
                return sb.toString();
            }
            while (networkInterfaces.hasMoreElements()) {
                NetworkInterface networkInterfaceNextElement = networkInterfaces.nextElement();
                if (networkInterfaceNextElement.isUp() && !networkInterfaceNextElement.isLoopback()) {
                    Enumeration<InetAddress> inetAddresses = networkInterfaceNextElement.getInetAddresses();
                    while (inetAddresses.hasMoreElements()) {
                        InetAddress inetAddressNextElement = inetAddresses.nextElement();
                        if ((inetAddressNextElement instanceof Inet4Address) && !inetAddressNextElement.isLoopbackAddress()) {
                            arrayList.add(inetAddressNextElement.getHostAddress());
                        }
                    }
                }
            }
            for (String str : arrayList) {
                if (sb.length() > 0) {
                    sb.append(",");
                }
                sb.append(str);
            }
            return sb.toString();
        } catch (Throwable th) {
            f1.b.d(th);
        }
        return sb.toString();
    }

    public static String b(byte[] bArr) throws Exception {
        if (TextUtils.isEmpty("MIIBIjANBgkqhkiG9w0BAQEFAAOCAQ8AMIIBCgKCAQEAkzi87lcyX1t/OSjlmjmj\nUFTAb0Y0wPZ79j10sjVrDtV+lMZXz/hOalITFyXRpmS8g8I1H3AlhihQQsierIFa\nQj5omUsXhzvNO+4DorkMJ14n1o1sfL0iOLTrzydghuUpyspj0M8v5bJTBbLv8DGM\nreKtJ8sbIYC5aj8pAdxn+YTnZ4Rhp/pNRbmIAlxs4Btu3whJt/RTfEASgsDRaTgO\nr9Rlj2YDiyEM4T3d0LsLjNed7B0Ogulzj6OzvHj+foIyb+YEEn6C5F9r+uNY2l2i\nYlHfaizd1HKfISrcAseJu6lGKRP0I3mv538Twqg1u0DFV6waQ9gwgOhq4ORCiNpd\nIQIDAQAB")) {
            return null;
        }
        RSAPublicKey rSAPublicKey = (RSAPublicKey) KeyFactory.getInstance("RSA").generatePublic(new X509EncodedKeySpec(android.util.Base64.decode("MIIBIjANBgkqhkiG9w0BAQEFAAOCAQ8AMIIBCgKCAQEAkzi87lcyX1t/OSjlmjmj\nUFTAb0Y0wPZ79j10sjVrDtV+lMZXz/hOalITFyXRpmS8g8I1H3AlhihQQsierIFa\nQj5omUsXhzvNO+4DorkMJ14n1o1sfL0iOLTrzydghuUpyspj0M8v5bJTBbLv8DGM\nreKtJ8sbIYC5aj8pAdxn+YTnZ4Rhp/pNRbmIAlxs4Btu3whJt/RTfEASgsDRaTgO\nr9Rlj2YDiyEM4T3d0LsLjNed7B0Ogulzj6OzvHj+foIyb+YEEn6C5F9r+uNY2l2i\nYlHfaizd1HKfISrcAseJu6lGKRP0I3mv538Twqg1u0DFV6waQ9gwgOhq4ORCiNpd\nIQIDAQAB", 0)));
        Cipher cipher = Cipher.getInstance("RSA/ECB/OAEPWithSHA-256AndMGF1Padding");
        cipher.init(1, rSAPublicKey);
        int iBitLength = (rSAPublicKey.getModulus().bitLength() / 8) - 66;
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            int length = bArr.length;
            int i10 = 0;
            int i11 = 0;
            while (true) {
                int i12 = length - i10;
                if (i12 <= 0) {
                    byte[] byteArray = byteArrayOutputStream.toByteArray();
                    byteArrayOutputStream.close();
                    return android.util.Base64.encodeToString(byteArray, 2);
                }
                byte[] bArrDoFinal = cipher.doFinal(bArr, i10, Math.min(i12, iBitLength));
                byteArrayOutputStream.write(bArrDoFinal, 0, bArrDoFinal.length);
                i11++;
                i10 = i11 * iBitLength;
            }
        } catch (Throwable th) {
            try {
                byteArrayOutputStream.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    public static void c(d dVar, String str) {
        dVar.getClass();
        f1.b.c("mspl", "AlipayChinaMobileBridge sendCallbackForSendNetwork:" + str);
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(cl.f5019b, str);
            jSONObject.put("netType", dVar.d);
        } catch (Throwable th) {
            f1.b.d(th);
        }
        String str2 = "window.receiveNetworkSwitch(" + jSONObject + ")";
        f1.b.c("mspl", "AlipayChinaMobileBridge sendWebCallback: " + str2);
        WebView webView = (WebView) dVar.f236b.get();
        if (webView == null) {
            return;
        }
        new Handler(Looper.getMainLooper()).post(new e(1, webView, str2));
    }

    public static String f() {
        StringBuilder sb = new StringBuilder();
        ArrayList<String> arrayList = new ArrayList();
        try {
            Enumeration<NetworkInterface> networkInterfaces = NetworkInterface.getNetworkInterfaces();
            if (networkInterfaces == null) {
                return sb.toString();
            }
            while (networkInterfaces.hasMoreElements()) {
                NetworkInterface networkInterfaceNextElement = networkInterfaces.nextElement();
                if (networkInterfaceNextElement.isUp() && !networkInterfaceNextElement.isLoopback()) {
                    Enumeration<InetAddress> inetAddresses = networkInterfaceNextElement.getInetAddresses();
                    while (inetAddresses.hasMoreElements()) {
                        InetAddress inetAddressNextElement = inetAddresses.nextElement();
                        if ((inetAddressNextElement instanceof Inet6Address) && !inetAddressNextElement.isLoopbackAddress()) {
                            String hostAddress = inetAddressNextElement.getHostAddress();
                            int iIndexOf = hostAddress.indexOf(37);
                            if (iIndexOf > 0) {
                                hostAddress = hostAddress.substring(0, iIndexOf);
                            }
                            arrayList.add(hostAddress);
                        }
                    }
                    for (String str : arrayList) {
                        if (sb.length() > 0) {
                            sb.append(",");
                        }
                        sb.append(str);
                    }
                }
            }
            return sb.toString();
        } catch (Exception e2) {
            f1.b.d(e2);
        }
        return sb.toString();
    }

    public final void d(String str, String str2, HashMap map, String str3) {
        f1.b.c("mspl", "AlipayChinaMobileBridge checkNetworkAndRequest");
        Context context = (Context) this.f235a.get();
        if (context == null) {
            return;
        }
        ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
        connectivityManager.requestNetwork(new NetworkRequest.Builder().addCapability(12).addTransportType(0).build(), new b(this, connectivityManager, str, str2, map, str3));
    }

    public final void e(HashMap map) {
        f1.b.c("mspl", "attachParamsToHeader");
        Context context = (Context) this.f235a.get();
        if (context == null) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("ipv4List", a());
            jSONObject.put("ipv6List", f());
            String strB = h4.b.b(context);
            this.d = strB;
            jSONObject.put("networkType", strB);
            jSONObject.put("packageName", context.getPackageName());
            String string = jSONObject.toString();
            f1.b.c("mspl", "AlipayJsBridge attachParamsToHeader sdkDataStr：" + string);
            byte[] bArr = new byte[16];
            new SecureRandom().nextBytes(bArr);
            String strB2 = b(bArr);
            byte[] bytes = string.getBytes();
            Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
            cipher.init(1, new SecretKeySpec(bArr, "AES"), new GCMParameterSpec(128, Arrays.copyOf(bArr, 12)));
            String strA = android.util.Base64.encodeToString(cipher.doFinal(bytes), 2);
            map.put("sdkSecret", strB2);
            map.put("sdkData", strA);
        } catch (Throwable th) {
            f1.b.d(th);
        }
    }

    @JavascriptInterface
    public int getMobileOperator(String str) {
        f1.b.c("mspl", "AlipayChinaMobileBridge getMobileOperator params: " + str);
        Context context = (Context) this.f235a.get();
        if (context == null) {
            return -3;
        }
        try {
            String simOperator = ((TelephonyManager) context.getSystemService("phone")).getSimOperator();
            f1.b.c("mspl", "AlipayChinaMobileBridge getMobileOperator: " + simOperator);
            if (!TextUtils.equals(simOperator, "46000") && !TextUtils.equals(simOperator, "46002") && !TextUtils.equals(simOperator, "46007") && !TextUtils.equals(simOperator, "46004")) {
                if (!TextUtils.equals(simOperator, "46003") && !TextUtils.equals(simOperator, "46005") && !TextUtils.equals(simOperator, "46011")) {
                    return (TextUtils.equals(simOperator, "46001") || TextUtils.equals(simOperator, "46006") || TextUtils.equals(simOperator, "46009")) ? 3 : -3;
                }
                return 2;
            }
            return 1;
        } catch (Throwable th) {
            f1.b.d(th);
            return -3;
        }
    }

    @JavascriptInterface
    public void sendNetworkByWifiBridge(String str) {
        f1.b.c("mspl", "AlipayChinaMobileBridge sendNetworkSwitch params: " + str);
        if (TextUtils.isEmpty(str) || ((Context) this.f235a.get()) == null) {
            return;
        }
        this.d = "0";
        try {
            JSONObject jSONObject = new JSONObject(str);
            String string = jSONObject.getString("method");
            String string2 = jSONObject.getString("url");
            String string3 = jSONObject.getString("headers");
            String string4 = jSONObject.getString("params");
            HashMap map = new HashMap();
            JSONObject jSONObject2 = new JSONObject(string3);
            Iterator<String> itKeys = jSONObject2.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                map.put(next, jSONObject2.optString(next, ""));
            }
            e(map);
            d(string2, string, map, string4);
        } catch (Throwable th) {
            f1.b.d(th);
        }
    }
}
