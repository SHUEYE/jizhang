package com.ledger.jz.entity;

import io.objectbox.EntityInfo;
import io.objectbox.Property;
import io.objectbox.internal.ToManyGetter;
import io.objectbox.relation.RelationInfo;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class AutoMemberMapEntity_ implements EntityInfo<AutoMemberMapEntity> {
    public static final Property<AutoMemberMapEntity>[] __ALL_PROPERTIES;
    public static final String __DB_NAME = "AutoMemberMapEntity";
    public static final int __ENTITY_ID = 38;
    public static final String __ENTITY_NAME = "AutoMemberMapEntity";
    public static final Property<AutoMemberMapEntity> __ID_PROPERTY;
    public static final AutoMemberMapEntity_ __INSTANCE;
    public static final Property<AutoMemberMapEntity> id;
    public static final RelationInfo<AutoMemberMapEntity, MemberEntity> members;
    public static final Property<AutoMemberMapEntity> text;
    public static final Class<AutoMemberMapEntity> __ENTITY_CLASS = AutoMemberMapEntity.class;
    public static final l8.a __CURSOR_FACTORY = new i1.a(19);
    static final j __ID_GETTER = new j();

    static {
        AutoMemberMapEntity_ autoMemberMapEntity_ = new AutoMemberMapEntity_();
        __INSTANCE = autoMemberMapEntity_;
        Property<AutoMemberMapEntity> property = new Property<>(autoMemberMapEntity_, 0, 1, Long.TYPE, "id", true, "id");
        id = property;
        Property<AutoMemberMapEntity> property2 = new Property<>(autoMemberMapEntity_, 1, 2, String.class, "text");
        text = property2;
        __ALL_PROPERTIES = new Property[]{property, property2};
        __ID_PROPERTY = property;
        members = new RelationInfo<>(autoMemberMapEntity_, MemberEntity_.__INSTANCE, new ToManyGetter<AutoMemberMapEntity, MemberEntity>() { // from class: com.ledger.jz.entity.AutoMemberMapEntity_.1
            /* JADX DEBUG: Method merged with bridge method: getToMany(Ljava/lang/Object;)Ljava/util/List; */
            public List<MemberEntity> getToMany(AutoMemberMapEntity autoMemberMapEntity) {
                return autoMemberMapEntity.members;
            }
        }, 14);
    }
    public Property<AutoMemberMapEntity>[] getAllProperties() {
        return __ALL_PROPERTIES;
    }
    public io.objectbox.internal.CursorFactory<AutoMemberMapEntity> getCursorFactory() {
        return (tx, handle, boxStore) -> (io.objectbox.Cursor<AutoMemberMapEntity>) __CURSOR_FACTORY.i(tx, handle, boxStore);
    }
    public String getDbName() {
        return "AutoMemberMapEntity";
    }
    public Class<AutoMemberMapEntity> getEntityClass() {
        return __ENTITY_CLASS;
    }
    public int getEntityId() {
        return 38;
    }
    public String getEntityName() {
        return "AutoMemberMapEntity";
    }
    public io.objectbox.internal.IdGetter<AutoMemberMapEntity> getIdGetter() {
        return entity -> __ID_GETTER.a(entity);
    }
    public Property<AutoMemberMapEntity> getIdProperty() {
        return __ID_PROPERTY;
    }
}
