package com.ledger.jz.entity;

import com.ledger.jz.setting.auto.AutoWidget;
import com.umeng.analytics.pro.cl;
import io.objectbox.EntityInfo;
import io.objectbox.Property;

/* JADX INFO: loaded from: classes3.dex */
public final class CurrencyEntity_ implements EntityInfo<CurrencyEntity> {
    public static final Property<CurrencyEntity>[] __ALL_PROPERTIES;
    public static final String __DB_NAME = "CurrencyEntity";
    public static final int __ENTITY_ID = 31;
    public static final String __ENTITY_NAME = "CurrencyEntity";
    public static final Property<CurrencyEntity> __ID_PROPERTY;
    public static final CurrencyEntity_ __INSTANCE;
    public static final Property<CurrencyEntity> auto;
    public static final Property<CurrencyEntity> code;
    public static final Property<CurrencyEntity> custom;
    public static final Property<CurrencyEntity> id;
    public static final Property<CurrencyEntity> isDelete;
    public static final Property<CurrencyEntity> name;
    public static final Property<CurrencyEntity> order;
    public static final Property<CurrencyEntity> rate;
    public static final Property<CurrencyEntity> use;
    public static final Class<CurrencyEntity> __ENTITY_CLASS = CurrencyEntity.class;
    public static final l8.a __CURSOR_FACTORY = new c8.d(26);
    static final x __ID_GETTER = new x();

    static {
        CurrencyEntity_ currencyEntity_ = new CurrencyEntity_();
        __INSTANCE = currencyEntity_;
        Class cls = Long.TYPE;
        Property<CurrencyEntity> property = new Property<>(currencyEntity_, 0, 1, cls, "id", true, "id");
        id = property;
        Property<CurrencyEntity> property2 = new Property<>(currencyEntity_, 1, 2, String.class, "name");
        name = property2;
        Property<CurrencyEntity> property3 = new Property<>(currencyEntity_, 2, 3, String.class, cl.g);
        code = property3;
        Property<CurrencyEntity> property4 = new Property<>(currencyEntity_, 3, 4, Float.TYPE, "rate");
        rate = property4;
        Class cls2 = Boolean.TYPE;
        Property<CurrencyEntity> property5 = new Property<>(currencyEntity_, 4, 5, cls2, AutoWidget.INIT_AUTO);
        auto = property5;
        Property<CurrencyEntity> property6 = new Property<>(currencyEntity_, 5, 7, cls2, "custom");
        custom = property6;
        Property<CurrencyEntity> property7 = new Property<>(currencyEntity_, 6, 8, cls2, "use");
        use = property7;
        Property<CurrencyEntity> property8 = new Property<>(currencyEntity_, 7, 6, cls, "order");
        order = property8;
        Property<CurrencyEntity> property9 = new Property<>(currencyEntity_, 8, 9, cls2, "isDelete");
        isDelete = property9;
        __ALL_PROPERTIES = new Property[]{property, property2, property3, property4, property5, property6, property7, property8, property9};
        __ID_PROPERTY = property;
    }
    public Property<CurrencyEntity>[] getAllProperties() {
        return __ALL_PROPERTIES;
    }
    public io.objectbox.internal.CursorFactory<CurrencyEntity> getCursorFactory() {
        return (tx, handle, boxStore) -> (io.objectbox.Cursor<CurrencyEntity>) __CURSOR_FACTORY.i(tx, handle, boxStore);
    }
    public String getDbName() {
        return "CurrencyEntity";
    }
    public Class<CurrencyEntity> getEntityClass() {
        return __ENTITY_CLASS;
    }
    public int getEntityId() {
        return 31;
    }
    public String getEntityName() {
        return "CurrencyEntity";
    }
    public io.objectbox.internal.IdGetter<CurrencyEntity> getIdGetter() {
        return entity -> __ID_GETTER.a(entity);
    }
    public Property<CurrencyEntity> getIdProperty() {
        return __ID_PROPERTY;
    }
}
