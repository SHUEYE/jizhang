package com.cxincx.jz.setting.push.tile;

import android.app.PendingIntent;
import android.content.Intent;
import androidx.annotation.RequiresApi;
import com.cxincx.jz.core.db.h;
import com.cxincx.jz.detail.DetailCreateActivity;
import com.hjq.toast.Toaster;
import f1.b;

/* JADX INFO: loaded from: classes3.dex */
@RequiresApi(api = 24)
public class DetailTemplateTile extends BaseTile {
    public final void onClick() {
        if (!h.w()) {
            Toaster.show(com.cxincx.jz.R.string.data_no_init);
            return;
        }
        if (!b.s(34)) {
            Intent intent = new Intent(this, (Class<?>) DetailCreateActivity.class);
            intent.putExtra("INIT_TEMPLATE", true);
            intent.setFlags(268435456);
            BaseTile.a(intent);
            startActivityAndCollapse(intent);
            return;
        }
        String strValueOf = String.valueOf(System.currentTimeMillis());
        Intent intent2 = new Intent(this, (Class<?>) DetailCreateActivity.class);
        intent2.putExtra("INIT_TEMPLATE", true);
        intent2.setAction(strValueOf);
        BaseTile.a(intent2);
        startActivityAndCollapse(PendingIntent.getActivity(this, 0, intent2, 201326592));
    }
}
