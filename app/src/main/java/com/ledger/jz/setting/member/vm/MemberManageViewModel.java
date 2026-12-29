package com.ledger.jz.setting.member.vm;

import com.ledger.jz.setting.auto.billparser.d;
import android.os.Bundle;
import androidx.annotation.NonNull;
import com.ledger.jz.core.db.h;
import com.ledger.jz.core.db.q;
import com.ledger.jz.entity.MemberAmountEntity$Item;
import com.ledger.jz.entity.MemberEntity;
import com.ledger.jz.entity.MemberEntity_;
import com.ledger.jz.setting.base.BaseManageViewModel;
import com.ledger.jz.setting.base.i;
import io.objectbox.query.Query;
import io.objectbox.query.QueryBuilder;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import k0.a;
import t0.c;

/* JADX INFO: loaded from: classes3.dex */
public class MemberManageViewModel extends BaseManageViewModel<i, MemberEntity> {
    public List<MemberAmountEntity$Item> mAmountItems;
    public double mDisplaySumAmount;
    public boolean mFromApp;
    public List<MemberEntity> mSelected;
    public boolean mSingleMode = true;
    public double mSumAmount;
    public void copyToOtherBook(Collection<MemberEntity> collection, long j3) {
        c.d(collection, j3, true);
    }

    public void deleteType(MemberEntity memberEntity) {
        memberEntity.isDelete = true;
        h.n(MemberEntity.class).j(memberEntity);
    }

    public double getDisplaySumAmount() {
        return this.mDisplaySumAmount;
    }

    public ArrayList<MemberAmountEntity$Item> getSelectedItems() {
        if (this.mSelected == null || this.mChildLiveData.getValue() == null) {
            return null;
        }
        ArrayList<MemberAmountEntity$Item> arrayList = new ArrayList<>(this.mSelected.size());
        for (MemberEntity memberEntity : (List<MemberEntity>) this.mChildLiveData.getValue()) {
            if (this.mSelected.contains(memberEntity)) {
                MemberAmountEntity$Item memberAmountEntity$Item = new MemberAmountEntity$Item();
                memberAmountEntity$Item.custom = memberEntity.isCustomAmount;
                memberAmountEntity$Item.amount = memberEntity.amount;
                memberAmountEntity$Item.memberId = memberEntity.id;
                arrayList.add(memberAmountEntity$Item);
            }
        }
        return arrayList;
    }
    public boolean hasGroup() {
        return false;
    }

    public boolean isFromApp() {
        return this.mFromApp;
    }

    public boolean isSelectedForAmount(MemberEntity memberEntity) {
        List<MemberEntity> list = this.mSelected;
        return list != null && list.contains(memberEntity);
    }

