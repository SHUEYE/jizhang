package com.ledger.biometricprompt.fingerprint;

import android.content.DialogInterface;
import androidx.core.os.CancellationSignal;
import com.ledger.jz.detail.widget.DetailRemarkDialog;
import com.ledger.jz.setting.auto.AutoWidget;
import com.ledger.jz.widget.keyboard.KeyboardDialog;

/* JADX INFO: loaded from: classes3.dex */
public final class d implements DialogInterface.OnDismissListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1123a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f1124b;

    public /* synthetic */ d(int i10, Object obj) {
        this.f1123a = i10;
        this.f1124b = obj;
    }

    /* JADX DEBUG: Class process forced to load method for inline: com.ledger.jz.widget.keyboard.KeyboardDialog.c(com.ledger.jz.widget.keyboard.KeyboardDialog):l5.d */
    public final void onDismiss(DialogInterface dialogInterface) {
        a aVar;
        CancellationSignal cancellationSignal;
        switch (this.f1123a) {
            case 0:
                a2.a aVar2 = (a2.a) this.f1124b;
                if (aVar2 != null && (cancellationSignal = (aVar = (a) aVar2.f9b).d) != null && !cancellationSignal.isCanceled()) {
                    aVar.d.cancel();
                    break;
                }
                break;
            case 1:
                DetailRemarkDialog detailRemarkDialog = (DetailRemarkDialog) this.f1124b;
                if (detailRemarkDialog.mCallback != null) {
                    detailRemarkDialog.mCallback.b(detailRemarkDialog.mBinding.edtRemark.getText().toString().trim());
                }
                break;
            case 2:
                j7.c.a("[auto] dismiss dialog");
                AutoWidget.sShowing = false;
                com.ledger.jz.core.util.d.f8646a = System.currentTimeMillis();
                if (((AutoWidget) this.f1124b).mMultiObserver != null) {
                    ((AutoWidget) this.f1124b).vm.f6133k.removeObserver(((AutoWidget) this.f1124b).mMultiObserver);
                    ((AutoWidget) this.f1124b).mMultiObserver = null;
                }
                break;
            default:
                KeyboardDialog keyboardDialog = (KeyboardDialog) this.f1124b;
                if (keyboardDialog.mKbOnConfirmListener != null) {
                    keyboardDialog.mKbOnConfirmListener.a(false, keyboardDialog.mShowBalanceEdit && keyboardDialog.mBinding != null && keyboardDialog.mBinding.ckb.isChecked());
                }
                break;
        }
    }
}
