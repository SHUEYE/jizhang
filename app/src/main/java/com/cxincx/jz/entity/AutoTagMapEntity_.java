package com.cxincx.jz.entity;

import io.objectbox.EntityInfo;
import io.objectbox.Property;
import io.objectbox.internal.ToManyGetter;
import io.objectbox.relation.RelationInfo;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class AutoTagMapEntity_ implements EntityInfo<AutoTagMapEntity> {
    public static final Property<AutoTagMapEntity>[] __ALL_PROPERTIES;
    public static final String __DB_NAME = "AutoTagMapEntity";
    public static final int __ENTITY_ID = 34;
    public static final String __ENTITY_NAME = "AutoTagMapEntity";
    public static final Property<AutoTagMapEntity> __ID_PROPERTY;
    public static final AutoTagMapEntity_ __INSTANCE;
    public static final Property<AutoTagMapEntity> id;
    public static final RelationInfo<AutoTagMapEntity, TagEntity> tags;
    public static final Property<AutoTagMapEntity> text;
    public static final Class<AutoTagMapEntity> __ENTITY_CLASS = AutoTagMapEntity.class;
    public static final l8.a __CURSOR_FACTORY = new c8.d(21);
    static final m __ID_GETTER = new m();

    static {
        AutoTagMapEntity_ autoTagMapEntity_ = new AutoTagMapEntity_();
        __INSTANCE = autoTagMapEntity_;
        Property<AutoTagMapEntity> property = new Property<>(autoTagMapEntity_, 0, 1, Long.TYPE, "id", true, "id");
        id = property;
        Property<AutoTagMapEntity> property2 = new Property<>(autoTagMapEntity_, 1, 2, String.class, "text");
        text = property2;
        __ALL_PROPERTIES = new Property[]{property, property2};
        __ID_PROPERTY = property;
        tags = new RelationInfo<>(autoTagMapEntity_, TagEntity_.__INSTANCE, new ToManyGetter<AutoTagMapEntity, TagEntity>() { // from class: com.cxincx.jz.entity.AutoTagMapEntity_.1
            /* JADX DEBUG: Method merged with bridge method: getToMany(Ljava/lang/Object;)Ljava/util/List; */
            public List<TagEntity> getToMany(AutoTagMapEntity autoTagMapEntity) {
                return autoTagMapEntity.tags;
            }
        }, 13);
    }
    public Property<AutoTagMapEntity>[] getAllProperties() {
        return __ALL_PROPERTIES;
    }
    public io.objectbox.internal.CursorFactory<AutoTagMapEntity> getCursorFactory() {
        return (tx, handle, boxStore) -> (io.objectbox.Cursor<AutoTagMapEntity>) __CURSOR_FACTORY.i(tx, handle, boxStore);
    }
    public String getDbName() {
        return "AutoTagMapEntity";
    }
    public Class<AutoTagMapEntity> getEntityClass() {
        return __ENTITY_CLASS;
    }
    public int getEntityId() {
        return 34;
    }
    public String getEntityName() {
        return "AutoTagMapEntity";
    }
    public io.objectbox.internal.IdGetter<AutoTagMapEntity> getIdGetter() {
        return entity -> __ID_GETTER.a(entity);
    }
    public Property<AutoTagMapEntity> getIdProperty() {
        return __ID_PROPERTY;
    }
}
