package com.cxincx.jz.detail;

import android.view.View;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class f implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1355a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ DetailBatchEditDialog f1356b;

    public /* synthetic */ f(DetailBatchEditDialog detailBatchEditDialog, int i10) {
        this.f1355a = i10;
        this.f1356b = detailBatchEditDialog;
    }

    /* JADX DEBUG: Class process forced to load method for inline: com.cxincx.jz.detail.DetailBatchEditDialog.b(com.cxincx.jz.detail.DetailBatchEditDialog):java.util.HashMap */
    public final void onClick(View view) {
        switch (this.f1355a) {
            case 0:
                DetailBatchEditDialog detailBatchEditDialog = this.f1356b;
                detailBatchEditDialog.dismiss();
                DetailBatchEditActivity.start(detailBatchEditDialog.getContext(), 0, (List) detailBatchEditDialog.mHashMap.get(0));
                break;
            case 1:
                DetailBatchEditDialog detailBatchEditDialog2 = this.f1356b;
                detailBatchEditDialog2.dismiss();
                DetailBatchEditActivity.start(detailBatchEditDialog2.getContext(), 1, (List) detailBatchEditDialog2.mHashMap.get(1));
                break;
            case 2:
                DetailBatchEditDialog detailBatchEditDialog3 = this.f1356b;
                detailBatchEditDialog3.dismiss();
                DetailBatchEditActivity.start(detailBatchEditDialog3.getContext(), 2, (List) detailBatchEditDialog3.mHashMap.get(2));
                break;
            default:
                DetailBatchEditDialog detailBatchEditDialog4 = this.f1356b;
                detailBatchEditDialog4.dismiss();
                DetailBatchEditActivity.start(detailBatchEditDialog4.getContext(), 3, (List) detailBatchEditDialog4.mHashMap.get(3));
                break;
        }
    }
}