    public boolean isSingleMode() {
        return this.mSingleMode;
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    public void loadData() {
        com.ledger.jz.core.util.i.i();
        QueryBuilder queryBuilderL = h.n(MemberEntity.class).l();
        queryBuilderL.equal(MemberEntity_.bookId, this.mBookId);
        queryBuilderL.equal(MemberEntity_.isDelete, false);
        queryBuilderL.order(MemberEntity_.order, 0);
        Query queryD = queryBuilderL.build();
        List<MemberEntity> listR = queryD.find();
        queryD.close();
        if (a.C(this.mAmountItems)) {
            for (MemberEntity memberEntity : listR) {
                for (MemberAmountEntity$Item memberAmountEntity$Item : this.mAmountItems) {
                    if (memberAmountEntity$Item.memberId == memberEntity.id) {
                        memberEntity.isCustomAmount = memberAmountEntity$Item.custom;
                        memberEntity.amount = memberAmountEntity$Item.amount;
                        break;
                    }
                }
            }
        }
        if (a.C(listR)) {
            Collections.sort(listR);
        }
        updateMemberAmount(listR);
        this.mChildLiveData.setValue(listR);
    }

    /* JADX DEBUG: Method merged with bridge method: moveDetail(Lcom/ledger/jz/setting/base/h;Lcom/ledger/jz/setting/base/h;Z)V */
    public void moveDetail(MemberEntity memberEntity, MemberEntity memberEntity2, boolean z4) {
        h.I(new d(this, memberEntity, memberEntity2, z4, 6));
    }
    public List<MemberEntity> searchKeyword(String str) {
        QueryBuilder queryBuilderL = h.n(MemberEntity.class).l();
        queryBuilderL.equal(MemberEntity_.isDelete, false);
        queryBuilderL.equal(MemberEntity_.bookId, com.ledger.jz.core.state.d.c());
        queryBuilderL.contains(MemberEntity_.name, str, QueryBuilder.StringOrder.CASE_INSENSITIVE);
        queryBuilderL.order(MemberEntity_.order, 0);
        Query queryD = queryBuilderL.build();
        List<MemberEntity> listR = queryD.find();
        queryD.close();
        if (a.C(listR)) {
            Collections.sort(listR);
        }
        return listR;
    }

    public void selectAllForAmount() {
        if (this.mSelected == null) {
            this.mSelected = new ArrayList();
        }
        List list = (List) this.mChildLiveData.getValue();
        if (a.C(list)) {
            this.mSelected.clear();
            this.mSelected.addAll(list);
        }
        updateMemberAmount();
    }

    public void selectForAmount(MemberEntity memberEntity) {
        if (this.mSelected == null) {
            this.mSelected = new ArrayList();
        }
        if (this.mSelected.contains(memberEntity)) {
            this.mSelected.remove(memberEntity);
        } else {
            this.mSelected.add(memberEntity);
        }
        updateMemberAmount();
    }

    public void selectNoneForAmount() {
        List<MemberEntity> list = this.mSelected;
        if (list == null) {
            this.mSelected = new ArrayList();
        } else {
            list.clear();
        }
        updateMemberAmount();
    }

    public void selectSingleForAmount(MemberEntity memberEntity) {
        if (this.mSelected == null) {
            this.mSelected = new ArrayList();
        }
        this.mSelected.clear();
        this.mSelected.add(memberEntity);
        updateMemberAmount();
    }
    public void setArguments(@NonNull Bundle bundle) {
        super.setArguments(bundle);
        boolean z4 = bundle.getBoolean("init", false);
        this.mFromApp = bundle.getBoolean("init3", true);
        if (z4) {
            return;
        }
        this.mAmountItems = bundle.getParcelableArrayList("init2");
        double d = bundle.getDouble("init4", 0.0d);
        this.mDisplaySumAmount = d;
        this.mSumAmount = d;
        ArrayList arrayListX = q.x(this.mAmountItems);
        this.mSelected = arrayListX;
        this.mSingleMode = arrayListX.size() < 2;
    }

    public void setDefault(MemberEntity memberEntity) {
        List list = (List) this.mChildLiveData.getValue();
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                ((MemberEntity) it.next()).isDefault = false;
            }
        }
        h.I(new a8.c(4, memberEntity));
    }

    public void setSingleMode(boolean z4) {
        this.mSingleMode = z4;
    }
    public void updateChildToDB(Collection<MemberEntity> collection) {
        h.n(MemberEntity.class).k(collection);
    }

    public void updateMemberAmount() {
        updateMemberAmount((List) this.mChildLiveData.getValue());
    }

    public void updateMemberAmount(List<MemberEntity> list) {
        int size;
        if (this.mSelected == null || list == null) {
            return;
        }
        ArrayList<MemberEntity> arrayList = new ArrayList(this.mSelected.size());
        for (MemberEntity memberEntity : list) {
            if (this.mSelected.contains(memberEntity)) {
                arrayList.add(memberEntity);
            }
        }
        int i10 = 0;
        double d = 0.0d;
        for (MemberEntity memberEntity2 : arrayList) {
            if (memberEntity2.isCustomAmount) {
                d += memberEntity2.amount;
                i10++;
            }
        }
        double dA = com.ledger.jz.core.util.d.A(this.mSumAmount - d);
        if (dA > 0.0d && (size = arrayList.size() - i10) > 0) {
            double d7 = size;
            double d10 = dA / d7;
            double dA2 = d10 <= 0.009d ? 0.0d : com.ledger.jz.core.util.d.A(d10);
            for (MemberEntity memberEntity3 : arrayList) {
                if (!memberEntity3.isCustomAmount) {
                    memberEntity3.amount = dA2;
                }
            }
            double dA3 = com.ledger.jz.core.util.d.A(dA - (dA2 * d7));
            if (dA3 != 0.0d) {
                for (MemberEntity memberEntity4 : arrayList) {
                    if (!memberEntity4.isCustomAmount) {
                        memberEntity4.amount = Math.max(0.0d, com.ledger.jz.core.util.d.A(dA3 + memberEntity4.amount));
                        break;
                    }
                }
            }
        }
        this.mDisplaySumAmount = 0.0d;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            this.mDisplaySumAmount += ((MemberEntity) it.next()).amount;
        }
    }
}
