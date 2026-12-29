package com.ledger.jz.entity;

import io.objectbox.EntityInfo;
import io.objectbox.Property;

/* JADX INFO: loaded from: classes3.dex */
public final class LocationEntity_ implements EntityInfo<LocationEntity> {
    public static final Property<LocationEntity>[] __ALL_PROPERTIES;
    public static final String __DB_NAME = "LocationEntity";
    public static final int __ENTITY_ID = 55;
    public static final String __ENTITY_NAME = "LocationEntity";
    public static final Property<LocationEntity> __ID_PROPERTY;
    public static final LocationEntity_ __INSTANCE;
    public static final Property<LocationEntity> address;
    public static final Property<LocationEntity> addressDetail;
    public static final Property<LocationEntity> id;
    public static final Property<LocationEntity> latitude;
    public static final Property<LocationEntity> longitude;
    public static final Class<LocationEntity> __ENTITY_CLASS = LocationEntity.class;
    public static final l8.a __CURSOR_FACTORY = new j0(2);
    static final o0 __ID_GETTER = new o0();

    static {
        LocationEntity_ locationEntity_ = new LocationEntity_();
        __INSTANCE = locationEntity_;
        Property<LocationEntity> property = new Property<>(locationEntity_, 0, 1, Long.TYPE, "id", true, "id");
        id = property;
        Class cls = Double.TYPE;
        Property<LocationEntity> property2 = new Property<>(locationEntity_, 1, 2, cls, "latitude");
        latitude = property2;
        Property<LocationEntity> property3 = new Property<>(locationEntity_, 2, 3, cls, "longitude");
        longitude = property3;
        Property<LocationEntity> property4 = new Property<>(locationEntity_, 3, 4, String.class, "address");
        address = property4;
        Property<LocationEntity> property5 = new Property<>(locationEntity_, 4, 5, String.class, "addressDetail");
        addressDetail = property5;
        __ALL_PROPERTIES = new Property[]{property, property2, property3, property4, property5};
        __ID_PROPERTY = property;
    }
    public Property<LocationEntity>[] getAllProperties() {
        return __ALL_PROPERTIES;
    }
    public io.objectbox.internal.CursorFactory<LocationEntity> getCursorFactory() {
        return (tx, handle, boxStore) -> (io.objectbox.Cursor<LocationEntity>) __CURSOR_FACTORY.i(tx, handle, boxStore);
    }
    public String getDbName() {
        return "LocationEntity";
    }
    public Class<LocationEntity> getEntityClass() {
        return __ENTITY_CLASS;
    }
    public int getEntityId() {
        return 55;
    }
    public String getEntityName() {
        return "LocationEntity";
    }
    public io.objectbox.internal.IdGetter<LocationEntity> getIdGetter() {
        return entity -> __ID_GETTER.a(entity);
    }
    public Property<LocationEntity> getIdProperty() {
        return __ID_PROPERTY;
    }
}
