package com.cxincx.jz.entity;

import io.objectbox.EntityInfo;
import io.objectbox.Property;
import io.objectbox.internal.ToOneGetter;
import io.objectbox.relation.RelationInfo;
import io.objectbox.relation.ToOne;
import java.util.Date;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class BudgetItemEntity_ implements EntityInfo<BudgetItemEntity> {
    public static final Property<BudgetItemEntity>[] __ALL_PROPERTIES;
    public static final String __DB_NAME = "BudgetItemEntity";
    public static final int __ENTITY_ID = 28;
    public static final String __ENTITY_NAME = "BudgetItemEntity";
    public static final Property<BudgetItemEntity> __ID_PROPERTY;
    public static final BudgetItemEntity_ __INSTANCE;
    public static final Property<BudgetItemEntity> accounts;
    public static final Property<BudgetItemEntity> amount;
    public static final Property<BudgetItemEntity> bookId;
    public static final Property<BudgetItemEntity> carryOverAmount;
    public static final Property<BudgetItemEntity> detailType;
    public static final Property<BudgetItemEntity> endDate;
    public static final RelationInfo<BudgetItemEntity, BudgetGroupEntity> group;
    public static final Property<BudgetItemEntity> groupId;
    public static final Property<BudgetItemEntity> icon;
    public static final Property<BudgetItemEntity> id;
    public static final Property<BudgetItemEntity> isCarryOver;
    public static final Property<BudgetItemEntity> isDefault;
    public static final Property<BudgetItemEntity> isHide;
    public static final Property<BudgetItemEntity> isRepeat;
    public static final Property<BudgetItemEntity> itemTypes;
    public static final Property<BudgetItemEntity> members;
    public static final Property<BudgetItemEntity> name;
    public static final Property<BudgetItemEntity> nextCarryOverTime;
    public static final Property<BudgetItemEntity> order;
    public static final Property<BudgetItemEntity> shops;
    public static final Property<BudgetItemEntity> showHome;
    public static final Property<BudgetItemEntity> startDate;
    public static final Property<BudgetItemEntity> tags;
    public static final Property<BudgetItemEntity> transferAmount;
    public static final Property<BudgetItemEntity> transferValidTime;
    public static final Property<BudgetItemEntity> type;
    public static final Class<BudgetItemEntity> __ENTITY_CLASS = BudgetItemEntity.class;
    public static final l8.a __CURSOR_FACTORY = new c8.d(23);
    static final r __ID_GETTER = new r();

    static {
        BudgetItemEntity_ budgetItemEntity_ = new BudgetItemEntity_();
        __INSTANCE = budgetItemEntity_;
        Class cls = Long.TYPE;
        Property<BudgetItemEntity> property = new Property<>(budgetItemEntity_, 0, 1, cls, "id", true, "id");
        id = property;
        Property<BudgetItemEntity> property2 = new Property<>(budgetItemEntity_, 1, 2, String.class, "name");
        name = property2;
        Property<BudgetItemEntity> property3 = new Property<>(budgetItemEntity_, 2, 3, String.class, "icon");
        icon = property3;
        Class cls2 = Double.TYPE;
        Property<BudgetItemEntity> property4 = new Property<>(budgetItemEntity_, 3, 4, cls2, "amount");
        amount = property4;
        Property<BudgetItemEntity> property5 = new Property<>(budgetItemEntity_, 4, 13, String.class, "itemTypes", false, "itemTypes", IdListConvert.class, List.class);
        itemTypes = property5;
        Property<BudgetItemEntity> property6 = new Property<>(budgetItemEntity_, 5, 19, String.class, "accounts", false, "accounts", IdListConvert.class, List.class);
        accounts = property6;
        Property<BudgetItemEntity> property7 = new Property<>(budgetItemEntity_, 6, 20, String.class, "members", false, "members", IdListConvert.class, List.class);
        members = property7;
        Property<BudgetItemEntity> property8 = new Property<>(budgetItemEntity_, 7, 21, String.class, "shops", false, "shops", IdListConvert.class, List.class);
        shops = property8;
        Property<BudgetItemEntity> property9 = new Property<>(budgetItemEntity_, 8, 25, String.class, "tags", false, "tags", IdListConvert.class, List.class);
        tags = property9;
        Property<BudgetItemEntity> property10 = new Property<>(budgetItemEntity_, 9, 5, Date.class, "startDate");
        startDate = property10;
        Property<BudgetItemEntity> property11 = new Property<>(budgetItemEntity_, 10, 6, Date.class, "endDate");
        endDate = property11;
        Class cls3 = Boolean.TYPE;
        Property<BudgetItemEntity> property12 = new Property<>(budgetItemEntity_, 11, 7, cls3, "isRepeat");
        isRepeat = property12;
        Class cls4 = Integer.TYPE;
        Property<BudgetItemEntity> property13 = new Property<>(budgetItemEntity_, 12, 26, cls4, "type");
        type = property13;
        Property<BudgetItemEntity> property14 = new Property<>(budgetItemEntity_, 13, 10, cls3, "isCarryOver");
        isCarryOver = property14;
        Property<BudgetItemEntity> property15 = new Property<>(budgetItemEntity_, 14, 15, cls, "nextCarryOverTime");
        nextCarryOverTime = property15;
        Property<BudgetItemEntity> property16 = new Property<>(budgetItemEntity_, 15, 16, cls2, "carryOverAmount");
        carryOverAmount = property16;
        Property<BudgetItemEntity> property17 = new Property<>(budgetItemEntity_, 16, 11, cls, "order");
        order = property17;
        Property<BudgetItemEntity> property18 = new Property<>(budgetItemEntity_, 17, 12, cls, "bookId");
        bookId = property18;
        Property<BudgetItemEntity> property19 = new Property<>(budgetItemEntity_, 18, 17, cls4, "detailType");
        detailType = property19;
        Property<BudgetItemEntity> property20 = new Property<>(budgetItemEntity_, 19, 18, cls3, "showHome");
        showHome = property20;
        Property<BudgetItemEntity> property21 = new Property<>(budgetItemEntity_, 20, 22, cls3, "isDefault");
        isDefault = property21;
        Property<BudgetItemEntity> property22 = new Property<>(budgetItemEntity_, 21, 23, cls2, "transferAmount");
        transferAmount = property22;
        Property<BudgetItemEntity> property23 = new Property<>(budgetItemEntity_, 22, 24, cls, "transferValidTime");
        transferValidTime = property23;
        Property<BudgetItemEntity> property24 = new Property<>(budgetItemEntity_, 23, 28, cls3, "isHide");
        isHide = property24;
        Property<BudgetItemEntity> property25 = new Property<>(budgetItemEntity_, 24, 27, cls, "groupId", true);
        groupId = property25;
        __ALL_PROPERTIES = new Property[]{property, property2, property3, property4, property5, property6, property7, property8, property9, property10, property11, property12, property13, property14, property15, property16, property17, property18, property19, property20, property21, property22, property23, property24, property25};
        __ID_PROPERTY = property;
        group = new RelationInfo<>(budgetItemEntity_, BudgetGroupEntity_.__INSTANCE, property25, new ToOneGetter<BudgetItemEntity, BudgetGroupEntity>() { // from class: com.cxincx.jz.entity.BudgetItemEntity_.1
            /* JADX DEBUG: Method merged with bridge method: getToOne(Ljava/lang/Object;)Lio/objectbox/relation/ToOne; */
            public ToOne<BudgetGroupEntity> getToOne(BudgetItemEntity budgetItemEntity) {
                return budgetItemEntity.group;
            }
        });
    }
    public Property<BudgetItemEntity>[] getAllProperties() {
        return __ALL_PROPERTIES;
    }
    public io.objectbox.internal.CursorFactory<BudgetItemEntity> getCursorFactory() {
        return (tx, handle, boxStore) -> (io.objectbox.Cursor<BudgetItemEntity>) __CURSOR_FACTORY.i(tx, handle, boxStore);
    }
    public String getDbName() {
        return "BudgetItemEntity";
    }
    public Class<BudgetItemEntity> getEntityClass() {
        return __ENTITY_CLASS;
    }
    public int getEntityId() {
        return 28;
    }
    public String getEntityName() {
        return "BudgetItemEntity";
    }
    public io.objectbox.internal.IdGetter<BudgetItemEntity> getIdGetter() {
        return entity -> __ID_GETTER.a(entity);
    }
    public Property<BudgetItemEntity> getIdProperty() {
        return __ID_PROPERTY;
    }
}
