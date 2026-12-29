package com.cxincx.jz.setting.auto;

import android.app.Activity;
import android.content.Intent;
import com.cxincx.jz.detail.PreActivity;
import com.cxincx.jz.detail.search.RefundSearchActivity;
import com.cxincx.jz.detail.search.vm.RefundParams;
import com.cxincx.jz.setting.auto.service.AutoService;
import com.cxincx.jz.setting.bx.BxActivity;
import com.cxincx.jz.setting.bx.vm.BxParams;
import com.cxincx.jz.setting.cycle.InstallmentCreateActivity;

/* JADX INFO: loaded from: classes3.dex */
public final class b0 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2019a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ AutoWidget f2020b;

    public /* synthetic */ b0(AutoWidget autoWidget, int i10) {
        this.f2019a = i10;
        this.f2020b = autoWidget;
    }
    public final void run() {
        switch (this.f2019a) {
            case 0:
                AutoWidget autoWidget = this.f2020b;
                InstallmentCreateActivity.start(autoWidget.mContext, autoWidget.vm.f6127b.id, true);
                autoWidget.hide();
                break;
            case 1:
                AutoWidget autoWidget2 = this.f2020b;
                autoWidget2.preSave();
                RefundParams refundParams = new RefundParams();
                refundParams.f1475a = autoWidget2.vm.a();
                refundParams.f1477e = autoWidget2.vm.f6127b.account.getTarget() == null ? -1L : autoWidget2.vm.f6127b.account.getTarget().id;
                refundParams.f1476b = autoWidget2.vm.f6127b.amount;
                refundParams.c = autoWidget2.vm.f6127b.time;
                refundParams.d = autoWidget2.vm.f6127b.remark;
                Intent intent = new Intent(autoWidget2.mContext, (Class<?>) RefundSearchActivity.class);
                intent.putExtra(AutoWidget.INIT_AUTO, true);
                intent.putExtra(AutoWidget.INIT_AUTO_DATA, refundParams);
                intent.putExtra(RefundSearchActivity.INIT_DETAIL_TYPE, autoWidget2.vm.f6127b.detailType != 0 ? 0 : 1);
                if (!(autoWidget2.mContext instanceof Activity)) {
                    intent.addFlags(268435456);
                    intent.addFlags(8388608);
                }
                autoWidget2.mContext.startActivity(intent);
                autoWidget2.hide();
                AutoService.l();
                break;
            case 2:
                AutoWidget autoWidget3 = this.f2020b;
                autoWidget3.preSave();
                BxParams bxParams = new BxParams();
                bxParams.d = autoWidget3.vm.a();
                bxParams.f2143b = autoWidget3.vm.f6127b.account.getTarget() == null ? -1L : autoWidget3.vm.f6127b.account.getTarget().id;
                bxParams.f2142a = autoWidget3.vm.f6127b.amount;
                bxParams.c = autoWidget3.vm.f6127b.time;
                bxParams.f2144e = autoWidget3.vm.f6127b.detailType;
                Intent intent2 = new Intent(autoWidget3.mContext, (Class<?>) PreActivity.class);
                intent2.putExtra(AutoWidget.INIT_AUTO, true);
                intent2.putExtra(AutoWidget.INIT_AUTO_DATA, bxParams);
                if (!(autoWidget3.mContext instanceof Activity)) {
                    intent2.addFlags(268435456);
                    intent2.addFlags(8388608);
                }
                autoWidget3.mContext.startActivity(intent2);
                autoWidget3.hide();
                AutoService.l();
                break;
            case 3:
                AutoWidget autoWidget4 = this.f2020b;
                autoWidget4.preSave();
                BxParams bxParams2 = new BxParams();
                bxParams2.d = autoWidget4.vm.a();
                bxParams2.f2143b = autoWidget4.vm.f6127b.account.getTarget() == null ? -1L : autoWidget4.vm.f6127b.account.getTarget().id;
                bxParams2.f2142a = autoWidget4.vm.f6127b.amount;
                bxParams2.c = autoWidget4.vm.f6127b.time;
                Intent intent3 = new Intent(autoWidget4.mContext, (Class<?>) BxActivity.class);
                intent3.putExtra(AutoWidget.INIT_AUTO, true);
                intent3.putExtra(AutoWidget.INIT_AUTO_DATA, bxParams2);
                if (!(autoWidget4.mContext instanceof Activity)) {
                    intent3.addFlags(268435456);
                    intent3.addFlags(8388608);
                }
                autoWidget4.mContext.startActivity(intent3);
                autoWidget4.hide();
                AutoService.l();
                break;
            default:
                this.f2020b.startEnterAnimation();
                break;
        }
    }
}
