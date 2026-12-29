package com.ledger.jz.entity;

import io.objectbox.EntityInfo;
import io.objectbox.Property;
import io.objectbox.internal.ToManyGetter;
import io.objectbox.internal.ToOneGetter;
import io.objectbox.relation.RelationInfo;
import io.objectbox.relation.ToOne;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class TemplateEntity_ implements EntityInfo<TemplateEntity> {
    public static final Property<TemplateEntity>[] __ALL_PROPERTIES;
    public static final String __DB_NAME = "TemplateEntity";
    public static final int __ENTITY_ID = 32;
    public static final String __ENTITY_NAME = "TemplateEntity";
    public static final Property<TemplateEntity> __ID_PROPERTY;
    public static final TemplateEntity_ __INSTANCE;
    public static final RelationInfo<TemplateEntity, AccountEntity> account;
    public static final RelationInfo<TemplateEntity, AccountEntity> account2;
    public static final Property<TemplateEntity> account2Id;
    public static final Property<TemplateEntity> accountId;
    public static final Property<TemplateEntity> bookId;
    public static final Property<TemplateEntity> bx;
    public static final Property<TemplateEntity> currency;
    public static final Property<TemplateEntity> currencyAmount;
    public static final Property<TemplateEntity> detailType;
    public static final Property<TemplateEntity> handingFeeAmount;
    public static final Property<TemplateEntity> id;
    public static final Property<TemplateEntity> interest;
    public static final Property<TemplateEntity> isAuto;
    public static final Property<TemplateEntity> isNotInclude;
    public static final Property<TemplateEntity> isPre;
    public static final Property<TemplateEntity> isReimbursement;
    public static final RelationInfo<TemplateEntity, ItemTypeEntity> itemType;
    public static final Property<TemplateEntity> itemTypeId;
    public static final RelationInfo<TemplateEntity, MemberEntity> members;
    public static final Property<TemplateEntity> name;
    public static final Property<TemplateEntity> order;
    public static final Property<TemplateEntity> outIncludeHandlingFee;
    public static final Property<TemplateEntity> preferentialAmount;
    public static final Property<TemplateEntity> remark;
    public static final RelationInfo<TemplateEntity, ShopEntity> shop;
    public static final Property<TemplateEntity> shopId;
    public static final RelationInfo<TemplateEntity, TagEntity> tags;
    public static final Class<TemplateEntity> __ENTITY_CLASS = TemplateEntity.class;
    public static final l8.a __CURSOR_FACTORY = new h0(7);
    static final x0 __ID_GETTER = new x0();

    static {
        TemplateEntity_ templateEntity_ = new TemplateEntity_();
        __INSTANCE = templateEntity_;
        Class cls = Long.TYPE;
        Property<TemplateEntity> property = new Property<>(templateEntity_, 0, 1, cls, "id", true, "id");
        id = property;
        Class cls2 = Boolean.TYPE;
        Property<TemplateEntity> property2 = new Property<>(templateEntity_, 1, 2, cls2, "isAuto");
        isAuto = property2;
        Property<TemplateEntity> property3 = new Property<>(templateEntity_, 2, 3, String.class, "name");
        name = property3;
        Property<TemplateEntity> property4 = new Property<>(templateEntity_, 3, 21, cls, "bookId");
        bookId = property4;
        Property<TemplateEntity> property5 = new Property<>(templateEntity_, 4, 4, cls, "order");
        order = property5;
        Class cls3 = Integer.TYPE;
        Property<TemplateEntity> property6 = new Property<>(templateEntity_, 5, 5, cls3, "detailType");
        detailType = property6;
        Property<TemplateEntity> property7 = new Property<>(templateEntity_, 6, 7, cls3, "currency");
        currency = property7;
        Class cls4 = Double.TYPE;
        Property<TemplateEntity> property8 = new Property<>(templateEntity_, 7, 8, cls4, "currencyAmount");
        currencyAmount = property8;
        Property<TemplateEntity> property9 = new Property<>(templateEntity_, 8, 9, cls2, "isReimbursement");
        isReimbursement = property9;
        Property<TemplateEntity> property10 = new Property<>(templateEntity_, 9, 10, cls3, "bx");
        bx = property10;
        Property<TemplateEntity> property11 = new Property<>(templateEntity_, 10, 11, String.class, "remark");
        remark = property11;
        Property<TemplateEntity> property12 = new Property<>(templateEntity_, 11, 12, cls2, "isPre");
        isPre = property12;
        Property<TemplateEntity> property13 = new Property<>(templateEntity_, 12, 18, cls4, "handingFeeAmount");
        handingFeeAmount = property13;
        Property<TemplateEntity> property14 = new Property<>(templateEntity_, 13, 19, cls2, "outIncludeHandlingFee");
        outIncludeHandlingFee = property14;
        Property<TemplateEntity> property15 = new Property<>(templateEntity_, 14, 20, cls4, "interest");
        interest = property15;
        Property<TemplateEntity> property16 = new Property<>(templateEntity_, 15, 22, cls2, "isNotInclude");
        isNotInclude = property16;
        Property<TemplateEntity> property17 = new Property<>(templateEntity_, 16, 24, cls4, "preferentialAmount");
        preferentialAmount = property17;
        Property<TemplateEntity> property18 = new Property<>(templateEntity_, 17, 14, cls, "itemTypeId", true);
        itemTypeId = property18;
        Property<TemplateEntity> property19 = new Property<>(templateEntity_, 18, 15, cls, "accountId", true);
        accountId = property19;
        Property<TemplateEntity> property20 = new Property<>(templateEntity_, 19, 16, cls, "account2Id", true);
        account2Id = property20;
        Property<TemplateEntity> property21 = new Property<>(templateEntity_, 20, 23, cls, "shopId", true);
        shopId = property21;
        __ALL_PROPERTIES = new Property[]{property, property2, property3, property4, property5, property6, property7, property8, property9, property10, property11, property12, property13, property14, property15, property16, property17, property18, property19, property20, property21};
        __ID_PROPERTY = property;
        itemType = new RelationInfo<>(templateEntity_, ItemTypeEntity_.__INSTANCE, property18, new ToOneGetter<TemplateEntity, ItemTypeEntity>() { // from class: com.ledger.jz.entity.TemplateEntity_.1
            /* JADX DEBUG: Method merged with bridge method: getToOne(Ljava/lang/Object;)Lio/objectbox/relation/ToOne; */
            public ToOne<ItemTypeEntity> getToOne(TemplateEntity templateEntity) {
                return templateEntity.itemType;
            }
        });
        AccountEntity_ accountEntity_ = AccountEntity_.__INSTANCE;
        account = new RelationInfo<>(templateEntity_, accountEntity_, property19, new ToOneGetter<TemplateEntity, AccountEntity>() { // from class: com.ledger.jz.entity.TemplateEntity_.2
            /* JADX DEBUG: Method merged with bridge method: getToOne(Ljava/lang/Object;)Lio/objectbox/relation/ToOne; */
            public ToOne<AccountEntity> getToOne(TemplateEntity templateEntity) {
                return templateEntity.account;
            }
        });
        account2 = new RelationInfo<>(templateEntity_, accountEntity_, property20, new ToOneGetter<TemplateEntity, AccountEntity>() { // from class: com.ledger.jz.entity.TemplateEntity_.3
            /* JADX DEBUG: Method merged with bridge method: getToOne(Ljava/lang/Object;)Lio/objectbox/relation/ToOne; */
            public ToOne<AccountEntity> getToOne(TemplateEntity templateEntity) {
                return templateEntity.account2;
            }
        });
        shop = new RelationInfo<>(templateEntity_, ShopEntity_.__INSTANCE, property21, new ToOneGetter<TemplateEntity, ShopEntity>() { // from class: com.ledger.jz.entity.TemplateEntity_.4
            /* JADX DEBUG: Method merged with bridge method: getToOne(Ljava/lang/Object;)Lio/objectbox/relation/ToOne; */
            public ToOne<ShopEntity> getToOne(TemplateEntity templateEntity) {
                return templateEntity.shop;
            }
        });
        members = new RelationInfo<>(templateEntity_, MemberEntity_.__INSTANCE, new ToManyGetter<TemplateEntity, MemberEntity>() { // from class: com.ledger.jz.entity.TemplateEntity_.5
            /* JADX DEBUG: Method merged with bridge method: getToMany(Ljava/lang/Object;)Ljava/util/List; */
            public List<MemberEntity> getToMany(TemplateEntity templateEntity) {
                return templateEntity.members;
            }
        }, 10);
        tags = new RelationInfo<>(templateEntity_, TagEntity_.__INSTANCE, new ToManyGetter<TemplateEntity, TagEntity>() { // from class: com.ledger.jz.entity.TemplateEntity_.6
            /* JADX DEBUG: Method merged with bridge method: getToMany(Ljava/lang/Object;)Ljava/util/List; */
            public List<TagEntity> getToMany(TemplateEntity templateEntity) {
                return templateEntity.tags;
            }
        }, 11);
    }
    public Property<TemplateEntity>[] getAllProperties() {
        return __ALL_PROPERTIES;
    }
    public io.objectbox.internal.CursorFactory<TemplateEntity> getCursorFactory() {
        return (tx, handle, boxStore) -> (io.objectbox.Cursor<TemplateEntity>) __CURSOR_FACTORY.i(tx, handle, boxStore);
    }
    public String getDbName() {
        return "TemplateEntity";
    }
    public Class<TemplateEntity> getEntityClass() {
        return __ENTITY_CLASS;
    }
    public int getEntityId() {
        return 32;
    }
    public String getEntityName() {
        return "TemplateEntity";
    }
    public io.objectbox.internal.IdGetter<TemplateEntity> getIdGetter() {
        return entity -> __ID_GETTER.a(entity);
    }
    public Property<TemplateEntity> getIdProperty() {
        return __ID_PROPERTY;
    }
}
