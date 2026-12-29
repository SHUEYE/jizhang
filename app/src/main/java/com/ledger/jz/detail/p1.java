package com.ledger.jz.detail;

import android.content.Context;
import android.view.View;
import com.ledger.jz.base.XXBaseActivity;
import com.ledger.jz.detail.selector.AccountSelectDialog;
import com.ledger.jz.detail.selector.MemberSelectDialog;
import com.ledger.jz.detail.selector.ShopSelectDialog;
import com.ledger.jz.detail.selector.TypeSelectDialog;
import com.ledger.jz.detail.selector.base.SelectDialogWrapActivity;
import com.ledger.jz.detail.vm.DetailTemplateCreateViewModel;
import com.ledger.jz.detail.widget.DetailRemarkDialog;
import com.ledger.jz.entity.DetailEntity;
import com.ledger.jz.entity.ItemTypeEntity;
import com.ledger.jz.entity.MemberEntity;
import com.ledger.jz.entity.TemplateEntity;
import com.ledger.jz.widget.keyboard.KeyboardDialog;
import io.objectbox.relation.ToMany;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class p1 implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1408a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ TemplateEntity f1409b;
    public final /* synthetic */ DetailTemplateCreateActivity c;

    public /* synthetic */ p1(DetailTemplateCreateActivity detailTemplateCreateActivity, TemplateEntity templateEntity, int i10) {
        this.f1408a = i10;
        this.c = detailTemplateCreateActivity;
        this.f1409b = templateEntity;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r12v9, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r1v11, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r1v14, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    public final void onClick(View view) {
        switch (this.f1408a) {
            case 0:
                DetailTemplateCreateActivity detailTemplateCreateActivity = this.c;
                ((SelectDialogWrapActivity) detailTemplateCreateActivity).mSelectDialog = ShopSelectDialog.showDialog(detailTemplateCreateActivity.getActivity(), this.f1409b.bookId, new DetailO1(this, 0));
                break;
            case 1:
                DetailTemplateCreateActivity detailTemplateCreateActivity2 = this.c;
                KeyboardDialog keyboardDialog = new KeyboardDialog(detailTemplateCreateActivity2.getActivity());
                keyboardDialog.setSupportNegative(false);
                keyboardDialog.setInitValue(detailTemplateCreateActivity2.mBinding.layoutAmount.getText());
                keyboardDialog.setKbOnTextChangeListener(new DetailO1(this, 1));
                keyboardDialog.show();
                break;
            case 2:
                XXBaseActivity<?> activity = this.c.getActivity();
                TemplateEntity templateEntity = this.f1409b;
                DetailRemarkDialog.show(activity, templateEntity.remark, templateEntity.detailType, new c(3, this));
                break;
            case 3:
                com.ledger.jz.setting.currency.c.l(this.c.getActivity(), new DetailO1(this, 2));
                break;
            case 4:
                TemplateEntity templateEntity2 = this.f1409b;
                boolean zW = DetailEntity.w(templateEntity2.detailType);
                DetailTemplateCreateActivity detailTemplateCreateActivity3 = this.c;
                if (zW) {
                    long targetId = -1;
                    try {
                        if (templateEntity2.detailType == 0) {
                            targetId = templateEntity2.itemType.getTarget().type.getTargetId();
                        }
                        break;
                    } catch (Exception unused) {
                    }
                    ((SelectDialogWrapActivity) detailTemplateCreateActivity3).mSelectDialog = TypeSelectDialog.showDialog(detailTemplateCreateActivity3.getActivity(), templateEntity2.detailType, templateEntity2.bookId, targetId, new DetailO1(this, 3));
                } else {
                    List<ItemTypeEntity> listLoadItemType = ((DetailTemplateCreateViewModel) detailTemplateCreateActivity3.getViewModel()).loadItemType();
                    String[] strArr = new String[listLoadItemType.size()];
                    for (int i10 = 0; i10 < listLoadItemType.size(); i10++) {
                        strArr[i10] = listLoadItemType.get(i10).name;
                    }
                    com.ledger.jz.widget.dialog.d.l(detailTemplateCreateActivity3.getActivity(), strArr, new z(2, this, listLoadItemType));
                }
                break;
            case 5:
                DetailTemplateCreateActivity detailTemplateCreateActivity4 = this.c;
                ((SelectDialogWrapActivity) detailTemplateCreateActivity4).mSelectDialog = AccountSelectDialog.showDialog((Context) detailTemplateCreateActivity4.getActivity(), false, this.f1409b.bookId, (com.ledger.jz.detail.selector.base.b) new DetailO1(this, 4));
                break;
            case 6:
                DetailTemplateCreateActivity detailTemplateCreateActivity5 = this.c;
                ((SelectDialogWrapActivity) detailTemplateCreateActivity5).mSelectDialog = AccountSelectDialog.showDialog(detailTemplateCreateActivity5.getActivity(), ((DetailTemplateCreateViewModel) detailTemplateCreateActivity5.getViewModel()).isNeedShowBorrowAccount(true), this.f1409b.bookId, new DetailO1(this, 5));
                break;
            case 7:
                DetailTemplateCreateActivity detailTemplateCreateActivity6 = this.c;
                ((SelectDialogWrapActivity) detailTemplateCreateActivity6).mSelectDialog = AccountSelectDialog.showDialog(detailTemplateCreateActivity6.getActivity(), ((DetailTemplateCreateViewModel) detailTemplateCreateActivity6.getViewModel()).isNeedShowBorrowAccount(false), this.f1409b.bookId, new DetailO1(this, 6));
                break;
            default:
                TemplateEntity templateEntity3 = this.f1409b;
                long j3 = templateEntity3.bookId;
                ToMany<MemberEntity> toMany = templateEntity3.members;
                DetailO1 o1Var = new DetailO1(this, 7);
                DetailTemplateCreateActivity detailTemplateCreateActivity7 = this.c;
                ((SelectDialogWrapActivity) detailTemplateCreateActivity7).mSelectDialog = MemberSelectDialog.showDialog(detailTemplateCreateActivity7, j3, toMany, o1Var);
                break;
        }
    }
}
