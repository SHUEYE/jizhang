package com.cxincx.jz.entity;

import io.objectbox.EntityInfo;
import io.objectbox.Property;

/* JADX INFO: loaded from: classes3.dex */
public final class MemberEntity_ implements EntityInfo<MemberEntity> {
    public static final Property<MemberEntity>[] __ALL_PROPERTIES;
    public static final String __DB_NAME = "MemberEntity";
    public static final int __ENTITY_ID = 7;
    public static final String __ENTITY_NAME = "MemberEntity";
    public static final Property<MemberEntity> __ID_PROPERTY;
    public static final MemberEntity_ __INSTANCE;
    public static final Property<MemberEntity> bookId;
    public static final Property<MemberEntity> icon;
    public static final Property<MemberEntity> id;
    public static final Property<MemberEntity> isDefault;
    public static final Property<MemberEntity> isDelete;
    public static final Property<MemberEntity> name;
    public static final Property<MemberEntity> order;
    public static final Class<MemberEntity> __ENTITY_CLASS = MemberEntity.class;
    public static final l8.a __CURSOR_FACTORY = new h0(3);
    static final p0 __ID_GETTER = new p0();

    static {
        MemberEntity_ memberEntity_ = new MemberEntity_();
        __INSTANCE = memberEntity_;
        Class cls = Long.TYPE;
        Property<MemberEntity> property = new Property<>(memberEntity_, 0, 1, cls, "id", true, "id");
        id = property;
        Property<MemberEntity> property2 = new Property<>(memberEntity_, 1, 2, String.class, "name");
        name = property2;
        Class cls2 = Boolean.TYPE;
        Property<MemberEntity> property3 = new Property<>(memberEntity_, 2, 6, cls2, "isDelete");
        isDelete = property3;
        Property<MemberEntity> property4 = new Property<>(memberEntity_, 3, 7, cls2, "isDefault");
        isDefault = property4;
        Property<MemberEntity> property5 = new Property<>(memberEntity_, 4, 8, cls, "order");
        order = property5;
        Property<MemberEntity> property6 = new Property<>(memberEntity_, 5, 9, String.class, "icon");
        icon = property6;
        Property<MemberEntity> property7 = new Property<>(memberEntity_, 6, 10, cls, "bookId");
        bookId = property7;
        __ALL_PROPERTIES = new Property[]{property, property2, property3, property4, property5, property6, property7};
        __ID_PROPERTY = property;
    }
    public Property<MemberEntity>[] getAllProperties() {
        return __ALL_PROPERTIES;
    }
    public io.objectbox.internal.CursorFactory<MemberEntity> getCursorFactory() {
        return (tx, handle, boxStore) -> (io.objectbox.Cursor<MemberEntity>) __CURSOR_FACTORY.i(tx, handle, boxStore);
    }
    public String getDbName() {
        return "MemberEntity";
    }
    public Class<MemberEntity> getEntityClass() {
        return __ENTITY_CLASS;
    }
    public int getEntityId() {
        return 7;
    }
    public String getEntityName() {
        return "MemberEntity";
    }
    public io.objectbox.internal.IdGetter<MemberEntity> getIdGetter() {
        return entity -> __ID_GETTER.a(entity);
    }
    public Property<MemberEntity> getIdProperty() {
        return __ID_PROPERTY;
    }
}
