package com.cxincx.jz.detail.search.vm;

import android.os.Parcel;
import android.os.Parcelable;
import com.cxincx.jz.detail.vm.a;
import java.util.Date;

/* JADX INFO: loaded from: classes3.dex */
public class RefundParams implements Parcelable {
    public static final Parcelable.Creator<RefundParams> CREATOR = new a(14);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f1475a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public double f1476b;
    public Date c;
    public String d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f1477e;
    public final int describeContents() {
        return 0;
    }
    public final void writeToParcel(Parcel parcel, int i10) {
        parcel.writeLong(this.f1475a);
        parcel.writeDouble(this.f1476b);
        Date date = this.c;
        parcel.writeLong(date != null ? date.getTime() : -1L);
        parcel.writeString(this.d);
        parcel.writeLong(this.f1477e);
    }
}
