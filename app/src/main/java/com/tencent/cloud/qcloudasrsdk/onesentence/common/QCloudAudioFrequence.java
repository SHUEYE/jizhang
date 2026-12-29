package com.tencent.cloud.qcloudasrsdk.onesentence.common;

/* JADX INFO: loaded from: classes2.dex */
public enum QCloudAudioFrequence {
    QCloudAudioFrequence8k(2, "8k_zh"),
    QCloudAudioFrequence16k(1, "16k_zh");

    private int code;
    private String frequence;

    QCloudAudioFrequence(int i10, String str) {
        this.code = i10;
        this.frequence = str;
    }

    public String getFrequence() {
        return this.frequence;
    }
}
