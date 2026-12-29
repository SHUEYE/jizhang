package com.ledger.jz.detail.selector;

import com.ledger.base.adapter.BaseObjectRecyclerViewAdapter;
import com.ledger.jz.detail.selector.base.BaseManageEntitySelectDialog;
import com.ledger.jz.entity.AccountBookEntity;
import com.ledger.jz.entity.CurrencyEntity;
import com.ledger.jz.entity.MemberEntity;
import com.ledger.jz.setting.base.BaseManageActivity;
import com.ledger.jz.setting.currency.CurrencyManageActivity;
import com.ledger.jz.setting.member.MemberManageActivity;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class g extends com.ledger.jz.base.adapter.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1490a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f1491b;

    public /* synthetic */ g(int i10, Object obj) {
        this.f1490a = i10;
        this.f1491b = obj;
    }
    public final BaseObjectRecyclerViewAdapter c() {
        switch (this.f1490a) {
            case 0:
                return ((BaseManageEntitySelectDialog) ((BookSelectDialog) this.f1491b)).mAdapter;
            case 1:
                return ((BaseManageEntitySelectDialog) ((MemberSelectDialog) this.f1491b)).mAdapter;
            case 2:
                return ((BaseManageActivity) ((CurrencyManageActivity) this.f1491b)).mAdapter;
            default:
                return ((BaseManageActivity) ((MemberManageActivity) this.f1491b)).mAdapter;
        }
    }
    public final void d(List list) {
        switch (this.f1490a) {
            case 0:
                com.ledger.jz.core.db.h.n(AccountBookEntity.class).k(list);
                break;
            case 1:
                com.ledger.jz.core.db.h.n(MemberEntity.class).k(((BaseManageEntitySelectDialog) ((MemberSelectDialog) this.f1491b)).mAdapter.getData());
                break;
            case 2:
                com.ledger.jz.core.db.h.n(CurrencyEntity.class).k(list);
                da.e.b().e(new com.ledger.jz.core.event.r());
                break;
            default:
                com.ledger.jz.core.db.h.n(MemberEntity.class).k(((BaseManageActivity) ((MemberManageActivity) this.f1491b)).mAdapter.getData());
                break;
        }
    }
}
