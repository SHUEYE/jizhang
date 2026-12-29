package com.cxincx.jz.book;

import android.view.View;
import com.cxincx.jz.book.vm.BookEditViewModel;

/* JADX INFO: loaded from: classes3.dex */
public final class b implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1246a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ BookEditViewModel f1247b;
    public final /* synthetic */ BookEditActivity c;

    public /* synthetic */ b(BookEditActivity bookEditActivity, BookEditViewModel bookEditViewModel, int i10) {
        this.f1246a = i10;
        this.c = bookEditActivity;
        this.f1247b = bookEditViewModel;
    }
    public final void onClick(View view) {
        switch (this.f1246a) {
            case 0:
                o1.a.w(this.c.getActivity(), 23, new a8.c(28, this), null, true);
                break;
            case 1:
                long j3 = this.f1247b.getEditEntity().id;
                BookEditActivity bookEditActivity = this.c;
                if (j3 == 1) {
                    bookEditActivity.showDeleteDetail();
                } else {
                    bookEditActivity.showDeleteAccountDialog();
                }
                break;
            default:
                BookEditViewModel bookEditViewModel = this.f1247b;
                if (bookEditViewModel.getCoverTextColor() == 1) {
                    bookEditViewModel.setCoverTextColor(0);
                } else {
                    bookEditViewModel.setCoverTextColor(1);
                }
                this.c.updateTextColor();
                break;
        }
    }
}
