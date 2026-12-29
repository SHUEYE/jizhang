package com.ledger.jz.detail.vm;

import com.ledger.base.activity.BaseApplication;
import com.ledger.jz.entity.AccountBookEntity;
import com.ledger.jz.entity.CurrencyEntity;
import com.ledger.jz.entity.LocationEntity;
import com.ledger.jz.entity.ShopEntity;
import com.ledger.jz.entity.TagEntity;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public double f1575a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f1576b;
    public Calendar c;
    public AccountBookEntity d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ArrayList f1577e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public List f1578f;
    public CurrencyEntity g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public double f1579h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public ShopEntity f1580i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public double f1581j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public double f1582k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public LocationEntity f1583l;

    public static String c(List list) {
        return k0.a.B(list) ? BaseApplication.f1092a.getString(com.ledger.jz.R.string.detail_tag_none) : TagEntity.j(list);
    }

    public final double a() {
        return com.ledger.jz.setting.currency.c.j(b(), this.d) ? this.f1575a : this.f1579h;
    }

    public final int b() {
        CurrencyEntity currencyEntity = this.g;
        if (currencyEntity != null) {
            return (int) currencyEntity.id;
        }
        AccountBookEntity accountBookEntity = this.d;
        return accountBookEntity == null ? com.ledger.jz.core.state.d.s().a().currency : accountBookEntity.currency;
    }

    public final void d(int i10, int i11) {
        int iB = b();
        this.f1575a = com.ledger.jz.setting.currency.c.a(this.f1579h, iB);
        this.f1581j = com.ledger.jz.setting.currency.c.b(this.f1579h, iB, i10);
        this.f1582k = com.ledger.jz.setting.currency.c.b(this.f1579h, iB, i11);
    }
}
