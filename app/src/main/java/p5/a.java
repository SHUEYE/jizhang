package p5;

import com.ledger.jz.core.db.h;
import com.ledger.jz.entity.ConfigEntity;

/* JADX INFO: loaded from: classes3.dex */
public final class a implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8397a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ConfigEntity f8398b;

    public /* synthetic */ a(ConfigEntity configEntity, int i10) {
        this.f8397a = i10;
        this.f8398b = configEntity;
    }
    public final void run() {
        switch (this.f8397a) {
            case 0:
                h.n(ConfigEntity.class).j(this.f8398b);
                break;
            default:
                h.n(ConfigEntity.class).j(this.f8398b);
                break;
        }
    }
}
