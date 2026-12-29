package j5;

import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;
import com.ledger.jz.startup.StartupActivity;

/* JADX INFO: loaded from: classes3.dex */
public final class c extends ClickableSpan {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final View.OnClickListener f6666a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ StartupActivity f6667b;

    public c(StartupActivity startupActivity, View.OnClickListener onClickListener) {
        this.f6667b = startupActivity;
        this.f6666a = onClickListener;
    }
    public final void onClick(View view) {
        this.f6666a.onClick(view);
    }
    public final void updateDrawState(TextPaint textPaint) {
        super.updateDrawState(textPaint);
        textPaint.setUnderlineText(false);
        textPaint.setColor(com.ledger.jz.core.util.c.g(this.f6667b.getActivity()));
    }
}
