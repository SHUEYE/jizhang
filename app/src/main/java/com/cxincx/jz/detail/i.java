package com.cxincx.jz.detail;

import android.app.Dialog;
import android.text.TextUtils;
import android.view.View;
import com.airbnb.lottie.LottieAnimationView;
import com.cxincx.jz.account.AccountDetailActivity;
import com.cxincx.jz.detail.vm.DetailBatchEditViewModel;
import com.cxincx.jz.detail.vm.DetailCalendarViewModel;
import com.cxincx.jz.detail.vm.DetailCreateFragmentViewModel;
import com.cxincx.jz.detail.vm.DetailRefundViewModel;
import com.cxincx.jz.entity.AccountEntity;
import com.cxincx.jz.entity.CurrencyEntity;
import com.cxincx.jz.entity.DetailLinkEntity;
import com.cxincx.jz.entity.ItemTypeEntity;
import com.cxincx.jz.entity.MemberEntity;
import com.cxincx.jz.entity.ShopEntity;
import com.google.android.material.textfield.TextInputLayout;
import com.hjq.toast.Toaster;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class i implements com.cxincx.base.adapter.e, com.cxincx.base.widget.e, com.cxincx.jz.detail.selector.base.a, com.cxincx.jz.detail.selector.base.b, com.cxincx.jz.widget.dialog.b, v2.a, com.cxincx.jz.widget.dialog.c, com.cxincx.jz.detail.widget.m, v2.b, com.cxincx.jz.widget.dialog.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1373a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f1374b;

    public /* synthetic */ i(int i10, Object obj) {
        this.f1373a = i10;
        this.f1374b = obj;
    }
    public void a(boolean z4) {
        LottieAnimationView lottieAnimationView;
        if (!z4 || (lottieAnimationView = ((DetailListActivity) this.f1374b).mBinding.emptyView.f2425b) == null) {
            return;
        }
        lottieAnimationView.setProgress(0.0f);
    }
    public void b(boolean z4) {
        v vVar = (v) this.f1374b;
        vVar.f1534b.setNotIncludeBudget(z4);
        vVar.c.updateIncludeText();
    }

    /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r1v12, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r1v17, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r1v2, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r1v5, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r1v7, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r1v9, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r8v17, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    public void d(List list) {
        DetailCreateActivity detailCreateActivity;
        switch (this.f1373a) {
            case 2:
                ArrayList arrayListX = com.cxincx.jz.core.db.q.x(list);
                DetailBatchEditActivity detailBatchEditActivity = ((a) this.f1374b).f1291b;
                ((DetailBatchEditViewModel) detailBatchEditActivity.getViewModel()).setReplaceMemberFrom(arrayListX);
                detailBatchEditActivity.updateMember();
                break;
            case 3:
                ArrayList arrayListX2 = com.cxincx.jz.core.db.q.x(list);
                DetailBatchEditActivity detailBatchEditActivity2 = ((a) this.f1374b).f1291b;
                ((DetailBatchEditViewModel) detailBatchEditActivity2.getViewModel()).setReplaceMemberTo(arrayListX2);
                detailBatchEditActivity2.updateMember();
                break;
            case 4:
                a aVar = (a) ((f0) this.f1374b).f1358b;
                ((DetailBatchEditViewModel) aVar.f1291b.getViewModel()).setTagEntityList(list);
                aVar.f1291b.updateTag();
                break;
            case 5:
                DetailBatchEditActivity detailBatchEditActivity3 = ((a) this.f1374b).f1291b;
                ((DetailBatchEditViewModel) detailBatchEditActivity3.getViewModel()).setReplaceTagFrom(list);
                detailBatchEditActivity3.updateTag();
                break;
            case 6:
                DetailBatchEditActivity detailBatchEditActivity4 = ((a) this.f1374b).f1291b;
                ((DetailBatchEditViewModel) detailBatchEditActivity4.getViewModel()).setReplaceTagTo(list);
                detailBatchEditActivity4.updateTag();
                break;
            case 15:
                if (!k0.a.B(list)) {
                    ArrayList arrayListX3 = com.cxincx.jz.core.db.q.x(list);
                    a aVar2 = (a) ((f0) this.f1374b).f1358b;
                    ((DetailBatchEditViewModel) aVar2.f1291b.getViewModel()).setMemberEntityList(arrayListX3);
                    aVar2.f1291b.updateMember();
                    break;
                }
                break;
            case 18:
                if (!k0.a.B(list)) {
                    ArrayList arrayListX4 = com.cxincx.jz.core.db.q.x(list);
                    v vVar = (v) this.f1374b;
                    DetailCreateFragmentViewModel detailCreateFragmentViewModel = vVar.f1534b;
                    detailCreateFragmentViewModel.setSelectMemberFromUser(true);
                    detailCreateFragmentViewModel.getMemberEntity().setValue(arrayListX4);
                    double dA = 0.0d;
                    if (k0.a.C(arrayListX4)) {
                        Iterator it = arrayListX4.iterator();
                        while (it.hasNext()) {
                            dA += ((MemberEntity) it.next()).amount;
                        }
                        dA = com.cxincx.jz.core.util.d.A(dA);
                    }
                    if (dA > detailCreateFragmentViewModel.getCommonModelLiveData().getValue().a() && (detailCreateActivity = (DetailCreateActivity) vVar.c.getActivity()) != null) {
                        detailCreateActivity.getKeyboard().j(com.cxincx.jz.utils.b.a(dA));
                        break;
                    }
                }
                break;
            default:
                u uVar = (u) this.f1374b;
                com.cxincx.jz.detail.vm.c value = ((DetailCreateFragmentViewModel) uVar.f1529b.getViewModel()).getCommonModelLiveData().getValue();
                value.f1578f = list;
                ((DetailCreateFragmentViewModel) uVar.f1529b.getViewModel()).getCommonModelLiveData().setValue(value);
                break;
        }
    }
    public void e(Dialog dialog, TextInputLayout textInputLayout, String str) {
        DetailLinkActivity detailLinkActivity = (DetailLinkActivity) this.f1374b;
        if (!TextUtils.equals(detailLinkActivity.mLinkEntity.name, str)) {
            detailLinkActivity.mLinkEntity.name = str;
            detailLinkActivity.setTitle(str);
            com.cxincx.jz.core.db.h.n(DetailLinkEntity.class).j(detailLinkActivity.mLinkEntity);
            da.e.b().e(new k3.g(5));
        }
        dialog.dismiss();
    }
    public void f(Dialog dialog, String str) {
        switch (this.f1373a) {
            case 8:
                dialog.dismiss();
                b bVar = (b) ((f0) this.f1374b).f1358b;
                bVar.f1308b.setAddRemarkStr(str);
                bVar.c.updateRemark();
                break;
            case 9:
                if (!TextUtils.isEmpty(str)) {
                    dialog.dismiss();
                    b bVar2 = (b) this.f1374b;
                    bVar2.f1308b.setReplaceRemarkFrom(str);
                    bVar2.c.updateRemark();
                } else {
                    Toaster.show(com.cxincx.jz.R.string.batch_replace_hint);
                }
                break;
            case 10:
                dialog.dismiss();
                b bVar3 = (b) this.f1374b;
                bVar3.f1308b.setReplaceRemarkTo(str);
                bVar3.c.updateRemark();
                break;
            default:
                if (!TextUtils.isEmpty(str)) {
                    t0 t0Var = (t0) this.f1374b;
                    DetailRefundViewModel detailRefundViewModel = t0Var.f1525b;
                    detailRefundViewModel.setAccountAmount(com.cxincx.jz.core.util.d.B(str));
                    t0Var.c.mBinding.tvAccountAmount.setText(com.cxincx.jz.utils.b.a(detailRefundViewModel.getAccountAmount()));
                    dialog.dismiss();
                } else {
                    Toaster.show(com.cxincx.jz.R.string.detail_refund_account_amount_hint);
                }
                break;
        }
    }
    public void g(Date date) {
        m mVar = (m) this.f1374b;
        DetailCalendarViewModel detailCalendarViewModel = mVar.f1394b;
        detailCalendarViewModel.setTime(date);
        mVar.c.mHeaderBinding.calendar.c(detailCalendarViewModel.getYear(), detailCalendarViewModel.getMonth(), detailCalendarViewModel.getDay());
    }
    public void h(boolean z4) {
        v vVar = (v) this.f1374b;
        vVar.f1534b.setNotIncludeSpeedingIncome(z4);
        vVar.c.updateIncludeText();
    }

    /* JADX DEBUG: Multi-variable search result rejected for r1v1, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    public void i(Object obj) {
        u uVar = (u) this.f1374b;
        ((DetailCreateFragmentViewModel) uVar.f1529b.getViewModel()).setBorrowDate((Date) obj);
        uVar.f1529b.updateBorrowDateText();
    }

    /* JADX DEBUG: Multi-variable search result rejected for r3v2, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r3v4, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r3v6, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r4v16, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r4v20, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r4v3, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r4v5, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r4v7, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    public void j(long j3, Object obj) {
        switch (this.f1373a) {
            case 7:
                ShopEntity shopEntity = (ShopEntity) obj;
                if (j3 != -1) {
                    DetailBatchEditActivity detailBatchEditActivity = ((a) this.f1374b).f1291b;
                    if (j3 != 0) {
                        ((DetailBatchEditViewModel) detailBatchEditActivity.getViewModel()).setClearShop(false);
                        if (shopEntity != null) {
                            ((DetailBatchEditViewModel) detailBatchEditActivity.getViewModel()).setShopEntity(shopEntity);
                            detailBatchEditActivity.updateShop();
                        }
                    } else {
                        ((DetailBatchEditViewModel) detailBatchEditActivity.getViewModel()).setClearShop(true);
                        detailBatchEditActivity.updateShop();
                    }
                    break;
                }
                break;
            case 11:
                ItemTypeEntity itemTypeEntity = (ItemTypeEntity) obj;
                if (j3 != -1 && itemTypeEntity != null) {
                    DetailBatchEditActivity detailBatchEditActivity2 = ((b) this.f1374b).c;
                    ((DetailBatchEditViewModel) detailBatchEditActivity2.getViewModel()).setItemTypeEntity(itemTypeEntity);
                    detailBatchEditActivity2.updateType();
                }
                break;
            case 13:
                AccountEntity accountEntity = (AccountEntity) obj;
                if (j3 != -1 && accountEntity != null) {
                    DetailBatchEditActivity detailBatchEditActivity3 = ((a) this.f1374b).f1291b;
                    ((DetailBatchEditViewModel) detailBatchEditActivity3.getViewModel()).setAccountEntity(accountEntity);
                    detailBatchEditActivity3.updateAccount();
                }
                break;
            case 14:
                AccountEntity accountEntity2 = (AccountEntity) obj;
                if (j3 != -1 && accountEntity2 != null) {
                    DetailBatchEditActivity detailBatchEditActivity4 = ((a) this.f1374b).f1291b;
                    ((DetailBatchEditViewModel) detailBatchEditActivity4.getViewModel()).setAccountEntity2(accountEntity2);
                    detailBatchEditActivity4.updateAccount2();
                }
                break;
            case 20:
                ShopEntity shopEntity2 = (ShopEntity) obj;
                if (j3 != -1) {
                    v vVar = (v) this.f1374b;
                    if (j3 == 0) {
                        com.cxincx.jz.detail.vm.c value = vVar.f1534b.getCommonModelLiveData().getValue();
                        value.f1580i = null;
                        vVar.f1534b.getCommonModelLiveData().setValue(value);
                    } else if (shopEntity2 != null) {
                        com.cxincx.jz.detail.vm.c value2 = vVar.f1534b.getCommonModelLiveData().getValue();
                        value2.f1580i = shopEntity2;
                        vVar.f1534b.getCommonModelLiveData().setValue(value2);
                    }
                    break;
                }
                break;
            case 23:
                AccountEntity accountEntity3 = (AccountEntity) obj;
                if (j3 > 0 && accountEntity3 != null) {
                    v vVar2 = (v) this.f1374b;
                    vVar2.f1534b.setSelectAccountFromUser(true);
                    vVar2.f1534b.getAccountEntity().setValue(accountEntity3);
                }
                break;
            case 25:
                AccountEntity accountEntity4 = (AccountEntity) obj;
                if (j3 > 0 && accountEntity4 != null) {
                    ((v) this.f1374b).f1534b.getAccountFromEntity().setValue(accountEntity4);
                }
                break;
            case 26:
                AccountEntity accountEntity5 = (AccountEntity) obj;
                if (j3 > 0 && accountEntity5 != null) {
                    ((v) this.f1374b).f1534b.getAccountToEntity().setValue(accountEntity5);
                }
                break;
            default:
                AccountEntity accountEntity6 = (AccountEntity) obj;
                if (j3 != -1 && accountEntity6 != null) {
                    DetailRefundActivity detailRefundActivity = (DetailRefundActivity) ((g) this.f1374b).f1363b;
                    ((DetailRefundViewModel) detailRefundActivity.getViewModel()).setAccountEntity(accountEntity6);
                    detailRefundActivity.mBinding.tvAccount.setText(accountEntity6.name);
                    ((DetailRefundViewModel) detailRefundActivity.getViewModel()).updateAccountAmount(com.cxincx.jz.core.util.d.B(detailRefundActivity.mBinding.tvAmount.getText().toString()));
                    detailRefundActivity.updateCurrency();
                }
                break;
        }
    }
    public void k(View view, int i10, Object obj, int i11) {
        AccountDetailActivity.start(((DetailCalendarActivity.AnonymousClass2) this.f1374b)._outer().getActivity(), (AccountEntity) obj);
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v0, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    public void l(int i10, Object obj) {
        switch (this.f1373a) {
            case 12:
                DetailBatchEditActivity detailBatchEditActivity = ((a) this.f1374b).f1291b;
                ((DetailBatchEditViewModel) detailBatchEditActivity.getViewModel()).setCurrency((int) ((CurrencyEntity) obj).id);
                detailBatchEditActivity.updateCurrency();
                break;
            default:
                String str = (String) obj;
                DetailCreateActivity detailCreateActivity = (DetailCreateActivity) ((DetailCreateFragment) ((x) this.f1374b).f1675b).getActivity();
                if (detailCreateActivity != null) {
                    detailCreateActivity.getKeyboard().j(str);
                }
                break;
        }
    }
}
