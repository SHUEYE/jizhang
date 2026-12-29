package com.ledger.jz.entity;

import io.objectbox.EntityInfo;
import io.objectbox.Property;

/* JADX INFO: loaded from: classes3.dex */
public final class CycleEntity_ implements EntityInfo<CycleEntity> {
    public static final Property<CycleEntity>[] __ALL_PROPERTIES;
    public static final String __DB_NAME = "CycleEntity";
    public static final int __ENTITY_ID = 21;
    public static final String __ENTITY_NAME = "CycleEntity";
    public static final Property<CycleEntity> __ID_PROPERTY;
    public static final CycleEntity_ __INSTANCE;
    public static final Property<CycleEntity> accountId;
    public static final Property<CycleEntity> addCount;
    public static final Property<CycleEntity> bookId;
    public static final Property<CycleEntity> customList;
    public static final Property<CycleEntity> cycleType;
    public static final Property<CycleEntity> data;
    public static final Property<CycleEntity> endMode;
    public static final Property<CycleEntity> endTime;
    public static final Property<CycleEntity> error;
    public static final Property<CycleEntity> errorMsg;
    public static final Property<CycleEntity> executeCount;
    public static final Property<CycleEntity> handleFee;
    public static final Property<CycleEntity> handleFeeInLimit;
    public static final Property<CycleEntity> handleFeeType;
    public static final Property<CycleEntity> id;
    public static final Property<CycleEntity> isPause;
    public static final Property<CycleEntity> nextCreateTime;
    public static final Property<CycleEntity> notIncludeSum;
    public static final Property<CycleEntity> num;
    public static final Property<CycleEntity> order;
    public static final Property<CycleEntity> recentType;
    public static final Property<CycleEntity> startTime;
    public static final Property<CycleEntity> type;
    public static final Class<CycleEntity> __ENTITY_CLASS = CycleEntity.class;
    public static final l8.a __CURSOR_FACTORY = new i1.a(26);
    static final a0 __ID_GETTER = new a0();

    static {
        CycleEntity_ cycleEntity_ = new CycleEntity_();
        __INSTANCE = cycleEntity_;
        Class cls = Long.TYPE;
        Property<CycleEntity> property = new Property<>(cycleEntity_, 0, 1, cls, "id", true, "id");
        id = property;
        Class cls2 = Integer.TYPE;
        Property<CycleEntity> property2 = new Property<>(cycleEntity_, 1, 19, cls2, "cycleType");
        cycleType = property2;
        Property<CycleEntity> property3 = new Property<>(cycleEntity_, 2, 8, String.class, "data");
        data = property3;
        Property<CycleEntity> property4 = new Property<>(cycleEntity_, 3, 9, cls, "startTime");
        startTime = property4;
        Property<CycleEntity> property5 = new Property<>(cycleEntity_, 4, 10, cls, "endTime");
        endTime = property5;
        Property<CycleEntity> property6 = new Property<>(cycleEntity_, 5, 4, cls2, "num");
        num = property6;
        Property<CycleEntity> property7 = new Property<>(cycleEntity_, 6, 5, cls2, "type");
        type = property7;
        Class cls3 = Boolean.TYPE;
        Property<CycleEntity> property8 = new Property<>(cycleEntity_, 7, 6, cls3, "isPause");
        isPause = property8;
        Property<CycleEntity> property9 = new Property<>(cycleEntity_, 8, 12, cls, "nextCreateTime");
        nextCreateTime = property9;
        Property<CycleEntity> property10 = new Property<>(cycleEntity_, 9, 13, cls2, "endMode");
        endMode = property10;
        Property<CycleEntity> property11 = new Property<>(cycleEntity_, 10, 15, cls2, "executeCount");
        executeCount = property11;
        Property<CycleEntity> property12 = new Property<>(cycleEntity_, 11, 16, cls2, "addCount");
        addCount = property12;
        Property<CycleEntity> property13 = new Property<>(cycleEntity_, 12, 18, cls3, "error");
        error = property13;
        Property<CycleEntity> property14 = new Property<>(cycleEntity_, 13, 29, String.class, "errorMsg");
        errorMsg = property14;
        Property<CycleEntity> property15 = new Property<>(cycleEntity_, 14, 23, cls, "accountId");
        accountId = property15;
        Property<CycleEntity> property16 = new Property<>(cycleEntity_, 15, 27, cls, "bookId");
        bookId = property16;
        Property<CycleEntity> property17 = new Property<>(cycleEntity_, 16, 28, cls, "order");
        order = property17;
        Property<CycleEntity> property18 = new Property<>(cycleEntity_, 17, 20, Double.TYPE, "handleFee");
        handleFee = property18;
        Property<CycleEntity> property19 = new Property<>(cycleEntity_, 18, 21, cls2, "handleFeeType");
        handleFeeType = property19;
        Property<CycleEntity> property20 = new Property<>(cycleEntity_, 19, 22, cls2, "recentType");
        recentType = property20;
        Property<CycleEntity> property21 = new Property<>(cycleEntity_, 20, 24, cls3, "handleFeeInLimit");
        handleFeeInLimit = property21;
        Property<CycleEntity> property22 = new Property<>(cycleEntity_, 21, 25, cls3, "notIncludeSum");
        notIncludeSum = property22;
        Property<CycleEntity> property23 = new Property<>(cycleEntity_, 22, 26, String.class, "customList", false, "customList", CycleCustomDataConvert.class, CycleEntity.CustomData.class);
        customList = property23;
        __ALL_PROPERTIES = new Property[]{property, property2, property3, property4, property5, property6, property7, property8, property9, property10, property11, property12, property13, property14, property15, property16, property17, property18, property19, property20, property21, property22, property23};
        __ID_PROPERTY = property;
    }
    public Property<CycleEntity>[] getAllProperties() {
        return __ALL_PROPERTIES;
    }
    public io.objectbox.internal.CursorFactory<CycleEntity> getCursorFactory() {
        return (tx, handle, boxStore) -> (io.objectbox.Cursor<CycleEntity>) __CURSOR_FACTORY.i(tx, handle, boxStore);
    }
    public String getDbName() {
        return "CycleEntity";
    }
    public Class<CycleEntity> getEntityClass() {
        return __ENTITY_CLASS;
    }
    public int getEntityId() {
        return 21;
    }
    public String getEntityName() {
        return "CycleEntity";
    }
    public io.objectbox.internal.IdGetter<CycleEntity> getIdGetter() {
        return entity -> __ID_GETTER.a(entity);
    }
    public Property<CycleEntity> getIdProperty() {
        return __ID_PROPERTY;
    }
}
