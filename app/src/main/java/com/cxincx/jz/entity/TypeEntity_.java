package com.cxincx.jz.entity;

import io.objectbox.EntityInfo;
import io.objectbox.Property;
import io.objectbox.internal.ToManyGetter;
import io.objectbox.internal.ToOneGetter;
import io.objectbox.relation.RelationInfo;
import io.objectbox.relation.ToOne;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class TypeEntity_ implements EntityInfo<TypeEntity> {
    public static final Property<TypeEntity>[] __ALL_PROPERTIES;
    public static final String __DB_NAME = "TypeEntity";
    public static final int __ENTITY_ID = 14;
    public static final String __ENTITY_NAME = "TypeEntity";
    public static final Property<TypeEntity> __ID_PROPERTY;
    public static final TypeEntity_ __INSTANCE;
    public static final Property<TypeEntity> bookId;
    public static final Property<TypeEntity> detailType;
    public static final Property<TypeEntity> icon;
    public static final Property<TypeEntity> id;
    public static final Property<TypeEntity> isDelete;
    public static final RelationInfo<TypeEntity, ItemTypeEntity> items;
    public static final Property<TypeEntity> name;
    public static final Property<TypeEntity> order;
    public static final Property<TypeEntity> tint;
    public static final Class<TypeEntity> __ENTITY_CLASS = TypeEntity.class;
    public static final l8.a __CURSOR_FACTORY = new j0(7);
    static final y0 __ID_GETTER = new y0();

    static {
        TypeEntity_ typeEntity_ = new TypeEntity_();
        __INSTANCE = typeEntity_;
        Class cls = Long.TYPE;
        Property<TypeEntity> property = new Property<>(typeEntity_, 0, 1, cls, "id", true, "id");
        id = property;
        Property<TypeEntity> property2 = new Property<>(typeEntity_, 1, 2, String.class, "name");
        name = property2;
        Property<TypeEntity> property3 = new Property<>(typeEntity_, 2, 4, String.class, "icon");
        icon = property3;
        Class cls2 = Integer.TYPE;
        Property<TypeEntity> property4 = new Property<>(typeEntity_, 3, 8, cls2, "tint");
        tint = property4;
        Property<TypeEntity> property5 = new Property<>(typeEntity_, 4, 3, cls2, "detailType");
        detailType = property5;
        Property<TypeEntity> property6 = new Property<>(typeEntity_, 5, 5, Boolean.TYPE, "isDelete");
        isDelete = property6;
        Property<TypeEntity> property7 = new Property<>(typeEntity_, 6, 6, cls, "order");
        order = property7;
        Property<TypeEntity> property8 = new Property<>(typeEntity_, 7, 7, cls, "bookId");
        bookId = property8;
        __ALL_PROPERTIES = new Property[]{property, property2, property3, property4, property5, property6, property7, property8};
        __ID_PROPERTY = property;
        items = new RelationInfo<>(typeEntity_, ItemTypeEntity_.__INSTANCE, new ToManyGetter<TypeEntity, ItemTypeEntity>() { // from class: com.cxincx.jz.entity.TypeEntity_.1
            /* JADX DEBUG: Method merged with bridge method: getToMany(Ljava/lang/Object;)Ljava/util/List; */
            public List<ItemTypeEntity> getToMany(TypeEntity typeEntity) {
                return typeEntity.items;
            }
        }, ItemTypeEntity_.typeId, new ToOneGetter<ItemTypeEntity, TypeEntity>() { // from class: com.cxincx.jz.entity.TypeEntity_.2
            /* JADX DEBUG: Method merged with bridge method: getToOne(Ljava/lang/Object;)Lio/objectbox/relation/ToOne; */
            public ToOne<TypeEntity> getToOne(ItemTypeEntity itemTypeEntity) {
                return itemTypeEntity.type;
            }
        });
    }
    public Property<TypeEntity>[] getAllProperties() {
        return __ALL_PROPERTIES;
    }
    public io.objectbox.internal.CursorFactory<TypeEntity> getCursorFactory() {
        return (tx, handle, boxStore) -> (io.objectbox.Cursor<TypeEntity>) __CURSOR_FACTORY.i(tx, handle, boxStore);
    }
    public String getDbName() {
        return "TypeEntity";
    }
    public Class<TypeEntity> getEntityClass() {
        return __ENTITY_CLASS;
    }
    public int getEntityId() {
        return 14;
    }
    public String getEntityName() {
        return "TypeEntity";
    }
    public io.objectbox.internal.IdGetter<TypeEntity> getIdGetter() {
        return entity -> __ID_GETTER.a(entity);
    }
    public Property<TypeEntity> getIdProperty() {
        return __ID_PROPERTY;
    }
}
