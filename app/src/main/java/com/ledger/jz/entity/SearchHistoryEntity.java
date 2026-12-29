package com.ledger.jz.entity;

import io.objectbox.annotation.Entity;

/* JADX INFO: loaded from: classes3.dex */
@Entity
public class SearchHistoryEntity {
    public long bookId;
    public String filter;
    public long id;
    public long order;
    public String text;

    public SearchHistoryEntity() {
    }

    public SearchHistoryEntity(String str) {
        this.text = str;
        this.bookId = com.ledger.jz.core.state.d.s().a().id;
        this.order = System.currentTimeMillis();
    }
}
