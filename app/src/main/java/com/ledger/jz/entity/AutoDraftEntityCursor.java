package com.ledger.jz.entity;

import com.ledger.jz.setting.auto.parser.AutoDraftModel;
import io.objectbox.BoxStore;
import io.objectbox.Cursor;
import io.objectbox.Transaction;
import java.util.Date;

/* JADX INFO: loaded from: classes3.dex */
public final class AutoDraftEntityCursor extends Cursor<AutoDraftEntity> {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final i f1733h = AutoDraftEntity_.__ID_GETTER;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final int f1734i = AutoDraftEntity_.model.id;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final int f1735j = AutoDraftEntity_.read.id;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final int f1736k = AutoDraftEntity_.packageName.id;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final int f1737l = AutoDraftEntity_.time.id;
    public final AutoDraftDataConvert g;

    public AutoDraftEntityCursor(Transaction transaction, long j3, BoxStore boxStore) {
        super(transaction, j3, AutoDraftEntity_.__INSTANCE, boxStore);
        this.g = new AutoDraftDataConvert();
    }
    public final long getId(AutoDraftEntity obj) {
        f1733h.getClass();
        return ((AutoDraftEntity) obj).id;
    }
    public final long put(AutoDraftEntity obj) {
        AutoDraftEntity autoDraftEntity = (AutoDraftEntity) obj;
        AutoDraftModel autoDraftModel = autoDraftEntity.model;
        int i10 = autoDraftModel != null ? f1734i : 0;
        String str = autoDraftEntity.packageName;
        int i11 = str != null ? f1736k : 0;
        Date date = autoDraftEntity.time;
        int i12 = date != null ? f1737l : 0;
        long jCollect313311 = Cursor.collect313311(this.cursor, autoDraftEntity.id, 3, i10, i10 != 0 ? this.g.convertToDatabaseValue(autoDraftModel) : null, i11, str, 0, null, 0, null, i12, i12 != 0 ? date.getTime() : 0L, f1735j, autoDraftEntity.read ? 1L : 0L, 0, 0L, 0, 0, 0, 0, 0, 0, 0, 0.0f, 0, 0.0d);
        autoDraftEntity.id = jCollect313311;
        return jCollect313311;
    }
}
