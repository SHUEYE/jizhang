package com.cxincx.jz.entity;

import io.objectbox.EntityInfo;
import io.objectbox.Property;
import io.objectbox.internal.ToOneGetter;
import io.objectbox.relation.RelationInfo;
import io.objectbox.relation.ToOne;

/* JADX INFO: loaded from: classes3.dex */
public final class AutoAccountMapEntity_ implements EntityInfo<AutoAccountMapEntity> {
    public static final Property<AutoAccountMapEntity>[] __ALL_PROPERTIES;
    public static final String __DB_NAME = "AutoAccountMapEntity";
    public static final int __ENTITY_ID = 18;
    public static final String __ENTITY_NAME = "AutoAccountMapEntity";
    public static final Property<AutoAccountMapEntity> __ID_PROPERTY;
    public static final AutoAccountMapEntity_ __INSTANCE;
    public static final RelationInfo<AutoAccountMapEntity, AccountEntity> account;
    public static final Property<AutoAccountMapEntity> accountId;
    public static final Property<AutoAccountMapEntity> id;
    public static final Property<AutoAccountMapEntity> text;
    public static final Class<AutoAccountMapEntity> __ENTITY_CLASS = AutoAccountMapEntity.class;
    public static final l8.a __CURSOR_FACTORY = new c8.d(18);
    static final g __ID_GETTER = new g();

    static {
        AutoAccountMapEntity_ autoAccountMapEntity_ = new AutoAccountMapEntity_();
        __INSTANCE = autoAccountMapEntity_;
        Class cls = Long.TYPE;
        Property<AutoAccountMapEntity> property = new Property<>(autoAccountMapEntity_, 0, 1, cls, "id", true, "id");
        id = property;
        Property<AutoAccountMapEntity> property2 = new Property<>(autoAccountMapEntity_, 1, 2, String.class, "text");
        text = property2;
        Property<AutoAccountMapEntity> property3 = new Property<>(autoAccountMapEntity_, 2, 3, cls, "accountId", true);
        accountId = property3;
        __ALL_PROPERTIES = new Property[]{property, property2, property3};
        __ID_PROPERTY = property;
        account = new RelationInfo<>(autoAccountMapEntity_, AccountEntity_.__INSTANCE, property3, new ToOneGetter<AutoAccountMapEntity, AccountEntity>() { // from class: com.cxincx.jz.entity.AutoAccountMapEntity_.1
            /* JADX DEBUG: Method merged with bridge method: getToOne(Ljava/lang/Object;)Lio/objectbox/relation/ToOne; */
            public ToOne<AccountEntity> getToOne(AutoAccountMapEntity autoAccountMapEntity) {
                return autoAccountMapEntity.account;
            }
        });
    }
    public Property<AutoAccountMapEntity>[] getAllProperties() {
        return __ALL_PROPERTIES;
    }
    public io.objectbox.internal.CursorFactory<AutoAccountMapEntity> getCursorFactory() {
        return (tx, handle, boxStore) -> (io.objectbox.Cursor<AutoAccountMapEntity>) __CURSOR_FACTORY.i(tx, handle, boxStore);
    }
    public String getDbName() {
        return "AutoAccountMapEntity";
    }
    public Class<AutoAccountMapEntity> getEntityClass() {
        return __ENTITY_CLASS;
    }
    public int getEntityId() {
        return 18;
    }
    public String getEntityName() {
        return "AutoAccountMapEntity";
    }
    public io.objectbox.internal.IdGetter<AutoAccountMapEntity> getIdGetter() {
        return entity -> __ID_GETTER.a(entity);
    }
    public Property<AutoAccountMapEntity> getIdProperty() {
        return __ID_PROPERTY;
    }
}
