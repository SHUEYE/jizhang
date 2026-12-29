package com.cxincx.jz.setting.auto.service;

import android.app.Notification;
import android.content.ComponentName;
import android.content.Context;
import android.os.Bundle;
import android.provider.Settings;
import android.service.notification.NotificationListenerService;
import android.service.notification.StatusBarNotification;
import android.text.TextUtils;
import com.cxincx.jz.core.db.q;
import com.cxincx.jz.entity.AppConfigEntity;
import com.cxincx.jz.setting.auto.AutoWidget;
import com.cxincx.jz.setting.auto.parser.ParserModel;
import com.hjq.toast.Toaster;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import kotlin.reflect.w;

/**
 * Listens to system payment/receipt notifications (WeChat, Alipay, UnionPay, Banks)
 * and pops up AutoWidget with full cross-channel deduplication against AutoService.
 */
public class BillNotificationListenerService extends NotificationListenerService {

    private final ExecutorService mExecutor = Executors.newSingleThreadExecutor();

    public static boolean isNotificationAccessGranted(Context context) {
        if (context == null) {
            return false;
        }
        try {
            String flat = Settings.Secure.getString(context.getContentResolver(), "enabled_notification_listeners");
            if (TextUtils.isEmpty(flat)) {
                return false;
            }
            String expected = new ComponentName(context, BillNotificationListenerService.class).flattenToString();
            String pkgPrefix = context.getPackageName() + "/";
            String[] names = flat.split(":");
            for (String name : names) {
                if (expected.equals(name) || (name.startsWith(pkgPrefix) && name.contains("BillNotificationListenerService"))) {
                    return true;
                }
            }
        } catch (Throwable ignored) {
        }
        return false;
    }

    @Override
    public void onNotificationPosted(StatusBarNotification sbn) {
        if (sbn == null || AutoService.f2065s || AutoWidget.sShowing) {
            return;
        }
        final String pkg = sbn.getPackageName();
        if (TextUtils.isEmpty(pkg) || pkg.equals(getPackageName())) {
            return;
        }
        Notification notification = sbn.getNotification();
        if (notification == null) {
            return;
        }
        int flags = notification.flags;
        if ((flags & Notification.FLAG_ONGOING_EVENT) != 0
                || (flags & Notification.FLAG_GROUP_SUMMARY) != 0) {
            return;
        }
        Bundle extras = notification.extras;
        if (extras == null) {
            return;
        }
        CharSequence titleCs = extras.getCharSequence(Notification.EXTRA_TITLE);
        CharSequence textCs = extras.getCharSequence(Notification.EXTRA_BIG_TEXT);
        if (TextUtils.isEmpty(textCs)) {
            textCs = extras.getCharSequence(Notification.EXTRA_TEXT);
        }
        final String title = titleCs != null ? titleCs.toString() : "";
        final String content = textCs != null ? textCs.toString() : "";
        if (TextUtils.isEmpty(title) && TextUtils.isEmpty(content)) {
            return;
        }

        mExecutor.execute(() -> handleNotification(pkg, title, content));
    }

    private void handleNotification(String pkg, String title, String content) {
        try {
            if (AutoService.f2065s || AutoWidget.sShowing) {
                return;
            }
            if (!AppConfigEntity.a(NotificationBillParser.KEY_NOTIFY_ENABLE, false)) {
                return;
            }
            boolean allowWeChat = AppConfigEntity.a(NotificationBillParser.KEY_NOTIFY_WECHAT, true);
            boolean allowAlipay = AppConfigEntity.a(NotificationBillParser.KEY_NOTIFY_ALIPAY, true);
            boolean allowBank = AppConfigEntity.a(NotificationBillParser.KEY_NOTIFY_BANK, true);
            if (!NotificationBillParser.isPackageAllowed(pkg, allowWeChat, allowAlipay, allowBank)) {
                return;
            }
            if (!Settings.canDrawOverlays(this)) {
                return;
            }

            NotificationBillParser.ParsedNotification parsed = NotificationBillParser.parseRaw(pkg, title, content);
            if (parsed == null) {
                return;
            }
            ParserModel pm = NotificationBillParser.toParserModel(parsed);
            if (pm == null || pm.entity == null || AutoWidget.sShowing) {
                return;
            }

            String billKey = AutoService.buildBillKey(pm);
            if (AutoService.isRecentDuplicateBill(billKey)) {
                w.K("[notify] duplicate billKey return");
                return;
            }

            long existId = q.Q(pm.entity, pm);
            if (existId > 0 && !com.cxincx.jz.core.state.d.f9459o) {
                Toaster.show(com.cxincx.jz.R.string.auto_tip_already_add);
                return;
            }

            AutoService.recordRecognizedBill(billKey);
            AutoWidget.sShowing = true;
            final String rawInfo = title + " | " + content;
            com.cxincx.jz.core.util.i.t(() -> {
                try {
                    new AutoWidget(BillNotificationListenerService.this, pm, existId, 0, pkg, rawInfo).show();
                } catch (Throwable t) {
                    AutoWidget.sShowing = false;
                    w.H(t instanceof Exception ? (Exception) t : new RuntimeException(t));
                }
            });
        } catch (Throwable t) {
            w.H(t instanceof Exception ? (Exception) t : new RuntimeException(t));
        }
    }

    @Override
    public void onDestroy() {
        super.onDestroy();
        mExecutor.shutdownNow();
    }
}
