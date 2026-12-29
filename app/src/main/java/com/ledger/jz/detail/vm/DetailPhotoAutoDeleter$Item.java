package com.ledger.jz.detail.vm;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes3.dex */
public class DetailPhotoAutoDeleter$Item implements Parcelable {
    public static final Parcelable.Creator<DetailPhotoAutoDeleter$Item> CREATOR = new a(1);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f1541a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f1542b;
    public final int describeContents() {
        return 0;
    }
    public final void writeToParcel(Parcel parcel, int i10) {
        parcel.writeString(this.f1541a);
        parcel.writeString(this.f1542b);
    }
}
