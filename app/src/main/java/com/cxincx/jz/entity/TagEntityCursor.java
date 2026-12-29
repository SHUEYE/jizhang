package com.cxincx.jz.entity;

import io.objectbox.BoxStore;
import io.objectbox.Cursor;
import io.objectbox.Transaction;
import io.objectbox.relation.ToOne;

/* JADX INFO: loaded from: classes3.dex */
public final class TagEntityCursor extends Cursor<TagEntity> {
    public static final v0 g = TagEntity_.__ID_GETTER;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final int f1921h = TagEntity_.name.id;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final int f1922i = TagEntity_.isDelete.id;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final int f1923j = TagEntity_.bookId.id;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final int f1924k = TagEntity_.order.id;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final int f1925l = TagEntity_.color.id;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final int f1926m = TagEntity_.isMark.id;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final int f1927n = TagEntity_.markOrder.id;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final int f1928o = TagEntity_.groupId.id;

    public TagEntityCursor(Transaction transaction, long j3, BoxStore boxStore) {
        super(transaction, j3, TagEntity_.__INSTANCE, boxStore);
    }
    public final long getId(TagEntity obj) {
        g.getClass();
        return ((TagEntity) obj).id;
    }
    public final long put(TagEntity obj) {
        TagEntity tagEntity = (TagEntity) obj;
        ToOne<TagGroupEntity> toOne = tagEntity.group;
        if (toOne != null && toOne.internalRequiresPutTarget()) {
            Cursor<TagGroupEntity> cursorD = getRelationTargetCursor(TagGroupEntity.class);
            try {
                toOne.internalPutTarget(cursorD);
                cursorD.close();
            } catch (Throwable th) {
                cursorD.close();
                throw th;
            }
        }
        String str = tagEntity.name;
        int i10 = str != null ? f1921h : 0;
        Cursor.collect313311(this.cursor, 0L, 1, i10, str, 0, null, 0, null, 0, null, f1923j, tagEntity.bookId, f1924k, tagEntity.order, f1927n, tagEntity.markOrder, f1925l, tagEntity.color, f1922i, tagEntity.isDelete ? 1 : 0, f1926m, tagEntity.isMark ? 1 : 0, 0, 0.0f, 0, 0.0d);
        long jCollect313311 = Cursor.collect313311(this.cursor, tagEntity.id, 2, 0, null, 0, null, 0, null, 0, null, f1928o, tagEntity.group.getTargetId(), 0, 0L, 0, 0L, 0, 0, 0, 0, 0, 0, 0, 0.0f, 0, 0.0d);
        tagEntity.id = jCollect313311;
        tagEntity.__boxStore = this.boxStoreForEntities;
        return jCollect313311;
    }
}
