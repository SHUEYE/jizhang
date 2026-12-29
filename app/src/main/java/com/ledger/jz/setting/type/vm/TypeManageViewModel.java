package com.ledger.jz.setting.type.vm;

import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.appcompat.app.f;
import com.ledger.jz.core.db.h;
import com.ledger.jz.core.db.q;
import com.ledger.jz.entity.ItemTypeEntity;
import com.ledger.jz.entity.ItemTypeEntity_;
import com.ledger.jz.entity.TypeEntity;
import com.ledger.jz.entity.TypeEntity_;
import com.ledger.jz.setting.base.BaseManageViewModel;
import com.ledger.jz.setting.recycle.j;
import com.hjq.toast.Toaster;
import da.e;
import io.objectbox.Property;
import io.objectbox.query.Query;
import io.objectbox.query.QueryBuilder;
import j7.c;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import k0.a;
import k3.g;
import com.ledger.jz.core.state.d;

/* JADX INFO: loaded from: classes3.dex */
public class TypeManageViewModel extends BaseManageViewModel<TypeEntity, ItemTypeEntity> {
    public int mDetailType;
    public boolean mEditChanged = false;
    public int mCurrentGroupPosition = 0;
    public long mInitTypeId = -1;

    public void deleteAllType() {
        QueryBuilder queryBuilderL = h.n(TypeEntity.class).l();
        queryBuilderL.equal(TypeEntity_.isDelete, false);
        queryBuilderL.equal(TypeEntity_.detailType, this.mDetailType);
        long j3 = this.mBookId;
        if (j3 > 1) {
            queryBuilderL.equal(TypeEntity_.bookId, j3);
        } else {
            Property<TypeEntity> property = TypeEntity_.bookId;
            f.z(queryBuilderL, property, j3, property);
        }
        Query queryD = queryBuilderL.build();
        List listR = queryD.find();
        queryD.close();
        Iterator it = listR.iterator();
        while (it.hasNext()) {
            ((TypeEntity) it.next()).isDelete = true;
        }
        h.n(TypeEntity.class).k(listR);
        QueryBuilder queryBuilderL2 = h.n(ItemTypeEntity.class).l();
        queryBuilderL2.equal(ItemTypeEntity_.isDelete, false);
        queryBuilderL2.equal(ItemTypeEntity_.detailType, this.mDetailType);
        long j4 = this.mBookId;
        if (j4 > 1) {
            queryBuilderL2.equal(ItemTypeEntity_.bookId, j4);
        } else {
            Property<ItemTypeEntity> property2 = ItemTypeEntity_.bookId;
            f.z(queryBuilderL2, property2, j4, property2);
        }
        Query queryD2 = queryBuilderL2.build();
        List listR2 = queryD2.find();
        queryD2.close();
        Iterator it2 = listR2.iterator();
        while (it2.hasNext()) {
            ((ItemTypeEntity) it2.next()).isDelete = true;
        }
        h.n(ItemTypeEntity.class).k(listR2);
    }

    public static boolean hasBigType(int i10) {
        return i10 == 0 || (i10 == 1 && d.Q);
    }

    public static boolean isOnlyEditIcon(int i10) {
        return i10 == 3 || i10 == 4;
    }

