package w4;

import android.content.DialogInterface;
import com.cxincx.jz.setting.lock.LockActivity;

/* JADX INFO: loaded from: classes3.dex */
public final class d implements DialogInterface.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9228a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ LockActivity f9229b;

    public /* synthetic */ d(LockActivity lockActivity, int i10) {
        this.f9228a = i10;
        this.f9229b = lockActivity;
    }
    public final void onClick(DialogInterface dialogInterface, int i10) {
        switch (this.f9228a) {
            case 0:
                this.f9229b.finish();
                break;
            default:
                com.cxincx.jz.account.vm.b.i(o1.a.j());
                this.f9229b.finish();
                break;
        }
    }
}
