package com.ledger.base.adapter;

import android.content.Context;
import android.widget.BaseAdapter;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public abstract class b extends BaseAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f1095a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public List f1096b;

    public b(Context context, List list) {
        this.f1096b = new ArrayList();
        this.f1095a = context;
        if (list != null) {
            this.f1096b = list;
        }
    }
    public final int getCount() {
        List list = this.f1096b;
        if (list != null) {
            return list.size();
        }
        return 0;
    }
    public final Object getItem(int i10) {
        List list = this.f1096b;
        if (list == null || i10 >= list.size() || i10 < 0) {
            return null;
        }
        return this.f1096b.get(i10);
    }
    public final long getItemId(int i10) {
        return i10;
    }
}
