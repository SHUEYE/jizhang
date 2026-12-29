package com.cxincx.jz.detail.vm;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes3.dex */
public class CreditRepayModel implements Parcelable {
    public static final Parcelable.Creator<CreditRepayModel> CREATOR = new a(0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f1539a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public double f1540b;
    public long c;
    public final int describeContents() {
        return 0;
    }
    public final void writeToParcel(Parcel parcel, int i10) {
        parcel.writeInt(this.f1539a);
        parcel.writeDouble(this.f1540b);
        parcel.writeLong(this.c);
    }
}
