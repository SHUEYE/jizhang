package v0;

import android.content.Context;
import android.content.DialogInterface;
import android.content.IntentFilter;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ProviderInfo;
import android.database.Cursor;
import android.net.Uri;
import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.f;
import androidx.core.view.ViewCompat;
import com.cxincx.base.activity.BaseApplication;
import com.google.android.material.checkbox.MaterialCheckBox;
import com.google.android.material.dialog.MaterialAlertDialogBuilder;
import com.umeng.analytics.pro.cl;
import io.objectbox.EntityInfo;
import j7.d;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;

/* JADX INFO: loaded from: classes3.dex */
public final class b {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static volatile b f9147h;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9148a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f9149b;
    public Object c;
    public Object d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Object f9150e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Object f9151f;
    public Object g;

    public b() {
        this.f9148a = 0;
        this.f9149b = new ca.a("udid");
        this.c = new ca.a("oaid");
        this.f9150e = new ca.a("vaid");
        this.d = new ca.a("aaid");
        this.f9151f = new d(22, false);
    }

    public b(Context context) {
        this.f9148a = 1;
        this.f9149b = context;
    }



    public b(byte[] bArr) {
        this.f9148a = 2;
        this.f9149b = System.err;
        this.g = new ArrayList();
        this.c = Arrays.copyOf(bArr, bArr.length);
    }

    public static a a(Cursor cursor) {
        a aVar = new a();
        aVar.f9145a = null;
        aVar.f9146b = 0;
        aVar.c = System.currentTimeMillis() + 86400000;
        if (!cursor.isClosed()) {
            cursor.moveToFirst();
            int columnIndex = cursor.getColumnIndex("value");
            if (columnIndex >= 0) {
                aVar.f9145a = cursor.getString(columnIndex);
            }
            int columnIndex2 = cursor.getColumnIndex(cl.g);
            if (columnIndex2 >= 0) {
                aVar.f9146b = cursor.getInt(columnIndex2);
            }
            int columnIndex3 = cursor.getColumnIndex("expired");
            if (columnIndex3 >= 0) {
                aVar.c = cursor.getLong(columnIndex3);
            }
        }
        return aVar;
    }

    public static final b b() {
        if (f9147h == null) {
            synchronized (b.class) {
                try {
                    if (f9147h == null) {
                        f9147h = new b();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f9147h;
    }

    public boolean c(Context context, boolean z4) {
        String str = null;
        d dVar = (d) this.f9151f;
        boolean z7 = false;
        if (dVar.m() && !z4) {
            Boolean bool = (Boolean) dVar.c;
            if (bool != null) {
                return bool.booleanValue();
            }
            return false;
        }
        PackageManager packageManager = context.getPackageManager();
        if (packageManager != null) {
            ProviderInfo providerInfoResolveContentProvider = packageManager.resolveContentProvider("com.meizu.flyme.openidsdk", 0);
            Cursor cursorQuery = null;
            String str2 = (providerInfoResolveContentProvider == null || (providerInfoResolveContentProvider.applicationInfo.flags & 1) == 0) ? null : providerInfoResolveContentProvider.packageName;
            if (!TextUtils.isEmpty(str2)) {
                try {
                    PackageInfo packageInfo = packageManager.getPackageInfo(str2, 0);
                    str = packageInfo != null ? packageInfo.versionName : null;
                } catch (Exception e2) {
                    e2.printStackTrace();
                    e2.getMessage();
                }
                if (dVar.m()) {
                    if (TextUtils.isEmpty(str) ? false : TextUtils.equals((String) dVar.f6679b, str)) {
                        "use same version cache, safeVersion : ".concat(String.valueOf(str));
                        Boolean bool2 = (Boolean) dVar.c;
                        if (bool2 != null) {
                            return bool2.booleanValue();
                        }
                        return false;
                    }
                }
                dVar.f6679b = str;
                try {
                    try {
                        cursorQuery = context.getContentResolver().query(Uri.parse("content://com.meizu.flyme.openidsdk/"), null, null, new String[]{"supported"}, null);
                        if (cursorQuery == null) {
                            if (cursorQuery != null) {
                            }
                            "query support, result : ".concat(String.valueOf(z7));
                            dVar.c = Boolean.valueOf(z7);
                            return z7;
                        }
                        a aVarA = a(cursorQuery);
                        if (1000 != aVarA.f9146b || "0".equals(aVarA.f9145a)) {
                            z7 = true;
                        }
                    } catch (Exception e5) {
                        e5.getMessage();
                        if (cursorQuery != null) {
                        }
                    }
                    cursorQuery.close();
                    "query support, result : ".concat(String.valueOf(z7));
                    dVar.c = Boolean.valueOf(z7);
                    return z7;
                } catch (Throwable th) {
                    if (cursorQuery == null) {
                        throw th;
                    }
                    cursorQuery.close();
                    throw th;
                }
            }
        }
        return false;
    }

    public synchronized void d(Context context) {
    }

    public AlertDialog e() {
        Context context = (Context) this.f9149b;
        MaterialAlertDialogBuilder materialAlertDialogBuilder = new MaterialAlertDialogBuilder(context);
        if (!TextUtils.isEmpty((String) this.d)) {
            materialAlertDialogBuilder.setTitle((CharSequence) this.d);
        }
        CharSequence charSequence = (String) this.f9151f;
        if (charSequence != null) {
            materialAlertDialogBuilder.setPositiveButton(charSequence, (DialogInterface.OnClickListener) null);
        }
        if (((String[]) this.c) != null) {
            LinearLayout linearLayout = new LinearLayout(context);
            linearLayout.setOrientation(1);
            linearLayout.setPadding(f1.b.j(BaseApplication.f1092a, 20.0f), f1.b.j(BaseApplication.f1092a, 24.0f), 0, 0);
            int length = ((String[]) this.c).length;
            for (int i10 = 0; i10 < length; i10++) {
                MaterialCheckBox materialCheckBox = new MaterialCheckBox(context);
                materialCheckBox.setChecked(((boolean[]) this.f9150e)[i10]);
                materialCheckBox.setText(((String[]) this.c)[i10]);
                materialCheckBox.setTextSize(16.0f);
                materialCheckBox.setPadding(f1.b.j(BaseApplication.f1092a, 20.0f), 0, 0, 0);
                materialCheckBox.setTextColor(f6.e.b(context, a6.c.colorOnSurfaceVariant, ViewCompat.MEASURED_STATE_MASK));
                materialCheckBox.setOnCheckedChangeListener(new com.cxincx.base.widget.b(this, i10));
                linearLayout.addView(materialCheckBox);
            }
            ScrollView scrollView = new ScrollView(context);
            scrollView.addView(linearLayout);
            materialAlertDialogBuilder.setView((View) scrollView);
        }
        return materialAlertDialogBuilder.create();
    }

    public void f(EntityInfo entityInfo) {
        ((ArrayList) this.g).add(entityInfo);
    }

    public a0.d g() {
        return new a0.d(0);
    }

    public String toString() {
        return super.toString();
    }
}
