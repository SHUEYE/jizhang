package com.cxincx.jz.detail;

import android.view.View;

/* JADX INFO: loaded from: classes3.dex */
public final class d1 implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1344a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ DetailSplitActivity f1345b;

    public /* synthetic */ d1(DetailSplitActivity detailSplitActivity, int i10) {
        this.f1344a = i10;
        this.f1345b = detailSplitActivity;
    }

    /* JADX DEBUG: Class process forced to load method for inline: com.cxincx.jz.detail.DetailSplitActivity.k(com.cxincx.jz.detail.DetailSplitActivity):void */
    public final void onClick(View view) {
        switch (this.f1344a) {
            case 0:
                this.f1345b.finish();
                break;
            default:
                this.f1345b.save();
                break;
        }
    }
}
