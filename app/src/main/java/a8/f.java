package a8;

import android.app.Activity;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;
import androidx.core.content.ContextCompat;
import com.cxincx.jz.entity.j0;
import com.hjq.permissions.Permission;
import com.tencent.cloud.qcloudasrsdk.onesentence.common.QCloudSourceType;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.concurrent.ExecutorService;
import com.cxincx.jz.core.util.g;

/* JADX INFO: loaded from: classes4.dex */
public final class f extends a {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final /* synthetic */ int f53k = 0;
    public l5.a d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public j0 f54e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public c4.b f55f;
    public Object g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public c8.a f56h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public long f57i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public String f58j;

    static {
        new SimpleDateFormat("yyyyMMddHHmmss");
    }

    public final void c(String str, Exception exc) {
        if (this.d != null) {
            if (Looper.getMainLooper().getThread() != Thread.currentThread()) {
                b.a().post(new e(this, str, exc));
                return;
            }
            this.d.n(str);
            if (this.g != null) {
                // dead ASR callback
            }
        }
    }

    public final void d() {
        String strQ;
        Activity activity = (Activity) this.c;
        File externalFilesDir = activity.getExternalFilesDir(null);
        if (externalFilesDir != null) {
            StringBuilder sb = new StringBuilder();
            sb.append(externalFilesDir);
            strQ = androidx.appcompat.app.f.q(sb, File.separator, "recordmp3");
        } else {
            strQ = "";
        }
        if (TextUtils.isEmpty(strQ)) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(activity.getFilesDir());
            strQ = androidx.appcompat.app.f.q(sb2, File.separator, "recordmp3");
        }
        File file = new File(strQ);
        if (!file.exists()) {
            file.mkdirs();
        }
        this.f58j = androidx.appcompat.app.f.n(strQ, new SimpleDateFormat("yyyyMMddHHmmss").format(Long.valueOf(System.currentTimeMillis())), ".pcm");
        file.getAbsolutePath();
        String str = File.separator;
    }

    public final void e(c8.a aVar) {
        aVar.f342e = (String) this.f44a;
        aVar.f343f = (String) this.f45b;
        System.out.println("before recognize thread id:" + Thread.currentThread().getId() + " name:" + Thread.currentThread().getName());
        try {
            aVar.c = (System.currentTimeMillis() / 1000) + this.f57i;
            this.f54e.getClass();
            j0.p(aVar);
            c8.b bVar = new c8.b();
            bVar.f355a = aVar;
            bVar.f356b = this;
            System.currentTimeMillis();
            bVar.execute(new String[0]);
        } catch (Exception e2) {
            throw e2;
        }
    }

    public final void f(String str, byte[] bArr) {
        try {
            c8.a aVar = this.f56h;
            aVar.f354r = bArr;
            aVar.f350n = "pcm";
            aVar.f349m = QCloudSourceType.QCloudSourceTypeData;
            aVar.f348l = str;
            e(aVar);
        } catch (Exception e2) {
            throw new RuntimeException(e2);
        }
    }

    public final void g() {
        FileInputStream fileInputStream = null;
        try {
            fileInputStream = new FileInputStream(new File(this.f58j));
            byte[] bArr = new byte[fileInputStream.available()];
            if (fileInputStream.read(bArr) != 0) {
                f(this.f56h.f348l, bArr);
            } else {
                c("音频数据为空，请检查录音设备是否正常", new Exception("音频数据为空，请检查录音设备是否正常"));
            }
        } catch (Exception e2) {
            Log.getStackTraceString(e2);
        } finally {
            if (fileInputStream != null) {
                try {
                    fileInputStream.close();
                } catch (IOException e5) {
                    Log.getStackTraceString(e5);
                }
            }
        }
    }

    public final void h() {
        try {
            d();
            if (ContextCompat.checkSelfPermission((Activity) this.c, Permission.RECORD_AUDIO) != 0) {
                l5.a aVar = this.d;
                aVar.n("");
            } else {
                c4.b bVar = this.f55f;
                ((Handler) bVar.c).post(new Runnable() {
                    @Override
                    public void run() {
                    }
                });
            }
        } catch (Exception e2) {
            Log.getStackTraceString(e2);
        }
    }
}
