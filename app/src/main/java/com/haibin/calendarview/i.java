package com.haibin.calendarview;

/* JADX INFO: loaded from: classes4.dex */
public final class i implements g0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ CalendarView f4086a;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [com.haibin.calendarview.CalendarView.<init>(android.content.Context, android.util.AttributeSet):void] */
    public /* synthetic */ i(CalendarView calendarView) {
        this.f4086a = calendarView;
    }

    public void a(Calendar calendar, boolean z4) {
        int year = calendar.getYear();
        CalendarView calendarView = this.f4086a;
        v vVar = calendarView.f4034a;
        if (year == vVar.h0.getYear() && calendar.getMonth() == vVar.h0.getMonth() && calendarView.f4035b.getCurrentItem() != vVar.l0) {
            return;
        }
        vVar.f4119s0 = calendar;
        if (vVar.d == 0 || z4) {
            vVar.f4117r0 = calendar;
        }
        calendarView.c.updateSelected(calendar, false);
        calendarView.f4035b.updateSelected();
        if (calendarView.f4037f != null) {
            int i10 = vVar.d;
        }
    }

    public void b(Calendar calendar, boolean z4) {
        CalendarView calendarView = this.f4086a;
        v vVar = calendarView.f4034a;
        vVar.f4119s0 = calendar;
        if (vVar.d == 0 || z4 || calendar.equals(vVar.f4117r0)) {
            vVar.f4117r0 = calendar;
        }
        int month = (vVar.f4119s0.getMonth() + ((calendar.getYear() - vVar.W) * 12)) - vVar.Y;
        calendarView.c.updateSingleSelect();
        calendarView.f4035b.setCurrentItem(month, false);
        calendarView.f4035b.updateSelected();
        if (calendarView.f4037f != null) {
            if (vVar.d == 0 || z4 || vVar.f4119s0.equals(vVar.f4117r0)) {
                WeekBar weekBar = calendarView.f4037f;
                int i10 = vVar.f4091b;
                weekBar.getClass();
            }
        }
    }
}
