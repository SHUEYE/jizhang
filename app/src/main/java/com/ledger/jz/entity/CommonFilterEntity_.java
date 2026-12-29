package com.ledger.jz.entity;

import com.ledger.jz.detail.search.vm.DetailFilterModel;
import io.objectbox.EntityInfo;
import io.objectbox.Property;

/* JADX INFO: loaded from: classes3.dex */
public final class CommonFilterEntity_ implements EntityInfo<CommonFilterEntity> {
    public static final Property<CommonFilterEntity>[] __ALL_PROPERTIES;
    public static final String __DB_NAME = "CommonFilterEntity";
    public static final int __ENTITY_ID = 58;
    public static final String __ENTITY_NAME = "CommonFilterEntity";
    public static final Property<CommonFilterEntity> __ID_PROPERTY;
    public static final CommonFilterEntity_ __INSTANCE;
    public static final Property<CommonFilterEntity> bookId;
    public static final Property<CommonFilterEntity> filter;
    public static final Property<CommonFilterEntity> id;
    public static final Property<CommonFilterEntity> order;
    public static final Property<CommonFilterEntity> text;
    public static final Class<CommonFilterEntity> __ENTITY_CLASS = CommonFilterEntity.class;
    public static final l8.a __CURSOR_FACTORY = new c8.d(24);
    static final t __ID_GETTER = new t();

    static {
        CommonFilterEntity_ commonFilterEntity_ = new CommonFilterEntity_();
        __INSTANCE = commonFilterEntity_;
        Class cls = Long.TYPE;
        Property<CommonFilterEntity> property = new Property<>(commonFilterEntity_, 0, 1, cls, "id", true, "id");
        id = property;
        Property<CommonFilterEntity> property2 = new Property<>(commonFilterEntity_, 1, 2, cls, "bookId");
        bookId = property2;
        Property<CommonFilterEntity> property3 = new Property<>(commonFilterEntity_, 2, 3, String.class, "text");
        text = property3;
        Property<CommonFilterEntity> property4 = new Property<>(commonFilterEntity_, 3, 4, String.class, "filter", false, "filter", DetailFilterConfigConvert.class, DetailFilterModel.class);
        filter = property4;
        Property<CommonFilterEntity> property5 = new Property<>(commonFilterEntity_, 4, 5, cls, "order");
        order = property5;
        __ALL_PROPERTIES = new Property[]{property, property2, property3, property4, property5};
        __ID_PROPERTY = property;
    }
    public Property<CommonFilterEntity>[] getAllProperties() {
        return __ALL_PROPERTIES;
    }
    public io.objectbox.internal.CursorFactory<CommonFilterEntity> getCursorFactory() {
        return (tx, handle, boxStore) -> (io.objectbox.Cursor<CommonFilterEntity>) __CURSOR_FACTORY.i(tx, handle, boxStore);
    }
    public String getDbName() {
        return "CommonFilterEntity";
    }
    public Class<CommonFilterEntity> getEntityClass() {
        return __ENTITY_CLASS;
    }
    public int getEntityId() {
        return 58;
    }
    public String getEntityName() {
        return "CommonFilterEntity";
    }
    public io.objectbox.internal.IdGetter<CommonFilterEntity> getIdGetter() {
        return entity -> __ID_GETTER.a(entity);
    }
    public Property<CommonFilterEntity> getIdProperty() {
        return __ID_PROPERTY;
    }
}
