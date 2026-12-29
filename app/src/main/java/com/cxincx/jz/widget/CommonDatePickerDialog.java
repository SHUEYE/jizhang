package com.cxincx.jz.widget;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import androidx.annotation.NonNull;
import com.cxincx.base.activity.BaseBottomSheetDialog;
import com.cxincx.base.activity.BaseViewModel;
import com.cxincx.jz.databinding.WidgetDateSlideDialogBinding;

/* JADX INFO: loaded from: classes3.dex */
public class CommonDatePickerDialog extends BaseBottomSheetDialog<BaseViewModel> {
    public static final int DISPLAY_YEAR_MONTH = 1;
    public static final int DISPLAY_YEAR_MONTH_DAY = 0;
    public static final int DISPLAY_YEAR_MONTH_DAY_TIME = 2;
    public WidgetDateSlideDialogBinding mBinding;
    public int mDisplayMode;
    public c mListener;
    public long mSelectTime;
    public boolean mShowDateTitle;

    public CommonDatePickerDialog(@NonNull Context context, Bundle bundle) {
        super(context, bundle);
    }

    public static void show(Context context, String str, long j3, int i10, c cVar) {
        Bundle bundle = new Bundle();
        bundle.putInt("init", i10);
        bundle.putString("init2", str);
        bundle.putLong("init3", j3);
        CommonDatePickerDialog commonDatePickerDialog = new CommonDatePickerDialog(context, bundle);
        commonDatePickerDialog.mListener = cVar;
        commonDatePickerDialog.show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateDateTitle() {
        String strT;
        int i10 = this.mDisplayMode;
        if (i10 == 0) {
            strT = o1.h.h(this.mSelectTime, true, false, false);
        } else if (i10 == 1) {
            strT = o1.h.t(this.mSelectTime);
        } else {
            strT = o1.h.h(this.mSelectTime, true, false, false) + " " + o1.h.n(this.mSelectTime);
        }
        this.mBinding.tvTitle.setText(strT);
    }
    public View inflateLayoutView(@NonNull LayoutInflater layoutInflater) {
        WidgetDateSlideDialogBinding widgetDateSlideDialogBindingInflate = WidgetDateSlideDialogBinding.inflate(layoutInflater);
        this.mBinding = widgetDateSlideDialogBindingInflate;
        return widgetDateSlideDialogBindingInflate.getRoot();
    }
    public void initView(View view, BaseViewModel baseViewModel) {
        if (this.mArgument == null) {
            dismiss();
            return;
        }
        disableHideable();
        String string = this.mArgument.getString("init2");
        if (string != null) {
            this.mBinding.tvTitle.setText(string);
            this.mShowDateTitle = false;
        } else {
            this.mShowDateTitle = true;
        }
        int i10 = this.mArgument.getInt("init");
        this.mDisplayMode = i10;
        if (i10 == 0) {
            this.mBinding.dateTimePicker.setDisplayType(new int[]{0, 1, 2});
        } else if (i10 == 1) {
            this.mBinding.dateTimePicker.setDisplayType(new int[]{0, 1});
        } else {
            this.mBinding.dateTimePicker.setDisplayType(new int[]{0, 1, 2, 3, 4});
        }
        this.mBinding.dateTimePicker.setLayout(com.cxincx.jz.R.layout.widget_date_picker_item);
        this.mBinding.dateTimePicker.setThemeColor(com.cxincx.jz.core.util.c.g(getContext()));
        this.mBinding.dateTimePicker.setGlobal(1);
        this.mBinding.dateTimePicker.setTextSize(14, 16);
        this.mBinding.dateTimePicker.setDefaultMillisecond(this.mArgument.getLong("init3"));
        this.mBinding.dateTimePicker.setOnDateTimeChangedListener(new a(this));
        this.mBinding.dateTimePicker.setWrapSelectorWheel(true);
        this.mBinding.btnCurrent.setOnClickListener(new b(this, 0));
        this.mBinding.btnCancel.setOnClickListener(new b(this, 1));
        this.mBinding.btnSave.setOnClickListener(new b(this, 2));
    }
    public BaseViewModel initViewModel() {
        return null;
    }
}
