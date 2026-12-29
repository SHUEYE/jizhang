package com.cxincx.jz.setting.auto;

import android.view.View;

/* JADX INFO: loaded from: classes3.dex */
public final class m implements com.yanzhenjie.recyclerview.e, com.yanzhenjie.recyclerview.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AutoDraftActivity f2048a;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [com.cxincx.jz.setting.auto.AutoDraftActivity.initView(com.cxincx.jz.setting.auto.vm.AutoDraftViewModel):void] */
    public /* synthetic */ m(AutoDraftActivity autoDraftActivity) {
        this.f2048a = autoDraftActivity;
    }
    public void b(int i10, View view) {
        com.cxincx.jz.widget.dialog.d.g(this.f2048a, com.cxincx.jz.R.string.action_delete, com.cxincx.jz.R.string.auto_draft_delete, com.cxincx.jz.R.string.action_confirm, new n(this, i10));
    }
    public void e(int i10, View view) {
        this.f2048a.clickItem(i10);
    }
}
