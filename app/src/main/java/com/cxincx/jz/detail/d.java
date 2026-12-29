package com.cxincx.jz.detail;

import android.app.DatePickerDialog;
import android.view.View;
import android.widget.DatePicker;
import com.cxincx.jz.detail.vm.DetailCreateFragmentViewModel;
import java.util.Calendar;

/* JADX INFO: loaded from: classes3.dex */
public final class d implements DatePickerDialog.OnDateSetListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1340a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ View.OnClickListener f1341b;

    public /* synthetic */ d(View.OnClickListener onClickListener, int i10) {
        this.f1340a = i10;
        this.f1341b = onClickListener;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v1, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r3v7, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    public final void onDateSet(DatePicker datePicker, int i10, int i11, int i12) {
        switch (this.f1340a) {
            case 0:
                Calendar calendar = Calendar.getInstance();
                calendar.set(i10, i11, i12);
                b bVar = (b) this.f1341b;
                bVar.f1308b.setDate(calendar);
                bVar.c.updateDate();
                break;
            default:
                u uVar = (u) this.f1341b;
                com.cxincx.jz.detail.vm.c value = ((DetailCreateFragmentViewModel) uVar.f1529b.getViewModel()).getCommonModelLiveData().getValue();
                value.c.set(i10, i11, i12);
                ((DetailCreateFragmentViewModel) uVar.f1529b.getViewModel()).getCommonModelLiveData().setValue(value);
                break;
        }
    }
}
