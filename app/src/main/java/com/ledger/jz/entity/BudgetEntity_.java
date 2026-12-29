package com.ledger.jz.entity;

import io.objectbox.EntityInfo;
import io.objectbox.Property;
import io.objectbox.internal.ToOneGetter;
import io.objectbox.relation.RelationInfo;
import io.objectbox.relation.ToOne;

/* JADX INFO: loaded from: classes3.dex */
public final class BudgetEntity_ implements EntityInfo<BudgetEntity> {
    public static final Property<BudgetEntity>[] __ALL_PROPERTIES;
    public static final String __DB_NAME = "BudgetEntity";
    public static final int __ENTITY_ID = 4;
    public static final String __ENTITY_NAME = "BudgetEntity";
    public static final Property<BudgetEntity> __ID_PROPERTY;
    public static final BudgetEntity_ __INSTANCE;
    public static final Property<BudgetEntity> bookId;
    public static final RelationInfo<BudgetEntity, ItemTypeEntity> classItemType;
    public static final Property<BudgetEntity> classItemTypeId;
    public static final RelationInfo<BudgetEntity, TypeEntity> classType;
    public static final Property<BudgetEntity> classTypeId;
    public static final Property<BudgetEntity> date;
    public static final Property<BudgetEntity> id;
    public static final Property<BudgetEntity> limit;
    public static final Property<BudgetEntity> order;
    public static final Property<BudgetEntity> type;
    public static final Class<BudgetEntity> __ENTITY_CLASS = BudgetEntity.class;
    public static final l8.a __CURSOR_FACTORY = new c8.d(22);
    static final p __ID_GETTER = new p();

    static {
        BudgetEntity_ budgetEntity_ = new BudgetEntity_();
        __INSTANCE = budgetEntity_;
        Class cls = Long.TYPE;
        Property<BudgetEntity> property = new Property<>(budgetEntity_, 0, 1, cls, "id", true, "id");
        id = property;
        Property<BudgetEntity> property2 = new Property<>(budgetEntity_, 1, 2, String.class, "date");
        date = property2;
        Property<BudgetEntity> property3 = new Property<>(budgetEntity_, 2, 3, Double.TYPE, "limit");
        limit = property3;
        Property<BudgetEntity> property4 = new Property<>(budgetEntity_, 3, 5, Integer.TYPE, "type");
        type = property4;
        Property<BudgetEntity> property5 = new Property<>(budgetEntity_, 4, 8, cls, "order");
        order = property5;
        Property<BudgetEntity> property6 = new Property<>(budgetEntity_, 5, 9, cls, "bookId");
        bookId = property6;
        Property<BudgetEntity> property7 = new Property<>(budgetEntity_, 6, 6, cls, "classTypeId", true);
        classTypeId = property7;
        Property<BudgetEntity> property8 = new Property<>(budgetEntity_, 7, 7, cls, "classItemTypeId", true);
        classItemTypeId = property8;
        __ALL_PROPERTIES = new Property[]{property, property2, property3, property4, property5, property6, property7, property8};
        __ID_PROPERTY = property;
        classType = new RelationInfo<>(budgetEntity_, TypeEntity_.__INSTANCE, property7, new ToOneGetter<BudgetEntity, TypeEntity>() { // from class: com.ledger.jz.entity.BudgetEntity_.1
            /* JADX DEBUG: Method merged with bridge method: getToOne(Ljava/lang/Object;)Lio/objectbox/relation/ToOne; */
            public ToOne<TypeEntity> getToOne(BudgetEntity budgetEntity) {
                return budgetEntity.classType;
            }
        });
        classItemType = new RelationInfo<>(budgetEntity_, ItemTypeEntity_.__INSTANCE, property8, new ToOneGetter<BudgetEntity, ItemTypeEntity>() { // from class: com.ledger.jz.entity.BudgetEntity_.2
            /* JADX DEBUG: Method merged with bridge method: getToOne(Ljava/lang/Object;)Lio/objectbox/relation/ToOne; */
            public ToOne<ItemTypeEntity> getToOne(BudgetEntity budgetEntity) {
                return budgetEntity.classItemType;
            }
        });
    }
    public Property<BudgetEntity>[] getAllProperties() {
        return __ALL_PROPERTIES;
    }
    public io.objectbox.internal.CursorFactory<BudgetEntity> getCursorFactory() {
        return (tx, handle, boxStore) -> (io.objectbox.Cursor<BudgetEntity>) __CURSOR_FACTORY.i(tx, handle, boxStore);
    }
    public String getDbName() {
        return "BudgetEntity";
    }
    public Class<BudgetEntity> getEntityClass() {
        return __ENTITY_CLASS;
    }
    public int getEntityId() {
        return 4;
    }
    public String getEntityName() {
        return "BudgetEntity";
    }
    public io.objectbox.internal.IdGetter<BudgetEntity> getIdGetter() {
        return entity -> __ID_GETTER.a(entity);
    }
    public Property<BudgetEntity> getIdProperty() {
        return __ID_PROPERTY;
    }
}
