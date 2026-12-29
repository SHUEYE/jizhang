package com.cxincx.jz.entity;

import com.cxincx.jz.setting.auto.parser.AutoDraftModel;
import io.objectbox.EntityInfo;
import io.objectbox.Property;
import java.util.Date;

/* JADX INFO: loaded from: classes3.dex */
public final class AutoDraftEntity_ implements EntityInfo<AutoDraftEntity> {
    public static final Property<AutoDraftEntity>[] __ALL_PROPERTIES;
    public static final String __DB_NAME = "AutoDraftEntity";
    public static final int __ENTITY_ID = 40;
    public static final String __ENTITY_NAME = "AutoDraftEntity";
    public static final Property<AutoDraftEntity> __ID_PROPERTY;
    public static final AutoDraftEntity_ __INSTANCE;
    public static final Property<AutoDraftEntity> id;
    public static final Property<AutoDraftEntity> model;
    public static final Property<AutoDraftEntity> packageName;
    public static final Property<AutoDraftEntity> read;
    public static final Property<AutoDraftEntity> time;
    public static final Class<AutoDraftEntity> __ENTITY_CLASS = AutoDraftEntity.class;
    public static final l8.a __CURSOR_FACTORY = new c8.d(19);
    static final i __ID_GETTER = new i();

    static {
        AutoDraftEntity_ autoDraftEntity_ = new AutoDraftEntity_();
        __INSTANCE = autoDraftEntity_;
        Property<AutoDraftEntity> property = new Property<>(autoDraftEntity_, 0, 1, Long.TYPE, "id", true, "id");
        id = property;
        Property<AutoDraftEntity> property2 = new Property<>(autoDraftEntity_, 1, 6, String.class, "model", false, "model", AutoDraftDataConvert.class, AutoDraftModel.class);
        model = property2;
        Property<AutoDraftEntity> property3 = new Property<>(autoDraftEntity_, 2, 3, Boolean.TYPE, "read");
        read = property3;
        Property<AutoDraftEntity> property4 = new Property<>(autoDraftEntity_, 3, 7, String.class, "packageName");
        packageName = property4;
        Property<AutoDraftEntity> property5 = new Property<>(autoDraftEntity_, 4, 5, Date.class, "time");
        time = property5;
        __ALL_PROPERTIES = new Property[]{property, property2, property3, property4, property5};
        __ID_PROPERTY = property;
    }
    public Property<AutoDraftEntity>[] getAllProperties() {
        return __ALL_PROPERTIES;
    }
    public io.objectbox.internal.CursorFactory<AutoDraftEntity> getCursorFactory() {
        return (tx, handle, boxStore) -> (io.objectbox.Cursor<AutoDraftEntity>) __CURSOR_FACTORY.i(tx, handle, boxStore);
    }
    public String getDbName() {
        return "AutoDraftEntity";
    }
    public Class<AutoDraftEntity> getEntityClass() {
        return __ENTITY_CLASS;
    }
    public int getEntityId() {
        return 40;
    }
    public String getEntityName() {
        return "AutoDraftEntity";
    }
    public io.objectbox.internal.IdGetter<AutoDraftEntity> getIdGetter() {
        return entity -> __ID_GETTER.a(entity);
    }
    public Property<AutoDraftEntity> getIdProperty() {
        return __ID_PROPERTY;
    }
}
