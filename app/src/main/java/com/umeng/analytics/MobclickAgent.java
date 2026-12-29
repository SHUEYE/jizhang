package com.umeng.analytics;
import android.content.Context;
import java.util.Map;
public class MobclickAgent {
    public enum PageMode { AUTO, MANUAL, LEGACY_AUTO, LEGACY_MANUAL }
    public static void onEvent(Context c, String id) {}
    public static void onEvent(Context c, String id, String label) {}
    public static void onEvent(Context c, String id, Map<String, String> map) {}
    public static void onEventObject(Context c, String id, Map<String, Object> map) {}
    public static void onPageStart(String name) {}
    public static void onPageEnd(String name) {}
    public static void onResume(Context c) {}
    public static void onPause(Context c) {}
    public static void setPageCollectionMode(PageMode m) {}
    public static void onProfileSignIn(String id) {}
    public static void onProfileSignOff() {}
    public static void reportError(Context c, Throwable t) {}
    public static void reportError(Context c, String s) {}
    public static void setCatchUncaughtExceptions(boolean b) {}
}
