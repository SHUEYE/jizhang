package com.ledger.jz.detail.vm;

import android.os.Bundle;
import androidx.annotation.NonNull;
import com.ledger.base.activity.BaseViewModel;

/* JADX INFO: loaded from: classes3.dex */
public class DetailCurrencyViewModel extends BaseViewModel {
    public double mAccountAmount;
    public double mAccountAmount2;
    public int mAccountCurrency;
    public int mAccountCurrency2;
    public double mAmount;
    public int mCurrency;
    public double mCurrencyAmount;
    public int mDetailType;

    public double getAccountAmount() {
        return this.mAccountAmount;
    }

    public double getAccountAmount2() {
        return this.mAccountAmount2;
    }

    public int getAccountCurrency() {
        return this.mAccountCurrency;
    }

    public int getAccountCurrency2() {
        return this.mAccountCurrency2;
    }

    public double getAmount() {
        return this.mAmount;
    }

    public int getCurrency() {
        return this.mCurrency;
    }

    public double getCurrencyAmount() {
        return this.mCurrencyAmount;
    }

    public int getDetailType() {
        return this.mDetailType;
    }
    public void loadData() {
    }

    public void setAccountAmount(double d) {
        this.mAccountAmount = d;
        if (com.ledger.jz.setting.currency.c.i(this.mAccountCurrency)) {
            this.mAmount = this.mAccountAmount;
        }
        if (this.mAccountCurrency2 == this.mAccountCurrency) {
            this.mAccountAmount2 = this.mAccountAmount;
        }
    }

    public void setAccountAmount2(double d) {
        this.mAccountAmount2 = d;
        if (com.ledger.jz.setting.currency.c.i(this.mAccountCurrency2)) {
            this.mAmount = this.mAccountAmount2;
        }
        if (this.mAccountCurrency == this.mAccountCurrency2) {
            this.mAccountAmount = this.mAccountAmount2;
        }
    }

    public void setAmount(double d) {
        this.mAmount = d;
        if (com.ledger.jz.setting.currency.c.i(this.mAccountCurrency)) {
            this.mAccountAmount = this.mAmount;
        }
        if (com.ledger.jz.setting.currency.c.i(this.mAccountCurrency2)) {
            this.mAccountAmount2 = this.mAmount;
        }
    }
    public void setArguments(@NonNull Bundle bundle) {
        this.mAmount = bundle.getDouble("init");
        this.mCurrencyAmount = bundle.getDouble("init2");
        this.mCurrency = bundle.getInt("init3");
        this.mAccountCurrency = bundle.getInt("init4");
        this.mAccountCurrency2 = bundle.getInt("init5");
        this.mAccountAmount = bundle.getDouble("init6");
        this.mAccountAmount2 = bundle.getDouble("init7");
        this.mDetailType = bundle.getInt("init8");
    }

    public void setCurrency(int i10) {
        this.mCurrency = i10;
        setCurrencyAmount(this.mCurrencyAmount);
    }

    public void setCurrencyAmount(double d) {
        this.mCurrencyAmount = d;
        this.mAmount = com.ledger.jz.setting.currency.c.a(d, this.mCurrency);
        this.mAccountAmount = com.ledger.jz.setting.currency.c.b(this.mCurrencyAmount, this.mCurrency, this.mAccountCurrency);
        this.mAccountAmount2 = com.ledger.jz.setting.currency.c.b(this.mCurrencyAmount, this.mCurrency, this.mAccountCurrency2);
    }
}
