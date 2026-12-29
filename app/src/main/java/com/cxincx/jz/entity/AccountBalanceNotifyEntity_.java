package com.cxincx.jz.entity;

import io.objectbox.EntityInfo;
import io.objectbox.Property;

/* JADX INFO: loaded from: classes3.dex */
public final class AccountBalanceNotifyEntity_ implements EntityInfo<AccountBalanceNotifyEntity> {
    public static final Property<AccountBalanceNotifyEntity>[] __ALL_PROPERTIES;
    public static final String __DB_NAME = "AccountBalanceNotifyEntity";
    public static final int __ENTITY_ID = 48;
    public static final String __ENTITY_NAME = "AccountBalanceNotifyEntity";
    public static final Property<AccountBalanceNotifyEntity> __ID_PROPERTY;
    public static final AccountBalanceNotifyEntity_ __INSTANCE;
    public static final Property<AccountBalanceNotifyEntity> amount;
    public static final Property<AccountBalanceNotifyEntity> id;
    public static final Property<AccountBalanceNotifyEntity> isGreater;
    public static final Class<AccountBalanceNotifyEntity> __ENTITY_CLASS = AccountBalanceNotifyEntity.class;
    public static final l8.a __CURSOR_FACTORY = new i1.a(15);
    static final b __ID_GETTER = new b();

    static {
        AccountBalanceNotifyEntity_ accountBalanceNotifyEntity_ = new AccountBalanceNotifyEntity_();
        __INSTANCE = accountBalanceNotifyEntity_;
        Property<AccountBalanceNotifyEntity> property = new Property<>(accountBalanceNotifyEntity_, 0, 1, Long.TYPE, "id", true, "id");
        id = property;
        Property<AccountBalanceNotifyEntity> property2 = new Property<>(accountBalanceNotifyEntity_, 1, 3, Double.TYPE, "amount");
        amount = property2;
        Property<AccountBalanceNotifyEntity> property3 = new Property<>(accountBalanceNotifyEntity_, 2, 4, Boolean.TYPE, "isGreater");
        isGreater = property3;
        __ALL_PROPERTIES = new Property[]{property, property2, property3};
        __ID_PROPERTY = property;
    }
    public Property<AccountBalanceNotifyEntity>[] getAllProperties() {
        return __ALL_PROPERTIES;
    }
    public io.objectbox.internal.CursorFactory<AccountBalanceNotifyEntity> getCursorFactory() {
        return (tx, handle, boxStore) -> (io.objectbox.Cursor<AccountBalanceNotifyEntity>) __CURSOR_FACTORY.i(tx, handle, boxStore);
    }
    public String getDbName() {
        return "AccountBalanceNotifyEntity";
    }
    public Class<AccountBalanceNotifyEntity> getEntityClass() {
        return __ENTITY_CLASS;
    }
    public int getEntityId() {
        return 48;
    }
    public String getEntityName() {
        return "AccountBalanceNotifyEntity";
    }
    public io.objectbox.internal.IdGetter<AccountBalanceNotifyEntity> getIdGetter() {
        return entity -> __ID_GETTER.a(entity);
    }
    public Property<AccountBalanceNotifyEntity> getIdProperty() {
        return __ID_PROPERTY;
    }
}
