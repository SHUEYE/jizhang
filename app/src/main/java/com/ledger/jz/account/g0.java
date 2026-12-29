package com.ledger.jz.account;

import com.ledger.jz.account.adapter.AccountExpandListAdapter;
import com.ledger.jz.detail.selector.AccountSelectDialog;
import com.ledger.jz.entity.AccountEntity;
import com.yanzhenjie.recyclerview.SwipeRecyclerView;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class g0 extends com.ledger.jz.base.adapter.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f1155b;
    public final /* synthetic */ Object c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ g0(Object obj, SwipeRecyclerView swipeRecyclerView, int i10) {
        super(swipeRecyclerView);
        this.f1155b = i10;
        this.c = obj;
    }

    /* JADX DEBUG: Class process forced to load method for inline: com.ledger.jz.account.AccountFragment.a(com.ledger.jz.account.AccountFragment):com.ledger.jz.account.adapter.AccountExpandListAdapter */
    public final AccountExpandListAdapter c() {
        switch (this.f1155b) {
            case 0:
                return ((AccountFragment) this.c).mAdapter;
            default:
                return ((AccountSelectDialog) this.c).mAdapter;
        }
    }
    public final void d(List list) {
        switch (this.f1155b) {
            case 0:
                com.ledger.jz.core.db.h.n(AccountEntity.class).k(list);
                break;
            default:
                com.ledger.jz.core.db.h.n(AccountEntity.class).k(list);
                da.e.b().e(new z2.e());
                break;
        }
    }
}
