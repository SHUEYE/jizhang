package com.ledger.jz.detail;

import android.view.View;
import com.ledger.jz.base.XXBaseActivity;
import com.ledger.jz.detail.vm.DetailCreateActivityViewModel;
import com.ledger.jz.detail.vm.PreFragmentViewModel;
import com.ledger.jz.entity.DetailEntity;
import java.util.HashSet;

/* JADX INFO: loaded from: classes3.dex */
public final class t implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1522a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f1523b;
    public final /* synthetic */ Object c;

    public /* synthetic */ t(int i10, Object obj, Object obj2) {
        this.f1522a = i10;
        this.c = obj;
        this.f1523b = obj2;
    }
    public final void onClick(View view) {
        switch (this.f1522a) {
            case 0:
                DetailCreateActivity detailCreateActivity = (DetailCreateActivity) this.c;
                XXBaseActivity<?> activity = detailCreateActivity.getActivity();
                DetailCreateActivityViewModel detailCreateActivityViewModel = (DetailCreateActivityViewModel) this.f1523b;
                DetailLinkActivity.start(activity, detailCreateActivityViewModel.getEditEntity().link.getTarget(), detailCreateActivityViewModel.getEditEntity().id, false);
                detailCreateActivity.finish();
                break;
            case 1:
                ((DetailLinkActivity) this.c).startEdit((DetailEntity) this.f1523b);
                break;
            default:
                PreFragmentViewModel preFragmentViewModel = (PreFragmentViewModel) this.f1523b;
                HashSet<DetailEntity> value = preFragmentViewModel.getSelectSet().getValue();
                if (!value.isEmpty()) {
                    PreIncomeConfirmActivity.start(((PreFragment) this.c).getActivity(), value, preFragmentViewModel.isPreSpeeding(), preFragmentViewModel.getParams());
                }
                break;
        }
    }
}
