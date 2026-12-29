package com.rd.draw.data;

import android.os.Parcel;
import android.os.Parcelable;
import android.view.View;
import com.ledger.jz.detail.vm.a;

/* JADX INFO: loaded from: classes4.dex */
public class PositionSavedState extends View.BaseSavedState {
    public static final Parcelable.Creator<PositionSavedState> CREATOR = new a(16);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f4171a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f4172b;
    public int c;

    public PositionSavedState(Parcelable parcelable) {
        super(parcelable);
    }

    public PositionSavedState(Parcel parcel) {
        super(parcel);
        this.f4171a = parcel.readInt();
        this.f4172b = parcel.readInt();
        this.c = parcel.readInt();
    }
    public final void writeToParcel(Parcel parcel, int i10) {
        super.writeToParcel(parcel, i10);
        parcel.writeInt(this.f4171a);
        parcel.writeInt(this.f4172b);
        parcel.writeInt(this.c);
    }
}
