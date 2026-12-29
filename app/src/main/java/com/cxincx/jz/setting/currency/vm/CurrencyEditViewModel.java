package com.cxincx.jz.setting.currency.vm;

import androidx.work.WorkRequest;
import com.cxincx.jz.core.db.h;
import com.cxincx.jz.entity.CurrencyEntity;
import com.cxincx.jz.entity.CurrencyEntity_;
import com.cxincx.jz.setting.base.BaseEditViewModel;
import com.cxincx.jz.setting.currency.c;
import da.e;
import io.objectbox.Property;
import io.objectbox.query.PropertyQuery;
import io.objectbox.query.Query;
import io.objectbox.query.QueryBuilder;
import k3.g;
import kotlin.reflect.w;
import com.cxincx.jz.core.state.d;

/* JADX INFO: loaded from: classes3.dex */
public class CurrencyEditViewModel extends BaseEditViewModel<CurrencyEntity> {
    public float mNetRate = 1.0f;

    /* JADX DEBUG: Method merged with bridge method: createNewEntity(JJLjava/lang/String;)Lcom/cxincx/jz/setting/base/h; */
    public CurrencyEntity createNewEntity(long j3, long j4, String str) {
        CurrencyEntity currencyEntity = new CurrencyEntity();
        currencyEntity.custom = true;
        currencyEntity.use = true;
        currencyEntity.auto = false;
        QueryBuilder queryBuilderL = h.n(CurrencyEntity.class).l();
        queryBuilderL.equal(CurrencyEntity_.custom, true);
        Query queryD = queryBuilderL.build();
        long jLongValue = queryD.property(CurrencyEntity_.id).max();
        queryD.close();
        long jMax = Math.max(WorkRequest.MIN_BACKOFF_MILLIS, jLongValue) + 1;
        currencyEntity.id = jMax;
        currencyEntity.order = jMax;
        w.E("new currency id is " + currencyEntity.id);
        return currencyEntity;
    }

    public void delete() {
        ((CurrencyEntity) this.mEntity).isDelete = true;
        h.n(CurrencyEntity.class).j((CurrencyEntity) this.mEntity);
        c.k();
        e.b().e(new g());
    }

    public float getNetRate() {
        return this.mNetRate;
    }

    /* JADX DEBUG: Method merged with bridge method: loadEntity(J)Lcom/cxincx/jz/setting/base/h; */
    public CurrencyEntity loadEntity(long j3) {
        CurrencyEntity currencyEntity = (CurrencyEntity) h.n(CurrencyEntity.class).d(j3);
        CurrencyModel currencyModelE = c.e();
        if (currencyModelE != null && k0.a.C(currencyModelE.items)) {
            for (CurrencyModel.Item item : currencyModelE.items) {
                if (j3 == item.id) {
                    if (d.s().a().currency != 0) {
                        this.mNetRate = item.rate / c.d(d.s().a().currency).rate;
                        break;
                    }
                    this.mNetRate = item.rate;
                    return currencyEntity;
                }
            }
        }
        return currencyEntity;
    }

    public void save(String str, String str2, float f3) {
        CurrencyEntity entity = (CurrencyEntity) this.mEntity;
        if (entity.custom) {
            entity.name = str;
            entity.code = str2;
        }
        if (d.s().a().currency == 0) {
            ((CurrencyEntity) this.mEntity).rate = f3;
        } else {
            ((CurrencyEntity) this.mEntity).rate = f3 * c.d(d.s().a().currency).rate;
        }
        h.n(CurrencyEntity.class).j((CurrencyEntity) this.mEntity);
        c.k();
        e.b().e(new g());
    }

    public boolean verifyCode(String str) {
        QueryBuilder queryBuilderL = h.n(CurrencyEntity.class).l();
        queryBuilderL.equal(CurrencyEntity_.code, str, QueryBuilder.StringOrder.CASE_SENSITIVE);
        Property<CurrencyEntity> property = CurrencyEntity_.isDelete;
        com.cxincx.jz.account.vm.e.d(queryBuilderL, property, false, property);
        queryBuilderL.notEqual(CurrencyEntity_.id, ((CurrencyEntity) this.mEntity).id);
        Query queryD = queryBuilderL.build();
        boolean z4 = queryD.count() > 0;
        queryD.close();
        return z4;
    }

    public boolean verifyName(String str) {
        QueryBuilder queryBuilderL = h.n(CurrencyEntity.class).l();
        queryBuilderL.equal(CurrencyEntity_.name, str, QueryBuilder.StringOrder.CASE_SENSITIVE);
        Property<CurrencyEntity> property = CurrencyEntity_.isDelete;
        com.cxincx.jz.account.vm.e.d(queryBuilderL, property, false, property);
        queryBuilderL.notEqual(CurrencyEntity_.id, ((CurrencyEntity) this.mEntity).id);
        Query queryD = queryBuilderL.build();
        boolean z4 = queryD.count() > 0;
        queryD.close();
        return z4;
    }
}
