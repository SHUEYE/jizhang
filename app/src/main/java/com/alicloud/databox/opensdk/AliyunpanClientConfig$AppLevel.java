package com.alicloud.databox.opensdk;


/* JADX INFO: loaded from: classes3.dex */
public enum AliyunpanClientConfig$AppLevel {
    DEFAULT(3, 900),
    APPROVAL(6, 14400),
    RISK(2, 900);

    private final int downloadTaskLimit;
    private final int downloadUrlExpireSec;

    AliyunpanClientConfig$AppLevel(int i10, int i11) {
        this.downloadTaskLimit = i10;
        this.downloadUrlExpireSec = i11;
    }

    public final int getDownloadTaskLimit() {
        return this.downloadTaskLimit;
    }

    public final int getDownloadUrlExpireSec() {
        return this.downloadUrlExpireSec;
    }
}
