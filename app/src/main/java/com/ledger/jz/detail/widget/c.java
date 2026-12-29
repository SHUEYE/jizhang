package com.ledger.jz.detail.widget;

import android.content.Intent;
import androidx.core.content.pm.ShortcutInfoCompat;
import androidx.core.graphics.drawable.IconCompat;
import com.ledger.jz.base.XXBaseActivity;
import com.ledger.jz.detail.DetailCreateActivity;

/* JADX INFO: loaded from: classes3.dex */
public abstract class c {
    public static ShortcutInfoCompat a(XXBaseActivity xXBaseActivity) {
        Intent intent = new Intent(xXBaseActivity, (Class<?>) DetailCreateActivity.class);
        intent.setAction("android.intent.action.VIEW");
        if (!f1.b.p()) {
            intent.addFlags(8388608);
        }
        return new ShortcutInfoCompat.Builder(xXBaseActivity, "jz_detail_create").setIcon(IconCompat.createWithResource(xXBaseActivity, com.ledger.jz.R.mipmap.ic_detail_create_shortcut)).setShortLabel(xXBaseActivity.getString(com.ledger.jz.R.string.shortcut_create)).setIntent(intent).build();
    }
}
