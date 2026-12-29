package com.ledger.jz.detail.vm;

import android.os.Bundle;
import androidx.annotation.NonNull;
import com.ledger.jz.core.db.q;
import com.ledger.base.activity.BaseViewModel;
import com.ledger.jz.entity.AccountEntity;
import com.ledger.jz.entity.AccountEntity_;
import com.ledger.jz.entity.DetailEntity;
import com.ledger.jz.entity.ItemTypeEntity;
import com.ledger.jz.entity.ItemTypeEntity_;
import com.ledger.jz.entity.TemplateEntity;
import io.objectbox.Property;
import io.objectbox.query.Query;
import io.objectbox.query.QueryBuilder;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class DetailTemplateCreateViewModel extends BaseViewModel {
    public long mBookId = com.ledger.jz.core.state.d.s().a().id;
    public boolean mEditMode;
    public TemplateEntity mTemplateEntity;

    public void initTemplate(DetailEntity detailEntity) {
        if (detailEntity == null) {
            onNoArguments();
            return;
        }
        TemplateEntity templateEntity = new TemplateEntity(detailEntity);
        this.mTemplateEntity = templateEntity;
        templateEntity.order = System.currentTimeMillis();
    }

    public TemplateEntity getTemplateEntity() {
        return this.mTemplateEntity;
    }

    public void initAccount() {
        AccountEntity target;
        AccountEntity target2 = null;
        AccountEntity target3 = null;
        if (DetailEntity.w(this.mTemplateEntity.detailType)) {
            QueryBuilder queryBuilderL = com.ledger.jz.core.db.h.n(AccountEntity.class).l();
            queryBuilderL.equal(AccountEntity_.isDelete, false);
            queryBuilderL.notEqual(AccountEntity_.type, 7L);
            q.a(queryBuilderL, this.mTemplateEntity.bookId);
            queryBuilderL.order(AccountEntity_.recentUseData, 1);
            Query queryD = queryBuilderL.build();
            this.mTemplateEntity.account.setTarget((AccountEntity) queryD.findFirst());
            this.mTemplateEntity.account2.setTarget(null);
            queryD.close();
            return;
        }
        TemplateEntity templateEntity = this.mTemplateEntity;
        if (templateEntity.detailType == 2) {
            QueryBuilder queryBuilderL2 = com.ledger.jz.core.db.h.n(AccountEntity.class).l();
            queryBuilderL2.equal(AccountEntity_.isDelete, false);
            queryBuilderL2.notEqual(AccountEntity_.type, 7L);
            q.a(queryBuilderL2, this.mTemplateEntity.bookId);
            queryBuilderL2.order(AccountEntity_.recentUseData, 1);
            Query queryD2 = queryBuilderL2.build();
            List listS = queryD2.find(0L, 2L);
            queryD2.close();
            if (listS.size() > 1) {
                this.mTemplateEntity.account.setTarget((AccountEntity) listS.get(0));
                this.mTemplateEntity.account2.setTarget((AccountEntity) listS.get(1));
                return;
            } else if (listS.size() > 0) {
                this.mTemplateEntity.account.setTarget((AccountEntity) listS.get(0));
                this.mTemplateEntity.account2.setTarget((AccountEntity) listS.get(0));
                return;
            } else {
                this.mTemplateEntity.account.setTarget(null);
                this.mTemplateEntity.account2.setTarget(null);
                return;
            }
        }
        String str = templateEntity.itemType.getTarget() == null ? null : this.mTemplateEntity.itemType.getTarget().name;
        boolean z4 = "借入".equals(str) || "收款".equals(str);
        if (this.mTemplateEntity.account.getTarget() == null || this.mTemplateEntity.account2.getTarget() == null || !(this.mTemplateEntity.account.getTarget().type == 7 || this.mTemplateEntity.account2.getTarget().type == 7)) {
            QueryBuilder queryBuilderL3 = com.ledger.jz.core.db.h.n(AccountEntity.class).l();
            Property<AccountEntity> property = AccountEntity_.isDelete;
            queryBuilderL3.equal(property, false);
            Property<AccountEntity> property2 = AccountEntity_.type;
            queryBuilderL3.notEqual(property2, 7L);
            q.a(queryBuilderL3, this.mTemplateEntity.bookId);
            Property<AccountEntity> property3 = AccountEntity_.recentUseData;
            queryBuilderL3.order(property3, 1);
            Query queryD3 = queryBuilderL3.build();
            AccountEntity accountEntity = (AccountEntity) queryD3.findFirst();
            queryD3.close();
            QueryBuilder queryBuilderL4 = com.ledger.jz.core.db.h.n(AccountEntity.class).l();
            queryBuilderL4.equal(property, false);
            queryBuilderL4.equal(property2, 7L);
            q.a(queryBuilderL4, this.mTemplateEntity.bookId);
            queryBuilderL4.order(property3, 1);
            Query queryD4 = queryBuilderL4.build();
            AccountEntity accountEntity2 = (AccountEntity) queryD4.findFirst();
            queryD4.close();
            target = accountEntity2;
            target3 = accountEntity;
        } else {
            if (this.mTemplateEntity.account.getTarget() != null && this.mTemplateEntity.account.getTarget().type == 7) {
                target3 = this.mTemplateEntity.account.getTarget();
                target2 = this.mTemplateEntity.account2.getTarget();
            } else if (this.mTemplateEntity.account2.getTarget() != null && this.mTemplateEntity.account2.getTarget().type == 7) {
                target3 = this.mTemplateEntity.account.getTarget();
                target = this.mTemplateEntity.account2.getTarget();
            } else if (this.mTemplateEntity.account.getTarget() != null) {
                target2 = this.mTemplateEntity.account.getTarget();
            } else if (this.mTemplateEntity.account2.getTarget() != null) {
                target2 = this.mTemplateEntity.account2.getTarget();
            } else {
                target = null;
            }
            AccountEntity accountEntity3 = target3;
            target3 = target2;
            target = accountEntity3;
        }
        if (z4) {
            this.mTemplateEntity.account.setTarget(target);
            this.mTemplateEntity.account2.setTarget(target3);
        } else {
            this.mTemplateEntity.account.setTarget(target3);
            this.mTemplateEntity.account2.setTarget(target);
        }
    }

    public void initEntity(int i10) {
        this.mTemplateEntity.detailType = i10;
        QueryBuilder queryBuilderL = com.ledger.jz.core.db.h.n(ItemTypeEntity.class).l();
        Property<ItemTypeEntity> property = ItemTypeEntity_.bookId;
        androidx.appcompat.app.f.z(queryBuilderL, property, this.mTemplateEntity.bookId, property);
        queryBuilderL.equal(ItemTypeEntity_.isDelete, false);
        queryBuilderL.equal(ItemTypeEntity_.detailType, this.mTemplateEntity.detailType);
        Query queryD = queryBuilderL.build();
        ItemTypeEntity itemTypeEntity = (ItemTypeEntity) queryD.findFirst();
        queryD.close();
        this.mTemplateEntity.itemType.setTarget(itemTypeEntity);
        initAccount();
    }

    public boolean isEditMode() {
        return this.mEditMode;
    }

    public boolean isNeedShowBorrowAccount(boolean z4) {
        TemplateEntity templateEntity = this.mTemplateEntity;
        if (templateEntity.detailType != 3 || templateEntity.itemType.getTarget() == null) {
            return false;
        }
        return ("借入".equals(this.mTemplateEntity.itemType.getTarget().name) || "收款".equals(this.mTemplateEntity.itemType.getTarget().name)) ? z4 : !z4;
    }
    public void loadData() {
    }

    public List<ItemTypeEntity> loadItemType() {
        QueryBuilder queryBuilderL = com.ledger.jz.core.db.h.n(ItemTypeEntity.class).l();
        queryBuilderL.equal(ItemTypeEntity_.detailType, this.mTemplateEntity.detailType);
        queryBuilderL.equal(ItemTypeEntity_.isDelete, false);
        long j3 = this.mTemplateEntity.bookId;
        if (j3 > 1) {
            queryBuilderL.equal(ItemTypeEntity_.bookId, j3);
        } else {
            Property<ItemTypeEntity> property = ItemTypeEntity_.bookId;
            androidx.appcompat.app.f.z(queryBuilderL, property, j3, property);
        }
        Query queryD = queryBuilderL.build();
        List<ItemTypeEntity> listR = queryD.find();
        queryD.close();
        return listR;
    }
    public void onNoArguments() {
        TemplateEntity templateEntity = new TemplateEntity();
        this.mTemplateEntity = templateEntity;
        templateEntity.members.add(com.ledger.jz.core.db.h.o(this.mBookId));
        this.mTemplateEntity.currency = com.ledger.jz.core.state.d.s().a().currency;
        TemplateEntity templateEntity2 = this.mTemplateEntity;
        templateEntity2.bookId = this.mBookId;
        templateEntity2.order = System.currentTimeMillis();
        initEntity(0);
    }
    public void setArguments(@NonNull Bundle bundle) {
        this.mBookId = bundle.getLong("init2", com.ledger.jz.core.state.d.s().a().id);
        long j3 = bundle.getLong("init", -1L);
        if (j3 > 0) {
            this.mTemplateEntity = (TemplateEntity) com.ledger.jz.core.db.h.n(TemplateEntity.class).d(j3);
            this.mEditMode = true;
            return;
        }
        long j4 = bundle.getLong("init3", -1L);
        if (j4 != -1) {
            initTemplate((DetailEntity) com.ledger.jz.core.db.h.n(DetailEntity.class).d(j4));
        } else {
            onNoArguments();
        }
    }
}
