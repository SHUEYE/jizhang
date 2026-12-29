// Modified for the free edition: billing flows removed; bookkeeping and backup retained.
package i4;

import android.text.TextUtils;
import com.ledger.jz.setting.backup.aliyun.AliyunpanFile;
import com.ledger.jz.setting.backup.manager.QuickSyncManager$Data;
import java.io.File;
import java.util.Calendar;
import java.util.Date;
import java.util.TimeZone;
import o1.h;

/* JADX INFO: loaded from: classes3.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f6489a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f6490b;
    public final int c;
    public final String d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f6491e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f6492f;
    public Long g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f6493h;

    public a(AliyunpanFile aliyunpanFile) {
        this.g = null;
        this.f6493h = false;
        this.f6492f = aliyunpanFile.file_id;
        String str = aliyunpanFile.name;
        this.f6491e = str;
        if (str.equals("我的密钥")) {
            this.c = com.ledger.jz.R.drawable.ic_vip_active;
            this.f6489a = "历史版本记录（免费版无需授权）";
            this.d = str;
            this.f6490b = 0L;
            return;
        }
        Date dateL = h.l(aliyunpanFile.updated_at, "yyyy-MM-dd'T'HH:mm:ss.SSS'Z'");
        if (dateL != null) {
            Calendar calendar = Calendar.getInstance();
            calendar.setTime(dateL);
            calendar.add(14, TimeZone.getDefault().getRawOffset());
            this.f6490b = calendar.getTimeInMillis();
        } else {
            this.f6490b = 0L;
        }
        this.d = a(str);
        this.f6489a = b(this.f6490b, aliyunpanFile.size, str);
        this.c = com.ledger.jz.R.drawable.ic_file_cloud;
    }

    public a(QuickSyncManager$Data quickSyncManager$Data) {
        this.g = null;
        this.f6493h = false;
        this.f6492f = quickSyncManager$Data.id;
        long j3 = quickSyncManager$Data.time;
        this.f6490b = j3;
        this.f6489a = null;
        this.d = null;
        this.f6491e = null;
        this.c = 0;
        this.g = Long.valueOf(j3);
    }

    public a(f8.a aVar) {
        this.g = null;
        this.f6493h = false;
        String strA = aVar.a();
        this.f6492f = strA;
        this.f6491e = strA;
        if (aVar.a() != null && aVar.a().equals("我的密钥")) {
            this.c = com.ledger.jz.R.drawable.ic_vip_active;
            this.f6489a = "历史版本记录（免费版无需授权）";
            this.d = aVar.a();
            this.f6490b = 0L;
            return;
        }
        c4.b bVar = aVar.f6281b;
        Date date = (Date) bVar.f333b;
        if (date != null) {
            this.f6490b = date.getTime();
        } else {
            this.f6490b = 0L;
        }
        Long l7 = (Long) bVar.d;
        long jLongValue = l7 != null ? l7.longValue() : 0L;
        this.d = a(strA);
        this.f6489a = b(this.f6490b, jLongValue, strA);
        this.c = com.ledger.jz.R.drawable.ic_file_cloud;
    }

    public a(com.thegrizzlylabs.sardineandroid.DavResource res) {
        this.g = null;
        this.f6493h = false;
        String strA = res.getName();
        this.f6492f = strA;
        this.f6491e = strA;
        if ("我的密钥".equals(strA)) {
            this.c = com.ledger.jz.R.drawable.ic_vip_active;
            this.f6489a = "历史版本记录（免费版无需授权）";
            this.d = strA;
            this.f6490b = 0L;
            return;
        }
        Date date = res.getModified();
        this.f6490b = date != null ? date.getTime() : 0L;
        Long l7 = res.getContentLength();
        long jLongValue = l7 != null ? l7.longValue() : 0L;
        this.d = a(strA);
        this.f6489a = b(this.f6490b, jLongValue, strA);
        this.c = com.ledger.jz.R.drawable.ic_file_cloud;
    }

    public a(File file) {
        this.g = null;
        this.f6493h = false;
        this.f6492f = file.getPath();
        String name = file.getName();
        this.f6491e = name;
        if (name.equals("我的密钥")) {
            this.c = com.ledger.jz.R.drawable.ic_vip_active;
            this.f6489a = "历史版本记录（免费版无需授权）";
            this.d = name;
            this.f6490b = 0L;
            return;
        }
        long jLastModified = file.lastModified();
        this.f6490b = jLastModified;
        this.d = a(name);
        this.f6489a = b(jLastModified, file.length(), name);
        this.c = com.ledger.jz.R.drawable.ic_backup_file;
    }

    public static String a(String str) {
        if (str == null) {
            return "文件名未知";
        }
        String strReplace = str.replace("_自动备份", "").replace(".lch", "");
        String[] strArrSplit = strReplace.split("_");
        if (strArrSplit.length < 5 || !strArrSplit[strArrSplit.length - 1].startsWith("d")) {
            return strReplace;
        }
        return strReplace.replaceAll("_" + strArrSplit[strArrSplit.length - 1], "");
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0075  */
    public final String b(long j3, long j4, String str) {
        String str2;
        String strReplaceAll;
        if (j3 <= 0) {
            str2 = "备份时间未知";
        } else {
            str2 = h.h(j3, false, false, false) + " " + h.n(j3);
        }
        if (str != null) {
            String[] strArrSplit = str.replace("_自动备份", "").replace(".lch", "").split("_");
            if (strArrSplit.length < 5 || !strArrSplit[strArrSplit.length - 1].startsWith("d")) {
                strReplaceAll = null;
            } else {
                strReplaceAll = strArrSplit[strArrSplit.length - 1].replaceAll("d", "");
                if (strReplaceAll.contains("b")) {
                    strReplaceAll = strReplaceAll.substring(0, strReplaceAll.indexOf("b"));
                }
                if (TextUtils.isDigitsOnly(strReplaceAll)) {
                    this.f6493h = "0".equals(strReplaceAll);
                } else {
                    strReplaceAll = null;
                }
            }
        } else {
            strReplaceAll = null;
        }
        if (strReplaceAll == null) {
            StringBuilder sbW = androidx.appcompat.app.f.w(str2, "，");
            sbW.append(com.ledger.jz.utils.b.j(j4));
            return sbW.toString();
        }
        StringBuilder sbW2 = androidx.appcompat.app.f.w(str2, "，");
        sbW2.append(com.ledger.jz.utils.b.j(j4));
        sbW2.append("，");
        sbW2.append(strReplaceAll);
        sbW2.append(" 笔明细");
        return sbW2.toString();
    }
}
