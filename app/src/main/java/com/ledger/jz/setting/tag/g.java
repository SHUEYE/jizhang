package com.ledger.jz.setting.tag;

import android.content.DialogInterface;
import com.ledger.jz.entity.TagGroupEntity;
import com.ledger.jz.setting.base.BaseManageActivity;
import com.ledger.jz.setting.tag.vm.TagManageViewModel;
import com.hjq.toast.Toaster;

/* JADX INFO: loaded from: classes3.dex */
public final class g implements DialogInterface.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ TagGroupEntity f2360a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ TagManageActivity f2361b;

    public g(TagManageActivity tagManageActivity, TagGroupEntity tagGroupEntity) {
        this.f2361b = tagManageActivity;
        this.f2360a = tagGroupEntity;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v1, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r3v1, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    public final void onClick(DialogInterface dialogInterface, int i10) {
        TagManageActivity tagManageActivity = this.f2361b;
        TagManageViewModel tagManageViewModel = (TagManageViewModel) tagManageActivity.getViewModel();
        TagGroupEntity tagGroupEntity = this.f2360a;
        tagManageViewModel.deleteType(tagGroupEntity);
        ((BaseManageActivity) tagManageActivity).mGroupAdapter.getData().remove(tagGroupEntity);
        ((BaseManageActivity) tagManageActivity).mGroupAdapter.notifyDataSetChanged();
        TagGroupEntity current = ((TagManageActivity.GroupAdapter) ((BaseManageActivity) tagManageActivity).mGroupAdapter).getCurrent();
        if (current != null) {
            tagManageActivity.updateChildView(((TagManageViewModel) tagManageActivity.getViewModel()).getItemData(current));
        } else {
            tagManageActivity.updateChildView(null);
        }
        Toaster.show(com.ledger.jz.R.string.delete_success);
    }
}
