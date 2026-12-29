package com.cxincx.jz.entity;

import com.cxincx.jz.detail.search.vm.DetailFilterModel;
import io.objectbox.BoxStore;
import io.objectbox.Cursor;
import io.objectbox.Transaction;

/* JADX INFO: loaded from: classes3.dex */
public final class CommonFilterEntityCursor extends Cursor<CommonFilterEntity> {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final t f1780h = CommonFilterEntity_.__ID_GETTER;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final int f1781i = CommonFilterEntity_.bookId.id;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final int f1782j = CommonFilterEntity_.text.id;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final int f1783k = CommonFilterEntity_.filter.id;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final int f1784l = CommonFilterEntity_.order.id;
    public final DetailFilterConfigConvert g;

    public CommonFilterEntityCursor(Transaction transaction, long j3, BoxStore boxStore) {
        super(transaction, j3, CommonFilterEntity_.__INSTANCE, boxStore);
        this.g = new DetailFilterConfigConvert();
    }
    public final long getId(CommonFilterEntity obj) {
        f1780h.getClass();
        return ((CommonFilterEntity) obj).id;
    }
    public final long put(CommonFilterEntity obj) {
        CommonFilterEntity commonFilterEntity = (CommonFilterEntity) obj;
        String str = commonFilterEntity.text;
        int i10 = str != null ? f1782j : 0;
        DetailFilterModel detailFilterModel = commonFilterEntity.filter;
        int i11 = detailFilterModel != null ? f1783k : 0;
        long jCollect313311 = Cursor.collect313311(this.cursor, commonFilterEntity.id, 3, i10, str, i11, i11 != 0 ? this.g.convertToDatabaseValue(detailFilterModel) : null, 0, null, 0, null, f1781i, commonFilterEntity.bookId, f1784l, commonFilterEntity.order, 0, 0L, 0, 0, 0, 0, 0, 0, 0, 0.0f, 0, 0.0d);
        commonFilterEntity.id = jCollect313311;
        return jCollect313311;
    }
}
