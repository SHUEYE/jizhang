package com.cxincx.jz.entity;

import io.objectbox.EntityInfo;
import io.objectbox.Property;
import io.objectbox.internal.ToOneGetter;
import io.objectbox.relation.RelationInfo;
import io.objectbox.relation.ToOne;

/* JADX INFO: loaded from: classes3.dex */
public final class ConfigEntity_ implements EntityInfo<ConfigEntity> {
    public static final Property<ConfigEntity>[] __ALL_PROPERTIES;
    public static final String __DB_NAME = "ConfigEntity";
    public static final int __ENTITY_ID = 17;
    public static final String __ENTITY_NAME = "ConfigEntity";
    public static final Property<ConfigEntity> __ID_PROPERTY;
    public static final ConfigEntity_ __INSTANCE;
    public static final Property<ConfigEntity> accountSort;
    public static final Property<ConfigEntity> accountStyle;
    public static final Property<ConfigEntity> bc;
    public static final Property<ConfigEntity> bdc;
    public static final Property<ConfigEntity> bxNotInclude;
    public static final Property<ConfigEntity> bxNotShow;
    public static final Property<ConfigEntity> cc;
    public static final Property<ConfigEntity> cdc;
    public static final Property<ConfigEntity> chartOrder;
    public static final Property<ConfigEntity> currency;
    public static final RelationInfo<ConfigEntity, AccountEntity> defaultAccount;
    public static final Property<ConfigEntity> defaultAccountId;
    public static final RelationInfo<ConfigEntity, AccountBookEntity> defaultBook;
    public static final Property<ConfigEntity> defaultBookId;
    public static final Property<ConfigEntity> detailAction;
    public static final Property<ConfigEntity> detailRestart;
    public static final Property<ConfigEntity> firstStart;
    public static final Property<ConfigEntity> headUrl;
    public static final Property<ConfigEntity> hideBudget;
    public static final Property<ConfigEntity> hideBudgetItem;
    public static final Property<ConfigEntity> hideQuickEntry;
    public static final Property<ConfigEntity> homeOrder;
    public static final Property<ConfigEntity> homeRefresh;
    public static final Property<ConfigEntity> ic;
    public static final Property<ConfigEntity> id;
    public static final Property<ConfigEntity> imc;
    public static final Property<ConfigEntity> irc;
    public static final Property<ConfigEntity> monthStart;
    public static final Property<ConfigEntity> notAutoBackupManage;
    public static final Property<ConfigEntity> pc;
    public static final Property<ConfigEntity> rc;
    public static final Property<ConfigEntity> showPraise;
    public static final Property<ConfigEntity> smsFilter;
    public static final Property<ConfigEntity> sxc;
    public static final Property<ConfigEntity> usc;
    public static final Property<ConfigEntity> voiceMapData;
    public static final Property<ConfigEntity> weekStart;
    public static final Class<ConfigEntity> __ENTITY_CLASS = ConfigEntity.class;
    public static final l8.a __CURSOR_FACTORY = new c8.d(25);
    static final v __ID_GETTER = new v();

