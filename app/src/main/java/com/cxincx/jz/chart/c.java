package com.cxincx.jz.chart;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes3.dex */
public final class c implements Parcelable.Creator {
    public final Object createFromParcel(Parcel parcel) {
        ChartDetailListActivity.Params params = new ChartDetailListActivity.Params();
        params.f1264a = parcel.readByte() != 0;
        params.f1265b = parcel.readByte() != 0;
        params.c = parcel.readString();
        params.d = parcel.readByte() != 0;
        params.f1266e = parcel.readByte() != 0;
        return params;
    }
    public final Object[] newArray(int i10) {
        return new ChartDetailListActivity.Params[i10];
    }
}
