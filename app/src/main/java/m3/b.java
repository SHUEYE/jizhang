package m3;

import android.location.Location;
import android.location.LocationListener;
import android.os.Bundle;
import android.os.Handler;

/* JADX INFO: loaded from: classes3.dex */
public final class b implements LocationListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f7644a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ e f7645b;

    public b(e eVar, String str) {
        this.f7645b = eVar;
        this.f7644a = str;
    }
    public final void onLocationChanged(Location location) {
        if (location != null) {
            this.f7645b.f7655f = true;
            e eVar = this.f7645b;
            a aVar = eVar.d;
            Handler handler = eVar.c;
            if (aVar != null) {
                handler.removeCallbacks(aVar);
            }
            a aVar2 = eVar.f7654e;
            if (aVar2 != null) {
                handler.removeCallbacks(aVar2);
            }
            this.f7645b.f7652a.removeUpdates(this);
            j7.c.a(this.f7644a.concat("定位成功"));
            d3.b.b("location", "type", this.f7644a);
            e.a(this.f7645b, location);
        }
    }
    public final void onProviderDisabled(String str) {
    }
    public final void onProviderEnabled(String str) {
    }
    public final void onStatusChanged(String str, int i10, Bundle bundle) {
    }
}
