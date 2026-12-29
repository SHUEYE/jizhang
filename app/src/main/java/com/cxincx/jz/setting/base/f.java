package com.cxincx.jz.setting.base;

import android.content.DialogInterface;
import android.view.View;
import com.cxincx.jz.detail.selector.BookSelectDialog;
import com.cxincx.jz.detail.selector.base.SelectDialogWrapActivity;
import com.cxincx.jz.setting.auto.s;
import com.google.android.material.dialog.MaterialAlertDialogBuilder;
import java.util.HashSet;

/* JADX INFO: loaded from: classes3.dex */
public final class f implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2126a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ BaseManageActivity f2127b;

    public /* synthetic */ f(BaseManageActivity baseManageActivity, int i10) {
        this.f2126a = i10;
        this.f2127b = baseManageActivity;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r3v1, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r3v4, resolved type: T */
    /* JADX WARN: Multi-variable type inference failed */
    public final void onClick(View view) {
        BaseManageActivity baseManageActivity = this.f2127b;
        switch (this.f2126a) {
            case 0:
                ((SelectDialogWrapActivity) baseManageActivity).mSelectDialog = BookSelectDialog.showDialog(baseManageActivity.getActivity(), false, new com.cxincx.jz.main.home.f(16, this));
                break;
            default:
                MaterialAlertDialogBuilder materialAlertDialogBuilderA = com.cxincx.jz.widget.dialog.d.a(baseManageActivity.getActivity());
                materialAlertDialogBuilderA.setTitle(com.cxincx.jz.R.string.action_delete);
                materialAlertDialogBuilderA.setMessage((CharSequence) baseManageActivity.getString(com.cxincx.jz.R.string.detail_select_delete_all, Integer.valueOf(((HashSet) ((BaseManageViewModel) baseManageActivity.getViewModel()).getSelectSet().getValue()).size())));
                materialAlertDialogBuilderA.setPositiveButton(com.cxincx.jz.R.string.action_delete, (DialogInterface.OnClickListener) new s(8, this));
                materialAlertDialogBuilderA.setNegativeButton(com.cxincx.jz.R.string.action_cancel, (DialogInterface.OnClickListener) null);
                materialAlertDialogBuilderA.show();
                break;
        }
    }
}
