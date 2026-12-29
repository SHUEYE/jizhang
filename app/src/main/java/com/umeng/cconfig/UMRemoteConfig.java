package com.umeng.cconfig;
import android.content.Context;
import com.umeng.cconfig.listener.OnConfigStatusChangedListener;
public class UMRemoteConfig {
    private static final UMRemoteConfig INST = new UMRemoteConfig();
    public static UMRemoteConfig getInstance() { return INST; }
    public void init(Context c) {}
    public void setConfigSettings(RemoteConfigSettings s) {}
    public void setDefaults(int resId) {}
    public void setOnNewConfigfecthed(OnConfigStatusChangedListener l) {}
    public void activeFetchConfig() {}
    public String getConfigValue(String key) { return null; }
}
