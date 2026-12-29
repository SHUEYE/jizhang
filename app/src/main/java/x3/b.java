package x3;

import android.view.MotionEvent;
import android.view.View;
import androidx.appcompat.app.AlertDialog;
import com.ledger.jz.databinding.MainHomeVoiceLayoutBinding;

/* JADX INFO: loaded from: classes3.dex */
public final class b implements View.OnTouchListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ d f9421a;

    public b(d dVar) {
        this.f9421a = dVar;
    }
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        AlertDialog alertDialog;
        MainHomeVoiceLayoutBinding mainHomeVoiceLayoutBinding;
        int action = motionEvent.getAction();
        d dVar = this.f9421a;
        if (action == 0) {
            if (dVar.f9429f == null || (mainHomeVoiceLayoutBinding = dVar.f9428e) == null) {
                return false;
            }
            mainHomeVoiceLayoutBinding.tvCancel.setText(com.ledger.jz.R.string.home_voice_cancel_tip);
            return false;
        }
        if ((motionEvent.getAction() != 1 && motionEvent.getAction() != 3) || (alertDialog = dVar.f9429f) == null || !alertDialog.isShowing()) {
            return false;
        }
        try {
            dVar.h();
        } catch (Throwable th) {
            th.printStackTrace();
        }
        return false;
    }
}
