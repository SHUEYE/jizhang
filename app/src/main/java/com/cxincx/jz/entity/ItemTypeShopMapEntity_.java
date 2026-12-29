package com.cxincx.jz.entity;

import io.objectbox.EntityInfo;
import io.objectbox.Property;
import io.objectbox.internal.ToOneGetter;
import io.objectbox.relation.RelationInfo;
import io.objectbox.relation.ToOne;

/* JADX INFO: loaded from: classes3.dex */
public final class ItemTypeShopMapEntity_ implements EntityInfo<ItemTypeShopMapEntity> {
    public static final Property<ItemTypeShopMapEntity>[] __ALL_PROPERTIES;
    public static final String __DB_NAME = "ItemTypeShopMapEntity";
    public static final int __ENTITY_ID = 43;
    public static final String __ENTITY_NAME = "ItemTypeShopMapEntity";
    public static final Property<ItemTypeShopMapEntity> __ID_PROPERTY;
    public static final ItemTypeShopMapEntity_ __INSTANCE;
    public static final Property<ItemTypeShopMapEntity> id;
    public static final RelationInfo<ItemTypeShopMapEntity, ShopEntity> shop;
    public static final Property<ItemTypeShopMapEntity> shopId;
    public static final Class<ItemTypeShopMapEntity> __ENTITY_CLASS = ItemTypeShopMapEntity.class;
    public static final l8.a __CURSOR_FACTORY = new h0(2);
    static final n0 __ID_GETTER = new n0();

    static {
        ItemTypeShopMapEntity_ itemTypeShopMapEntity_ = new ItemTypeShopMapEntity_();
        __INSTANCE = itemTypeShopMapEntity_;
        Class cls = Long.TYPE;
        Property<ItemTypeShopMapEntity> property = new Property<>(itemTypeShopMapEntity_, 0, 1, cls, "id", true, "id");
        id = property;
        Property<ItemTypeShopMapEntity> property2 = new Property<>(itemTypeShopMapEntity_, 1, 2, cls, "shopId", true);
        shopId = property2;
        __ALL_PROPERTIES = new Property[]{property, property2};
        __ID_PROPERTY = property;
        shop = new RelationInfo<>(itemTypeShopMapEntity_, ShopEntity_.__INSTANCE, property2, new ToOneGetter<ItemTypeShopMapEntity, ShopEntity>() { // from class: com.cxincx.jz.entity.ItemTypeShopMapEntity_.1
            /* JADX DEBUG: Method merged with bridge method: getToOne(Ljava/lang/Object;)Lio/objectbox/relation/ToOne; */
            public ToOne<ShopEntity> getToOne(ItemTypeShopMapEntity itemTypeShopMapEntity) {
                return itemTypeShopMapEntity.shop;
            }
        });
    }
    public Property<ItemTypeShopMapEntity>[] getAllProperties() {
        return __ALL_PROPERTIES;
    }
    public io.objectbox.internal.CursorFactory<ItemTypeShopMapEntity> getCursorFactory() {
        return (tx, handle, boxStore) -> (io.objectbox.Cursor<ItemTypeShopMapEntity>) __CURSOR_FACTORY.i(tx, handle, boxStore);
    }
    public String getDbName() {
        return "ItemTypeShopMapEntity";
    }
    public Class<ItemTypeShopMapEntity> getEntityClass() {
        return __ENTITY_CLASS;
    }
    public int getEntityId() {
        return 43;
    }
    public String getEntityName() {
        return "ItemTypeShopMapEntity";
    }
    public io.objectbox.internal.IdGetter<ItemTypeShopMapEntity> getIdGetter() {
        return entity -> __ID_GETTER.a(entity);
    }
    public Property<ItemTypeShopMapEntity> getIdProperty() {
        return __ID_PROPERTY;
    }
}
