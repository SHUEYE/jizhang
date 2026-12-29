package k5;

import android.R;
import android.appwidget.AppWidgetManager;
import android.content.Context;
import android.os.Bundle;
import android.widget.RemoteViews;
import com.cxincx.jz.core.db.q;
import com.cxincx.base.activity.BaseApplication;
import com.cxincx.jz.entity.ConfigEntity;
import com.cxincx.jz.widget.appwidget.BaseAppWidget;
import com.cxincx.jz.widget.appwidget.MiuiWidget;

/* JADX INFO: loaded from: classes3.dex */
public final class e extends com.cxincx.jz.core.db.a {
    public final /* synthetic */ ConfigEntity.DataConfig d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int[] f7186e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Context f7187f;
    public final /* synthetic */ AppWidgetManager g;

    public e(ConfigEntity.DataConfig dataConfig, int[] iArr, Context context, AppWidgetManager appWidgetManager) {
        this.d = dataConfig;
        this.f7186e = iArr;
        this.f7187f = context;
        this.g = appWidgetManager;
    }
    public final Object d(Object[] objArr) {
        w0.d dVar = MiuiWidget.f2442a;
        j7.c.a("MIUIWidget initData");
        if (MiuiWidget.f2442a == null) {
            MiuiWidget.f2442a = new w0.d(3);
        }
        w0.d dVar2 = MiuiWidget.f2442a;
        ConfigEntity.DataConfig dataConfig = this.d;
        dVar2.f9213b = com.cxincx.jz.utils.b.g(q.o(dataConfig.f1789a1, dataConfig.getBook()));
        MiuiWidget.f2442a.c = com.cxincx.jz.utils.b.g(q.o(dataConfig.f1790a2, dataConfig.getBook()));
        MiuiWidget.f2442a.d = com.cxincx.jz.utils.b.g(q.o(dataConfig.a3, dataConfig.getBook()));
        if (MiuiWidget.f2443b != -1) {
            return null;
        }
        MiuiWidget.b();
        return null;
    }
    public final void m(Object obj) {
        for (int i10 : this.f7186e) {
            w0.d dVar = MiuiWidget.f2442a;
            j7.c.a("MIUIWidget updateView id:" + i10 + " true");
            int i11 = MiuiWidget.f2443b;
            AppWidgetManager appWidgetManager = this.g;
            if (i11 == 1) {
                Bundle appWidgetOptions = appWidgetManager.getAppWidgetOptions(i10);
                appWidgetOptions.putString("miuiEditUri", "jz://com.cxincx.jz/setting/MiuiWidgetDataSettingActivity");
                appWidgetManager.updateAppWidgetOptions(i10, appWidgetOptions);
            }
            Context context = this.f7187f;
            RemoteViews remoteViews = new RemoteViews(context.getPackageName(), com.cxincx.jz.R.layout.miui_widget_layout);
            int i12 = com.cxincx.jz.R.id.tv_book;
            ConfigEntity.DataConfig dataConfig = this.d;
            remoteViews.setTextViewText(i12, dataConfig.getBookEntity().name);
            if (MiuiWidget.f2443b == 0 && f1.b.o() && !dataConfig.match) {
                remoteViews.setViewPadding(R.id.background, 0, 0, 0, f1.b.j(BaseApplication.f1092a, 40.0f));
            } else {
                remoteViews.setViewPadding(R.id.background, 0, 0, 0, 0);
            }
            if (MiuiWidget.f2442a != null) {
                remoteViews.setViewVisibility(com.cxincx.jz.R.id.tv_left_title, 0);
                remoteViews.setViewVisibility(com.cxincx.jz.R.id.tv_center_title, 0);
                remoteViews.setViewVisibility(com.cxincx.jz.R.id.layout_left_value, 0);
                remoteViews.setViewVisibility(com.cxincx.jz.R.id.layout_center_value, 0);
                remoteViews.setViewVisibility(com.cxincx.jz.R.id.empty1, 8);
                remoteViews.setViewVisibility(com.cxincx.jz.R.id.empty2, 8);
                MiuiWidget.c(remoteViews, com.cxincx.jz.R.id.tv_left_value, com.cxincx.jz.R.id.tv_left_value2, MiuiWidget.f2442a.f9213b);
                MiuiWidget.c(remoteViews, com.cxincx.jz.R.id.tv_center_value, com.cxincx.jz.R.id.tv_center_value2, MiuiWidget.f2442a.c);
                remoteViews.setTextViewText(com.cxincx.jz.R.id.tv_left_title, dataConfig.getA1Name());
                remoteViews.setTextViewText(com.cxincx.jz.R.id.tv_center_title, dataConfig.getA2Name());
            } else {
                remoteViews.setViewVisibility(com.cxincx.jz.R.id.tv_left_title, 8);
                remoteViews.setViewVisibility(com.cxincx.jz.R.id.tv_center_title, 8);
                remoteViews.setViewVisibility(com.cxincx.jz.R.id.layout_left_value, 8);
                remoteViews.setViewVisibility(com.cxincx.jz.R.id.layout_center_value, 8);
                remoteViews.setViewVisibility(com.cxincx.jz.R.id.empty1, 0);
                remoteViews.setViewVisibility(com.cxincx.jz.R.id.empty2, 0);
            }
            BaseAppWidget.a(context, dataConfig, remoteViews);
            appWidgetManager.updateAppWidget(i10, remoteViews);
        }
    }
}
