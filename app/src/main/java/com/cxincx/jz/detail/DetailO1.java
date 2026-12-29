package com.cxincx.jz.detail;

import android.view.View;
import com.cxincx.jz.detail.vm.DetailTemplateCreateViewModel;
import com.cxincx.jz.detail.vm.PreIncomeConfirmViewModel;
import com.cxincx.jz.entity.AccountBookEntity;
import com.cxincx.jz.entity.AccountEntity;
import com.cxincx.jz.entity.CurrencyEntity;
import com.cxincx.jz.entity.ItemTypeEntity;
import com.cxincx.jz.entity.MemberEntity;
import com.cxincx.jz.entity.ShopEntity;
import com.cxincx.jz.entity.TemplateEntity;
import com.cxincx.jz.widget.CommonSettingTextView;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class DetailO1 implements com.cxincx.jz.detail.selector.base.b, l5.e, v2.a, com.cxincx.jz.detail.selector.base.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1403a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ View.OnClickListener f1404b;

    public DetailO1(View.OnClickListener onClickListener, int i10) {
        this.f1403a = i10;
        this.f1404b = onClickListener;
    }
    public void c(String str) {
        p1 p1Var = (p1) this.f1404b;
        p1Var.c.mBinding.layoutAmount.setText(str);
        p1Var.f1409b.currencyAmount = com.cxincx.jz.core.util.d.B(str);
        CommonSettingTextView commonSettingTextView = p1Var.c.mBinding.layoutAmount;
        double d = p1Var.f1409b.currencyAmount;
        commonSettingTextView.setText(d == 0.0d ? "" : com.cxincx.jz.utils.b.a(d));
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v13, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r0v5, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r1v14, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r1v4, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r1v9, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    public void d(List list) {
        switch (this.f1403a) {
            case 7:
                if (!k0.a.B(list)) {
                    ArrayList arrayListX = com.cxincx.jz.core.db.q.x(list);
                    DetailTemplateCreateActivity detailTemplateCreateActivity = ((p1) this.f1404b).c;
                    ((DetailTemplateCreateViewModel) detailTemplateCreateActivity.getViewModel()).getTemplateEntity().members.clear();
                    ((DetailTemplateCreateViewModel) detailTemplateCreateActivity.getViewModel()).getTemplateEntity().members.addAll(arrayListX);
                    detailTemplateCreateActivity.mBinding.layoutMember.setText(MemberEntity.g(((DetailTemplateCreateViewModel) detailTemplateCreateActivity.getViewModel()).getTemplateEntity().members));
                    break;
                }
                break;
            default:
                q1 q1Var = (q1) this.f1404b;
                ((DetailTemplateCreateViewModel) q1Var.f1414b.getViewModel()).getTemplateEntity().tags.clear();
                ((DetailTemplateCreateViewModel) q1Var.f1414b.getViewModel()).getTemplateEntity().tags.addAll(list);
                q1Var.f1414b.mBinding.layoutTag.setText(com.cxincx.jz.detail.vm.c.c(((DetailTemplateCreateViewModel) q1Var.f1414b.getViewModel()).getTemplateEntity().tags));
                break;
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r1v1, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r5v14, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r5v27, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r5v40, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r5v53, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r6v12, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r6v19, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r6v26, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r6v33, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r6v41, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r7v10, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r7v16, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r7v22, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r7v4, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    public void j(long j3, Object obj) {
        switch (this.f1403a) {
            case 0:
                ShopEntity shopEntity = (ShopEntity) obj;
                if (j3 != -1) {
                    p1 p1Var = (p1) this.f1404b;
                    TemplateEntity templateEntity = ((DetailTemplateCreateViewModel) p1Var.c.getViewModel()).getTemplateEntity();
                    DetailTemplateCreateActivity detailTemplateCreateActivity = p1Var.c;
                    if (j3 == 0) {
                        templateEntity.shop.setTarget(null);
                        detailTemplateCreateActivity.mBinding.layoutShop.setText(templateEntity.shop.getTarget() != null ? templateEntity.shop.getTarget().name : "无商家");
                    } else if (shopEntity != null) {
                        templateEntity.shop.setTarget(shopEntity);
                        detailTemplateCreateActivity.mBinding.layoutShop.setText(templateEntity.shop.getTarget() != null ? templateEntity.shop.getTarget().name : "无商家");
                    }
                    break;
                }
                break;
            case 1:
            case 2:
            case 7:
            case 8:
            default:
                AccountEntity accountEntity = (AccountEntity) obj;
                if (j3 != -1 && accountEntity != null) {
                    PreIncomeConfirmActivity preIncomeConfirmActivity = ((d2) this.f1404b).f1347b;
                    ((PreIncomeConfirmViewModel) preIncomeConfirmActivity.getViewModel()).setAccountEntity(accountEntity);
                    preIncomeConfirmActivity.mBinding.tvBxAccount.setText(accountEntity.name);
                }
                break;
            case 3:
                ItemTypeEntity itemTypeEntity = (ItemTypeEntity) obj;
                if (j3 != -1 && itemTypeEntity != null) {
                    p1 p1Var2 = (p1) this.f1404b;
                    ((DetailTemplateCreateViewModel) p1Var2.c.getViewModel()).getTemplateEntity().itemType.setTarget(itemTypeEntity);
                    DetailTemplateCreateActivity detailTemplateCreateActivity2 = p1Var2.c;
                    detailTemplateCreateActivity2.mBinding.layoutItemType.setText(((DetailTemplateCreateViewModel) detailTemplateCreateActivity2.getViewModel()).getTemplateEntity().itemType.getTarget() != null ? ((DetailTemplateCreateViewModel) detailTemplateCreateActivity2.getViewModel()).getTemplateEntity().itemType.getTarget().name : "");
                }
                break;
            case 4:
                AccountEntity accountEntity2 = (AccountEntity) obj;
                if (j3 != -1 && accountEntity2 != null) {
                    p1 p1Var3 = (p1) this.f1404b;
                    ((DetailTemplateCreateViewModel) p1Var3.c.getViewModel()).getTemplateEntity().account.setTarget(accountEntity2);
                    DetailTemplateCreateActivity detailTemplateCreateActivity3 = p1Var3.c;
                    detailTemplateCreateActivity3.mBinding.layoutAccount.setText(((DetailTemplateCreateViewModel) detailTemplateCreateActivity3.getViewModel()).getTemplateEntity().account.getTarget() != null ? ((DetailTemplateCreateViewModel) detailTemplateCreateActivity3.getViewModel()).getTemplateEntity().account.getTarget().name : "");
                }
                break;
            case 5:
                AccountEntity accountEntity3 = (AccountEntity) obj;
                if (j3 != -1 && accountEntity3 != null) {
                    p1 p1Var4 = (p1) this.f1404b;
                    ((DetailTemplateCreateViewModel) p1Var4.c.getViewModel()).getTemplateEntity().account.setTarget(accountEntity3);
                    DetailTemplateCreateActivity detailTemplateCreateActivity4 = p1Var4.c;
                    detailTemplateCreateActivity4.mBinding.tvAccountFrom.setText(((DetailTemplateCreateViewModel) detailTemplateCreateActivity4.getViewModel()).getTemplateEntity().account.getTarget() != null ? ((DetailTemplateCreateViewModel) detailTemplateCreateActivity4.getViewModel()).getTemplateEntity().account.getTarget().name : "");
                }
                break;
            case 6:
                AccountEntity accountEntity4 = (AccountEntity) obj;
                if (j3 != -1 && accountEntity4 != null) {
                    p1 p1Var5 = (p1) this.f1404b;
                    ((DetailTemplateCreateViewModel) p1Var5.c.getViewModel()).getTemplateEntity().account2.setTarget(accountEntity4);
                    DetailTemplateCreateActivity detailTemplateCreateActivity5 = p1Var5.c;
                    detailTemplateCreateActivity5.mBinding.tvAccountTo.setText(((DetailTemplateCreateViewModel) detailTemplateCreateActivity5.getViewModel()).getTemplateEntity().account2.getTarget() != null ? ((DetailTemplateCreateViewModel) detailTemplateCreateActivity5.getViewModel()).getTemplateEntity().account2.getTarget().name : "");
                }
                break;
            case 9:
                PreActivity preActivity = (PreActivity) ((g) this.f1404b).f1363b;
                preActivity.mBookId = j3;
                preActivity.mBinding.title.tvTitle.setText(((AccountBookEntity) obj).name);
                da.e eVarB = da.e.b();
                long j4 = preActivity.mBookId;
                k3.i iVar = new k3.i();
                iVar.f7176a = j4;
                eVarB.e(iVar);
                break;
        }
    }
    public void l(int i10, Object obj) {
        p1 p1Var = (p1) this.f1404b;
        TemplateEntity templateEntity = p1Var.f1409b;
        templateEntity.currency = (int) ((CurrencyEntity) obj).id;
        p1Var.c.mBinding.layoutCurrency.setText(com.cxincx.jz.setting.currency.c.d(templateEntity.currency).name);
    }
}
