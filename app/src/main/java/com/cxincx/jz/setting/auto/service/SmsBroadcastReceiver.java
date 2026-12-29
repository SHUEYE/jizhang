package com.cxincx.jz.setting.auto.service;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.telephony.SmsMessage;
import android.text.TextUtils;
import androidx.appcompat.app.f;
import com.cxincx.jz.setting.auto.accessibility.e;
import com.cxincx.jz.entity.SmsEntity;
import com.cxincx.jz.setting.auto.parser.a;
import com.hjq.toast.Toaster;
import d3.b;
import j7.c;
import kotlin.reflect.w;
import o1.h;
import com.cxincx.jz.core.util.g;
import com.cxincx.jz.core.state.d;

/* JADX INFO: loaded from: classes3.dex */
public class SmsBroadcastReceiver extends BroadcastReceiver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f2084a = 0;

    public static SmsEntity a(long j3, String str) {
        if (new a().v(0L, str) == null) {
            return null;
        }
        if (!TextUtils.isEmpty(d.s().smsFilter)) {
            for (String str2 : d.s().smsFilter.split("\n")) {
                if (str.contains(str2)) {
                    w.K("sms filter:" + str2);
                    return null;
                }
            }
        }
        SmsEntity smsEntity = new SmsEntity();
        smsEntity.content = str;
        smsEntity.read = false;
        smsEntity.time = j3;
        return smsEntity;
    }
    public final void onReceive(Context context, Intent intent) {
        SmsMessage[] smsMessageArr = null;
        if (d.b("open_sms", false)) {
            if (!o1.a.o()) {
                AutoService.p();
                if (!AutoService.f2064r) {
                    w.x("[sms] no vip, stop");
                    d.E(false);
                    d.A(Boolean.FALSE, "open_sms");
                    Toaster.show(com.cxincx.jz.R.string.auto_no_vip_sms);
                    return;
                }
            } else if (o1.a.m()) {
                w.x("[sms] vip time out");
                d.E(false);
                d.A(Boolean.FALSE, "open_sms");
                Toaster.show(com.cxincx.jz.R.string.auto_no_vip_sms_limit);
                return;
            }
            try {
                Object[] objArr = (Object[]) intent.getExtras().get("pdus");
                if (objArr != null) {
                    smsMessageArr = new SmsMessage[objArr.length];
                    for (int i10 = 0; i10 < objArr.length; i10++) {
                        smsMessageArr[i10] = SmsMessage.createFromPdu((byte[]) objArr[i10]);
                    }
                } else {
                    smsMessageArr = null;
                }
            } catch (Exception e2) {
                b.f(e2);
            }
            if (smsMessageArr == null || smsMessageArr.length <= 0) {
                return;
            }
            StringBuilder sb = new StringBuilder();
            for (SmsMessage smsMessage : smsMessageArr) {
                if (smsMessage != null) {
                    String displayMessageBody = smsMessage.getDisplayMessageBody();
                    if (displayMessageBody == null) {
                        displayMessageBody = smsMessage.getMessageBody();
                    }
                    if (displayMessageBody != null) {
                        sb.append(displayMessageBody);
                    }
                }
            }
            long timestampMillis = 0;
            try {
                timestampMillis = smsMessageArr[0].getTimestampMillis();
                c.a("get sms timestamp:" + timestampMillis);
            } catch (Exception e5) {
                w.H(e5);
            }
            String strReplace = sb.toString().replace("\r", "").replace("\n", "");
            StringBuilder sbX = f.x("content:", strReplace, " time:");
            sbX.append(h.y(timestampMillis));
            c.a(sbX.toString());
            if (TextUtils.isEmpty(strReplace)) {
                return;
            }
            g.a(new e(context, strReplace, timestampMillis));
        }
    }
}
