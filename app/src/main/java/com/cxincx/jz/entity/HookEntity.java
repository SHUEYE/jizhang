package com.cxincx.jz.entity;

import com.cxincx.base.activity.BaseApplication;
import io.objectbox.annotation.Entity;

/* JADX INFO: loaded from: classes3.dex */
@Entity
public class HookEntity {
    public long time = System.currentTimeMillis();
    public String device = f1.b.k();
    public long id = com.bumptech.glide.c.c(BaseApplication.f1092a);
    public String uid = "";
}
