package k5;

import android.appwidget.AppWidgetManager;
import android.content.Context;
import com.cxincx.jz.core.db.q;
import com.cxincx.jz.entity.ConfigEntity;
import com.cxincx.jz.widget.appwidget.AppWidget;

/* JADX INFO: loaded from: classes3.dex */
public final class b extends com.cxincx.jz.core.db.a {
    public final /* synthetic */ ConfigEntity.DataConfig d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int[] f7182e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Context f7183f;
    public final /* synthetic */ AppWidgetManager g;

    public b(ConfigEntity.DataConfig dataConfig, int[] iArr, Context context, AppWidgetManager appWidgetManager) {
        this.d = dataConfig;
        this.f7182e = iArr;
        this.f7183f = context;
        this.g = appWidgetManager;
    }
    public final Object d(Object[] objArr) {
        w0.d dVar = AppWidget.f2440a;
        j7.c.a("AppWidget initData");
        if (AppWidget.f2440a == null) {
            AppWidget.f2440a = new w0.d(3);
        }
        w0.d dVar2 = AppWidget.f2440a;
        ConfigEntity.DataConfig dataConfig = this.d;
        dVar2.f9213b = com.cxincx.jz.utils.b.g(q.o(dataConfig.f1789a1, dataConfig.getBook()));
        AppWidget.f2440a.c = com.cxincx.jz.utils.b.g(q.o(dataConfig.f1790a2, dataConfig.getBook()));
        AppWidget.f2440a.d = com.cxincx.jz.utils.b.g(q.o(dataConfig.a3, dataConfig.getBook()));
        return null;
    }
    public final void m(Object obj) {
        for (int i10 : this.f7182e) {
            AppWidget.e(this.f7183f, this.g, i10, this.d, true);
        }
    }
}
