package com.cxincx.jz.detail.vm;

import android.os.Bundle;
import androidx.annotation.NonNull;
import com.cxincx.base.activity.BaseViewModel;
import com.cxincx.jz.entity.AccountEntity;
import com.cxincx.jz.entity.DetailEntity;
import com.cxincx.jz.entity.ItemTypeEntity;
import com.cxincx.jz.entity.MemberEntity;
import com.cxincx.jz.entity.ShopEntity;
import com.cxincx.jz.entity.TagEntity;
import com.cxincx.jz.entity.TypeEntity;
import com.cxincx.jz.widget.appwidget.AppWidget;
import io.objectbox.relation.ToOne;
import java.util.Calendar;
import java.util.Collection;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class DetailBatchEditViewModel extends BaseViewModel {
    public AccountEntity mAccountEntity;
    public AccountEntity mAccountEntity2;
    public boolean mAddMember;
    public boolean mAddRemark;
    public String mAddRemarkStr;
    public boolean mAddTag;
    public boolean mClearShop;
    public Calendar mDate;
    public int mDetailType;
    public long[] mIds;
    public ItemTypeEntity mItemTypeEntity;
    public List<MemberEntity> mMemberEntityList;
    public String mRemark;
    public boolean mReplaceMember;
    public List<MemberEntity> mReplaceMemberFrom;
    public List<MemberEntity> mReplaceMemberTo;
    public boolean mReplaceRemark;
    public String mReplaceRemarkFrom;
    public String mReplaceRemarkTo;
    public boolean mReplaceTag;
    public List<TagEntity> mReplaceTagFrom;
    public List<TagEntity> mReplaceTagTo;
    public ShopEntity mShopEntity;
    public List<TagEntity> mTagEntityList;
    public Calendar mTime;
    public int mBudget = -1;
    public int mIncludeSpeeding = -1;
    public int mBx = -1;
    public int mRefund = -1;
    public int mCurrency = -1;

    public static String getSelectSumAmount(Collection<DetailEntity> collection) {
        double dAbs = 0.0d;
        if (collection == null || collection.isEmpty()) {
            return com.cxincx.jz.utils.b.e(0.0d);
        }
        for (DetailEntity detailEntity : collection) {
            double d = detailEntity.memberSumAmount;
            if (d == -1.0d) {
                d = detailEntity.amount - detailEntity.refundAmount;
            }
            dAbs += Math.abs(d);
        }
        return com.cxincx.jz.utils.b.e(dAbs);
    }

    public AccountEntity getAccountEntity() {
        return this.mAccountEntity;
    }

    public AccountEntity getAccountEntity2() {
        return this.mAccountEntity2;
    }

    public String getAddRemarkStr() {
        String str = this.mAddRemarkStr;
        return str == null ? "" : str;
    }

    public int getBudget() {
        return this.mBudget;
    }

    public int getBx() {
        return this.mBx;
    }

    public int getCurrency() {
        return this.mCurrency;
    }

    public long getCurrentSelectTypeId() {
        ItemTypeEntity itemTypeEntity;
        ToOne<TypeEntity> toOne;
        if (this.mDetailType != 0 || (itemTypeEntity = this.mItemTypeEntity) == null || (toOne = itemTypeEntity.type) == null || toOne.getTarget() == null) {
            return -1L;
        }
        return this.mItemTypeEntity.type.getTarget().id;
    }

    public Calendar getDate() {
        return this.mDate;
    }

    public int getDetailType() {
        return this.mDetailType;
    }

    public long[] getIds() {
        return this.mIds;
    }

    public int getIncludeSpeeding() {
        return this.mIncludeSpeeding;
    }

    public ItemTypeEntity getItemTypeEntity() {
        return this.mItemTypeEntity;
    }

    public List<MemberEntity> getMemberEntityList() {
        return this.mMemberEntityList;
    }

    public int getRefund() {
        return this.mRefund;
    }

    public String getRemark() {
        return this.mRemark;
    }

    public List<MemberEntity> getReplaceMemberFrom() {
        return this.mReplaceMemberFrom;
    }

    public List<MemberEntity> getReplaceMemberTo() {
        return this.mReplaceMemberTo;
    }

    public String getReplaceRemarkFrom() {
        return this.mReplaceRemarkFrom;
    }

    public String getReplaceRemarkTo() {
        return this.mReplaceRemarkTo;
    }

    public List<TagEntity> getReplaceTagFrom() {
        return this.mReplaceTagFrom;
    }

    public List<TagEntity> getReplaceTagTo() {
        return this.mReplaceTagTo;
    }

    public ShopEntity getShopEntity() {
        return this.mShopEntity;
    }

    public List<TagEntity> getTagEntityList() {
        return this.mTagEntityList;
    }

    public Calendar getTime() {
        return this.mTime;
    }

    public boolean isAddMember() {
        return this.mAddMember;
    }

    public boolean isAddRemark() {
        return this.mAddRemark;
    }

    public boolean isAddTag() {
        return this.mAddTag;
    }

    public boolean isChanged() {
        return (this.mDate == null && this.mItemTypeEntity == null && this.mAccountEntity == null && this.mAccountEntity2 == null && !k0.a.C(this.mMemberEntityList) && this.mBudget == -1 && this.mIncludeSpeeding == -1 && this.mBx == -1 && this.mRefund == -1 && this.mRemark == null && this.mCurrency == -1 && this.mShopEntity == null && this.mTime == null && this.mTagEntityList == null && !this.mClearShop && !this.mReplaceTag && !this.mReplaceMember && !this.mReplaceRemark && !this.mAddRemark) ? false : true;
    }

    public boolean isClearShop() {
        return this.mClearShop;
    }

    public boolean isReplaceMember() {
        return this.mReplaceMember;
    }

    public boolean isReplaceRemark() {
        return this.mReplaceRemark;
    }

    public boolean isReplaceTag() {
        return this.mReplaceTag;
    }
    public void loadData() {
    }

    public void reset() {
        this.mDate = null;
        this.mTime = null;
        this.mItemTypeEntity = null;
        this.mAccountEntity = null;
        this.mAccountEntity2 = null;
        this.mMemberEntityList = null;
        this.mTagEntityList = null;
        this.mShopEntity = null;
        this.mIncludeSpeeding = -1;
        this.mCurrency = -1;
        this.mRefund = -1;
        this.mBx = -1;
        this.mBudget = -1;
        this.mRemark = null;
        this.mClearShop = false;
        this.mAddRemark = false;
        this.mReplaceTag = false;
        this.mReplaceMember = false;
        this.mReplaceRemark = false;
        this.mReplaceTagTo = null;
        this.mReplaceTagFrom = null;
        this.mReplaceMemberTo = null;
        this.mReplaceMemberFrom = null;
        this.mAddRemarkStr = null;
        this.mReplaceRemarkTo = null;
        this.mReplaceRemarkFrom = null;
    }

    public boolean save() {
        boolean[] zArr = {false};
        com.cxincx.jz.core.db.h.I(new a8.e(11, this, zArr));
        if (zArr[0]) {
            da.e.b().e(new k3.g(4));
            AppWidget.b();
        }
        return zArr[0];
    }

    public void setAccountEntity(AccountEntity accountEntity) {
        this.mAccountEntity = accountEntity;
    }

    public void setAccountEntity2(AccountEntity accountEntity) {
        this.mAccountEntity2 = accountEntity;
    }

    public void setAddMember(boolean z4) {
        this.mAddMember = z4;
    }

    public void setAddRemark(boolean z4) {
        this.mAddRemark = z4;
    }

    public void setAddRemarkStr(String str) {
        this.mAddRemarkStr = str;
    }

    public void setAddTag(boolean z4) {
        this.mAddTag = z4;
    }
    public void setArguments(@NonNull Bundle bundle) {
        this.mDetailType = bundle.getInt("init");
        this.mIds = bundle.getLongArray("init2");
    }

    public void setBudget(int i10) {
        this.mBudget = i10;
    }

    public void setBx(int i10) {
        this.mBx = i10;
    }

    public void setClearShop(boolean z4) {
        this.mClearShop = z4;
    }

    public void setCurrency(int i10) {
        this.mCurrency = i10;
    }

    public void setDate(Calendar calendar) {
        this.mDate = calendar;
    }

    public void setIncludeSpeeding(int i10) {
        this.mIncludeSpeeding = i10;
    }

    public void setItemTypeEntity(ItemTypeEntity itemTypeEntity) {
        this.mItemTypeEntity = itemTypeEntity;
    }

    public void setMemberEntityList(List<MemberEntity> list) {
        this.mMemberEntityList = list;
    }

    public void setRefund(int i10) {
        this.mRefund = i10;
    }

    public void setRemark(String str) {
        this.mRemark = str;
    }

    public void setReplaceMember(boolean z4) {
        this.mReplaceMember = z4;
    }

    public void setReplaceMemberFrom(List<MemberEntity> list) {
        this.mReplaceMemberFrom = list;
    }

    public void setReplaceMemberTo(List<MemberEntity> list) {
        this.mReplaceMemberTo = list;
    }

    public void setReplaceRemark(boolean z4) {
        this.mReplaceRemark = z4;
    }

    public void setReplaceRemarkFrom(String str) {
        this.mReplaceRemarkFrom = str;
    }

    public void setReplaceRemarkTo(String str) {
        this.mReplaceRemarkTo = str;
    }

    public void setReplaceTag(boolean z4) {
        this.mReplaceTag = z4;
    }

    public void setReplaceTagFrom(List<TagEntity> list) {
        this.mReplaceTagFrom = list;
    }

    public void setReplaceTagTo(List<TagEntity> list) {
        this.mReplaceTagTo = list;
    }

    public void setShopEntity(ShopEntity shopEntity) {
        this.mShopEntity = shopEntity;
    }

    public void setTagEntityList(List<TagEntity> list) {
        this.mTagEntityList = list;
    }

    public void setTime(Calendar calendar) {
        this.mTime = calendar;
    }
}
