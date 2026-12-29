package com.ledger.jz.detail.selector.base;

import android.content.Intent;
import com.ledger.jz.detail.DetailCreateActivity;
import com.ledger.jz.setting.auto.AutoWidget;
import com.ledger.jz.setting.auto.service.AutoService;

/* JADX INFO: loaded from: classes3.dex */
public final class c implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Intent f1480a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ BaseSelectDialog f1481b;

    public c(BaseSelectDialog baseSelectDialog, Intent intent) {
        this.f1481b = baseSelectDialog;
        this.f1480a = intent;
    }
    public final void run() {
        BaseSelectDialog baseSelectDialog = this.f1481b;
        if (baseSelectDialog.mAutoWidgetCallback != null) {
            baseSelectDialog.dismiss();
            AutoWidget autoWidget = (AutoWidget) ((j7.d) baseSelectDialog.mAutoWidgetCallback).c;
            autoWidget.preSave();
            com.ledger.jz.detail.vm.e eVarCreateDetailCreateParams = autoWidget.createDetailCreateParams();
            autoWidget.hide();
            AutoService.l();
            com.ledger.jz.detail.vm.e.f1586h = eVarCreateDetailCreateParams;
            eVarCreateDetailCreateParams.getClass();
            Intent intent = this.f1480a;
            eVarCreateDetailCreateParams.f1589e = intent.getExtras();
            eVarCreateDetailCreateParams.f1590f = intent.getComponent();
            Intent intent2 = new Intent(baseSelectDialog.getContext(), (Class<?>) DetailCreateActivity.class);
            intent2.putExtra(AutoWidget.INIT_AUTO, true);
            if (!baseSelectDialog.isFromActivity()) {
                intent2.addFlags(268435456);
                intent2.addFlags(8388608);
            }
            baseSelectDialog.getContext().startActivity(intent2);
        }
    }
}
