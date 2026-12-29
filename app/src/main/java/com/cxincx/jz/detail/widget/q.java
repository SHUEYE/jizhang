package com.cxincx.jz.detail.widget;

import android.content.Intent;
import com.cxincx.jz.base.XXBaseActivity;
import com.cxincx.jz.detail.DetailTemplateCreateActivity;
import com.cxincx.jz.detail.PreActivity;
import com.cxincx.jz.detail.search.RefundSearchActivity;
import com.cxincx.jz.detail.search.vm.RefundParams;
import com.cxincx.jz.entity.DetailEntity;
import com.cxincx.jz.setting.auto.AutoWidget;
import com.cxincx.jz.setting.bx.BxActivity;
import com.cxincx.jz.setting.bx.vm.BxParams;
import com.cxincx.jz.setting.cycle.CycleEditActivity;
import com.hjq.toast.Toaster;

/* JADX INFO: loaded from: classes3.dex */
public final class q implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1667a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ DetailEntity f1668b;
    public final /* synthetic */ XXBaseActivity c;

    public /* synthetic */ q(XXBaseActivity xXBaseActivity, DetailEntity detailEntity, int i10) {
        this.f1667a = i10;
        this.c = xXBaseActivity;
        this.f1668b = detailEntity;
    }

    public /* synthetic */ q(DetailEntity detailEntity, XXBaseActivity xXBaseActivity, int i10) {
        this.f1667a = i10;
        this.f1668b = detailEntity;
        this.c = xXBaseActivity;
    }
    public final void run() {
        switch (this.f1667a) {
            case 0:
                BxParams bxParams = new BxParams();
                DetailEntity detailEntity = this.f1668b;
                bxParams.d = detailEntity.f().id;
                bxParams.f2143b = detailEntity.account.getTarget() == null ? -1L : detailEntity.account.getTarget().id;
                bxParams.f2142a = detailEntity.h();
                bxParams.c = detailEntity.time;
                XXBaseActivity xXBaseActivity = this.c;
                Intent intent = new Intent(xXBaseActivity, (Class<?>) BxActivity.class);
                intent.putExtra(AutoWidget.INIT_AUTO, true);
                intent.putExtra(AutoWidget.INIT_AUTO_DATA, bxParams);
                xXBaseActivity.startActivity(intent);
                com.cxincx.jz.core.db.m.g(detailEntity, true);
                Toaster.show(com.cxincx.jz.R.string.delete_success);
                break;
            case 1:
                BxParams bxParams2 = new BxParams();
                DetailEntity detailEntity2 = this.f1668b;
                bxParams2.d = detailEntity2.f().id;
                bxParams2.f2143b = detailEntity2.account.getTarget() == null ? -1L : detailEntity2.account.getTarget().id;
                bxParams2.f2142a = detailEntity2.h();
                bxParams2.c = detailEntity2.time;
                bxParams2.f2144e = detailEntity2.detailType;
                XXBaseActivity xXBaseActivity2 = this.c;
                Intent intent2 = new Intent(xXBaseActivity2, (Class<?>) PreActivity.class);
                intent2.putExtra(AutoWidget.INIT_AUTO, true);
                intent2.putExtra(AutoWidget.INIT_AUTO_DATA, bxParams2);
                xXBaseActivity2.startActivity(intent2);
                com.cxincx.jz.core.db.m.g(detailEntity2, true);
                Toaster.show(com.cxincx.jz.R.string.delete_success);
                break;
            case 2:
                DetailEntity detailEntity3 = this.f1668b;
                XXBaseActivity xXBaseActivity3 = this.c;
                xXBaseActivity3.startActivity(CycleEditActivity.create(xXBaseActivity3, detailEntity3));
                break;
            case 3:
                DetailTemplateCreateActivity.start(this.c, this.f1668b);
                break;
            case 4:
                RefundParams refundParams = new RefundParams();
                DetailEntity detailEntity4 = this.f1668b;
                refundParams.f1475a = detailEntity4.f().id;
                refundParams.f1477e = detailEntity4.account.getTarget() == null ? -1L : detailEntity4.account.getTarget().id;
                refundParams.f1476b = detailEntity4.h();
                refundParams.c = detailEntity4.time;
                refundParams.d = detailEntity4.remark;
                XXBaseActivity xXBaseActivity4 = this.c;
                Intent intent3 = new Intent(xXBaseActivity4, (Class<?>) RefundSearchActivity.class);
                intent3.putExtra(AutoWidget.INIT_AUTO, true);
                intent3.putExtra(AutoWidget.INIT_AUTO_DATA, refundParams);
                intent3.putExtra(RefundSearchActivity.INIT_DETAIL_TYPE, 1);
                xXBaseActivity4.startActivity(intent3);
                com.cxincx.jz.core.db.m.g(detailEntity4, true);
                Toaster.show(com.cxincx.jz.R.string.delete_success);
                break;
            case 5:
                BxParams bxParams3 = new BxParams();
                DetailEntity detailEntity5 = this.f1668b;
                bxParams3.d = detailEntity5.f().id;
                bxParams3.f2143b = detailEntity5.account.getTarget() == null ? -1L : detailEntity5.account.getTarget().id;
                bxParams3.f2142a = detailEntity5.h();
                bxParams3.c = detailEntity5.time;
                bxParams3.f2144e = detailEntity5.detailType;
                XXBaseActivity xXBaseActivity5 = this.c;
                Intent intent4 = new Intent(xXBaseActivity5, (Class<?>) PreActivity.class);
                intent4.putExtra(AutoWidget.INIT_AUTO, true);
                intent4.putExtra(AutoWidget.INIT_AUTO_DATA, bxParams3);
                xXBaseActivity5.startActivity(intent4);
                com.cxincx.jz.core.db.m.g(detailEntity5, true);
                Toaster.show(com.cxincx.jz.R.string.delete_success);
                break;
            default:
                RefundParams refundParams2 = new RefundParams();
                DetailEntity detailEntity6 = this.f1668b;
                refundParams2.f1475a = detailEntity6.f().id;
                refundParams2.f1477e = detailEntity6.account.getTarget() == null ? -1L : detailEntity6.account.getTarget().id;
                refundParams2.f1476b = detailEntity6.h();
                refundParams2.c = detailEntity6.time;
                refundParams2.d = detailEntity6.remark;
                XXBaseActivity xXBaseActivity6 = this.c;
                Intent intent5 = new Intent(xXBaseActivity6, (Class<?>) RefundSearchActivity.class);
                intent5.putExtra(AutoWidget.INIT_AUTO, true);
                intent5.putExtra(AutoWidget.INIT_AUTO_DATA, refundParams2);
                intent5.putExtra(RefundSearchActivity.INIT_DETAIL_TYPE, 0);
                xXBaseActivity6.startActivity(intent5);
                com.cxincx.jz.core.db.m.g(detailEntity6, true);
                Toaster.show(com.cxincx.jz.R.string.delete_success);
                break;
        }
    }
}
