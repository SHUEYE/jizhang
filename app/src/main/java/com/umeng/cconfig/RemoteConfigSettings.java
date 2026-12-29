package com.umeng.cconfig;
public class RemoteConfigSettings {
    public static class Builder {
        public Builder setAutoUpdateModeEnabled(boolean b) { return this; }
        public RemoteConfigSettings build() { return new RemoteConfigSettings(); }
    }
}
