package com.ledger.jz.entity;

import io.objectbox.BoxStore;
import io.objectbox.Cursor;
import io.objectbox.Transaction;

/* JADX INFO: loaded from: classes3.dex */
public final class SearchHistoryEntityCursor extends Cursor<SearchHistoryEntity> {
    public static final r0 g = SearchHistoryEntity_.__ID_GETTER;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final int f1904h = SearchHistoryEntity_.bookId.id;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final int f1905i = SearchHistoryEntity_.text.id;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final int f1906j = SearchHistoryEntity_.filter.id;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final int f1907k = SearchHistoryEntity_.order.id;

    public SearchHistoryEntityCursor(Transaction transaction, long j3, BoxStore boxStore) {
        super(transaction, j3, SearchHistoryEntity_.__INSTANCE, boxStore);
    }
    public final long getId(SearchHistoryEntity obj) {
        g.getClass();
        return ((SearchHistoryEntity) obj).id;
    }
    public final long put(SearchHistoryEntity obj) {
        SearchHistoryEntity searchHistoryEntity = (SearchHistoryEntity) obj;
        String str = searchHistoryEntity.text;
        int i10 = str != null ? f1905i : 0;
        String str2 = searchHistoryEntity.filter;
        long jCollect313311 = Cursor.collect313311(this.cursor, searchHistoryEntity.id, 3, i10, str, str2 != null ? f1906j : 0, str2, 0, null, 0, null, f1904h, searchHistoryEntity.bookId, f1907k, searchHistoryEntity.order, 0, 0L, 0, 0, 0, 0, 0, 0, 0, 0.0f, 0, 0.0d);
        searchHistoryEntity.id = jCollect313311;
        return jCollect313311;
    }
}
