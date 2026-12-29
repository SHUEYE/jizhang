package c8;

import android.text.TextUtils;
import android.util.Log;
import com.tencent.cloud.qcloudasrsdk.onesentence.common.QCloudSourceType;
import java.util.TreeMap;
import java.util.concurrent.ExecutorService;

/* JADX INFO: loaded from: classes4.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f340a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f341b;
    public long c;
    public long d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f342e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f343f;
    public String g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f344h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public String f345i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Integer f346j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Integer f347k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public String f348l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public QCloudSourceType f349m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public String f350n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public String f351o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f352p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f353q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public byte[] f354r;

    public final TreeMap a() {
        TreeMap treeMap = new TreeMap();
        treeMap.put("ProjectId", this.f346j);
        treeMap.put("SubServiceType", this.f347k);
        treeMap.put("EngSerViceType", this.f348l);
        treeMap.put("SourceType", Integer.valueOf(this.f349m.getSource()));
        treeMap.put("VoiceFormat", this.f350n);
        treeMap.put("UsrAudioKey", this.f351o);
        treeMap.put("ConvertNumMode", Integer.valueOf(this.f352p));
        treeMap.put("FilterDirty", 0);
        treeMap.put("FilterModal", 0);
        treeMap.put("FilterPunc", Integer.valueOf(this.f353q));
        treeMap.put("ReinforceHotword", 0);
        if (!TextUtils.isEmpty(null)) {
            treeMap.put("HotwordId", null);
        }
        QCloudSourceType qCloudSourceType = this.f349m;
        if (qCloudSourceType == QCloudSourceType.QCloudSourceTypeUrl) {
            treeMap.put("Url", null);
            return treeMap;
        }
        if (qCloudSourceType != QCloudSourceType.QCloudSourceTypeData) {
            return null;
        }
        try {
            treeMap.put("Data", android.util.Base64.encodeToString(this.f354r, 2));
            treeMap.put("DataLen", new Integer(this.f354r.length));
            return treeMap;
        } catch (Exception e2) {
            Log.getStackTraceString(e2);
            return treeMap;
        }
    }
}
