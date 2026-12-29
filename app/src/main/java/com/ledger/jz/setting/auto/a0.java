package com.ledger.jz.setting.auto;

import android.view.View;
import com.ledger.jz.entity.AccountBookEntity;
import com.ledger.jz.entity.AccountEntity;
import com.ledger.jz.entity.ItemTypeEntity;
import com.ledger.jz.entity.MemberEntity;
import com.ledger.jz.entity.ShopEntity;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class a0 implements com.ledger.base.adapter.e, com.ledger.jz.widget.c, com.ledger.jz.detail.widget.p, com.ledger.jz.detail.widget.k, com.ledger.jz.detail.selector.base.b, com.ledger.jz.detail.selector.base.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2014a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ AutoWidget f2015b;

    public /* synthetic */ a0(AutoWidget autoWidget, int i10) {
        this.f2014a = i10;
        this.f2015b = autoWidget;
    }
    public void a(double d, boolean z4) {
        AutoWidget autoWidget = this.f2015b;
        if (d == 0.0d) {
            autoWidget.vm.f6126a.handlingFee = 0.0d;
        } else {
            autoWidget.vm.f6126a.handlingFee = d;
            autoWidget.vm.f6126a.outIncludeHandlingFee = z4;
        }
        autoWidget.updateHandlingFeeText();
    }
    public void b(double d) {
        switch (this.f2014a) {
            case 2:
                AutoWidget autoWidget = this.f2015b;
                autoWidget.vm.f6126a.interest = d;
                autoWidget.updateInterestText();
                break;
            default:
                AutoWidget autoWidget2 = this.f2015b;
                autoWidget2.vm.f6127b.preferentialAmount = d;
                autoWidget2.updatePreferentialText();
                break;
        }
    }
    public void d(List list) {
        switch (this.f2014a) {
            case 9:
                ArrayList arrayListX = com.ledger.jz.core.db.q.x(list);
                AutoWidget autoWidget = this.f2015b;
                autoWidget.vm.f6127b.members.clear();
                autoWidget.vm.f6127b.members.addAll(arrayListX);
                autoWidget.mBinding.chips.f1614n.setText(MemberEntity.g(autoWidget.vm.f6127b.members));
                break;
            default:
                AutoWidget autoWidget2 = this.f2015b;
                autoWidget2.vm.f6127b.tags.clear();
                autoWidget2.vm.f6127b.tags.addAll(list);
                autoWidget2.updateTagText();
                break;
        }
    }
    public void h(long j3) {
        AutoWidget autoWidget = this.f2015b;
        autoWidget.vm.f6127b.time = new Date(j3);
        autoWidget.updateTime();
    }
    public void j(long j3, Object obj) {
        switch (this.f2014a) {
            case 5:
                AutoWidget autoWidget = this.f2015b;
                autoWidget.vm.f6127b.account.setTarget((AccountEntity) obj);
                autoWidget.updateAccountText();
                break;
            case 6:
                AutoWidget autoWidget2 = this.f2015b;
                autoWidget2.vm.f6127b.account2.setTarget((AccountEntity) obj);
                autoWidget2.updateAccount2Text();
                break;
            case 7:
                AccountBookEntity accountBookEntity = (AccountBookEntity) obj;
                AutoWidget autoWidget3 = this.f2015b;
                autoWidget3.vm.f6127b.accountBook.setTarget(accountBookEntity);
                autoWidget3.mBinding.tvBook.setText(accountBookEntity.name);
                autoWidget3.updateOnBookChanged();
                break;
            case 8:
                ShopEntity shopEntity = (ShopEntity) obj;
                AutoWidget autoWidget4 = this.f2015b;
                if (j3 == 0) {
                    autoWidget4.vm.f6127b.shop.setTarget(null);
                } else {
                    autoWidget4.vm.f6127b.shop.setTarget(shopEntity);
                }
                autoWidget4.updateShopText();
                break;
            default:
                AutoWidget autoWidget5 = this.f2015b;
                autoWidget5.vm.f6132j = true;
                autoWidget5.updateType((ItemTypeEntity) obj);
                break;
        }
    }
    public void k(View view, int i10, Object obj, int i11) {
        ItemTypeEntity itemTypeEntity = (ItemTypeEntity) obj;
        if (itemTypeEntity == null) {
            return;
        }
        AutoWidget autoWidget = this.f2015b;
        autoWidget.vm.f6132j = true;
        autoWidget.updateType(itemTypeEntity);
    }
}
