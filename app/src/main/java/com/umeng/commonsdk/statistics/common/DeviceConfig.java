package com.umeng.commonsdk.statistics.common;
import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.provider.Settings;
public class DeviceConfig {
    public static String getAndroidId(Context c) {
        try { return Settings.Secure.getString(c.getContentResolver(), Settings.Secure.ANDROID_ID); } catch (Throwable t) { return ""; }
    }
    public static String getDeviceId(Context c) { return getAndroidId(c); }
    public static boolean checkPermission(Context c, String p) { return false; }
    public static boolean isOnline(Context c) {
        try {
            ConnectivityManager cm = (ConnectivityManager) c.getSystemService(Context.CONNECTIVITY_SERVICE);
            NetworkInfo ni = cm != null ? cm.getActiveNetworkInfo() : null;
            return ni != null && ni.isConnected();
        } catch (Throwable t) { return true; }
    }
}
