package com.cxincx.jz.entity;

import io.objectbox.BoxStore;
import io.objectbox.annotation.Entity;
import io.objectbox.relation.ToOne;

/* JADX INFO: loaded from: classes3.dex */
@Entity
public class AutoBookMapEntity {
    transient BoxStore __boxStore;
    public ToOne<AccountBookEntity> book;
    public long id;
    public String text;

    public AutoBookMapEntity() {
        this.book = new ToOne<>(this, AutoBookMapEntity_.book);
    }

    public AutoBookMapEntity(String str, AccountBookEntity accountBookEntity) {
        ToOne<AccountBookEntity> toOne = new ToOne<>(this, AutoBookMapEntity_.book);
        this.book = toOne;
        this.text = str;
        toOne.setTarget(accountBookEntity);
    }
}
