package com.ledger.jz.widget.dialog;

import android.content.Context;
import android.content.DialogInterface;
import android.text.InputFilter;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import androidx.appcompat.app.AlertDialog;
import com.ledger.jz.databinding.WidgetEditDialogBinding;
import com.ledger.jz.detail.widget.i;
import com.google.android.material.dialog.MaterialAlertDialogBuilder;
import kotlin.collections.z;

/* JADX INFO: loaded from: classes3.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f2476a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f2477b;
    public String c;
    public String d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f2478e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f2479f;
    public String g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f2480h = 0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f2481i = false;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f2482j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f2483k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public f f2484l;

    public e(Context context) {
        this.f2476a = context;
        this.f2479f = context.getString(com.ledger.jz.R.string.action_confirm);
        this.g = context.getString(com.ledger.jz.R.string.action_cancel);
    }

    public final void a() {
        Context context = this.f2476a;
        MaterialAlertDialogBuilder materialAlertDialogBuilder = new MaterialAlertDialogBuilder(context);
        if (!TextUtils.isEmpty(this.f2477b)) {
            materialAlertDialogBuilder.setTitle((CharSequence) this.f2477b);
        }
        WidgetEditDialogBinding widgetEditDialogBindingInflate = WidgetEditDialogBinding.inflate(LayoutInflater.from(context));
        if (!TextUtils.isEmpty(this.c)) {
            widgetEditDialogBindingInflate.layout.setHint(this.c);
        }
        if (!TextUtils.isEmpty(this.d)) {
            widgetEditDialogBindingInflate.edt.setText(this.d);
        }
        if (this.f2483k) {
            widgetEditDialogBindingInflate.edt.setInputType(131073);
        } else {
            widgetEditDialogBindingInflate.edt.setInputType(1);
        }
        widgetEditDialogBindingInflate.edt.setSelectAllOnFocus(true);
        if (this.f2480h > 0) {
            if (this.f2481i) {
                widgetEditDialogBindingInflate.layout.setCounterEnabled(true);
                widgetEditDialogBindingInflate.layout.setCounterMaxLength(this.f2480h);
            }
            widgetEditDialogBindingInflate.edt.setFilters(new InputFilter[]{new InputFilter.LengthFilter(this.f2480h)});
        }
        if (!TextUtils.isEmpty(this.f2478e)) {
            widgetEditDialogBindingInflate.layout.setHelperText(this.f2478e);
        }
        materialAlertDialogBuilder.setView((View) widgetEditDialogBindingInflate.getRoot());
        materialAlertDialogBuilder.setPositiveButton((CharSequence) this.f2479f, (DialogInterface.OnClickListener) null);
        materialAlertDialogBuilder.setNegativeButton((CharSequence) this.g, (DialogInterface.OnClickListener) null);
        materialAlertDialogBuilder.setCancelable(true);
        z.o(widgetEditDialogBindingInflate.edt, context);
        AlertDialog alertDialogCreate = materialAlertDialogBuilder.create();
        alertDialogCreate.show();
        alertDialogCreate.getButton(-1).setOnClickListener(new i(this, widgetEditDialogBindingInflate, alertDialogCreate, 4));
    }
}
