package com.cxincx.jz.entity;

import io.objectbox.EntityInfo;
import io.objectbox.Property;

/* JADX INFO: loaded from: classes3.dex */
public final class ImportBillEntity_ implements EntityInfo<ImportBillEntity> {
    public static final Property<ImportBillEntity>[] __ALL_PROPERTIES;
    public static final String __DB_NAME = "ImportBillEntity";
    public static final int __ENTITY_ID = 23;
    public static final String __ENTITY_NAME = "ImportBillEntity";
    public static final Property<ImportBillEntity> __ID_PROPERTY;
    public static final ImportBillEntity_ __INSTANCE;
    public static final Property<ImportBillEntity> id;
    public static final Property<ImportBillEntity> remark;
    public static final Property<ImportBillEntity> type;
    public static final Class<ImportBillEntity> __ENTITY_CLASS = ImportBillEntity.class;
    public static final l8.a __CURSOR_FACTORY = new i1.a(29);
    static final g0 __ID_GETTER = new g0();

    static {
        ImportBillEntity_ importBillEntity_ = new ImportBillEntity_();
        __INSTANCE = importBillEntity_;
        Property<ImportBillEntity> property = new Property<>(importBillEntity_, 0, 1, Long.TYPE, "id", true, "id");
        id = property;
        Property<ImportBillEntity> property2 = new Property<>(importBillEntity_, 1, 2, Integer.TYPE, "type");
        type = property2;
        Property<ImportBillEntity> property3 = new Property<>(importBillEntity_, 2, 3, String.class, "remark");
        remark = property3;
        __ALL_PROPERTIES = new Property[]{property, property2, property3};
        __ID_PROPERTY = property;
    }
    public Property<ImportBillEntity>[] getAllProperties() {
        return __ALL_PROPERTIES;
    }
    public io.objectbox.internal.CursorFactory<ImportBillEntity> getCursorFactory() {
        return (tx, handle, boxStore) -> (io.objectbox.Cursor<ImportBillEntity>) __CURSOR_FACTORY.i(tx, handle, boxStore);
    }
    public String getDbName() {
        return "ImportBillEntity";
    }
    public Class<ImportBillEntity> getEntityClass() {
        return __ENTITY_CLASS;
    }
    public int getEntityId() {
        return 23;
    }
    public String getEntityName() {
        return "ImportBillEntity";
    }
    public io.objectbox.internal.IdGetter<ImportBillEntity> getIdGetter() {
        return entity -> __ID_GETTER.a(entity);
    }
    public Property<ImportBillEntity> getIdProperty() {
        return __ID_PROPERTY;
    }
}
