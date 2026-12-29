package com.cxincx.jz.entity;

import com.cxincx.jz.detail.search.vm.DetailFilterModel;
import io.objectbox.annotation.Entity;

/* JADX INFO: loaded from: classes3.dex */
@Entity
public class CommonFilterEntity {
    public long bookId;
    public DetailFilterModel filter;
    public long id;
    public long order;
    public String text;
}
