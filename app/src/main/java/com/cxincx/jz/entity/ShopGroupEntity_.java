package com.cxincx.jz.entity;

import io.objectbox.EntityInfo;
import io.objectbox.Property;

/* JADX INFO: loaded from: classes3.dex */
public final class ShopGroupEntity_ implements EntityInfo<ShopGroupEntity> {
    public static final Property<ShopGroupEntity>[] __ALL_PROPERTIES;
    public static final String __DB_NAME = "ShopGroupEntity";
    public static final int __ENTITY_ID = 45;
    public static final String __ENTITY_NAME = "ShopGroupEntity";
    public static final Property<ShopGroupEntity> __ID_PROPERTY;
    public static final ShopGroupEntity_ __INSTANCE;
    public static final Property<ShopGroupEntity> bookId;
    public static final Property<ShopGroupEntity> id;
    public static final Property<ShopGroupEntity> isDelete;
    public static final Property<ShopGroupEntity> name;
    public static final Property<ShopGroupEntity> order;
    public static final Class<ShopGroupEntity> __ENTITY_CLASS = ShopGroupEntity.class;
    public static final l8.a __CURSOR_FACTORY = new h0(5);
    static final t0 __ID_GETTER = new t0();

    static {
        ShopGroupEntity_ shopGroupEntity_ = new ShopGroupEntity_();
        __INSTANCE = shopGroupEntity_;
        Class cls = Long.TYPE;
        Property<ShopGroupEntity> property = new Property<>(shopGroupEntity_, 0, 1, cls, "id", true, "id");
        id = property;
        Property<ShopGroupEntity> property2 = new Property<>(shopGroupEntity_, 1, 2, String.class, "name");
        name = property2;
        Property<ShopGroupEntity> property3 = new Property<>(shopGroupEntity_, 2, 3, Boolean.TYPE, "isDelete");
        isDelete = property3;
        Property<ShopGroupEntity> property4 = new Property<>(shopGroupEntity_, 3, 4, cls, "bookId");
        bookId = property4;
        Property<ShopGroupEntity> property5 = new Property<>(shopGroupEntity_, 4, 5, cls, "order");
        order = property5;
        __ALL_PROPERTIES = new Property[]{property, property2, property3, property4, property5};
        __ID_PROPERTY = property;
    }
    public Property<ShopGroupEntity>[] getAllProperties() {
        return __ALL_PROPERTIES;
    }
    public io.objectbox.internal.CursorFactory<ShopGroupEntity> getCursorFactory() {
        return (tx, handle, boxStore) -> (io.objectbox.Cursor<ShopGroupEntity>) __CURSOR_FACTORY.i(tx, handle, boxStore);
    }
    public String getDbName() {
        return "ShopGroupEntity";
    }
    public Class<ShopGroupEntity> getEntityClass() {
        return __ENTITY_CLASS;
    }
    public int getEntityId() {
        return 45;
    }
    public String getEntityName() {
        return "ShopGroupEntity";
    }
    public io.objectbox.internal.IdGetter<ShopGroupEntity> getIdGetter() {
        return entity -> __ID_GETTER.a(entity);
    }
    public Property<ShopGroupEntity> getIdProperty() {
        return __ID_PROPERTY;
    }
}
