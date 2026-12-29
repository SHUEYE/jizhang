package com.ledger.jz.setting.export;

import android.content.Context;
import android.view.View;
import com.ledger.base.activity.BaseActivity;
import com.ledger.jz.detail.selector.BookSelectDialog;
import com.ledger.jz.detail.selector.base.SelectDialogWrapFragment;
import com.ledger.jz.setting.export.vm.ExportViewModel;

/* JADX INFO: loaded from: classes3.dex */
public final class c implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2243a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ExportViewModel f2244b;
    public final /* synthetic */ ExportFragment c;

    public /* synthetic */ c(ExportFragment exportFragment, ExportViewModel exportViewModel, int i10) {
        this.f2243a = i10;
        this.c = exportFragment;
        this.f2244b = exportViewModel;
    }
    public final void onClick(View view) {
        switch (this.f2243a) {
            case 0:
                com.ledger.jz.widget.dialog.d.d((BaseActivity) this.c.getActivity(), com.ledger.jz.R.string.date_picker_date_start, this.f2244b.getStartDate().getTime(), new com.ledger.jz.main.home.f(26, this));
                break;
            case 1:
                com.ledger.jz.widget.dialog.d.d((BaseActivity) this.c.getActivity(), com.ledger.jz.R.string.date_picker_date_end, this.f2244b.getEndDate().getTime(), new com.ledger.jz.main.home.f(27, this));
                break;
            default:
                ExportFragment exportFragment = this.c;
                ((SelectDialogWrapFragment) exportFragment).mSelectDialog = BookSelectDialog.showDialog((Context) exportFragment.getActivity(), false, true, (com.ledger.jz.detail.selector.base.b) new com.ledger.jz.main.home.f(28, this));
                break;
        }
    }
}
