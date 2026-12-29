package com.ledger.jz.setting.backup.manager;

import androidx.annotation.Keep;
import com.ledger.jz.utils.a;

/* JADX INFO: loaded from: classes3.dex */
@Keep
public class QuickSyncManager$Data {
    public String id;
    public String name;
    public long time;

    public static String build(String str, String str2, long j3) {
        QuickSyncManager$Data quickSyncManager$Data = new QuickSyncManager$Data();
        quickSyncManager$Data.id = str2;
        quickSyncManager$Data.name = str;
        quickSyncManager$Data.time = j3;
        return a.f(quickSyncManager$Data);
    }

    public String getDisplayName() {
        return i4.a.a(this.name);
    }
}
