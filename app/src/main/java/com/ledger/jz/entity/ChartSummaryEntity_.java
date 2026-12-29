package com.ledger.jz.entity;

import io.objectbox.EntityInfo;
import io.objectbox.Property;

/* JADX INFO: loaded from: classes3.dex */
public final class ChartSummaryEntity_ implements EntityInfo<ChartSummaryEntity> {
    public static final Property<ChartSummaryEntity>[] __ALL_PROPERTIES;
    public static final String __DB_NAME = "ChartSummaryEntity";
    public static final int __ENTITY_ID = 54;
    public static final String __ENTITY_NAME = "ChartSummaryEntity";
    public static final Property<ChartSummaryEntity> __ID_PROPERTY;
    public static final ChartSummaryEntity_ __INSTANCE;
    public static final Property<ChartSummaryEntity> bookId;
    public static final Property<ChartSummaryEntity> id;
    public static final Property<ChartSummaryEntity> key;
    public static final Property<ChartSummaryEntity> time;
    public static final Property<ChartSummaryEntity> value;
    public static final Class<ChartSummaryEntity> __ENTITY_CLASS = ChartSummaryEntity.class;
    public static final l8.a __CURSOR_FACTORY = new i1.a(23);
    static final s __ID_GETTER = new s();

    static {
        ChartSummaryEntity_ chartSummaryEntity_ = new ChartSummaryEntity_();
        __INSTANCE = chartSummaryEntity_;
        Class cls = Long.TYPE;
        Property<ChartSummaryEntity> property = new Property<>(chartSummaryEntity_, 0, 1, cls, "id", true, "id");
        id = property;
        Property<ChartSummaryEntity> property2 = new Property<>(chartSummaryEntity_, 1, 2, String.class, "key");
        key = property2;
        Property<ChartSummaryEntity> property3 = new Property<>(chartSummaryEntity_, 2, 3, String.class, "value");
        value = property3;
        Property<ChartSummaryEntity> property4 = new Property<>(chartSummaryEntity_, 3, 5, cls, "time");
        time = property4;
        Property<ChartSummaryEntity> property5 = new Property<>(chartSummaryEntity_, 4, 6, cls, "bookId");
        bookId = property5;
        __ALL_PROPERTIES = new Property[]{property, property2, property3, property4, property5};
        __ID_PROPERTY = property;
    }
    public Property<ChartSummaryEntity>[] getAllProperties() {
        return __ALL_PROPERTIES;
    }
    public io.objectbox.internal.CursorFactory<ChartSummaryEntity> getCursorFactory() {
        return (tx, handle, boxStore) -> (io.objectbox.Cursor<ChartSummaryEntity>) __CURSOR_FACTORY.i(tx, handle, boxStore);
    }
    public String getDbName() {
        return "ChartSummaryEntity";
    }
    public Class<ChartSummaryEntity> getEntityClass() {
        return __ENTITY_CLASS;
    }
    public int getEntityId() {
        return 54;
    }
    public String getEntityName() {
        return "ChartSummaryEntity";
    }
    public io.objectbox.internal.IdGetter<ChartSummaryEntity> getIdGetter() {
        return entity -> __ID_GETTER.a(entity);
    }
    public Property<ChartSummaryEntity> getIdProperty() {
        return __ID_PROPERTY;
    }
}
