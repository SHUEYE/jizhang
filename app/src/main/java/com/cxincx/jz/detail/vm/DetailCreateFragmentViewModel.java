// Modified for the free edition: billing flows removed; bookkeeping and backup retained.
package com.cxincx.jz.detail.vm;

import android.os.Bundle;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.lifecycle.MutableLiveData;
import com.cxincx.jz.core.db.q;
import com.cxincx.base.activity.BaseViewModel;
import com.cxincx.jz.base.XXBaseActivity;
import com.cxincx.jz.detail.DetailCreateFragment;
import com.cxincx.jz.entity.AccountEntity;
import com.cxincx.jz.entity.AccountEntity_;
import com.cxincx.jz.entity.AppConfigEntity;
import com.cxincx.jz.entity.CurrencyEntity;
import com.cxincx.jz.entity.DetailEntity;
import com.cxincx.jz.entity.DetailRestartConfig;
import com.cxincx.jz.entity.ItemTypeAccountMapEntity;
import com.cxincx.jz.entity.ItemTypeEntity;
import com.cxincx.jz.entity.ItemTypeEntity_;
import com.cxincx.jz.entity.ItemTypeMemberMapEntity;
import com.cxincx.jz.entity.MemberAmountEntity$Item;
import com.cxincx.jz.entity.MemberEntity;
import com.cxincx.jz.entity.TypeEntity;
import com.cxincx.jz.about.FreeEditionInfo;
import io.objectbox.Property;
import io.objectbox.query.Query;
import io.objectbox.query.QueryBuilder;
import io.objectbox.relation.ToOne;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class DetailCreateFragmentViewModel extends BaseViewModel {
    public DetailCreateActivityViewModel mActivityViewModel;
    public boolean mAutoChangeAccount;
    public boolean mAutoChangeMember;
    public Date mBorrowDate;
    public int mDetailType;
    public double mHandlingFee;
    public String mInitRefund;
    public double mInterest;
    public double mPreferential;
    public double mRefund;
    public double mRefund2BaseCurrency;
    public ArrayList<DetailRefundModel> mRefundList;
    public ItemTypeEntity mSelected;
    public final MutableLiveData<List<ItemTypeEntity>> mItemTypeList = new MutableLiveData<>();
    public final MutableLiveData<AccountEntity> mAccountEntity = new MutableLiveData<>();
    public final MutableLiveData<List<com.cxincx.jz.detail.selector.e>> mMultiAccountModels = new MutableLiveData<>();
    public final MutableLiveData<AccountEntity> mAccountFromEntity = new MutableLiveData<>();
    public final MutableLiveData<AccountEntity> mAccountToEntity = new MutableLiveData<>();
    public final MutableLiveData<List<MemberEntity>> mMemberEntity = new MutableLiveData<>();
    public final MutableLiveData<Double> mBudgetLiveData = new MutableLiveData<>();
    public boolean mOutIncludeHandlingFee = true;
    public boolean mNotIncludeBudget = false;
    public boolean mNotIncludeSpeedingIncome = false;
    public int mBxState = 0;
    public boolean mPre = false;
    public boolean mSelectAccountFromUser = false;
    public boolean mSelectMemberFromUser = false;
    public boolean mSelectTypeFromUser = false;
    public boolean mSkipTypeAnim = false;

    public ItemTypeEntity findByName(String str, List<ItemTypeEntity> list) {
        for (ItemTypeEntity itemTypeEntity : list) {
            if (str.equals(itemTypeEntity.name)) {
                return itemTypeEntity;
            }
        }
        return list.get(0);
    }

    public String genRefundString(List<DetailRefundModel> list) {
        if (k0.a.B(list)) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (DetailRefundModel detailRefundModel : list) {
            DetailRefundModel detailRefundModel2 = new DetailRefundModel();
            detailRefundModel2.f1567b = detailRefundModel.f1567b;
            detailRefundModel2.f1571i = detailRefundModel.f1571i;
            detailRefundModel2.f1568e = detailRefundModel.f1568e;
            detailRefundModel2.c = detailRefundModel.c;
            detailRefundModel2.d = detailRefundModel.d;
            arrayList.add(detailRefundModel2);
        }
        return com.cxincx.jz.utils.a.f(arrayList);
    }

    public AccountEntity loadAccountByItemType() {
        ItemTypeAccountMapEntity itemTypeAccountMapEntity;
        ToOne<AccountEntity> toOne;
        AccountEntity target;
        if (!this.mAutoChangeAccount || this.mSelected == null || (itemTypeAccountMapEntity = (ItemTypeAccountMapEntity) com.cxincx.jz.core.db.h.n(ItemTypeAccountMapEntity.class).d(this.mSelected.id)) == null || (toOne = itemTypeAccountMapEntity.account) == null || (target = toOne.getTarget()) == null || target.isDelete || target.type == 7) {
            return null;
        }
        if (this.mActivityViewModel.isForInstallment() && target.type != 2) {
            return null;
        }
        List<Long> list = target.books;
        if (list == null || list.contains(Long.valueOf(com.cxincx.jz.core.state.d.s().a().id))) {
            return target;
        }
        return null;
    }

    public void loadRecentUseAccount(MutableLiveData<AccountEntity> mutableLiveData, long j3) {
        QueryBuilder queryBuilderL = com.cxincx.jz.core.db.h.n(AccountEntity.class).l();
        queryBuilderL.equal(AccountEntity_.isDelete, false);
        Property<AccountEntity> property = AccountEntity_.type;
        queryBuilderL.notEqual(property, 7L);
        if (j3 > 0) {
            queryBuilderL.notEqual(AccountEntity_.id, j3);
        }
        if (this.mActivityViewModel.isForInstallment()) {
            queryBuilderL.equal(property, 2L);
        }
        q.a(queryBuilderL, getBookId());
        queryBuilderL.order(AccountEntity_.recentUseData, 1);
        Query queryD = queryBuilderL.build();
        mutableLiveData.setValue((AccountEntity) queryD.findFirst());
        queryD.close();
    }

    public void selectDefaultType(List<ItemTypeEntity> list) {
        if (!k0.a.C(list)) {
            this.mSelected = null;
            return;
        }
        if (this.mDetailType != 0) {
            this.mSelected = list.get(0);
            return;
        }
        int i10 = Calendar.getInstance().get(11);
        if (i10 >= 4 && i10 < 10) {
            this.mSelected = findByName("早餐", list);
            return;
        }
        if (i10 >= 10 && i10 < 15) {
            this.mSelected = findByName("午餐", list);
        } else if (i10 < 15 || i10 >= 21) {
            this.mSelected = findByName("夜宵", list);
        } else {
            this.mSelected = findByName("晚餐", list);
        }
    }

    public int getAccount2Currency() {
        return this.mAccountToEntity.getValue() == null ? com.cxincx.jz.core.state.d.s().a().currency : this.mAccountToEntity.getValue().currency;
    }

    public int getAccountCurrency() {
        if (DetailEntity.w(this.mDetailType)) {
            return this.mAccountEntity.getValue() == null ? com.cxincx.jz.core.state.d.s().a().currency : this.mAccountEntity.getValue().currency;
        }
        return this.mAccountFromEntity.getValue() == null ? com.cxincx.jz.core.state.d.s().a().currency : this.mAccountFromEntity.getValue().currency;
    }

    public MutableLiveData<AccountEntity> getAccountEntity() {
        return this.mAccountEntity;
    }

    public MutableLiveData<AccountEntity> getAccountFromEntity() {
        return this.mAccountFromEntity;
    }

    public int getAccountShowType(boolean z4) {
        if (this.mActivityViewModel.isForInstallment()) {
            return 4;
        }
        ItemTypeEntity itemTypeEntity = this.mSelected;
        if (itemTypeEntity == null) {
            return this.mDetailType == 2 ? 2 : 0;
        }
        int i10 = this.mDetailType;
        if (i10 == 3) {
            if ("借入".equals(itemTypeEntity.name) || "收款".equals(this.mSelected.name)) {
                return z4 ? 1 : 2;
            }
            return !z4 ? 1 : 2;
        }
        if (i10 != 2) {
            return 0;
        }
        if ("信用还款".equals(itemTypeEntity.name)) {
            return z4 ? 5 : 4;
        }
        return 2;
    }

    public MutableLiveData<AccountEntity> getAccountToEntity() {
        return this.mAccountToEntity;
    }

    public long getBookId() {
        return getCommonModelLiveData().getValue().d != null ? getCommonModelLiveData().getValue().d.id : com.cxincx.jz.core.state.d.s().a().id;
    }

    public Date getBorrowDate() {
        return this.mBorrowDate;
    }

    public MutableLiveData<Double> getBudgetLiveData() {
        return this.mBudgetLiveData;
    }

    public int getBxState() {
        return this.mBxState;
    }

    public MutableLiveData<c> getCommonModelLiveData() {
        return this.mActivityViewModel.getCommonModelLiveData();
    }

    public long getCurrentSelectTypeId() {
        ItemTypeEntity itemTypeEntity;
        ToOne<TypeEntity> toOne;
        int i10 = this.mDetailType;
        if ((i10 != 0 && (i10 != 1 || !com.cxincx.jz.core.state.d.Q)) || (itemTypeEntity = this.mSelected) == null || (toOne = itemTypeEntity.type) == null || toOne.getTarget() == null) {
            return -1L;
        }
        return this.mSelected.type.getTarget().id;
    }

    public j getDetailPhotoAutoDeleter() {
        return this.mActivityViewModel.getAutoDeleter();
    }

    public int getDetailType() {
        return this.mDetailType;
    }

    public DetailEntity getEditEntity() {
        return this.mActivityViewModel.getEditEntity();
    }

    public long getEditEntityId() {
        return this.mActivityViewModel.getEditEntity().id;
    }

    public double getHandlingFee() {
        return this.mHandlingFee;
    }

    public long getId() {
        return this.mActivityViewModel.getEditEntity().id;
    }

    public double getInterest() {
        return this.mInterest;
    }

    public MutableLiveData<List<ItemTypeEntity>> getItemTypeList() {
        return this.mItemTypeList;
    }

    public ArrayList<MemberAmountEntity$Item> getMemberAmountItem() {
        List<MemberEntity> value = this.mMemberEntity.getValue();
        if (value == null) {
            return null;
        }
        ArrayList<MemberAmountEntity$Item> arrayList = new ArrayList<>(value.size());
        for (MemberEntity memberEntity : value) {
            MemberAmountEntity$Item memberAmountEntity$Item = new MemberAmountEntity$Item();
            memberAmountEntity$Item.memberId = memberEntity.id;
            memberAmountEntity$Item.amount = memberEntity.amount;
            memberAmountEntity$Item.custom = memberEntity.isCustomAmount;
            arrayList.add(memberAmountEntity$Item);
        }
        return arrayList;
    }

    public MutableLiveData<List<MemberEntity>> getMemberEntity() {
        return this.mMemberEntity;
    }

    public MutableLiveData<List<com.cxincx.jz.detail.selector.e>> getMultiAccountModels() {
        return this.mMultiAccountModels;
    }

    public double getPreferential() {
        return this.mPreferential;
    }

    public double getRefund() {
        return this.mRefund;
    }

    public ArrayList<DetailRefundModel> getRefundList() {
        return this.mRefundList;
    }

    public ItemTypeEntity getSelected() {
        return this.mSelected;
    }

    public ItemTypeEntity getTypeByRemark(String str) {
        if (isEditMode() || this.mSelectTypeFromUser || isCopyMode()) {
            return null;
        }
        return q.t(str, this.mDetailType, getBookId(), (getCommonModelLiveData().getValue() == null || getCommonModelLiveData().getValue().c == null) ? new Date() : getCommonModelLiveData().getValue().c.getTime());
    }

    public boolean hasInitAccount() {
        return (this.mActivityViewModel.getInitAccountEntity() == null || this.mActivityViewModel.getInitAccountEntity2() == null) ? false : true;
    }

    public boolean isCopyMode() {
        return this.mActivityViewModel.isCopyMode();
    }

    public boolean isCycleMode() {
        return this.mActivityViewModel.isForCycle();
    }

    public boolean isEditMode() {
        return this.mActivityViewModel.isEditMode();
    }

    public boolean isFromAuto() {
        return this.mActivityViewModel.isFromAuto();
    }

    public boolean isInstallmentMode() {
        return this.mActivityViewModel.isForInstallment();
    }

    public boolean isNeedShowAllTypeButton() {
        int i10 = this.mDetailType;
        return i10 == 0 || i10 == 1 || i10 == 2;
    }

    public boolean isNotIncludeBudget() {
        return this.mNotIncludeBudget;
    }

    public boolean isNotIncludeSpeedingIncome() {
        return this.mNotIncludeSpeedingIncome;
    }

    public boolean isOutIncludeHandlingFee() {
        return this.mOutIncludeHandlingFee;
    }

    public boolean isPre() {
        return this.mPre;
    }

    public boolean isRefundChanged() {
        if (!DetailEntity.y(this.mDetailType)) {
            return false;
        }
        String strGenRefundString = genRefundString(this.mRefundList);
        j7.c.a(this.mInitRefund);
        j7.c.a(strGenRefundString);
        return !TextUtils.equals(strGenRefundString, this.mInitRefund);
    }

    public boolean isSelectAccountFromUser() {
        return this.mSelectAccountFromUser;
    }

    public boolean isSelectMemberFromUser() {
        return this.mSelectMemberFromUser;
    }

    public boolean isSelectTypeFromUser() {
        return this.mSelectTypeFromUser;
    }

    public boolean isSkipTypeAnim() {
        return this.mSkipTypeAnim;
    }

    /* JADX WARN: Code duplicated, block: B:130:0x0228  */
    /* JADX WARN: Code duplicated, block: B:132:0x0255  */
    /* JADX WARN: Code restructure failed: missing block: B:127:0x0223, code lost:
    
        if (r1.type == 7) goto L114;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    // RECOVERY_MANUAL_loadAccount
    // Recovered from APK Smali; replace only loadAccount() in DetailCreateFragmentViewModel.
    // Verified restoration copied from java-methods/com/cxincx/jz/detail/vm/DetailCreateFragmentViewModel.java; raw DEX member names.
    // Restoration source copied from java-methods/com/cxincx/jz/detail/vm/DetailCreateFragmentViewModel.java; raw DEX member names. See current build validation report.
    public void loadAccount() {
    AccountEntity initAccount = this.mActivityViewModel.getInitAccountEntity();
    AccountEntity initAccount2 = this.mActivityViewModel.getInitAccountEntity2();
    if (DetailEntity.y(this.mDetailType) && initAccount2 != null && initAccount == null) {
        initAccount = initAccount2;
    }

    if (this.mDetailType == 0 || this.mDetailType == 1) {
        if (isEditMode()) {
            DetailEntity edit = this.mActivityViewModel.getEditEntity();
            if (((AccountEntity) edit.account.getTarget()) != null) {
                this.mAccountEntity.setValue(((AccountEntity) edit.account.getTarget()));
            } else if (((AccountEntity) edit.account2.getTarget()) != null) {
                this.mAccountEntity.setValue(((AccountEntity) edit.account2.getTarget()));
            } else {
                loadRecentUseAccount(this.mAccountEntity, 0L);
            }
        } else if (initAccount != null) {
            this.mAccountEntity.setValue(initAccount);
        } else {
            AccountEntity mappedAccount = loadAccountByItemType();
            if (mappedAccount != null) {
                this.mAccountEntity.setValue(mappedAccount);
            } else {
                loadRecentUseAccount(this.mAccountEntity, 0L);
            }
        }
        return;
    }

    if (this.mDetailType == 2) {
        if (isEditMode()) {
            DetailEntity edit = this.mActivityViewModel.getEditEntity();
            if (((AccountEntity) edit.account.getTarget()) != null && ((AccountEntity) edit.account.getTarget()).type != 7) {
                this.mAccountFromEntity.setValue(((AccountEntity) edit.account.getTarget()));
            } else {
                loadRecentUseAccount(this.mAccountFromEntity,
                        ((AccountEntity) edit.account2.getTarget()) == null ? 0L : ((AccountEntity) edit.account2.getTarget()).id);
            }
            if (((AccountEntity) edit.account2.getTarget()) != null && ((AccountEntity) edit.account2.getTarget()).type != 7) {
                this.mAccountToEntity.setValue(((AccountEntity) edit.account2.getTarget()));
            } else {
                loadRecentUseAccount(this.mAccountToEntity,
                        ((AccountEntity) edit.account.getTarget()) == null ? 0L : ((AccountEntity) edit.account.getTarget()).id);
            }
        } else if ((initAccount != null && initAccount.type != 7)
                || (initAccount2 != null && initAccount2.type != 7)) {
            if (initAccount != null && initAccount.type != 7) {
                this.mAccountFromEntity.setValue(initAccount);
            } else {
                loadRecentUseAccount(this.mAccountFromEntity,
                        initAccount2 == null ? 0L : initAccount2.id);
            }
            if (initAccount2 != null && initAccount2.type != 7) {
                this.mAccountToEntity.setValue(initAccount2);
            } else {
                loadRecentUseAccount(this.mAccountToEntity,
                        initAccount == null ? 0L : initAccount.id);
            }
        } else {
            QueryBuilder builder = com.cxincx.jz.core.db.h.n(AccountEntity.class).l();
            builder.equal(AccountEntity_.isDelete, false);
            builder.notEqual(AccountEntity_.type, 7L);
            com.cxincx.jz.core.db.q.a(builder, getBookId());
            builder.order(AccountEntity_.recentUseData, 1);
            Query query = builder.build();
            List<AccountEntity> accounts = query.find(0L, 2L);
            query.close();
            if (accounts.size() > 1) {
                this.mAccountFromEntity.setValue(accounts.get(0));
                this.mAccountToEntity.setValue(accounts.get(1));
            } else if (accounts.size() > 0) {
                this.mAccountFromEntity.setValue(accounts.get(0));
                this.mAccountToEntity.setValue(accounts.get(0));
            } else {
                this.mAccountFromEntity.setValue(null);
                this.mAccountToEntity.setValue(null);
            }
        }
        return;
    }

    String selectedName = this.mSelected == null ? null : this.mSelected.name;
    boolean incoming = "借入".equals(selectedName) || "收款".equals(selectedName);
    AccountEntity regularAccount;
    AccountEntity type7Account;
    if (((AccountEntity) this.mAccountFromEntity.getValue()) != null || ((AccountEntity) this.mAccountToEntity.getValue()) != null) {
        if (((AccountEntity) this.mAccountFromEntity.getValue()) != null
                && ((AccountEntity) this.mAccountFromEntity.getValue()).type == 7) {
            type7Account = ((AccountEntity) this.mAccountFromEntity.getValue());
            regularAccount = ((AccountEntity) this.mAccountToEntity.getValue());
        } else if (((AccountEntity) this.mAccountToEntity.getValue()) != null
                && ((AccountEntity) this.mAccountToEntity.getValue()).type == 7) {
            regularAccount = ((AccountEntity) this.mAccountFromEntity.getValue());
            type7Account = ((AccountEntity) this.mAccountToEntity.getValue());
        } else {
            if (((AccountEntity) this.mAccountFromEntity.getValue()) != null) {
                regularAccount = ((AccountEntity) this.mAccountFromEntity.getValue());
            } else if (((AccountEntity) this.mAccountToEntity.getValue()) != null) {
                regularAccount = ((AccountEntity) this.mAccountToEntity.getValue());
            } else {
                regularAccount = null;
            }
            type7Account = null;
        }
    } else {
        type7Account = null;
        regularAccount = null;
        if (isEditMode()) {
            DetailEntity edit = this.mActivityViewModel.getEditEntity();
            if (((AccountEntity) edit.account.getTarget()) != null && ((AccountEntity) edit.account.getTarget()).type == 7) {
                type7Account = ((AccountEntity) edit.account.getTarget());
            } else if (((AccountEntity) edit.account2.getTarget()) != null && ((AccountEntity) edit.account2.getTarget()).type == 7) {
                type7Account = ((AccountEntity) edit.account2.getTarget());
            }
            if (((AccountEntity) edit.account.getTarget()) != null && ((AccountEntity) edit.account.getTarget()).type != 7) {
                regularAccount = ((AccountEntity) edit.account.getTarget());
            } else if (((AccountEntity) edit.account2.getTarget()) != null && ((AccountEntity) edit.account2.getTarget()).type != 7) {
                regularAccount = ((AccountEntity) edit.account2.getTarget());
            }
        } else {
            if (initAccount != null && initAccount.type == 7) {
                type7Account = initAccount;
            } else {
                regularAccount = initAccount;
            }
            if (initAccount2 != null) {
                if (initAccount2.type == 7) {
                    type7Account = initAccount2;
                } else {
                    regularAccount = initAccount2;
                }
            }
        }
        if (regularAccount == null) {
            QueryBuilder builder = com.cxincx.jz.core.db.h.n(AccountEntity.class).l();
            builder.equal(AccountEntity_.isDelete, false);
            builder.notEqual(AccountEntity_.type, 7L);
            com.cxincx.jz.core.db.q.a(builder, getBookId());
            builder.order(AccountEntity_.recentUseData, 1);
            Query query = builder.build();
            regularAccount = (AccountEntity) query.findFirst();
            query.close();
        }
        if (type7Account == null) {
            QueryBuilder builder = com.cxincx.jz.core.db.h.n(AccountEntity.class).l();
            builder.equal(AccountEntity_.isDelete, false);
            builder.equal(AccountEntity_.type, 7L);
            com.cxincx.jz.core.db.q.a(builder, getBookId());
            builder.order(AccountEntity_.recentUseData, 1);
            Query query = builder.build();
            type7Account = (AccountEntity) query.findFirst();
            query.close();
        }
    }
    if (incoming) {
        this.mAccountFromEntity.setValue(type7Account);
        this.mAccountToEntity.setValue(regularAccount);
    } else {
        this.mAccountFromEntity.setValue(regularAccount);
        this.mAccountToEntity.setValue(type7Account);
    }
}
    public void loadData() {
        com.cxincx.jz.core.db.h.H(new d(0, this));
        loadMembers();
    }

    public void loadMembers() {
        ArrayList arrayList;
        ItemTypeMemberMapEntity itemTypeMemberMapEntity;
        if (DetailEntity.w(this.mDetailType)) {
            if (isEditMode()) {
                this.mMemberEntity.setValue(new ArrayList(this.mActivityViewModel.getEditEntity().members));
                return;
            }
            if (!this.mAutoChangeMember || this.mSelected == null || com.cxincx.jz.core.state.d.s().g(2).hide || (itemTypeMemberMapEntity = (ItemTypeMemberMapEntity) com.cxincx.jz.core.db.h.n(ItemTypeMemberMapEntity.class).d(this.mSelected.id)) == null || !k0.a.C(itemTypeMemberMapEntity.members)) {
                arrayList = null;
            } else {
                arrayList = new ArrayList();
                for (MemberEntity memberEntity : itemTypeMemberMapEntity.members) {
                    if (!memberEntity.isDelete && memberEntity.bookId == getCommonModelLiveData().getValue().d.id) {
                        arrayList.add(memberEntity);
                    }
                }
            }
            if (k0.a.B(arrayList)) {
                arrayList = new ArrayList();
                arrayList.add(com.cxincx.jz.core.db.h.o(getCommonModelLiveData().getValue().d.id));
            }
            this.mMemberEntity.setValue(arrayList);
        }
    }

    public void loadTypeData() {
        ArrayList<ItemTypeEntity> arrayListL = q.l(this.mDetailType, getCommonModelLiveData().getValue().d.id);
        this.mItemTypeList.setValue(arrayListL);
        if (isEditMode() && this.mDetailType == this.mActivityViewModel.getEditEntity().detailType) {
            this.mSelected = this.mActivityViewModel.getEditEntity().itemType.getTarget();
            return;
        }
        if (this.mActivityViewModel.getVoiceResultModel() != null && this.mActivityViewModel.getVoiceResultModel().d == this.mDetailType && this.mActivityViewModel.getVoiceResultModel().c != -1) {
            this.mSelected = (ItemTypeEntity) com.cxincx.jz.core.db.h.n(ItemTypeEntity.class).d(this.mActivityViewModel.getVoiceResultModel().c);
            return;
        }
        if (this.mDetailType == 2 && this.mActivityViewModel.getCreditRepayModel() != null && this.mActivityViewModel.getCreditRepayModel().f1539a == 2) {
            for (ItemTypeEntity itemTypeEntity : arrayListL) {
                if ("信用还款".equals(itemTypeEntity.name)) {
                    this.mSelected = itemTypeEntity;
                    return;
                }
            }
            return;
        }
        if (this.mDetailType == 3 && this.mActivityViewModel.getCreditRepayModel() != null && this.mActivityViewModel.getCreditRepayModel().f1539a == 7) {
            if (this.mActivityViewModel.getCreditRepayModel().f1540b > 0.0d) {
                for (ItemTypeEntity itemTypeEntity2 : arrayListL) {
                    if ("收款".equals(itemTypeEntity2.name)) {
                        this.mSelected = itemTypeEntity2;
                        return;
                    }
                }
                return;
            }
            for (ItemTypeEntity itemTypeEntity3 : arrayListL) {
                if ("还款".equals(itemTypeEntity3.name)) {
                    this.mSelected = itemTypeEntity3;
                    return;
                }
            }
        } else {
            if (this.mSelected == null) {
                selectDefaultType(arrayListL);
            }
        }
    }

    public void reloadTypeData() {
        reloadTypeData(true);
    }

    public void reloadTypeData(boolean z4) {
        ArrayList arrayList = new ArrayList();
        long j3 = getCommonModelLiveData().getValue().d.id;
        int i10 = this.mDetailType;
        int i11 = i10 != 3 ? com.cxincx.jz.core.state.d.f9441a : 4;
        if (i10 != 3) {
            QueryBuilder queryBuilderL = com.cxincx.jz.core.db.h.n(ItemTypeEntity.class).l();
            queryBuilderL.equal(ItemTypeEntity_.detailType, this.mDetailType);
            Property<ItemTypeEntity> property = ItemTypeEntity_.commonlyOrder;
            queryBuilderL.greater(property, 0L);
            queryBuilderL.equal(ItemTypeEntity_.isDelete, false);
            if (j3 > 1) {
                queryBuilderL.equal(ItemTypeEntity_.bookId, j3);
            } else {
                Property<ItemTypeEntity> property2 = ItemTypeEntity_.bookId;
                androidx.appcompat.app.f.z(queryBuilderL, property2, j3, property2);
            }
            queryBuilderL.order(property, 0);
            Query queryD = queryBuilderL.build();
            arrayList.addAll(queryD.find(0L, i11));
            queryD.close();
        }
        int size = i11 - arrayList.size();
        if (size > 0) {
            QueryBuilder queryBuilderL2 = com.cxincx.jz.core.db.h.n(ItemTypeEntity.class).l();
            queryBuilderL2.equal(ItemTypeEntity_.detailType, this.mDetailType);
            Property<ItemTypeEntity> property3 = ItemTypeEntity_.commonlyOrder;
            androidx.appcompat.app.f.z(queryBuilderL2, property3, 0L, property3);
            queryBuilderL2.equal(ItemTypeEntity_.isDelete, false);
            if (j3 > 1) {
                queryBuilderL2.equal(ItemTypeEntity_.bookId, j3);
            } else {
                Property<ItemTypeEntity> property4 = ItemTypeEntity_.bookId;
                androidx.appcompat.app.f.z(queryBuilderL2, property4, j3, property4);
            }
            queryBuilderL2.order(ItemTypeEntity_.useCount, 1);
            Query queryD2 = queryBuilderL2.build();
            arrayList.addAll(queryD2.find(0L, size));
            queryD2.close();
        }
        if (z4 && this.mSelected != null) {
            QueryBuilder queryBuilderL3 = com.cxincx.jz.core.db.h.n(ItemTypeEntity.class).l();
            queryBuilderL3.equal(ItemTypeEntity_.detailType, this.mDetailType);
            queryBuilderL3.equal(ItemTypeEntity_.isDelete, false);
            if (j3 > 1) {
                queryBuilderL3.equal(ItemTypeEntity_.bookId, j3);
            } else {
                Property<ItemTypeEntity> property5 = ItemTypeEntity_.bookId;
                androidx.appcompat.app.f.z(queryBuilderL3, property5, j3, property5);
            }
            Query queryD3 = queryBuilderL3.build();
            List<ItemTypeEntity> listR = queryD3.find();
            queryD3.close();
            for (ItemTypeEntity itemTypeEntity : listR) {
                long j4 = itemTypeEntity.id;
                ItemTypeEntity itemTypeEntity2 = this.mSelected;
                if (j4 == itemTypeEntity2.id || itemTypeEntity2.name.equals(itemTypeEntity.name)) {
                    this.mSelected = itemTypeEntity;
                }
            }
            selectDefaultType(arrayList);
        }
        this.mItemTypeList.setValue(arrayList);
    }

    public void removeType(ItemTypeEntity itemTypeEntity) {
        itemTypeEntity.useCount = -1L;
        itemTypeEntity.commonlyOrder = 0L;
        com.cxincx.jz.core.db.h.n(ItemTypeEntity.class).j(itemTypeEntity);
        reloadTypeData(false);
    }

    public void restart(DetailRestartConfig detailRestartConfig) {
        setInterest(0.0d);
        setRefund(null);
        setHandlingFee(0.0d);
        setOutIncludeHandlingFee(true);
        setPreferential(0.0d);
        if (getBxState() == 2) {
            setBxState(0);
        }
        List<MemberEntity> value = this.mMemberEntity.getValue();
        if (detailRestartConfig.clearMember) {
            if (value != null) {
                value.clear();
                value.add(com.cxincx.jz.core.db.h.o(getBookId()));
            }
        } else if (value != null) {
            for (MemberEntity memberEntity : value) {
                memberEntity.isCustomAmount = false;
                memberEntity.amount = 0.0d;
            }
        }
        this.mMemberEntity.setValue(value);
    }

    public DetailEntity save() {
        DetailEntity detailEntity;
        ItemTypeEntity itemTypeEntity;
        if (isEditMode()) {
            detailEntity = this.mActivityViewModel.getEditEntity();
        } else {
            detailEntity = new DetailEntity();
            if (this.mActivityViewModel.getVoiceResultModel() != null) {
                detailEntity.from = 1;
            } else {
                detailEntity.from = 0;
            }
        }
        detailEntity.detailType = this.mDetailType;
        detailEntity.itemType.setTarget(this.mSelected);
        ItemTypeEntity itemTypeEntity2 = this.mSelected;
        if (itemTypeEntity2 != null) {
            detailEntity.type.setTarget(itemTypeEntity2.type.getTarget());
        } else {
            detailEntity.type.setTarget(null);
        }
        detailEntity.members.clear();
        detailEntity.memberAmount = null;
        if (DetailEntity.w(this.mDetailType)) {
            detailEntity.account.setTarget(this.mAccountEntity.getValue());
            detailEntity.account2.setTarget(null);
            detailEntity.members.addAll(this.mMemberEntity.getValue());
            detailEntity.E();
        } else {
            detailEntity.account.setTarget(this.mAccountFromEntity.getValue());
            detailEntity.account2.setTarget(this.mAccountToEntity.getValue());
        }
        int i10 = this.mDetailType;
        if (i10 == 0) {
            detailEntity.preferentialAmount = this.mPreferential;
            detailEntity.bx = this.mBxState;
        } else {
            detailEntity.preferentialAmount = 0.0d;
        }
        if (i10 == 1) {
            int i11 = this.mBxState;
            if (i11 == 2) {
                detailEntity.bx = i11;
            } else {
                detailEntity.bx = 0;
            }
        }
        if (DetailEntity.y(i10)) {
            detailEntity.refundCurrencyAmount = com.cxincx.jz.core.util.d.A(this.mRefund);
            detailEntity.refundAmount = com.cxincx.jz.core.util.d.A(this.mRefund2BaseCurrency);
            detailEntity.refundList = this.mRefundList;
            detailEntity.isReimbursement = this.mNotIncludeBudget;
            detailEntity.isNotInclude = this.mNotIncludeSpeedingIncome;
            detailEntity.isPre = this.mPre;
        } else {
            detailEntity.refundAmount = 0.0d;
            detailEntity.refundList = null;
            detailEntity.isReimbursement = false;
            detailEntity.isNotInclude = false;
            detailEntity.bx = 0;
            detailEntity.isPre = false;
        }
        if (detailEntity.bx != 1) {
            detailEntity.bxCurrencyAmount = 0.0d;
            detailEntity.bxAmount = 0.0d;
        }
        int i12 = detailEntity.detailType;
        if (i12 != 0 && detailEntity.installment > 0) {
            detailEntity.installment = 0;
            detailEntity.cycleId = 0L;
            detailEntity.from = 0;
        }
        if (i12 != 3 || (itemTypeEntity = this.mSelected) == null || itemTypeEntity.g()) {
            detailEntity.borrowDate = null;
        } else {
            detailEntity.borrowDate = this.mBorrowDate;
        }
        List<com.cxincx.jz.detail.selector.e> value = this.mMultiAccountModels.getValue();
        detailEntity.multiAccounts = value;
        if (value != null) {
            detailEntity.refundAmount = 0.0d;
            detailEntity.refundList = null;
        }
        return detailEntity;
    }

    public void setActivityViewModel(DetailCreateActivityViewModel detailCreateActivityViewModel) {
        this.mActivityViewModel = detailCreateActivityViewModel;
    }
    public void setArguments(@NonNull Bundle bundle) {
        this.mDetailType = bundle.getInt(DetailCreateFragment.KEY_TYPE);
        if (!isEditMode()) {
            this.mAutoChangeAccount = AppConfigEntity.a("change_account_by_type", true);
            if (DetailEntity.y(this.mDetailType)) {
                this.mAutoChangeMember = AppConfigEntity.a("change_member_by_type", true);
            }
        }
        if (!isEditMode()) {
            if (this.mDetailType == 0 && this.mActivityViewModel.isInitBx()) {
                this.mBxState = 1;
                return;
            } else {
                if (DetailEntity.y(this.mDetailType)) {
                    if (this.mActivityViewModel.isInitPreIncome() || this.mActivityViewModel.isInitPreSpeeding()) {
                        this.mPre = true;
                        return;
                    }
                    return;
                }
                return;
            }
        }
        DetailEntity editEntity = this.mActivityViewModel.getEditEntity();
        if (!DetailEntity.y(this.mDetailType)) {
            if (isFromAuto() && this.mActivityViewModel.getAutoParams() != null) {
                int i10 = this.mDetailType;
                if (i10 == 2) {
                    this.mHandlingFee = this.mActivityViewModel.getAutoParams().f1587a;
                    this.mOutIncludeHandlingFee = this.mActivityViewModel.getAutoParams().f1588b;
                } else if (i10 == 3) {
                    this.mInterest = this.mActivityViewModel.getAutoParams().c;
                }
            } else if (isCycleMode() && this.mActivityViewModel.getCycleDetailModel() != null) {
                int i11 = this.mDetailType;
                if (i11 == 2) {
                    this.mHandlingFee = this.mActivityViewModel.getCycleDetailModel().f2207n;
                    this.mOutIncludeHandlingFee = this.mActivityViewModel.getCycleDetailModel().f2208o;
                } else if (i11 == 3) {
                    this.mInterest = this.mActivityViewModel.getCycleDetailModel().f2211r;
                }
            }
            if (this.mDetailType == 3) {
                this.mBorrowDate = editEntity.borrowDate;
                return;
            }
            return;
        }
        this.mBxState = editEntity.bx;
        this.mNotIncludeBudget = editEntity.isReimbursement;
        this.mNotIncludeSpeedingIncome = editEntity.isNotInclude;
        this.mPre = editEntity.isPre;
        double dM = editEntity.m();
        this.mRefund = dM;
        this.mRefund2BaseCurrency = editEntity.refundAmount;
        if (dM > 0.0d) {
            List<DetailEntity> listA = q.A(editEntity.id, false);
            if (k0.a.C(listA)) {
                this.mRefundList = new ArrayList<>();
                for (DetailEntity detailEntity : listA) {
                    DetailRefundModel detailRefundModel = new DetailRefundModel();
                    detailRefundModel.f1567b = Math.abs(detailEntity.h());
                    detailRefundModel.f1571i = Math.abs(detailEntity.accountAmount);
                    detailRefundModel.f1572j = Math.abs(detailEntity.amount);
                    detailRefundModel.c = detailEntity.time.getTime();
                    detailRefundModel.f1568e = detailEntity.remark;
                    detailRefundModel.d = detailEntity.account.getTargetId();
                    detailRefundModel.f1566a = (editEntity.h() - editEntity.m()) + detailRefundModel.f1567b;
                    detailRefundModel.f1569f = detailEntity.currency;
                    this.mRefundList.add(detailRefundModel);
                }
                this.mInitRefund = genRefundString(this.mRefundList);
            }
        }
        if (this.mDetailType == 0) {
            this.mPreferential = editEntity.preferentialAmount;
        }
    }

    public void setBorrowDate(Date date) {
        this.mBorrowDate = date;
    }

    public void setBxState(int i10) {
        this.mBxState = i10;
    }

    public void setHandlingFee(double d) {
        this.mHandlingFee = d;
    }

    public void setInterest(double d) {
        this.mInterest = d;
    }

    public void setNotIncludeBudget(boolean z4) {
        this.mNotIncludeBudget = z4;
    }

    public void setNotIncludeSpeedingIncome(boolean z4) {
        this.mNotIncludeSpeedingIncome = z4;
    }

    public void setOutIncludeHandlingFee(boolean z4) {
        this.mOutIncludeHandlingFee = z4;
    }

    public void setPre(boolean z4) {
        this.mPre = z4;
    }

    public void setPreferential(double d) {
        this.mPreferential = d;
    }

    public void setRefund(ArrayList<DetailRefundModel> arrayList) {
        this.mRefundList = arrayList;
        this.mRefund = 0.0d;
        this.mRefund2BaseCurrency = 0.0d;
        if (k0.a.B(arrayList)) {
            return;
        }
        for (DetailRefundModel detailRefundModel : arrayList) {
            this.mRefund += detailRefundModel.f1567b;
            this.mRefund2BaseCurrency += detailRefundModel.f1572j;
        }
    }

    public void setSelectAccountFromUser(boolean z4) {
        this.mSelectAccountFromUser = z4;
    }

    public void setSelectMemberFromUser(boolean z4) {
        this.mSelectMemberFromUser = z4;
    }

    public void setSelectTypeFromUser(boolean z4) {
        this.mSelectTypeFromUser = z4;
    }

    public void setSelected(ItemTypeEntity itemTypeEntity) {
        this.mSelected = itemTypeEntity;
        int i10 = this.mDetailType;
        if (i10 == 3) {
            loadAccount();
            return;
        }
        if (i10 != 2 || itemTypeEntity == null || !"信用还款".equals(itemTypeEntity.name) || this.mAccountToEntity.getValue() == null || this.mAccountToEntity.getValue().type == 2 || this.mAccountFromEntity.getValue() == null || this.mAccountFromEntity.getValue().type != 2) {
            return;
        }
        swapAccount();
    }

    public void setSkipTypeAnim(boolean z4) {
        this.mSkipTypeAnim = z4;
    }

    public void swapAccount() {
        AccountEntity value = getAccountFromEntity().getValue();
        getAccountFromEntity().setValue(getAccountToEntity().getValue());
        getAccountToEntity().setValue(value);
    }

    public void updateRefundCurrency(int i10) {
        if (this.mDetailType == 0 && k0.a.C(this.mRefundList)) {
            Iterator<DetailRefundModel> it = this.mRefundList.iterator();
            while (it.hasNext()) {
                it.next().f1569f = i10;
            }
        }
    }

    public boolean verifyVip(XXBaseActivity<?> xXBaseActivity) {
        if (!o1.a.f7875i && !isEditMode()) {
            int i10 = this.mDetailType;
            if (i10 == 0) {
                if (this.mBxState == 1 && !s5.a.b()) {
                    FreeEditionInfo.showDialog(xXBaseActivity, 2);
                    return false;
                }
                if (this.mPre && com.cxincx.jz.core.state.d.s().pc >= s5.a.k()) {
                    FreeEditionInfo.showDialog(xXBaseActivity, 31);
                    return false;
                }
            } else if (i10 == 1 && this.mPre && com.cxincx.jz.core.state.d.s().pc >= s5.a.k()) {
                FreeEditionInfo.showDialog(xXBaseActivity, 22);
                return false;
            }
            if (k0.a.C(getCommonModelLiveData().getValue().f1577e) && !s5.a.c()) {
                FreeEditionInfo.showDialog(xXBaseActivity, 13);
                return false;
            }
            if (getCommonModelLiveData().getValue().b() != CurrencyEntity.RMB.id && com.cxincx.jz.core.state.d.s().cc >= s5.a.m()) {
                FreeEditionInfo.showDialog(xXBaseActivity, 23);
                return false;
            }
        }
        return true;
    }
}
