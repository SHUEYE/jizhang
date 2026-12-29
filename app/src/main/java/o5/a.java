package o5;

import com.cxincx.jz.setting.h0;
import da.e;
import j7.c;
import kotlin.reflect.w;
import com.cxincx.jz.core.util.i;
import com.cxincx.jz.core.state.l;

/* JADX INFO: loaded from: classes3.dex */
public final class a implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7901a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f7902b;

    public /* synthetic */ a(String str, int i10) {
        this.f7901a = i10;
        this.f7902b = str;
    }
    public final void run() {
        switch (this.f7901a) {
            case 0:
                boolean z4 = true;
                int iN = o1.a.n(this.f7902b, true, true);
                w.E("verify secret order:" + iN);
                if (iN == 4 || iN == 7) {
                    o1.a.forceVip();
                    o1.a.g = false;
                    o1.a.q(iN);
                    e.b().e(new b());
                    if (iN == 7) {
                        d3.b.a("secret_time_out");
                        i.t(new h0(5, z4));
                    }
                } else if (iN == 0) {
                    o1.a.g = true;
                    o1.a.f7874h = System.currentTimeMillis();
                }
                break;
            default:
                String str = this.f7902b;
                l.e(str);
                c.a("voice delete " + str);
                break;
        }
    }
}
