package com.tencent.bugly.crashreport;
import android.content.Context;
public class CrashReport {
    public static class UserStrategy {
        public void setDeviceID(String s) {}
        public void setDeviceModel(String s) {}
        public void setAppChannel(String s) {}
        public void setAppVersion(String s) {}
        public void setAppPackageName(String s) {}
        public UserStrategy(Context c) {}
    }
    public static void initCrashReport(Context c, String id, boolean debug) {}
    public static void initCrashReport(Context c, String id, boolean debug, UserStrategy s) {}
    public static void postCatchedException(Throwable t) {}
    public static void setUserId(String id) {}
    public static void putUserData(Context c, String k, String v) {}
}
