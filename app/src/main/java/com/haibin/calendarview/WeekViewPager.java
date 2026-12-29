package com.haibin.calendarview;

import android.annotation.SuppressLint;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class WeekViewPager extends ViewPager {
    private boolean isUpdateWeekView;
    private boolean isUsingScrollToCalendar;
    private v mDelegate;
    CalendarLayout mParentLayout;
    private int mWeekCount;

    public class WeekViewPagerAdapter extends PagerAdapter {
        private WeekViewPagerAdapter() {
        }
        public void destroyItem(@NonNull ViewGroup viewGroup, int i10, @NonNull Object obj) {
            e eVar = (e) obj;
            eVar.getClass();
            viewGroup.removeView(eVar);
        }
        public int getCount() {
            return WeekViewPager.this.mWeekCount;
        }
        public int getItemPosition(@NonNull Object obj) {
            if (WeekViewPager.this.isUpdateWeekView) {
                return -2;
            }
            return super.getItemPosition(obj);
        }
        @NonNull
        public Object instantiateItem(@NonNull ViewGroup viewGroup, int i10) {
            Calendar calendarG = a0.g(WeekViewPager.this.mDelegate.W, WeekViewPager.this.mDelegate.Y, WeekViewPager.this.mDelegate.f4090a0, i10 + 1, WeekViewPager.this.mDelegate.f4091b);
            try {
                e eVar = (e) WeekViewPager.this.mDelegate.R.getConstructor(Context.class).newInstance(WeekViewPager.this.getContext());
                WeekViewPager weekViewPager = WeekViewPager.this;
                eVar.f4008n = weekViewPager.mParentLayout;
                eVar.setup(weekViewPager.mDelegate);
                eVar.setup(calendarG);
                eVar.setTag(Integer.valueOf(i10));
                eVar.setSelectedCalendar(WeekViewPager.this.mDelegate.f4117r0);
                viewGroup.addView(eVar);
                return eVar;
            } catch (Exception e2) {
                e2.printStackTrace();
                return new x(WeekViewPager.this.getContext());
            }
        }
        public boolean isViewFromObject(@NonNull View view, @NonNull Object obj) {
            return view.equals(obj);
        }
    }

    public WeekViewPager(Context context) {
        this(context, null);
    }

    public WeekViewPager(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.isUsingScrollToCalendar = false;
    }

    private void init() {
        v vVar = this.mDelegate;
        this.mWeekCount = a0.o(vVar.W, vVar.Y, vVar.f4090a0, vVar.X, vVar.Z, vVar.f4092b0, vVar.f4091b);
        setAdapter(new WeekViewPagerAdapter());
        addOnPageChangeListener(new ViewPager.OnPageChangeListener() { // from class: com.haibin.calendarview.WeekViewPager.1
            public void onPageScrollStateChanged(int i10) {
            }
            public void onPageScrolled(int i10, float f3, int i11) {
            }
            public void onPageSelected(int i10) {
                if (WeekViewPager.this.getVisibility() != 0) {
                    WeekViewPager.this.isUsingScrollToCalendar = false;
                    return;
                }
                if (WeekViewPager.this.isUsingScrollToCalendar) {
                    WeekViewPager.this.isUsingScrollToCalendar = false;
                    return;
                }
                e eVar = (e) WeekViewPager.this.findViewWithTag(Integer.valueOf(i10));
                if (eVar != null) {
                    eVar.g(WeekViewPager.this.mDelegate.d != 0 ? WeekViewPager.this.mDelegate.f4119s0 : WeekViewPager.this.mDelegate.f4117r0, !WeekViewPager.this.isUsingScrollToCalendar);
                    WeekViewPager.this.mDelegate.getClass();
                }
                WeekViewPager.this.isUsingScrollToCalendar = false;
            }
        });
    }

    private void notifyAdapterDataSetChanged() {
        if (getAdapter() == null) {
            return;
        }
        getAdapter().notifyDataSetChanged();
    }

    public final void clearMultiSelect() {
        for (int i10 = 0; i10 < getChildCount(); i10++) {
            e eVar = (e) getChildAt(i10);
            eVar.v = -1;
            eVar.invalidate();
        }
    }

    public final void clearSelectRange() {
        for (int i10 = 0; i10 < getChildCount(); i10++) {
            ((e) getChildAt(i10)).invalidate();
        }
    }

    public final void clearSingleSelect() {
        for (int i10 = 0; i10 < getChildCount(); i10++) {
            e eVar = (e) getChildAt(i10);
            eVar.v = -1;
            eVar.invalidate();
        }
    }

    public List<Calendar> getCurrentWeekCalendars() {
        v vVar = this.mDelegate;
        Calendar calendar = vVar.f4119s0;
        long timeInMillis = calendar.getTimeInMillis();
        java.util.Calendar calendar2 = java.util.Calendar.getInstance();
        calendar2.set(calendar.getYear(), calendar.getMonth() - 1, calendar.getDay(), 12, 0);
        int i10 = calendar2.get(7);
        int i11 = vVar.f4091b;
        if (i11 == 1) {
            i10--;
        } else if (i11 == 2) {
            i10 = i10 == 1 ? 6 : i10 - i11;
        } else if (i10 == 7) {
            i10 = 0;
        }
        java.util.Calendar calendar3 = java.util.Calendar.getInstance();
        calendar3.setTimeInMillis(timeInMillis - (((long) i10) * 86400000));
        Calendar calendar4 = new Calendar();
        calendar4.setYear(calendar3.get(1));
        calendar4.setMonth(calendar3.get(2) + 1);
        calendar4.setDay(calendar3.get(5));
        ArrayList arrayListT = a0.t(calendar4, vVar);
        this.mDelegate.a(arrayListT);
        return arrayListT;
    }

    public void notifyDataSetChanged() {
        v vVar = this.mDelegate;
        this.mWeekCount = a0.o(vVar.W, vVar.Y, vVar.f4090a0, vVar.X, vVar.Z, vVar.f4092b0, vVar.f4091b);
        notifyAdapterDataSetChanged();
    }
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return this.mDelegate.f4102j0 && super.onInterceptTouchEvent(motionEvent);
    }
    public void onMeasure(int i10, int i11) {
        super.onMeasure(i10, View.MeasureSpec.makeMeasureSpec(this.mDelegate.f4096e0, 1073741824));
    }
    @SuppressLint({"ClickableViewAccessibility"})
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return this.mDelegate.f4102j0 && super.onTouchEvent(motionEvent);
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
        updateSelected(calendar, z4);
        i iVar = this.mDelegate.f4113p0;
        if (iVar != null) {
            iVar.b(calendar, false);
        }
        o oVar = this.mDelegate.f4111o0;
        if (oVar != null && z7) {
            ((com.ledger.jz.detail.h) oVar).c(calendar);
        }
        this.mParentLayout.h(a0.q(calendar, this.mDelegate.f4091b));
    }

    public void scrollToCurrent(boolean z4) {
        this.isUsingScrollToCalendar = true;
        v vVar = this.mDelegate;
        int iP = a0.p(vVar.h0, vVar.W, vVar.Y, vVar.f4090a0, vVar.f4091b) - 1;
        if (getCurrentItem() == iP) {
            this.isUsingScrollToCalendar = false;
        }
        setCurrentItem(iP, z4);
        e eVar = (e) findViewWithTag(Integer.valueOf(iP));
        if (eVar != null) {
            eVar.g(this.mDelegate.h0, false);
            eVar.setSelectedCalendar(this.mDelegate.h0);
            eVar.invalidate();
        }
        if (this.mDelegate.f4111o0 != null && getVisibility() == 0) {
            v vVar2 = this.mDelegate;
            ((com.ledger.jz.detail.h) vVar2.f4111o0).c(vVar2.f4117r0);
        }
        if (getVisibility() == 0) {
            v vVar3 = this.mDelegate;
            vVar3.f4113p0.b(vVar3.h0, false);
        }
        v vVar4 = this.mDelegate;
        this.mParentLayout.h(a0.q(vVar4.h0, vVar4.f4091b));
    }

    public void setup(v vVar) {
        this.mDelegate = vVar;
        init();
    }

    public void updateCurrentDate() {
        for (int i10 = 0; i10 < getChildCount(); i10++) {
            e eVar = (e) getChildAt(i10);
            ArrayList arrayList = eVar.f4009o;
            if (arrayList != null) {
                if (arrayList.contains(eVar.f3998a.h0)) {
                    Iterator it = eVar.f4009o.iterator();
                    while (it.hasNext()) {
                        ((Calendar) it.next()).setCurrentDay(false);
                    }
                    ((Calendar) eVar.f4009o.get(eVar.f4009o.indexOf(eVar.f3998a.h0))).setCurrentDay(true);
                }
                eVar.invalidate();
            }
        }
    }

    public void updateDefaultSelect() {
        e eVar = (e) findViewWithTag(Integer.valueOf(getCurrentItem()));
        if (eVar != null) {
            eVar.setSelectedCalendar(this.mDelegate.f4117r0);
            eVar.invalidate();
        }
    }

    public final void updateItemHeight() {
        for (int i10 = 0; i10 < getChildCount(); i10++) {
            e eVar = (e) getChildAt(i10);
            eVar.e();
            eVar.requestLayout();
        }
    }

    public void updateRange() {
        this.isUpdateWeekView = true;
        notifyDataSetChanged();
        this.isUpdateWeekView = false;
        if (getVisibility() != 0) {
            return;
        }
        this.isUsingScrollToCalendar = true;
        Calendar calendar = this.mDelegate.f4117r0;
        updateSelected(calendar, false);
        i iVar = this.mDelegate.f4113p0;
        if (iVar != null) {
            iVar.b(calendar, false);
        }
        o oVar = this.mDelegate.f4111o0;
        if (oVar != null) {
            ((com.ledger.jz.detail.h) oVar).c(calendar);
        }
        this.mParentLayout.h(a0.q(calendar, this.mDelegate.f4091b));
    }

    public void updateScheme() {
        for (int i10 = 0; i10 < getChildCount(); i10++) {
            ((e) getChildAt(i10)).d();
        }
    }

    public void updateSelected() {
        for (int i10 = 0; i10 < getChildCount(); i10++) {
            e eVar = (e) getChildAt(i10);
            eVar.setSelectedCalendar(this.mDelegate.f4117r0);
            eVar.invalidate();
        }
    }

    public void updateSelected(Calendar calendar, boolean z4) {
        v vVar = this.mDelegate;
        int iP = a0.p(calendar, vVar.W, vVar.Y, vVar.f4090a0, vVar.f4091b) - 1;
        this.isUsingScrollToCalendar = getCurrentItem() != iP;
        setCurrentItem(iP, z4);
        e eVar = (e) findViewWithTag(Integer.valueOf(iP));
        if (eVar != null) {
            eVar.setSelectedCalendar(calendar);
            eVar.invalidate();
        }
    }

    public void updateShowMode() {
        for (int i10 = 0; i10 < getChildCount(); i10++) {
            ((e) getChildAt(i10)).invalidate();
        }
    }

    public void updateSingleSelect() {
        if (this.mDelegate.d == 0) {
            return;
        }
        for (int i10 = 0; i10 < getChildCount(); i10++) {
            e eVar = (e) getChildAt(i10);
            if (!eVar.f4009o.contains(eVar.f3998a.f4117r0)) {
                eVar.v = -1;
                eVar.invalidate();
            }
        }
    }

    public final void updateStyle() {
        for (int i10 = 0; i10 < getChildCount(); i10++) {
            e eVar = (e) getChildAt(i10);
            eVar.f();
            eVar.invalidate();
        }
    }

    public void updateWeekStart() {
        if (getAdapter() == null) {
            return;
        }
        int count = getAdapter().getCount();
        v vVar = this.mDelegate;
        int iO = a0.o(vVar.W, vVar.Y, vVar.f4090a0, vVar.X, vVar.Z, vVar.f4092b0, vVar.f4091b);
        this.mWeekCount = iO;
        if (count != iO) {
            this.isUpdateWeekView = true;
            getAdapter().notifyDataSetChanged();
        }
        for (int i10 = 0; i10 < getChildCount(); i10++) {
            e eVar = (e) getChildAt(i10);
            int iIntValue = ((Integer) eVar.getTag()).intValue();
            v vVar2 = eVar.f3998a;
            Calendar calendarG = a0.g(vVar2.W, vVar2.Y, vVar2.f4090a0, iIntValue + 1, vVar2.f4091b);
            eVar.setSelectedCalendar(eVar.f3998a.f4117r0);
            eVar.setup(calendarG);
        }
        this.isUpdateWeekView = false;
        updateSelected(this.mDelegate.f4117r0, false);
    }

    public void updateWeekViewClass() {
        this.isUpdateWeekView = true;
        notifyAdapterDataSetChanged();
        this.isUpdateWeekView = false;
    }
}
