package com.ledger.jz.entity;

import io.objectbox.EntityInfo;
import io.objectbox.Property;
import io.objectbox.internal.ToOneGetter;
import io.objectbox.relation.RelationInfo;
import io.objectbox.relation.ToOne;

/* JADX INFO: loaded from: classes3.dex */
public final class ImportTypeMapEntity_ implements EntityInfo<ImportTypeMapEntity> {
    public static final Property<ImportTypeMapEntity>[] __ALL_PROPERTIES;
    public static final String __DB_NAME = "ImportTypeMapEntity";
    public static final int __ENTITY_ID = 24;
    public static final String __ENTITY_NAME = "ImportTypeMapEntity";
    public static final Property<ImportTypeMapEntity> __ID_PROPERTY;
    public static final ImportTypeMapEntity_ __INSTANCE;
    public static final Property<ImportTypeMapEntity> bookId;
    public static final Property<ImportTypeMapEntity> detailType;
    public static final Property<ImportTypeMapEntity> id;
    public static final RelationInfo<ImportTypeMapEntity, ItemTypeEntity> itemType;
    public static final Property<ImportTypeMapEntity> itemTypeId;
    public static final Property<ImportTypeMapEntity> text;
    public static final Class<ImportTypeMapEntity> __ENTITY_CLASS = ImportTypeMapEntity.class;
    public static final l8.a __CURSOR_FACTORY = new h0(0);
    static final i0 __ID_GETTER = new i0();

    static {
        ImportTypeMapEntity_ importTypeMapEntity_ = new ImportTypeMapEntity_();
        __INSTANCE = importTypeMapEntity_;
        Class cls = Long.TYPE;
        Property<ImportTypeMapEntity> property = new Property<>(importTypeMapEntity_, 0, 1, cls, "id", true, "id");
        id = property;
        Property<ImportTypeMapEntity> property2 = new Property<>(importTypeMapEntity_, 1, 2, String.class, "text");
        text = property2;
        Property<ImportTypeMapEntity> property3 = new Property<>(importTypeMapEntity_, 2, 4, cls, "bookId");
        bookId = property3;
        Property<ImportTypeMapEntity> property4 = new Property<>(importTypeMapEntity_, 3, 5, Integer.TYPE, "detailType");
        detailType = property4;
        Property<ImportTypeMapEntity> property5 = new Property<>(importTypeMapEntity_, 4, 3, cls, "itemTypeId", true);
        itemTypeId = property5;
        __ALL_PROPERTIES = new Property[]{property, property2, property3, property4, property5};
        __ID_PROPERTY = property;
        itemType = new RelationInfo<>(importTypeMapEntity_, ItemTypeEntity_.__INSTANCE, property5, new ToOneGetter<ImportTypeMapEntity, ItemTypeEntity>() { // from class: com.ledger.jz.entity.ImportTypeMapEntity_.1
            /* JADX DEBUG: Method merged with bridge method: getToOne(Ljava/lang/Object;)Lio/objectbox/relation/ToOne; */
            public ToOne<ItemTypeEntity> getToOne(ImportTypeMapEntity importTypeMapEntity) {
                return importTypeMapEntity.itemType;
            }
        });
    }
    public Property<ImportTypeMapEntity>[] getAllProperties() {
        return __ALL_PROPERTIES;
    }
    public io.objectbox.internal.CursorFactory<ImportTypeMapEntity> getCursorFactory() {
        return (tx, handle, boxStore) -> (io.objectbox.Cursor<ImportTypeMapEntity>) __CURSOR_FACTORY.i(tx, handle, boxStore);
    }
    public String getDbName() {
        return "ImportTypeMapEntity";
    }
    public Class<ImportTypeMapEntity> getEntityClass() {
        return __ENTITY_CLASS;
    }
    public int getEntityId() {
        return 24;
    }
    public String getEntityName() {
        return "ImportTypeMapEntity";
    }
    public io.objectbox.internal.IdGetter<ImportTypeMapEntity> getIdGetter() {
        return entity -> __ID_GETTER.a(entity);
    }
    public Property<ImportTypeMapEntity> getIdProperty() {
        return __ID_PROPERTY;
    }
}
