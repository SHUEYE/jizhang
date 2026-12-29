package c0;

import a6.n;
import android.animation.TimeInterpolator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Shader;
import android.os.Build;
import android.os.Environment;
import android.text.TextUtils;
import android.util.Base64;
import android.util.TypedValue;
import android.view.animation.AnimationUtils;
import android.view.animation.PathInterpolator;
import androidx.appcompat.app.f;
import androidx.core.graphics.PathParser;
import androidx.dynamicanimation.animation.SpringForce;
import com.cxincx.jz.core.db.q;
import com.cxincx.jz.base.XXBaseActivity;
import com.cxincx.jz.detail.DetailRefundActivity;
import com.cxincx.jz.detail.DetailRefundListActivity;
import com.cxincx.jz.detail.search.vm.RefundParams;
import com.cxincx.jz.detail.vm.DetailRefundModel;
import com.cxincx.jz.entity.DetailEntity;
import com.cxincx.jz.entity.h0;
import com.cxincx.jz.entity.j0;
import com.hjq.toast.Toaster;
import e0.c;
import java.io.File;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import kotlin.reflect.w;

/* JADX INFO: loaded from: classes3.dex */
public abstract class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static a f287a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static boolean f288b;
    public static boolean c;
    public static boolean d;

    public static a a() {
        return null;
    }

    public static String b(String str) {
        try {
            return (String) Class.forName("android.os.SystemProperties").getDeclaredMethod("get", String.class).invoke(null, str);
        } catch (Throwable unused) {
            return "";
        }
    }

    public static void c() {
        if (f287a != null || f288b) {
            return;
        }
        synchronized (b.class) {
            try {
                if (f287a == null && !f288b) {
                    f287a = a();
                    f288b = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static BitmapShader d(int i10) {
        int iMax = Math.max(8, (i10 / 2) * 2);
        Paint paint = (Paint) k().f7596b;
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(iMax, iMax, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        int iRound = Math.round(iMax / 2.0f);
        for (int i11 = 0; i11 < 2; i11++) {
            int i12 = 0;
            while (i12 < 2) {
                if ((i11 + i12) % 2 == 0) {
                    paint.setColor(-1);
                } else {
                    paint.setColor(-3092272);
                }
                int i13 = i12 + 1;
                canvas.drawRect(i11 * iRound, i12 * iRound, (i11 + 1) * iRound, i13 * iRound, paint);
                i12 = i13;
            }
        }
        Shader.TileMode tileMode = Shader.TileMode.REPEAT;
        return new BitmapShader(bitmapCreateBitmap, tileMode, tileMode);
    }

    public static String e(String str, String str2) {
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            try {
                SecretKeySpec secretKeySpec = new SecretKeySpec(str2.getBytes(), "AES");
                Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
                Charset charset = StandardCharsets.UTF_8;
                cipher.init(2, secretKeySpec, new IvParameterSpec(str2.getBytes(charset)));
                return new String(cipher.doFinal(Base64.decode(str.getBytes(), 2)), charset);
            } catch (Exception e2) {
                w.x(e2.toString());
            }
        }
        return null;
    }

    public static String f(String str, String str2) {
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            try {
                SecretKeySpec secretKeySpec = new SecretKeySpec(str2.getBytes(), "AES");
                Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
                Charset charset = StandardCharsets.UTF_8;
                byte[] bytes = str.getBytes(charset);
                cipher.init(1, secretKeySpec, new IvParameterSpec(str2.getBytes(charset)));
                return new String(Base64.encode(cipher.doFinal(bytes), 2));
            } catch (Exception e2) {
                w.x(e2.toString());
            }
        }
        return null;
    }

    public static String g() {
        StringBuilder sb = new StringBuilder();
        sb.append(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DCIM).getAbsolutePath());
        return f.q(sb, File.separator, "Camera");
    }

    public static String h() {
        StringBuilder sb = new StringBuilder();
        File externalStorageDirectory = Environment.getExternalStorageDirectory();
        sb.append(externalStorageDirectory == null ? "/sdcard" : externalStorageDirectory.getAbsolutePath());
        return f.q(sb, File.separator, "Documents");
    }

    public static float i(int i10, String[] strArr) {
        float f3 = Float.parseFloat(strArr[i10]);
        if (f3 >= 0.0f && f3 <= 1.0f) {
            return f3;
        }
        throw new IllegalArgumentException("Motion easing control point value must be between 0 and 1; instead got: " + f3);
    }

    public static boolean j(String str, String str2) {
        return str.startsWith(str2.concat("(")) && str.endsWith(")");
    }

    public static l5.a k() {
        l5.a aVar = new l5.a(17, false);
        aVar.f7596b = new Paint(1);
        return aVar;
    }

    private static TypedValue resolveAttr(Context context, int i10) {
        TypedValue tv = new TypedValue();
        return context.getTheme().resolveAttribute(i10, tv, true) ? tv : null;
    }

    public static int l(Context context, int i10, int i11) {
        TypedValue typedValueA = resolveAttr(context, i10);
        return (typedValueA == null || typedValueA.type != 16) ? i11 : typedValueA.data;
    }

    public static TimeInterpolator m(Context context, int i10, TimeInterpolator timeInterpolator) {
        TypedValue typedValue = new TypedValue();
        if (!context.getTheme().resolveAttribute(i10, typedValue, true)) {
            return timeInterpolator;
        }
        if (typedValue.type != 3) {
            throw new IllegalArgumentException("Motion easing theme attribute must be an @interpolator resource for ?attr/motionEasing*Interpolator attributes or a string for ?attr/motionEasing* attributes.");
        }
        String strValueOf = String.valueOf(typedValue.string);
        if (!j(strValueOf, "cubic-bezier") && !j(strValueOf, "path")) {
            return AnimationUtils.loadInterpolator(context, typedValue.resourceId);
        }
        if (!j(strValueOf, "cubic-bezier")) {
            if (j(strValueOf, "path")) {
                return new PathInterpolator(PathParser.createPathFromPathData(f.f(1, 5, strValueOf)));
            }
            throw new IllegalArgumentException("Invalid motion easing type: ".concat(strValueOf));
        }
        String[] strArrSplit = strValueOf.substring(13, strValueOf.length() - 1).split(",");
        if (strArrSplit.length == 4) {
            return new PathInterpolator(i(0, strArrSplit), i(1, strArrSplit), i(2, strArrSplit), i(3, strArrSplit));
        }
        throw new IllegalArgumentException("Motion easing theme attribute must have 4 control points if using bezier curve format; instead got: " + strArrSplit.length);
    }

    public static SpringForce n(Context context, int i10, int i11) {
        TypedValue typedValueA = resolveAttr(context, i10);
        TypedArray typedArrayObtainStyledAttributes = typedValueA == null ? context.obtainStyledAttributes(null, n.MaterialSpring, 0, i11) : context.obtainStyledAttributes(typedValueA.resourceId, n.MaterialSpring);
        SpringForce springForce = new SpringForce();
        try {
            float f3 = typedArrayObtainStyledAttributes.getFloat(n.MaterialSpring_stiffness, Float.MIN_VALUE);
            if (f3 == Float.MIN_VALUE) {
                throw new IllegalArgumentException("A MaterialSpring style must have stiffness value.");
            }
            float f7 = typedArrayObtainStyledAttributes.getFloat(n.MaterialSpring_damping, Float.MIN_VALUE);
            if (f7 == Float.MIN_VALUE) {
                throw new IllegalArgumentException("A MaterialSpring style must have a damping value.");
            }
            springForce.setStiffness(f3);
            springForce.setDampingRatio(f7);
            typedArrayObtainStyledAttributes.recycle();
            return springForce;
        } catch (Throwable th) {
            typedArrayObtainStyledAttributes.recycle();
            throw th;
        }
    }

    public static void o(XXBaseActivity xXBaseActivity, DetailEntity detailEntity, RefundParams refundParams) {
        if (detailEntity.h() <= 0.0d) {
            Toaster.show(com.cxincx.jz.R.string.detail_refund_amount_error);
            return;
        }
        ArrayList arrayListB = q.B(detailEntity);
        if (k0.a.C(arrayListB)) {
            xXBaseActivity.startActivity(DetailRefundListActivity.create(xXBaseActivity, detailEntity.detailType, arrayListB, detailEntity.h(), detailEntity.account.getTargetId(), detailEntity.currency, true, detailEntity.id, refundParams));
            return;
        }
        DetailRefundModel detailRefundModel = new DetailRefundModel();
        detailRefundModel.f1569f = detailEntity.currency;
        double dH = detailEntity.h();
        detailRefundModel.f1566a = dH;
        detailRefundModel.f1567b = dH;
        detailRefundModel.d = detailEntity.account.getTargetId();
        detailRefundModel.c = System.currentTimeMillis();
        xXBaseActivity.startActivity(DetailRefundActivity.create(xXBaseActivity, detailEntity.detailType, detailRefundModel, false, true, detailEntity.id, refundParams));
    }
}
