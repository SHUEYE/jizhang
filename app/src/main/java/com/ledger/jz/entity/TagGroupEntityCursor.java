package com.ledger.jz.entity;

import io.objectbox.BoxStore;
import io.objectbox.Cursor;
import io.objectbox.Transaction;

/* JADX INFO: loaded from: classes3.dex */
public final class TagGroupEntityCursor extends Cursor<TagGroupEntity> {
    public static final w0 g = TagGroupEntity_.__ID_GETTER;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final int f1929h = TagGroupEntity_.name.id;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final int f1930i = TagGroupEntity_.isDelete.id;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final int f1931j = TagGroupEntity_.bookId.id;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final int f1932k = TagGroupEntity_.order.id;

    public TagGroupEntityCursor(Transaction transaction, long j3, BoxStore boxStore) {
        super(transaction, j3, TagGroupEntity_.__INSTANCE, boxStore);
    }
    public final long getId(TagGroupEntity obj) {
        g.getClass();
        return ((TagGroupEntity) obj).id;
    }
    public final long put(TagGroupEntity obj) {
        TagGroupEntity tagGroupEntity = (TagGroupEntity) obj;
        String str = tagGroupEntity.name;
        long jCollect313311 = Cursor.collect313311(this.cursor, tagGroupEntity.id, 3, str != null ? f1929h : 0, str, 0, null, 0, null, 0, null, f1931j, tagGroupEntity.bookId, f1932k, tagGroupEntity.order, f1930i, tagGroupEntity.isDelete ? 1L : 0L, 0, 0, 0, 0, 0, 0, 0, 0.0f, 0, 0.0d);
        tagGroupEntity.id = jCollect313311;
        tagGroupEntity.__boxStore = this.boxStoreForEntities;
        checkApplyToManyToDb(tagGroupEntity.tags, TagEntity.class);
        return jCollect313311;
    }
}
