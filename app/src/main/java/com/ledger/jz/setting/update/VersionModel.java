package com.ledger.jz.setting.update;

import androidx.annotation.Keep;
import com.bumptech.glide.c;
import com.ledger.base.activity.BaseApplication;

/* JADX INFO: loaded from: classes3.dex */
@Keep
public class VersionModel {
    public String detail;
    public int forceVersion;
    public boolean isForce;
    public String url;
    public int versionCode;
    public String versionName;

    public String getDetail() {
        return this.detail;
    }

    public int getForceVersion() {
        return this.forceVersion;
    }

    public String getUrl() {
        return this.url;
    }

    public int getVersionCode() {
        return this.versionCode;
    }

    public String getVersionName() {
        return this.versionName;
    }

    public boolean isForce() {
        return this.isForce;
    }

    public boolean isNeedForceUpdate() {
        return this.isForce && c.c(BaseApplication.f1092a) <= this.forceVersion;
    }

    public void setDetail(String str) {
        this.detail = str;
    }

    public void setForce(boolean z4) {
        this.isForce = z4;
    }

    public void setForceVersion(int i10) {
        this.forceVersion = i10;
    }

    public void setUrl(String str) {
        this.url = str;
    }

    public void setVersionCode(int i10) {
        this.versionCode = i10;
    }

    public void setVersionName(String str) {
        this.versionName = str;
    }
}
