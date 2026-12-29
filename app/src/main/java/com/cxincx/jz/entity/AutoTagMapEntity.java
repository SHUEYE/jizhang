package com.cxincx.jz.entity;

import io.objectbox.BoxStore;
import io.objectbox.annotation.Entity;
import io.objectbox.relation.ToMany;

/* JADX INFO: loaded from: classes3.dex */
@Entity
public class AutoTagMapEntity {
    transient BoxStore __boxStore;
    public long id;
    public ToMany<TagEntity> tags = new ToMany<>(this, AutoTagMapEntity_.tags);
    public String text;
}
