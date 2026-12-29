package com.cxincx.jz.entity;

import android.text.TextUtils;
import io.objectbox.annotation.Entity;

/* JADX INFO: loaded from: classes3.dex */
@Entity
public class LocationEntity {
    public String address;
    public String addressDetail;
    public long id;
    public double latitude;
    public double longitude;

    public final String a() {
        if (com.cxincx.jz.core.state.d.d) {
            return TextUtils.isEmpty(this.addressDetail) ? this.address : this.addressDetail;
        }
        return TextUtils.isEmpty(this.address) ? this.addressDetail : this.address;
    }
}
