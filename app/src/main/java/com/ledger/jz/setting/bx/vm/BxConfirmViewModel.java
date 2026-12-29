package com.ledger.jz.setting.bx.vm;

import a8.e;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.appcompat.app.f;
import com.ledger.jz.core.db.m;
import com.ledger.jz.core.db.q;
import com.ledger.base.activity.BaseViewModel;
import com.ledger.jz.entity.AccountBookEntity;
import com.ledger.jz.entity.AccountEntity;
import com.ledger.jz.entity.DetailEntity;
import com.ledger.jz.entity.DetailEntity_;
import com.ledger.jz.entity.DetailLinkEntity;
import com.ledger.jz.entity.ItemTypeEntity;
import com.ledger.jz.entity.TagEntity;
import com.ledger.jz.entity.TypeEntity;
import com.ledger.jz.setting.currency.c;
import com.ledger.jz.utils.b;
import io.objectbox.Property;
import io.objectbox.query.Query;
import io.objectbox.query.QueryBuilder;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashSet;
import java.util.List;
import k0.a;
import o1.h;
import com.ledger.jz.core.state.d;

/* JADX INFO: loaded from: classes3.dex */
public class BxConfirmViewModel extends BaseViewModel {
    public AccountEntity mAccountEntity;
    public double mAlreadyBxAmount;
    public double mAlreadyBxAmountCurrency;
    public double mAmount;
    public double mAmountCurrency;
    public AccountBookEntity mBook;
    public BxParams mBxParams;
    public List<DetailEntity> mList;
    public Date mDate = new Date();
    public int mCurrency = -1;

    public String getRemark(double d, List<DetailEntity> list, boolean z4) {
        StringBuilder sb = new StringBuilder();
        HashSet hashSet = new HashSet();
        String str = null;
        int i10 = 0;
        for (DetailEntity detailEntity : list) {
            String strW = h.w(detailEntity.time.getTime());
            if (str == null || !str.equals(strW)) {
                sb.append(strW);
                sb.append("的");
                hashSet.clear();
                str = strW;
            }
            if (!hashSet.contains(detailEntity.itemTypeName)) {
                sb.append(detailEntity.itemTypeName);
                hashSet.add(detailEntity.itemTypeName);
                i10++;
                if (i10 >= 10) {
                    sb.append("等，");
                    break;
                }
                sb.append("，");
            }
        }
        sb.append("可报销");
        int i11 = this.mCurrency;
        if (i11 == -1) {
            sb.append(b.b(this.mAmount - this.mAlreadyBxAmount, com.ledger.jz.core.state.d.s().a().currency));
        } else {
            sb.append(b.b(this.mAmountCurrency - this.mAlreadyBxAmountCurrency, i11));
        }
        sb.append("，");
        if (z4) {
            sb.append("实际报销");
        } else {
            sb.append("分批报销");
        }
        sb.append(b.b(d, this.mCurrency));
        return sb.toString();
    }

    public boolean isSameType(List<DetailEntity> list) {
        if (list.size() == 1) {
            return true;
        }
        long j3 = list.get(0).itemType.getTarget().id;
        for (int i10 = 1; i10 < list.size(); i10++) {
            if (list.get(i10).itemType.getTarget().id != j3) {
                return false;
            }
        }
        return true;
    }

    public int getAccountCurrency() {
        AccountEntity accountEntity = this.mAccountEntity;
        return accountEntity == null ? getCurrency() : accountEntity.currency;
    }

    public AccountEntity getAccountEntity() {
        return this.mAccountEntity;
    }

    public double getAmount() {
        return this.mCurrency == -1 ? com.ledger.jz.core.util.d.A(this.mAmount - this.mAlreadyBxAmount) : com.ledger.jz.core.util.d.A(this.mAmountCurrency - this.mAlreadyBxAmountCurrency);
    }

    public BxParams getBxParams() {
        return this.mBxParams;
    }

    public int getCurrency() {
        if (this.mBxParams != null) {
            return 0;
        }
        int i10 = this.mCurrency;
        return i10 == -1 ? com.ledger.jz.core.state.d.s().a().currency : i10;
    }

    public Date getDate() {
        return this.mDate;
    }

    public double getInitAmount() {
        BxParams bxParams = this.mBxParams;
        return bxParams != null ? com.ledger.jz.core.util.d.A(bxParams.f2142a) : getAmount();
    }

    public List<DetailEntity> getList() {
        return this.mList;
    }
    public void loadData() {
    }

