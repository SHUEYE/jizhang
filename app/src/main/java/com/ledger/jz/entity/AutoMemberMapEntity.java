package com.ledger.jz.entity;

import io.objectbox.BoxStore;
import io.objectbox.annotation.Entity;
import io.objectbox.relation.ToMany;

/* JADX INFO: loaded from: classes3.dex */
@Entity
public class AutoMemberMapEntity {
    transient BoxStore __boxStore;
    public long id;
    public ToMany<MemberEntity> members = new ToMany<>(this, AutoMemberMapEntity_.members);
    public String text;
}
