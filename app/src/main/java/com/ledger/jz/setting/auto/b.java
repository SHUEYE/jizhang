package com.ledger.jz.setting.auto;

import android.content.Context;
import android.view.View;
import android.widget.EditText;
import androidx.appcompat.app.AlertDialog;
import com.ledger.jz.base.XXBaseActivity;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;

/* JADX INFO: loaded from: classes3.dex */
public final class b implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2016a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f2017b;
    public final /* synthetic */ AlertDialog c;
    public final /* synthetic */ Object d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f2018e;

    public b(EditText editText, Context context, com.ledger.jz.widget.dialog.b bVar, AlertDialog alertDialog) {
        this.f2016a = 2;
        this.d = editText;
        this.f2017b = context;
        this.f2018e = bVar;
        this.c = alertDialog;
    }

    public b(com.ledger.jz.detail.selector.j jVar, AlertDialog alertDialog, TextInputEditText textInputEditText, TextInputLayout textInputLayout) {
        this.f2016a = 0;
        this.d = jVar;
        this.c = alertDialog;
        this.f2017b = textInputEditText;
        this.f2018e = textInputLayout;
    }

    public b(TextInputEditText textInputEditText, XXBaseActivity xXBaseActivity, com.ledger.jz.widget.dialog.b bVar, AlertDialog alertDialog) {
        this.f2016a = 1;
        this.f2017b = textInputEditText;
        this.d = xXBaseActivity;
        this.f2018e = bVar;
        this.c = alertDialog;
    }
    public final void onClick(View view) {
        switch (this.f2016a) {
            case 0:
                ((com.ledger.jz.detail.selector.j) this.d).a(this.c, (TextInputLayout) this.f2018e, androidx.appcompat.app.f.k((TextInputEditText) this.f2017b));
                break;
            case 1:
                TextInputEditText textInputEditText = (TextInputEditText) this.f2017b;
                kotlin.collections.z.i(textInputEditText, (XXBaseActivity) this.d);
                ((com.ledger.jz.widget.dialog.b) this.f2018e).f(this.c, androidx.appcompat.app.f.k(textInputEditText));
                break;
            default:
                Context context = (Context) this.f2017b;
                EditText editText = (EditText) this.d;
                kotlin.collections.z.i(editText, context);
                com.ledger.jz.widget.dialog.b bVar = (com.ledger.jz.widget.dialog.b) this.f2018e;
                if (bVar != null) {
                    bVar.f(this.c, editText.getText().toString().trim());
                }
                break;
        }
    }
}
