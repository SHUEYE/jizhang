package com.ledger.jz.detail;

import android.content.Context;
import com.ledger.jz.base.XXBaseActivity;
import com.ledger.jz.detail.vm.DetailCreateActivityViewModel;
import com.ledger.jz.detail.vm.DetailCreateFragmentViewModel;
import com.ledger.jz.detail.vm.DetailRefundModel;
import com.ledger.jz.entity.DetailEntity;
import com.ledger.jz.entity.DetailLinkEntity;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class v1 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1537a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f1538b;

    public /* synthetic */ v1(int i10, Object obj) {
        this.f1537a = i10;
        this.f1538b = obj;
    }

    /* JADX DEBUG: Class process forced to load method for inline: com.ledger.jz.detail.DetailCreateFragment.n(com.ledger.jz.detail.DetailCreateFragment):void */
    /* JADX DEBUG: Multi-variable search result rejected for r1v10, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r1v15, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    public final void run() {
        switch (this.f1537a) {
            case 0:
                DetailTemplateFragment.AnonymousClass1 anonymousClass1 = (DetailTemplateFragment.AnonymousClass1) this.f1538b;
                DetailTemplateCreateActivity.start(anonymousClass1._outer().getActivity(), anonymousClass1._outer().getViewModel().getBookId(), -1L);
                break;
            case 1:
                ((b) ((f0) this.f1538b).f1358b).c.mBinding.svContent.fullScroll(130);
                break;
            case 2:
                ((DetailBatchEditActivity) this.f1538b).showLoadingDialog(com.ledger.jz.R.string.doing);
                new com.ledger.jz.book.d(2, this).f(new Void[0]);
                break;
            case 3:
                ((p) this.f1538b).f1406b.executeSave(false, false, true);
                break;
            case 4:
                DetailCreateActivity detailCreateActivity = (DetailCreateActivity) this.f1538b;
                int intExtra = detailCreateActivity.getIntent().getIntExtra(DetailCreateStarter.INIT_TAB, -1);
                if (intExtra < 0 || intExtra > 3) {
                    intExtra = ((DetailCreateActivityViewModel) detailCreateActivity.getViewModel()).getInitPageItem();
                }
                detailCreateActivity.initFragment(intExtra);
                break;
            case 5:
                ((u) this.f1538b).f1529b.showCurrencyDialog();
                break;
            case 6:
                v vVar = (v) this.f1538b;
                vVar.f1534b.setBxState(1);
                vVar.c.updateBxText();
                break;
            case 7:
                DetailCreateFragment detailCreateFragment = ((u) this.f1538b).f1529b;
                ((DetailCreateFragmentViewModel) detailCreateFragment.getViewModel()).setPre(true);
                detailCreateFragment.updatePreText();
                break;
            case 8:
                ((u) this.f1538b).a();
                break;
            case 9:
                com.ledger.jz.book.d dVar = (com.ledger.jz.book.d) this.f1538b;
                long targetId = ((DetailEntity) ((d0) dVar.f1250e).f1343b.get(0)).link.getTargetId();
                d0 d0Var = (d0) dVar.f1250e;
                Iterator it = d0Var.f1343b.iterator();
                while (it.hasNext()) {
                    ((DetailEntity) it.next()).link.setTarget(null);
                }
                com.ledger.jz.core.db.h.n(DetailEntity.class).k(d0Var.f1343b);
                if (targetId > 0) {
                    com.ledger.jz.core.db.h.n(DetailLinkEntity.class).o(targetId);
                }
                break;
            case 10:
                com.ledger.jz.book.d dVar2 = (com.ledger.jz.book.d) this.f1538b;
                DetailLinkEntity target = ((DetailEntity) ((d0) dVar2.f1250e).f1343b.get(0)).link.getTarget();
                DetailLinkEntity detailLinkEntity = new DetailLinkEntity();
                detailLinkEntity.name = target == null ? "关联明细" : target.name;
                com.ledger.jz.core.db.h.n(DetailLinkEntity.class).j(detailLinkEntity);
                long jCurrentTimeMillis = System.currentTimeMillis();
                d0 d0Var2 = (d0) dVar2.f1250e;
                for (int size = d0Var2.f1343b.size() - 1; size >= 0; size--) {
                    DetailEntity detailEntity = (DetailEntity) d0Var2.f1343b.get(size);
                    DetailEntity detailEntityClone = detailEntity.clone();
                    detailEntityClone.time = new Date(jCurrentTimeMillis - ((long) size));
                    detailEntityClone.link.setTarget(detailLinkEntity);
                    ArrayList arrayListB = com.ledger.jz.core.db.q.B(detailEntity);
                    if (k0.a.C(arrayListB)) {
                        detailEntityClone.refundAmount = detailEntity.refundAmount;
                        detailEntityClone.refundCurrencyAmount = detailEntity.refundCurrencyAmount;
                        detailEntityClone.refundAccountId = detailEntity.refundAccountId;
                        int size2 = arrayListB.size();
                        for (int i10 = 0; i10 < size2; i10++) {
                            DetailRefundModel detailRefundModel = (DetailRefundModel) arrayListB.get(i10);
                            Date date = detailEntityClone.time;
                            detailRefundModel.c = (date == null ? System.currentTimeMillis() : date.getTime()) + ((long) (size2 - i10));
                        }
                        detailEntityClone.refundList = arrayListB;
                    }
                    com.ledger.jz.core.db.m.j(detailEntityClone, 0.0d, false, 0.0d, false);
                }
                break;
            case 11:
                com.ledger.jz.account.r0 r0Var = (com.ledger.jz.account.r0) this.f1538b;
                DetailMergeEditDialog.doMerge((XXBaseActivity) ((Context) r0Var.c), r0Var.f1188b, (List) r0Var.d);
                break;
            default:
                ((DetailSplitActivity) this.f1538b).doSave();
                break;
        }
    }
}
