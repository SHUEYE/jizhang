package com.cxincx.jz.entity;

import com.cxincx.jz.setting.auto.parser.AutoDraftModel;
import io.objectbox.annotation.Entity;
import java.util.Date;

/* JADX INFO: loaded from: classes3.dex */
@Entity
public class AutoDraftEntity {
    public String appName;
    public int iconRes;
    public long id;
    public AutoDraftModel model;
    public String packageName;
    public boolean read;
    public Date time;
}
