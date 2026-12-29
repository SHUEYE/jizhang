package com.cxincx.jz.detail.search;

import android.content.Context;
import android.view.View;
import com.cxincx.jz.base.XXBaseActivity;
import com.cxincx.jz.detail.search.vm.SearchFilterViewModel;
import com.cxincx.jz.widget.keyboard.KeyboardDialog;
import kotlin.collections.z;

/* JADX INFO: loaded from: classes3.dex */
public final class h implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1437a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ SearchFilterViewModel f1438b;
    public final /* synthetic */ SearchFilterActivity c;

    public /* synthetic */ h(SearchFilterActivity searchFilterActivity, SearchFilterViewModel searchFilterViewModel, int i10) {
        this.f1437a = i10;
        this.c = searchFilterActivity;
        this.f1438b = searchFilterViewModel;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v0, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    public final void onClick(View view) {
        switch (this.f1437a) {
            case 0:
                this.f1438b.resetFilterModel();
                SearchFilterActivity searchFilterActivity = this.c;
                searchFilterActivity.updateView((SearchFilterViewModel) searchFilterActivity.getViewModel());
                break;
            case 1:
                SearchFilterActivity searchFilterActivity2 = this.c;
                searchFilterActivity2.startActivityForResult(SearchFilterSelectActivity.create((Context) searchFilterActivity2.getActivity(), this.f1438b.getFilterModel().f1465n, com.cxincx.jz.R.string.detail_filter_currency, (long[]) null, 0), 7);
                break;
            case 2:
                SearchFilterActivity searchFilterActivity3 = this.c;
                searchFilterActivity3.startActivityForResult(SearchFilterSelectActivity.create(searchFilterActivity3.getActivity(), this.f1438b.getFilterModel().f1458f, com.cxincx.jz.R.string.book, (long[]) null, 0), 6);
                break;
            case 3:
                SearchFilterActivity searchFilterActivity4 = this.c;
                searchFilterActivity4.startActivityForResult(SearchFilterSelectActivity.create((Context) searchFilterActivity4.getActivity(), this.f1438b.getFilterModel().g, com.cxincx.jz.R.string.detail_filter_from, (long[]) null, 0), 5);
                break;
            case 4:
                SearchFilterActivity searchFilterActivity5 = this.c;
                XXBaseActivity<?> activity = searchFilterActivity5.getActivity();
                SearchFilterViewModel searchFilterViewModel = this.f1438b;
                searchFilterActivity5.startActivityForResult(SearchFilterSelectActivity.create(activity, searchFilterViewModel.getFilterModel().f1459h, com.cxincx.jz.R.string.detail_filter_type, searchFilterViewModel.getFilterModel().f1458f, searchFilterViewModel.getDetailTypeMode()), 0);
                break;
            case 5:
                SearchFilterActivity searchFilterActivity6 = this.c;
                XXBaseActivity<?> activity2 = searchFilterActivity6.getActivity();
                SearchFilterViewModel searchFilterViewModel2 = this.f1438b;
                searchFilterActivity6.startActivityForResult(SearchFilterSelectActivity.create(activity2, searchFilterViewModel2.getFilterModel().f1460i, com.cxincx.jz.R.string.detail_filter_account, searchFilterViewModel2.getFilterModel().f1458f, 0), 1);
                break;
            case 6:
                SearchFilterActivity searchFilterActivity7 = this.c;
                searchFilterActivity7.startActivityForResult(SearchFilterSelectActivity.create((Context) searchFilterActivity7.getActivity(), this.f1438b.getFilterModel().f1472u, com.cxincx.jz.R.string.account_reconciliation, (long[]) null, 0), 11);
                break;
            case 7:
                SearchFilterActivity searchFilterActivity8 = this.c;
                XXBaseActivity<?> activity3 = searchFilterActivity8.getActivity();
                SearchFilterViewModel searchFilterViewModel3 = this.f1438b;
                searchFilterActivity8.startActivityForResult(SearchFilterSelectActivity.create(activity3, searchFilterViewModel3.getFilterModel().f1463l, com.cxincx.jz.R.string.detail_shop_title, searchFilterViewModel3.getFilterModel().f1458f, 0), 9);
                break;
            case 8:
                SearchFilterActivity searchFilterActivity9 = this.c;
                XXBaseActivity<?> activity4 = searchFilterActivity9.getActivity();
                SearchFilterViewModel searchFilterViewModel4 = this.f1438b;
                searchFilterActivity9.startActivityForResult(SearchFilterSelectActivity.create(activity4, searchFilterViewModel4.getFilterModel().f1462k, com.cxincx.jz.R.string.detail_filter_member, searchFilterViewModel4.getFilterModel().f1458f, 0), 2);
                break;
            case 9:
                SearchFilterActivity searchFilterActivity10 = this.c;
                XXBaseActivity<?> activity5 = searchFilterActivity10.getActivity();
                SearchFilterViewModel searchFilterViewModel5 = this.f1438b;
                searchFilterActivity10.startActivityForResult(SearchFilterSelectActivity.create(activity5, searchFilterViewModel5.getFilterModel().f1461j, com.cxincx.jz.R.string.detail_filter_tag, searchFilterViewModel5.getFilterModel().f1458f, 0), 3);
                break;
            case 10:
                SearchFilterActivity searchFilterActivity11 = this.c;
                searchFilterActivity11.startActivityForResult(SearchFilterSelectActivity.create((Context) searchFilterActivity11.getActivity(), this.f1438b.getFilterModel().f1464m, com.cxincx.jz.R.string.detail_filter_bx, (long[]) null, 0), 4);
                break;
            case 11:
                SearchFilterActivity searchFilterActivity12 = this.c;
                searchFilterActivity12.startActivityForResult(SearchFilterSelectActivity.create((Context) searchFilterActivity12.getActivity(), this.f1438b.getFilterModel().f1471t, com.cxincx.jz.R.string.pre_title, (long[]) null, 0), 10);
                break;
            case 12:
                SearchFilterActivity searchFilterActivity13 = this.c;
                searchFilterActivity13.startActivityForResult(SearchFilterSelectActivity.create((Context) searchFilterActivity13.getActivity(), this.f1438b.getFilterModel().f1468q, com.cxincx.jz.R.string.budget_label, (long[]) null, 0), 8);
                break;
            case 13:
                SearchFilterActivity searchFilterActivity14 = this.c;
                z.h(searchFilterActivity14.getActivity());
                KeyboardDialog keyboardDialog = new KeyboardDialog(searchFilterActivity14.getActivity());
                keyboardDialog.setInitValue(searchFilterActivity14.mBinding.tvAmountStart.getText().toString());
                keyboardDialog.setSupportNegative(false);
                keyboardDialog.setKbOnTextChangeListener(new j(this, 0));
                keyboardDialog.show();
                break;
            case 14:
                SearchFilterActivity searchFilterActivity15 = this.c;
                z.h(searchFilterActivity15.getActivity());
                KeyboardDialog keyboardDialog2 = new KeyboardDialog(searchFilterActivity15.getActivity());
                keyboardDialog2.setInitValue(searchFilterActivity15.mBinding.tvAmountEnd.getText().toString());
                keyboardDialog2.setSupportNegative(false);
                keyboardDialog2.setKbOnTextChangeListener(new j(this, 1));
                keyboardDialog2.show();
                break;
            case 15:
                com.cxincx.jz.widget.dialog.d.d(this.c.getActivity(), com.cxincx.jz.R.string.date_picker_date_start, this.f1438b.getFilterModel().f1455a, new j(this, 2));
                break;
            case 16:
                com.cxincx.jz.widget.dialog.d.d(this.c.getActivity(), com.cxincx.jz.R.string.date_picker_date_end, this.f1438b.getFilterModel().f1456b, new j(this, 3));
                break;
            case 17:
                com.cxincx.jz.widget.dialog.d.j(this.c.getActivity(), com.cxincx.jz.R.string.auto_widget_remark, this.f1438b.getFilterModel().f1457e, com.cxincx.jz.R.string.detail_filter_remark_hint, 1000, new j(this, 4));
                break;
            case 18:
                com.cxincx.jz.widget.dialog.d.j(this.c.getActivity(), com.cxincx.jz.R.string.detail_filter_location, this.f1438b.getFilterModel().v, com.cxincx.jz.R.string.detail_filter_remark_hint, 1000, new j(this, 5));
                break;
            default:
                com.cxincx.jz.widget.dialog.d.j(this.c.getActivity(), com.cxincx.jz.R.string.detail_link_name, this.f1438b.getFilterModel().f1473w, com.cxincx.jz.R.string.detail_filter_remark_hint, 10, new j(this, 6));
                break;
        }
    }
}
