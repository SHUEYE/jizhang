package com.cxincx.jz.setting.export;

import com.cxincx.jz.entity.AccountEntity;
import com.cxincx.jz.setting.export.vm.ImportAccountViewModel;

/* JADX INFO: loaded from: classes3.dex */
public final class h implements com.cxincx.jz.detail.selector.base.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ i f2251a;

    public h(i iVar) {
        this.f2251a = iVar;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v1, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r3v4, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    public final void j(long j3, Object obj) {
        AccountEntity accountEntity = (AccountEntity) obj;
        if (j3 == -1 || accountEntity == null) {
            return;
        }
        i iVar = this.f2251a;
        if (iVar.f2252a.mAdapter != null) {
            ImportAccountActivity importAccountActivity = iVar.f2252a;
            importAccountActivity.mAdapter.getItem(((ImportAccountViewModel) importAccountActivity.getViewModel()).getCurrentPosition()).c = accountEntity;
            importAccountActivity.mAdapter.notifyItemChanged(((ImportAccountViewModel) importAccountActivity.getViewModel()).getCurrentPosition());
        }
    }
}
