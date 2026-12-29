package k5;

import android.appwidget.AppWidgetManager;
import android.content.Context;
import com.cxincx.jz.core.db.q;
import com.cxincx.jz.entity.ConfigEntity;
import com.cxincx.jz.widget.appwidget.AppWidget;
import com.cxincx.jz.widget.appwidget.AppWidget2;

/* JADX INFO: loaded from: classes3.dex */
public final class c extends com.cxincx.jz.core.db.a {
    public final /* synthetic */ ConfigEntity.DataConfig d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int[] f7184e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Context f7185f;
    public final /* synthetic */ AppWidgetManager g;

    public c(ConfigEntity.DataConfig dataConfig, int[] iArr, Context context, AppWidgetManager appWidgetManager) {
        this.d = dataConfig;
        this.f7184e = iArr;
        this.f7185f = context;
        this.g = appWidgetManager;
    }
    public final Object d(Object[] objArr) {
        int i10 = AppWidget2.f2441a;
        j7.c.a("AppWidget2 initData");
        if (AppWidget.f2440a == null) {
            AppWidget.f2440a = new w0.d(3);
        }
        w0.d dVar = AppWidget.f2440a;
        ConfigEntity.DataConfig dataConfig = this.d;
        dVar.f9213b = com.cxincx.jz.utils.b.g(q.o(dataConfig.f1789a1, dataConfig.getBook()));
        AppWidget.f2440a.c = com.cxincx.jz.utils.b.g(q.o(dataConfig.f1790a2, dataConfig.getBook()));
        AppWidget.f2440a.d = com.cxincx.jz.utils.b.g(q.o(dataConfig.a3, dataConfig.getBook()));
        return null;
    }
    public final void m(Object obj) {
        for (int i10 : this.f7184e) {
            AppWidget2.c(this.f7185f, this.g, i10, this.d, true);
        }
    }
}
