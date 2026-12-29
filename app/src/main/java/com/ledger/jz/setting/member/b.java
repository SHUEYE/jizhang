package com.ledger.jz.setting.member;

import android.content.DialogInterface;
import com.ledger.jz.entity.MemberEntity;
import com.ledger.jz.setting.base.BaseManageActivity;
import com.ledger.jz.setting.member.vm.MemberManageViewModel;
import com.hjq.toast.Toaster;

/* JADX INFO: loaded from: classes3.dex */
public final class b implements DialogInterface.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2301a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ MemberEntity f2302b;
    public final /* synthetic */ MemberManageActivity c;

    public /* synthetic */ b(MemberManageActivity memberManageActivity, MemberEntity memberEntity, int i10) {
        this.f2301a = i10;
        this.c = memberManageActivity;
        this.f2302b = memberEntity;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r5v1, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r5v3, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    public final void onClick(DialogInterface dialogInterface, int i10) {
        switch (this.f2301a) {
            case 0:
                MemberEntity memberEntity = this.f2302b;
                MemberManageActivity memberManageActivity = this.c;
                if (i10 == 1) {
                    ((MemberManageViewModel) memberManageActivity.getViewModel()).setDefault(memberEntity);
                    ((BaseManageActivity) memberManageActivity).mAdapter.notifyDataSetChanged();
                } else if (i10 == 4) {
                    memberManageActivity.showChildItemEditActivity(memberEntity);
                } else if (i10 == 5) {
                    memberManageActivity.showDeleteChildDialog(memberEntity);
                } else if (i10 == 0) {
                    memberManageActivity.toggleBatch(memberEntity);
                } else if (i10 == 2) {
                    memberManageActivity.showChildItemDetailActivity(memberEntity);
                } else if (i10 == 3) {
                    memberManageActivity.setMoveMode(1, memberEntity);
                }
                break;
            default:
                MemberManageActivity memberManageActivity2 = this.c;
                MemberManageViewModel memberManageViewModel = (MemberManageViewModel) memberManageActivity2.getViewModel();
                MemberEntity memberEntity2 = this.f2302b;
                memberManageViewModel.deleteType(memberEntity2);
                ((BaseManageActivity) memberManageActivity2).mAdapter.getData().remove(memberEntity2);
                ((BaseManageActivity) memberManageActivity2).mAdapter.notifyDataSetChanged();
                Toaster.show(com.ledger.jz.R.string.delete_success);
                break;
        }
    }
}
