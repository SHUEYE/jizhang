package com.cxincx.jz.entity;

import io.objectbox.EntityInfo;
import io.objectbox.Property;

/* JADX INFO: loaded from: classes3.dex */
public final class DbFixEntity_ implements EntityInfo<DbFixEntity> {
    public static final Property<DbFixEntity>[] __ALL_PROPERTIES;
    public static final String __DB_NAME = "DbFixEntity";
    public static final int __ENTITY_ID = 50;
    public static final String __ENTITY_NAME = "DbFixEntity";
    public static final Property<DbFixEntity> __ID_PROPERTY;
    public static final DbFixEntity_ __INSTANCE;
    public static final Property<DbFixEntity> fix;
    public static final Property<DbFixEntity> id;
    public static final Property<DbFixEntity> key;
    public static final Class<DbFixEntity> __ENTITY_CLASS = DbFixEntity.class;
    public static final l8.a __CURSOR_FACTORY = new c8.d(27);
    static final b0 __ID_GETTER = new b0();

    static {
        DbFixEntity_ dbFixEntity_ = new DbFixEntity_();
        __INSTANCE = dbFixEntity_;
        Property<DbFixEntity> property = new Property<>(dbFixEntity_, 0, 1, Long.TYPE, "id", true, "id");
        id = property;
        Property<DbFixEntity> property2 = new Property<>(dbFixEntity_, 1, 2, String.class, "key");
        key = property2;
        Property<DbFixEntity> property3 = new Property<>(dbFixEntity_, 2, 3, Boolean.TYPE, "fix");
        fix = property3;
        __ALL_PROPERTIES = new Property[]{property, property2, property3};
        __ID_PROPERTY = property;
    }
    public Property<DbFixEntity>[] getAllProperties() {
        return __ALL_PROPERTIES;
    }
    public io.objectbox.internal.CursorFactory<DbFixEntity> getCursorFactory() {
        return (tx, handle, boxStore) -> (io.objectbox.Cursor<DbFixEntity>) __CURSOR_FACTORY.i(tx, handle, boxStore);
    }
    public String getDbName() {
        return "DbFixEntity";
    }
    public Class<DbFixEntity> getEntityClass() {
        return __ENTITY_CLASS;
    }
    public int getEntityId() {
        return 50;
    }
    public String getEntityName() {
        return "DbFixEntity";
    }
    public io.objectbox.internal.IdGetter<DbFixEntity> getIdGetter() {
        return entity -> __ID_GETTER.a(entity);
    }
    public Property<DbFixEntity> getIdProperty() {
        return __ID_PROPERTY;
    }
}
