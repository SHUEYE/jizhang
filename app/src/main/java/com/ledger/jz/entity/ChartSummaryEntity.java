package com.ledger.jz.entity;

import android.os.Parcel;
import android.os.Parcelable;
import io.objectbox.annotation.Entity;

/* JADX INFO: loaded from: classes3.dex */
@Entity
public class ChartSummaryEntity implements Parcelable {
    public static final Parcelable.Creator<ChartSummaryEntity> CREATOR = new com.ledger.jz.detail.vm.a(4);
    public long bookId;
    public long id;
    public String key;
    public long time;
    public String value;

    public ChartSummaryEntity() {
    }

    public ChartSummaryEntity(Parcel parcel) {
        this.id = parcel.readLong();
        this.key = parcel.readString();
        this.value = parcel.readString();
        this.time = parcel.readLong();
        this.bookId = parcel.readLong();
    }

    public ChartSummaryEntity(String str, long j3) {
        this.key = str;
        this.bookId = j3;
    }
    public final int describeContents() {
        return 0;
    }
    public final void writeToParcel(Parcel parcel, int i10) {
        parcel.writeLong(this.id);
        parcel.writeString(this.key);
        parcel.writeString(this.value);
        parcel.writeLong(this.time);
        parcel.writeLong(this.bookId);
    }
}
