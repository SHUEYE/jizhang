package com.cxincx.jz.detail;

import android.view.View;
import com.cxincx.jz.base.XXBaseActivity;
import com.cxincx.jz.detail.vm.DetailCalendarViewModel;
import com.cxincx.jz.widget.CommonDatePickerDialog;
import com.yalantis.ucrop.view.CropImageView;
import java.util.Calendar;
import java.util.Date;

/* JADX INFO: loaded from: classes3.dex */
public final class m implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1393a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ DetailCalendarViewModel f1394b;
    public final /* synthetic */ DetailCalendarActivity c;

    public /* synthetic */ m(DetailCalendarActivity detailCalendarActivity, DetailCalendarViewModel detailCalendarViewModel, int i10) {
        this.f1393a = i10;
        this.c = detailCalendarActivity;
        this.f1394b = detailCalendarViewModel;
    }
    public final void onClick(View view) {
        boolean zX;
        switch (this.f1393a) {
            case 0:
                Calendar calendar = Calendar.getInstance();
                DetailCalendarViewModel detailCalendarViewModel = this.f1394b;
                calendar.set(detailCalendarViewModel.getYear(), detailCalendarViewModel.getMonth() - 1, 1);
                XXBaseActivity<?> activity = this.c.getActivity();
                int i10 = com.cxincx.jz.R.string.detail_calendar_month_title;
                Date time = calendar.getTime();
                i iVar = new i(17, this);
                synchronized (com.cxincx.jz.core.util.d.class) {
                    zX = com.cxincx.jz.core.util.d.x(CropImageView.DEFAULT_IMAGE_TO_CROP_BOUNDS_ANIM_DURATION);
                }
                if (zX) {
                    return;
                }
                CommonDatePickerDialog.show(activity, activity.getString(i10), time != null ? time.getTime() : System.currentTimeMillis(), 1, new com.cxincx.jz.setting.export.p(14, iVar));
                return;
            default:
                Calendar calendar2 = Calendar.getInstance();
                DetailCalendarViewModel detailCalendarViewModel2 = this.f1394b;
                calendar2.set(detailCalendarViewModel2.getYear(), detailCalendarViewModel2.getMonth() - 1, detailCalendarViewModel2.getDay());
                DetailCreateStarter.startToCreateNew(this.c.getActivity(), calendar2.getTimeInMillis());
                return;
        }
    }
}
