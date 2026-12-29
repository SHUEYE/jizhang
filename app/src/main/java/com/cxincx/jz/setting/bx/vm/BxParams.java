package com.cxincx.jz.setting.bx.vm;

import android.os.Parcel;
import android.os.Parcelable;
import com.cxincx.jz.detail.vm.a;
import java.util.Date;

/* JADX INFO: loaded from: classes3.dex */
public class BxParams implements Parcelable {
    public static final Parcelable.Creator<BxParams> CREATOR = new a(12);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public double f2142a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f2143b;
    public Date c;
    public long d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f2144e;
    public final int describeContents() {
        return 0;
    }
    public final void writeToParcel(Parcel parcel, int i10) {
        parcel.writeDouble(this.f2142a);
        parcel.writeLong(this.f2143b);
        Date date = this.c;
        parcel.writeLong(date != null ? date.getTime() : -1L);
        parcel.writeLong(this.d);
        parcel.writeInt(this.f2144e);
    }
}
