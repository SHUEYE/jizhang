package com.cxincx.jz.setting.export;

import android.view.View;
import com.cxincx.jz.setting.export.vm.ImportAccountViewModel;

/* JADX INFO: loaded from: classes3.dex */
public final class j implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ImportAccountActivity f2253a;

    public j(ImportAccountActivity importAccountActivity) {
        this.f2253a = importAccountActivity;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v1, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    public final void onClick(View view) {
        ImportAccountActivity importAccountActivity = this.f2253a;
        if (importAccountActivity.mAdapter != null) {
            ((ImportAccountViewModel) importAccountActivity.getViewModel()).save(importAccountActivity, importAccountActivity.mAdapter.getData());
        }
    }
}
