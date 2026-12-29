package com.cxincx.jz.entity;

import io.objectbox.annotation.Entity;

/* JADX INFO: loaded from: classes3.dex */
@Entity
public class DetailRestartConfig {
    public long id;
    public boolean clearAmount = true;
    public boolean clearImage = true;
    public boolean clearRemark = true;
    public boolean clearDate = false;
    public boolean clearTag = false;
    public boolean clearShop = false;
    public boolean clearMember = false;
}
