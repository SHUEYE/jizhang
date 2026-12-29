package com.ledger.jz.setting;

import android.content.DialogInterface;
import com.ledger.jz.entity.ConfigEntity;
import com.ledger.jz.widget.appwidget.AppWidget;

/* JADX INFO: loaded from: classes3.dex */
public final class v0 implements DialogInterface.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2394a;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [com.ledger.jz.chart.g.run():void, com.ledger.jz.setting.auto.AutoDraftActivity.onOptionsItemSelected(android.view.MenuItem):boolean, com.ledger.jz.setting.auto.SmsActivity.onOptionsItemSelected(android.view.MenuItem):boolean] */
    public /* synthetic */ v0(int i10) {
        this.f2394a = i10;
    }
    public final void onClick(DialogInterface dialogInterface, int i10) {
        switch (this.f2394a) {
            case 0:
                ConfigEntity configEntityS = com.ledger.jz.core.state.d.s();
                if (configEntityS.weekStart != i10) {
                    configEntityS.weekStart = i10;
                    com.ledger.jz.core.db.h.n(ConfigEntity.class).j(configEntityS);
                    da.e.b().e(new com.ledger.jz.core.event.u());
                    AppWidget.c(false, true);
                    com.ledger.jz.core.util.g.a(new com.ledger.jz.core.db.e(18));
                }
                break;
            case 1:
                com.ledger.jz.core.util.g.a(new com.ledger.jz.core.db.e(10));
                break;
            default:
                com.ledger.jz.core.util.g.a(new com.ledger.jz.core.db.e(11));
                break;
        }
    }
}
