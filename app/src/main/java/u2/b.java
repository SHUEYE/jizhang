package u2;

import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.util.DisplayMetrics;
import android.view.View;
import androidx.appcompat.app.AppCompatDelegate;
import androidx.core.view.ViewCompat;
import androidx.core.widget.NestedScrollView;
import androidx.recyclerview.widget.RecyclerView;
import com.cxincx.base.activity.BaseApplication;
import kotlin.reflect.w;

/* JADX INFO: loaded from: classes3.dex */
public abstract class b {
    public static void a(int i10, View view) {
        ViewCompat.setOnApplyWindowInsetsListener(view, new a(i10, 0, view));
    }

    public static void b(int i10, View view) {
        if (view instanceof RecyclerView) {
            ((RecyclerView) view).setClipToPadding(false);
        } else if (view instanceof NestedScrollView) {
            ((NestedScrollView) view).setClipToPadding(false);
        }
        ViewCompat.setOnApplyWindowInsetsListener(view, new a(i10, 1, view));
    }

    public static int c(Context context) {
        float f3;
        int dimensionPixelSize;
        int identifier = context.getResources().getIdentifier("status_bar_height", "dimen", "android");
        if (identifier > 0 && (dimensionPixelSize = context.getResources().getDimensionPixelSize(identifier)) > 0) {
            return dimensionPixelSize;
        }
        w.K("getStatusBarHeight by Resource failure");
        try {
            Class<?> cls = Class.forName("com.android.internal.R$dimen");
            int dimensionPixelSize2 = context.getResources().getDimensionPixelSize(Integer.parseInt(cls.getField("status_bar_height").get(cls.newInstance()).toString()));
            if (dimensionPixelSize2 > 0) {
                return dimensionPixelSize2;
            }
        } catch (Exception unused) {
        }
        w.K("getStatusBarHeight by PrivateApi failure");
        DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
        float f7 = displayMetrics.density;
        int i10 = displayMetrics.heightPixels;
        if (i10 >= 1440) {
            f3 = 32.0f;
        } else if (i10 >= 1080) {
            f3 = 27.0f;
        } else {
            f3 = i10 <= 480 ? 19.0f : 24.0f;
        }
        return Math.round(f3 * f7);
    }

    public static boolean d() {
        int defaultNightMode = AppCompatDelegate.getDefaultNightMode();
        return defaultNightMode == 2 || (defaultNightMode != 1 && (BaseApplication.f1092a.getResources().getConfiguration().uiMode & 48) == 32);
    }

    public static boolean e(Context context, float f3) {
        Resources resources = context.getResources();
        Configuration configuration = resources.getConfiguration();
        if (Math.abs(configuration.fontScale - f3) < 0.01f) {
            return false;
        }
        try {
            configuration.fontScale = f3;
            resources.updateConfiguration(configuration, resources.getDisplayMetrics());
            StringBuilder sb = new StringBuilder("setFontScale ");
            sb.append(f3);
            sb.append(context instanceof Activity ? " activity" : " application");
            w.E(sb.toString());
            return true;
        } catch (Exception e2) {
            w.H(e2);
            return false;
        }
    }
}
