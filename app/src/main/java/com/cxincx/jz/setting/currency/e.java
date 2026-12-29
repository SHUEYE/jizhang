package com.cxincx.jz.setting.currency;

import android.widget.CompoundButton;
import com.cxincx.jz.core.db.h;
import com.cxincx.jz.entity.CurrencyEntity;
import com.cxincx.jz.setting.base.BaseManageActivity;

/* JADX INFO: loaded from: classes3.dex */
public final class e implements CompoundButton.OnCheckedChangeListener {
    public CurrencyManageActivity _outer() { return this.f2156a._outer(); }

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ CurrencyManageActivity.ViewHolder f2156a;

    public e(CurrencyManageActivity.ViewHolder viewHolder) {
        this.f2156a = viewHolder;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r5v3, resolved type: Type */
    /* JADX WARN: Multi-variable type inference failed */
    public final void onCheckedChanged(CompoundButton compoundButton, boolean z4) {
        CurrencyManageActivity.ViewHolder viewHolder = this.f2156a;
        CurrencyEntity currencyEntity = (CurrencyEntity) ((BaseManageActivity) this.f2156a._outer()).mAdapter.getItem(viewHolder.getAdapterPosition());
        if (currencyEntity == null || currencyEntity.id == 0 || z4 == currencyEntity.use) {
            return;
        }
        currencyEntity.use = z4;
        j7.c.a("update currency use " + z4);
        h.n(CurrencyEntity.class).j(currencyEntity);
        CurrencyEntity currencyEntityD = c.d((int) currencyEntity.id);
        if (currencyEntityD == null || currencyEntityD.id != currencyEntity.id) {
            return;
        }
        currencyEntityD.use = currencyEntity.use;
    }
}
