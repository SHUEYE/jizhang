package com.cxincx.jz.setting.cycle;

import android.content.DialogInterface;
import com.cxincx.jz.entity.CycleEntity;
import com.cxincx.jz.setting.cycle.vm.CycleViewModel;

/* JADX INFO: loaded from: classes3.dex */
public final class d implements DialogInterface.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ CycleEntity f2166a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ f f2167b;

    public d(f fVar, CycleEntity cycleEntity) {
        this.f2167b = fVar;
        this.f2166a = cycleEntity;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r4v3, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    public final void onClick(DialogInterface dialogInterface, int i10) {
        CycleEntity cycleEntity = this.f2166a;
        f fVar = this.f2167b;
        if (i10 == 0) {
            if (cycleEntity.disable) {
                o1.a.w(fVar.f2174a, 8, new com.cxincx.jz.chart.g(23, this), null, true);
                return;
            } else {
                fVar.f2174a.showPreExecuteDialog(cycleEntity);
                return;
            }
        }
        if (i10 == 1) {
            CycleActivity cycleActivity = fVar.f2174a;
            cycleActivity.startActivity(CycleEditActivity.create(cycleActivity.getActivity(), cycleEntity.id));
        } else if (i10 != 2) {
            fVar.f2174a.showDeleteDialog(cycleEntity, false);
        } else {
            ((CycleViewModel) fVar.f2174a.getViewModel()).setSortMode(true);
            fVar.f2174a.mAdapter.notifyDataSetChanged();
        }
    }
}
