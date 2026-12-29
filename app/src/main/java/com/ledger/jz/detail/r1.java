package com.ledger.jz.detail;

import android.widget.CompoundButton;
import com.ledger.jz.detail.vm.PreFragmentViewModel;
import com.ledger.jz.entity.TemplateEntity;

/* JADX INFO: loaded from: classes3.dex */
public final class r1 implements CompoundButton.OnCheckedChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1418a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f1419b;

    public /* synthetic */ r1(int i10, Object obj) {
        this.f1418a = i10;
        this.f1419b = obj;
    }

    /* JADX DEBUG: Class process forced to load method for inline: com.ledger.jz.detail.PreFragment.a(com.ledger.jz.detail.PreFragment):com.ledger.jz.detail.adapter.DetailSelectYearListAdapter */
    /* JADX DEBUG: Multi-variable search result rejected for r2v1, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r2v4, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    public final void onCheckedChanged(CompoundButton compoundButton, boolean z4) {
        switch (this.f1418a) {
            case 0:
                ((TemplateEntity) this.f1419b).bx = z4 ? 1 : 0;
                break;
            case 1:
                ((TemplateEntity) this.f1419b).isReimbursement = z4;
                break;
            case 2:
                ((TemplateEntity) this.f1419b).isNotInclude = z4;
                break;
            case 3:
                ((TemplateEntity) this.f1419b).isPre = z4;
                break;
            case 4:
                ((TemplateEntity) this.f1419b).isAuto = z4;
                break;
            default:
                PreFragment preFragment = (PreFragment) this.f1419b;
                if (z4) {
                    ((PreFragmentViewModel) preFragment.getViewModel()).selectAll();
                } else {
                    ((PreFragmentViewModel) preFragment.getViewModel()).selectNone();
                }
                if (preFragment.mAdapter != null) {
                    preFragment.mAdapter.notifyDataSetChanged();
                }
                break;
        }
    }
}
