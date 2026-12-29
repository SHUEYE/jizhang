package com.ledger.jz.setting.cycle.vm;

import android.os.Parcel;
import android.os.Parcelable;
import com.ledger.jz.entity.CycleEntity;
import java.util.Date;

/* JADX INFO: loaded from: classes3.dex */
public class InstallmentModel implements Parcelable {
    public static final Parcelable.Creator<InstallmentModel> CREATOR = new com.ledger.jz.detail.vm.a(8);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Date f2218a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public double f2219b;
    public double c;
    public int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public CycleEntity.CustomItem f2220e;
    public final int describeContents() {
        return 0;
    }

    public final double k() {
        CycleEntity.CustomItem customItem = this.f2220e;
        return customItem != null ? customItem.amount : this.f2219b;
    }

    public final double l() {
        CycleEntity.CustomItem customItem = this.f2220e;
        return customItem != null ? customItem.fee : this.c;
    }
    public final void writeToParcel(Parcel parcel, int i10) {
        Date date = this.f2218a;
        parcel.writeLong(date != null ? date.getTime() : -1L);
        parcel.writeDouble(this.f2219b);
        parcel.writeDouble(this.c);
        parcel.writeInt(this.d);
        parcel.writeParcelable(this.f2220e, i10);
    }
}
