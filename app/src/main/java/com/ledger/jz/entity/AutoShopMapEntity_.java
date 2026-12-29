package com.ledger.jz.entity;

import io.objectbox.EntityInfo;
import io.objectbox.Property;
import io.objectbox.internal.ToOneGetter;
import io.objectbox.relation.RelationInfo;
import io.objectbox.relation.ToOne;

/* JADX INFO: loaded from: classes3.dex */
public final class AutoShopMapEntity_ implements EntityInfo<AutoShopMapEntity> {
    public static final Property<AutoShopMapEntity>[] __ALL_PROPERTIES;
    public static final String __DB_NAME = "AutoShopMapEntity";
    public static final int __ENTITY_ID = 37;
    public static final String __ENTITY_NAME = "AutoShopMapEntity";
    public static final Property<AutoShopMapEntity> __ID_PROPERTY;
    public static final AutoShopMapEntity_ __INSTANCE;
    public static final Property<AutoShopMapEntity> id;
    public static final RelationInfo<AutoShopMapEntity, ShopEntity> shop;
    public static final Property<AutoShopMapEntity> shopId;
    public static final Property<AutoShopMapEntity> text;
    public static final Class<AutoShopMapEntity> __ENTITY_CLASS = AutoShopMapEntity.class;
    public static final l8.a __CURSOR_FACTORY = new i1.a(20);
    static final l __ID_GETTER = new l();

    static {
        AutoShopMapEntity_ autoShopMapEntity_ = new AutoShopMapEntity_();
        __INSTANCE = autoShopMapEntity_;
        Class cls = Long.TYPE;
        Property<AutoShopMapEntity> property = new Property<>(autoShopMapEntity_, 0, 1, cls, "id", true, "id");
        id = property;
        Property<AutoShopMapEntity> property2 = new Property<>(autoShopMapEntity_, 1, 2, String.class, "text");
        text = property2;
        Property<AutoShopMapEntity> property3 = new Property<>(autoShopMapEntity_, 2, 3, cls, "shopId", true);
        shopId = property3;
        __ALL_PROPERTIES = new Property[]{property, property2, property3};
        __ID_PROPERTY = property;
        shop = new RelationInfo<>(autoShopMapEntity_, ShopEntity_.__INSTANCE, property3, new ToOneGetter<AutoShopMapEntity, ShopEntity>() { // from class: com.ledger.jz.entity.AutoShopMapEntity_.1
            /* JADX DEBUG: Method merged with bridge method: getToOne(Ljava/lang/Object;)Lio/objectbox/relation/ToOne; */
            public ToOne<ShopEntity> getToOne(AutoShopMapEntity autoShopMapEntity) {
                return autoShopMapEntity.shop;
            }
        });
    }
    public Property<AutoShopMapEntity>[] getAllProperties() {
        return __ALL_PROPERTIES;
    }
    public io.objectbox.internal.CursorFactory<AutoShopMapEntity> getCursorFactory() {
        return (tx, handle, boxStore) -> (io.objectbox.Cursor<AutoShopMapEntity>) __CURSOR_FACTORY.i(tx, handle, boxStore);
    }
    public String getDbName() {
        return "AutoShopMapEntity";
    }
    public Class<AutoShopMapEntity> getEntityClass() {
        return __ENTITY_CLASS;
    }
    public int getEntityId() {
        return 37;
    }
    public String getEntityName() {
        return "AutoShopMapEntity";
    }
    public io.objectbox.internal.IdGetter<AutoShopMapEntity> getIdGetter() {
        return entity -> __ID_GETTER.a(entity);
    }
    public Property<AutoShopMapEntity> getIdProperty() {
        return __ID_PROPERTY;
    }
}
