package com.cxincx.jz.detail.vm;

import android.os.Parcel;
import android.os.Parcelable;
import com.cxincx.jz.detail.search.vm.DetailFilterModel;
import java.util.Date;

/* JADX INFO: loaded from: classes3.dex */
public class DetailQueryModel implements Parcelable {
    public static final Parcelable.Creator<DetailQueryModel> CREATOR = new a(2);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f1544a;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Date f1548h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Date f1549i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f1550j;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f1545b = com.cxincx.jz.R.string.detail_empty_tip;
    public boolean c = true;
    public boolean d = true;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f1546e = true;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f1547f = true;
    public boolean g = true;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public long f1551k = -1;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public long[] f1552l = null;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public long f1553m = -1;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f1554n = -1;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int[] f1555o = null;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public long f1556p = -1;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public long[] f1557q = null;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public long f1558r = -1;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public long[] f1559s = null;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public long f1560t = -1;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public long[] f1561u = null;
    public long v = -1;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public long[] f1562w = null;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public int f1563x = -1;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public boolean f1564y = false;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public boolean f1565z = true;
    public boolean A = false;
    public boolean B = false;
    public long C = -1;
    public long D = -1;
    public long E = -1;
    public boolean F = false;
    public boolean G = false;
    public DetailFilterModel H = null;
    public final int describeContents() {
        return 0;
    }
    public final void writeToParcel(Parcel parcel, int i10) {
        parcel.writeString(this.f1544a);
        parcel.writeInt(this.f1545b);
        parcel.writeByte(this.c ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.d ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f1546e ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f1547f ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.g ? (byte) 1 : (byte) 0);
        Date date = this.f1548h;
        parcel.writeLong(date != null ? date.getTime() : -1L);
        Date date2 = this.f1549i;
        parcel.writeLong(date2 != null ? date2.getTime() : -1L);
        parcel.writeByte(this.f1550j ? (byte) 1 : (byte) 0);
        parcel.writeLong(this.f1551k);
        parcel.writeLongArray(this.f1552l);
        parcel.writeLong(this.f1553m);
        parcel.writeInt(this.f1554n);
        parcel.writeIntArray(this.f1555o);
        parcel.writeLong(this.f1556p);
        parcel.writeLongArray(this.f1557q);
        parcel.writeLong(this.f1558r);
        parcel.writeLongArray(this.f1559s);
        parcel.writeLong(this.f1560t);
        parcel.writeLongArray(this.f1561u);
        parcel.writeLong(this.v);
        parcel.writeLongArray(this.f1562w);
        parcel.writeInt(this.f1563x);
        parcel.writeByte(this.f1564y ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f1565z ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.A ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.B ? (byte) 1 : (byte) 0);
        parcel.writeLong(this.C);
        parcel.writeLong(this.D);
        parcel.writeLong(this.E);
        parcel.writeByte(this.F ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.G ? (byte) 1 : (byte) 0);
        parcel.writeParcelable(this.H, i10);
    }
}
