package com.cxincx.jz.account;

import com.cxincx.jz.account.adapter.AccountExpandListAdapter;
import com.cxincx.jz.detail.selector.AccountSelectDialog;
import com.cxincx.jz.entity.AccountEntity;
import com.yanzhenjie.recyclerview.SwipeRecyclerView;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class g0 extends com.cxincx.jz.base.adapter.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f1155b;
    public final /* synthetic */ Object c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ g0(Object obj, SwipeRecyclerView swipeRecyclerView, int i10) {
        super(swipeRecyclerView);
        this.f1155b = i10;
        this.c = obj;
    }

    /* JADX DEBUG: Class process forced to load method for inline: com.cxincx.jz.account.AccountFragment.a(com.cxincx.jz.account.AccountFragment):com.cxincx.jz.account.adapter.AccountExpandListAdapter */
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
                com.cxincx.jz.core.db.h.n(AccountEntity.class).k(list);
                break;
            default:
                com.cxincx.jz.core.db.h.n(AccountEntity.class).k(list);
                da.e.b().e(new z2.e());
                break;
        }
    }
}
