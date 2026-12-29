package c8;

import a8.f;
import android.os.AsyncTask;
import android.util.Log;
import com.google.gson.Gson;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.charset.Charset;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Iterator;
import java.util.Map;
import java.util.TimeZone;
import java.util.TreeMap;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;

/* JADX INFO: loaded from: classes4.dex */
public final class b extends AsyncTask {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public a f355a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public f f356b;

    @Override
    protected Object doInBackground(Object... objs) {
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:45:0x0322  */
    /* JADX WARN: Code duplicated, block: B:50:0x0350  */
    public final void onCancelled() {
        super.onCancelled();
    }
    public final void onCancelled(Object obj) {
        super.onCancelled((c) obj);
    }
    public final void onPostExecute(Object obj) {
        c cVar = (c) obj;
        super.onPostExecute(cVar);
        f fVar = this.f356b;
        if (fVar != null) {
            fVar.c(cVar.f357a, cVar.f358b);
        }
    }
}
