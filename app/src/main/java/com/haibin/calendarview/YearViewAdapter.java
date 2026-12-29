package com.haibin.calendarview;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
final class YearViewAdapter extends BaseRecyclerAdapter<Month> {
    private v mDelegate;
    private int mItemHeight;
    private int mItemWidth;

    public static class YearViewHolder extends RecyclerView.ViewHolder {
        YearView mYearView;

        public YearViewHolder(View view, v vVar) {
            super(view);
            YearView yearView = (YearView) view;
            this.mYearView = yearView;
            yearView.setup(vVar);
        }
    }

    public YearViewAdapter(Context context) {
        super(context);
    }

    /* JADX DEBUG: Method merged with bridge method: onBindViewHolder(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;Ljava/lang/Object;I)V */
    public void onBindViewHolder(RecyclerView.ViewHolder viewHolder, Month month, int i10) {
        YearView yearView = ((YearViewHolder) viewHolder).mYearView;
        int year = month.getYear();
        int month2 = month.getMonth();
        yearView.f4051p = year;
        yearView.f4052q = month2;
        yearView.f4053r = a0.i(year, month2, a0.h(year, month2), yearView.f4039a.f4091b);
        a0.l(yearView.f4051p, yearView.f4052q, yearView.f4039a.f4091b);
        int i11 = yearView.f4051p;
        int i12 = yearView.f4052q;
        v vVar = yearView.f4039a;
        yearView.f4045j = a0.s(i11, i12, vVar.h0, vVar.f4091b);
        yearView.f4054s = 6;
        Map map = yearView.f4039a.f4107m0;
        if (map != null && map.size() != 0) {
            for (Object obj : yearView.f4045j) {
                Calendar calendar = (Calendar) obj;
                if (yearView.f4039a.f4107m0.containsKey(calendar.toString())) {
                    Calendar calendar2 = (Calendar) yearView.f4039a.f4107m0.get(calendar.toString());
                    if (calendar2 != null) {
                        calendar.setScheme(TextUtils.isEmpty(calendar2.getScheme()) ? yearView.f4039a.V : calendar2.getScheme());
                        calendar.setSchemeColor(calendar2.getSchemeColor());
                        calendar.setSchemes(calendar2.getSchemes());
                    }
                } else {
                    calendar.setScheme("");
                    calendar.setSchemeColor(0);
                    calendar.setSchemes(null);
                }
            }
        }
        yearView.a(this.mItemWidth, this.mItemHeight);
    }
    public RecyclerView.ViewHolder onCreateDefaultViewHolder(ViewGroup viewGroup, int i10) {
        View yVar;
        if (TextUtils.isEmpty(this.mDelegate.S)) {
            yVar = new y(this.mContext);
        } else {
            try {
                yVar = (YearView) this.mDelegate.T.getConstructor(Context.class).newInstance(this.mContext);
            } catch (Exception e2) {
                e2.printStackTrace();
                yVar = new y(this.mContext);
            }
        }
        yVar.setLayoutParams(new RecyclerView.LayoutParams(-1, -1));
        return new YearViewHolder(yVar, this.mDelegate);
    }

    public final void setYearViewSize(int i10, int i11) {
        this.mItemWidth = i10;
        this.mItemHeight = i11;
    }

    public final void setup(v vVar) {
        this.mDelegate = vVar;
    }
}
