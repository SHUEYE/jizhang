package com.ledger.jz.setting.shop.vm;

import android.text.TextUtils;
import com.ledger.jz.core.db.h;
import com.ledger.jz.core.db.m;
import com.ledger.jz.core.db.q;
import com.ledger.base.activity.BaseApplication;
import com.ledger.jz.entity.ShopEntity;
import com.ledger.jz.entity.ShopEntity_;
import com.ledger.jz.entity.ShopGroupEntity;
import com.ledger.jz.entity.ShopGroupEntity_;
import com.ledger.jz.setting.base.BaseEditViewModel;
import com.ledger.jz.setting.recycle.j;
import da.e;
import io.objectbox.query.Query;
import io.objectbox.query.QueryBuilder;
import java.util.Collections;
import java.util.List;
import k3.f;
import s5.a;

/* JADX INFO: loaded from: classes3.dex */
public class ShopEditViewModel extends BaseEditViewModel<ShopEntity> {
    public boolean canUseFree() {
        QueryBuilder queryBuilderL = h.n(ShopEntity.class).l();
        queryBuilderL.equal(ShopEntity_.bookId, this.mBookId);
        queryBuilderL.equal(ShopEntity_.isDelete, false);
        Query queryD = queryBuilderL.build();
        boolean z4 = queryD.count() < ((long) a.q(3, -3));
        queryD.close();
        return z4;
    }

    /* JADX DEBUG: Method merged with bridge method: createNewEntity(JJLjava/lang/String;)Lcom/ledger/jz/setting/base/h; */
    public ShopEntity createNewEntity(long j3, long j4, String str) {
        ShopGroupEntity shopGroupEntityQ = j4 > 0 ? (ShopGroupEntity) h.n(ShopGroupEntity.class).d(j4) : null;
        if (shopGroupEntityQ == null) {
            shopGroupEntityQ = q.q(j3);
        }
        ShopEntity shopEntity = new ShopEntity();
        shopEntity.bookId = j3;
        shopEntity.name = str;
        shopEntity.group.setTarget(shopGroupEntityQ);
        return shopEntity;
    }

    public List<ShopGroupEntity> getAllGroup() {
        QueryBuilder queryBuilderL = h.n(ShopGroupEntity.class).l();
        queryBuilderL.equal(ShopGroupEntity_.bookId, this.mBookId);
        queryBuilderL.equal(ShopGroupEntity_.isDelete, false);
        Query queryD = queryBuilderL.build();
        List<ShopGroupEntity> listR = queryD.find();
        queryD.close();
        Collections.sort(listR);
        return listR;
    }

    /* JADX DEBUG: Method merged with bridge method: loadEntity(J)Lcom/ledger/jz/setting/base/h; */
    public ShopEntity loadEntity(long j3) {
        return (ShopEntity) h.n(ShopEntity.class).d(j3);
    }

    public void save(String str, String str2) {
        if (this.mNewCreate) {
            this.mEntity = m.c(str, this.mBookId, str2, ((ShopEntity) this.mEntity).group.getTarget().id);
        } else {
            boolean zEquals = TextUtils.equals(str, ((ShopEntity) this.mEntity).name);
            ((ShopEntity) this.mEntity).name = str;
            h.n(ShopEntity.class).j((ShopEntity) this.mEntity);
            if (!zEquals) {
                h.I(new j(10, this));
            }
            e.b().e(new f(1));
        }
        e eVarB = e.b();
        long j3 = ((ShopEntity) this.mEntity).id;
        d5.a _ev = new d5.a();
        _ev.c = this.mFrom;
        _ev.f2119b = this.mNewCreate;
        _ev.f2118a = j3;
        eVarB.e(_ev);
    }

    public String verify(String str) {
        QueryBuilder queryBuilderL = h.n(ShopEntity.class).l();
        queryBuilderL.equal(ShopEntity_.isDelete, false);
        queryBuilderL.equal(ShopEntity_.name, str, QueryBuilder.StringOrder.CASE_SENSITIVE);
        queryBuilderL.equal(ShopEntity_.bookId, this.mBookId);
        if (!this.mNewCreate) {
            queryBuilderL.notEqual(ShopEntity_.id, ((ShopEntity) this.mEntity).id);
        }
        Query queryD = queryBuilderL.build();
        long jD = queryD.count();
        queryD.close();
        if (jD == 0) {
            return null;
        }
        return BaseApplication.f1092a.getString(com.ledger.jz.R.string.detail_shop_add_error_name);
    }
}
