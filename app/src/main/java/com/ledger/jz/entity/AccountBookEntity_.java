package com.ledger.jz.entity;

import io.objectbox.EntityInfo;
import io.objectbox.Property;
import io.objectbox.internal.ToOneGetter;
import io.objectbox.relation.RelationInfo;
import io.objectbox.relation.ToOne;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class AccountBookEntity_ implements EntityInfo<AccountBookEntity> {
    public static final Property<AccountBookEntity>[] __ALL_PROPERTIES;
    public static final String __DB_NAME = "AccountBookEntity";
    public static final int __ENTITY_ID = 2;
    public static final String __ENTITY_NAME = "AccountBookEntity";
    public static final Property<AccountBookEntity> __ID_PROPERTY;
    public static final AccountBookEntity_ __INSTANCE;
    public static final Property<AccountBookEntity> chartBooks;
    public static final Property<AccountBookEntity> currency;
    public static final Property<AccountBookEntity> dataConfig;
    public static final RelationInfo<AccountBookEntity, ItemTypeEntity> defIncome;
    public static final Property<AccountBookEntity> defIncomeId;
    public static final RelationInfo<AccountBookEntity, ItemTypeEntity> defSpeeding;
    public static final Property<AccountBookEntity> defSpeedingId;
    public static final Property<AccountBookEntity> icon;
    public static final Property<AccountBookEntity> id;
    public static final Property<AccountBookEntity> isDelete;
    public static final Property<AccountBookEntity> isHide;
    public static final Property<AccountBookEntity> monthStart;
    public static final Property<AccountBookEntity> name;
    public static final Property<AccountBookEntity> order;
    public static final Property<AccountBookEntity> theme;
    public static final Property<AccountBookEntity> useCount;
    public static final Class<AccountBookEntity> __ENTITY_CLASS = AccountBookEntity.class;
    public static final l8.a __CURSOR_FACTORY = new c8.d(16);
    static final c __ID_GETTER = new c();

    static {
        AccountBookEntity_ accountBookEntity_ = new AccountBookEntity_();
        __INSTANCE = accountBookEntity_;
        Class cls = Long.TYPE;
        Property<AccountBookEntity> property = new Property<>(accountBookEntity_, 0, 1, cls, "id", true, "id");
        id = property;
        Property<AccountBookEntity> property2 = new Property<>(accountBookEntity_, 1, 2, String.class, "name");
        name = property2;
        Property<AccountBookEntity> property3 = new Property<>(accountBookEntity_, 2, 5, String.class, "icon");
        icon = property3;
        Property<AccountBookEntity> property4 = new Property<>(accountBookEntity_, 3, 3, cls, "useCount");
        useCount = property4;
        Class cls2 = Boolean.TYPE;
        Property<AccountBookEntity> property5 = new Property<>(accountBookEntity_, 4, 4, cls2, "isDelete");
        isDelete = property5;
        Class cls3 = Integer.TYPE;
        Property<AccountBookEntity> property6 = new Property<>(accountBookEntity_, 5, 6, cls3, "theme");
        theme = property6;
        Property<AccountBookEntity> property7 = new Property<>(accountBookEntity_, 6, 7, cls3, "currency");
        currency = property7;
        Property<AccountBookEntity> property8 = new Property<>(accountBookEntity_, 7, 8, cls3, "monthStart");
        monthStart = property8;
        Property<AccountBookEntity> property9 = new Property<>(accountBookEntity_, 8, 9, cls, "order");
        order = property9;
        Property<AccountBookEntity> property10 = new Property<>(accountBookEntity_, 9, 10, cls2, "isHide");
        isHide = property10;
        Property<AccountBookEntity> property11 = new Property<>(accountBookEntity_, 10, 14, String.class, "chartBooks", false, "chartBooks", IdListConvert.class, List.class);
        chartBooks = property11;
        Property<AccountBookEntity> property12 = new Property<>(accountBookEntity_, 11, 13, String.class, "dataConfig", false, "dataConfig", DataConfigConvert.class, ConfigEntity.DataConfig.class);
        dataConfig = property12;
        Property<AccountBookEntity> property13 = new Property<>(accountBookEntity_, 12, 11, cls, "defSpeedingId", true);
        defSpeedingId = property13;
        Property<AccountBookEntity> property14 = new Property<>(accountBookEntity_, 13, 12, cls, "defIncomeId", true);
        defIncomeId = property14;
        __ALL_PROPERTIES = new Property[]{property, property2, property3, property4, property5, property6, property7, property8, property9, property10, property11, property12, property13, property14};
        __ID_PROPERTY = property;
        ItemTypeEntity_ itemTypeEntity_ = ItemTypeEntity_.__INSTANCE;
        defSpeeding = new RelationInfo<>(accountBookEntity_, itemTypeEntity_, property13, new ToOneGetter<AccountBookEntity, ItemTypeEntity>() { // from class: com.ledger.jz.entity.AccountBookEntity_.1
            /* JADX DEBUG: Method merged with bridge method: getToOne(Ljava/lang/Object;)Lio/objectbox/relation/ToOne; */
            public ToOne<ItemTypeEntity> getToOne(AccountBookEntity accountBookEntity) {
                return accountBookEntity.defSpeeding;
            }
        });
        defIncome = new RelationInfo<>(accountBookEntity_, itemTypeEntity_, property14, new ToOneGetter<AccountBookEntity, ItemTypeEntity>() { // from class: com.ledger.jz.entity.AccountBookEntity_.2
            /* JADX DEBUG: Method merged with bridge method: getToOne(Ljava/lang/Object;)Lio/objectbox/relation/ToOne; */
            public ToOne<ItemTypeEntity> getToOne(AccountBookEntity accountBookEntity) {
                return accountBookEntity.defIncome;
            }
        });
    }
    public Property<AccountBookEntity>[] getAllProperties() {
        return __ALL_PROPERTIES;
    }
    public io.objectbox.internal.CursorFactory<AccountBookEntity> getCursorFactory() {
        return (tx, handle, boxStore) -> (io.objectbox.Cursor<AccountBookEntity>) __CURSOR_FACTORY.i(tx, handle, boxStore);
    }
    public String getDbName() {
        return "AccountBookEntity";
    }
    public Class<AccountBookEntity> getEntityClass() {
        return __ENTITY_CLASS;
    }
    public int getEntityId() {
        return 2;
    }
    public String getEntityName() {
        return "AccountBookEntity";
    }
    public io.objectbox.internal.IdGetter<AccountBookEntity> getIdGetter() {
        return entity -> __ID_GETTER.a(entity);
    }
    public Property<AccountBookEntity> getIdProperty() {
        return __ID_PROPERTY;
    }
}