    public static boolean isOnlyEditIcon(ItemTypeEntity itemTypeEntity) {
        if (itemTypeEntity == null) {
            return false;
        }
        if (isOnlyEditIcon(itemTypeEntity.detailType)) {
            return true;
        }
        if (itemTypeEntity.detailType == 2) {
            return itemTypeEntity.name.equals("账户互转") || itemTypeEntity.name.equals("信用还款");
        }
        return false;
    }
    public void copyToOtherBook(Collection<ItemTypeEntity> collection, long j3) {
        HashSet<TypeEntity> hashSet = new HashSet();
        Iterator<ItemTypeEntity> it = collection.iterator();
        while (it.hasNext()) {
            hashSet.add(it.next().type.getTarget());
        }
        c.a("copyToOtherBook group size:" + hashSet.size());
        ArrayList arrayList = new ArrayList();
        for (TypeEntity typeEntity : hashSet) {
            TypeEntity typeEntityClone = typeEntity.clone();
            TypeEntity typeEntityN = q.N(j3, typeEntity.detailType, typeEntity.name, false);
            if (typeEntityN != null) {
                typeEntityClone.id = typeEntityN.id;
            }
            typeEntityClone.bookId = j3;
            arrayList.add(typeEntityClone);
        }
        h.n(TypeEntity.class).k(arrayList);
        ArrayList arrayList2 = new ArrayList();
        for (ItemTypeEntity itemTypeEntity : collection) {
            ItemTypeEntity itemTypeEntityClone = itemTypeEntity.clone();
            long j4 = j3;
            ItemTypeEntity itemTypeEntityU = q.u(itemTypeEntity.name, itemTypeEntity.detailType, false, j4, itemTypeEntity.type.getTarget().name);
            if (itemTypeEntityU != null) {
                itemTypeEntityClone.id = itemTypeEntityU.id;
            }
            itemTypeEntityClone.bookId = j4;
            itemTypeEntityClone.type.setTarget(q.N(j4, itemTypeEntity.detailType, itemTypeEntity.type.getTarget().name, true));
            arrayList2.add(itemTypeEntityClone);
            j3 = j4;
        }
        updateChildToDB(arrayList2);
    }
    public void deleteAll() {
        HashSet<ItemTypeEntity> hashSet = (HashSet) this.mSelectSet.getValue();
        if (hashSet != null && !hashSet.isEmpty()) {
            for (ItemTypeEntity itemTypeEntity : hashSet) {
                if (!isOnlyEditIcon(itemTypeEntity)) {
                    itemTypeEntity.isDelete = true;
                }
            }
            updateChildToDB(hashSet);
        }
        selectNone();
        Toaster.show(com.ledger.jz.R.string.delete_success);
        loadData();
        this.mEditChanged = true;
    }

    public void deleteItemType(ItemTypeEntity itemTypeEntity) {
        this.mEditChanged = true;
        itemTypeEntity.isDelete = true;
        h.n(ItemTypeEntity.class).j(itemTypeEntity);
        ((List) this.mChildLiveData.getValue()).remove(itemTypeEntity);
    }

    public void deleteType(TypeEntity typeEntity) {
        this.mEditChanged = true;
        h.I(new j(21, typeEntity));
        ((List) this.mGroupLiveData.getValue()).remove(typeEntity);
    }

    public long getCommonlyCount() {
        QueryBuilder queryBuilderL = h.n(ItemTypeEntity.class).l();
        queryBuilderL.greater(ItemTypeEntity_.commonlyOrder, 0L);
        queryBuilderL.equal(ItemTypeEntity_.detailType, this.mDetailType);
        queryBuilderL.equal(ItemTypeEntity_.isDelete, false);
        long j3 = this.mBookId;
        if (j3 > 1) {
            queryBuilderL.equal(ItemTypeEntity_.bookId, j3);
        } else {
            Property<ItemTypeEntity> property = ItemTypeEntity_.bookId;
            f.z(queryBuilderL, property, j3, property);
        }
        Query queryD = queryBuilderL.build();
        long jD = queryD.count();
        queryD.close();
        return jD;
    }

    public int getCurrentGroupPosition() {
        return this.mCurrentGroupPosition;
    }

    public TypeEntity getDefaultIncomeType() {
        TypeEntity.ICON icon = TypeEntity.ICON.Income;
        long j3 = this.mBookId;
        TypeEntity typeEntityN = q.N(j3, 1, "收入", true);
        if (typeEntityN != null) {
            return typeEntityN;
        }
        TypeEntity typeEntity = new TypeEntity(j3, "收入", icon, 1);
        h.n(TypeEntity.class).j(typeEntity);
        return typeEntity;
    }

    public int getDetailType() {
        return this.mDetailType;
    }

    public List<ItemTypeEntity> getItemData(TypeEntity typeEntity) {
        if (typeEntity == null) {
            return new ArrayList();
        }
        List<ItemTypeEntity> listF = typeEntity.f();
        Collections.sort(listF);
        return listF;
    }
    public boolean hasGroup() {
        return hasBigType(this.mDetailType);
    }

    public boolean isEditChanged() {
        return this.mEditChanged;
    }

