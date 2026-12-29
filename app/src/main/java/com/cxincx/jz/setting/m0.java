package com.cxincx.jz.setting;

import android.view.View;
import com.cxincx.jz.book.BookCoverActivity;
import com.cxincx.jz.entity.AccountBookEntity;
import com.cxincx.jz.widget.appwidget.MiuiWidget2;

/* JADX INFO: loaded from: classes3.dex */
public final class m0 implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2298a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ HomeDataSettingActivity f2299b;

    public /* synthetic */ m0(HomeDataSettingActivity homeDataSettingActivity, int i10) {
        this.f2298a = i10;
        this.f2299b = homeDataSettingActivity;
    }
    public final void onClick(View view) {
        HomeDataSettingActivity homeDataSettingActivity = this.f2299b;
        switch (this.f2298a) {
            case 0:
                BookCoverActivity.start(homeDataSettingActivity.getActivity(), 0);
                break;
            case 1:
                AccountBookEntity accountBookEntityA = com.cxincx.jz.core.state.d.s().a();
                if (accountBookEntityA.useCount == 1) {
                    accountBookEntityA.useCount = 0L;
                } else {
                    accountBookEntityA.useCount = 1L;
                }
                homeDataSettingActivity.updateTextColor((int) accountBookEntityA.useCount);
                com.cxincx.jz.core.db.h.n(AccountBookEntity.class).j(accountBookEntityA);
                da.e.b().e(new e3.a());
                int i10 = MiuiWidget2.f2444a;
                com.cxincx.jz.core.util.i.t(new com.cxincx.jz.core.db.e(16));
                break;
            case 2:
                homeDataSettingActivity.showItems(new o0(this));
                break;
            case 3:
                homeDataSettingActivity.showItems(new q0(this));
                break;
            default:
                homeDataSettingActivity.showItems(new s0(this));
                break;
        }
    }
}
