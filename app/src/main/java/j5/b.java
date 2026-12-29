package j5;

import android.content.DialogInterface;
import com.ledger.base.activity.BaseApplication;
import com.ledger.jz.startup.StartupActivity;
import com.umeng.commonsdk.UMConfigure;
import com.ledger.jz.core.state.d;

/* JADX INFO: loaded from: classes3.dex */
public final class b implements DialogInterface.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6664a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ StartupActivity f6665b;

    public /* synthetic */ b(StartupActivity startupActivity, int i10) {
        this.f6664a = i10;
        this.f6665b = startupActivity;
    }
    public final void onClick(DialogInterface dialogInterface, int i10) {
        switch (this.f6664a) {
            case 0:
                d.A(Boolean.TRUE, "show_guide");
                UMConfigure.submitPolicyGrantResult(BaseApplication.f1092a, true);
                d3.b.d(BaseApplication.f1092a);
                this.f6665b.startMainActivity();
                break;
            default:
                this.f6665b.getActivity().finish();
                break;
        }
    }
}
