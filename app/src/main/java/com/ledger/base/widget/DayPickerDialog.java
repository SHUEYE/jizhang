package com.ledger.base.widget;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.GridLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.ledger.base.activity.BaseActivity;
import com.ledger.base.activity.BaseBottomSheetDialog;
import com.ledger.base.activity.BaseViewModel;

/* JADX INFO: loaded from: classes3.dex */
public class DayPickerDialog extends BaseBottomSheetDialog<BaseViewModel> implements View.OnClickListener {
    public int mCount;
    public v2.a mListener;
    public String mTitle;

    public DayPickerDialog(@NonNull Context context, Bundle bundle) {
        super(context, bundle);
        this.mCount = 28;
    }

    public static void showDialog(BaseActivity baseActivity, String str, int i10, v2.a aVar) {
        DayPickerDialog dayPickerDialog = new DayPickerDialog(baseActivity, null);
        dayPickerDialog.setListener(aVar);
        dayPickerDialog.mTitle = str;
        dayPickerDialog.mCount = i10;
        dayPickerDialog.show();
    }

    public static void showDialog(BaseActivity baseActivity, v2.a aVar) {
        DayPickerDialog dayPickerDialog = new DayPickerDialog(baseActivity, null);
        dayPickerDialog.setListener(aVar);
        dayPickerDialog.show();
    }
    public View inflateLayoutView(@NonNull LayoutInflater layoutInflater) {
        return layoutInflater.inflate(n2.e.base_day_picker_dialog, (ViewGroup) null);
    }
    public void initView(View view, BaseViewModel baseViewModel) {
        GridLayout gridLayout = (GridLayout) findViewById(n2.d.layout);
        int childCount = gridLayout.getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = gridLayout.getChildAt(i10);
            if (i10 >= this.mCount) {
                childAt.setVisibility(8);
            } else {
                childAt.setOnClickListener(this);
            }
        }
        if (this.mTitle != null) {
            ((TextView) findViewById(n2.d.tv_title)).setText(this.mTitle);
        }
    }
    public BaseViewModel initViewModel() {
        return null;
    }
    public void onClick(View view) {
        if (this.mListener != null) {
            int iD = com.ledger.jz.core.util.d.D(((TextView) view).getText().toString());
            this.mListener.l(iD - 1, Integer.valueOf(iD));
        }
        dismiss();
    }

    public void setListener(v2.a aVar) {
        this.mListener = aVar;
    }
}
