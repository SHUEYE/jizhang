package com.cxincx.jz.entity;

import io.objectbox.EntityInfo;
import io.objectbox.Property;

/* JADX INFO: loaded from: classes3.dex */
public final class SearchHistoryEntity_ implements EntityInfo<SearchHistoryEntity> {
    public static final Property<SearchHistoryEntity>[] __ALL_PROPERTIES;
    public static final String __DB_NAME = "SearchHistoryEntity";
    public static final int __ENTITY_ID = 27;
    public static final String __ENTITY_NAME = "SearchHistoryEntity";
    public static final Property<SearchHistoryEntity> __ID_PROPERTY;
    public static final SearchHistoryEntity_ __INSTANCE;
    public static final Property<SearchHistoryEntity> bookId;
    public static final Property<SearchHistoryEntity> filter;
    public static final Property<SearchHistoryEntity> id;
    public static final Property<SearchHistoryEntity> order;
    public static final Property<SearchHistoryEntity> text;
    public static final Class<SearchHistoryEntity> __ENTITY_CLASS = SearchHistoryEntity.class;
    public static final l8.a __CURSOR_FACTORY = new h0(4);
    static final r0 __ID_GETTER = new r0();

    static {
        SearchHistoryEntity_ searchHistoryEntity_ = new SearchHistoryEntity_();
        __INSTANCE = searchHistoryEntity_;
        Class cls = Long.TYPE;
        Property<SearchHistoryEntity> property = new Property<>(searchHistoryEntity_, 0, 1, cls, "id", true, "id");
        id = property;
        Property<SearchHistoryEntity> property2 = new Property<>(searchHistoryEntity_, 1, 2, cls, "bookId");
        bookId = property2;
        Property<SearchHistoryEntity> property3 = new Property<>(searchHistoryEntity_, 2, 3, String.class, "text");
        text = property3;
        Property<SearchHistoryEntity> property4 = new Property<>(searchHistoryEntity_, 3, 4, String.class, "filter");
        filter = property4;
        Property<SearchHistoryEntity> property5 = new Property<>(searchHistoryEntity_, 4, 5, cls, "order");
        order = property5;
        __ALL_PROPERTIES = new Property[]{property, property2, property3, property4, property5};
        __ID_PROPERTY = property;
    }
    public Property<SearchHistoryEntity>[] getAllProperties() {
        return __ALL_PROPERTIES;
    }
    public io.objectbox.internal.CursorFactory<SearchHistoryEntity> getCursorFactory() {
        return (tx, handle, boxStore) -> (io.objectbox.Cursor<SearchHistoryEntity>) __CURSOR_FACTORY.i(tx, handle, boxStore);
    }
    public String getDbName() {
        return "SearchHistoryEntity";
    }
    public Class<SearchHistoryEntity> getEntityClass() {
        return __ENTITY_CLASS;
    }
    public int getEntityId() {
        return 27;
    }
    public String getEntityName() {
        return "SearchHistoryEntity";
    }
    public io.objectbox.internal.IdGetter<SearchHistoryEntity> getIdGetter() {
        return entity -> __ID_GETTER.a(entity);
    }
    public Property<SearchHistoryEntity> getIdProperty() {
        return __ID_PROPERTY;
    }
}
