package e4;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.alicloud.databox.opensdk.AliyunpanAction;
import kotlin.reflect.w;

/* JADX INFO: loaded from: classes3.dex */
public final class b extends BroadcastReceiver {
    public final void onReceive(Context context, Intent intent) {
        String action = intent.getAction();
        if (action == null) {
            return;
        }
        int i10 = a.f6209a[AliyunpanAction.valueOf(action).ordinal()];
        if (i10 == 1) {
            j7.c.b("AliyunpanHelper").q(4, "授权成功", new Object[0]);
            if (com.ledger.jz.core.state.d.b("backup_tip_ali_invalid", false)) {
                com.ledger.jz.core.state.d.A(Boolean.FALSE, "backup_tip_ali_invalid");
            }
            da.e.b().e(new f4.c("ali", null, true));
            return;
        }
        if (i10 == 2) {
            w.L("AliyunpanHelper", "登录状态失效");
            return;
        }
        if (i10 == 3) {
            w.L("AliyunpanHelper", "授权取消");
            da.e.b().e(new f4.c("ali", "授权取消", false));
            return;
        }
        if (i10 != 4) {
            if (i10 != 5) {
                return;
            }
            w.L("AliyunpanHelper", "授权状态重置");
        } else {
            String str = "授权失败:" + intent.getStringExtra("message");
            w.L("AliyunpanHelper", str);
            da.e.b().e(new f4.c("ali", str, false));
        }
    }
}
