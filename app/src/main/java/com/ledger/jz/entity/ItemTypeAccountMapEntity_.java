package com.ledger.jz.entity;

import io.objectbox.EntityInfo;
import io.objectbox.Property;
import io.objectbox.internal.ToOneGetter;
import io.objectbox.relation.RelationInfo;
import io.objectbox.relation.ToOne;

/* JADX INFO: loaded from: classes3.dex */
public final class ItemTypeAccountMapEntity_ implements EntityInfo<ItemTypeAccountMapEntity> {
    public static final Property<ItemTypeAccountMapEntity>[] __ALL_PROPERTIES;
    public static final String __DB_NAME = "ItemTypeAccountMapEntity";
    public static final int __ENTITY_ID = 22;
    public static final String __ENTITY_NAME = "ItemTypeAccountMapEntity";
    public static final Property<ItemTypeAccountMapEntity> __ID_PROPERTY;
    public static final ItemTypeAccountMapEntity_ __INSTANCE;
    public static final RelationInfo<ItemTypeAccountMapEntity, AccountEntity> account;
    public static final Property<ItemTypeAccountMapEntity> accountId;
    public static final Property<ItemTypeAccountMapEntity> id;
    public static final Class<ItemTypeAccountMapEntity> __ENTITY_CLASS = ItemTypeAccountMapEntity.class;
    public static final l8.a __CURSOR_FACTORY = new j0(0);
    static final Entity_K0 __ID_GETTER = new Entity_K0();

    static {
        ItemTypeAccountMapEntity_ itemTypeAccountMapEntity_ = new ItemTypeAccountMapEntity_();
        __INSTANCE = itemTypeAccountMapEntity_;
        Class cls = Long.TYPE;
        Property<ItemTypeAccountMapEntity> property = new Property<>(itemTypeAccountMapEntity_, 0, 1, cls, "id", true, "id");
        id = property;
        Property<ItemTypeAccountMapEntity> property2 = new Property<>(itemTypeAccountMapEntity_, 1, 3, cls, "accountId", true);
        accountId = property2;
        __ALL_PROPERTIES = new Property[]{property, property2};
        __ID_PROPERTY = property;
        account = new RelationInfo<>(itemTypeAccountMapEntity_, AccountEntity_.__INSTANCE, property2, new ToOneGetter<ItemTypeAccountMapEntity, AccountEntity>() { // from class: com.ledger.jz.entity.ItemTypeAccountMapEntity_.1
            /* JADX DEBUG: Method merged with bridge method: getToOne(Ljava/lang/Object;)Lio/objectbox/relation/ToOne; */
            public ToOne<AccountEntity> getToOne(ItemTypeAccountMapEntity itemTypeAccountMapEntity) {
                return itemTypeAccountMapEntity.account;
            }
        });
    }
    public Property<ItemTypeAccountMapEntity>[] getAllProperties() {
        return __ALL_PROPERTIES;
    }
    public io.objectbox.internal.CursorFactory<ItemTypeAccountMapEntity> getCursorFactory() {
        return (tx, handle, boxStore) -> (io.objectbox.Cursor<ItemTypeAccountMapEntity>) __CURSOR_FACTORY.i(tx, handle, boxStore);
    }
    public String getDbName() {
        return "ItemTypeAccountMapEntity";
    }
    public Class<ItemTypeAccountMapEntity> getEntityClass() {
        return __ENTITY_CLASS;
    }
    public int getEntityId() {
        return 22;
    }
    public String getEntityName() {
        return "ItemTypeAccountMapEntity";
    }
    public io.objectbox.internal.IdGetter<ItemTypeAccountMapEntity> getIdGetter() {
        return entity -> __ID_GETTER.a(entity);
    }
    public Property<ItemTypeAccountMapEntity> getIdProperty() {
        return __ID_PROPERTY;
    }
}
