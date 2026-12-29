package m2;

import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes3.dex */
public final class e implements Executor {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7628a;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [m2.f.<clinit>():void] */
    public /* synthetic */ e(int i10) {
        this.f7628a = i10;
    }
    public final void execute(Runnable runnable) {
        switch (this.f7628a) {
            case 0:
                n.f().post(runnable);
                break;
            default:
                runnable.run();
                break;
        }
    }
}
