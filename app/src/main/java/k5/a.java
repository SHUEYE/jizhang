package k5;

import android.appwidget.AppWidgetManager;
import android.content.ComponentName;
import android.content.Intent;
import com.cxincx.base.activity.BaseApplication;
import com.cxincx.jz.widget.appwidget.AppWidget;
import com.cxincx.jz.widget.appwidget.AppWidget2;
import com.cxincx.jz.widget.appwidget.MiuiWidget;
import com.cxincx.jz.widget.appwidget.MiuiWidget2;
import kotlin.reflect.w;

/* JADX INFO: loaded from: classes3.dex */
public final class a implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean f7180a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f7181b;

    public a(boolean z4, boolean z7) {
        this.f7180a = z4;
        this.f7181b = z7;
    }
    public final void run() {
        w.E("AppWidget update");
        BaseApplication baseApplication = BaseApplication.f1092a;
        if (this.f7180a) {
            baseApplication.sendBroadcast(new Intent((com.cxincx.jz.BuildConfig.APPLICATION_ID + ".auto.action.UPDATE")));
        }
        try {
            AppWidgetManager appWidgetManager = AppWidgetManager.getInstance(baseApplication);
            int[] appWidgetIds = appWidgetManager.getAppWidgetIds(new ComponentName(baseApplication, (Class<?>) AppWidget.class));
            int length = appWidgetIds.length;
            boolean z4 = this.f7181b;
            if (length > 0) {
                AppWidget.d(baseApplication, appWidgetManager, appWidgetIds, z4);
            }
            int i10 = AppWidget2.f2441a;
            int[] appWidgetIds2 = appWidgetManager.getAppWidgetIds(new ComponentName(baseApplication, (Class<?>) AppWidget2.class));
            if (appWidgetIds2.length > 0) {
                AppWidget2.b(baseApplication, appWidgetManager, appWidgetIds2, z4);
            }
            w0.d dVar = MiuiWidget.f2442a;
            int[] appWidgetIds3 = appWidgetManager.getAppWidgetIds(new ComponentName(baseApplication, (Class<?>) MiuiWidget.class));
            if (appWidgetIds3.length > 0) {
                new e(d.a(), appWidgetIds3, baseApplication, appWidgetManager).f(new Void[0]);
            }
            int i11 = MiuiWidget2.f2444a;
            int[] appWidgetIds4 = appWidgetManager.getAppWidgetIds(new ComponentName(baseApplication, (Class<?>) MiuiWidget2.class));
            if (appWidgetIds4.length > 0) {
                new f(d.a(), appWidgetIds4, baseApplication, appWidgetManager).f(new Void[0]);
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }
}
