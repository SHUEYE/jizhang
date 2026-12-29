package com.ledger.jz.entity;

import io.objectbox.EntityInfo;
import io.objectbox.Property;

/* JADX INFO: loaded from: classes3.dex */
public final class HookEntity_ implements EntityInfo<HookEntity> {
    public static final Property<HookEntity>[] __ALL_PROPERTIES;
    public static final String __DB_NAME = "HookEntity";
    public static final int __ENTITY_ID = 52;
    public static final String __ENTITY_NAME = "HookEntity";
    public static final Property<HookEntity> __ID_PROPERTY;
    public static final HookEntity_ __INSTANCE;
    public static final Property<HookEntity> device;
    public static final Property<HookEntity> id;
    public static final Property<HookEntity> time;
    public static final Property<HookEntity> uid;
    public static final Class<HookEntity> __ENTITY_CLASS = HookEntity.class;
    public static final l8.a __CURSOR_FACTORY = new c8.d(29);
    static final f0 __ID_GETTER = new f0();

    static {
        HookEntity_ hookEntity_ = new HookEntity_();
        __INSTANCE = hookEntity_;
        Class cls = Long.TYPE;
        Property<HookEntity> property = new Property<>(hookEntity_, 0, 1, cls, "id", true, "id");
        id = property;
        Property<HookEntity> property2 = new Property<>(hookEntity_, 1, 2, cls, "time");
        time = property2;
        Property<HookEntity> property3 = new Property<>(hookEntity_, 2, 3, String.class, "device");
        device = property3;
        Property<HookEntity> property4 = new Property<>(hookEntity_, 3, 4, String.class, "uid");
        uid = property4;
        __ALL_PROPERTIES = new Property[]{property, property2, property3, property4};
        __ID_PROPERTY = property;
    }
    public Property<HookEntity>[] getAllProperties() {
        return __ALL_PROPERTIES;
    }
    public io.objectbox.internal.CursorFactory<HookEntity> getCursorFactory() {
        return (tx, handle, boxStore) -> (io.objectbox.Cursor<HookEntity>) __CURSOR_FACTORY.i(tx, handle, boxStore);
    }
    public String getDbName() {
        return "HookEntity";
    }
    public Class<HookEntity> getEntityClass() {
        return __ENTITY_CLASS;
    }
    public int getEntityId() {
        return 52;
    }
    public String getEntityName() {
        return "HookEntity";
    }
    public io.objectbox.internal.IdGetter<HookEntity> getIdGetter() {
        return entity -> __ID_GETTER.a(entity);
    }
    public Property<HookEntity> getIdProperty() {
        return __ID_PROPERTY;
    }
}
