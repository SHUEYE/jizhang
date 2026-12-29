package com.ledger.jz.setting.cycle;

import android.view.View;
import androidx.appcompat.app.AlertDialog;
import com.ledger.jz.base.XXBaseActivity;
import com.ledger.jz.entity.CycleEntity;
import com.google.android.material.textfield.TextInputEditText;

/* JADX INFO: loaded from: classes3.dex */
public final class d0 implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ CycleEntity.CustomItem f2168a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ TextInputEditText f2169b;
    public final /* synthetic */ TextInputEditText c;
    public final /* synthetic */ XXBaseActivity d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ AlertDialog f2170e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ y f2171f;

    public d0(CycleEntity.CustomItem customItem, TextInputEditText textInputEditText, TextInputEditText textInputEditText2, XXBaseActivity xXBaseActivity, AlertDialog alertDialog, y yVar) {
        this.f2168a = customItem;
        this.f2169b = textInputEditText;
        this.c = textInputEditText2;
        this.d = xXBaseActivity;
        this.f2170e = alertDialog;
        this.f2171f = yVar;
    }
    public final void onClick(View view) {
        double dB = com.ledger.jz.core.util.d.B(this.f2169b.getText().toString().trim());
        CycleEntity.CustomItem customItem = this.f2168a;
        customItem.amount = dB;
        customItem.fee = com.ledger.jz.core.util.d.B(this.c.getText().toString().trim());
        kotlin.collections.z.h(this.d);
        AlertDialog alertDialog = this.f2170e;
        alertDialog.dismiss();
        this.f2171f.f(alertDialog, null);
    }
}
