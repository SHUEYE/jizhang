package com.haibin.calendarview;

import android.annotation.SuppressLint;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;
import com.cxincx.jz.detail.DetailCalendarActivity;
import com.cxincx.jz.detail.vm.DetailCalendarViewModel;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class MonthViewPager extends ViewPager {
    private boolean isUpdateMonthView;
    private boolean isUsingScrollToCalendar;
    private int mCurrentViewHeight;
    private v mDelegate;
    private int mMonthCount;
    private int mNextViewHeight;
    CalendarLayout mParentLayout;
    private int mPreViewHeight;
    WeekBar mWeekBar;
    WeekViewPager mWeekPager;

    public final class MonthViewPagerAdapter extends PagerAdapter {
        private MonthViewPagerAdapter() {
        }
        public void destroyItem(@NonNull ViewGroup viewGroup, int i10, @NonNull Object obj) {
            BaseView baseView = (BaseView) obj;
            baseView.getClass();
            viewGroup.removeView(baseView);
        }
        public int getCount() {
            return MonthViewPager.this.mMonthCount;
        }
        public int getItemPosition(@NonNull Object obj) {
            if (MonthViewPager.this.isUpdateMonthView) {
                return -2;
            }
            return super.getItemPosition(obj);
        }
        @NonNull
        public Object instantiateItem(@NonNull ViewGroup viewGroup, int i10) {
            int i11 = (((MonthViewPager.this.mDelegate.Y + i10) - 1) / 12) + MonthViewPager.this.mDelegate.W;
            int i12 = (((MonthViewPager.this.mDelegate.Y + i10) - 1) % 12) + 1;
            try {
                a aVar = (a) MonthViewPager.this.mDelegate.Q.getConstructor(Context.class).newInstance(MonthViewPager.this.getContext());
                MonthViewPager monthViewPager = MonthViewPager.this;
                aVar.f4055w = monthViewPager;
                aVar.f4008n = monthViewPager.mParentLayout;
                aVar.setup(monthViewPager.mDelegate);
                aVar.setTag(Integer.valueOf(i10));
                aVar.f4056x = i11;
                aVar.f4057y = i12;
                aVar.g();
                int i13 = aVar.f4010p;
                v vVar = aVar.f3998a;
                aVar.A = a0.k(i11, i12, i13, vVar.f4091b, vVar.c);
                aVar.setSelectedCalendar(MonthViewPager.this.mDelegate.f4117r0);
                viewGroup.addView(aVar);
                return aVar;
            } catch (Exception e2) {
                e2.printStackTrace();
                return new w(MonthViewPager.this.getContext());
            }
        }
        public boolean isViewFromObject(View view, @NonNull Object obj) {
            return view.equals(obj);
        }
    }

    public MonthViewPager(Context context) {
        this(context, null);
    }

    public MonthViewPager(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.isUsingScrollToCalendar = false;
    }

    private void init() {
        v vVar = this.mDelegate;
        this.mMonthCount = (((vVar.X - vVar.W) * 12) - vVar.Y) + 1 + vVar.Z;
        setAdapter(new MonthViewPagerAdapter());
        addOnPageChangeListener(new ViewPager.OnPageChangeListener() { // from class: com.haibin.calendarview.MonthViewPager.1
            public void onPageScrollStateChanged(int i10) {
            }
            public void onPageScrolled(int i10, float f3, int i11) {
                float f7;
                int i12;
                if (MonthViewPager.this.mDelegate.c == 0) {
                    return;
                }
                if (i10 < MonthViewPager.this.getCurrentItem()) {
                    f7 = (1.0f - f3) * MonthViewPager.this.mPreViewHeight;
                    i12 = MonthViewPager.this.mCurrentViewHeight;
                } else {
                    f7 = (1.0f - f3) * MonthViewPager.this.mCurrentViewHeight;
                    i12 = MonthViewPager.this.mNextViewHeight;
                }
                int i13 = (int) ((i12 * f3) + f7);
                ViewGroup.LayoutParams layoutParams = MonthViewPager.this.getLayoutParams();
                layoutParams.height = i13;
                MonthViewPager.this.setLayoutParams(layoutParams);
            }

            /* JADX DEBUG: Multi-variable search result rejected for r2v33, resolved type: ViewModel */
            /* JADX DEBUG: Multi-variable search result rejected for r8v0, resolved type: ViewModel */
            /* JADX WARN: Multi-variable type inference failed */
            public void onPageSelected(int i10) {
                CalendarLayout calendarLayout;
                Calendar calendarD;
                v vVar2 = MonthViewPager.this.mDelegate;
                Calendar calendar = new Calendar();
                calendar.setYear((((vVar2.Y + i10) - 1) / 12) + vVar2.W);
                calendar.setMonth((((vVar2.Y + i10) - 1) % 12) + 1);
                if (vVar2.f4089a != 0) {
                    int iH = a0.h(calendar.getYear(), calendar.getMonth());
                    Calendar calendar2 = vVar2.f4119s0;
                    if (calendar2 == null || calendar2.getDay() == 0) {
                        iH = 1;
                    } else if (iH >= calendar2.getDay()) {
                        iH = calendar2.getDay();
                    }
                    calendar.setDay(iH);
                } else {
                    calendar.setDay(1);
                }
                if (!a0.u(calendar, vVar2)) {
                    java.util.Calendar calendar3 = java.util.Calendar.getInstance();
                    calendar3.set(vVar2.W, vVar2.Y - 1, vVar2.f4090a0, 12, 0);
                    long timeInMillis = calendar3.getTimeInMillis();
                    calendar3.set(calendar.getYear(), calendar.getMonth() - 1, calendar.getDay(), 12, 0);
                    calendar = calendar3.getTimeInMillis() < timeInMillis ? vVar2.d() : vVar2.c();
                }
                calendar.setCurrentMonth(calendar.getYear() == vVar2.h0.getYear() && calendar.getMonth() == vVar2.h0.getMonth());
                calendar.setCurrentDay(calendar.equals(vVar2.h0));
                z.f(calendar);
                if (MonthViewPager.this.getVisibility() == 0) {
                    MonthViewPager.this.mDelegate.getClass();
                    if (MonthViewPager.this.mDelegate.f4119s0 != null && calendar.getYear() != MonthViewPager.this.mDelegate.f4119s0.getYear()) {
                        MonthViewPager.this.mDelegate.getClass();
                    }
                    MonthViewPager.this.mDelegate.f4119s0 = calendar;
                }
                if (MonthViewPager.this.mDelegate.f4115q0 != null) {
                    q qVar = MonthViewPager.this.mDelegate.f4115q0;
                    int year = calendar.getYear();
                    int month = calendar.getMonth();
                    com.cxincx.jz.detail.g0 g0Var = (com.cxincx.jz.detail.g0) qVar;
                    DetailCalendarActivity detailCalendarActivity = (DetailCalendarActivity) g0Var.c;
                    ((DetailCalendarViewModel) detailCalendarActivity.getViewModel()).setTime(year, month, 1);
                    TextView textView = detailCalendarActivity.mTitleBinding.tvTitle;
                    int i11 = com.cxincx.jz.R.string.detail_calendar_date;
                    DetailCalendarViewModel detailCalendarViewModel = (DetailCalendarViewModel) g0Var.f1365b;
                    textView.setText(detailCalendarActivity.getString(i11, Integer.valueOf(detailCalendarViewModel.getYear()), Integer.valueOf(detailCalendarViewModel.getMonth())));
                    detailCalendarActivity.updateToday(year, month, 1);
                    detailCalendarActivity.showContentLoading();
                    ((DetailCalendarViewModel) detailCalendarActivity.getViewModel()).loadDataByMonthChanged();
                }
                if (MonthViewPager.this.mWeekPager.getVisibility() == 0) {
                    MonthViewPager.this.updateMonthViewHeight(calendar.getYear(), calendar.getMonth());
                    return;
                }
                if (MonthViewPager.this.mDelegate.d == 0) {
                    if (calendar.isCurrentMonth()) {
                        v vVar3 = MonthViewPager.this.mDelegate;
                        v vVar4 = MonthViewPager.this.mDelegate;
                        if (a0.u(vVar4.h0, vVar4) && vVar4.f4089a != 2) {
                            calendarD = vVar4.b();
                        } else if (a0.u(calendar, vVar4)) {
                            calendarD = calendar;
                        } else {
                            calendarD = vVar4.d().isSameMonth(calendar) ? vVar4.d() : vVar4.c();
                        }
                        vVar3.f4117r0 = calendarD;
                    } else {
                        MonthViewPager.this.mDelegate.f4117r0 = calendar;
                    }
                    MonthViewPager.this.mDelegate.f4119s0 = MonthViewPager.this.mDelegate.f4117r0;
                } else if (MonthViewPager.this.mDelegate.f4123v0 != null && MonthViewPager.this.mDelegate.f4123v0.isSameMonth(MonthViewPager.this.mDelegate.f4119s0)) {
                    MonthViewPager.this.mDelegate.f4119s0 = MonthViewPager.this.mDelegate.f4123v0;
                } else if (calendar.isSameMonth(MonthViewPager.this.mDelegate.f4117r0)) {
                    MonthViewPager.this.mDelegate.f4119s0 = MonthViewPager.this.mDelegate.f4117r0;
                }
                MonthViewPager.this.mDelegate.e();
                if (!MonthViewPager.this.isUsingScrollToCalendar && MonthViewPager.this.mDelegate.d == 0) {
                    MonthViewPager monthViewPager = MonthViewPager.this;
                    WeekBar weekBar = monthViewPager.mWeekBar;
                    Calendar calendar4 = monthViewPager.mDelegate.f4117r0;
                    int i12 = MonthViewPager.this.mDelegate.f4091b;
                    weekBar.getClass();
                    if (MonthViewPager.this.mDelegate.f4111o0 != null) {
                        ((com.cxincx.jz.detail.h) MonthViewPager.this.mDelegate.f4111o0).c(MonthViewPager.this.mDelegate.f4117r0);
                    }
                }
                a aVar = (a) MonthViewPager.this.findViewWithTag(Integer.valueOf(i10));
                if (aVar != null) {
                    int iIndexOf = aVar.f4009o.indexOf(MonthViewPager.this.mDelegate.f4119s0);
                    if (MonthViewPager.this.mDelegate.d == 0) {
                        aVar.v = iIndexOf;
                    }
                    if (iIndexOf >= 0 && (calendarLayout = MonthViewPager.this.mParentLayout) != null) {
                        calendarLayout.g(iIndexOf);
                    }
                    aVar.invalidate();
                }
                MonthViewPager monthViewPager2 = MonthViewPager.this;
                monthViewPager2.mWeekPager.updateSelected(monthViewPager2.mDelegate.f4119s0, false);
                MonthViewPager.this.updateMonthViewHeight(calendar.getYear(), calendar.getMonth());
                MonthViewPager.this.isUsingScrollToCalendar = false;
            }
        });
    }

    private void notifyAdapterDataSetChanged() {
        if (getAdapter() == null) {
            return;
        }
        getAdapter().notifyDataSetChanged();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateMonthViewHeight(int i10, int i11) {
        v vVar = this.mDelegate;
        if (vVar.c == 0) {
            this.mCurrentViewHeight = vVar.f4096e0 * 6;
            getLayoutParams().height = this.mCurrentViewHeight;
            return;
        }
        if (this.mParentLayout != null) {
            if (getVisibility() != 0) {
                ViewGroup.LayoutParams layoutParams = getLayoutParams();
                v vVar2 = this.mDelegate;
                layoutParams.height = a0.k(i10, i11, vVar2.f4096e0, vVar2.f4091b, vVar2.c);
                setLayoutParams(layoutParams);
            }
            this.mParentLayout.f();
        }
        v vVar3 = this.mDelegate;
        this.mCurrentViewHeight = a0.k(i10, i11, vVar3.f4096e0, vVar3.f4091b, vVar3.c);
        if (i11 == 1) {
            v vVar4 = this.mDelegate;
            this.mPreViewHeight = a0.k(i10 - 1, 12, vVar4.f4096e0, vVar4.f4091b, vVar4.c);
            v vVar5 = this.mDelegate;
            this.mNextViewHeight = a0.k(i10, 2, vVar5.f4096e0, vVar5.f4091b, vVar5.c);
            return;
        }
        v vVar6 = this.mDelegate;
        this.mPreViewHeight = a0.k(i10, i11 - 1, vVar6.f4096e0, vVar6.f4091b, vVar6.c);
        if (i11 == 12) {
            v vVar7 = this.mDelegate;
            this.mNextViewHeight = a0.k(i10 + 1, 1, vVar7.f4096e0, vVar7.f4091b, vVar7.c);
        } else {
            v vVar8 = this.mDelegate;
            this.mNextViewHeight = a0.k(i10, i11 + 1, vVar8.f4096e0, vVar8.f4091b, vVar8.c);
        }
    }

    public final void clearMultiSelect() {
        for (int i10 = 0; i10 < getChildCount(); i10++) {
            a aVar = (a) getChildAt(i10);
            aVar.v = -1;
            aVar.invalidate();
        }
    }

    public final void clearSelectRange() {
        for (int i10 = 0; i10 < getChildCount(); i10++) {
            ((a) getChildAt(i10)).invalidate();
        }
    }

    public final void clearSingleSelect() {
        for (int i10 = 0; i10 < getChildCount(); i10++) {
            a aVar = (a) getChildAt(i10);
            aVar.v = -1;
            aVar.invalidate();
        }
    }

    public List<Calendar> getCurrentMonthCalendars() {
        a aVar = (a) findViewWithTag(Integer.valueOf(getCurrentItem()));
        if (aVar == null) {
            return null;
        }
        return aVar.f4009o;
    }

    public void notifyDataSetChanged() {
        v vVar = this.mDelegate;
        this.mMonthCount = (((vVar.X - vVar.W) * 12) - vVar.Y) + 1 + vVar.Z;
        notifyAdapterDataSetChanged();
    }
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return this.mDelegate.f4100i0 && super.onInterceptTouchEvent(motionEvent);
    }
    @SuppressLint({"ClickableViewAccessibility"})
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return this.mDelegate.f4100i0 && super.onTouchEvent(motionEvent);
    }

    public void scrollToCalendar(int i10, int i11, int i12, boolean z4, boolean z7) {
        this.isUsingScrollToCalendar = true;
        Calendar calendar = new Calendar();
        calendar.setYear(i10);
        calendar.setMonth(i11);
        calendar.setDay(i12);
        calendar.setCurrentDay(calendar.equals(this.mDelegate.h0));
        z.f(calendar);
        v vVar = this.mDelegate;
        vVar.f4119s0 = calendar;
        vVar.f4117r0 = calendar;
        vVar.e();
        int month = (calendar.getMonth() + ((calendar.getYear() - this.mDelegate.W) * 12)) - this.mDelegate.Y;
        if (getCurrentItem() == month) {
            this.isUsingScrollToCalendar = false;
        }
        setCurrentItem(month, z4);
        a aVar = (a) findViewWithTag(Integer.valueOf(month));
        if (aVar != null) {
            aVar.setSelectedCalendar(this.mDelegate.f4119s0);
            aVar.invalidate();
            CalendarLayout calendarLayout = this.mParentLayout;
            if (calendarLayout != null) {
                calendarLayout.g(aVar.f4009o.indexOf(this.mDelegate.f4119s0));
            }
        }
        if (this.mParentLayout != null) {
            this.mParentLayout.h(a0.q(calendar, this.mDelegate.f4091b));
        }
        o oVar = this.mDelegate.f4111o0;
        if (oVar != null && z7) {
            ((com.cxincx.jz.detail.h) oVar).c(calendar);
        }
        i iVar = this.mDelegate.f4113p0;
        if (iVar != null) {
            iVar.a(calendar, false);
        }
        updateSelected();
    }

    public void scrollToCurrent(boolean z4) {
        this.isUsingScrollToCalendar = true;
        int year = this.mDelegate.h0.getYear();
        v vVar = this.mDelegate;
        int month = (vVar.h0.getMonth() + ((year - vVar.W) * 12)) - this.mDelegate.Y;
        if (getCurrentItem() == month) {
            this.isUsingScrollToCalendar = false;
        }
        setCurrentItem(month, z4);
        a aVar = (a) findViewWithTag(Integer.valueOf(month));
        if (aVar != null) {
            aVar.setSelectedCalendar(this.mDelegate.h0);
            aVar.invalidate();
            CalendarLayout calendarLayout = this.mParentLayout;
            if (calendarLayout != null) {
                calendarLayout.g(aVar.f4009o.indexOf(this.mDelegate.h0));
            }
        }
        if (this.mDelegate.f4111o0 == null || getVisibility() != 0) {
            return;
        }
        v vVar2 = this.mDelegate;
        ((com.cxincx.jz.detail.h) vVar2.f4111o0).c(vVar2.f4117r0);
    }
    public void setCurrentItem(int i10) {
        setCurrentItem(i10, true);
    }
    public void setCurrentItem(int i10, boolean z4) {
        if (Math.abs(getCurrentItem() - i10) > 1) {
            super.setCurrentItem(i10, false);
        } else {
            super.setCurrentItem(i10, z4);
        }
    }

    public void setup(v vVar) {
        this.mDelegate = vVar;
        updateMonthViewHeight(vVar.h0.getYear(), this.mDelegate.h0.getMonth());
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        layoutParams.height = this.mCurrentViewHeight;
        setLayoutParams(layoutParams);
        init();
    }

    public void updateCurrentDate() {
        for (int i10 = 0; i10 < getChildCount(); i10++) {
            a aVar = (a) getChildAt(i10);
            ArrayList arrayList = aVar.f4009o;
            if (arrayList != null) {
                if (arrayList.contains(aVar.f3998a.h0)) {
                    Iterator it = aVar.f4009o.iterator();
                    while (it.hasNext()) {
                        ((Calendar) it.next()).setCurrentDay(false);
                    }
                    ((Calendar) aVar.f4009o.get(aVar.f4009o.indexOf(aVar.f3998a.h0))).setCurrentDay(true);
                }
                aVar.invalidate();
            }
        }
    }

    public void updateDefaultSelect() {
        CalendarLayout calendarLayout;
        a aVar = (a) findViewWithTag(Integer.valueOf(getCurrentItem()));
        if (aVar != null) {
            int iIndexOf = aVar.f4009o.indexOf(this.mDelegate.f4117r0);
            aVar.v = iIndexOf;
            if (iIndexOf >= 0 && (calendarLayout = this.mParentLayout) != null) {
                calendarLayout.g(iIndexOf);
            }
            aVar.invalidate();
        }
    }

    public final void updateItemHeight() {
        for (int i10 = 0; i10 < getChildCount(); i10++) {
            a aVar = (a) getChildAt(i10);
            aVar.e();
            aVar.requestLayout();
        }
        int year = this.mDelegate.f4119s0.getYear();
        int month = this.mDelegate.f4119s0.getMonth();
        v vVar = this.mDelegate;
        this.mCurrentViewHeight = a0.k(year, month, vVar.f4096e0, vVar.f4091b, vVar.c);
        if (month == 1) {
            v vVar2 = this.mDelegate;
            this.mPreViewHeight = a0.k(year - 1, 12, vVar2.f4096e0, vVar2.f4091b, vVar2.c);
            v vVar3 = this.mDelegate;
            this.mNextViewHeight = a0.k(year, 2, vVar3.f4096e0, vVar3.f4091b, vVar3.c);
        } else {
            v vVar4 = this.mDelegate;
            this.mPreViewHeight = a0.k(year, month - 1, vVar4.f4096e0, vVar4.f4091b, vVar4.c);
            if (month == 12) {
                v vVar5 = this.mDelegate;
                this.mNextViewHeight = a0.k(year + 1, 1, vVar5.f4096e0, vVar5.f4091b, vVar5.c);
            } else {
                v vVar6 = this.mDelegate;
                this.mNextViewHeight = a0.k(year, month + 1, vVar6.f4096e0, vVar6.f4091b, vVar6.c);
            }
        }
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        layoutParams.height = this.mCurrentViewHeight;
        setLayoutParams(layoutParams);
    }

    public void updateMonthViewClass() {
        this.isUpdateMonthView = true;
        notifyAdapterDataSetChanged();
        this.isUpdateMonthView = false;
    }

    public final void updateRange() {
        this.isUpdateMonthView = true;
        notifyDataSetChanged();
        this.isUpdateMonthView = false;
        if (getVisibility() != 0) {
            return;
        }
        this.isUsingScrollToCalendar = false;
        Calendar calendar = this.mDelegate.f4117r0;
        int month = (calendar.getMonth() + ((calendar.getYear() - this.mDelegate.W) * 12)) - this.mDelegate.Y;
        setCurrentItem(month, false);
        a aVar = (a) findViewWithTag(Integer.valueOf(month));
        if (aVar != null) {
            aVar.setSelectedCalendar(this.mDelegate.f4119s0);
            aVar.invalidate();
            CalendarLayout calendarLayout = this.mParentLayout;
            if (calendarLayout != null) {
                calendarLayout.g(aVar.f4009o.indexOf(this.mDelegate.f4119s0));
            }
        }
        if (this.mParentLayout != null) {
            this.mParentLayout.h(a0.q(calendar, this.mDelegate.f4091b));
        }
        i iVar = this.mDelegate.f4113p0;
        if (iVar != null) {
            iVar.a(calendar, false);
        }
        o oVar = this.mDelegate.f4111o0;
        if (oVar != null) {
            ((com.cxincx.jz.detail.h) oVar).c(calendar);
        }
        updateSelected();
    }

    public void updateScheme() {
        for (int i10 = 0; i10 < getChildCount(); i10++) {
            ((a) getChildAt(i10)).d();
        }
    }

    public void updateSelected() {
        for (int i10 = 0; i10 < getChildCount(); i10++) {
            a aVar = (a) getChildAt(i10);
            aVar.setSelectedCalendar(this.mDelegate.f4117r0);
            aVar.invalidate();
        }
    }

    public void updateShowMode() {
        int i10 = 0;
        while (true) {
            int iH = 6;
            if (i10 >= getChildCount()) {
                break;
            }
            a aVar = (a) getChildAt(i10);
            int i11 = aVar.f4056x;
            int i12 = aVar.f4057y;
            v vVar = aVar.f3998a;
            int i13 = vVar.f4091b;
            if (vVar.c != 0) {
                iH = ((a0.h(i11, i12) + a0.l(i11, i12, i13)) + a0.i(i11, i12, a0.h(i11, i12), i13)) / 7;
            }
            aVar.f4058z = iH;
            int i14 = aVar.f4056x;
            int i15 = aVar.f4057y;
            int i16 = aVar.f4010p;
            v vVar2 = aVar.f3998a;
            aVar.A = a0.k(i14, i15, i16, vVar2.f4091b, vVar2.c);
            aVar.invalidate();
            aVar.requestLayout();
            i10++;
        }
        v vVar3 = this.mDelegate;
        if (vVar3.c == 0) {
            int i17 = vVar3.f4096e0 * 6;
            this.mCurrentViewHeight = i17;
            this.mNextViewHeight = i17;
            this.mPreViewHeight = i17;
        } else {
            updateMonthViewHeight(vVar3.f4117r0.getYear(), this.mDelegate.f4117r0.getMonth());
        }
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        layoutParams.height = this.mCurrentViewHeight;
        setLayoutParams(layoutParams);
        CalendarLayout calendarLayout = this.mParentLayout;
        if (calendarLayout != null) {
            calendarLayout.f();
        }
    }

    public final void updateStyle() {
        for (int i10 = 0; i10 < getChildCount(); i10++) {
            a aVar = (a) getChildAt(i10);
            aVar.f();
            aVar.invalidate();
        }
    }

    public void updateWeekStart() {
        for (int i10 = 0; i10 < getChildCount(); i10++) {
            a aVar = (a) getChildAt(i10);
            aVar.g();
            int i11 = aVar.f4056x;
            int i12 = aVar.f4057y;
            int i13 = aVar.f4010p;
            v vVar = aVar.f3998a;
            aVar.A = a0.k(i11, i12, i13, vVar.f4091b, vVar.c);
            aVar.requestLayout();
        }
        updateMonthViewHeight(this.mDelegate.f4117r0.getYear(), this.mDelegate.f4117r0.getMonth());
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        layoutParams.height = this.mCurrentViewHeight;
        setLayoutParams(layoutParams);
        if (this.mParentLayout != null) {
            v vVar2 = this.mDelegate;
            this.mParentLayout.h(a0.q(vVar2.f4117r0, vVar2.f4091b));
        }
        updateSelected();
    }
}
