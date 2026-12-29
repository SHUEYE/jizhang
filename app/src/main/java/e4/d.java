package e4;

import android.content.SharedPreferences;
import android.text.TextUtils;
import com.alicloud.databox.opensdk.i;
import com.alicloud.databox.opensdk.io.j;
import com.alicloud.databox.opensdk.io.l;
import com.alicloud.databox.opensdk.io.n;
import com.alicloud.databox.opensdk.k;
import com.ledger.base.activity.BaseApplication;
import com.ledger.jz.main.home.f;
import com.hjq.toast.Toaster;
import kotlin.reflect.w;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public final class d implements i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6211a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f6212b;

    public /* synthetic */ d(int i10, Object obj) {
        this.f6211a = i10;
        this.f6212b = obj;
    }
    public final void accept(Object obj) {
        switch (this.f6211a) {
            case 0:
                SharedPreferences sharedPreferences = BaseApplication.f1092a.getSharedPreferences("jz_webdav", 0);
                SharedPreferences.Editor editorEdit = sharedPreferences.edit();
                editorEdit.putString("type", "ali");
                editorEdit.apply();
                JSONObject jSONObjectB = ((k) obj).f548b.b();
                String strOptString = jSONObjectB.optString("name");
                if (TextUtils.isEmpty(strOptString)) {
                    strOptString = "阿里云盘用户";
                }
                SharedPreferences.Editor editorEdit2 = sharedPreferences.edit();
                editorEdit2.putString("name", strOptString);
                editorEdit2.apply();
                String strOptString2 = jSONObjectB.optString("backup_drive_id");
                if (TextUtils.isEmpty(strOptString2)) {
                    strOptString2 = jSONObjectB.optString("default_drive_id");
                }
                SharedPreferences.Editor editorEdit3 = sharedPreferences.edit();
                editorEdit3.putString("aliyunpan_drive_id", strOptString2);
                editorEdit3.apply();
                w.t("AliyunpanHelper", "获取信息成功：" + strOptString + " " + strOptString2);
                ((f) this.f6212b).i(Boolean.TRUE);
                break;
            case 1:
                Toaster.show((CharSequence) ("获取信息失败：" + ((Exception) obj)));
                ((f) this.f6212b).i(Boolean.FALSE);
                break;
            default:
                n nVar = (n) obj;
                boolean z4 = nVar instanceof com.alicloud.databox.opensdk.io.k;
                e eVar = (e) this.f6212b;
                if (z4) {
                    String str = ((com.alicloud.databox.opensdk.io.k) nVar).f542a;
                    w.t("AliyunpanHelper", "downloadFile Completed:" + str);
                    eVar.f6214b.i(str);
                } else if (nVar instanceof j) {
                    w.L("AliyunpanHelper", "downloadFile Abort");
                    eVar.f6214b.i(null);
                } else if (nVar instanceof l) {
                    w.L("AliyunpanHelper", "downloadFile Failed:" + ((l) nVar).f543a);
                    eVar.f6214b.i(null);
                }
                break;
        }
    }
}
