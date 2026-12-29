package com.cxincx.jz.entity;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes3.dex */
public final class y implements Parcelable.Creator {
    public final Object createFromParcel(Parcel parcel) {
        return new CycleEntity.CustomData(parcel);
    }
    public final Object[] newArray(int i10) {
        return new CycleEntity.CustomData[i10];
    }
}
