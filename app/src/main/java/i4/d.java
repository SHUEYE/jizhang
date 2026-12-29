package i4;

import android.content.Context;
import android.content.ContextWrapper;
import android.content.IntentFilter;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.ledger.base.activity.BaseApplication;
import com.ledger.jz.entity.h0;
import kotlin.collections.z;
import kotlin.jvm.internal.k;
import com.ledger.jz.core.state.l;

/* JADX INFO: loaded from: classes3.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SharedPreferences f6494a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final h0 f6495b;

    public d() {
        this(BaseApplication.f1092a);
    }

    public d(ContextWrapper contextWrapper) {
        this.f6494a = contextWrapper.getSharedPreferences("jz_webdav", 0);
        this.f6495b = new h0(27);
    }

    public final boolean a() {
        boolean zEquals = "ali".equals(f());
        SharedPreferences sharedPreferences = this.f6494a;
        if (zEquals) return false;
        if (TextUtils.isEmpty(e()) || TextUtils.isEmpty(g())) {
            return false;
        }
        String string = sharedPreferences.getString("password", "");
        this.f6495b.getClass();
        return !TextUtils.isEmpty(c0.b.e(string, l.m()));
    }

    public final void b(){synchronized(z.class){z.f7231a=null;z.c=null;z.f7232b=null;}this.f6494a.edit().clear().apply();}
    public final String c() {
        if ("ali".equals(f())) return "未配置云盘";
        if (h()) {
            StringBuilder sbW2 = androidx.appcompat.app.f.w("云盘：" + BaseApplication.f1092a.getString(com.ledger.jz.R.string.backup_login_type_jgy), "\n账号：");
            sbW2.append(g());
            return sbW2.toString();
        }
        StringBuilder sbW3 = androidx.appcompat.app.f.w("云盘：" + BaseApplication.f1092a.getString(com.ledger.jz.R.string.backup_login_type_webdav), "\n地址：");
        sbW3.append(e());
        StringBuilder sbW4 = androidx.appcompat.app.f.w(sbW3.toString(), "\n账号：");
        sbW4.append(g());
        return sbW4.toString();
    }

    public final String d() {
        String strE = e();
        return (strE == null || strE.endsWith("/")) ? strE : strE.concat("/");
    }

    public final String e() {
        return this.f6494a.getString("url", "https://dav.jianguoyun.com/dav/");
    }

    public final String f() {
        return this.f6494a.getString("type", "webdav");
    }

    public final String g() {
        String string = this.f6494a.getString("account", "");
        this.f6495b.getClass();
        return c0.b.e(string, l.m());
    }

    public final boolean h() {
        return "webdav".equals(f()) && e().contains("dav.jianguoyun.com");
    }

    public final void i(String str) {
        SharedPreferences.Editor editorEdit = this.f6494a.edit();
        this.f6495b.getClass();
        editorEdit.putString("password", c0.b.f(str, l.m()));
        editorEdit.apply();
    }

    public final void j(String str) {
        SharedPreferences.Editor editorEdit = this.f6494a.edit();
        this.f6495b.getClass();
        editorEdit.putString("account", c0.b.f(str, l.m()));
        editorEdit.apply();
    }
}
