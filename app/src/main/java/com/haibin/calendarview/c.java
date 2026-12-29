package com.haibin.calendarview;

import android.view.View;
import android.view.animation.LinearInterpolator;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: classes4.dex */
public abstract class c implements View.OnClickListener {
    public final void onClick(View view) {
        Month item;
        RecyclerView.ViewHolder viewHolder = (RecyclerView.ViewHolder) view.getTag();
        int adapterPosition = viewHolder.getAdapterPosition();
        viewHolder.getItemId();
        BaseRecyclerAdapter baseRecyclerAdapter = ((b) this).f4077a;
        if (baseRecyclerAdapter.onItemClickListener != null) {
            YearRecyclerView yearRecyclerView = (YearRecyclerView) ((com.ledger.jz.setting.export.p) baseRecyclerAdapter.onItemClickListener).f2265b;
            if (yearRecyclerView.mListener == null || yearRecyclerView.mDelegate == null || (item = yearRecyclerView.mAdapter.getItem(adapterPosition)) == null) {
                return;
            }
            int year = item.getYear();
            int month = item.getMonth();
            int i10 = yearRecyclerView.mDelegate.W;
            int i11 = yearRecyclerView.mDelegate.Y;
            int i12 = yearRecyclerView.mDelegate.X;
            int i13 = yearRecyclerView.mDelegate.Z;
            if (year < i10 || year > i12) {
                return;
            }
            if (year != i10 || month >= i11) {
                if (year != i12 || month <= i13) {
                    g0 g0Var = yearRecyclerView.mListener;
                    int year2 = item.getYear();
                    int month2 = item.getMonth();
                    CalendarView calendarView = ((i) g0Var).f4086a;
                    v vVar = calendarView.f4034a;
                    int i14 = (((year2 - vVar.W) * 12) + month2) - vVar.Y;
                    calendarView.f4036e.setVisibility(8);
                    calendarView.f4037f.setVisibility(0);
                    if (i14 == calendarView.f4035b.getCurrentItem()) {
                        o oVar = vVar.f4111o0;
                        if (oVar != null && vVar.d != 1) {
                            ((com.ledger.jz.detail.h) oVar).c(vVar.f4117r0);
                        }
                    } else {
                        calendarView.f4035b.setCurrentItem(i14, false);
                    }
                    calendarView.f4037f.animate().translationY(0.0f).setInterpolator(new LinearInterpolator()).setDuration(280L).setListener(new j(calendarView, 0));
                    calendarView.f4035b.animate().scaleX(1.0f).scaleY(1.0f).setDuration(180L).setInterpolator(new LinearInterpolator()).setListener(new j(calendarView, 1));
                    vVar.getClass();
                    yearRecyclerView.mDelegate.getClass();
                }
            }
        }
    }
}
