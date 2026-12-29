package com.cxincx.jz.setting.shop.vm;

import com.cxincx.jz.core.db.h;
import com.cxincx.base.activity.BaseApplication;
import com.cxincx.jz.entity.ShopGroupEntity;
import com.cxincx.jz.entity.ShopGroupEntity_;
import com.cxincx.jz.setting.base.BaseEditViewModel;
import io.objectbox.query.Query;
import io.objectbox.query.QueryBuilder;

/* JADX INFO: loaded from: classes3.dex */
public class ShopGroupEditViewModel extends BaseEditViewModel<ShopGroupEntity> {
    /* JADX DEBUG: Method merged with bridge method: createNewEntity(JJLjava/lang/String;)Lcom/cxincx/jz/setting/base/h; */
    public ShopGroupEntity createNewEntity(long j3, long j4, String str) {
        ShopGroupEntity shopGroupEntity = new ShopGroupEntity();
        shopGroupEntity.bookId = j3;
        shopGroupEntity.name = str;
        return shopGroupEntity;
    }

    /* JADX DEBUG: Method merged with bridge method: loadEntity(J)Lcom/cxincx/jz/setting/base/h; */
    public ShopGroupEntity loadEntity(long j3) {
        return (ShopGroupEntity) h.n(ShopGroupEntity.class).d(j3);
    }

    public void save(String str) {
        if (!this.mNewCreate) {
            ((ShopGroupEntity) this.mEntity).name = str;
            h.n(ShopGroupEntity.class).j((ShopGroupEntity) this.mEntity);
            return;
        }
        long j3 = this.mBookId;
        QueryBuilder queryBuilderL = h.n(ShopGroupEntity.class).l();
        queryBuilderL.equal(ShopGroupEntity_.isDelete, true);
        queryBuilderL.equal(ShopGroupEntity_.bookId, j3);
        queryBuilderL.equal(ShopGroupEntity_.name, str, QueryBuilder.StringOrder.CASE_SENSITIVE);
        Query queryD = queryBuilderL.build();
        ShopGroupEntity shopGroupEntity = (ShopGroupEntity) queryD.findFirst();
        queryD.close();
        if (shopGroupEntity == null) {
            shopGroupEntity = new ShopGroupEntity();
            shopGroupEntity.name = str;
            shopGroupEntity.bookId = j3;
        } else {
            shopGroupEntity.isDelete = false;
            shopGroupEntity.order = System.currentTimeMillis();
        }
        h.n(ShopGroupEntity.class).j(shopGroupEntity);
        this.mEntity = shopGroupEntity;
    }

    public String verify(String str) {
        QueryBuilder queryBuilderL = h.n(ShopGroupEntity.class).l();
        queryBuilderL.equal(ShopGroupEntity_.isDelete, false);
        queryBuilderL.equal(ShopGroupEntity_.name, str, QueryBuilder.StringOrder.CASE_SENSITIVE);
        queryBuilderL.equal(ShopGroupEntity_.bookId, this.mBookId);
        if (!this.mNewCreate) {
            queryBuilderL.notEqual(ShopGroupEntity_.id, ((ShopGroupEntity) this.mEntity).id);
        }
        Query queryD = queryBuilderL.build();
        long jD = queryD.count();
        queryD.close();
        if (jD == 0) {
            return null;
        }
        return BaseApplication.f1092a.getString(com.cxincx.jz.R.string.detail_tag_group_add_error_name);
    }
}
