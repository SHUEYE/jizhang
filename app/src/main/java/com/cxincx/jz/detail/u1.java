package com.cxincx.jz.detail;

import android.text.Editable;
import com.cxincx.jz.detail.widget.DetailRemarkDialog;
import com.cxincx.jz.entity.TemplateEntity;

/* JADX INFO: loaded from: classes3.dex */
public final class u1 extends v2.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1531a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f1532b;

    public /* synthetic */ u1(int i10, Object obj) {
        this.f1531a = i10;
        this.f1532b = obj;
    }
    public final void afterTextChanged(Editable editable) {
        switch (this.f1531a) {
            case 0:
                ((TemplateEntity) this.f1532b).name = editable.toString();
                break;
            default:
                DetailRemarkDialog detailRemarkDialog = (DetailRemarkDialog) this.f1532b;
                if (detailRemarkDialog.mBinding.edtRemark.hasFocus()) {
                    detailRemarkDialog.showHistoryRemarkList(editable.toString().trim());
                }
                break;
        }
    }
}
