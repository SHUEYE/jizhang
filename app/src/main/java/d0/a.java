package d0;

import androidx.work.WorkRequest;

/* JADX INFO: loaded from: classes3.dex */
public final class a implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6089a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ c f6090b;

    public /* synthetic */ a(c cVar, int i10) {
        this.f6089a = i10;
        this.f6090b = cVar;
    }
    public final void run() {
        switch (this.f6089a) {
            case 0:
                c cVar = this.f6090b;
                if (cVar.f6092a == null) {
                    b bVar = new b(cVar, cVar.f6093b);
                    cVar.f6092a = bVar;
                    bVar.setCancelable(false);
                }
                try {
                    if (!cVar.f6092a.isShowing()) {
                        cVar.f6092a.show();
                        cVar.d.sendEmptyMessageDelayed(1, WorkRequest.MIN_BACKOFF_MILLIS);
                    }
                } catch (Exception e2) {
                    f1.b.d(e2);
                    return;
                }
                break;
            default:
                c cVar2 = this.f6090b;
                b bVar2 = cVar2.f6092a;
                if (bVar2 != null && bVar2.isShowing()) {
                    try {
                        cVar2.d.removeMessages(1);
                        cVar2.f6092a.dismiss();
                    } catch (Exception e5) {
                        f1.b.d(e5);
                    }
                    break;
                }
                break;
        }
    }
}
