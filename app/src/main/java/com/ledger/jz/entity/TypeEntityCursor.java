package com.ledger.jz.entity;

import io.objectbox.BoxStore;
import io.objectbox.Cursor;
import io.objectbox.Transaction;

/* JADX INFO: loaded from: classes3.dex */
public final class TypeEntityCursor extends Cursor<TypeEntity> {
    public static final y0 g = TypeEntity_.__ID_GETTER;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final int f1951h = TypeEntity_.name.id;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final int f1952i = TypeEntity_.icon.id;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final int f1953j = TypeEntity_.tint.id;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final int f1954k = TypeEntity_.detailType.id;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final int f1955l = TypeEntity_.isDelete.id;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final int f1956m = TypeEntity_.order.id;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final int f1957n = TypeEntity_.bookId.id;

    public TypeEntityCursor(Transaction transaction, long j3, BoxStore boxStore) {
        super(transaction, j3, TypeEntity_.__INSTANCE, boxStore);
    }
    public final long getId(TypeEntity obj) {
        g.getClass();
        return ((TypeEntity) obj).id;
    }
    public final long put(TypeEntity obj) {
        TypeEntity typeEntity = (TypeEntity) obj;
        String str = typeEntity.name;
        int i10 = str != null ? f1951h : 0;
        String str2 = typeEntity.icon;
        long jCollect313311 = Cursor.collect313311(this.cursor, typeEntity.id, 3, i10, str, str2 != null ? f1952i : 0, str2, 0, null, 0, null, f1956m, typeEntity.order, f1957n, typeEntity.bookId, f1953j, typeEntity.tint, f1954k, typeEntity.detailType, f1955l, typeEntity.isDelete ? 1 : 0, 0, 0, 0, 0.0f, 0, 0.0d);
        typeEntity.id = jCollect313311;
        typeEntity.__boxStore = this.boxStoreForEntities;
        checkApplyToManyToDb(typeEntity.items, ItemTypeEntity.class);
        return jCollect313311;
    }
}
