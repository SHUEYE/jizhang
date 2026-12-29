package com.ledger.jz.book;

import android.content.DialogInterface;

/* JADX INFO: loaded from: classes3.dex */
public final class e implements DialogInterface.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1251a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ BookEditActivity f1252b;

    public /* synthetic */ e(BookEditActivity bookEditActivity, int i10) {
        this.f1251a = i10;
        this.f1252b = bookEditActivity;
    }
    public final void onClick(DialogInterface dialogInterface, int i10) {
        switch (this.f1251a) {
            case 0:
                this.f1252b.showLoadingDialog(com.ledger.jz.R.string.doing);
                new d(0, this).f(new Void[0]);
                break;
            default:
                BookEditActivity bookEditActivity = this.f1252b;
                com.ledger.jz.widget.dialog.d.e(bookEditActivity.getActivity(), bookEditActivity.getString(com.ledger.jz.R.string.book_clear_detail_msg), new f(0, this));
                break;
        }
    }
}
