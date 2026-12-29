// Modified for source publication: local configuration and missing-configuration handling.
package j5;

import android.view.View;
import com.ledger.jz.startup.StartupActivity;
import com.ledger.jz.widget.CommonWebViewActivity;

/* JADX INFO: loaded from: classes3.dex */
public final class a implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6662a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ StartupActivity f6663b;

    public /* synthetic */ a(StartupActivity startupActivity, int i10) {
        this.f6662a = i10;
        this.f6663b = startupActivity;
    }
    public final void onClick(View view) {
        switch (this.f6662a) {
            case 0:
                StartupActivity startupActivity = this.f6663b;
                CommonWebViewActivity.start(startupActivity.getActivity(), startupActivity.getString(com.ledger.jz.R.string.user_agreement), (com.ledger.jz.BuildConfig.LEGACY_SERVICE_BASE_URL + "/user/index.html"));
                break;
            default:
                StartupActivity startupActivity2 = this.f6663b;
                CommonWebViewActivity.start(startupActivity2.getActivity(), startupActivity2.getString(com.ledger.jz.R.string.setting_privacy), (com.ledger.jz.BuildConfig.LEGACY_SERVICE_BASE_URL + "/privacy/index.html"));
                break;
        }
    }
}
