package com.cxincx.jz.entity;

import io.objectbox.EntityInfo;
import io.objectbox.Property;
import io.objectbox.internal.ToOneGetter;
import io.objectbox.relation.RelationInfo;
import io.objectbox.relation.ToOne;

/* JADX INFO: loaded from: classes3.dex */
public final class AutoTypeMapEntity_ implements EntityInfo<AutoTypeMapEntity> {
    public static final Property<AutoTypeMapEntity>[] __ALL_PROPERTIES;
    public static final String __DB_NAME = "AutoTypeMapEntity";
    public static final int __ENTITY_ID = 19;
    public static final String __ENTITY_NAME = "AutoTypeMapEntity";
    public static final Property<AutoTypeMapEntity> __ID_PROPERTY;
    public static final AutoTypeMapEntity_ __INSTANCE;
    public static final Property<AutoTypeMapEntity> id;
    public static final RelationInfo<AutoTypeMapEntity, ItemTypeEntity> itemType;
    public static final Property<AutoTypeMapEntity> itemTypeId;
    public static final Property<AutoTypeMapEntity> text;
    public static final Class<AutoTypeMapEntity> __ENTITY_CLASS = AutoTypeMapEntity.class;
    public static final l8.a __CURSOR_FACTORY = new i1.a(21);
    static final n __ID_GETTER = new n();

    static {
        AutoTypeMapEntity_ autoTypeMapEntity_ = new AutoTypeMapEntity_();
        __INSTANCE = autoTypeMapEntity_;
        Class cls = Long.TYPE;
        Property<AutoTypeMapEntity> property = new Property<>(autoTypeMapEntity_, 0, 1, cls, "id", true, "id");
        id = property;
        Property<AutoTypeMapEntity> property2 = new Property<>(autoTypeMapEntity_, 1, 2, String.class, "text");
        text = property2;
        Property<AutoTypeMapEntity> property3 = new Property<>(autoTypeMapEntity_, 2, 3, cls, "itemTypeId", true);
        itemTypeId = property3;
        __ALL_PROPERTIES = new Property[]{property, property2, property3};
        __ID_PROPERTY = property;
        itemType = new RelationInfo<>(autoTypeMapEntity_, ItemTypeEntity_.__INSTANCE, property3, new ToOneGetter<AutoTypeMapEntity, ItemTypeEntity>() { // from class: com.cxincx.jz.entity.AutoTypeMapEntity_.1
            /* JADX DEBUG: Method merged with bridge method: getToOne(Ljava/lang/Object;)Lio/objectbox/relation/ToOne; */
            public ToOne<ItemTypeEntity> getToOne(AutoTypeMapEntity autoTypeMapEntity) {
                return autoTypeMapEntity.itemType;
            }
        });
    }
    public Property<AutoTypeMapEntity>[] getAllProperties() {
        return __ALL_PROPERTIES;
    }
    public io.objectbox.internal.CursorFactory<AutoTypeMapEntity> getCursorFactory() {
        return (tx, handle, boxStore) -> (io.objectbox.Cursor<AutoTypeMapEntity>) __CURSOR_FACTORY.i(tx, handle, boxStore);
    }
    public String getDbName() {
        return "AutoTypeMapEntity";
    }
    public Class<AutoTypeMapEntity> getEntityClass() {
        return __ENTITY_CLASS;
    }
    public int getEntityId() {
        return 19;
    }
    public String getEntityName() {
        return "AutoTypeMapEntity";
    }
    public io.objectbox.internal.IdGetter<AutoTypeMapEntity> getIdGetter() {
        return entity -> __ID_GETTER.a(entity);
    }
    public Property<AutoTypeMapEntity> getIdProperty() {
        return __ID_PROPERTY;
    }
}