    public boolean isOnlyEditIcon() {
        return isOnlyEditIcon(this.mDetailType);
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    public void loadData() {
        QueryBuilder queryBuilderL = h.n(TypeEntity.class).l();
        queryBuilderL.equal(TypeEntity_.isDelete, false);
        queryBuilderL.equal(TypeEntity_.detailType, this.mDetailType);
        long j3 = this.mBookId;
        if (j3 > 1) {
            queryBuilderL.equal(TypeEntity_.bookId, j3);
        } else {
            Property<TypeEntity> property = TypeEntity_.bookId;
            f.z(queryBuilderL, property, j3, property);
        }
        Query queryD = queryBuilderL.build();
        List listR = queryD.find();
        queryD.close();
        Collections.sort(listR);
        if (this.mInitTypeId > 0) {
            if (a.C(listR)) {
                for (int i10 = 0; i10 < listR.size(); i10++) {
                    if (((TypeEntity) listR.get(i10)).id == this.mInitTypeId) {
                        this.mCurrentGroupPosition = i10;
                        break;
                    }
                }
            }
            this.mInitTypeId = -1L;
        }
        this.mGroupLiveData.setValue((List<TypeEntity>) listR);
        this.mChildLiveData.setValue(getAllChildModel());
    }

    /* JADX DEBUG: Method merged with bridge method: moveDetail(Lcom/ledger/jz/setting/base/h;Lcom/ledger/jz/setting/base/h;Z)V */
    public void moveDetail(ItemTypeEntity itemTypeEntity, ItemTypeEntity itemTypeEntity2, boolean z4) {
        h.I(new com.ledger.jz.setting.auto.billparser.d(this, itemTypeEntity, itemTypeEntity2, z4, 4));
    }

    public void resetType() {
        this.mEditChanged = true;
        deleteAllType();
        int i10 = this.mDetailType;
        if (i10 == 0) {
            h.D(this.mBookId, false);
        } else if (i10 == 1) {
            h.A(this.mBookId, false);
        }
        QueryBuilder queryBuilderL = h.n(ItemTypeEntity.class).l();
        Property<ItemTypeEntity> property = ItemTypeEntity_.bookId;
        queryBuilderL.equal(property, this.mBookId);
        Property<ItemTypeEntity> property2 = ItemTypeEntity_.isDelete;
        queryBuilderL.equal(property2, false);
        Property<ItemTypeEntity> property3 = ItemTypeEntity_.detailType;
        queryBuilderL.equal(property3, this.mDetailType);
        Query queryD = queryBuilderL.build();
        List<ItemTypeEntity> listR = queryD.find();
        queryD.close();
        QueryBuilder queryBuilderL2 = h.n(ItemTypeEntity.class).l();
        queryBuilderL2.equal(property, this.mBookId);
        queryBuilderL2.equal(ItemTypeEntity_.name, "", QueryBuilder.StringOrder.CASE_SENSITIVE);
        queryBuilderL2.equal(property2, true);
        queryBuilderL2.equal(property3, this.mDetailType);
        Query queryD2 = queryBuilderL2.build();
        for (ItemTypeEntity itemTypeEntity : listR) {
            queryD2.setParameter(ItemTypeEntity_.name, itemTypeEntity.name);
            Iterator it = queryD2.find().iterator();
            while (it.hasNext()) {
                moveDetail((ItemTypeEntity) it.next(), itemTypeEntity, false);
            }
        }
        queryD2.close();
        e.b().e(new g());
    }
    public List<ItemTypeEntity> searchKeyword(String str) {
        QueryBuilder queryBuilderL = h.n(ItemTypeEntity.class).l();
        queryBuilderL.equal(ItemTypeEntity_.isDelete, false);
        queryBuilderL.contains(ItemTypeEntity_.name, str, QueryBuilder.StringOrder.CASE_INSENSITIVE);
        queryBuilderL.equal(ItemTypeEntity_.detailType, this.mDetailType);
        long j3 = this.mBookId;
        if (j3 > 1) {
            queryBuilderL.equal(ItemTypeEntity_.bookId, j3);
        } else {
            Property<ItemTypeEntity> property = ItemTypeEntity_.bookId;
            f.z(queryBuilderL, property, j3, property);
        }
        Query queryD = queryBuilderL.build();
        List<ItemTypeEntity> listR = queryD.find();
        queryD.close();
        return listR;
    }
    public void setArguments(@NonNull Bundle bundle) {
        super.setArguments(bundle);
        this.mInitTypeId = bundle.getLong("init4", -1L);
        this.mDetailType = bundle.getInt("init", -1);
    }

    public void setCurrentGroupPosition(int i10) {
        this.mCurrentGroupPosition = i10;
    }

    public void setEditChanged(boolean z4) {
        this.mEditChanged = z4;
    }

    public void setInitTypeId(long j3) {
        this.mInitTypeId = j3;
    }
    public void updateChildToDB(Collection<ItemTypeEntity> collection) {
        h.n(ItemTypeEntity.class).k(collection);
    }
}
