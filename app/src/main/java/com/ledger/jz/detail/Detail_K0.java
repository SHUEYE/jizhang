package com.ledger.jz.detail;

import android.view.View;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class Detail_K0 implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1386a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ DetailMergeEditDialog f1387b;

    public Detail_K0(DetailMergeEditDialog detailMergeEditDialog, int i10) {
        this.f1386a = i10;
        this.f1387b = detailMergeEditDialog;
    }

    /* JADX DEBUG: Class process forced to load method for inline: com.ledger.jz.detail.DetailMergeEditDialog.b(com.ledger.jz.detail.DetailMergeEditDialog):java.util.HashMap */
    public final void onClick(View view) {
        switch (this.f1386a) {
            case 0:
                DetailMergeEditDialog detailMergeEditDialog = this.f1387b;
                detailMergeEditDialog.dismiss();
                DetailMergeEditDialog.merge(detailMergeEditDialog.getRealContext(), 0, (List) detailMergeEditDialog.mHashMap.get(0));
                break;
            case 1:
                DetailMergeEditDialog detailMergeEditDialog2 = this.f1387b;
                detailMergeEditDialog2.dismiss();
                DetailMergeEditDialog.merge(detailMergeEditDialog2.getRealContext(), 1, (List) detailMergeEditDialog2.mHashMap.get(1));
                break;
            case 2:
                DetailMergeEditDialog detailMergeEditDialog3 = this.f1387b;
                detailMergeEditDialog3.dismiss();
                DetailMergeEditDialog.merge(detailMergeEditDialog3.getRealContext(), 2, (List) detailMergeEditDialog3.mHashMap.get(2));
                break;
            default:
                DetailMergeEditDialog detailMergeEditDialog4 = this.f1387b;
                detailMergeEditDialog4.dismiss();
                DetailMergeEditDialog.merge(detailMergeEditDialog4.getRealContext(), 3, (List) detailMergeEditDialog4.mHashMap.get(3));
                break;
        }
    }
}
