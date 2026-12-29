package com.ledger.jz.entity;

import io.objectbox.EntityInfo;
import io.objectbox.Property;
import io.objectbox.internal.ToManyGetter;
import io.objectbox.internal.ToOneGetter;
import io.objectbox.relation.RelationInfo;
import io.objectbox.relation.ToOne;
import java.util.Date;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class DetailEntity_ implements EntityInfo<DetailEntity> {
    public static final Property<DetailEntity>[] __ALL_PROPERTIES;
    public static final String __DB_NAME = "DetailEntity";
    public static final int __ENTITY_ID = 6;
    public static final String __ENTITY_NAME = "DetailEntity";
    public static final Property<DetailEntity> __ID_PROPERTY;
    public static final DetailEntity_ __INSTANCE;
    public static final RelationInfo<DetailEntity, AccountEntity> account;
    public static final RelationInfo<DetailEntity, AccountEntity> account2;
    public static final Property<DetailEntity> account2Id;
    public static final Property<DetailEntity> accountAmount;
    public static final Property<DetailEntity> accountAmount2;
    public static final RelationInfo<DetailEntity, AccountBookEntity> accountBook;
    public static final Property<DetailEntity> accountBookId;
    public static final Property<DetailEntity> accountId;
    public static final Property<DetailEntity> amount;
    public static final Property<DetailEntity> amountDisplay;
    public static final Property<DetailEntity> amountRawDisplay;
    public static final Property<DetailEntity> baseCurrency;
    public static final Property<DetailEntity> baseCurrencyAmount;
    public static final Property<DetailEntity> borrowDate;
    public static final Property<DetailEntity> bx;
    public static final Property<DetailEntity> bxAmount;
    public static final Property<DetailEntity> bxCurrencyAmount;
    public static final Property<DetailEntity> currency;
    public static final Property<DetailEntity> currencyAmount;
    public static final Property<DetailEntity> currencyRate;
    public static final Property<DetailEntity> cycleId;
    public static final Property<DetailEntity> detailType;
    public static final Property<DetailEntity> from;
    public static final Property<DetailEntity> id;
    public static final Property<DetailEntity> img;
    public static final Property<DetailEntity> installment;
    public static final Property<DetailEntity> isDelete;
    public static final Property<DetailEntity> isNotInclude;
    public static final Property<DetailEntity> isPre;
    public static final Property<DetailEntity> isReimbursement;
    public static final RelationInfo<DetailEntity, ItemTypeEntity> itemType;
    public static final Property<DetailEntity> itemTypeId;
    public static final Property<DetailEntity> itemTypeName;
    public static final Property<DetailEntity> lastUpdateTime;
    public static final RelationInfo<DetailEntity, DetailLinkEntity> link;
    public static final Property<DetailEntity> linkId;
    public static final RelationInfo<DetailEntity, LocationEntity> location;
    public static final Property<DetailEntity> locationId;
    public static final Property<DetailEntity> memberAmount;
    public static final RelationInfo<DetailEntity, MemberEntity> members;
    public static final Property<DetailEntity> preferentialAmount;
    public static final Property<DetailEntity> refundAccountId;
    public static final Property<DetailEntity> refundAmount;
    public static final Property<DetailEntity> refundCurrencyAmount;
    public static final Property<DetailEntity> remark;
    public static final RelationInfo<DetailEntity, ShopEntity> shop;
    public static final Property<DetailEntity> shopId;
    public static final Property<DetailEntity> shopName;
    public static final Property<DetailEntity> tagName;
    public static final RelationInfo<DetailEntity, TagEntity> tags;
    public static final Property<DetailEntity> time;
    public static final RelationInfo<DetailEntity, TypeEntity> type;
    public static final Property<DetailEntity> typeId;
    public static final Property<DetailEntity> typeName;
    public static final Class<DetailEntity> __ENTITY_CLASS = DetailEntity.class;
    public static final l8.a __CURSOR_FACTORY = new i1.a(27);
    static final c0 __ID_GETTER = new c0();

    static {
        DetailEntity_ detailEntity_ = new DetailEntity_();
        __INSTANCE = detailEntity_;
        Class cls = Long.TYPE;
        Property<DetailEntity> property = new Property<>(detailEntity_, 0, 1, cls, "id", true, "id");
        id = property;
        Property<DetailEntity> property2 = new Property<>(detailEntity_, 1, 2, Date.class, "time");
        time = property2;
        Class cls2 = Integer.TYPE;
        Property<DetailEntity> property3 = new Property<>(detailEntity_, 2, 13, cls2, "detailType");
        detailType = property3;
        Class cls3 = Double.TYPE;
        Property<DetailEntity> property4 = new Property<>(detailEntity_, 3, 4, cls3, "amount");
        amount = property4;
        Property<DetailEntity> property5 = new Property<>(detailEntity_, 4, 45, cls2, "baseCurrency");
        baseCurrency = property5;
        Property<DetailEntity> property6 = new Property<>(detailEntity_, 5, 5, cls2, "currency");
        currency = property6;
        Property<DetailEntity> property7 = new Property<>(detailEntity_, 6, 33, cls3, "currencyAmount");
        currencyAmount = property7;
        Property<DetailEntity> property8 = new Property<>(detailEntity_, 7, 48, cls3, "accountAmount");
        accountAmount = property8;
        Property<DetailEntity> property9 = new Property<>(detailEntity_, 8, 49, cls3, "accountAmount2");
        accountAmount2 = property9;
        Property<DetailEntity> property10 = new Property<>(detailEntity_, 9, 46, cls3, "baseCurrencyAmount");
        baseCurrencyAmount = property10;
        Property<DetailEntity> property11 = new Property<>(detailEntity_, 10, 44, Float.TYPE, "currencyRate");
        currencyRate = property11;
        Class cls4 = Boolean.TYPE;
        Property<DetailEntity> property12 = new Property<>(detailEntity_, 11, 6, cls4, "isReimbursement");
        isReimbursement = property12;
        Property<DetailEntity> property13 = new Property<>(detailEntity_, 12, 23, cls2, "bx");
        bx = property13;
        Property<DetailEntity> property14 = new Property<>(detailEntity_, 13, 7, String.class, "remark");
        remark = property14;
        Property<DetailEntity> property15 = new Property<>(detailEntity_, 14, 16, cls4, "isDelete");
        isDelete = property15;
        Property<DetailEntity> property16 = new Property<>(detailEntity_, 15, 19, String.class, "amountDisplay");
        amountDisplay = property16;
        Property<DetailEntity> property17 = new Property<>(detailEntity_, 16, 42, String.class, "amountRawDisplay");
        amountRawDisplay = property17;
        Property<DetailEntity> property18 = new Property<>(detailEntity_, 17, 20, String.class, "itemTypeName");
        itemTypeName = property18;
        Property<DetailEntity> property19 = new Property<>(detailEntity_, 18, 21, String.class, "typeName");
        typeName = property19;
        Property<DetailEntity> property20 = new Property<>(detailEntity_, 19, 29, String.class, "tagName");
        tagName = property20;
        Property<DetailEntity> property21 = new Property<>(detailEntity_, 20, 38, String.class, "shopName");
        shopName = property21;
        Property<DetailEntity> property22 = new Property<>(detailEntity_, 21, 22, cls2, "from");
        from = property22;
        Property<DetailEntity> property23 = new Property<>(detailEntity_, 22, 24, cls, "cycleId");
        cycleId = property23;
        Property<DetailEntity> property24 = new Property<>(detailEntity_, 23, 25, cls3, "refundAmount");
        refundAmount = property24;
        Property<DetailEntity> property25 = new Property<>(detailEntity_, 24, 34, cls3, "refundCurrencyAmount");
        refundCurrencyAmount = property25;
        Property<DetailEntity> property26 = new Property<>(detailEntity_, 25, 26, cls, "refundAccountId");
        refundAccountId = property26;
        Property<DetailEntity> property27 = new Property<>(detailEntity_, 26, 27, String.class, "img");
        img = property27;
        Property<DetailEntity> property28 = new Property<>(detailEntity_, 27, 31, cls2, "installment");
        installment = property28;
        Property<DetailEntity> property29 = new Property<>(detailEntity_, 28, 32, cls4, "isPre");
        isPre = property29;
        Property<DetailEntity> property30 = new Property<>(detailEntity_, 29, 35, cls4, "isNotInclude");
        isNotInclude = property30;
        Property<DetailEntity> property31 = new Property<>(detailEntity_, 30, 36, cls3, "preferentialAmount");
        preferentialAmount = property31;
        Property<DetailEntity> property32 = new Property<>(detailEntity_, 31, 41, cls3, "bxAmount");
        bxAmount = property32;
        Property<DetailEntity> property33 = new Property<>(detailEntity_, 32, 40, cls3, "bxCurrencyAmount");
        bxCurrencyAmount = property33;
        Property<DetailEntity> property34 = new Property<>(detailEntity_, 33, 47, Date.class, "borrowDate");
        borrowDate = property34;
        Property<DetailEntity> property35 = new Property<>(detailEntity_, 34, 52, cls, "lastUpdateTime");
        lastUpdateTime = property35;
        Property<DetailEntity> property36 = new Property<>(detailEntity_, 35, 43, String.class, "memberAmount", false, "memberAmount", MemberAmountEntity$DataConvert.class, MemberAmountEntity$Data.class);
        memberAmount = property36;
        Property<DetailEntity> property37 = new Property<>(detailEntity_, 36, 14, cls, "typeId", true);
        typeId = property37;
        Property<DetailEntity> property38 = new Property<>(detailEntity_, 37, 15, cls, "itemTypeId", true);
        itemTypeId = property38;
        Property<DetailEntity> property39 = new Property<>(detailEntity_, 38, 11, cls, "accountId", true);
        accountId = property39;
        Property<DetailEntity> property40 = new Property<>(detailEntity_, 39, 17, cls, "account2Id", true);
        account2Id = property40;
        Property<DetailEntity> property41 = new Property<>(detailEntity_, 40, 12, cls, "accountBookId", true);
        accountBookId = property41;
        Property<DetailEntity> property42 = new Property<>(detailEntity_, 41, 37, cls, "shopId", true);
        shopId = property42;
        Property<DetailEntity> property43 = new Property<>(detailEntity_, 42, 50, cls, "linkId", true);
        linkId = property43;
        Property<DetailEntity> property44 = new Property<>(detailEntity_, 43, 51, cls, "locationId", true);
        locationId = property44;
        __ALL_PROPERTIES = new Property[]{property, property2, property3, property4, property5, property6, property7, property8, property9, property10, property11, property12, property13, property14, property15, property16, property17, property18, property19, property20, property21, property22, property23, property24, property25, property26, property27, property28, property29, property30, property31, property32, property33, property34, property35, property36, property37, property38, property39, property40, property41, property42, property43, property44};
        __ID_PROPERTY = property;
        type = new RelationInfo<>(detailEntity_, TypeEntity_.__INSTANCE, property37, new ToOneGetter<DetailEntity, TypeEntity>() { // from class: com.ledger.jz.entity.DetailEntity_.1
            /* JADX DEBUG: Method merged with bridge method: getToOne(Ljava/lang/Object;)Lio/objectbox/relation/ToOne; */
            public ToOne<TypeEntity> getToOne(DetailEntity detailEntity) {
                return detailEntity.type;
            }
        });
        itemType = new RelationInfo<>(detailEntity_, ItemTypeEntity_.__INSTANCE, property38, new ToOneGetter<DetailEntity, ItemTypeEntity>() { // from class: com.ledger.jz.entity.DetailEntity_.2
            /* JADX DEBUG: Method merged with bridge method: getToOne(Ljava/lang/Object;)Lio/objectbox/relation/ToOne; */
            public ToOne<ItemTypeEntity> getToOne(DetailEntity detailEntity) {
                return detailEntity.itemType;
            }
        });
        AccountEntity_ accountEntity_ = AccountEntity_.__INSTANCE;
        account = new RelationInfo<>(detailEntity_, accountEntity_, property39, new ToOneGetter<DetailEntity, AccountEntity>() { // from class: com.ledger.jz.entity.DetailEntity_.3
            /* JADX DEBUG: Method merged with bridge method: getToOne(Ljava/lang/Object;)Lio/objectbox/relation/ToOne; */
            public ToOne<AccountEntity> getToOne(DetailEntity detailEntity) {
                return detailEntity.account;
            }
        });
        account2 = new RelationInfo<>(detailEntity_, accountEntity_, property40, new ToOneGetter<DetailEntity, AccountEntity>() { // from class: com.ledger.jz.entity.DetailEntity_.4
            /* JADX DEBUG: Method merged with bridge method: getToOne(Ljava/lang/Object;)Lio/objectbox/relation/ToOne; */
            public ToOne<AccountEntity> getToOne(DetailEntity detailEntity) {
                return detailEntity.account2;
            }
        });
        accountBook = new RelationInfo<>(detailEntity_, AccountBookEntity_.__INSTANCE, property41, new ToOneGetter<DetailEntity, AccountBookEntity>() { // from class: com.ledger.jz.entity.DetailEntity_.5
            /* JADX DEBUG: Method merged with bridge method: getToOne(Ljava/lang/Object;)Lio/objectbox/relation/ToOne; */
            public ToOne<AccountBookEntity> getToOne(DetailEntity detailEntity) {
                return detailEntity.accountBook;
            }
        });
        shop = new RelationInfo<>(detailEntity_, ShopEntity_.__INSTANCE, property42, new ToOneGetter<DetailEntity, ShopEntity>() { // from class: com.ledger.jz.entity.DetailEntity_.6
            /* JADX DEBUG: Method merged with bridge method: getToOne(Ljava/lang/Object;)Lio/objectbox/relation/ToOne; */
            public ToOne<ShopEntity> getToOne(DetailEntity detailEntity) {
                return detailEntity.shop;
            }
        });
        link = new RelationInfo<>(detailEntity_, DetailLinkEntity_.__INSTANCE, property43, new ToOneGetter<DetailEntity, DetailLinkEntity>() { // from class: com.ledger.jz.entity.DetailEntity_.7
            /* JADX DEBUG: Method merged with bridge method: getToOne(Ljava/lang/Object;)Lio/objectbox/relation/ToOne; */
            public ToOne<DetailLinkEntity> getToOne(DetailEntity detailEntity) {
                return detailEntity.link;
            }
        });
        location = new RelationInfo<>(detailEntity_, LocationEntity_.__INSTANCE, property44, new ToOneGetter<DetailEntity, LocationEntity>() { // from class: com.ledger.jz.entity.DetailEntity_.8
            /* JADX DEBUG: Method merged with bridge method: getToOne(Ljava/lang/Object;)Lio/objectbox/relation/ToOne; */
            public ToOne<LocationEntity> getToOne(DetailEntity detailEntity) {
                return detailEntity.location;
            }
        });
        members = new RelationInfo<>(detailEntity_, MemberEntity_.__INSTANCE, new ToManyGetter<DetailEntity, MemberEntity>() { // from class: com.ledger.jz.entity.DetailEntity_.9
            /* JADX DEBUG: Method merged with bridge method: getToMany(Ljava/lang/Object;)Ljava/util/List; */
            public List<MemberEntity> getToMany(DetailEntity detailEntity) {
                return detailEntity.members;
            }
        }, 1);
        tags = new RelationInfo<>(detailEntity_, TagEntity_.__INSTANCE, new ToManyGetter<DetailEntity, TagEntity>() { // from class: com.ledger.jz.entity.DetailEntity_.10
            /* JADX DEBUG: Method merged with bridge method: getToMany(Ljava/lang/Object;)Ljava/util/List; */
            public List<TagEntity> getToMany(DetailEntity detailEntity) {
                return detailEntity.tags;
            }
        }, 5);
    }
    public Property<DetailEntity>[] getAllProperties() {
        return __ALL_PROPERTIES;
    }
    public io.objectbox.internal.CursorFactory<DetailEntity> getCursorFactory() {
        return (tx, handle, boxStore) -> (io.objectbox.Cursor<DetailEntity>) __CURSOR_FACTORY.i(tx, handle, boxStore);
    }
    public String getDbName() {
        return "DetailEntity";
    }
    public Class<DetailEntity> getEntityClass() {
        return __ENTITY_CLASS;
    }
    public int getEntityId() {
        return 6;
    }
    public String getEntityName() {
        return "DetailEntity";
    }
    public io.objectbox.internal.IdGetter<DetailEntity> getIdGetter() {
        return entity -> __ID_GETTER.a(entity);
    }
    public Property<DetailEntity> getIdProperty() {
        return __ID_PROPERTY;
    }
}
