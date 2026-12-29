package com.cxincx.jz.entity;

import io.objectbox.EntityInfo;
import io.objectbox.Property;
import io.objectbox.internal.ToManyGetter;
import io.objectbox.internal.ToOneGetter;
import io.objectbox.relation.RelationInfo;
import io.objectbox.relation.ToOne;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class DetailLinkEntity_ implements EntityInfo<DetailLinkEntity> {
    public static final Property<DetailLinkEntity>[] __ALL_PROPERTIES;
    public static final String __DB_NAME = "DetailLinkEntity";
    public static final int __ENTITY_ID = 53;
    public static final String __ENTITY_NAME = "DetailLinkEntity";
    public static final Property<DetailLinkEntity> __ID_PROPERTY;
    public static final DetailLinkEntity_ __INSTANCE;
    public static final Property<DetailLinkEntity> id;
    public static final RelationInfo<DetailLinkEntity, DetailEntity> list;
    public static final Property<DetailLinkEntity> name;
    public static final Class<DetailLinkEntity> __ENTITY_CLASS = DetailLinkEntity.class;
    public static final l8.a __CURSOR_FACTORY = new c8.d(28);
    static final d0 __ID_GETTER = new d0();

    static {
        DetailLinkEntity_ detailLinkEntity_ = new DetailLinkEntity_();
        __INSTANCE = detailLinkEntity_;
        Property<DetailLinkEntity> property = new Property<>(detailLinkEntity_, 0, 1, Long.TYPE, "id", true, "id");
        id = property;
        Property<DetailLinkEntity> property2 = new Property<>(detailLinkEntity_, 1, 2, String.class, "name");
        name = property2;
        __ALL_PROPERTIES = new Property[]{property, property2};
        __ID_PROPERTY = property;
        list = new RelationInfo<>(detailLinkEntity_, DetailEntity_.__INSTANCE, new ToManyGetter<DetailLinkEntity, DetailEntity>() { // from class: com.cxincx.jz.entity.DetailLinkEntity_.1
            /* JADX DEBUG: Method merged with bridge method: getToMany(Ljava/lang/Object;)Ljava/util/List; */
            public List<DetailEntity> getToMany(DetailLinkEntity detailLinkEntity) {
                return detailLinkEntity.list;
            }
        }, DetailEntity_.linkId, new ToOneGetter<DetailEntity, DetailLinkEntity>() { // from class: com.cxincx.jz.entity.DetailLinkEntity_.2
            /* JADX DEBUG: Method merged with bridge method: getToOne(Ljava/lang/Object;)Lio/objectbox/relation/ToOne; */
            public ToOne<DetailLinkEntity> getToOne(DetailEntity detailEntity) {
                return detailEntity.link;
            }
        });
    }
    public Property<DetailLinkEntity>[] getAllProperties() {
        return __ALL_PROPERTIES;
    }
    public io.objectbox.internal.CursorFactory<DetailLinkEntity> getCursorFactory() {
        return (tx, handle, boxStore) -> (io.objectbox.Cursor<DetailLinkEntity>) __CURSOR_FACTORY.i(tx, handle, boxStore);
    }
    public String getDbName() {
        return "DetailLinkEntity";
    }
    public Class<DetailLinkEntity> getEntityClass() {
        return __ENTITY_CLASS;
    }
    public int getEntityId() {
        return 53;
    }
    public String getEntityName() {
        return "DetailLinkEntity";
    }
    public io.objectbox.internal.IdGetter<DetailLinkEntity> getIdGetter() {
        return entity -> __ID_GETTER.a(entity);
    }
    public Property<DetailLinkEntity> getIdProperty() {
        return __ID_PROPERTY;
    }
}
