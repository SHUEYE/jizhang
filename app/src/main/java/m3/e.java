package m3;

import android.location.Location;
import android.location.LocationManager;
import android.os.Handler;
import android.os.Looper;
import androidx.work.WorkRequest;
import com.ledger.jz.core.db.h;
import com.ledger.base.activity.BaseApplication;
import com.ledger.jz.entity.LocationEntity;
import com.ledger.jz.setting.DetailCreateSettingActivity;
import com.hjq.toast.Toaster;
import java.util.concurrent.ExecutorService;
import kotlin.collections.c0;
import kotlin.reflect.w;

/* JADX INFO: loaded from: classes3.dex */
public final class e {
    public static ExecutorService g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static d f7650h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static long f7651i;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final LocationEntity f7653b;
    public a d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public a f7654e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public volatile boolean f7655f;
    public final Handler c = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LocationManager f7652a = (LocationManager) BaseApplication.f1092a.getSystemService("location");

    public e(LocationEntity locationEntity) {
        this.f7653b = locationEntity;
    }

    public static void a(e eVar, Location location) {
        eVar.getClass();
        d dVar = new d();
        dVar.f7648a = location.getLatitude();
        dVar.f7649b = location.getLongitude();
        g.execute(() -> eVar.b(dVar));
    }

    public final void b(d dVar) {
        LocationEntity locationEntity = this.f7653b;
        locationEntity.latitude = dVar.f7648a;
        locationEntity.longitude = dVar.f7649b;
        locationEntity.address = dVar.c;
        locationEntity.addressDetail = dVar.d;
        try {
            h.n(LocationEntity.class).j(this.f7653b);
        } catch (Exception e2) {
            w.H(e2);
        }
        if (!o1.a.f7875i && h.n(LocationEntity.class).c(0L) >= s5.a.q(10, -10)) {
            com.ledger.jz.core.state.d.A(Boolean.FALSE, "location");
            c0.q(DetailCreateSettingActivity.class, BaseApplication.f1092a.getString(com.ledger.jz.R.string.vip_location_finish_title), BaseApplication.f1092a.getString(com.ledger.jz.R.string.vip_location_finish));
        }
    }

    public final void c() {
        if (!this.f7652a.isProviderEnabled("network")) {
            Toaster.show(com.ledger.jz.R.string.setting_location_fail);
            return;
        }
        j7.c.a("开始网络定位");
        b bVar = new b(this, "network");
        this.f7652a.requestLocationUpdates("network", WorkRequest.MIN_BACKOFF_MILLIS, 5.0f, bVar);
        a aVar = new a(this, bVar, 1);
        this.f7654e = aVar;
        this.c.postDelayed(aVar, 5000L);
    }
}
