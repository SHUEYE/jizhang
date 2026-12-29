package v4;

import android.view.View;
import com.cxincx.jz.detail.selector.AccountSelectDialog;
import com.cxincx.jz.detail.selector.base.SelectDialogWrapDialogFragment;
import com.cxincx.jz.setting.export.widget.ImportAccountDialog;

/* JADX INFO: loaded from: classes3.dex */
public final class a implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9160a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ImportAccountDialog f9161b;

    public /* synthetic */ a(ImportAccountDialog importAccountDialog, int i10) {
        this.f9160a = i10;
        this.f9161b = importAccountDialog;
    }
    public final void onClick(View view) {
        switch (this.f9160a) {
            case 0:
                this.f9161b.dismiss();
                break;
            case 1:
                this.f9161b.save();
                break;
            case 2:
                ImportAccountDialog importAccountDialog = this.f9161b;
                ((SelectDialogWrapDialogFragment) importAccountDialog).mSelectDialog = AccountSelectDialog.showDialog(importAccountDialog.getActivity(), importAccountDialog.mAccountParseModel.f9034a, new l5.a(13, this));
                break;
            default:
                ImportAccountDialog importAccountDialog2 = this.f9161b;
                ((SelectDialogWrapDialogFragment) importAccountDialog2).mSelectDialog = AccountSelectDialog.showDialog(importAccountDialog2.getActivity(), importAccountDialog2.mAccountParseModel.f9035b, new l5.a(14, this));
                break;
        }
    }
}
