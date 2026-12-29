package com.cxincx.jz.setting.tag;

import android.view.View;
import com.cxincx.jz.entity.TagEntity;
import com.cxincx.jz.entity.TagGroupEntity;
import com.cxincx.jz.setting.base.BaseManageActivity;
import com.cxincx.jz.setting.tag.vm.TagManageViewModel;

/* JADX INFO: loaded from: classes3.dex */
public final class i implements com.cxincx.base.adapter.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2364a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ TagManageActivity f2365b;

    public /* synthetic */ i(TagManageActivity tagManageActivity, int i10) {
        this.f2364a = i10;
        this.f2365b = tagManageActivity;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r5v3, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r5v5, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    public final void k(View view, int i10, Object obj, int i11) {
        switch (this.f2364a) {
            case 0:
                TagGroupEntity tagGroupEntity = (TagGroupEntity) obj;
                TagManageActivity tagManageActivity = this.f2365b;
                if (tagManageActivity.isNotBatchClickGroup(i10, i11, tagGroupEntity)) {
                    if (i11 != 0) {
                        tagManageActivity.showGroupItemEditActivity((TagGroupEntity) null);
                    } else if (((BaseManageActivity) tagManageActivity).mGroupAdapter.getSelectPosition() == i10) {
                        tagManageActivity.showGroupItemActionDialog(tagGroupEntity);
                    } else {
                        ((TagManageViewModel) tagManageActivity.getViewModel()).setCurrentGroupPosition(i10);
                        tagManageActivity.updateChildView(((TagManageViewModel) tagManageActivity.getViewModel()).getItemData(tagGroupEntity));
                        ((BaseManageActivity) tagManageActivity).mGroupAdapter.setSelectPosition(i10);
                        ((BaseManageActivity) tagManageActivity).mGroupAdapter.notifyDataSetChanged();
                    }
                }
                break;
            default:
                TagEntity tagEntity = (TagEntity) obj;
                TagManageActivity tagManageActivity2 = this.f2365b;
                if (tagManageActivity2.isNotBatchClick(i10, i11, tagEntity)) {
                    if (i11 != 0) {
                        tagManageActivity2.showChildItemEditActivity((TagEntity) null);
                    } else {
                        tagManageActivity2.showChildItemActionDialog(tagEntity);
                    }
                }
                break;
        }
    }
}
