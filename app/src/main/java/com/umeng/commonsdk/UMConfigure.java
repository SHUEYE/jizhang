package com.umeng.commonsdk;
import android.content.Context;
public class UMConfigure {
    public static final int DEVICE_TYPE_PHONE = 1;
    public static void init(Context c, String key, String channel, int type, String secret) {}
    public static void preInit(Context c, String key, String channel) {}
    public static void setLogEnabled(boolean b) {}
    public static String getUMIDString(Context c) { return ""; }
    public static void submitPolicyGrantResult(Context c, boolean b) {}
    public static void enableIccidCollection(boolean b) {}
    public static void setEncryptEnabled(boolean b) {}
    public static void setProcessEvent(boolean b) {}
}
