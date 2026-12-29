package com.ledger.jz.entity;

import io.objectbox.EntityInfo;
import io.objectbox.Property;

/* JADX INFO: loaded from: classes3.dex */
public final class BudgetGroupEntity_ implements EntityInfo<BudgetGroupEntity> {
    public static final Property<BudgetGroupEntity>[] __ALL_PROPERTIES;
    public static final String __DB_NAME = "BudgetGroupEntity";
    public static final int __ENTITY_ID = 56;
    public static final String __ENTITY_NAME = "BudgetGroupEntity";
    public static final Property<BudgetGroupEntity> __ID_PROPERTY;
    public static final BudgetGroupEntity_ __INSTANCE;
    public static final Property<BudgetGroupEntity> bookId;
    public static final Property<BudgetGroupEntity> id;
    public static final Property<BudgetGroupEntity> isDelete;
    public static final Property<BudgetGroupEntity> name;
    public static final Property<BudgetGroupEntity> order;
    public static final Class<BudgetGroupEntity> __ENTITY_CLASS = BudgetGroupEntity.class;
    public static final l8.a __CURSOR_FACTORY = new i1.a(22);
    static final q __ID_GETTER = new q();

    static {
        BudgetGroupEntity_ budgetGroupEntity_ = new BudgetGroupEntity_();
        __INSTANCE = budgetGroupEntity_;
        Class cls = Long.TYPE;
        Property<BudgetGroupEntity> property = new Property<>(budgetGroupEntity_, 0, 1, cls, "id", true, "id");
        id = property;
        Property<BudgetGroupEntity> property2 = new Property<>(budgetGroupEntity_, 1, 2, String.class, "name");
        name = property2;
        Property<BudgetGroupEntity> property3 = new Property<>(budgetGroupEntity_, 2, 3, Boolean.TYPE, "isDelete");
        isDelete = property3;
        Property<BudgetGroupEntity> property4 = new Property<>(budgetGroupEntity_, 3, 4, cls, "bookId");
        bookId = property4;
        Property<BudgetGroupEntity> property5 = new Property<>(budgetGroupEntity_, 4, 5, cls, "order");
        order = property5;
        __ALL_PROPERTIES = new Property[]{property, property2, property3, property4, property5};
        __ID_PROPERTY = property;
    }
    public Property<BudgetGroupEntity>[] getAllProperties() {
        return __ALL_PROPERTIES;
    }
    public io.objectbox.internal.CursorFactory<BudgetGroupEntity> getCursorFactory() {
        return (tx, handle, boxStore) -> (io.objectbox.Cursor<BudgetGroupEntity>) __CURSOR_FACTORY.i(tx, handle, boxStore);
    }
    public String getDbName() {
        return "BudgetGroupEntity";
    }
    public Class<BudgetGroupEntity> getEntityClass() {
        return __ENTITY_CLASS;
    }
    public int getEntityId() {
        return 56;
    }
    public String getEntityName() {
        return "BudgetGroupEntity";
    }
    public io.objectbox.internal.IdGetter<BudgetGroupEntity> getIdGetter() {
        return entity -> __ID_GETTER.a(entity);
    }
    public Property<BudgetGroupEntity> getIdProperty() {
        return __ID_PROPERTY;
    }
}
