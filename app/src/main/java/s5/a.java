// Modified for the free edition: billing flows removed; bookkeeping and backup retained.
package s5;

import android.content.ContentResolver;
import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.os.ParcelFileDescriptor;
import android.text.TextUtils;
import android.widget.EditText;
import androidx.core.provider.FontsContractCompat;
import com.bumptech.glide.load.resource.gif.GifDrawable;
import com.ledger.base.activity.BaseApplication;
import com.ledger.jz.detail.l0;
import com.ledger.jz.entity.ConfigEntity;
import com.ledger.jz.entity.DetailEntity;
import com.ledger.jz.entity.DetailEntity_;
import com.ledger.jz.entity.j0;

import com.ledger.jz.z.vm.VipSecretModel;
import com.umeng.analytics.pro.cl;
import com.umeng.commonsdk.UMConfigure;
import io.objectbox.Property;
import io.objectbox.query.Query;
import io.objectbox.query.QueryBuilder;
import j7.c;
import java.io.File;
import java.io.InputStream;
import java.net.URL;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.collections.z;
import o1.h;
import org.json.JSONObject;
import com.ledger.jz.core.util.g;
import com.ledger.jz.core.state.d;

/* JADX INFO: loaded from: classes3.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8974a;

    /* JADX DEBUG: Marked for inline */
    
    public /* synthetic */ a(int i10) {
        this.f8974a = i10;
    }

    

    

    public static boolean a() {
        String[] strArr = {"/system/bin/", "/system/xbin/", "/system/sbin/", "/sbin/", "/vendor/bin/"};
        for (int i10 = 0; i10 < 5; i10++) {
            try {
                if (new File(strArr[i10] + "su").exists()) {
                    return true;
                }
            } catch (Exception unused) {
            }
        }
        return false;
    }

    public static boolean b() { return true; }

    public static boolean c() { return true; }

    public static void d() {
        c.a("clearCacheOrder");
        h1.a.y(BaseApplication.f1092a, "jz_config", "order");
    }

    public static int e(Comparable comparable, Comparable comparable2) {
        if (comparable == comparable2) {
            return 0;
        }
        if (comparable == null) {
            return -1;
        }
        if (comparable2 == null) {
            return 1;
        }
        return comparable.compareTo(comparable2);
    }


    public static float g(float f3, float f7, float f10, float f11) {
        return (float) Math.hypot(f10 - f3, f11 - f7);
    }

    public static float h(float f3, float f7, float f10, float f11) {
        float fG = g(f3, f7, 0.0f, 0.0f);
        float fG2 = g(f3, f7, f10, 0.0f);
        float fG3 = g(f3, f7, f10, f11);
        float fG4 = g(f3, f7, 0.0f, f11);
        if (fG > fG2 && fG > fG3 && fG > fG4) {
            return fG;
        }
        if (fG2 <= fG3 || fG2 <= fG4) {
            return fG3 > fG4 ? fG3 : fG4;
        }
        return fG2;
    }

    public static int i() {
        return q(10, -10);
    }

    public static int j() {
        int i10;
        int i11;
        if (d.A) {
            i10 = 50;
            i11 = -50;
        } else {
            i10 = 30;
            i11 = -30;
        }
        return q(i10, i11);
    }

    public static int k() {
        return q(10, -10);
    }

    

    public static int m() {
        return q(5, -5);
    }

    public static int n() {
        return q(10, -10);
    }

    public static int o() {
        return q(3, -3);
    }

    public static int p() {
        return q(5, -5);
    }

    public static int q(int i10, int i11) { return Integer.MAX_VALUE; }

    public static int r() {
        return q(30, -30);
    }

    public static boolean s(EditText editText) {
        return editText.getInputType() != 0;
    }

    

    public static float u(float f3, float f7, float f10) {
        return (f10 * f7) + ((1.0f - f10) * f3);
    }

    

    

    

    

    
}
