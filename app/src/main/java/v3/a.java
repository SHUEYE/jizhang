package v3;

import android.view.View;
import com.cxincx.jz.core.db.e;
import com.cxincx.jz.main.praise.PraiseDialog;
import com.cxincx.jz.main.praise.PraiseModel;
import d3.b;
import kotlin.text.m;
import com.cxincx.jz.core.util.g;
import com.cxincx.jz.core.state.d;

/* JADX INFO: loaded from: classes3.dex */
public final class a implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9158a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ PraiseDialog f9159b;

    public /* synthetic */ a(PraiseDialog praiseDialog, int i10) {
        this.f9158a = i10;
        this.f9159b = praiseDialog;
    }
    public final void onClick(View view) {
        switch (this.f9158a) {
            case 0:
                b.b("praise2", "value", "取消");
                PraiseModel praiseModelO = m.o();
                praiseModelO.count++;
                praiseModelO.time = System.currentTimeMillis();
                d.A(com.cxincx.jz.utils.a.f(praiseModelO), "praise_data");
                this.f9159b.close();
                break;
            case 1:
                b.b("praise2", "value", "好评");
                PraiseModel praiseModelO2 = m.o();
                praiseModelO2.finish = true;
                praiseModelO2.time = System.currentTimeMillis();
                d.A(com.cxincx.jz.utils.a.f(praiseModelO2), "praise_data");
                g.a(new e(20));
                PraiseDialog praiseDialog = this.f9159b;
                com.cxincx.jz.utils.a.d(praiseDialog.getContext(), false);
                praiseDialog.close();
                break;
            default:
                PraiseDialog praiseDialog2 = this.f9159b;
                praiseDialog2.feedback();
                praiseDialog2.dismiss();
                break;
        }
    }
}
