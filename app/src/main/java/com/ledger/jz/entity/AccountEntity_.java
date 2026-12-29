package com.ledger.jz.entity;

import io.objectbox.EntityInfo;
import io.objectbox.Property;
import java.util.Date;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class AccountEntity_ implements EntityInfo<AccountEntity> {
    public static final Property<AccountEntity>[] __ALL_PROPERTIES;
    public static final String __DB_NAME = "AccountEntity";
    public static final int __ENTITY_ID = 3;
    public static final String __ENTITY_NAME = "AccountEntity";
    public static final Property<AccountEntity> __ID_PROPERTY;
    public static final AccountEntity_ __INSTANCE;
    public static final Property<AccountEntity> billingDate;
    public static final Property<AccountEntity> bookId;
    public static final Property<AccountEntity> books;
    public static final Property<AccountEntity> canDelete;
    public static final Property<AccountEntity> cardNum;
    public static final Property<AccountEntity> currency;
    public static final Property<AccountEntity> deleteState;
    public static final Property<AccountEntity> expireDate;
    public static final Property<AccountEntity> expireShowOnly;
    public static final Property<AccountEntity> hideType;
    public static final Property<AccountEntity> icon;
    public static final Property<AccountEntity> iconRes;
    public static final Property<AccountEntity> id;
    public static final Property<AccountEntity> isDelete;
    public static final Property<AccountEntity> isHide;
    public static final Property<AccountEntity> isInclude;
    public static final Property<AccountEntity> isNotRanking;
    public static final Property<AccountEntity> isRecordNetAssets;
    public static final Property<AccountEntity> limit;
    public static final Property<AccountEntity> name;
    public static final Property<AccountEntity> notifyType;
    public static final Property<AccountEntity> order;
    public static final Property<AccountEntity> otherInfo;
    public static final Property<AccountEntity> recentUseData;
    public static final Property<AccountEntity> remark;
    public static final Property<AccountEntity> repayDate;
    public static final Property<AccountEntity> repayDayType;
    public static final Property<AccountEntity> repayMark;
    public static final Property<AccountEntity> shareId;
    public static final Property<AccountEntity> type;
    public static final Class<AccountEntity> __ENTITY_CLASS = AccountEntity.class;
    public static final l8.a __CURSOR_FACTORY = new i1.a(16);
    static final d __ID_GETTER = new d();

    static {
        AccountEntity_ accountEntity_ = new AccountEntity_();
        __INSTANCE = accountEntity_;
        Class cls = Long.TYPE;
        Property<AccountEntity> property = new Property<>(accountEntity_, 0, 1, cls, "id", true, "id");
        id = property;
        Property<AccountEntity> property2 = new Property<>(accountEntity_, 1, 2, String.class, "name");
        name = property2;
        Class cls2 = Integer.TYPE;
        Property<AccountEntity> property3 = new Property<>(accountEntity_, 2, 3, cls2, "type");
        type = property3;
        Property<AccountEntity> property4 = new Property<>(accountEntity_, 3, 15, cls2, "iconRes");
        iconRes = property4;
        Property<AccountEntity> property5 = new Property<>(accountEntity_, 4, 24, String.class, "icon");
        icon = property5;
        Class cls3 = Boolean.TYPE;
        Property<AccountEntity> property6 = new Property<>(accountEntity_, 5, 5, cls3, "isRecordNetAssets");
        isRecordNetAssets = property6;
        Property<AccountEntity> property7 = new Property<>(accountEntity_, 6, 6, cls3, "isHide");
        isHide = property7;
        Property<AccountEntity> property8 = new Property<>(accountEntity_, 7, 34, cls2, "hideType");
        hideType = property8;
        Property<AccountEntity> property9 = new Property<>(accountEntity_, 8, 7, String.class, "remark");
        remark = property9;
        Property<AccountEntity> property10 = new Property<>(accountEntity_, 9, 23, String.class, "cardNum");
        cardNum = property10;
        Property<AccountEntity> property11 = new Property<>(accountEntity_, 10, 29, String.class, "otherInfo");
        otherInfo = property11;
        Property<AccountEntity> property12 = new Property<>(accountEntity_, 11, 8, Double.TYPE, "limit");
        limit = property12;
        Property<AccountEntity> property13 = new Property<>(accountEntity_, 12, 9, cls2, "billingDate");
        billingDate = property13;
        Property<AccountEntity> property14 = new Property<>(accountEntity_, 13, 10, cls2, "repayDate");
        repayDate = property14;
        Property<AccountEntity> property15 = new Property<>(accountEntity_, 14, 20, cls2, "repayDayType");
        repayDayType = property15;
        Property<AccountEntity> property16 = new Property<>(accountEntity_, 15, 12, cls3, "isInclude");
        isInclude = property16;
        Property<AccountEntity> property17 = new Property<>(accountEntity_, 16, 13, cls3, "isDelete");
        isDelete = property17;
        Property<AccountEntity> property18 = new Property<>(accountEntity_, 17, 26, cls2, "deleteState");
        deleteState = property18;
        Property<AccountEntity> property19 = new Property<>(accountEntity_, 18, 16, Date.class, "recentUseData");
        recentUseData = property19;
        Property<AccountEntity> property20 = new Property<>(accountEntity_, 19, 17, cls, "order");
        order = property20;
        Property<AccountEntity> property21 = new Property<>(accountEntity_, 20, 18, cls3, "canDelete");
        canDelete = property21;
        Property<AccountEntity> property22 = new Property<>(accountEntity_, 21, 19, cls2, "notifyType");
        notifyType = property22;
        Property<AccountEntity> property23 = new Property<>(accountEntity_, 22, 21, cls, "bookId");
        bookId = property23;
        Property<AccountEntity> property24 = new Property<>(accountEntity_, 23, 22, cls, "repayMark");
        repayMark = property24;
        Property<AccountEntity> property25 = new Property<>(accountEntity_, 24, 25, cls3, "isNotRanking");
        isNotRanking = property25;
        Property<AccountEntity> property26 = new Property<>(accountEntity_, 25, 27, cls, "shareId");
        shareId = property26;
        Property<AccountEntity> property27 = new Property<>(accountEntity_, 26, 31, cls2, "currency");
        currency = property27;
        Property<AccountEntity> property28 = new Property<>(accountEntity_, 27, 30, String.class, "books", false, "books", IdListConvert.class, List.class);
        books = property28;
        Property<AccountEntity> property29 = new Property<>(accountEntity_, 28, 32, Date.class, "expireDate");
        expireDate = property29;
        Property<AccountEntity> property30 = new Property<>(accountEntity_, 29, 33, cls3, "expireShowOnly");
        expireShowOnly = property30;
        __ALL_PROPERTIES = new Property[]{property, property2, property3, property4, property5, property6, property7, property8, property9, property10, property11, property12, property13, property14, property15, property16, property17, property18, property19, property20, property21, property22, property23, property24, property25, property26, property27, property28, property29, property30};
        __ID_PROPERTY = property;
    }
    public Property<AccountEntity>[] getAllProperties() {
        return __ALL_PROPERTIES;
    }
    public io.objectbox.internal.CursorFactory<AccountEntity> getCursorFactory() {
        return (tx, handle, boxStore) -> (io.objectbox.Cursor<AccountEntity>) __CURSOR_FACTORY.i(tx, handle, boxStore);
    }
    public String getDbName() {
        return "AccountEntity";
    }
    public Class<AccountEntity> getEntityClass() {
        return __ENTITY_CLASS;
    }
    public int getEntityId() {
        return 3;
    }
    public String getEntityName() {
        return "AccountEntity";
    }
    public io.objectbox.internal.IdGetter<AccountEntity> getIdGetter() {
        return entity -> __ID_GETTER.a(entity);
    }
    public Property<AccountEntity> getIdProperty() {
        return __ID_PROPERTY;
    }
}
