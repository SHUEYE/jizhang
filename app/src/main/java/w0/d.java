package w0;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.PackageInfo;
import android.os.Build;
import android.preference.PreferenceManager;
import android.text.TextUtils;
import android.widget.TextView;
import androidx.appcompat.app.f;
import androidx.core.provider.FontsContractCompat;
import com.alicloud.databox.opensdk.h;
import java.io.File;
import java.util.Map;
import java.util.Random;
import java.util.concurrent.TimeUnit;
import kotlin.Pair;
import kotlin.collections.z;
import kotlin.jvm.internal.k;
import kotlin.reflect.w;

/* JADX INFO: loaded from: classes3.dex */
public final class d implements h {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static volatile d f9211e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9212a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f9213b;
    public String c;
    public String d;

    public d() {
        this.f9212a = 0;
        this.c = "sdk-and-lite";
    }

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [com.cxincx.jz.account.vm.AccountChartViewModel.getLineChartData(android.content.Context, com.github.mikephil.charting.charts.LineChart):com.github.mikephil.charting.data.LineData] */
    public /* synthetic */ d(int i10) {
        this.f9212a = i10;
    }

    public d(String driveId, String fileId, String uploadId, int i10) {
        this.f9212a = i10;
        switch (i10) {
            case 4:
                k.e(driveId, "driveId");
                k.e(fileId, "fileId");
                k.e(uploadId, "uploadId");
                this.f9213b = driveId;
                this.c = fileId;
                this.d = uploadId;
                break;
            case 5:
                k.e(driveId, "driveId");
                k.e(uploadId, "parentFileId");
                this.f9213b = driveId;
                this.c = fileId;
                this.d = uploadId;
                break;
            default:
                this.f9213b = driveId;
                this.c = fileId;
                this.d = uploadId;
                break;
        }
    }

    public static synchronized d c() {
        try {
            if (f9211e == null) {
                f9211e = new d();
            }
        } catch (Throwable th) {
            throw th;
        }
        return f9211e;
    }

    public static synchronized void e(String str) {
        f1.b.c("mspl", "setRsaPublicKey");
        if (TextUtils.isEmpty(str)) {
            return;
        }
        PreferenceManager.getDefaultSharedPreferences(a2.c.a().f13b).edit().putString("trideskey", str).apply();
        h1.a.g = str;
    }

    public static String f() {
        String hexString = Long.toHexString(System.currentTimeMillis());
        Random random = new Random();
        StringBuilder sbV = f.v(hexString);
        sbV.append(random.nextInt(9000) + 1000);
        return sbV.toString();
    }

    public static String g(Context context) {
        if (context == null) {
            return "";
        }
        try {
            StringBuilder sb = new StringBuilder("(");
            String packageName = context.getPackageName();
            PackageInfo packageInfo = context.getPackageManager().getPackageInfo(packageName, 0);
            sb.append(packageName);
            sb.append(";");
            sb.append(packageInfo.versionCode);
            sb.append(")");
            return sb.toString();
        } catch (Exception unused) {
            return "";
        }
    }
    public Map a() {
        switch (this.f9212a) {
            case 4:
                return z.k(new Pair("drive_id", this.f9213b), new Pair(FontsContractCompat.Columns.FILE_ID, this.c), new Pair("upload_id", this.d));
            default:
                return z.k(new Pair("drive_id", this.f9213b), new Pair("limit", 100), new Pair("marker", this.c), new Pair("order_by", "updated_at"), new Pair("order_direction", "DESC"), new Pair("parent_file_id", this.d), new Pair("category", null), new Pair("type", "file"), new Pair("video_thumbnail_time", null), new Pair("video_thumbnail_width", null), new Pair("image_thumbnail_width", null), new Pair("fields", "*"));
        }
    }

    public String d() {
        switch (this.f9212a) {
            case 4:
                return "adrive/v1.0/openFile/complete";
            default:
                return "adrive/v1.0/openFile/list";
        }
    }

    public String toString() {
        switch (this.f9212a) {
            case 1:
                return "updateStrategy: " + this.d + " sha256:" + this.f9213b + " sourceUrl:" + this.c;
            default:
                return super.toString();
        }
    }
}
