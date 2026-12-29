package com.cxincx.jz.setting.cycle;

import android.view.View;
import com.cxincx.jz.entity.CycleEntity;
import java.util.Calendar;

/* JADX INFO: loaded from: classes3.dex */
public final class l implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2181a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ CycleEntity f2182b;
    public final /* synthetic */ CycleEditActivity c;

    public /* synthetic */ l(CycleEditActivity cycleEditActivity, CycleEntity cycleEntity, int i10) {
        this.f2181a = i10;
        this.c = cycleEditActivity;
        this.f2182b = cycleEntity;
    }
    public final void onClick(View view) {
        switch (this.f2181a) {
            case 0:
                Calendar calendar = Calendar.getInstance();
                calendar.setTimeInMillis(this.f2182b.startTime);
                com.cxincx.jz.widget.dialog.d.c(this.c.getActivity(), calendar, new com.cxincx.jz.detail.widget.a(2, this));
                break;
            case 1:
                CycleEditActivity cycleEditActivity = this.c;
                com.cxincx.jz.widget.dialog.d.o(cycleEditActivity.getActivity(), cycleEditActivity.mTypeItems, false, new com.cxincx.jz.setting.auto.s(11, this));
                break;
            case 2:
                CycleEditActivity cycleEditActivity2 = this.c;
                com.cxincx.jz.widget.dialog.d.l(cycleEditActivity2.getActivity(), cycleEditActivity2.mEndModeItems, new com.cxincx.jz.setting.auto.s(12, this));
                break;
            case 3:
                com.cxincx.jz.widget.dialog.d.p(this.c.getActivity(), com.cxincx.jz.R.string.custom, this.f2182b.num, com.cxincx.jz.R.string.cycle_end_custom_edit_hint, 5, new com.cxincx.jz.main.home.f(19, this));
                break;
            default:
                CycleEntity cycleEntity = this.f2182b;
                int i10 = cycleEntity.endMode;
                CycleEditActivity cycleEditActivity3 = this.c;
                if (i10 != 2) {
                    Calendar calendar2 = Calendar.getInstance();
                    calendar2.setTimeInMillis(cycleEntity.endTime);
                    com.cxincx.jz.widget.dialog.d.c(cycleEditActivity3.getActivity(), calendar2, new com.cxincx.jz.detail.widget.a(3, this));
                } else {
                    com.cxincx.jz.widget.dialog.d.p(cycleEditActivity3.getActivity(), com.cxincx.jz.R.string.cycle_end_count_edit_title, cycleEntity.executeCount, com.cxincx.jz.R.string.cycle_end_count_edit_hint, 5, new com.cxincx.jz.main.home.f(20, this));
                }
                break;
        }
    }
}
