package com.ledger.jz.book.vm;

import android.os.Bundle;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.ledger.jz.core.db.h;
import com.ledger.jz.core.db.q;
import com.ledger.jz.account.vm.e;
import com.ledger.jz.entity.AccountBookEntity;
import com.ledger.jz.entity.AccountBookEntity_;
import com.ledger.jz.setting.base.BaseManageViewModel;
import com.ledger.jz.setting.base.i;
import com.ledger.jz.setting.recycle.j;
import io.objectbox.Property;
import io.objectbox.query.Query;
import io.objectbox.query.QueryBuilder;
import java.util.Collection;
import java.util.List;
import k0.a;
import com.ledger.jz.core.util.g;
import com.ledger.jz.core.state.d;

/* JADX INFO: loaded from: classes3.dex */
public class BookManageViewModel extends BaseManageViewModel<i, AccountBookEntity> {
    public boolean mEditMode = false;
    public boolean mHide = false;
    public boolean mNeedLoadDetailCount = true;
    public boolean mOnlySameCurrency = false;
    public boolean mShowHasOtherBooksTip = false;
    public boolean mCanSelectAll = false;

    /* JADX INFO: Access modifiers changed from: private */
    public List<AccountBookEntity> loadData(String str) {
        QueryBuilder queryBuilderL = h.n(AccountBookEntity.class).l();
        queryBuilderL.equal(AccountBookEntity_.isDelete, false);
        if (this.mHide) {
            queryBuilderL.equal(AccountBookEntity_.isHide, true);
        } else {
            Property<AccountBookEntity> property = AccountBookEntity_.isHide;
            e.d(queryBuilderL, property, false, property);
        }
        if (this.mOnlySameCurrency) {
            queryBuilderL.equal(AccountBookEntity_.currency, d.s().a().currency);
        }
        if (!TextUtils.isEmpty(str)) {
            queryBuilderL.contains(AccountBookEntity_.name, str, QueryBuilder.StringOrder.CASE_INSENSITIVE);
        }
        queryBuilderL.order(AccountBookEntity_.order, 0);
        Query queryD = queryBuilderL.build();
        List<AccountBookEntity> listR = queryD.find();
        queryD.close();
        if (this.mNeedLoadDetailCount) {
            for (AccountBookEntity accountBookEntity : listR) {
                accountBookEntity.detailCount = q.d(accountBookEntity.id);
            }
        }
        this.mShowHasOtherBooksTip = false;
        if (this.mOnlySameCurrency) {
            QueryBuilder queryBuilderL2 = h.n(AccountBookEntity.class).l();
            queryBuilderL2.equal(AccountBookEntity_.isDelete, false);
            queryBuilderL2.notEqual(AccountBookEntity_.currency, d.s().a().currency);
            if (this.mHide) {
                queryBuilderL2.equal(AccountBookEntity_.isHide, true);
            } else {
                Property<AccountBookEntity> property2 = AccountBookEntity_.isHide;
                e.d(queryBuilderL2, property2, false, property2);
            }
            if (!TextUtils.isEmpty(str)) {
                queryBuilderL2.contains(AccountBookEntity_.name, str, QueryBuilder.StringOrder.CASE_INSENSITIVE);
            }
            queryBuilderL2.order(AccountBookEntity_.order, 0);
            Query queryD2 = queryBuilderL2.build();
            List<AccountBookEntity> listR2 = queryD2.find();
            if (a.C(listR2)) {
                this.mShowHasOtherBooksTip = true;
                for (AccountBookEntity accountBookEntity2 : listR2) {
                    accountBookEntity2.disable = true;
                    if (this.mNeedLoadDetailCount) {
                        accountBookEntity2.detailCount = q.d(accountBookEntity2.id);
                    }
                }
                listR.addAll(listR2);
            }
            queryD2.close();
        }
        return listR;
    }
    public void copyToOtherBook(Collection<AccountBookEntity> collection, long j3) {
    }
    public boolean hasGroup() {
        return false;
    }

    public boolean isCanSelectAll() {
        return this.mCanSelectAll;
    }

    public boolean isEditMode() {
        return this.mEditMode;
    }

    public boolean isHide() {
        return this.mHide;
    }

    public boolean isShowHasOtherBooksTip() {
        return this.mShowHasOtherBooksTip;
    }
    public void loadData() {
        g.a(new j(12, this));
    }

    /* JADX DEBUG: Method merged with bridge method: moveDetail(Lcom/ledger/jz/setting/base/h;Lcom/ledger/jz/setting/base/h;Z)V */
    public void moveDetail(AccountBookEntity accountBookEntity, AccountBookEntity accountBookEntity2, boolean z4) {
    }
    public List<AccountBookEntity> searchKeyword(String str) {
        return loadData(str);
    }
    public void setArguments(@NonNull Bundle bundle) {
        this.mHide = bundle.getBoolean("init");
        this.mEditMode = bundle.getBoolean("init2");
        this.mOnlySameCurrency = bundle.getBoolean("init3");
        this.mCanSelectAll = bundle.getBoolean("init4");
    }

    public void setNeedLoadDetailCount(boolean z4) {
        this.mNeedLoadDetailCount = z4;
    }
    public void updateChildToDB(Collection<AccountBookEntity> collection) {
        h.n(AccountBookEntity.class).k(collection);
    }
}
