package com.ledger.jz.entity;

import io.objectbox.EntityInfo;
import io.objectbox.Property;
import io.objectbox.internal.ToManyGetter;
import io.objectbox.relation.RelationInfo;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class ItemTypeMemberMapEntity_ implements EntityInfo<ItemTypeMemberMapEntity> {
    public static final Property<ItemTypeMemberMapEntity>[] __ALL_PROPERTIES;
    public static final String __DB_NAME = "ItemTypeMemberMapEntity";
    public static final int __ENTITY_ID = 25;
    public static final String __ENTITY_NAME = "ItemTypeMemberMapEntity";
    public static final Property<ItemTypeMemberMapEntity> __ID_PROPERTY;
    public static final ItemTypeMemberMapEntity_ __INSTANCE;
    public static final Property<ItemTypeMemberMapEntity> id;
    public static final RelationInfo<ItemTypeMemberMapEntity, MemberEntity> members;
    public static final Class<ItemTypeMemberMapEntity> __ENTITY_CLASS = ItemTypeMemberMapEntity.class;
    public static final l8.a __CURSOR_FACTORY = new j0(1);
    static final m0 __ID_GETTER = new m0();

    static {
        ItemTypeMemberMapEntity_ itemTypeMemberMapEntity_ = new ItemTypeMemberMapEntity_();
        __INSTANCE = itemTypeMemberMapEntity_;
        Property<ItemTypeMemberMapEntity> property = new Property<>(itemTypeMemberMapEntity_, 0, 1, Long.TYPE, "id", true, "id");
        id = property;
        __ALL_PROPERTIES = new Property[]{property};
        __ID_PROPERTY = property;
        members = new RelationInfo<>(itemTypeMemberMapEntity_, MemberEntity_.__INSTANCE, new ToManyGetter<ItemTypeMemberMapEntity, MemberEntity>() { // from class: com.ledger.jz.entity.ItemTypeMemberMapEntity_.1
            /* JADX DEBUG: Method merged with bridge method: getToMany(Ljava/lang/Object;)Ljava/util/List; */
            public List<MemberEntity> getToMany(ItemTypeMemberMapEntity itemTypeMemberMapEntity) {
                return itemTypeMemberMapEntity.members;
            }
        }, 4);
    }
    public Property<ItemTypeMemberMapEntity>[] getAllProperties() {
        return __ALL_PROPERTIES;
    }
    public io.objectbox.internal.CursorFactory<ItemTypeMemberMapEntity> getCursorFactory() {
        return (tx, handle, boxStore) -> (io.objectbox.Cursor<ItemTypeMemberMapEntity>) __CURSOR_FACTORY.i(tx, handle, boxStore);
    }
    public String getDbName() {
        return "ItemTypeMemberMapEntity";
    }
    public Class<ItemTypeMemberMapEntity> getEntityClass() {
        return __ENTITY_CLASS;
    }
    public int getEntityId() {
        return 25;
    }
    public String getEntityName() {
        return "ItemTypeMemberMapEntity";
    }
    public io.objectbox.internal.IdGetter<ItemTypeMemberMapEntity> getIdGetter() {
        return entity -> __ID_GETTER.a(entity);
    }
    public Property<ItemTypeMemberMapEntity> getIdProperty() {
        return __ID_PROPERTY;
    }
}
