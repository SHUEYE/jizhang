package com.cxincx.jz.setting.backup;

import android.content.DialogInterface;
import com.cxincx.jz.setting.backup.vm.BackupFragmentViewModel;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class f implements DialogInterface.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2110a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ i4.a f2111b;
    public final /* synthetic */ BackupFragment c;

    public f(int i10, BackupFragment backupFragment, i4.a aVar) {
        this.c = backupFragment;
        this.f2110a = i10;
        this.f2111b = aVar;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r2v2, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    public final void onClick(DialogInterface dialogInterface, int i10) {
        BackupFragment backupFragment = this.c;
        List<i4.a> data = backupFragment.mAdapter.getData();
        int i11 = this.f2110a;
        data.remove(i11);
        backupFragment.mAdapter.notifyItemRemoved(i11);
        ((BackupFragmentViewModel) backupFragment.getViewModel()).delete(this.f2111b);
    }
}
