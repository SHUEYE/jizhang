package com.ledger.jz.entity;

import io.objectbox.EntityInfo;
import io.objectbox.Property;

/* JADX INFO: loaded from: classes3.dex */
public final class AutoRemarkMapEntity_ implements EntityInfo<AutoRemarkMapEntity> {
    public static final Property<AutoRemarkMapEntity>[] __ALL_PROPERTIES;
    public static final String __DB_NAME = "AutoRemarkMapEntity";
    public static final int __ENTITY_ID = 33;
    public static final String __ENTITY_NAME = "AutoRemarkMapEntity";
    public static final Property<AutoRemarkMapEntity> __ID_PROPERTY;
    public static final AutoRemarkMapEntity_ __INSTANCE;
    public static final Property<AutoRemarkMapEntity> id;
    public static final Property<AutoRemarkMapEntity> remark;
    public static final Property<AutoRemarkMapEntity> text;
    public static final Property<AutoRemarkMapEntity> useTime;
    public static final Class<AutoRemarkMapEntity> __ENTITY_CLASS = AutoRemarkMapEntity.class;
    public static final l8.a __CURSOR_FACTORY = new c8.d(20);
    static final k __ID_GETTER = new k();

    static {
        AutoRemarkMapEntity_ autoRemarkMapEntity_ = new AutoRemarkMapEntity_();
        __INSTANCE = autoRemarkMapEntity_;
        Class cls = Long.TYPE;
        Property<AutoRemarkMapEntity> property = new Property<>(autoRemarkMapEntity_, 0, 1, cls, "id", true, "id");
        id = property;
        Property<AutoRemarkMapEntity> property2 = new Property<>(autoRemarkMapEntity_, 1, 2, String.class, "text");
        text = property2;
        Property<AutoRemarkMapEntity> property3 = new Property<>(autoRemarkMapEntity_, 2, 3, String.class, "remark");
        remark = property3;
        Property<AutoRemarkMapEntity> property4 = new Property<>(autoRemarkMapEntity_, 3, 4, cls, "useTime");
        useTime = property4;
        __ALL_PROPERTIES = new Property[]{property, property2, property3, property4};
        __ID_PROPERTY = property;
    }
    public Property<AutoRemarkMapEntity>[] getAllProperties() {
        return __ALL_PROPERTIES;
    }
    public io.objectbox.internal.CursorFactory<AutoRemarkMapEntity> getCursorFactory() {
        return (tx, handle, boxStore) -> (io.objectbox.Cursor<AutoRemarkMapEntity>) __CURSOR_FACTORY.i(tx, handle, boxStore);
    }
    public String getDbName() {
        return "AutoRemarkMapEntity";
    }
    public Class<AutoRemarkMapEntity> getEntityClass() {
        return __ENTITY_CLASS;
    }
    public int getEntityId() {
        return 33;
    }
    public String getEntityName() {
        return "AutoRemarkMapEntity";
    }
    public io.objectbox.internal.IdGetter<AutoRemarkMapEntity> getIdGetter() {
        return entity -> __ID_GETTER.a(entity);
    }
    public Property<AutoRemarkMapEntity> getIdProperty() {
        return __ID_PROPERTY;
    }
}
