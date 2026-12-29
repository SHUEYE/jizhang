package com.cxincx.jz.entity;

import io.objectbox.BoxStore;
import io.objectbox.annotation.Entity;
import io.objectbox.relation.ToMany;
import io.objectbox.relation.ToOne;

/* JADX INFO: loaded from: classes3.dex */
@Entity
public class TemplateEntity {
    transient BoxStore __boxStore;
    public ToOne<AccountEntity> account;
    public ToOne<AccountEntity> account2;
    public long bookId;
    public int bx;
    public int currency;
    public double currencyAmount;
    public int detailType;
    public double handingFeeAmount;
    public long id;
    public String info;
    public double interest;
    public boolean isAuto;
    public boolean isNotInclude;
    public boolean isPre;
    public boolean isReimbursement;
    public ToOne<ItemTypeEntity> itemType;
    public ToMany<MemberEntity> members;
    public String name;
    public boolean needVip;
    public long order;
    public boolean outIncludeHandlingFee;
    public double preferentialAmount;
    public String remark;
    public ToOne<ShopEntity> shop;
    public ToMany<TagEntity> tags;

    public TemplateEntity() {
        this.shop = new ToOne<>(this, TemplateEntity_.shop);
        this.tags = new ToMany<>(this, TemplateEntity_.tags);
        this.members = new ToMany<>(this, TemplateEntity_.members);
        this.account2 = new ToOne<>(this, TemplateEntity_.account2);
        this.account = new ToOne<>(this, TemplateEntity_.account);
        this.itemType = new ToOne<>(this, TemplateEntity_.itemType);
        this.currency = 0;
        this.bx = 0;
        this.isPre = false;
    }

    public TemplateEntity(DetailEntity detailEntity) {
        this.shop = new ToOne<>(this, TemplateEntity_.shop);
        this.tags = new ToMany<>(this, TemplateEntity_.tags);
        this.members = new ToMany<>(this, TemplateEntity_.members);
        this.account2 = new ToOne<>(this, TemplateEntity_.account2);
        this.account = new ToOne<>(this, TemplateEntity_.account);
        this.itemType = new ToOne<>(this, TemplateEntity_.itemType);
        this.currency = 0;
        this.bx = 0;
        this.isPre = false;
        this.bookId = detailEntity.f().id;
        this.detailType = detailEntity.detailType;
        this.itemType.setTarget(detailEntity.itemType.getTarget());
        this.account.setTarget(detailEntity.account.getTarget());
        this.account2.setTarget(detailEntity.account2.getTarget());
        this.currency = detailEntity.currency;
        this.currencyAmount = detailEntity.h();
        this.bx = detailEntity.bx;
        this.members.addAll(detailEntity.members);
        this.tags.addAll(detailEntity.tags);
        this.shop.setTarget(detailEntity.shop.getTarget());
        this.remark = detailEntity.remark;
        this.isPre = detailEntity.isPre;
        this.isNotInclude = detailEntity.isNotInclude;
        this.isReimbursement = detailEntity.isReimbursement;
        this.preferentialAmount = detailEntity.preferentialAmount;
    }
}
