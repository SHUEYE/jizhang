package com.ledger.jz.entity;

import io.objectbox.EntityInfo;
import io.objectbox.Property;
import java.util.Date;

/* JADX INFO: loaded from: classes3.dex */
public final class CreditManageFeeEntity_ implements EntityInfo<CreditManageFeeEntity> {
    public static final Property<CreditManageFeeEntity>[] __ALL_PROPERTIES;
    public static final String __DB_NAME = "CreditManageFeeEntity";
    public static final int __ENTITY_ID = 39;
    public static final String __ENTITY_NAME = "CreditManageFeeEntity";
    public static final Property<CreditManageFeeEntity> __ID_PROPERTY;
    public static final CreditManageFeeEntity_ __INSTANCE;
    public static final Property<CreditManageFeeEntity> accountId;
    public static final Property<CreditManageFeeEntity> id;
    public static final Property<CreditManageFeeEntity> startTime;
    public static final Property<CreditManageFeeEntity> type;
    public static final Property<CreditManageFeeEntity> value;
    public static final Class<CreditManageFeeEntity> __ENTITY_CLASS = CreditManageFeeEntity.class;
    public static final l8.a __CURSOR_FACTORY = new i1.a(25);
    static final w __ID_GETTER = new w();

    static {
        CreditManageFeeEntity_ creditManageFeeEntity_ = new CreditManageFeeEntity_();
        __INSTANCE = creditManageFeeEntity_;
        Class cls = Long.TYPE;
        Property<CreditManageFeeEntity> property = new Property<>(creditManageFeeEntity_, 0, 1, cls, "id", true, "id");
        id = property;
        Property<CreditManageFeeEntity> property2 = new Property<>(creditManageFeeEntity_, 1, 2, cls, "accountId");
        accountId = property2;
        Property<CreditManageFeeEntity> property3 = new Property<>(creditManageFeeEntity_, 2, 3, Integer.TYPE, "type");
        type = property3;
        Property<CreditManageFeeEntity> property4 = new Property<>(creditManageFeeEntity_, 3, 4, Date.class, "startTime");
        startTime = property4;
        Property<CreditManageFeeEntity> property5 = new Property<>(creditManageFeeEntity_, 4, 7, Double.TYPE, "value");
        value = property5;
        __ALL_PROPERTIES = new Property[]{property, property2, property3, property4, property5};
        __ID_PROPERTY = property;
    }
    public Property<CreditManageFeeEntity>[] getAllProperties() {
        return __ALL_PROPERTIES;
    }
    public io.objectbox.internal.CursorFactory<CreditManageFeeEntity> getCursorFactory() {
        return (tx, handle, boxStore) -> (io.objectbox.Cursor<CreditManageFeeEntity>) __CURSOR_FACTORY.i(tx, handle, boxStore);
    }
    public String getDbName() {
        return "CreditManageFeeEntity";
    }
    public Class<CreditManageFeeEntity> getEntityClass() {
        return __ENTITY_CLASS;
    }
    public int getEntityId() {
        return 39;
    }
    public String getEntityName() {
        return "CreditManageFeeEntity";
    }
    public io.objectbox.internal.IdGetter<CreditManageFeeEntity> getIdGetter() {
        return entity -> __ID_GETTER.a(entity);
    }
    public Property<CreditManageFeeEntity> getIdProperty() {
        return __ID_PROPERTY;
    }
}
