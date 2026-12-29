package com.cxincx.jz.entity;

import io.objectbox.annotation.Entity;

/* JADX INFO: loaded from: classes3.dex */
@Entity
public class AccountGroupEntity {
    public static final int CUSTOM_ID_START = 100;
    public boolean close;
    public long id;
    public String name;
    public int order;
    public String remark;

    public AccountGroupEntity() {
    }

    public AccountGroupEntity(long j3, int i10, String str) {
        this.id = j3;
        this.order = i10;
        this.name = str;
    }

    public static int a(int i10) {
        switch (i10) {
            case 0:
                return com.cxincx.jz.R.drawable.ic_account_cash;
            case 1:
                return com.cxincx.jz.R.drawable.ic_account_card;
            case 2:
                return com.cxincx.jz.R.drawable.ic_account_card2;
            case 3:
                return com.cxincx.jz.R.drawable.ic_account_net;
            case 4:
                return com.cxincx.jz.R.drawable.ic_account_card4;
            case 5:
                return com.cxincx.jz.R.drawable.ic_account_card3;
            case 6:
                return com.cxincx.jz.R.drawable.ic_account_cloud;
            case 7:
                return com.cxincx.jz.R.drawable.ic_account_borrow;
            default:
                return com.cxincx.jz.R.drawable.ic_account_custom;
        }
    }
}
