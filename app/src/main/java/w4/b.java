package w4;

import android.view.View;
import com.cxincx.jz.detail.DetailCreateStarter;
import com.cxincx.jz.setting.lock.LockActivity;

/* JADX INFO: loaded from: classes3.dex */
public final class b implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9225a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ LockActivity f9226b;

    public /* synthetic */ b(LockActivity lockActivity, int i10) {
        this.f9225a = i10;
        this.f9226b = lockActivity;
    }
    public final void onClick(View view) {
        switch (this.f9225a) {
            case 0:
                DetailCreateStarter.startToCreateNew(this.f9226b.getActivity());
                break;
            case 1:
                LockActivity lockActivity = this.f9226b;
                if (lockActivity.mBinding.tvSubTitle.getText().toString().equals(lockActivity.getString(com.cxincx.jz.R.string.lock_error))) {
                    lockActivity.showForgetDialog();
                }
                break;
            default:
                this.f9226b.showFinger();
                break;
        }
    }
}
