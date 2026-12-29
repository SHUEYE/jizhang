package v4;

import android.view.View;
import com.ledger.jz.setting.export.widget.ImportTypeDialog;

/* JADX INFO: loaded from: classes3.dex */
public final class b implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9162a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ImportTypeDialog f9163b;

    public /* synthetic */ b(ImportTypeDialog importTypeDialog, int i10) {
        this.f9162a = i10;
        this.f9163b = importTypeDialog;
    }
    public final void onClick(View view) {
        switch (this.f9162a) {
            case 0:
                this.f9163b.dismiss();
                break;
            case 1:
                this.f9163b.save();
                break;
            default:
                this.f9163b.showTypeList();
                break;
        }
    }
}
