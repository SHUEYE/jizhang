package com.cxincx.jz.widget;

import android.view.View;

/* JADX INFO: loaded from: classes3.dex */
public final class b implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2445a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ CommonDatePickerDialog f2446b;

    public /* synthetic */ b(CommonDatePickerDialog commonDatePickerDialog, int i10) {
        this.f2445a = i10;
        this.f2446b = commonDatePickerDialog;
    }

    /* JADX DEBUG: Class process forced to load method for inline: com.cxincx.jz.widget.CommonDatePickerDialog.b(com.cxincx.jz.widget.CommonDatePickerDialog):com.cxincx.jz.widget.c */
    public final void onClick(View view) {
        switch (this.f2445a) {
            case 0:
                CommonDatePickerDialog commonDatePickerDialog = this.f2446b;
                if (commonDatePickerDialog.mListener != null) {
                    commonDatePickerDialog.mListener.h(System.currentTimeMillis());
                }
                commonDatePickerDialog.dismiss();
                break;
            case 1:
                this.f2446b.dismiss();
                break;
            default:
                CommonDatePickerDialog commonDatePickerDialog2 = this.f2446b;
                if (commonDatePickerDialog2.mListener != null) {
                    commonDatePickerDialog2.mListener.h(commonDatePickerDialog2.mSelectTime);
                }
                commonDatePickerDialog2.dismiss();
                break;
        }
    }
}
