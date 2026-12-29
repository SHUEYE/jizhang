package com.ledger.jz.entity;

import io.objectbox.BoxStore;
import io.objectbox.Cursor;
import io.objectbox.Transaction;

/* JADX INFO: loaded from: classes3.dex */
public final class LocationEntityCursor extends Cursor<LocationEntity> {
    public static final o0 g = LocationEntity_.__ID_GETTER;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final int f1890h = LocationEntity_.latitude.id;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final int f1891i = LocationEntity_.longitude.id;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final int f1892j = LocationEntity_.address.id;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final int f1893k = LocationEntity_.addressDetail.id;

    public LocationEntityCursor(Transaction transaction, long j3, BoxStore boxStore) {
        super(transaction, j3, LocationEntity_.__INSTANCE, boxStore);
    }
    public final long getId(LocationEntity obj) {
        g.getClass();
        return ((LocationEntity) obj).id;
    }
    public final long put(LocationEntity obj) {
        LocationEntity locationEntity = (LocationEntity) obj;
        String str = locationEntity.address;
        int i10 = str != null ? f1892j : 0;
        String str2 = locationEntity.addressDetail;
        Cursor.collect313311(this.cursor, 0L, 1, i10, str, str2 != null ? f1893k : 0, str2, 0, null, 0, null, 0, 0L, 0, 0L, 0, 0L, 0, 0, 0, 0, 0, 0, 0, 0.0f, f1890h, locationEntity.latitude);
        long jCollect313311 = Cursor.collect313311(this.cursor, locationEntity.id, 2, 0, null, 0, null, 0, null, 0, null, 0, 0L, 0, 0L, 0, 0L, 0, 0, 0, 0, 0, 0, 0, 0.0f, f1891i, locationEntity.longitude);
        locationEntity.id = jCollect313311;
        return jCollect313311;
    }
}
