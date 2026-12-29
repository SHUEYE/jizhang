package com.cxincx.jz.entity;

import io.objectbox.EntityInfo;
import io.objectbox.Property;
import java.util.Date;

/* JADX INFO: loaded from: classes3.dex */
public final class PraiseEntity_ implements EntityInfo<PraiseEntity> {
    public static final Property<PraiseEntity>[] __ALL_PROPERTIES;
    public static final String __DB_NAME = "PraiseEntity";
    public static final int __ENTITY_ID = 49;
    public static final String __ENTITY_NAME = "PraiseEntity";
    public static final Property<PraiseEntity> __ID_PROPERTY;
    public static final PraiseEntity_ __INSTANCE;
    public static final Property<PraiseEntity> count;
    public static final Property<PraiseEntity> date;
    public static final Property<PraiseEntity> device;
    public static final Property<PraiseEntity> id;
    public static final Property<PraiseEntity> praise;
    public static final Class<PraiseEntity> __ENTITY_CLASS = PraiseEntity.class;
    public static final l8.a __CURSOR_FACTORY = new j0(3);
    static final q0 __ID_GETTER = new q0();

    static {
        PraiseEntity_ praiseEntity_ = new PraiseEntity_();
        __INSTANCE = praiseEntity_;
        Property<PraiseEntity> property = new Property<>(praiseEntity_, 0, 1, Long.TYPE, "id", true, "id");
        id = property;
        Property<PraiseEntity> property2 = new Property<>(praiseEntity_, 1, 2, String.class, "device");
        device = property2;
        Property<PraiseEntity> property3 = new Property<>(praiseEntity_, 2, 3, Boolean.TYPE, "praise");
        praise = property3;
        Property<PraiseEntity> property4 = new Property<>(praiseEntity_, 3, 5, Date.class, "date");
        date = property4;
        Property<PraiseEntity> property5 = new Property<>(praiseEntity_, 4, 6, Integer.TYPE, "count");
        count = property5;
        __ALL_PROPERTIES = new Property[]{property, property2, property3, property4, property5};
        __ID_PROPERTY = property;
    }
    public Property<PraiseEntity>[] getAllProperties() {
        return __ALL_PROPERTIES;
    }
    public io.objectbox.internal.CursorFactory<PraiseEntity> getCursorFactory() {
        return (tx, handle, boxStore) -> (io.objectbox.Cursor<PraiseEntity>) __CURSOR_FACTORY.i(tx, handle, boxStore);
    }
    public String getDbName() {
        return "PraiseEntity";
    }
    public Class<PraiseEntity> getEntityClass() {
        return __ENTITY_CLASS;
    }
    public int getEntityId() {
        return 49;
    }
    public String getEntityName() {
        return "PraiseEntity";
    }
    public io.objectbox.internal.IdGetter<PraiseEntity> getIdGetter() {
        return entity -> __ID_GETTER.a(entity);
    }
    public Property<PraiseEntity> getIdProperty() {
        return __ID_PROPERTY;
    }
}
