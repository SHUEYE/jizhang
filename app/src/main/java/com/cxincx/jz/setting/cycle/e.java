package com.cxincx.jz.setting.cycle;

import android.content.DialogInterface;
import com.cxincx.jz.entity.CycleEntity;
import com.cxincx.jz.setting.cycle.vm.CycleViewModel;

/* JADX INFO: loaded from: classes3.dex */
public final class e implements DialogInterface.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ CycleEntity f2172a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ f f2173b;

    public e(f fVar, CycleEntity cycleEntity) {
        this.f2173b = fVar;
        this.f2172a = cycleEntity;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r7v3, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    public final void onClick(DialogInterface dialogInterface, int i10) {
        CycleEntity cycleEntity = this.f2172a;
        f fVar = this.f2173b;
        if (i10 != 0) {
            if (i10 != 1) {
                fVar.f2174a.showDeleteDialog(cycleEntity, false);
                return;
            } else {
                ((CycleViewModel) fVar.f2174a.getViewModel()).setSortMode(true);
                fVar.f2174a.mAdapter.notifyDataSetChanged();
                return;
            }
        }
        if (cycleEntity.f()) {
            CycleActivity cycleActivity = fVar.f2174a;
            cycleActivity.startActivity(InstallmentCreateActivity.create(cycleActivity.getActivity(), cycleEntity.id, -1L, cycleEntity.h()));
        } else if (cycleEntity.cycleType == 3) {
            CycleActivity cycleActivity2 = fVar.f2174a;
            cycleActivity2.startActivity(FamilyCardActivity.create(cycleActivity2.getActivity(), cycleEntity.id));
        }
    }
}
