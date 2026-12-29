package com.ledger.jz.entity;

import io.objectbox.EntityInfo;
import io.objectbox.Property;

/* JADX INFO: loaded from: classes3.dex */
public final class AccountBalanceEditEntity_ implements EntityInfo<AccountBalanceEditEntity> {
    public static final Property<AccountBalanceEditEntity>[] __ALL_PROPERTIES;
    public static final String __DB_NAME = "AccountBalanceEditEntity";
    public static final int __ENTITY_ID = 44;
    public static final String __ENTITY_NAME = "AccountBalanceEditEntity";
    public static final Property<AccountBalanceEditEntity> __ID_PROPERTY;
    public static final AccountBalanceEditEntity_ __INSTANCE;
    public static final Property<AccountBalanceEditEntity> id;
    public static final Property<AccountBalanceEditEntity> isCheck;
    public static final Class<AccountBalanceEditEntity> __ENTITY_CLASS = AccountBalanceEditEntity.class;
    public static final l8.a __CURSOR_FACTORY = new c8.d(15);
    static final a __ID_GETTER = new a();

    static {
        AccountBalanceEditEntity_ accountBalanceEditEntity_ = new AccountBalanceEditEntity_();
        __INSTANCE = accountBalanceEditEntity_;
        Property<AccountBalanceEditEntity> property = new Property<>(accountBalanceEditEntity_, 0, 1, Long.TYPE, "id", true, "id");
        id = property;
        Property<AccountBalanceEditEntity> property2 = new Property<>(accountBalanceEditEntity_, 1, 2, Boolean.TYPE, "isCheck");
        isCheck = property2;
        __ALL_PROPERTIES = new Property[]{property, property2};
        __ID_PROPERTY = property;
    }
    public Property<AccountBalanceEditEntity>[] getAllProperties() {
        return __ALL_PROPERTIES;
    }
    public io.objectbox.internal.CursorFactory<AccountBalanceEditEntity> getCursorFactory() {
        return (tx, handle, boxStore) -> (io.objectbox.Cursor<AccountBalanceEditEntity>) __CURSOR_FACTORY.i(tx, handle, boxStore);
    }
    public String getDbName() {
        return "AccountBalanceEditEntity";
    }
    public Class<AccountBalanceEditEntity> getEntityClass() {
        return __ENTITY_CLASS;
    }
    public int getEntityId() {
        return 44;
    }
    public String getEntityName() {
        return "AccountBalanceEditEntity";
    }
    public io.objectbox.internal.IdGetter<AccountBalanceEditEntity> getIdGetter() {
        return entity -> __ID_GETTER.a(entity);
    }
    public Property<AccountBalanceEditEntity> getIdProperty() {
        return __ID_PROPERTY;
    }
}
