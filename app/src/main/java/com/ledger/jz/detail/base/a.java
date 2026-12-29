package com.ledger.jz.detail.base;

import com.ledger.base.activity.BaseApplication;
import com.ledger.jz.base.XXBaseActivity;
import com.ledger.jz.entity.AccountBookEntity;
import com.ledger.jz.entity.DetailEntity;
import com.ledger.jz.entity.DetailLinkEntity;
import com.ledger.jz.entity.MemberEntity;
import com.ledger.jz.entity.ShopEntity;
import com.ledger.jz.entity.TagEntity;
import com.hjq.toast.Toaster;
import io.objectbox.relation.ToMany;
import io.objectbox.relation.ToOne;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: loaded from: classes3.dex */
public final class a extends com.ledger.jz.core.db.a {
    public final /* synthetic */ int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ HashSet f1312e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ XXBaseActivity f1313f;
    public final /* synthetic */ BaseBatchEditViewModel g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Object f1314h;

    public a(BaseBatchEditViewModel baseBatchEditViewModel, HashSet hashSet, XXBaseActivity xXBaseActivity, Runnable runnable) {
        this.d = 0;
        this.g = baseBatchEditViewModel;
        this.f1312e = hashSet;
        this.f1313f = xXBaseActivity;
        this.f1314h = runnable;
    }

    public a(BaseBatchEditViewModel baseBatchEditViewModel, HashSet hashSet, AccountBookEntity accountBookEntity, XXBaseActivity xXBaseActivity) {
        this.d = 1;
        this.g = baseBatchEditViewModel;
        this.f1312e = hashSet;
        this.f1314h = accountBookEntity;
        this.f1313f = xXBaseActivity;
    }
    public final Object d(Object[] objArr) {
        switch (this.d) {
            case 0:
                DetailLinkEntity detailLinkEntity = new DetailLinkEntity();
                detailLinkEntity.name = "关联明细";
                com.ledger.jz.core.db.h.n(DetailLinkEntity.class).j(detailLinkEntity);
                com.ledger.jz.core.db.h.I(new a8.e(10, this, detailLinkEntity));
                return null;
            default:
                HashSet hashSet = this.f1312e;
                Iterator it = hashSet.iterator();
                while (true) {
                    boolean zHasNext = it.hasNext();
                    AccountBookEntity accountBookEntity = (AccountBookEntity) this.f1314h;
                    if (!zHasNext) {
                        long[] jArr = {0, 0};
                        com.ledger.jz.core.db.h.I(new com.ledger.jz.core.db.l(hashSet, accountBookEntity, jArr, new HashMap(), new HashMap()));
                        return jArr;
                    }
                    DetailEntity detailEntity = (DetailEntity) it.next();
                    if (detailEntity != null && (detailEntity.account.getTarget() == null || detailEntity.account.getTarget().books == null || detailEntity.account.getTarget().books.contains(Long.valueOf(accountBookEntity.id)))) {
                        if (detailEntity.account2.getTarget() == null || detailEntity.account2.getTarget().books == null || detailEntity.account2.getTarget().books.contains(Long.valueOf(accountBookEntity.id))) {
                            ToMany<TagEntity> toMany = detailEntity.tags;
                            if (toMany != null && toMany.size() > 0) {
                                t0.c.f(detailEntity.tags, accountBookEntity.id, false);
                            }
                            ToMany<MemberEntity> toMany2 = detailEntity.members;
                            if (toMany2 != null && toMany2.size() > 0) {
                                t0.c.d(detailEntity.members, accountBookEntity.id, false);
                            }
                            ToOne<ShopEntity> toOne = detailEntity.shop;
                            if (toOne != null && toOne.getTarget() != null) {
                                ShopEntity target = detailEntity.shop.getTarget();
                                long j3 = accountBookEntity.id;
                                ArrayList arrayList = new ArrayList(1);
                                arrayList.add(target);
                                t0.c.e(arrayList, j3, false);
                            }
                        }
                    }
                }
        }
    }
    public final void m(Object obj) {
        HashSet hashSet = this.f1312e;
        BaseBatchEditViewModel baseBatchEditViewModel = this.g;
        XXBaseActivity xXBaseActivity = this.f1313f;
        switch (this.d) {
            case 0:
                xXBaseActivity.dismissLoadingDialog();
                Toaster.show((CharSequence) BaseApplication.f1092a.getString(com.ledger.jz.R.string.batch_link_success));
                baseBatchEditViewModel.onBatchComplete(hashSet);
                ((Runnable) this.f1314h).run();
                break;
            default:
                long[] jArr = (long[]) obj;
                xXBaseActivity.dismissLoadingDialog();
                if (jArr[1] > 0) {
                    com.ledger.jz.widget.dialog.d.t(xXBaseActivity, xXBaseActivity.getString(com.ledger.jz.R.string.tip), xXBaseActivity.getString(com.ledger.jz.R.string.batch_migrate_success2, Long.valueOf(jArr[0]), Long.valueOf(jArr[1])));
                } else {
                    Toaster.show((CharSequence) BaseApplication.f1092a.getString(com.ledger.jz.R.string.batch_migrate_success, Long.valueOf(jArr[0])));
                }
                baseBatchEditViewModel.onBatchComplete(hashSet);
                break;
        }
    }
}
