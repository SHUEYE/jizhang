package com.ledger.jz.entity;

import io.objectbox.EntityInfo;
import io.objectbox.Property;

/* JADX INFO: loaded from: classes3.dex */
public final class AppConfigEntity_ implements EntityInfo<AppConfigEntity> {
    public static final Property<AppConfigEntity>[] __ALL_PROPERTIES;
    public static final String __DB_NAME = "AppConfigEntity";
    public static final int __ENTITY_ID = 51;
    public static final String __ENTITY_NAME = "AppConfigEntity";
    public static final Property<AppConfigEntity> __ID_PROPERTY;
    public static final AppConfigEntity_ __INSTANCE;
    public static final Property<AppConfigEntity> id;
    public static final Property<AppConfigEntity> key;
    public static final Property<AppConfigEntity> value;
    public static final Class<AppConfigEntity> __ENTITY_CLASS = AppConfigEntity.class;
    public static final l8.a __CURSOR_FACTORY = new i1.a(17);
    static final f __ID_GETTER = new f();

    static {
        AppConfigEntity_ appConfigEntity_ = new AppConfigEntity_();
        __INSTANCE = appConfigEntity_;
        Property<AppConfigEntity> property = new Property<>(appConfigEntity_, 0, 1, Long.TYPE, "id", true, "id");
        id = property;
        Property<AppConfigEntity> property2 = new Property<>(appConfigEntity_, 1, 2, String.class, "key");
        key = property2;
        Property<AppConfigEntity> property3 = new Property<>(appConfigEntity_, 2, 3, String.class, "value");
        value = property3;
        __ALL_PROPERTIES = new Property[]{property, property2, property3};
        __ID_PROPERTY = property;
    }
    public Property<AppConfigEntity>[] getAllProperties() {
        return __ALL_PROPERTIES;
    }
    public io.objectbox.internal.CursorFactory<AppConfigEntity> getCursorFactory() {
        return (tx, handle, boxStore) -> (io.objectbox.Cursor<AppConfigEntity>) __CURSOR_FACTORY.i(tx, handle, boxStore);
    }
    public String getDbName() {
        return "AppConfigEntity";
    }
    public Class<AppConfigEntity> getEntityClass() {
        return __ENTITY_CLASS;
    }
    public int getEntityId() {
        return 51;
    }
    public String getEntityName() {
        return "AppConfigEntity";
    }
    public io.objectbox.internal.IdGetter<AppConfigEntity> getIdGetter() {
        return entity -> __ID_GETTER.a(entity);
    }
    public Property<AppConfigEntity> getIdProperty() {
        return __ID_PROPERTY;
    }
}
