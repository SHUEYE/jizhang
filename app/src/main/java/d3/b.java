package d3;

import android.app.Application;
import kotlin.reflect.w;

/**
 * Analytics & crash-reporting facade neutralized for the open-source edition.
 * Third-party Umeng & Bugly SDKs and native libraries have been removed.
 */
public abstract class b {

    public static void a(String str) {
        // No-op in open-source edition (no telemetry).
    }

    public static void b(String str, String str2, String str3) {
        // No-op in open-source edition (no telemetry).
    }

    public static String c(String str) {
        return null;
    }

    public static void d(Application application) {
        // No-op in open-source edition (Umeng & Bugly removed).
    }

    public static void e(String str) {
        f(new Exception(str));
    }

    public static void f(Throwable th) {
        w.x("【异常】" + th);
    }
}
