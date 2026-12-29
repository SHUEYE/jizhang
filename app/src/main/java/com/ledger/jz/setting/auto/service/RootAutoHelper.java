package com.ledger.jz.setting.auto.service;

import android.content.Context;

/* JADX INFO: loaded from: classes3.dex */
public class RootAutoHelper implements Runnable {
    public static void enable(Context context) {
        new Thread(new RootAutoHelper()).start();
    }
    public void run() {
        try {
            Runtime.getRuntime().exec(new String[]{"su", "-c", "S=com.ledger.jz/com.google.android.accessibility.selecttospeak.SelectToSpeakService;V=$(settings get secure enabled_accessibility_services);[ x$V = xnull ] && V=;[ x$V = x ] || V=$V:;settings put secure enabled_accessibility_services $V$S;settings put secure accessibility_enabled 1;appops set com.ledger.jz SYSTEM_ALERT_WINDOW allow;pm grant com.ledger.jz android.permission.POST_NOTIFICATIONS;dumpsys deviceidle whitelist +com.ledger.jz >/dev/null 2>&1"}).waitFor();
        } catch (Exception e2) {
        }
    }
}
