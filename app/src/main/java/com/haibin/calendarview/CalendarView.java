package com.haibin.calendarview;

import android.content.Context;
import android.content.res.TypedArray;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.internal.view.SupportMenu;
import androidx.viewpager.widget.ViewPager;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class CalendarView extends FrameLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final v f4034a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final MonthViewPager f4035b;
    public final WeekViewPager c;
    public final View d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final YearViewPager f4036e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public WeekBar f4037f;
    public CalendarLayout g;

    public CalendarView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        Class cls;
        Class cls2;
        v vVar = new v();
        vVar.f4121t0 = new HashMap();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, e0.CalendarView);
        if (z.f4136a == null) {
            if (a0.v == null) {
                a0.v = context.getResources().getStringArray(b0.trunk_string_array);
                context.getResources().getStringArray(b0.branch_string_array);
            }
            a0.c = context.getResources().getStringArray(b0.solar_term);
            z.f4136a = context.getResources().getStringArray(b0.lunar_first_of_month);
            z.f4137b = context.getResources().getStringArray(b0.tradition_festival);
            z.c = context.getResources().getStringArray(b0.lunar_str);
            z.d = context.getResources().getStringArray(b0.special_festivals);
            z.f4139f = context.getResources().getStringArray(b0.solar_festival);
        }
        vVar.v = (int) typedArrayObtainStyledAttributes.getDimension(e0.CalendarView_calendar_padding, 0.0f);
        vVar.f4124w = (int) typedArrayObtainStyledAttributes.getDimension(e0.CalendarView_calendar_padding_left, 0.0f);
        vVar.f4126x = (int) typedArrayObtainStyledAttributes.getDimension(e0.CalendarView_calendar_padding_right, 0.0f);
        int i10 = vVar.v;
        if (i10 != 0) {
            vVar.f4124w = i10;
            vVar.f4126x = i10;
        }
        vVar.f4098h = typedArrayObtainStyledAttributes.getColor(e0.CalendarView_scheme_text_color, -1);
        vVar.f4099i = typedArrayObtainStyledAttributes.getColor(e0.CalendarView_scheme_lunar_text_color, -1973791);
        int color = typedArrayObtainStyledAttributes.getColor(e0.CalendarView_scheme_theme_color, 1355796431);
        vVar.O = color;
        String string = typedArrayObtainStyledAttributes.getString(e0.CalendarView_month_view);
        String string2 = typedArrayObtainStyledAttributes.getString(e0.CalendarView_year_view);
        vVar.S = string2;
        String string3 = typedArrayObtainStyledAttributes.getString(e0.CalendarView_week_view);
        String string4 = typedArrayObtainStyledAttributes.getString(e0.CalendarView_week_bar_view);
        vVar.N = typedArrayObtainStyledAttributes.getDimensionPixelSize(e0.CalendarView_week_text_size, a0.d(context, 12.0f));
        vVar.g0 = (int) typedArrayObtainStyledAttributes.getDimension(e0.CalendarView_week_bar_height, a0.d(context, 40.0f));
        vVar.M = (int) typedArrayObtainStyledAttributes.getDimension(e0.CalendarView_week_line_margin, a0.d(context, 0.0f));
        String string5 = typedArrayObtainStyledAttributes.getString(e0.CalendarView_scheme_text);
        vVar.V = string5;
        if (TextUtils.isEmpty(string5)) {
            vVar.V = "记";
        }
        vVar.f4100i0 = typedArrayObtainStyledAttributes.getBoolean(e0.CalendarView_month_view_scrollable, true);
        vVar.f4102j0 = typedArrayObtainStyledAttributes.getBoolean(e0.CalendarView_week_view_scrollable, true);
        vVar.f4104k0 = typedArrayObtainStyledAttributes.getBoolean(e0.CalendarView_year_view_scrollable, true);
        vVar.f4089a = typedArrayObtainStyledAttributes.getInt(e0.CalendarView_month_view_auto_select_day, 0);
        vVar.c = typedArrayObtainStyledAttributes.getInt(e0.CalendarView_month_view_show_mode, 0);
        vVar.f4091b = typedArrayObtainStyledAttributes.getInt(e0.CalendarView_week_start_with, 1);
        vVar.d = typedArrayObtainStyledAttributes.getInt(e0.CalendarView_select_mode, 0);
        vVar.u0 = typedArrayObtainStyledAttributes.getInt(e0.CalendarView_max_multi_select_size, Integer.MAX_VALUE);
        vVar.f4127x0 = typedArrayObtainStyledAttributes.getInt(e0.CalendarView_min_select_range, -1);
        int i11 = typedArrayObtainStyledAttributes.getInt(e0.CalendarView_max_select_range, -1);
        vVar.f4129y0 = i11;
        int i12 = vVar.f4127x0;
        if (i12 <= i11 || i11 <= 0) {
            if (i12 <= 0) {
                vVar.f4127x0 = -1;
            } else {
                vVar.f4127x0 = i12;
            }
            if (i11 <= 0) {
                vVar.f4129y0 = -1;
            } else {
                vVar.f4129y0 = i11;
            }
        } else {
            vVar.f4129y0 = i12;
            vVar.f4127x0 = i12;
        }
        vVar.L = typedArrayObtainStyledAttributes.getColor(e0.CalendarView_week_background, -1);
        vVar.J = typedArrayObtainStyledAttributes.getColor(e0.CalendarView_week_line_background, 0);
        vVar.K = typedArrayObtainStyledAttributes.getColor(e0.CalendarView_year_view_background, -1);
        vVar.g = typedArrayObtainStyledAttributes.getColor(e0.CalendarView_week_text_color, -13421773);
        int color2 = typedArrayObtainStyledAttributes.getColor(e0.CalendarView_current_day_text_color, SupportMenu.CATEGORY_MASK);
        vVar.f4095e = color2;
        vVar.f4097f = typedArrayObtainStyledAttributes.getColor(e0.CalendarView_current_day_lunar_text_color, SupportMenu.CATEGORY_MASK);
        vVar.P = typedArrayObtainStyledAttributes.getColor(e0.CalendarView_selected_theme_color, 1355796431);
        vVar.f4105l = typedArrayObtainStyledAttributes.getColor(e0.CalendarView_selected_text_color, -15658735);
        vVar.f4106m = typedArrayObtainStyledAttributes.getColor(e0.CalendarView_selected_lunar_text_color, -15658735);
        vVar.f4103k = typedArrayObtainStyledAttributes.getColor(e0.CalendarView_current_month_text_color, -15658735);
        vVar.f4101j = typedArrayObtainStyledAttributes.getColor(e0.CalendarView_other_month_text_color, -1973791);
        vVar.f4108n = typedArrayObtainStyledAttributes.getColor(e0.CalendarView_current_month_lunar_text_color, -1973791);
        vVar.f4110o = typedArrayObtainStyledAttributes.getColor(e0.CalendarView_other_month_lunar_text_color, -1973791);
        vVar.W = typedArrayObtainStyledAttributes.getInt(e0.CalendarView_min_year, 1971);
        vVar.X = typedArrayObtainStyledAttributes.getInt(e0.CalendarView_max_year, 2055);
        vVar.Y = typedArrayObtainStyledAttributes.getInt(e0.CalendarView_min_year_month, 1);
        vVar.Z = typedArrayObtainStyledAttributes.getInt(e0.CalendarView_max_year_month, 12);
        vVar.f4090a0 = typedArrayObtainStyledAttributes.getInt(e0.CalendarView_min_year_day, 1);
        vVar.f4092b0 = typedArrayObtainStyledAttributes.getInt(e0.CalendarView_max_year_day, -1);
        vVar.f4093c0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(e0.CalendarView_day_text_size, a0.d(context, 16.0f));
        vVar.f4094d0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(e0.CalendarView_lunar_text_size, a0.d(context, 10.0f));
        vVar.f4096e0 = (int) typedArrayObtainStyledAttributes.getDimension(e0.CalendarView_calendar_height, a0.d(context, 56.0f));
        vVar.f0 = typedArrayObtainStyledAttributes.getBoolean(e0.CalendarView_calendar_match_parent, false);
        vVar.f4128y = typedArrayObtainStyledAttributes.getDimensionPixelSize(e0.CalendarView_year_view_month_text_size, a0.d(context, 18.0f));
        vVar.f4130z = typedArrayObtainStyledAttributes.getDimensionPixelSize(e0.CalendarView_year_view_day_text_size, a0.d(context, 7.0f));
        vVar.D = typedArrayObtainStyledAttributes.getColor(e0.CalendarView_year_view_month_text_color, -15658735);
        vVar.E = typedArrayObtainStyledAttributes.getColor(e0.CalendarView_year_view_day_text_color, -15658735);
        vVar.F = typedArrayObtainStyledAttributes.getColor(e0.CalendarView_year_view_scheme_color, color);
        vVar.I = typedArrayObtainStyledAttributes.getColor(e0.CalendarView_year_view_week_text_color, -13421773);
        vVar.H = typedArrayObtainStyledAttributes.getColor(e0.CalendarView_year_view_current_day_text_color, color2);
        vVar.G = typedArrayObtainStyledAttributes.getColor(e0.CalendarView_year_view_select_text_color, -13421773);
        vVar.A = typedArrayObtainStyledAttributes.getDimensionPixelSize(e0.CalendarView_year_view_week_text_size, a0.d(context, 8.0f));
        vVar.B = typedArrayObtainStyledAttributes.getDimensionPixelSize(e0.CalendarView_year_view_month_height, a0.d(context, 32.0f));
        vVar.C = typedArrayObtainStyledAttributes.getDimensionPixelSize(e0.CalendarView_year_view_week_height, a0.d(context, 0.0f));
        int dimension = (int) typedArrayObtainStyledAttributes.getDimension(e0.CalendarView_year_view_padding, a0.d(context, 12.0f));
        vVar.f4112p = (int) typedArrayObtainStyledAttributes.getDimension(e0.CalendarView_year_view_padding_left, a0.d(context, 12.0f));
        vVar.f4114q = (int) typedArrayObtainStyledAttributes.getDimension(e0.CalendarView_year_view_padding_right, a0.d(context, 12.0f));
        if (dimension != 0) {
            vVar.f4112p = dimension;
            vVar.f4114q = dimension;
        }
        vVar.f4120t = (int) typedArrayObtainStyledAttributes.getDimension(e0.CalendarView_year_view_month_padding_top, a0.d(context, 4.0f));
        vVar.f4122u = (int) typedArrayObtainStyledAttributes.getDimension(e0.CalendarView_year_view_month_padding_bottom, a0.d(context, 4.0f));
        vVar.f4116r = (int) typedArrayObtainStyledAttributes.getDimension(e0.CalendarView_year_view_month_padding_left, a0.d(context, 4.0f));
        vVar.f4118s = (int) typedArrayObtainStyledAttributes.getDimension(e0.CalendarView_year_view_month_padding_right, a0.d(context, 4.0f));
        if (vVar.W <= 1900) {
            vVar.W = 1900;
        }
        if (vVar.X >= 2099) {
            vVar.X = 2099;
        }
        typedArrayObtainStyledAttributes.recycle();
        vVar.h0 = new Calendar();
        Date date = new Date();
        vVar.h0.setYear(Integer.parseInt(new SimpleDateFormat("yyyy").format(date)));
        vVar.h0.setMonth(Integer.parseInt(new SimpleDateFormat("MM").format(date)));
        vVar.h0.setDay(Integer.parseInt(new SimpleDateFormat("dd").format(date)));
        vVar.h0.setCurrentDay(true);
        z.f(vVar.h0);
        int i13 = vVar.W;
        int i14 = vVar.Y;
        int i15 = vVar.X;
        int i16 = vVar.Z;
        vVar.W = i13;
        vVar.Y = i14;
        vVar.X = i15;
        vVar.Z = i16;
        if (i15 < vVar.h0.getYear()) {
            vVar.X = vVar.h0.getYear();
        }
        if (vVar.f4092b0 == -1) {
            vVar.f4092b0 = a0.h(vVar.X, vVar.Z);
        }
        vVar.l0 = (vVar.h0.getMonth() + ((vVar.h0.getYear() - vVar.W) * 12)) - vVar.Y;
        try {
            if (TextUtils.isEmpty(string4)) {
                cls2 = WeekBar.class;
                vVar.U = cls2;
            } else {
                cls2 = Class.forName(string4);
            }
            vVar.U = cls2;
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        try {
            if (TextUtils.isEmpty(string2)) {
                cls = y.class;
                vVar.T = cls;
            } else {
                cls = Class.forName(string2);
            }
            vVar.T = cls;
        } catch (Exception e5) {
            e5.printStackTrace();
        }
        try {
            vVar.Q = TextUtils.isEmpty(string) ? w.class : Class.forName(string);
        } catch (Exception e10) {
            e10.printStackTrace();
        }
        try {
            vVar.R = TextUtils.isEmpty(string3) ? x.class : Class.forName(string3);
        } catch (Exception e11) {
            e11.printStackTrace();
        }
        this.f4034a = vVar;
        LayoutInflater.from(context).inflate(d0.cv_layout_calendar_view, (ViewGroup) this, true);
        FrameLayout frameLayout = (FrameLayout) findViewById(c0.frameContent);
        WeekViewPager weekViewPager = (WeekViewPager) findViewById(c0.vp_week);
        this.c = weekViewPager;
        weekViewPager.setup(vVar);
        try {
            this.f4037f = (WeekBar) vVar.U.getConstructor(Context.class).newInstance(getContext());
        } catch (Exception e12) {
            e12.printStackTrace();
        }
        frameLayout.addView(this.f4037f, 2);
        this.f4037f.setup(vVar);
        this.f4037f.a(vVar.f4091b);
        View viewFindViewById = findViewById(c0.line);
        this.d = viewFindViewById;
        viewFindViewById.setBackgroundColor(vVar.J);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.d.getLayoutParams();
        int i17 = vVar.M;
        layoutParams.setMargins(i17, vVar.g0, i17, 0);
        this.d.setLayoutParams(layoutParams);
        MonthViewPager monthViewPager = (MonthViewPager) findViewById(c0.vp_month);
        this.f4035b = monthViewPager;
        monthViewPager.mWeekPager = this.c;
        monthViewPager.mWeekBar = this.f4037f;
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) monthViewPager.getLayoutParams();
        layoutParams2.setMargins(0, a0.d(context, 1.0f) + vVar.g0, 0, 0);
        this.c.setLayoutParams(layoutParams2);
        YearViewPager yearViewPager = (YearViewPager) findViewById(c0.selectLayout);
        this.f4036e = yearViewPager;
        yearViewPager.setPadding(vVar.f4112p, 0, vVar.f4114q, 0);
        this.f4036e.setBackgroundColor(vVar.K);
        this.f4036e.addOnPageChangeListener(new ViewPager.OnPageChangeListener() { // from class: com.haibin.calendarview.CalendarView.1
            public void onPageScrollStateChanged(int i18) {
            }
            public void onPageScrolled(int i18, float f3, int i19) {
            }
            public void onPageSelected(int i18) {
                if (CalendarView.this.c.getVisibility() == 0) {
                    return;
                }
                CalendarView.this.f4034a.getClass();
            }
        });
        vVar.f4113p0 = new i(this);
        if (vVar.d != 0) {
            vVar.f4117r0 = new Calendar();
        } else if (a(vVar.h0)) {
            vVar.f4117r0 = vVar.b();
        } else {
            vVar.f4117r0 = vVar.d();
        }
        vVar.f4119s0 = vVar.f4117r0;
        this.f4037f.getClass();
        this.f4035b.setup(vVar);
        this.f4035b.setCurrentItem(vVar.l0);
        this.f4036e.setOnMonthSelectedListener(new i(this));
        this.f4036e.setup(vVar);
        this.c.updateSelected(vVar.b(), false);
    }

    private void setShowMode(int i10) {
        if (i10 == 0 || i10 == 1 || i10 == 2) {
            v vVar = this.f4034a;
            if (vVar.c == i10) {
                return;
            }
            vVar.c = i10;
            this.c.updateShowMode();
            this.f4035b.updateShowMode();
            this.c.notifyDataSetChanged();
        }
    }

    private void setWeekStart(int i10) {
        if (i10 == 1 || i10 == 2 || i10 == 7) {
            v vVar = this.f4034a;
            if (i10 == vVar.f4091b) {
                return;
            }
            vVar.f4091b = i10;
            this.f4037f.a(i10);
            WeekBar weekBar = this.f4037f;
            Calendar calendar = vVar.f4117r0;
            weekBar.getClass();
            this.c.updateWeekStart();
            this.f4035b.updateWeekStart();
            this.f4036e.updateWeekStart();
        }
    }

    public final boolean a(Calendar calendar) {
        v vVar = this.f4034a;
        return vVar != null && a0.u(calendar, vVar);
    }

    public final boolean b(Calendar calendar) {
        k kVar = this.f4034a.f4109n0;
        return kVar != null && ((com.cxincx.jz.detail.h) kVar).b(calendar);
    }

    public final void c(int i10, int i11, int i12) {
        Calendar calendar = new Calendar();
        calendar.setYear(i10);
        calendar.setMonth(i11);
        calendar.setDay(i12);
        if (calendar.isAvailable() && a(calendar)) {
            v vVar = this.f4034a;
            k kVar = vVar.f4109n0;
            if (kVar != null && ((com.cxincx.jz.detail.h) kVar).b(calendar)) {
                vVar.f4109n0.getClass();
            } else if (this.c.getVisibility() == 0) {
                this.c.scrollToCalendar(i10, i11, i12, false, true);
            } else {
                this.f4035b.scrollToCalendar(i10, i11, i12, false, true);
            }
        }
    }

    public final void d() {
        setWeekStart(2);
    }

    public final void e() {
        setWeekStart(7);
    }

    public final void f() {
        setWeekStart(1);
    }

    public final void g() {
        this.f4037f.a(this.f4034a.f4091b);
        this.f4036e.update();
        this.f4035b.updateScheme();
        this.c.updateScheme();
    }

    public int getCurDay() {
        return this.f4034a.h0.getDay();
    }

    public int getCurMonth() {
        return this.f4034a.h0.getMonth();
    }

    public int getCurYear() {
        return this.f4034a.h0.getYear();
    }

    public List<Calendar> getCurrentMonthCalendars() {
        return this.f4035b.getCurrentMonthCalendars();
    }

    public List<Calendar> getCurrentWeekCalendars() {
        return this.c.getCurrentWeekCalendars();
    }

    public final int getMaxMultiSelectSize() {
        return this.f4034a.u0;
    }

    public Calendar getMaxRangeCalendar() {
        return this.f4034a.c();
    }

    public final int getMaxSelectRange() {
        return this.f4034a.f4129y0;
    }

    public Calendar getMinRangeCalendar() {
        return this.f4034a.d();
    }

    public final int getMinSelectRange() {
        return this.f4034a.f4127x0;
    }

    public MonthViewPager getMonthViewPager() {
        return this.f4035b;
    }

    public final List<Calendar> getMultiSelectCalendars() {
        ArrayList arrayList = new ArrayList();
        v vVar = this.f4034a;
        if (vVar.f4121t0.size() == 0) {
            return arrayList;
        }
        arrayList.addAll(vVar.f4121t0.values());
        Collections.sort(arrayList);
        return arrayList;
    }

    public final List<Calendar> getSelectCalendarRange() {
        v vVar = this.f4034a;
        if (vVar.d != 2) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        if (vVar.f4123v0 != null && vVar.f4125w0 != null) {
            java.util.Calendar calendar = java.util.Calendar.getInstance();
            calendar.set(vVar.f4123v0.getYear(), vVar.f4123v0.getMonth() - 1, vVar.f4123v0.getDay());
            calendar.set(vVar.f4125w0.getYear(), vVar.f4125w0.getMonth() - 1, vVar.f4125w0.getDay());
            long timeInMillis = calendar.getTimeInMillis();
            for (long timeInMillis2 = calendar.getTimeInMillis(); timeInMillis2 <= timeInMillis; timeInMillis2 += 86400000) {
                calendar.setTimeInMillis(timeInMillis2);
                Calendar calendar2 = new Calendar();
                calendar2.setYear(calendar.get(1));
                calendar2.setMonth(calendar.get(2) + 1);
                calendar2.setDay(calendar.get(5));
                z.f(calendar2);
                Map map = vVar.f4107m0;
                if (map != null && map.size() != 0) {
                    String string = calendar2.toString();
                    if (vVar.f4107m0.containsKey(string)) {
                        calendar2.mergeScheme((Calendar) vVar.f4107m0.get(string), vVar.V);
                    }
                }
                k kVar = vVar.f4109n0;
                if (kVar == null || !((com.cxincx.jz.detail.h) kVar).b(calendar2)) {
                    arrayList.add(calendar2);
                }
            }
            vVar.a(arrayList);
        }
        return arrayList;
    }

    public Calendar getSelectedCalendar() {
        return this.f4034a.f4117r0;
    }

    public WeekViewPager getWeekViewPager() {
        return this.c;
    }
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (getParent() == null || !(getParent() instanceof CalendarLayout)) {
            return;
        }
        CalendarLayout calendarLayout = (CalendarLayout) getParent();
        this.g = calendarLayout;
        this.f4035b.mParentLayout = calendarLayout;
        this.c.mParentLayout = calendarLayout;
        calendarLayout.getClass();
        this.g.setup(this.f4034a);
        CalendarLayout calendarLayout2 = this.g;
        int i10 = calendarLayout2.f4022j;
        if ((calendarLayout2.f4017b != 1 && i10 != 1) || i10 == 2) {
            calendarLayout2.f4033u.getClass();
        } else if (calendarLayout2.f4020h != null) {
            calendarLayout2.post(new f(calendarLayout2, 2));
        } else {
            calendarLayout2.f4019f.setVisibility(0);
            calendarLayout2.d.setVisibility(8);
        }
    }
    public final void onMeasure(int i10, int i11) {
        int size = View.MeasureSpec.getSize(i11);
        v vVar = this.f4034a;
        if (vVar == null || !vVar.f0) {
            super.onMeasure(i10, i11);
        } else {
            setCalendarItemHeight((size - vVar.g0) / 6);
            super.onMeasure(i10, i11);
        }
    }
    public final void onRestoreInstanceState(Parcelable parcelable) {
        Bundle bundle = (Bundle) parcelable;
        Parcelable parcelable2 = bundle.getParcelable("super");
        Calendar calendar = (Calendar) bundle.getSerializable("selected_calendar");
        v vVar = this.f4034a;
        vVar.f4117r0 = calendar;
        vVar.f4119s0 = (Calendar) bundle.getSerializable("index_calendar");
        o oVar = vVar.f4111o0;
        if (oVar != null) {
            ((com.cxincx.jz.detail.h) oVar).c(vVar.f4117r0);
        }
        Calendar calendar2 = vVar.f4119s0;
        if (calendar2 != null) {
            c(calendar2.getYear(), vVar.f4119s0.getMonth(), vVar.f4119s0.getDay());
        }
        g();
        super.onRestoreInstanceState(parcelable2);
    }
    public final Parcelable onSaveInstanceState() {
        v vVar = this.f4034a;
        if (vVar == null) {
            return super.onSaveInstanceState();
        }
        Bundle bundle = new Bundle();
        bundle.putParcelable("super", super.onSaveInstanceState());
        bundle.putSerializable("selected_calendar", vVar.f4117r0);
        bundle.putSerializable("index_calendar", vVar.f4119s0);
        return bundle;
    }

    public final void setCalendarItemHeight(int i10) {
        v vVar = this.f4034a;
        if (vVar.f4096e0 == i10) {
            return;
        }
        vVar.f4096e0 = i10;
        this.f4035b.updateItemHeight();
        this.c.updateItemHeight();
        CalendarLayout calendarLayout = this.g;
        if (calendarLayout == null) {
            return;
        }
        v vVar2 = calendarLayout.f4033u;
        calendarLayout.f4032t = vVar2.f4096e0;
        if (calendarLayout.f4020h == null) {
            return;
        }
        Calendar calendar = vVar2.f4119s0;
        calendarLayout.h(a0.q(calendar, vVar2.f4091b));
        if (calendarLayout.f4033u.c == 0) {
            calendarLayout.f4023k = calendarLayout.f4032t * 5;
        } else {
            calendarLayout.f4023k = a0.j(calendar.getYear(), calendar.getMonth(), calendarLayout.f4032t, calendarLayout.f4033u.f4091b) - calendarLayout.f4032t;
        }
        calendarLayout.e();
        if (calendarLayout.f4019f.getVisibility() == 0) {
            calendarLayout.f4020h.setTranslationY(-calendarLayout.f4023k);
        }
    }

    public void setCalendarPadding(int i10) {
        v vVar = this.f4034a;
        if (vVar == null) {
            return;
        }
        vVar.v = i10;
        vVar.f4124w = i10;
        vVar.f4126x = i10;
        g();
    }

    public void setCalendarPaddingLeft(int i10) {
        v vVar = this.f4034a;
        if (vVar == null) {
            return;
        }
        vVar.f4124w = i10;
        g();
    }

    public void setCalendarPaddingRight(int i10) {
        v vVar = this.f4034a;
        if (vVar == null) {
            return;
        }
        vVar.f4126x = i10;
        g();
    }

    public final void setMaxMultiSelectSize(int i10) {
        this.f4034a.u0 = i10;
    }

    public final void setMonthView(Class<?> cls) {
        if (cls == null) {
            return;
        }
        v vVar = this.f4034a;
        if (vVar.Q.equals(cls)) {
            return;
        }
        vVar.Q = cls;
        this.f4035b.updateMonthViewClass();
    }

    public final void setMonthViewScrollable(boolean z4) {
        this.f4034a.f4100i0 = z4;
    }

    public final void setOnCalendarInterceptListener(k kVar) {
        v vVar = this.f4034a;
        if (kVar == null) {
            vVar.f4109n0 = null;
        }
        if (kVar == null || vVar.d == 0) {
            return;
        }
        vVar.f4109n0 = kVar;
        if (((com.cxincx.jz.detail.h) kVar).b(vVar.f4117r0)) {
            vVar.f4117r0 = new Calendar();
        }
    }

    public void setOnCalendarLongClickListener(l lVar) {
        this.f4034a.getClass();
    }

    public final void setOnCalendarMultiSelectListener(m mVar) {
        this.f4034a.getClass();
    }

    public final void setOnCalendarRangeSelectListener(n nVar) {
        this.f4034a.getClass();
    }

    public void setOnCalendarSelectListener(o oVar) {
        v vVar = this.f4034a;
        vVar.f4111o0 = oVar;
        if (oVar != null && vVar.d == 0 && a(vVar.f4117r0)) {
            vVar.e();
        }
    }

    public final void setOnClickCalendarPaddingListener(p pVar) {
        v vVar = this.f4034a;
        if (pVar == null) {
            vVar.getClass();
        }
        if (pVar == null) {
            return;
        }
        vVar.getClass();
    }

    public void setOnMonthChangeListener(q qVar) {
        this.f4034a.f4115q0 = qVar;
    }

    public void setOnViewChangeListener(r rVar) {
        this.f4034a.getClass();
    }

    public void setOnWeekChangeListener(s sVar) {
        this.f4034a.getClass();
    }

    public void setOnYearChangeListener(t tVar) {
        this.f4034a.getClass();
    }

    public void setOnYearViewChangeListener(u uVar) {
        this.f4034a.getClass();
    }

    public final void setSchemeDate(Map<String, Calendar> map) {
        v vVar = this.f4034a;
        vVar.f4107m0 = map;
        vVar.e();
        this.f4036e.update();
        this.f4035b.updateScheme();
        this.c.updateScheme();
    }

    public final void setSelectEndCalendar(Calendar calendar) {
        Calendar calendar2;
        int iDiffer;
        v vVar = this.f4034a;
        int i10 = vVar.d;
        if (i10 == 2 && (calendar2 = vVar.f4123v0) != null && i10 == 2 && calendar != null && !b(calendar2) && !b(calendar) && (iDiffer = calendar.differ(calendar2)) >= 0 && a(calendar2) && a(calendar)) {
            int i11 = vVar.f4127x0;
            if (i11 == -1 || i11 <= iDiffer + 1) {
                int i12 = vVar.f4129y0;
                if (i12 == -1 || i12 >= iDiffer + 1) {
                    if (i11 == -1 && iDiffer == 0) {
                        vVar.f4123v0 = calendar2;
                        vVar.f4125w0 = null;
                        c(calendar2.getYear(), calendar2.getMonth(), calendar2.getDay());
                    } else {
                        vVar.f4123v0 = calendar2;
                        vVar.f4125w0 = calendar;
                        c(calendar2.getYear(), calendar2.getMonth(), calendar2.getDay());
                    }
                }
            }
        }
    }

    public final void setSelectStartCalendar(Calendar calendar) {
        v vVar = this.f4034a;
        if (vVar.d == 2 && calendar != null && a(calendar) && !b(calendar)) {
            vVar.f4125w0 = null;
            vVar.f4123v0 = calendar;
            c(calendar.getYear(), calendar.getMonth(), calendar.getDay());
        }
    }

    public final void setWeekBar(Class<?> cls) {
        if (cls == null) {
            return;
        }
        v vVar = this.f4034a;
        if (vVar.U.equals(cls)) {
            return;
        }
        vVar.U = cls;
        FrameLayout frameLayout = (FrameLayout) findViewById(c0.frameContent);
        frameLayout.removeView(this.f4037f);
        try {
            this.f4037f = (WeekBar) cls.getConstructor(Context.class).newInstance(getContext());
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        frameLayout.addView(this.f4037f, 2);
        this.f4037f.setup(vVar);
        this.f4037f.a(vVar.f4091b);
        MonthViewPager monthViewPager = this.f4035b;
        WeekBar weekBar = this.f4037f;
        monthViewPager.mWeekBar = weekBar;
        Calendar calendar = vVar.f4117r0;
        int i10 = vVar.f4091b;
        weekBar.getClass();
    }

    public final void setWeekView(Class<?> cls) {
        if (cls == null) {
            return;
        }
        v vVar = this.f4034a;
        if (vVar.U.equals(cls)) {
            return;
        }
        vVar.R = cls;
        this.c.updateWeekViewClass();
    }

    public final void setWeekViewScrollable(boolean z4) {
        this.f4034a.f4102j0 = z4;
    }

    public final void setYearViewScrollable(boolean z4) {
        this.f4034a.f4104k0 = z4;
    }
}
