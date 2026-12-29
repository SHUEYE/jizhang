package com.cxincx.jz.detail;

import android.app.TimePickerDialog;
import android.view.View;
import android.widget.TimePicker;
import com.cxincx.jz.detail.vm.DetailCreateFragmentViewModel;
import java.util.Calendar;

/* JADX INFO: loaded from: classes3.dex */
public final class e implements TimePickerDialog.OnTimeSetListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1348a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ View.OnClickListener f1349b;

    public /* synthetic */ e(View.OnClickListener onClickListener, int i10) {
        this.f1348a = i10;
        this.f1349b = onClickListener;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v2, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r4v7, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    public final void onTimeSet(TimePicker timePicker, int i10, int i11) {
        switch (this.f1348a) {
            case 0:
                Calendar calendar = Calendar.getInstance();
                calendar.set(11, i10);
                calendar.set(12, i11);
                b bVar = (b) this.f1349b;
                bVar.f1308b.setTime(calendar);
                bVar.c.updateTime();
                break;
            default:
                u uVar = (u) this.f1349b;
                com.cxincx.jz.detail.vm.c value = ((DetailCreateFragmentViewModel) uVar.f1529b.getViewModel()).getCommonModelLiveData().getValue();
                value.c.set(11, i10);
                value.c.set(12, i11);
                value.c.set(13, 0);
                value.c.set(14, 0);
                ((DetailCreateFragmentViewModel) uVar.f1529b.getViewModel()).getCommonModelLiveData().setValue(value);
                break;
        }
    }
}
