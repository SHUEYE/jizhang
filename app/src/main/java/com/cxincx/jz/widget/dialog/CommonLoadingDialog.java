package com.cxincx.jz.widget.dialog;

import android.content.Context;
import android.content.DialogInterface;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AlertDialog;

/* JADX INFO: loaded from: classes3.dex */
public class CommonLoadingDialog extends AlertDialog {
    public String mInitTitle;
    public TextView tvTitle;

    public CommonLoadingDialog(@NonNull Context context) {
        super(context);
    }

    public CommonLoadingDialog(@NonNull Context context, int i10) {
        super(context, i10);
    }

    public CommonLoadingDialog(@NonNull Context context, boolean z4, @Nullable DialogInterface.OnCancelListener onCancelListener) {
        super(context, z4, onCancelListener);
    }
    public void dismiss() {
        if (isShowing()) {
            super.dismiss();
        }
    }
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        View viewInflate = LayoutInflater.from(getContext()).inflate(com.cxincx.jz.R.layout.widget_loading_dialog, (ViewGroup) null);
        this.tvTitle = (TextView) viewInflate.findViewById(com.cxincx.jz.R.id.title);
        setTitle(this.mInitTitle);
        setContentView(viewInflate);
        Window window = getWindow();
        window.setBackgroundDrawable(new ColorDrawable(0));
        window.getDecorView().setBackgroundColor(0);
        setCancelable(false);
        setCanceledOnTouchOutside(false);
    }
    public void setTitle(int i10) {
        setTitle(getContext().getString(i10));
    }

    public void setTitle(String str) {
        if (this.tvTitle == null) {
            this.mInitTitle = str;
        } else if (TextUtils.isEmpty(str)) {
            this.tvTitle.setVisibility(8);
        } else {
            this.tvTitle.setVisibility(0);
            this.tvTitle.setText(str);
        }
    }
    public void show() {
        if (isShowing()) {
            return;
        }
        super.show();
    }
}
