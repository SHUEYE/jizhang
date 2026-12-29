package com.cxincx.jz.setting.auto;

import android.content.Context;
import com.cxincx.jz.entity.DetailEntity;
import com.cxincx.jz.entity.SmsEntity;
import com.cxincx.jz.setting.auto.parser.ParserModel;
import com.hjq.toast.Toaster;
import java.util.Date;

/* JADX INFO: loaded from: classes3.dex */
public final class j0 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.cxincx.jz.setting.auto.parser.a f2043a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ SmsEntity f2044b;
    public final /* synthetic */ Context c;
    public final /* synthetic */ int d;

    public j0(Context context, SmsEntity smsEntity, int i10, com.cxincx.jz.setting.auto.parser.a aVar) {
        this.f2043a = aVar;
        this.f2044b = smsEntity;
        this.c = context;
        this.d = i10;
    }
    public final void run() {
        long jP;
        com.cxincx.jz.setting.auto.parser.a aVar = this.f2043a;
        if (aVar == null) {
            aVar = new com.cxincx.jz.setting.auto.parser.a();
        }
        SmsEntity smsEntity = this.f2044b;
        ParserModel parserModelV = aVar.v(smsEntity.time, smsEntity.content);
        if (parserModelV == null) {
            d3.b.b("sms_result", "value", "fail");
            com.cxincx.jz.core.util.i.t(new com.cxincx.jz.chart.g(15, this));
            return;
        }
        DetailEntity detailEntity = parserModelV.entity;
        if (detailEntity.time == null) {
            detailEntity.time = new Date();
            jP = com.cxincx.jz.core.db.q.Q(parserModelV.entity, parserModelV);
        } else {
            jP = com.cxincx.jz.core.db.q.P(detailEntity, parserModelV, false);
        }
        long j3 = jP;
        if (j3 > 0 && !com.cxincx.jz.core.state.d.f9459o) {
            Toaster.show(com.cxincx.jz.R.string.auto_tip_already_add);
            return;
        }
        AutoWidget.sShowing = true;
        if (j3 <= 0) {
            d3.b.b("sms_result", "value", "success");
        }
        com.cxincx.jz.core.util.i.t(new com.cxincx.jz.setting.auto.accessibility.e(this, parserModelV, j3, 2));
    }
}
