package com.cxincx.jz.detail.vm;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes3.dex */
public class DetailRefundModel implements Parcelable {
    public static final Parcelable.Creator<DetailRefundModel> CREATOR = new a(3);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public double f1566a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public double f1567b;
    public long c;
    public long d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f1568e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f1569f;
    public String g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public double f1570h = 0.0d;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public double f1571i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public double f1572j;
    public final int describeContents() {
        return 0;
    }
    public final void writeToParcel(Parcel parcel, int i10) {
        parcel.writeDouble(this.f1566a);
        parcel.writeDouble(this.f1567b);
        parcel.writeLong(this.c);
        parcel.writeLong(this.d);
        parcel.writeString(this.f1568e);
        parcel.writeInt(this.f1569f);
        parcel.writeDouble(this.f1570h);
        parcel.writeDouble(this.f1571i);
        parcel.writeDouble(this.f1572j);
    }
}
