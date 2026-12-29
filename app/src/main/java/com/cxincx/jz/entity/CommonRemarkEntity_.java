package com.cxincx.jz.entity;

import io.objectbox.EntityInfo;
import io.objectbox.Property;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class CommonRemarkEntity_ implements EntityInfo<CommonRemarkEntity> {
    public static final Property<CommonRemarkEntity>[] __ALL_PROPERTIES;
    public static final String __DB_NAME = "CommonRemarkEntity";
    public static final int __ENTITY_ID = 57;
    public static final String __ENTITY_NAME = "CommonRemarkEntity";
    public static final Property<CommonRemarkEntity> __ID_PROPERTY;
    public static final CommonRemarkEntity_ __INSTANCE;
    public static final Property<CommonRemarkEntity> books;
    public static final Property<CommonRemarkEntity> id;
    public static final Property<CommonRemarkEntity> order;
    public static final Property<CommonRemarkEntity> remark;
    public static final Class<CommonRemarkEntity> __ENTITY_CLASS = CommonRemarkEntity.class;
    public static final l8.a __CURSOR_FACTORY = new i1.a(24);
    static final u __ID_GETTER = new u();

    static {
        CommonRemarkEntity_ commonRemarkEntity_ = new CommonRemarkEntity_();
        __INSTANCE = commonRemarkEntity_;
        Class cls = Long.TYPE;
        Property<CommonRemarkEntity> property = new Property<>(commonRemarkEntity_, 0, 1, cls, "id", true, "id");
        id = property;
        Property<CommonRemarkEntity> property2 = new Property<>(commonRemarkEntity_, 1, 2, String.class, "remark");
        remark = property2;
        Property<CommonRemarkEntity> property3 = new Property<>(commonRemarkEntity_, 2, 3, cls, "order");
        order = property3;
        Property<CommonRemarkEntity> property4 = new Property<>(commonRemarkEntity_, 3, 4, String.class, "books", false, "books", IdListConvert.class, List.class);
        books = property4;
        __ALL_PROPERTIES = new Property[]{property, property2, property3, property4};
        __ID_PROPERTY = property;
    }
    public Property<CommonRemarkEntity>[] getAllProperties() {
        return __ALL_PROPERTIES;
    }
    public io.objectbox.internal.CursorFactory<CommonRemarkEntity> getCursorFactory() {
        return (tx, handle, boxStore) -> (io.objectbox.Cursor<CommonRemarkEntity>) __CURSOR_FACTORY.i(tx, handle, boxStore);
    }
    public String getDbName() {
        return "CommonRemarkEntity";
    }
    public Class<CommonRemarkEntity> getEntityClass() {
        return __ENTITY_CLASS;
    }
    public int getEntityId() {
        return 57;
    }
    public String getEntityName() {
        return "CommonRemarkEntity";
    }
    public io.objectbox.internal.IdGetter<CommonRemarkEntity> getIdGetter() {
        return entity -> __ID_GETTER.a(entity);
    }
    public Property<CommonRemarkEntity> getIdProperty() {
        return __ID_PROPERTY;
    }
}