    public void save(double d, boolean z4) {
        long j3;
        boolean z7;
        ItemTypeEntity target;
        double amount = d;
        if (a.C(this.mList)) {
            DetailLinkEntity target2 = this.mList.get(0).link.getTarget();
            if (target2 == null) {
                target2 = new DetailLinkEntity();
                target2.name = "报销关联";
                com.ledger.jz.core.db.h.n(DetailLinkEntity.class).j(target2);
            } else {
                target2.name = "报销关联";
                com.ledger.jz.core.db.h.n(DetailLinkEntity.class).j(target2);
            }
            long time = this.mDate.getTime();
            String remark = getRemark(amount, this.mList, z4);
            if (z4) {
                com.ledger.jz.core.db.h.I(new e(28, this, target2));
            } else if (this.mList.size() == 1) {
                DetailEntity detailEntity = this.mList.get(0);
                detailEntity.bxCurrencyAmount = com.ledger.jz.core.util.d.A(detailEntity.bxCurrencyAmount + amount);
                detailEntity.bxAmount = com.ledger.jz.core.util.d.A(c.a(amount, detailEntity.currency) + detailEntity.bxAmount);
                this.mList.get(0).link.setTarget(target2);
                com.ledger.jz.core.db.h.n(DetailEntity.class).j(this.mList.get(0));
            }
            DetailEntity detailEntity2 = this.mList.get(0);
            if (!z4 || com.ledger.jz.core.util.d.h(amount, getAmount())) {
                j3 = time;
            } else {
                double dA = com.ledger.jz.core.util.d.A(amount - getAmount());
                DetailEntity detailEntity3 = new DetailEntity();
                detailEntity3.link.setTarget(target2);
                detailEntity3.accountBook.setTarget(this.mBook);
                if (dA > 0.0d) {
                    detailEntity3.detailType = 1;
                    detailEntity3.C(dA, getCurrency());
                    z7 = false;
                    target = null;
                } else {
                    detailEntity3.detailType = 0;
                    if (isSameType(this.mList)) {
                        target = this.mList.get(0).itemType.getTarget();
                        z7 = true;
                    } else {
                        z7 = false;
                        target = null;
                    }
                    detailEntity3.C(com.ledger.jz.core.util.d.A(dA * (-1.0d)), getCurrency());
                }
                if (target == null) {
                    int i10 = detailEntity3.detailType;
                    long j4 = this.mBook.id;
                    QueryBuilder queryBuilderL = com.ledger.jz.core.db.h.n(DetailEntity.class).l();
                    j3 = time;
                    queryBuilderL.equal(DetailEntity_.detailType, i10);
                    queryBuilderL.equal(DetailEntity_.accountBookId, j4);
                    queryBuilderL.between(DetailEntity_.currencyRate, -3L, -3L);
                    queryBuilderL.order(DetailEntity_.time, 1);
                    queryBuilderL.order(DetailEntity_.id, 1);
                    Query queryD = queryBuilderL.build();
                    DetailEntity detailEntity4 = (DetailEntity) queryD.findFirst();
                    queryD.close();
                    ItemTypeEntity target3 = detailEntity4 != null ? detailEntity4.itemType.getTarget() : null;
                    target = target3 == null ? i10 == 0 ? q.v("人情", TypeEntity.ICON.Money, "代付款", 0, j4) : q.v("收入", TypeEntity.ICON.Income, "报销款", 1, j4) : target3;
                } else {
                    j3 = time;
                }
                detailEntity3.itemType.setTarget(target);
                detailEntity3.type.setTarget(target.type.getTarget());
                detailEntity3.time = new Date(j3 + 1);
                detailEntity3.account.setTarget(this.mAccountEntity);
                detailEntity3.bx = 0;
                if (a.C(detailEntity2.members)) {
                    detailEntity3.members.addAll(detailEntity2.members);
                } else {
                    detailEntity3.members.add(com.ledger.jz.core.db.h.p());
                }
                if (a.C(detailEntity2.tags)) {
                    for (TagEntity tagEntity : detailEntity2.tags) {
                        if (!"交易渠道".equals(tagEntity.group.getTarget().name)) {
                            detailEntity3.tags.add(tagEntity);
                        }
                    }
                }
                detailEntity3.shop.setTarget(detailEntity2.shop.getTarget());
                detailEntity3.from = 0;
                detailEntity3.remark = f.m(remark, "的报销差额");
                StringBuilder sbW = f.w(remark, "，存在差额");
                sbW.append(detailEntity3.detailType == 0 ? "支出" : "收入");
                sbW.append(b.b(detailEntity3.currencyAmount, detailEntity3.currency));
                remark = sbW.toString();
                if (!z7) {
                    detailEntity3.currencyRate = -3.0f;
                }
                detailEntity3.A();
                amount = getAmount();
            }
            if (amount > 0.0d) {
                DetailEntity detailEntity5 = new DetailEntity();
                detailEntity5.link.setTarget(target2);
                ItemTypeEntity itemTypeEntityU = q.u("报销款", 1, false, com.ledger.jz.core.state.d.s().a().id, null);
                if (itemTypeEntityU == null) {
                    itemTypeEntityU = m.a("收入", TypeEntity.ICON.Income, "报销款", 1, com.ledger.jz.core.state.d.s().a().id);
                }
                detailEntity5.detailType = 1;
                detailEntity5.itemType.setTarget(itemTypeEntityU);
                detailEntity5.type.setTarget(itemTypeEntityU.type.getTarget());
                detailEntity5.time = new Date(j3);
                detailEntity5.account.setTarget(this.mAccountEntity);
                detailEntity5.bx = 2;
                if (a.C(detailEntity2.members)) {
                    detailEntity5.members.addAll(detailEntity2.members);
                } else {
                    detailEntity5.members.add(com.ledger.jz.core.db.h.p());
                }
                if (a.C(detailEntity2.tags)) {
                    for (TagEntity tagEntity2 : detailEntity2.tags) {
                        if (!"交易渠道".equals(tagEntity2.group.getTarget().name)) {
                            detailEntity5.tags.add(tagEntity2);
                        }
                    }
                }
                detailEntity5.shop.setTarget(detailEntity2.shop.getTarget());
                detailEntity5.C(amount, getCurrency());
                detailEntity5.from = 0;
                detailEntity5.remark = remark;
                detailEntity5.accountBook.setTarget(this.mBook);
                if (this.mList.size() == 1) {
                    detailEntity5.cycleId = this.mList.get(0).id;
                }
                detailEntity5.A();
            }
            m.h();
        }
    }

