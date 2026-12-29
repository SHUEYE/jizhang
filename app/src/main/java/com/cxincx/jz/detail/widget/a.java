package com.cxincx.jz.detail.widget;

import android.app.DatePickerDialog;
import android.widget.DatePicker;
import com.cxincx.jz.entity.CycleEntity;
import java.util.Calendar;

/* JADX INFO: loaded from: classes3.dex */
public final class a implements DatePickerDialog.OnDateSetListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1633a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f1634b;

    public /* synthetic */ a(int i10, Object obj) {
        this.f1633a = i10;
        this.f1634b = obj;
    }
    public final void onDateSet(DatePicker datePicker, int i10, int i11, int i12) {
        switch (this.f1633a) {
            case 0:
                Calendar calendar = Calendar.getInstance();
                calendar.set(i10, i11, i12, 0, 0, 0);
                ((com.cxincx.jz.detail.i) this.f1634b).i(calendar.getTime());
                break;
            case 1:
                Calendar calendar2 = Calendar.getInstance();
                calendar2.set(i10, i11, i12, 0, 0, 0);
                ((com.cxincx.jz.detail.i) ((com.cxincx.jz.account.p) this.f1634b).f1180b).i(calendar2.getTime());
                break;
            case 2:
                Calendar calendar3 = Calendar.getInstance();
                calendar3.set(i10, i11, i12, 0, 0, 0);
                com.cxincx.jz.setting.cycle.l lVar = (com.cxincx.jz.setting.cycle.l) this.f1634b;
                CycleEntity cycleEntity = lVar.f2182b;
                long timeInMillis = calendar3.getTimeInMillis();
                cycleEntity.startTime = timeInMillis;
                cycleEntity.nextCreateTime = timeInMillis;
                lVar.c.mBinding.tvStartTime.setText(o1.h.v(cycleEntity.startTime));
                break;
            case 3:
                Calendar calendar4 = Calendar.getInstance();
                calendar4.set(i10, i11, i12, 23, 59, 59);
                com.cxincx.jz.setting.cycle.l lVar2 = (com.cxincx.jz.setting.cycle.l) this.f1634b;
                CycleEntity cycleEntity2 = lVar2.f2182b;
                cycleEntity2.endTime = calendar4.getTimeInMillis();
                lVar2.c.mBinding.tvEndTime.setText(o1.h.v(cycleEntity2.endTime));
                break;
            default:
                Calendar calendar5 = Calendar.getInstance();
                calendar5.set(i10, i11, i12, 0, 0, 0);
                com.cxincx.jz.setting.cycle.r rVar = (com.cxincx.jz.setting.cycle.r) this.f1634b;
                CycleEntity cycleEntity3 = rVar.f2191b;
                long timeInMillis2 = calendar5.getTimeInMillis();
                cycleEntity3.startTime = timeInMillis2;
                cycleEntity3.nextCreateTime = timeInMillis2;
                rVar.c.mBinding.tvStartTime.setText(o1.h.v(cycleEntity3.startTime));
                break;
        }
    }
}
