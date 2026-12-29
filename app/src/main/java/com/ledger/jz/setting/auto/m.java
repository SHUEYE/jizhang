package com.ledger.jz.setting.auto;

import android.view.View;

/* JADX INFO: loaded from: classes3.dex */
public final class m implements com.yanzhenjie.recyclerview.e, com.yanzhenjie.recyclerview.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AutoDraftActivity f2048a;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [com.ledger.jz.setting.auto.AutoDraftActivity.initView(com.ledger.jz.setting.auto.vm.AutoDraftViewModel):void] */
    public /* synthetic */ m(AutoDraftActivity autoDraftActivity) {
        this.f2048a = autoDraftActivity;
    }
    public void b(int i10, View view) {
        com.ledger.jz.widget.dialog.d.g(this.f2048a, com.ledger.jz.R.string.action_delete, com.ledger.jz.R.string.auto_draft_delete, com.ledger.jz.R.string.action_confirm, new n(this, i10));
    }
    public void e(int i10, View view) {
        this.f2048a.clickItem(i10);
    }
}
