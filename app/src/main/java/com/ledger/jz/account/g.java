package com.ledger.jz.account;

import com.ledger.jz.account.vm.AccountChartViewModel;
import com.ledger.jz.book.BookManageActivity;
import com.ledger.jz.setting.currency.vm.CurrencyManageViewModel;
import com.ledger.jz.widget.appwidget.AppWidget;

/* JADX INFO: loaded from: classes3.dex */
public final class g extends com.ledger.jz.core.db.a {
    public final /* synthetic */ int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f1153e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f1154f;

    public /* synthetic */ g(int i10, int i11, Object obj) {
        this.d = i11;
        this.f1154f = obj;
        this.f1153e = i10;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r3v5, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    public final Object d(Object[] objArr) {
        switch (this.d) {
            case 0:
                ((AccountChartViewModel) ((h) this.f1154f).f1157b.getViewModel()).setYearData(this.f1153e == com.ledger.jz.R.id.btnYear);
                break;
            default:
                CurrencyManageViewModel.updateBaseCurrency(this.f1153e);
                break;
        }
        return null;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v4, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    public final void m(Object obj) {
        switch (this.d) {
            case 0:
                h hVar = (h) this.f1154f;
                hVar.f1157b.mHeaderBinding.progressBar.setVisibility(8);
                AccountChartActivity accountChartActivity = hVar.f1157b;
                accountChartActivity.updateLineData((AccountChartViewModel) accountChartActivity.getViewModel());
                accountChartActivity.mHeaderBinding.toggleGroup3.setEnabled(true);
                break;
            default:
                ((BookManageActivity) this.f1154f).dismissLoadingDialog();
                AppWidget.b();
                da.e.b().e(new e3.c());
                break;
        }
    }
}
