// Modified for the free edition: billing flows removed; bookkeeping and backup retained.
package b0;

import a8.e;
import android.net.Network;
import android.text.TextUtils;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import javax.net.ssl.HttpsURLConnection;
import org.apache.log4j.Level;

/* JADX INFO: loaded from: classes3.dex */
public final class c implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Network f231a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f232b;
    public final /* synthetic */ String c;
    public final /* synthetic */ HashMap d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f233e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ e f234f;
    public final /* synthetic */ d g;

    public c(d dVar, Network network, String str, String str2, HashMap map, String str3, e eVar) {
        this.g = dVar;
        this.f231a = network;
        this.f232b = str;
        this.c = str2;
        this.d = map;
        this.f233e = str3;
        this.f234f = eVar;
    }

    /* JADX WARN: Code duplicated, block: B:39:0x00c1 A[Catch: all -> 0x00cb, TRY_LEAVE, TryCatch #6 {all -> 0x00cb, blocks: (B:37:0x00b4, B:39:0x00c1), top: B:83:0x00b4 }] */
    /* JADX WARN: Code duplicated, block: B:54:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:79:0x00cf A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:89:0x00d9 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public final void run() {
        OutputStream outputStream;
        BufferedReader bufferedReader;
        
        HttpsURLConnection httpsURLConnection;
        OutputStream outputStream2;
        d dVar = this.g;
        HashMap map = this.d;
        String str = this.c;
        StringBuilder sb = new StringBuilder();
        HttpsURLConnection httpsURLConnection2 = null;
        try {
            httpsURLConnection = (HttpsURLConnection) this.f231a.openConnection(new URL(this.f232b));
            httpsURLConnection.setRequestMethod(str.toUpperCase());
            httpsURLConnection.setConnectTimeout(Level.TRACE_INT);
            httpsURLConnection.setReadTimeout(Level.TRACE_INT);
            for (Object key : map.keySet()) {
                String str2 = String.valueOf(key);
                httpsURLConnection.setRequestProperty(str2, (String) map.get(key));
            }
            if (TextUtils.equals("POST", str.toUpperCase())) {
                outputStream2 = httpsURLConnection.getOutputStream();
                outputStream2.write(this.f233e.getBytes(StandardCharsets.UTF_8));
                outputStream2.flush();
            } else {
                outputStream2 = null;
            }
            bufferedReader = new BufferedReader(new InputStreamReader(httpsURLConnection.getInputStream()));
            String line;
            while ((line = bufferedReader.readLine()) != null) {
                sb.append(line).append("\n");
            }
            if (outputStream2 != null) {
                outputStream2.close();
            }
            bufferedReader.close();
            httpsURLConnection.disconnect();
        } catch (Throwable th) {
            f1.b.d(th);
        }
    }
}
