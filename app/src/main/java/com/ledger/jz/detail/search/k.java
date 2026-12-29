package com.ledger.jz.detail.search;

import android.widget.CompoundButton;
import com.ledger.jz.detail.search.vm.SearchFilterViewModel;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes3.dex */
public final class k implements CompoundButton.OnCheckedChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1442a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ SearchFilterViewModel f1443b;

    public /* synthetic */ k(SearchFilterViewModel searchFilterViewModel, int i10) {
        this.f1442a = i10;
        this.f1443b = searchFilterViewModel;
    }
    public final void onCheckedChanged(CompoundButton compoundButton, boolean z4) {
        ArrayList arrayListJ;
        int iIndexOf;
        ArrayList arrayListJ2;
        int iIndexOf2;
        switch (this.f1442a) {
            case 0:
                this.f1443b.getFilterModel().f1467p = z4;
                break;
            case 1:
                this.f1443b.getFilterModel().f1466o = z4;
                break;
            case 2:
                this.f1443b.getFilterModel().f1474x = z4;
                break;
            case 3:
                this.f1443b.getFilterModel().f1469r = z4;
                break;
            case 4:
                SearchFilterViewModel searchFilterViewModel = this.f1443b;
                if (z4) {
                    if (searchFilterViewModel.getFilterModel().f1464m == null) {
                        searchFilterViewModel.getFilterModel().f1464m = new int[]{1};
                    } else if (!k0.a.z(searchFilterViewModel.getFilterModel().f1464m, 1)) {
                        ArrayList arrayListJ3 = k0.a.J(searchFilterViewModel.getFilterModel().f1464m);
                        arrayListJ3.add(1);
                        searchFilterViewModel.getFilterModel().f1464m = k0.a.I(arrayListJ3);
                    }
                    break;
                } else if (searchFilterViewModel.getFilterModel().f1464m != null && k0.a.z(searchFilterViewModel.getFilterModel().f1464m, 1) && (iIndexOf = (arrayListJ = k0.a.J(searchFilterViewModel.getFilterModel().f1464m)).indexOf(1)) >= 0) {
                    arrayListJ.remove(iIndexOf);
                    searchFilterViewModel.getFilterModel().f1464m = k0.a.I(arrayListJ);
                    break;
                }
                break;
            default:
                SearchFilterViewModel searchFilterViewModel2 = this.f1443b;
                if (z4) {
                    if (searchFilterViewModel2.getFilterModel().f1464m == null) {
                        searchFilterViewModel2.getFilterModel().f1464m = new int[]{2};
                    } else if (!k0.a.z(searchFilterViewModel2.getFilterModel().f1464m, 2)) {
                        ArrayList arrayListJ4 = k0.a.J(searchFilterViewModel2.getFilterModel().f1464m);
                        arrayListJ4.add(2);
                        searchFilterViewModel2.getFilterModel().f1464m = k0.a.I(arrayListJ4);
                    }
                    break;
                } else if (searchFilterViewModel2.getFilterModel().f1464m != null && k0.a.z(searchFilterViewModel2.getFilterModel().f1464m, 2) && (iIndexOf2 = (arrayListJ2 = k0.a.J(searchFilterViewModel2.getFilterModel().f1464m)).indexOf(2)) >= 0) {
                    arrayListJ2.remove(iIndexOf2);
                    searchFilterViewModel2.getFilterModel().f1464m = k0.a.I(arrayListJ2);
                    break;
                }
                break;
        }
    }
}
