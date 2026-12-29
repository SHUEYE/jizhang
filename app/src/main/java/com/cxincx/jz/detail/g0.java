package com.cxincx.jz.detail;

import com.cxincx.jz.detail.search.SearchActivity;
import com.cxincx.jz.detail.search.vm.DetailFilterModel;
import com.cxincx.jz.detail.selector.BookSelectDialog;
import com.cxincx.jz.detail.selector.base.SelectDialogWrapLoadingActivity;
import com.cxincx.jz.detail.vm.DetailCalendarViewModel;
import com.cxincx.jz.detail.vm.DetailListViewModel;
import com.cxincx.jz.detail.vm.PreFragmentViewModel;
import com.cxincx.jz.entity.DetailEntity;

/* JADX INFO: loaded from: classes3.dex */
public final class g0 implements com.cxincx.jz.detail.widget.s, com.haibin.calendarview.q, com.cxincx.jz.detail.base.k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1364a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f1365b;
    public final /* synthetic */ Object c;

    public /* synthetic */ g0(int i10, Object obj, Object obj2) {
        this.f1364a = i10;
        this.c = obj;
        this.f1365b = obj2;
    }
    public void a(boolean z4) {
        ((DetailListActivity) this.c).onShowBatch(z4);
    }
    public void f() {
        ((DetailListActivity) this.c).onHideBatch();
    }
    public void h(boolean z4) {
        DetailListViewModel detailListViewModel = (DetailListViewModel) this.f1365b;
        boolean zIsYearDate = detailListViewModel.isYearDate();
        DetailListActivity detailListActivity = (DetailListActivity) this.c;
        if (!zIsYearDate && detailListActivity.mMonthAdapter != null) {
            detailListActivity.mMonthAdapter.setSelectMode(z4);
            detailListActivity.mMonthAdapter.notifyDataSetChanged();
        } else {
            if (!detailListViewModel.isYearDate() || detailListActivity.mYearAdapter == null) {
                return;
            }
            detailListActivity.mYearAdapter.setSelectMode(z4);
            detailListActivity.mYearAdapter.notifyDataSetChanged();
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r2v1, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r3v2, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r3v5, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    public void j() {
        Object obj = this.f1365b;
        Object obj2 = this.c;
        switch (this.f1364a) {
            case 0:
                ((DetailListActivity) obj2).mBatchUiHelper.d((DetailEntity) obj);
                break;
            case 1:
            default:
                PreFragment preFragment = (PreFragment) obj2;
                DetailFilterModel filterModel = ((PreFragmentViewModel) preFragment.getViewModel()).getFilterModel();
                if (filterModel == null) {
                    filterModel = new DetailFilterModel();
                }
                filterModel.f1471t = new int[]{2};
                filterModel.f1458f = new long[]{((PreFragmentViewModel) preFragment.getViewModel()).getBookId()};
                filterModel.f1470s = ((PreFragmentViewModel) preFragment.getViewModel()).getDetailType();
                SearchActivity.startForBatch(preFragment.getActivity(), filterModel, ((DetailEntity) obj).id);
                break;
            case 2:
                ((DetailCalendarActivity) obj2).mBatchUiHelper.d((DetailEntity) obj);
                break;
        }
    }
    public void k(BookSelectDialog bookSelectDialog) {
        ((SelectDialogWrapLoadingActivity) ((DetailListActivity) this.c)).mSelectDialog = bookSelectDialog;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v3, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r0v7, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    public void onDelete() {
        switch (this.f1364a) {
            case 0:
                ((DetailListViewModel) ((DetailListActivity) this.c).getViewModel()).deleteEntity((DetailEntity) this.f1365b);
                break;
            case 1:
            default:
                com.cxincx.jz.core.db.m.g((DetailEntity) this.f1365b, true);
                break;
            case 2:
                ((DetailCalendarViewModel) ((DetailCalendarActivity) this.c).getViewModel()).deleteEntity((DetailEntity) this.f1365b);
                break;
        }
    }
}
