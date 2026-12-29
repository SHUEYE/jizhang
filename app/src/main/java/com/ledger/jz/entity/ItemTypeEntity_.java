package com.ledger.jz.entity;

import io.objectbox.EntityInfo;
import io.objectbox.Property;
import io.objectbox.internal.ToOneGetter;
import io.objectbox.relation.RelationInfo;
import io.objectbox.relation.ToOne;

/* JADX INFO: loaded from: classes3.dex */
public final class ItemTypeEntity_ implements EntityInfo<ItemTypeEntity> {
    public static final Property<ItemTypeEntity>[] __ALL_PROPERTIES;
    public static final String __DB_NAME = "ItemTypeEntity";
    public static final int __ENTITY_ID = 13;
    public static final String __ENTITY_NAME = "ItemTypeEntity";
    public static final Property<ItemTypeEntity> __ID_PROPERTY;
    public static final ItemTypeEntity_ __INSTANCE;
    public static final Property<ItemTypeEntity> bookId;
    public static final Property<ItemTypeEntity> commonlyOrder;
    public static final Property<ItemTypeEntity> detailType;
    public static final Property<ItemTypeEntity> icon;
    public static final Property<ItemTypeEntity> id;
    public static final Property<ItemTypeEntity> isDelete;
    public static final Property<ItemTypeEntity> name;
    public static final Property<ItemTypeEntity> order;
    public static final Property<ItemTypeEntity> tint;
    public static final RelationInfo<ItemTypeEntity, TypeEntity> type;
    public static final Property<ItemTypeEntity> typeId;
    public static final Property<ItemTypeEntity> useCount;
    public static final Class<ItemTypeEntity> __ENTITY_CLASS = ItemTypeEntity.class;
    public static final l8.a __CURSOR_FACTORY = new h0(1);
    static final l0 __ID_GETTER = new l0();

    static {
        ItemTypeEntity_ itemTypeEntity_ = new ItemTypeEntity_();
        __INSTANCE = itemTypeEntity_;
        Class cls = Long.TYPE;
        Property<ItemTypeEntity> property = new Property<>(itemTypeEntity_, 0, 1, cls, "id", true, "id");
        id = property;
        Property<ItemTypeEntity> property2 = new Property<>(itemTypeEntity_, 1, 2, String.class, "name");
        name = property2;
        Property<ItemTypeEntity> property3 = new Property<>(itemTypeEntity_, 2, 3, cls, "useCount");
        useCount = property3;
        Class cls2 = Integer.TYPE;
        Property<ItemTypeEntity> property4 = new Property<>(itemTypeEntity_, 3, 7, cls2, "detailType");
        detailType = property4;
        Property<ItemTypeEntity> property5 = new Property<>(itemTypeEntity_, 4, 8, Boolean.TYPE, "isDelete");
        isDelete = property5;
        Property<ItemTypeEntity> property6 = new Property<>(itemTypeEntity_, 5, 9, cls, "order");
        order = property6;
        Property<ItemTypeEntity> property7 = new Property<>(itemTypeEntity_, 6, 10, cls, "bookId");
        bookId = property7;
        Property<ItemTypeEntity> property8 = new Property<>(itemTypeEntity_, 7, 11, String.class, "icon");
        icon = property8;
        Property<ItemTypeEntity> property9 = new Property<>(itemTypeEntity_, 8, 12, cls2, "tint");
        tint = property9;
        Property<ItemTypeEntity> property10 = new Property<>(itemTypeEntity_, 9, 13, cls, "commonlyOrder");
        commonlyOrder = property10;
        Property<ItemTypeEntity> property11 = new Property<>(itemTypeEntity_, 10, 5, cls, "typeId", true);
        typeId = property11;
        __ALL_PROPERTIES = new Property[]{property, property2, property3, property4, property5, property6, property7, property8, property9, property10, property11};
        __ID_PROPERTY = property;
        type = new RelationInfo<>(itemTypeEntity_, TypeEntity_.__INSTANCE, property11, new ToOneGetter<ItemTypeEntity, TypeEntity>() { // from class: com.ledger.jz.entity.ItemTypeEntity_.1
            /* JADX DEBUG: Method merged with bridge method: getToOne(Ljava/lang/Object;)Lio/objectbox/relation/ToOne; */
            public ToOne<TypeEntity> getToOne(ItemTypeEntity itemTypeEntity) {
                return itemTypeEntity.type;
            }
        });
    }
    public Property<ItemTypeEntity>[] getAllProperties() {
        return __ALL_PROPERTIES;
    }
    public io.objectbox.internal.CursorFactory<ItemTypeEntity> getCursorFactory() {
        return (tx, handle, boxStore) -> (io.objectbox.Cursor<ItemTypeEntity>) __CURSOR_FACTORY.i(tx, handle, boxStore);
    }
    public String getDbName() {
        return "ItemTypeEntity";
    }
    public Class<ItemTypeEntity> getEntityClass() {
        return __ENTITY_CLASS;
    }
    public int getEntityId() {
        return 13;
    }
    public String getEntityName() {
        return "ItemTypeEntity";
    }
    public io.objectbox.internal.IdGetter<ItemTypeEntity> getIdGetter() {
        return entity -> __ID_GETTER.a(entity);
    }
    public Property<ItemTypeEntity> getIdProperty() {
        return __ID_PROPERTY;
    }
}
