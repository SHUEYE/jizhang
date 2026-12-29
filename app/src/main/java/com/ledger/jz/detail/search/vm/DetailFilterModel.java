package com.ledger.jz.detail.search.vm;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.ledger.jz.detail.vm.a;
import java.util.Date;
import com.ledger.jz.core.state.d;

/* JADX INFO: loaded from: classes3.dex */
public class DetailFilterModel implements Parcelable {
    public static final Parcelable.Creator<DetailFilterModel> CREATOR = new a(13);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Date f1455a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Date f1456b;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f1457e;
    public int[] g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long[] f1459h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public long[] f1460i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public long[] f1461j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public long[] f1462k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public long[] f1463l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int[] f1464m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int[] f1465n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f1466o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f1467p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int[] f1468q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f1469r;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int[] f1472u;
    public String v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public String f1473w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public boolean f1474x;
    public double c = -1.0d;
    public double d = -1.0d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long[] f1458f = {com.ledger.jz.core.state.d.s().a().id};

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f1470s = -1;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int[] f1471t = {1};
    public final int describeContents() {
        return 0;
    }

    public final boolean k() {
        int[] iArr = this.f1468q;
        return iArr != null && iArr.length == 1 && iArr[0] == 2;
    }

    public final boolean l() {
        int[] iArr;
        long[] jArr;
        return this.f1455a == null && this.f1456b == null && this.c == -1.0d && this.d == -1.0d && TextUtils.isEmpty(this.f1457e) && TextUtils.isEmpty(this.v) && this.g == null && this.f1459h == null && this.f1460i == null && this.f1461j == null && this.f1462k == null && this.f1465n == null && this.f1464m == null && !this.f1474x && !this.f1466o && !this.f1467p && !this.f1469r && this.f1468q == null && this.f1463l == null && this.f1470s == -1 && this.f1472u == null && (iArr = this.f1471t) != null && iArr.length == 1 && iArr[0] == 1 && TextUtils.isEmpty(this.f1473w) && (jArr = this.f1458f) != null && jArr.length == 1 && jArr[0] == com.ledger.jz.core.state.d.s().a().id;
    }
    public final void writeToParcel(Parcel parcel, int i10) {
        Date date = this.f1455a;
        parcel.writeLong(date != null ? date.getTime() : -1L);
        Date date2 = this.f1456b;
        parcel.writeLong(date2 != null ? date2.getTime() : -1L);
        parcel.writeDouble(this.c);
        parcel.writeDouble(this.d);
        parcel.writeString(this.f1457e);
        parcel.writeLongArray(this.f1458f);
        parcel.writeIntArray(this.g);
        parcel.writeLongArray(this.f1459h);
        parcel.writeLongArray(this.f1460i);
        parcel.writeLongArray(this.f1461j);
        parcel.writeLongArray(this.f1462k);
        parcel.writeLongArray(this.f1463l);
        parcel.writeIntArray(this.f1464m);
        parcel.writeIntArray(this.f1465n);
        parcel.writeByte(this.f1466o ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f1467p ? (byte) 1 : (byte) 0);
        parcel.writeIntArray(this.f1468q);
        parcel.writeByte(this.f1469r ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.f1470s);
        parcel.writeIntArray(this.f1471t);
        parcel.writeIntArray(this.f1472u);
        parcel.writeString(this.v);
        parcel.writeString(this.f1473w);
        parcel.writeByte(this.f1474x ? (byte) 1 : (byte) 0);
    }
}
