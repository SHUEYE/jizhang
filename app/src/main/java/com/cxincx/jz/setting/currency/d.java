package com.cxincx.jz.setting.currency;

import android.view.View;
import com.cxincx.jz.entity.CurrencyEntity;

/* JADX INFO: loaded from: classes3.dex */
public final class d implements v2.b, com.cxincx.base.adapter.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ CurrencyManageActivity f2155a;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [com.cxincx.jz.setting.currency.CurrencyManageActivity.onCreate(android.os.Bundle):void, com.cxincx.jz.setting.currency.CurrencyManageActivity.updateChildView(java.util.List<com.cxincx.jz.entity.CurrencyEntity>):void] */
    public /* synthetic */ d(CurrencyManageActivity currencyManageActivity) {
        this.f2155a = currencyManageActivity;
    }

    /* JADX DEBUG: Class process forced to load method for inline: com.cxincx.jz.setting.currency.CurrencyManageActivity.access$000(com.cxincx.jz.setting.currency.CurrencyManageActivity):void */
    public void i(Object obj) {
        if (((Boolean) obj).booleanValue()) {
            CurrencyManageActivity currencyManageActivity = this.f2155a;
            if (currencyManageActivity.isFinishingOrDestroyed()) {
                return;
            }
            currencyManageActivity.loadData();
        }
    }
    public void k(View view, int i10, Object obj, int i11) {
        CurrencyEntity currencyEntity = (CurrencyEntity) obj;
        CurrencyManageActivity currencyManageActivity = this.f2155a;
        if (i11 != 0) {
            currencyManageActivity.startActivityForResult(CurrencyEditActivity.create(currencyManageActivity.getActivity(), 0L), 0);
        } else {
            if (currencyEntity == null) {
                return;
            }
            currencyManageActivity.startActivityForResult(CurrencyEditActivity.create(currencyManageActivity.getActivity(), currencyEntity.id), 0);
        }
    }
}