    static {
        ConfigEntity_ configEntity_ = new ConfigEntity_();
        __INSTANCE = configEntity_;
        Class cls = Long.TYPE;
        Property<ConfigEntity> property = new Property<>(configEntity_, 0, 1, cls, "id", true, "id");
        id = property;
        Property<ConfigEntity> property2 = new Property<>(configEntity_, 1, 3, cls, "firstStart");
        firstStart = property2;
        Property<ConfigEntity> property3 = new Property<>(configEntity_, 2, 4, String.class, "voiceMapData");
        voiceMapData = property3;
        Class cls2 = Integer.TYPE;
        Property<ConfigEntity> property4 = new Property<>(configEntity_, 3, 5, cls2, "monthStart");
        monthStart = property4;
        Property<ConfigEntity> property5 = new Property<>(configEntity_, 4, 20, cls2, "weekStart");
        weekStart = property5;
        Property<ConfigEntity> property6 = new Property<>(configEntity_, 5, 8, cls2, "accountSort");
        accountSort = property6;
        Property<ConfigEntity> property7 = new Property<>(configEntity_, 6, 18, cls2, "currency");
        currency = property7;
        Property<ConfigEntity> property8 = new Property<>(configEntity_, 7, 9, cls2, "ic");
        ic = property8;
        Property<ConfigEntity> property9 = new Property<>(configEntity_, 8, 10, String.class, "headUrl");
        headUrl = property9;
        Property<ConfigEntity> property10 = new Property<>(configEntity_, 9, 11, cls2, "rc");
        rc = property10;
        Property<ConfigEntity> property11 = new Property<>(configEntity_, 10, 12, cls2, "pc");
        pc = property11;
        Property<ConfigEntity> property12 = new Property<>(configEntity_, 11, 22, cls2, "bc");
        bc = property12;
        Property<ConfigEntity> property13 = new Property<>(configEntity_, 12, 13, cls2, "cc");
        cc = property13;
        Property<ConfigEntity> property14 = new Property<>(configEntity_, 13, 21, cls2, "irc");
        irc = property14;
        Property<ConfigEntity> property15 = new Property<>(configEntity_, 14, 23, cls2, "imc");
        imc = property15;
        Property<ConfigEntity> property16 = new Property<>(configEntity_, 15, 32, cls2, "bdc");
        bdc = property16;
        Property<ConfigEntity> property17 = new Property<>(configEntity_, 16, 35, cls2, "sxc");
        sxc = property17;
        Property<ConfigEntity> property18 = new Property<>(configEntity_, 17, 37, cls2, "usc");
        usc = property18;
        Property<ConfigEntity> property19 = new Property<>(configEntity_, 18, 38, cls2, "cdc");
        cdc = property19;
        Class cls3 = Boolean.TYPE;
        Property<ConfigEntity> property20 = new Property<>(configEntity_, 19, 14, cls3, "hideBudget");
        hideBudget = property20;
        Property<ConfigEntity> property21 = new Property<>(configEntity_, 20, 17, cls3, "hideBudgetItem");
        hideBudgetItem = property21;
        Property<ConfigEntity> property22 = new Property<>(configEntity_, 21, 16, cls3, "hideQuickEntry");
        hideQuickEntry = property22;
        Property<ConfigEntity> property23 = new Property<>(configEntity_, 22, 19, String.class, "smsFilter");
        smsFilter = property23;
        Property<ConfigEntity> property24 = new Property<>(configEntity_, 23, 25, cls3, "bxNotInclude");
        bxNotInclude = property24;
        Property<ConfigEntity> property25 = new Property<>(configEntity_, 24, 27, cls3, "bxNotShow");
        bxNotShow = property25;
        Property<ConfigEntity> property26 = new Property<>(configEntity_, 25, 26, cls3, "showPraise");
        showPraise = property26;
        Property<ConfigEntity> property27 = new Property<>(configEntity_, 26, 31, cls2, "accountStyle");
        accountStyle = property27;
        Property<ConfigEntity> property28 = new Property<>(configEntity_, 27, 33, cls3, "notAutoBackupManage");
        notAutoBackupManage = property28;
        Property<ConfigEntity> property29 = new Property<>(configEntity_, 28, 34, Integer.class, "homeRefresh");
        homeRefresh = property29;
        Property<ConfigEntity> property30 = new Property<>(configEntity_, 29, 28, String.class, "detailRestart", false, "detailRestart", DetailRestartClearConfigConvert.class, DetailRestartClearConfig.class);
        detailRestart = property30;
        Property<ConfigEntity> property31 = new Property<>(configEntity_, 30, 29, String.class, "homeOrder", false, "homeOrder", HomeOrderConvert.class, HomeOrderConfig.class);
        homeOrder = property31;
        Property<ConfigEntity> property32 = new Property<>(configEntity_, 31, 30, String.class, "chartOrder", false, "chartOrder", HomeOrderConvert.class, HomeOrderConfig.class);
        chartOrder = property32;
        Property<ConfigEntity> property33 = new Property<>(configEntity_, 32, 36, String.class, "detailAction", false, "detailAction", DetailActionConvert.class, DetailActionConfig.class);
        detailAction = property33;
        Property<ConfigEntity> property34 = new Property<>(configEntity_, 33, 6, cls, "defaultBookId", true);
        defaultBookId = property34;
        Property<ConfigEntity> property35 = new Property<>(configEntity_, 34, 7, cls, "defaultAccountId", true);
        defaultAccountId = property35;
        __ALL_PROPERTIES = new Property[]{property, property2, property3, property4, property5, property6, property7, property8, property9, property10, property11, property12, property13, property14, property15, property16, property17, property18, property19, property20, property21, property22, property23, property24, property25, property26, property27, property28, property29, property30, property31, property32, property33, property34, property35};
        __ID_PROPERTY = property;
        defaultBook = new RelationInfo<>(configEntity_, AccountBookEntity_.__INSTANCE, property34, new ToOneGetter<ConfigEntity, AccountBookEntity>() { // from class: com.cxincx.jz.entity.ConfigEntity_.1
            /* JADX DEBUG: Method merged with bridge method: getToOne(Ljava/lang/Object;)Lio/objectbox/relation/ToOne; */
            public ToOne<AccountBookEntity> getToOne(ConfigEntity configEntity) {
                return configEntity.defaultBook;
            }
        });
        defaultAccount = new RelationInfo<>(configEntity_, AccountEntity_.__INSTANCE, property35, new ToOneGetter<ConfigEntity, AccountEntity>() { // from class: com.cxincx.jz.entity.ConfigEntity_.2
            /* JADX DEBUG: Method merged with bridge method: getToOne(Ljava/lang/Object;)Lio/objectbox/relation/ToOne; */
            public ToOne<AccountEntity> getToOne(ConfigEntity configEntity) {
                return configEntity.defaultAccount;
            }
        });
    }
    public Property<ConfigEntity>[] getAllProperties() {
        return __ALL_PROPERTIES;
    }
    public io.objectbox.internal.CursorFactory<ConfigEntity> getCursorFactory() {
        return (tx, handle, boxStore) -> (io.objectbox.Cursor<ConfigEntity>) __CURSOR_FACTORY.i(tx, handle, boxStore);
    }
    public String getDbName() {
        return "ConfigEntity";
    }
    public Class<ConfigEntity> getEntityClass() {
        return __ENTITY_CLASS;
    }
    public int getEntityId() {
        return 17;
    }
    public String getEntityName() {
        return "ConfigEntity";
    }
    public io.objectbox.internal.IdGetter<ConfigEntity> getIdGetter() {
        return entity -> __ID_GETTER.a(entity);
    }
    public Property<ConfigEntity> getIdProperty() {
        return __ID_PROPERTY;
    }
}
