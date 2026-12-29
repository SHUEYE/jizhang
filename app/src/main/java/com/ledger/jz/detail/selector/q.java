package com.ledger.jz.detail.selector;

import android.view.View;
import com.ledger.jz.detail.selector.base.BaseManageEntitySelectDialog;
import com.ledger.jz.entity.TagEntity;
import com.ledger.jz.entity.TagGroupEntity;
import com.ledger.jz.setting.tag.vm.TagManageViewModel;

/* JADX INFO: loaded from: classes3.dex */
public final class q implements com.ledger.base.adapter.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1508a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ TagSelectDialog f1509b;

    public /* synthetic */ q(TagSelectDialog tagSelectDialog, int i10) {
        this.f1508a = i10;
        this.f1509b = tagSelectDialog;
    }

    /* JADX DEBUG: Class process forced to load method for inline: com.ledger.jz.detail.selector.TagSelectDialog.access$900(com.ledger.jz.detail.selector.TagSelectDialog):void */
    /* JADX DEBUG: Multi-variable search result rejected for r2v1, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r2v3, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r4v3, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r4v5, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    public final void k(View view, int i10, Object obj, int i11) {
        switch (this.f1508a) {
            case 0:
                TagGroupEntity tagGroupEntity = (TagGroupEntity) obj;
                TagSelectDialog tagSelectDialog = this.f1509b;
                if (i11 != 0) {
                    tagSelectDialog.showGroupItemEditActivity();
                } else if (((BaseManageEntitySelectDialog) tagSelectDialog).mGroupAdapter.getSelectPosition() != i10) {
                    ((TagManageViewModel) tagSelectDialog.getViewModel()).setCurrentGroupPosition(i10);
                    tagSelectDialog.updateChildView(((TagManageViewModel) tagSelectDialog.getViewModel()).getItemData(tagGroupEntity));
                    ((BaseManageEntitySelectDialog) tagSelectDialog).mGroupAdapter.setSelectPosition(i10);
                    ((BaseManageEntitySelectDialog) tagSelectDialog).mGroupAdapter.notifyDataSetChanged();
                }
                break;
            default:
                TagEntity tagEntity = (TagEntity) obj;
                TagSelectDialog tagSelectDialog2 = this.f1509b;
                if (i11 != 0) {
                    tagSelectDialog2.showChildItemEditActivity();
                    break;
                } else if (tagEntity != null) {
                    ((TagManageViewModel) tagSelectDialog2.getViewModel()).selectTag(tagEntity);
                    if (((TagManageViewModel) tagSelectDialog2.getViewModel()).isSingleMode()) {
                        tagSelectDialog2.dismiss();
                    }
                    break;
                }
                break;
        }
    }
}
