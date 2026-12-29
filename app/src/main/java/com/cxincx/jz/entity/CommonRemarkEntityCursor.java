package com.cxincx.jz.entity;

import io.objectbox.BoxStore;
import io.objectbox.Cursor;
import io.objectbox.Transaction;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class CommonRemarkEntityCursor extends Cursor<CommonRemarkEntity> {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final u f1785h = CommonRemarkEntity_.__ID_GETTER;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final int f1786i = CommonRemarkEntity_.remark.id;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final int f1787j = CommonRemarkEntity_.order.id;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final int f1788k = CommonRemarkEntity_.books.id;
    public final IdListConvert g;

    public CommonRemarkEntityCursor(Transaction transaction, long j3, BoxStore boxStore) {
        super(transaction, j3, CommonRemarkEntity_.__INSTANCE, boxStore);
        this.g = new IdListConvert();
    }
    public final long getId(CommonRemarkEntity obj) {
        f1785h.getClass();
        return ((CommonRemarkEntity) obj).id;
    }
    public final long put(CommonRemarkEntity obj) {
        CommonRemarkEntity commonRemarkEntity = (CommonRemarkEntity) obj;
        String str = commonRemarkEntity.remark;
        int i10 = str != null ? f1786i : 0;
        List<Long> list = commonRemarkEntity.books;
        int i11 = list != null ? f1788k : 0;
        long jCollect313311 = Cursor.collect313311(this.cursor, commonRemarkEntity.id, 3, i10, str, i11, i11 != 0 ? this.g.convertToDatabaseValue(list) : null, 0, null, 0, null, f1787j, commonRemarkEntity.order, 0, 0L, 0, 0L, 0, 0, 0, 0, 0, 0, 0, 0.0f, 0, 0.0d);
        commonRemarkEntity.id = jCollect313311;
        return jCollect313311;
    }
}
