package com.ledger.jz.widget.datepicker;

import android.content.Context;
import android.os.Bundle;
import android.widget.GridView;
import android.widget.ListAdapter;
import com.ledger.jz.setting.export.p;
import java.util.ArrayList;
import java.util.Calendar;

/* JADX INFO: loaded from: classes3.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final DetailDatePickerDialog f2472a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Bundle f2473b;
    public GridView c;
    public e d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Calendar f2474e = Calendar.getInstance();

    public j(DetailDatePickerDialog detailDatePickerDialog, Bundle bundle) {
        this.f2473b = bundle;
        this.f2472a = detailDatePickerDialog;
    }

    public final void a(Context context, int i10) {
        ArrayList arrayList = new ArrayList(10);
        for (int i11 = i10 - 9; i11 <= i10; i11++) {
            arrayList.add(String.valueOf(i11));
        }
        e eVar = new e(context, arrayList, new p(10, this));
        this.d = eVar;
        Bundle bundle = this.f2473b;
        eVar.d = bundle.getString("init2");
        e eVar2 = this.d;
        eVar2.f2460f = bundle.getInt("init") == 1;
        eVar2.notifyDataSetChanged();
        this.d.f2459e = String.valueOf(Calendar.getInstance().get(1));
        this.c.setAdapter((ListAdapter) this.d);
    }
}
