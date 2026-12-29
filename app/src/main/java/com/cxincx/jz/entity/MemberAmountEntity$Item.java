package com.cxincx.jz.entity;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;

/* JADX INFO: loaded from: classes3.dex */
@Keep
public class MemberAmountEntity$Item implements Parcelable {
    public static final Parcelable.Creator<MemberAmountEntity$Item> CREATOR = new com.cxincx.jz.detail.vm.a(5);
    public double amount;
    public boolean custom;
    public long memberId;

    public MemberAmountEntity$Item() {
    }

    public MemberAmountEntity$Item(Parcel parcel) {
        this.memberId = parcel.readLong();
        this.amount = parcel.readDouble();
        this.custom = parcel.readByte() != 0;
    }
    public int describeContents() {
        return 0;
    }

    public void readFromParcel(Parcel parcel) {
        this.memberId = parcel.readLong();
        this.amount = parcel.readDouble();
        this.custom = parcel.readByte() != 0;
    }
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeLong(this.memberId);
        parcel.writeDouble(this.amount);
        parcel.writeByte(this.custom ? (byte) 1 : (byte) 0);
    }
}
