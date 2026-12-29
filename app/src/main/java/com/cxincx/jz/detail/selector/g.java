package com.cxincx.jz.detail.selector;

import com.cxincx.base.adapter.BaseObjectRecyclerViewAdapter;
import com.cxincx.jz.detail.selector.base.BaseManageEntitySelectDialog;
import com.cxincx.jz.entity.AccountBookEntity;
import com.cxincx.jz.entity.CurrencyEntity;
import com.cxincx.jz.entity.MemberEntity;
import com.cxincx.jz.setting.base.BaseManageActivity;
import com.cxincx.jz.setting.currency.CurrencyManageActivity;
import com.cxincx.jz.setting.member.MemberManageActivity;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class g extends com.cxincx.jz.base.adapter.b {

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
                com.cxincx.jz.core.db.h.n(AccountBookEntity.class).k(list);
                break;
            case 1:
                com.cxincx.jz.core.db.h.n(MemberEntity.class).k(((BaseManageEntitySelectDialog) ((MemberSelectDialog) this.f1491b)).mAdapter.getData());
                break;
            case 2:
                com.cxincx.jz.core.db.h.n(CurrencyEntity.class).k(list);
                da.e.b().e(new com.cxincx.jz.core.event.r());
                break;
            default:
                com.cxincx.jz.core.db.h.n(MemberEntity.class).k(((BaseManageActivity) ((MemberManageActivity) this.f1491b)).mAdapter.getData());
                break;
        }
    }
}
