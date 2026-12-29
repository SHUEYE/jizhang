package com.cxincx.jz.entity;

import io.objectbox.EntityInfo;
import io.objectbox.Property;

/* JADX INFO: loaded from: classes3.dex */
public final class SmsEntity_ implements EntityInfo<SmsEntity> {
    public static final Property<SmsEntity>[] __ALL_PROPERTIES;
    public static final String __DB_NAME = "SmsEntity";
    public static final int __ENTITY_ID = 30;
    public static final String __ENTITY_NAME = "SmsEntity";
    public static final Property<SmsEntity> __ID_PROPERTY;
    public static final SmsEntity_ __INSTANCE;
    public static final Property<SmsEntity> content;
    public static final Property<SmsEntity> id;
    public static final Property<SmsEntity> read;
    public static final Property<SmsEntity> time;
    public static final Class<SmsEntity> __ENTITY_CLASS = SmsEntity.class;
    public static final l8.a __CURSOR_FACTORY = new j0(5);
    static final u0 __ID_GETTER = new u0();

    static {
        SmsEntity_ smsEntity_ = new SmsEntity_();
        __INSTANCE = smsEntity_;
        Class cls = Long.TYPE;
        Property<SmsEntity> property = new Property<>(smsEntity_, 0, 1, cls, "id", true, "id");
        id = property;
        Property<SmsEntity> property2 = new Property<>(smsEntity_, 1, 2, String.class, "content");
        content = property2;
        Property<SmsEntity> property3 = new Property<>(smsEntity_, 2, 4, Boolean.TYPE, "read");
        read = property3;
        Property<SmsEntity> property4 = new Property<>(smsEntity_, 3, 6, cls, "time");
        time = property4;
        __ALL_PROPERTIES = new Property[]{property, property2, property3, property4};
        __ID_PROPERTY = property;
    }
    public Property<SmsEntity>[] getAllProperties() {
        return __ALL_PROPERTIES;
    }
    public io.objectbox.internal.CursorFactory<SmsEntity> getCursorFactory() {
        return (tx, handle, boxStore) -> (io.objectbox.Cursor<SmsEntity>) __CURSOR_FACTORY.i(tx, handle, boxStore);
    }
    public String getDbName() {
        return "SmsEntity";
    }
    public Class<SmsEntity> getEntityClass() {
        return __ENTITY_CLASS;
    }
    public int getEntityId() {
        return 30;
    }
    public String getEntityName() {
        return "SmsEntity";
    }
    public io.objectbox.internal.IdGetter<SmsEntity> getIdGetter() {
        return entity -> __ID_GETTER.a(entity);
    }
    public Property<SmsEntity> getIdProperty() {
        return __ID_PROPERTY;
    }
}
