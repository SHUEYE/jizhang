package com.ledger.jz.entity;

import io.objectbox.EntityInfo;
import io.objectbox.Property;
import io.objectbox.internal.ToManyGetter;
import io.objectbox.relation.RelationInfo;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class TagGroupEntity_ implements EntityInfo<TagGroupEntity> {
    public static final Property<TagGroupEntity>[] __ALL_PROPERTIES;
    public static final String __DB_NAME = "TagGroupEntity";
    public static final int __ENTITY_ID = 42;
    public static final String __ENTITY_NAME = "TagGroupEntity";
    public static final Property<TagGroupEntity> __ID_PROPERTY;
    public static final TagGroupEntity_ __INSTANCE;
    public static final Property<TagGroupEntity> bookId;
    public static final Property<TagGroupEntity> id;
    public static final Property<TagGroupEntity> isDelete;
    public static final Property<TagGroupEntity> name;
    public static final Property<TagGroupEntity> order;
    public static final RelationInfo<TagGroupEntity, TagEntity> tags;
    public static final Class<TagGroupEntity> __ENTITY_CLASS = TagGroupEntity.class;
    public static final l8.a __CURSOR_FACTORY = new j0(6);
    static final w0 __ID_GETTER = new w0();

    static {
        TagGroupEntity_ tagGroupEntity_ = new TagGroupEntity_();
        __INSTANCE = tagGroupEntity_;
        Class cls = Long.TYPE;
        Property<TagGroupEntity> property = new Property<>(tagGroupEntity_, 0, 1, cls, "id", true, "id");
        id = property;
        Property<TagGroupEntity> property2 = new Property<>(tagGroupEntity_, 1, 2, String.class, "name");
        name = property2;
        Property<TagGroupEntity> property3 = new Property<>(tagGroupEntity_, 2, 3, Boolean.TYPE, "isDelete");
        isDelete = property3;
        Property<TagGroupEntity> property4 = new Property<>(tagGroupEntity_, 3, 4, cls, "bookId");
        bookId = property4;
        Property<TagGroupEntity> property5 = new Property<>(tagGroupEntity_, 4, 5, cls, "order");
        order = property5;
        __ALL_PROPERTIES = new Property[]{property, property2, property3, property4, property5};
        __ID_PROPERTY = property;
        tags = new RelationInfo<>(tagGroupEntity_, TagEntity_.__INSTANCE, new ToManyGetter<TagGroupEntity, TagEntity>() { // from class: com.ledger.jz.entity.TagGroupEntity_.1
            /* JADX DEBUG: Method merged with bridge method: getToMany(Ljava/lang/Object;)Ljava/util/List; */
            public List<TagEntity> getToMany(TagGroupEntity tagGroupEntity) {
                return tagGroupEntity.tags;
            }
        }, 15);
    }
    public Property<TagGroupEntity>[] getAllProperties() {
        return __ALL_PROPERTIES;
    }
    public io.objectbox.internal.CursorFactory<TagGroupEntity> getCursorFactory() {
        return (tx, handle, boxStore) -> (io.objectbox.Cursor<TagGroupEntity>) __CURSOR_FACTORY.i(tx, handle, boxStore);
    }
    public String getDbName() {
        return "TagGroupEntity";
    }
    public Class<TagGroupEntity> getEntityClass() {
        return __ENTITY_CLASS;
    }
    public int getEntityId() {
        return 42;
    }
    public String getEntityName() {
        return "TagGroupEntity";
    }
    public io.objectbox.internal.IdGetter<TagGroupEntity> getIdGetter() {
        return entity -> __ID_GETTER.a(entity);
    }
    public Property<TagGroupEntity> getIdProperty() {
        return __ID_PROPERTY;
    }
}
