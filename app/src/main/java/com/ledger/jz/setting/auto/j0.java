package com.ledger.jz.setting.auto;

import android.content.Context;
import com.ledger.jz.entity.DetailEntity;
import com.ledger.jz.entity.SmsEntity;
import com.ledger.jz.setting.auto.parser.ParserModel;
import com.hjq.toast.Toaster;
import java.util.Date;

/* JADX INFO: loaded from: classes3.dex */
public final class j0 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.ledger.jz.setting.auto.parser.a f2043a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ SmsEntity f2044b;
    public final /* synthetic */ Context c;
    public final /* synthetic */ int d;

    public j0(Context context, SmsEntity smsEntity, int i10, com.ledger.jz.setting.auto.parser.a aVar) {
        this.f2043a = aVar;
        this.f2044b = smsEntity;
        this.c = context;
        this.d = i10;
    }
    public final void run() {
        long jP;
        com.ledger.jz.setting.auto.parser.a aVar = this.f2043a;
        if (aVar == null) {
            aVar = new com.ledger.jz.setting.auto.parser.a();
        }
        SmsEntity smsEntity = this.f2044b;
        ParserModel parserModelV = aVar.v(smsEntity.time, smsEntity.content);
        if (parserModelV == null) {
            d3.b.b("sms_result", "value", "fail");
            com.ledger.jz.core.util.i.t(new com.ledger.jz.chart.g(15, this));
            return;
        }
        DetailEntity detailEntity = parserModelV.entity;
        if (detailEntity.time == null) {
            detailEntity.time = new Date();
            jP = com.ledger.jz.core.db.q.Q(parserModelV.entity, parserModelV);
        } else {
            jP = com.ledger.jz.core.db.q.P(detailEntity, parserModelV, false);
        }
        long j3 = jP;
        if (j3 > 0 && !com.ledger.jz.core.state.d.f9459o) {
            Toaster.show(com.ledger.jz.R.string.auto_tip_already_add);
            return;
        }
        AutoWidget.sShowing = true;
        if (j3 <= 0) {
            d3.b.b("sms_result", "value", "success");
        }
        com.ledger.jz.core.util.i.t(new com.ledger.jz.setting.auto.accessibility.e(this, parserModelV, j3, 2));
    }
}
