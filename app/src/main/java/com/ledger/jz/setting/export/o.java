package com.ledger.jz.setting.export;

import android.content.Intent;
import android.view.View;
import com.hjq.permissions.Permission;
import com.hjq.permissions.XXPermissions;

/* JADX INFO: loaded from: classes3.dex */
public final class o implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2262a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ImportFragment f2263b;

    public /* synthetic */ o(ImportFragment importFragment, int i10) {
        this.f2262a = i10;
        this.f2263b = importFragment;
    }
    public final void onClick(View view) {
        switch (this.f2262a) {
            case 0:
                ImportFragment importFragment = this.f2263b;
                importFragment.startActivity(new Intent(importFragment.getActivity(), (Class<?>) ImportManageActivity.class));
                break;
            case 1:
                ImportFragment importFragment2 = this.f2263b;
                int checkedRadioButtonId = importFragment2.mBinding.radio.getCheckedRadioButtonId();
                if (checkedRadioButtonId == com.ledger.jz.R.id.tv_other) {
                    com.ledger.jz.widget.dialog.d.k(importFragment2.getActivity(), com.ledger.jz.R.array.import_other, new com.ledger.jz.setting.auto.s(16, this));
                } else if (checkedRadioButtonId == com.ledger.jz.R.id.tv_custom) {
                    importFragment2.selectFile(0);
                } else if (checkedRadioButtonId == com.ledger.jz.R.id.tv_jz) {
                    importFragment2.selectFile(83);
                } else if (com.ledger.jz.core.state.d.s().ic >= s5.a.o()) {
                    o1.a.w(importFragment2.getXxActivity(), 11, new com.ledger.jz.main.budget.b(checkedRadioButtonId, 3, this), null, true);
                } else {
                    importFragment2.doImport(checkedRadioButtonId);
                }
                break;
            default:
                ImportFragment importFragment3 = this.f2263b;
                if (!XXPermissions.isGranted(importFragment3.getActivity(), Permission.MANAGE_EXTERNAL_STORAGE)) {
                    com.ledger.jz.widget.dialog.d.g(importFragment3.getActivity(), com.ledger.jz.R.string.permission_tip_title, com.ledger.jz.R.string.import_get_file_permission, com.ledger.jz.R.string.tip_confirm, new com.ledger.jz.setting.auto.s(17, this));
                } else {
                    importFragment3.getCustomFile();
                }
                break;
        }
    }
}
