package d4;

import com.ledger.jz.core.db.h;
import com.ledger.jz.entity.AutoDraftEntity;
import com.ledger.jz.entity.SmsEntity;
import da.e;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes3.dex */
public final class a implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6124a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ArrayList f6125b;

    public /* synthetic */ a(ArrayList arrayList, int i10) {
        this.f6124a = i10;
        this.f6125b = arrayList;
    }
    public final void run() {
        switch (this.f6124a) {
            case 0:
                h.n(AutoDraftEntity.class).k(this.f6125b);
                e.b().e(new z3.a());
                break;
            default:
                h.n(SmsEntity.class).k(this.f6125b);
                e.b().e(new z3.b());
                break;
        }
    }
}
