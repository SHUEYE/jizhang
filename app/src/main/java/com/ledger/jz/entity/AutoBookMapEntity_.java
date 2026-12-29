package com.ledger.jz.entity;

import io.objectbox.EntityInfo;
import io.objectbox.Property;
import io.objectbox.internal.ToOneGetter;
import io.objectbox.relation.RelationInfo;
import io.objectbox.relation.ToOne;

/* JADX INFO: loaded from: classes3.dex */
public final class AutoBookMapEntity_ implements EntityInfo<AutoBookMapEntity> {
    public static final Property<AutoBookMapEntity>[] __ALL_PROPERTIES;
    public static final String __DB_NAME = "AutoBookMapEntity";
    public static final int __ENTITY_ID = 35;
    public static final String __ENTITY_NAME = "AutoBookMapEntity";
    public static final Property<AutoBookMapEntity> __ID_PROPERTY;
    public static final AutoBookMapEntity_ __INSTANCE;
    public static final RelationInfo<AutoBookMapEntity, AccountBookEntity> book;
    public static final Property<AutoBookMapEntity> bookId;
    public static final Property<AutoBookMapEntity> id;
    public static final Property<AutoBookMapEntity> text;
    public static final Class<AutoBookMapEntity> __ENTITY_CLASS = AutoBookMapEntity.class;
    public static final l8.a __CURSOR_FACTORY = new i1.a(18);
    static final h __ID_GETTER = new h();

    static {
        AutoBookMapEntity_ autoBookMapEntity_ = new AutoBookMapEntity_();
        __INSTANCE = autoBookMapEntity_;
        Class cls = Long.TYPE;
        Property<AutoBookMapEntity> property = new Property<>(autoBookMapEntity_, 0, 1, cls, "id", true, "id");
        id = property;
        Property<AutoBookMapEntity> property2 = new Property<>(autoBookMapEntity_, 1, 2, String.class, "text");
        text = property2;
        Property<AutoBookMapEntity> property3 = new Property<>(autoBookMapEntity_, 2, 3, cls, "bookId", true);
        bookId = property3;
        __ALL_PROPERTIES = new Property[]{property, property2, property3};
        __ID_PROPERTY = property;
        book = new RelationInfo<>(autoBookMapEntity_, AccountBookEntity_.__INSTANCE, property3, new ToOneGetter<AutoBookMapEntity, AccountBookEntity>() { // from class: com.ledger.jz.entity.AutoBookMapEntity_.1
            /* JADX DEBUG: Method merged with bridge method: getToOne(Ljava/lang/Object;)Lio/objectbox/relation/ToOne; */
            public ToOne<AccountBookEntity> getToOne(AutoBookMapEntity autoBookMapEntity) {
                return autoBookMapEntity.book;
            }
        });
    }
    public Property<AutoBookMapEntity>[] getAllProperties() {
        return __ALL_PROPERTIES;
    }
    public io.objectbox.internal.CursorFactory<AutoBookMapEntity> getCursorFactory() {
        return (tx, handle, boxStore) -> (io.objectbox.Cursor<AutoBookMapEntity>) __CURSOR_FACTORY.i(tx, handle, boxStore);
    }
    public String getDbName() {
        return "AutoBookMapEntity";
    }
    public Class<AutoBookMapEntity> getEntityClass() {
        return __ENTITY_CLASS;
    }
    public int getEntityId() {
        return 35;
    }
    public String getEntityName() {
        return "AutoBookMapEntity";
    }
    public io.objectbox.internal.IdGetter<AutoBookMapEntity> getIdGetter() {
        return entity -> __ID_GETTER.a(entity);
    }
    public Property<AutoBookMapEntity> getIdProperty() {
        return __ID_PROPERTY;
    }
}
