package com.tencent.cloud.qcloudasrsdk.onesentence.common;

/* JADX INFO: loaded from: classes2.dex */
public enum QCloudSourceType {
    QCloudSourceTypeUrl(0),
    QCloudSourceTypeData(1);

    private int source;

    QCloudSourceType(int i10) {
        this.source = i10;
    }

    public int getSource() {
        return this.source;
    }

    public void setSource(int i10) {
        this.source = i10;
    }
}
