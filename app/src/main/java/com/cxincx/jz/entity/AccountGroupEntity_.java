package com.cxincx.jz.entity;

import io.objectbox.EntityInfo;
import io.objectbox.Property;

/* JADX INFO: loaded from: classes3.dex */
public final class AccountGroupEntity_ implements EntityInfo<AccountGroupEntity> {
    public static final Property<AccountGroupEntity>[] __ALL_PROPERTIES;
    public static final String __DB_NAME = "AccountGroupEntity";
    public static final int __ENTITY_ID = 20;
    public static final String __ENTITY_NAME = "AccountGroupEntity";
    public static final Property<AccountGroupEntity> __ID_PROPERTY;
    public static final AccountGroupEntity_ __INSTANCE;
    public static final Property<AccountGroupEntity> close;
    public static final Property<AccountGroupEntity> id;
    public static final Property<AccountGroupEntity> name;
    public static final Property<AccountGroupEntity> order;
    public static final Property<AccountGroupEntity> remark;
    public static final Class<AccountGroupEntity> __ENTITY_CLASS = AccountGroupEntity.class;
    public static final l8.a __CURSOR_FACTORY = new c8.d(17);
    static final e __ID_GETTER = new e();

    static {
        AccountGroupEntity_ accountGroupEntity_ = new AccountGroupEntity_();
        __INSTANCE = accountGroupEntity_;
        Property<AccountGroupEntity> property = new Property<>(accountGroupEntity_, 0, 1, Long.TYPE, "id", true, "id");
        id = property;
        Property<AccountGroupEntity> property2 = new Property<>(accountGroupEntity_, 1, 2, Integer.TYPE, "order");
        order = property2;
        Property<AccountGroupEntity> property3 = new Property<>(accountGroupEntity_, 2, 3, Boolean.TYPE, "close");
        close = property3;
        Property<AccountGroupEntity> property4 = new Property<>(accountGroupEntity_, 3, 4, String.class, "name");
        name = property4;
        Property<AccountGroupEntity> property5 = new Property<>(accountGroupEntity_, 4, 5, String.class, "remark");
        remark = property5;
        __ALL_PROPERTIES = new Property[]{property, property2, property3, property4, property5};
        __ID_PROPERTY = property;
    }
    public Property<AccountGroupEntity>[] getAllProperties() {
        return __ALL_PROPERTIES;
    }
    public io.objectbox.internal.CursorFactory<AccountGroupEntity> getCursorFactory() {
        return (tx, handle, boxStore) -> (io.objectbox.Cursor<AccountGroupEntity>) __CURSOR_FACTORY.i(tx, handle, boxStore);
    }
    public String getDbName() {
        return "AccountGroupEntity";
    }
    public Class<AccountGroupEntity> getEntityClass() {
        return __ENTITY_CLASS;
    }
    public int getEntityId() {
        return 20;
    }
    public String getEntityName() {
        return "AccountGroupEntity";
    }
    public io.objectbox.internal.IdGetter<AccountGroupEntity> getIdGetter() {
        return entity -> __ID_GETTER.a(entity);
    }
    public Property<AccountGroupEntity> getIdProperty() {
        return __ID_PROPERTY;
    }
}
