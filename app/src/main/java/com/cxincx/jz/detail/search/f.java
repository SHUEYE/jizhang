package com.cxincx.jz.detail.search;

import android.view.View;
import android.widget.EditText;
import com.cxincx.jz.detail.search.vm.SearchViewModel;
import com.cxincx.jz.entity.SearchHistoryEntity;
import kotlin.collections.z;

/* JADX INFO: loaded from: classes3.dex */
public final class f implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1434a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f1435b;
    public final /* synthetic */ SearchActivity c;

    public /* synthetic */ f(SearchActivity searchActivity, Object obj, int i10) {
        this.f1434a = i10;
        this.c = searchActivity;
        this.f1435b = obj;
    }
    public final void onClick(View view) {
        switch (this.f1434a) {
            case 0:
                SearchActivity searchActivity = this.c;
                ((SearchViewModel) this.f1435b).addHistory(searchActivity.mBinding.edt.getText().toString().trim());
                searchActivity.mBinding.edt.setText("");
                break;
            case 1:
                com.cxincx.jz.widget.dialog.d.k(this.c.getActivity(), com.cxincx.jz.R.array.detail_list_sort, new g(this));
                break;
            default:
                SearchActivity searchActivity2 = this.c;
                searchActivity2.mBinding.edt.setText(((SearchHistoryEntity) this.f1435b).text);
                EditText editText = searchActivity2.mBinding.edt;
                editText.setSelection(editText.getText().length());
                z.i(searchActivity2.mBinding.edt, searchActivity2.getActivity());
                break;
        }
    }
}
