package w4;

import android.app.Dialog;
import android.text.TextUtils;
import com.ledger.jz.setting.lock.LockActivity;
import com.hjq.toast.Toaster;
import com.ledger.jz.core.state.l;

/* JADX INFO: loaded from: classes3.dex */
public final class c implements com.ledger.biometricprompt.fingerprint.b, com.ledger.jz.widget.dialog.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ LockActivity f9227a;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [com.ledger.jz.setting.lock.LockActivity.showFinger():void, com.ledger.jz.setting.lock.LockActivity.showForgetDialog():void] */
    public /* synthetic */ c(LockActivity lockActivity) {
        this.f9227a = lockActivity;
    }
    public void a() {
        l.C();
        this.f9227a.finishActivity();
    }
    public void d() {
        Toaster.show(com.ledger.jz.R.string.lock_finger_not_set2);
        boolean zIsEmpty = TextUtils.isEmpty(com.ledger.jz.core.state.d.n());
        LockActivity lockActivity = this.f9227a;
        if (!zIsEmpty) {
            lockActivity.mBinding.layoutFinger.setVisibility(8);
        } else {
            l.C();
            lockActivity.finishActivity();
        }
    }
    public void f(Dialog dialog, String str) {
        if (TextUtils.isEmpty(str)) {
            Toaster.show(com.ledger.jz.R.string.lock_forget_hint);
            return;
        }
        LockActivity lockActivity = this.f9227a;
        if (!lockActivity.verifySecret(str)) {
            Toaster.show(com.ledger.jz.R.string.lock_forget_error);
            return;
        }
        dialog.dismiss();
        com.ledger.jz.core.state.d.E = "";
        com.ledger.jz.core.state.d.A("", "lock");
        com.ledger.jz.core.state.d.F = false;
        com.ledger.jz.core.state.d.A(Boolean.FALSE, "lock_finger");
        lockActivity.finishActivity();
        Toaster.show(com.ledger.jz.R.string.lock_forget_success);
    }
    public void k() {
        Toaster.show(com.ledger.jz.R.string.lock_finger_not_support);
        boolean zIsEmpty = TextUtils.isEmpty(com.ledger.jz.core.state.d.n());
        LockActivity lockActivity = this.f9227a;
        if (!zIsEmpty) {
            lockActivity.mBinding.layoutFinger.setVisibility(8);
        } else {
            l.C();
            lockActivity.finishActivity();
        }
    }
    public void m() {
        if (TextUtils.isEmpty(com.ledger.jz.core.state.d.n())) {
            onCancel();
            return;
        }
        LockActivity lockActivity = this.f9227a;
        lockActivity.mCloseFinger = true;
        lockActivity.mBinding.layoutFinger.setVisibility(8);
    }
    public void onCancel() {
        Toaster.show(com.ledger.jz.R.string.lock_cancel);
        this.f9227a.performBackPressed();
    }
}
