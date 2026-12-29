package m3;

import android.content.DialogInterface;
import com.ledger.jz.main.home.f;
import com.ledger.jz.setting.lock.LockActivity;

/* JADX INFO: loaded from: classes3.dex */
public final class c implements DialogInterface.OnCancelListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7646a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f7647b;

    public /* synthetic */ c(int i10, Object obj) {
        this.f7646a = i10;
        this.f7647b = obj;
    }
    public final void onCancel(DialogInterface dialogInterface) {
        switch (this.f7646a) {
            case 0:
                ((f) this.f7647b).i(Boolean.FALSE);
                break;
            default:
                ((LockActivity) this.f7647b).finish();
                break;
        }
    }
}