    public void setAccountEntity(AccountEntity accountEntity) {
        this.mAccountEntity = accountEntity;
    }
    public void setArguments(@NonNull Bundle bundle) {
        long[] longArray = bundle.getLongArray("init");
        this.mBxParams = (BxParams) bundle.getParcelable("init2");
        long j3 = bundle.getLong("init3");
        BxParams bxParams = this.mBxParams;
        if (bxParams != null) {
            this.mDate = bxParams.c;
        }
        AccountBookEntity accountBookEntity = (AccountBookEntity) com.ledger.jz.core.db.h.n(AccountBookEntity.class).d(j3);
        this.mBook = accountBookEntity;
        if (accountBookEntity == null) {
            this.mBook = com.ledger.jz.core.state.d.s().a();
        }
        if (longArray == null || longArray.length == 0) {
            return;
        }
        this.mAmount = 0.0d;
        this.mAmountCurrency = 0.0d;
        this.mAlreadyBxAmount = 0.0d;
        this.mAlreadyBxAmountCurrency = 0.0d;
        ArrayList arrayListE = com.ledger.jz.core.db.h.n(DetailEntity.class).e(longArray);
        this.mList = arrayListE;
        if (a.C(arrayListE)) {
            int size = this.mList.size();
            for (int i10 = 0; i10 < size; i10++) {
                DetailEntity detailEntity = this.mList.get(i10);
                this.mAmount = (detailEntity.amount - detailEntity.refundAmount) + this.mAmount;
                this.mAmountCurrency = (detailEntity.h() - detailEntity.m()) + this.mAmountCurrency;
                this.mAlreadyBxAmountCurrency += detailEntity.bxCurrencyAmount;
                this.mAlreadyBxAmount += detailEntity.bxAmount;
                if (i10 == 0) {
                    this.mCurrency = detailEntity.currency;
                } else if (detailEntity.currency != this.mCurrency) {
                    this.mCurrency = -1;
                }
            }
            BxParams bxParams2 = this.mBxParams;
            if (bxParams2 != null && bxParams2.f2143b > 0) {
                this.mAccountEntity = (AccountEntity) com.ledger.jz.core.db.h.n(AccountEntity.class).d(this.mBxParams.f2143b);
                return;
            }
            QueryBuilder queryBuilderL = com.ledger.jz.core.db.h.n(DetailEntity.class).l();
            queryBuilderL.equal(DetailEntity_.bx, 2L);
            queryBuilderL.equal(DetailEntity_.detailType, 1L);
            queryBuilderL.equal(DetailEntity_.isDelete, false);
            Property<DetailEntity> property = DetailEntity_.isPre;
            com.ledger.jz.account.vm.e.d(queryBuilderL, property, false, property);
            queryBuilderL.equal(DetailEntity_.accountBookId, this.mBook.id);
            queryBuilderL.order(DetailEntity_.time, 1);
            queryBuilderL.order(DetailEntity_.id, 1);
            Query queryD = queryBuilderL.build();
            DetailEntity detailEntity2 = (DetailEntity) queryD.findFirst();
            queryD.close();
            if (detailEntity2 == null || detailEntity2.account.getTarget() == null || detailEntity2.account.getTarget().isDelete || !(detailEntity2.account.getTarget().books == null || detailEntity2.account.getTarget().books.contains(Long.valueOf(this.mBook.id)))) {
                this.mAccountEntity = this.mList.get(0).account.getTarget();
            } else {
                this.mAccountEntity = detailEntity2.account.getTarget();
            }
        }
    }

    public void setDate(Date date) {
        this.mDate = date;
    }
}
