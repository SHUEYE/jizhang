package com.cxincx.jz.widget;

/* JADX INFO: loaded from: classes3.dex */
public final class a implements b9.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ CommonDatePickerDialog f2439a;

    public a(CommonDatePickerDialog commonDatePickerDialog) {
        this.f2439a = commonDatePickerDialog;
    }
    public final Object invoke(Object obj) {
        long jLongValue = ((Long) obj).longValue();
        CommonDatePickerDialog commonDatePickerDialog = this.f2439a;
        commonDatePickerDialog.mSelectTime = jLongValue;
        if (!commonDatePickerDialog.mShowDateTitle) {
            return null;
        }
        commonDatePickerDialog.updateDateTitle();
        return null;
    }
}
