package m3;

import android.location.Location;
import android.location.LocationManager;
import android.text.TextUtils;
import com.ledger.jz.core.db.h;
import com.ledger.base.activity.BaseApplication;
import com.ledger.jz.entity.LocationEntity;
import com.ledger.jz.entity.LocationEntity_;
import com.hjq.permissions.Permission;
import com.hjq.permissions.XXPermissions;
import io.objectbox.query.Query;
import io.objectbox.query.QueryBuilder;
import kotlin.reflect.w;

/* JADX INFO: loaded from: classes3.dex */
public final class a implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7642a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ b f7643b;
    public final /* synthetic */ e c;

    public /* synthetic */ a(e eVar, b bVar, int i10) {
        this.f7642a = i10;
        this.c = eVar;
        this.f7643b = bVar;
    }
    public final void run() {
        switch (this.f7642a) {
            case 0:
                j7.c.a("GPS定位超时，尝试网络定位");
                d3.b.b("location", "timeout", "gps");
                if (!this.c.f7655f) {
                    this.c.f7652a.removeUpdates(this.f7643b);
                    this.c.c();
                }
                break;
            default:
                j7.c.a("网络定位超时");
                d3.b.b("location", "timeout", "net");
                if (!this.c.f7655f) {
                    this.c.f7652a.removeUpdates(this.f7643b);
                    e eVar = this.c;
                    eVar.getClass();
                    boolean zIsGranted = XXPermissions.isGranted(BaseApplication.f1092a, Permission.ACCESS_FINE_LOCATION);
                    LocationManager locationManager = eVar.f7652a;
                    Location lastKnownLocation = zIsGranted ? locationManager.getLastKnownLocation("gps") : null;
                    if (lastKnownLocation == null && XXPermissions.isGranted(BaseApplication.f1092a, Permission.ACCESS_COARSE_LOCATION)) {
                        lastKnownLocation = locationManager.getLastKnownLocation("network");
                    }
                    if (lastKnownLocation != null) {
                        d3.b.b("location", "type", "system_last");
                        j7.c.a("使用系统最后一次定位信息");
                        e.a(this.c, lastKnownLocation);
                    } else if (e.f7650h == null) {
                        QueryBuilder queryBuilderL = h.n(LocationEntity.class).l();
                        queryBuilderL.notNull(LocationEntity_.address);
                        queryBuilderL.or();
                        queryBuilderL.notNull(LocationEntity_.addressDetail);
                        queryBuilderL.order(LocationEntity_.id, 1);
                        Query queryD = queryBuilderL.build();
                        LocationEntity locationEntity = (LocationEntity) queryD.findFirst();
                        queryD.close();
                        if (locationEntity == null || (locationEntity.latitude == 0.0d && locationEntity.longitude == 0.0d && TextUtils.isEmpty(locationEntity.a()))) {
                            w.K("未获取到最后一次定位结果，定位失败");
                        } else {
                            d3.b.b("location", "type", "db_last");
                            j7.c.a("使用DB定位:" + locationEntity.address + " " + locationEntity.addressDetail);
                            d dVar = new d();
                            dVar.f7648a = locationEntity.latitude;
                            dVar.f7649b = locationEntity.longitude;
                            dVar.c = locationEntity.address;
                            dVar.d = locationEntity.addressDetail;
                            this.c.b(dVar);
                        }
                    } else {
                        d3.b.b("location", "type", "cache_timeout");
                        j7.c.a("使用缓存定位:" + e.f7650h.c + " " + e.f7650h.d);
                        this.c.b(e.f7650h);
                    }
                }
                break;
        }
    }
}
