package com.ledger.jz.entity;

import io.objectbox.EntityInfo;
import io.objectbox.Property;

/* JADX INFO: loaded from: classes3.dex */
public final class DetailRestartConfig_ implements EntityInfo<DetailRestartConfig> {
    public static final Property<DetailRestartConfig>[] __ALL_PROPERTIES;
    public static final String __DB_NAME = "DetailRestartConfig";
    public static final int __ENTITY_ID = 47;
    public static final String __ENTITY_NAME = "DetailRestartConfig";
    public static final Property<DetailRestartConfig> __ID_PROPERTY;
    public static final DetailRestartConfig_ __INSTANCE;
    public static final Property<DetailRestartConfig> clearAmount;
    public static final Property<DetailRestartConfig> clearDate;
    public static final Property<DetailRestartConfig> clearImage;
    public static final Property<DetailRestartConfig> clearMember;
    public static final Property<DetailRestartConfig> clearRemark;
    public static final Property<DetailRestartConfig> clearShop;
    public static final Property<DetailRestartConfig> clearTag;
    public static final Property<DetailRestartConfig> id;
    public static final Class<DetailRestartConfig> __ENTITY_CLASS = DetailRestartConfig.class;
    public static final l8.a __CURSOR_FACTORY = new i1.a(28);
    static final e0 __ID_GETTER = new e0();

    static {
        DetailRestartConfig_ detailRestartConfig_ = new DetailRestartConfig_();
        __INSTANCE = detailRestartConfig_;
        Property<DetailRestartConfig> property = new Property<>(detailRestartConfig_, 0, 1, Long.TYPE, "id", true, "id");
        id = property;
        Class cls = Boolean.TYPE;
        Property<DetailRestartConfig> property2 = new Property<>(detailRestartConfig_, 1, 2, cls, "clearAmount");
        clearAmount = property2;
        Property<DetailRestartConfig> property3 = new Property<>(detailRestartConfig_, 2, 3, cls, "clearImage");
        clearImage = property3;
        Property<DetailRestartConfig> property4 = new Property<>(detailRestartConfig_, 3, 4, cls, "clearRemark");
        clearRemark = property4;
        Property<DetailRestartConfig> property5 = new Property<>(detailRestartConfig_, 4, 5, cls, "clearDate");
        clearDate = property5;
        Property<DetailRestartConfig> property6 = new Property<>(detailRestartConfig_, 5, 6, cls, "clearTag");
        clearTag = property6;
        Property<DetailRestartConfig> property7 = new Property<>(detailRestartConfig_, 6, 7, cls, "clearShop");
        clearShop = property7;
        Property<DetailRestartConfig> property8 = new Property<>(detailRestartConfig_, 7, 8, cls, "clearMember");
        clearMember = property8;
        __ALL_PROPERTIES = new Property[]{property, property2, property3, property4, property5, property6, property7, property8};
        __ID_PROPERTY = property;
    }
    public Property<DetailRestartConfig>[] getAllProperties() {
        return __ALL_PROPERTIES;
    }
    public io.objectbox.internal.CursorFactory<DetailRestartConfig> getCursorFactory() {
        return (tx, handle, boxStore) -> (io.objectbox.Cursor<DetailRestartConfig>) __CURSOR_FACTORY.i(tx, handle, boxStore);
    }
    public String getDbName() {
        return "DetailRestartConfig";
    }
    public Class<DetailRestartConfig> getEntityClass() {
        return __ENTITY_CLASS;
    }
    public int getEntityId() {
        return 47;
    }
    public String getEntityName() {
        return "DetailRestartConfig";
    }
    public io.objectbox.internal.IdGetter<DetailRestartConfig> getIdGetter() {
        return entity -> __ID_GETTER.a(entity);
    }
    public Property<DetailRestartConfig> getIdProperty() {
        return __ID_PROPERTY;
    }
}
