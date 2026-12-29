package com.ledger.jz.entity;

import io.objectbox.EntityInfo;
import io.objectbox.Property;
import io.objectbox.internal.ToOneGetter;
import io.objectbox.relation.RelationInfo;
import io.objectbox.relation.ToOne;

/* JADX INFO: loaded from: classes3.dex */
public final class TagEntity_ implements EntityInfo<TagEntity> {
    public static final Property<TagEntity>[] __ALL_PROPERTIES;
    public static final String __DB_NAME = "TagEntity";
    public static final int __ENTITY_ID = 26;
    public static final String __ENTITY_NAME = "TagEntity";
    public static final Property<TagEntity> __ID_PROPERTY;
    public static final TagEntity_ __INSTANCE;
    public static final Property<TagEntity> bookId;
    public static final Property<TagEntity> color;
    public static final RelationInfo<TagEntity, TagGroupEntity> group;
    public static final Property<TagEntity> groupId;
    public static final Property<TagEntity> id;
    public static final Property<TagEntity> isDelete;
    public static final Property<TagEntity> isMark;
    public static final Property<TagEntity> markOrder;
    public static final Property<TagEntity> name;
    public static final Property<TagEntity> order;
    public static final Class<TagEntity> __ENTITY_CLASS = TagEntity.class;
    public static final l8.a __CURSOR_FACTORY = new h0(6);
    static final v0 __ID_GETTER = new v0();

    static {
        TagEntity_ tagEntity_ = new TagEntity_();
        __INSTANCE = tagEntity_;
        Class cls = Long.TYPE;
        Property<TagEntity> property = new Property<>(tagEntity_, 0, 1, cls, "id", true, "id");
        id = property;
        Property<TagEntity> property2 = new Property<>(tagEntity_, 1, 2, String.class, "name");
        name = property2;
        Class cls2 = Boolean.TYPE;
        Property<TagEntity> property3 = new Property<>(tagEntity_, 2, 3, cls2, "isDelete");
        isDelete = property3;
        Property<TagEntity> property4 = new Property<>(tagEntity_, 3, 4, cls, "bookId");
        bookId = property4;
        Property<TagEntity> property5 = new Property<>(tagEntity_, 4, 5, cls, "order");
        order = property5;
        Property<TagEntity> property6 = new Property<>(tagEntity_, 5, 6, Integer.TYPE, "color");
        color = property6;
        Property<TagEntity> property7 = new Property<>(tagEntity_, 6, 8, cls2, "isMark");
        isMark = property7;
        Property<TagEntity> property8 = new Property<>(tagEntity_, 7, 9, cls, "markOrder");
        markOrder = property8;
        Property<TagEntity> property9 = new Property<>(tagEntity_, 8, 7, cls, "groupId", true);
        groupId = property9;
        __ALL_PROPERTIES = new Property[]{property, property2, property3, property4, property5, property6, property7, property8, property9};
        __ID_PROPERTY = property;
        group = new RelationInfo<>(tagEntity_, TagGroupEntity_.__INSTANCE, property9, new ToOneGetter<TagEntity, TagGroupEntity>() { // from class: com.ledger.jz.entity.TagEntity_.1
            /* JADX DEBUG: Method merged with bridge method: getToOne(Ljava/lang/Object;)Lio/objectbox/relation/ToOne; */
            public ToOne<TagGroupEntity> getToOne(TagEntity tagEntity) {
                return tagEntity.group;
            }
        });
    }
    public Property<TagEntity>[] getAllProperties() {
        return __ALL_PROPERTIES;
    }
    public io.objectbox.internal.CursorFactory<TagEntity> getCursorFactory() {
        return (tx, handle, boxStore) -> (io.objectbox.Cursor<TagEntity>) __CURSOR_FACTORY.i(tx, handle, boxStore);
    }
    public String getDbName() {
        return "TagEntity";
    }
    public Class<TagEntity> getEntityClass() {
        return __ENTITY_CLASS;
    }
    public int getEntityId() {
        return 26;
    }
    public String getEntityName() {
        return "TagEntity";
    }
    public io.objectbox.internal.IdGetter<TagEntity> getIdGetter() {
        return entity -> __ID_GETTER.a(entity);
    }
    public Property<TagEntity> getIdProperty() {
        return __ID_PROPERTY;
    }
}
