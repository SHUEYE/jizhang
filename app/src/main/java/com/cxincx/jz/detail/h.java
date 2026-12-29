package com.cxincx.jz.detail;

import android.view.animation.AnimationUtils;
import androidx.core.graphics.Insets;
import com.cxincx.base.activity.BaseApplication;
import com.cxincx.jz.detail.selector.BookSelectDialog;
import com.cxincx.jz.detail.selector.base.SelectDialogWrapLoadingActivity;
import com.cxincx.jz.detail.vm.DetailCalendarViewModel;
import com.haibin.calendarview.Calendar;

/* JADX INFO: loaded from: classes3.dex */
public final class h implements com.cxincx.jz.detail.base.k, v2.b, com.haibin.calendarview.k, com.haibin.calendarview.o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ DetailCalendarActivity f1368a;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [com.cxincx.jz.detail.DetailCalendarActivity.initContentView():void, com.cxincx.jz.detail.DetailCalendarActivity.initView(com.cxincx.jz.detail.vm.DetailCalendarViewModel):void] */
    public /* synthetic */ h(DetailCalendarActivity detailCalendarActivity) {
        this.f1368a = detailCalendarActivity;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v4, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    public void a(boolean z4) {
        DetailCalendarActivity detailCalendarActivity = this.f1368a;
        detailCalendarActivity.mBinding.fab.setVisibility(8);
        detailCalendarActivity.mBinding.fab.startAnimation(AnimationUtils.loadAnimation(detailCalendarActivity.getActivity(), n2.a.anim_scale_out));
        if (((DetailCalendarViewModel) detailCalendarActivity.getViewModel()).isNeedShowToday()) {
            detailCalendarActivity.mBinding.btnToday.setVisibility(8);
            detailCalendarActivity.mBinding.btnToday.startAnimation(AnimationUtils.loadAnimation(detailCalendarActivity.getActivity(), n2.a.anim_scale_out));
        }
    }

    public boolean b(Calendar calendar) {
        return this.f1368a.mHeaderBinding.calendar.getWeekViewPager().getVisibility() == 0 && !DetailCalendarViewModel.isCurrentMonth(calendar);
    }

    /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r8v2, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    public void c(Calendar calendar) {
        DetailCalendarActivity detailCalendarActivity = this.f1368a;
        ((DetailCalendarViewModel) detailCalendarActivity.getViewModel()).setTime(calendar.getYear(), calendar.getMonth(), calendar.getDay());
        detailCalendarActivity.mTitleBinding.tvTitle.setText(detailCalendarActivity.getString(com.cxincx.jz.R.string.detail_calendar_date, Integer.valueOf(calendar.getYear()), Integer.valueOf(calendar.getMonth())));
        detailCalendarActivity.updateToday(calendar.getYear(), calendar.getMonth(), calendar.getDay());
        detailCalendarActivity.showContentLoading();
        ((DetailCalendarViewModel) detailCalendarActivity.getViewModel()).loadDataBySelect();
        detailCalendarActivity.mBinding.getRoot().performHapticFeedback(3);
    }

    /* JADX DEBUG: Multi-variable search result rejected for r1v4, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    public void f() {
        DetailCalendarActivity detailCalendarActivity = this.f1368a;
        detailCalendarActivity.mBinding.fab.setVisibility(0);
        detailCalendarActivity.mBinding.fab.startAnimation(AnimationUtils.loadAnimation(detailCalendarActivity.getActivity(), n2.a.anim_scale_in));
        if (((DetailCalendarViewModel) detailCalendarActivity.getViewModel()).isNeedShowToday()) {
            detailCalendarActivity.mBinding.btnToday.setVisibility(0);
            detailCalendarActivity.mBinding.btnToday.startAnimation(AnimationUtils.loadAnimation(detailCalendarActivity.getActivity(), n2.a.anim_scale_in));
        }
    }
    public void h(boolean z4) {
        DetailCalendarActivity detailCalendarActivity = this.f1368a;
        if (detailCalendarActivity.mMonthAdapter != null) {
            detailCalendarActivity.mMonthAdapter.setSelectMode(z4);
            detailCalendarActivity.mMonthAdapter.notifyDataSetChanged();
        }
    }
    public void i(Object obj) {
        Insets insets = (Insets) obj;
        DetailCalendarActivity detailCalendarActivity = this.f1368a;
        com.cxincx.jz.core.util.j.h(f1.b.j(BaseApplication.f1092a, 16.0f) + insets.bottom, detailCalendarActivity.mBinding.fab);
        com.cxincx.jz.core.util.j.h(f1.b.j(BaseApplication.f1092a, 16.0f) + insets.bottom, detailCalendarActivity.mBinding.btnToday);
        com.cxincx.jz.core.util.j.l(insets.bottom, detailCalendarActivity.mBinding.layoutEdit.getRoot());
        com.cxincx.jz.core.util.j.l(f1.b.l(com.cxincx.jz.R.dimen.has_batch_list_bottom_margin) + f1.b.j(BaseApplication.f1092a, 8.0f) + insets.bottom, detailCalendarActivity.mBinding.rvList);
    }
    public void k(BookSelectDialog bookSelectDialog) {
        ((SelectDialogWrapLoadingActivity) this.f1368a).mSelectDialog = bookSelectDialog;
    }
}
