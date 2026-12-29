// Modified for the free edition: billing flows removed; bookkeeping and backup retained.
package w0;

import android.content.Context;
import android.os.ConditionVariable;
import android.os.Looper;
import android.text.TextUtils;
import androidx.appcompat.app.f;
import androidx.work.WorkRequest;
import com.ledger.jz.setting.cycle.m;
import com.umeng.analytics.pro.bv;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.reflect.w;
import o1.h;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public final class c {
    public static c L;
    public Boolean A;
    public Boolean B;
    public Object C;
    public Boolean D;
    public Boolean E;
    public Boolean F;
    public boolean G;
    public JSONObject H;
    public boolean I;
    public ArrayList J;
    public int K;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f9189a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f9190b;
    public String c;
    public int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f9191e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f9192f;
    public boolean g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f9193h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f9194i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f9195j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f9196k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f9197l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f9198m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f9199n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f9200o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public String f9201p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public String f9202q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f9203r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f9204s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public boolean f9205t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f9206u;
    public boolean v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public Boolean f9207w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public Boolean f9208x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public Boolean f9209y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public Boolean f9210z;

    

    


    public final JSONObject a() throws JSONException {
        JSONArray jSONArray;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("timeout", k());
        jSONObject.put("h5_port_degrade", this.f9190b);
        jSONObject.put("tbreturl", this.c);
        jSONObject.put("configQueryInterval", this.d);
        ArrayList arrayList = this.J;
        if (arrayList == null) {
            jSONArray = null;
        } else {
            JSONArray jSONArray2 = new JSONArray();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                jSONArray2.put(b.a((b) it.next()));
            }
            jSONArray = jSONArray2;
        }
        jSONObject.put("launchAppSwitch", jSONArray);
        jSONObject.put("intercept_batch", this.f9191e);
        jSONObject.put("deg_log_mcgw", this.g);
        jSONObject.put("deg_start_srv_first", this.f9193h);
        jSONObject.put("prev_jump_dual", this.f9194i);
        jSONObject.put("bind_use_imp", this.f9195j);
        jSONObject.put("bind_use_allow_activity_starts", this.f9196k);
        jSONObject.put("retry_bnd_once", this.f9197l);
        jSONObject.put("skip_trans", this.f9198m);
        jSONObject.put("start_trans", this.f9199n);
        jSONObject.put("up_before_pay", this.f9200o);
        jSONObject.put("use_sc_lck_a", this.f9205t);
        jSONObject.put("lck_k", this.f9201p);
        jSONObject.put("bind_with_startActivity", this.f9202q);
        jSONObject.put("cfg_max_time", this.f9206u);
        jSONObject.put("get_oa_id", this.I);
        jSONObject.put("notifyFailApp", this.v);
        jSONObject.put("enableStartActivityFallback", this.f9203r);
        jSONObject.put("enableBindExFallback", this.f9204s);
        jSONObject.put("startactivity_in_ui_thread", this.f9192f);
        jSONObject.put("ap_args", this.H);
        m.d(jSONObject, "optimize_trans_activity_degrade", this.f9207w);
        m.d(jSONObject, "register_app_degrade_2", this.f9208x);
        m.d(jSONObject, "sdk_pre_heat", this.f9210z);
        m.d(jSONObject, "external_sdk_data_degrade", this.A);
        m.d(jSONObject, "local_web_pay", this.B);
        m.d(jSONObject, "degrade_web_ua_version", this.f9209y);
        String str = null;
        if (str == null) {
            jSONObject.remove("debug_upgrade_warn");
        } else {
            jSONObject.put("debug_upgrade_warn", str);
        }
        m.d(jSONObject, "fetch_config_when_register_app", this.D);
        m.d(jSONObject, "gray_log_print_performance", this.E);
        m.d(jSONObject, "enable_china_mobile_bridge_mode", this.F);
        jSONObject.put("degrade_exit_local_web_pay_on_back", Boolean.valueOf(this.G));
        return jSONObject;
    }

    

    public final void d(JSONObject jSONObject) {
        ArrayList arrayList;
        f1.b.c("mspl", "readFromJson:" + jSONObject);
        this.f9189a = jSONObject.optInt("timeout", 10000);
        this.f9190b = jSONObject.optBoolean("h5_port_degrade", false);
        this.c = jSONObject.optString("tbreturl", "https://h5.m.taobao.com/mlapp/olist.html").trim();
        this.d = jSONObject.optInt("configQueryInterval", 10);
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("launchAppSwitch");
        if (jSONArrayOptJSONArray == null) {
            arrayList = null;
        } else {
            arrayList = new ArrayList();
            int length = jSONArrayOptJSONArray.length();
            for (int i10 = 0; i10 < length; i10++) {
                JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i10);
                b bVar = jSONObjectOptJSONObject == null ? null : new b(jSONObjectOptJSONObject.optString("pn"), jSONObjectOptJSONObject.optInt(bv.aC, 0), jSONObjectOptJSONObject.optString("pk"));
                if (bVar != null) {
                    arrayList.add(bVar);
                }
            }
        }
        this.J = arrayList;
        this.f9191e = jSONObject.optBoolean("intercept_batch", true);
        this.g = jSONObject.optBoolean("deg_log_mcgw", false);
        this.f9193h = jSONObject.optBoolean("deg_start_srv_first", true);
        this.f9194i = jSONObject.optBoolean("prev_jump_dual", true);
        this.f9195j = jSONObject.optBoolean("bind_use_imp", false);
        this.f9196k = jSONObject.optBoolean("bind_use_allow_activity_starts", true);
        this.f9197l = jSONObject.optBoolean("retry_bnd_once", false);
        this.f9198m = jSONObject.optBoolean("skip_trans", false);
        this.f9199n = jSONObject.optBoolean("start_trans", false);
        this.f9200o = jSONObject.optBoolean("up_before_pay", true);
        this.f9201p = jSONObject.optString("lck_k", "");
        this.f9205t = jSONObject.optBoolean("use_sc_lck_a", false);
        this.v = jSONObject.optBoolean("notifyFailApp", false);
        this.f9202q = jSONObject.optString("bind_with_startActivity", "");
        this.f9206u = jSONObject.optInt("cfg_max_time", 1000);
        this.I = jSONObject.optBoolean("get_oa_id", true);
        this.f9203r = jSONObject.optBoolean("enableStartActivityFallback", false);
        this.f9204s = jSONObject.optBoolean("enableBindExFallback", false);
        this.f9192f = jSONObject.optBoolean("startactivity_in_ui_thread", false);
        this.H = jSONObject.optJSONObject("ap_args");
        if (jSONObject.has("optimize_trans_activity_degrade")) {
            this.f9207w = Boolean.valueOf(jSONObject.optBoolean("optimize_trans_activity_degrade", false));
        } else {
            this.f9207w = null;
        }
        if (jSONObject.has("register_app_degrade_2")) {
            this.f9208x = Boolean.valueOf(jSONObject.optBoolean("register_app_degrade_2", false));
        } else {
            this.f9208x = null;
        }
        if (jSONObject.has("sdk_pre_heat")) {
            this.f9210z = Boolean.valueOf(jSONObject.optBoolean("sdk_pre_heat", false));
        } else {
            this.f9210z = null;
        }
        if (jSONObject.has("external_sdk_data_degrade")) {
            this.A = Boolean.valueOf(jSONObject.optBoolean("external_sdk_data_degrade", false));
        } else {
            this.A = null;
        }
        if (jSONObject.has("local_web_pay")) {
            this.B = Boolean.valueOf(jSONObject.optBoolean("local_web_pay", false));
        } else {
            this.B = null;
        }
        if (jSONObject.has("degrade_web_ua_version")) {
            this.f9209y = Boolean.valueOf(jSONObject.optBoolean("degrade_web_ua_version", false));
        } else {
            this.f9209y = null;
        }
        String strOptString = jSONObject.optString("debug_upgrade_warn", null);
        Object bVar2 = this.C;
        bVar2.getClass();
        f1.b.c("mspl", "DebugUpgradeWarnData setData:" + strOptString);
        if (!TextUtils.isEmpty(strOptString)) {
            try {
                JSONArray jSONArray = new JSONArray(strOptString);
                if (jSONArray.length() >= 3) {
                    jSONArray.getString(0);
                    jSONArray.getString(1);
                    jSONArray.getString(2);
                }
            } catch (Throwable th) {
                f1.b.d(th);
            }
        }
        if (jSONObject.has("fetch_config_when_register_app")) {
            this.D = Boolean.valueOf(jSONObject.optBoolean("fetch_config_when_register_app", false));
        } else {
            this.D = null;
        }
        if (jSONObject.has("gray_log_print_performance")) {
            this.E = Boolean.valueOf(jSONObject.optBoolean("gray_log_print_performance", false));
        } else {
            this.E = null;
        }
        if (jSONObject.has("enable_china_mobile_bridge_mode")) {
            this.F = Boolean.valueOf(jSONObject.optBoolean("enable_china_mobile_bridge_mode", false));
        } else {
            this.F = null;
        }
        this.G = jSONObject.optBoolean("degrade_exit_local_web_pay_on_back", false);
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:32:0x005a */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v0 */
    /* JADX WARN: Type inference failed for: r11v1 */
    /* JADX WARN: Type inference failed for: r11v2 */
    /* JADX WARN: Type inference failed for: r11v3, types: [int] */
    /* JADX WARN: Type inference failed for: r11v9 */
    public final boolean f(Context context, int i10) {
        boolean z4;
        boolean z7 = false;
        int i11 = -1;
        if (this.K == -1) {
            String strB = a2.c.a().b();
            if (TextUtils.isEmpty(strB)) {
                z4 = false;
            } else {
                String strReplaceAll = strB.replaceAll("=", "");
                if (strReplaceAll.length() >= 5) {
                    strReplaceAll = strReplaceAll.substring(0, 5);
                }
                int iPow = (int) Math.pow(2.0d, 6);
                int length = strReplaceAll.length();
                long j3 = 0;
                int i12 = 0;
                int i13 = length;
                while (i12 < length) {
                    int i14 = i12 + 1;
                    String strSubstring = strReplaceAll.substring(i12, i14);
                    int r11 = z7 ? 1 : 0;
                    while (true) {
                        if (r11 >= 64) {
                            r11 = z7 ? 1 : 0;
                            break;
                        }
                        if (strSubstring.equals(String.valueOf(w.f7272b[r11]))) {
                            break;
                        }
                        r11 = r11 + 1;
                    }
                    j3 += ((long) Integer.parseInt(String.valueOf((int) r11))) * ((long) Math.pow(iPow, i13 - 1));
                    i13--;
                    i12 = i14;
                    z7 = z7;
                    i11 = i11;
                }
                z4 = z7;
                i11 = (int) (j3 % WorkRequest.MIN_BACKOFF_MILLIS);
                if (i11 < 0) {
                    i11 *= -1;
                }
            }
            this.K = i11;
        } else {
            z4 = false;
        }
        if (this.K < i10) {
            return true;
        }
        return z4;
    }

    

    

    

    public final int k() {
        int i10 = this.f9189a;
        if (i10 < 1000 || i10 > 20000) {
            f1.b.c("DynCon", "time(def) = 10000");
            return 10000;
        }
        f1.b.c("DynCon", "time = " + this.f9189a);
        return this.f9189a;
    }
}
