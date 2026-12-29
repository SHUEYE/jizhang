package com.ledger.jz.setting.shop.vm;

import com.ledger.jz.setting.auto.billparser.d;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.ledger.jz.core.db.h;
import com.ledger.jz.entity.ShopEntity;
import com.ledger.jz.entity.ShopEntity_;
import com.ledger.jz.entity.ShopGroupEntity;
import com.ledger.jz.entity.ShopGroupEntity_;
import com.ledger.jz.setting.base.BaseManageViewModel;
import com.ledger.jz.setting.recycle.j;
import com.hjq.toast.Toaster;
import io.objectbox.query.Query;
import io.objectbox.query.QueryBuilder;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import k0.a;
import com.ledger.jz.core.util.i;
import t0.c;

/* JADX INFO: loaded from: classes3.dex */
public class ShopManageViewModel extends BaseManageViewModel<ShopGroupEntity, ShopEntity> {
    public int mCurrentGroupPosition = 0;
    public long mInitTypeId = -1;
    public void copyToOtherBook(Collection<ShopEntity> collection, long j3) {
        c.e(collection, j3, true);
    }

    public void deleteTag(ShopEntity shopEntity) {
        shopEntity.isDelete = true;
        h.n(ShopEntity.class).j(shopEntity);
    }

    public void deleteType(ShopGroupEntity shopGroupEntity) {
        h.I(new j(11, shopGroupEntity));
        ((List) this.mGroupLiveData.getValue()).remove(shopGroupEntity);
    }

    public int getCurrentGroupPosition() {
        return this.mCurrentGroupPosition;
    }

    public List<ShopEntity> getItemData(ShopGroupEntity shopGroupEntity) {
        if (shopGroupEntity == null) {
            return new ArrayList();
        }
        List<ShopEntity> listF = shopGroupEntity.f();
        Collections.sort(listF);
        return listF;
    }

    public void group(long j3) {
        HashSet hashSet = (HashSet) this.mSelectSet.getValue();
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            ((ShopEntity) it.next()).group.setTargetId(j3);
        }
        h.n(ShopEntity.class).k(hashSet);
        selectNone();
        Toaster.show(com.ledger.jz.R.string.detail_tag_group_success);
        loadData();
    }
    public boolean hasGroup() {
        return true;
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    public void loadData() {
        i.j();
        QueryBuilder queryBuilderL = h.n(ShopGroupEntity.class).l();
        queryBuilderL.equal(ShopGroupEntity_.isDelete, false);
        queryBuilderL.equal(ShopGroupEntity_.bookId, this.mBookId);
        Query queryD = queryBuilderL.build();
        List listR = queryD.find();
        queryD.close();
        Collections.sort(listR);
        if (this.mInitTypeId > 0) {
            if (a.C(listR)) {
                for (int i10 = 0; i10 < listR.size(); i10++) {
                    if (((ShopGroupEntity) listR.get(i10)).id == this.mInitTypeId) {
                        this.mCurrentGroupPosition = i10;
                        break;
                    }
                }
            }
            this.mInitTypeId = -1L;
        }
        this.mGroupLiveData.setValue((List<ShopGroupEntity>) listR);
        this.mChildLiveData.setValue(getAllChildModel());
    }

    /* JADX DEBUG: Method merged with bridge method: moveDetail(Lcom/ledger/jz/setting/base/h;Lcom/ledger/jz/setting/base/h;Z)V */
    public void moveDetail(ShopEntity shopEntity, ShopEntity shopEntity2, boolean z4) {
        h.I(new d(this, shopEntity, shopEntity2, z4, 2));
    }
    public List<ShopEntity> searchKeyword(String str) {
        long j3 = this.mBookId;
        QueryBuilder queryBuilderL = h.n(ShopEntity.class).l();
        queryBuilderL.equal(ShopEntity_.isDelete, false);
        queryBuilderL.equal(ShopEntity_.bookId, j3);
        queryBuilderL.order(ShopEntity_.order, 0);
        if (!TextUtils.isEmpty(str)) {
            queryBuilderL.contains(ShopEntity_.name, str, QueryBuilder.StringOrder.CASE_INSENSITIVE);
        }
        Query queryD = queryBuilderL.build();
        List<ShopEntity> listR = queryD.find();
        if (a.C(listR)) {
            Collections.sort(listR);
        }
        queryD.close();
        return listR;
    }
    public void setArguments(@NonNull Bundle bundle) {
        super.setArguments(bundle);
        this.mInitTypeId = bundle.getLong("init4", -1L);
    }

    public void setCurrentGroupPosition(int i10) {
        this.mCurrentGroupPosition = i10;
    }

    public void setInitTypeId(long j3) {
        this.mInitTypeId = j3;
    }
    public void updateChildToDB(Collection<ShopEntity> collection) {
        h.n(ShopEntity.class).k(collection);
    }
}
