package com.ledger.jz.entity;

import io.objectbox.EntityInfo;
import io.objectbox.Property;
import io.objectbox.internal.ToOneGetter;
import io.objectbox.relation.RelationInfo;
import io.objectbox.relation.ToOne;

/* JADX INFO: loaded from: classes3.dex */
public final class ShopEntity_ implements EntityInfo<ShopEntity> {
    public static final Property<ShopEntity>[] __ALL_PROPERTIES;
    public static final String __DB_NAME = "ShopEntity";
    public static final int __ENTITY_ID = 36;
    public static final String __ENTITY_NAME = "ShopEntity";
    public static final Property<ShopEntity> __ID_PROPERTY;
    public static final ShopEntity_ __INSTANCE;
    public static final Property<ShopEntity> bookId;
    public static final RelationInfo<ShopEntity, ShopGroupEntity> group;
    public static final Property<ShopEntity> groupId;
    public static final Property<ShopEntity> icon;
    public static final Property<ShopEntity> id;
    public static final Property<ShopEntity> isDelete;
    public static final Property<ShopEntity> name;
    public static final Property<ShopEntity> order;
    public static final Class<ShopEntity> __ENTITY_CLASS = ShopEntity.class;
    public static final l8.a __CURSOR_FACTORY = new j0(4);
    static final s0 __ID_GETTER = new s0();

    static {
        ShopEntity_ shopEntity_ = new ShopEntity_();
        __INSTANCE = shopEntity_;
        Class cls = Long.TYPE;
        Property<ShopEntity> property = new Property<>(shopEntity_, 0, 1, cls, "id", true, "id");
        id = property;
        Property<ShopEntity> property2 = new Property<>(shopEntity_, 1, 5, cls, "bookId");
        bookId = property2;
        Property<ShopEntity> property3 = new Property<>(shopEntity_, 2, 2, String.class, "name");
        name = property3;
        Property<ShopEntity> property4 = new Property<>(shopEntity_, 3, 3, Boolean.TYPE, "isDelete");
        isDelete = property4;
        Property<ShopEntity> property5 = new Property<>(shopEntity_, 4, 4, cls, "order");
        order = property5;
        Property<ShopEntity> property6 = new Property<>(shopEntity_, 5, 6, String.class, "icon");
        icon = property6;
        Property<ShopEntity> property7 = new Property<>(shopEntity_, 6, 7, cls, "groupId", true);
        groupId = property7;
        __ALL_PROPERTIES = new Property[]{property, property2, property3, property4, property5, property6, property7};
        __ID_PROPERTY = property;
        group = new RelationInfo<>(shopEntity_, ShopGroupEntity_.__INSTANCE, property7, new ToOneGetter<ShopEntity, ShopGroupEntity>() { // from class: com.ledger.jz.entity.ShopEntity_.1
            /* JADX DEBUG: Method merged with bridge method: getToOne(Ljava/lang/Object;)Lio/objectbox/relation/ToOne; */
            public ToOne<ShopGroupEntity> getToOne(ShopEntity shopEntity) {
                return shopEntity.group;
            }
        });
    }
    public Property<ShopEntity>[] getAllProperties() {
        return __ALL_PROPERTIES;
    }
    public io.objectbox.internal.CursorFactory<ShopEntity> getCursorFactory() {
        return (tx, handle, boxStore) -> (io.objectbox.Cursor<ShopEntity>) __CURSOR_FACTORY.i(tx, handle, boxStore);
    }
    public String getDbName() {
        return "ShopEntity";
    }
    public Class<ShopEntity> getEntityClass() {
        return __ENTITY_CLASS;
    }
    public int getEntityId() {
        return 36;
    }
    public String getEntityName() {
        return "ShopEntity";
    }
    public io.objectbox.internal.IdGetter<ShopEntity> getIdGetter() {
        return entity -> __ID_GETTER.a(entity);
    }
    public Property<ShopEntity> getIdProperty() {
        return __ID_PROPERTY;
    }
}
