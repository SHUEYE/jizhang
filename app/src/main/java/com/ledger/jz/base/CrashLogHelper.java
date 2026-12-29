package com.ledger.jz.base;

import android.app.Activity;
import android.app.Application;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.DialogInterface;
import android.content.SharedPreferences;
import android.content.pm.PackageInfo;
import android.graphics.Typeface;
import android.os.Build;
import android.text.TextUtils;
import android.util.Log;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.appcompat.app.AlertDialog;
import com.hjq.toast.Toaster;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public final class CrashLogHelper {
    private static final String PREF_NAME = "jz_crash_log";
    private static final String KEY_LAST_CRASH = "last_crash";
    private static boolean sInstalled = false;

    private CrashLogHelper() {
    }

    public static void install(final Application app) {
        if (sInstalled || app == null) {
            return;
        }
        sInstalled = true;
        final Thread.UncaughtExceptionHandler prev = Thread.getDefaultUncaughtExceptionHandler();
        Thread.setDefaultUncaughtExceptionHandler(new Thread.UncaughtExceptionHandler() {
            @Override
            public void uncaughtException(Thread thread, Throwable throwable) {
                try {
                    String ver = "";
                    try {
                        PackageInfo pi = app.getPackageManager().getPackageInfo(app.getPackageName(), 0);
                        ver = pi.versionName + " (" + pi.versionCode + ")";
                    } catch (Throwable ignored) {
                    }
                    String time = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.CHINA).format(new Date());
                    String header = "Time: " + time
                            + "\nApp: " + app.getPackageName() + " " + ver
                            + "\nDevice: " + Build.MANUFACTURER + " " + Build.MODEL + " (Android " + Build.VERSION.RELEASE + ", API " + Build.VERSION.SDK_INT + ")"
                            + "\nThread: " + (thread != null ? thread.getName() : "unknown")
                            + "\n\n";
                    String trace = header + Log.getStackTraceString(throwable);
                    SharedPreferences sp = app.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);
                    sp.edit().putString(KEY_LAST_CRASH, trace).commit();
                } catch (Throwable ignored) {
                }
                if (prev != null) {
                    prev.uncaughtException(thread, throwable);
                }
            }
        });
    }

    public static void showIfHasCrash(final Activity activity) {
        if (activity == null || activity.isFinishing() || activity.isDestroyed()) {
            return;
        }
        try {
            final SharedPreferences sp = activity.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);
            final String trace = sp.getString(KEY_LAST_CRASH, "");
            if (TextUtils.isEmpty(trace)) {
                return;
            }
            TextView tv = new TextView(activity);
            tv.setText(trace);
            tv.setTextSize(11.5f);
            tv.setTypeface(Typeface.MONOSPACE);
            tv.setTextIsSelectable(true);
            int pad = (int) (16 * activity.getResources().getDisplayMetrics().density);
            tv.setPadding(pad, pad, pad, pad);

            ScrollView sv = new ScrollView(activity);
            sv.addView(tv);

            new AlertDialog.Builder(activity)
                    .setTitle("上次闪退报错日志")
                    .setView(sv)
                    .setPositiveButton("复制日志", new DialogInterface.OnClickListener() {
                        @Override
                        public void onClick(DialogInterface dialog, int which) {
                            try {
                                ClipboardManager cm = (ClipboardManager) activity.getSystemService(Context.CLIPBOARD_SERVICE);
                                if (cm != null) {
                                    cm.setPrimaryClip(ClipData.newPlainText("crash_log", trace));
                                    Toaster.show((CharSequence) "已复制崩溃日志");
                                }
                            } catch (Throwable ignored) {
                            }
                            sp.edit().remove(KEY_LAST_CRASH).commit();
                        }
                    })
                    .setNeutralButton("清除并关闭", new DialogInterface.OnClickListener() {
                        @Override
                        public void onClick(DialogInterface dialog, int which) {
                            sp.edit().remove(KEY_LAST_CRASH).commit();
                        }
                    })
                    .setNegativeButton("保留下次再看", null)
                    .show();
        } catch (Throwable ignored) {
        }
    }
}
