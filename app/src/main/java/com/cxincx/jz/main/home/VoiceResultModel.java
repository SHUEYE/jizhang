package com.cxincx.jz.main.home;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Date;

/* JADX INFO: loaded from: classes3.dex */
public class VoiceResultModel implements Parcelable {
    public static final Parcelable.Creator<VoiceResultModel> CREATOR = new com.cxincx.jz.detail.vm.a(6);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f1989a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public double f1990b;
    public long c;
    public int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f1991e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f1992f;
    public Date g;
    public final int describeContents() {
        return 0;
    }
    public final void writeToParcel(Parcel parcel, int i10) {
        parcel.writeString(this.f1989a);
        parcel.writeDouble(this.f1990b);
        parcel.writeLong(this.c);
        parcel.writeInt(this.d);
        parcel.writeLong(this.f1991e);
        parcel.writeLong(this.f1992f);
        Date date = this.g;
        parcel.writeLong(date != null ? date.getTime() : -1L);
    }
}
