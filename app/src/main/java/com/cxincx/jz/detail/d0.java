package com.cxincx.jz.detail;

import android.content.DialogInterface;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class d0 implements DialogInterface.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1342a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ List f1343b;
    public final /* synthetic */ DetailLinkActivity c;

    public /* synthetic */ d0(DetailLinkActivity detailLinkActivity, List list, int i10) {
        this.f1342a = i10;
        this.c = detailLinkActivity;
        this.f1343b = list;
    }
    public final void onClick(DialogInterface dialogInterface, int i10) {
        switch (this.f1342a) {
            case 0:
                this.c.showLoadingDialog(com.cxincx.jz.R.string.doing);
                new com.cxincx.jz.book.d(3, this).f(new Void[0]);
                break;
            default:
                this.c.showLoadingDialog(com.cxincx.jz.R.string.doing);
                new com.cxincx.jz.book.d(4, this).f(new Void[0]);
                break;
        }
    }
}
