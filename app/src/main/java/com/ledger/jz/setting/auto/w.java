package com.ledger.jz.setting.auto;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.DialogInterface;
import android.view.View;
import com.ledger.jz.detail.DetailCreateStarter;
import com.ledger.jz.detail.widget.DetailRemarkDialog;
import com.ledger.jz.entity.AccountEntity;
import com.ledger.jz.entity.DetailEntity;
import com.google.android.material.dialog.MaterialAlertDialogBuilder;
import com.hjq.toast.Toaster;

/* JADX INFO: loaded from: classes3.dex */
public final class w implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2090a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ AutoWidget f2091b;

    public /* synthetic */ w(AutoWidget autoWidget, int i10) {
        this.f2090a = i10;
        this.f2091b = autoWidget;
    }
    public final void onClick(View view) {
        switch (this.f2090a) {
            case 0:
                com.ledger.jz.core.state.d.A(Boolean.TRUE, "auto_edit_tip");
                ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(this.f2091b.mBinding.layoutTip.getHeight(), 0);
                valueAnimatorOfInt.setDuration(300L);
                valueAnimatorOfInt.addUpdateListener(new u(0, this));
                valueAnimatorOfInt.addListener(new v(this));
                valueAnimatorOfInt.start();
                break;
            case 1:
                AutoWidget autoWidget = this.f2091b;
                DetailCreateStarter.startToEditFromAuto(autoWidget.mContext, (DetailEntity) com.ledger.jz.core.db.h.n(DetailEntity.class).d(autoWidget.vm.c), true);
                autoWidget.hide();
                break;
            case 2:
                AutoWidget autoWidget2 = this.f2091b;
                autoWidget2.hide();
                autoWidget2.vm.f6127b.remark = autoWidget2.vm.f6130h;
                new AutoWidget(autoWidget2.mContext, autoWidget2.vm).show();
                break;
            case 3:
                AutoWidget autoWidget3 = this.f2091b;
                autoWidget3.hide();
                autoWidget3.vm.f6127b.remark = autoWidget3.vm.f6130h;
                new AutoWidget(autoWidget3.mContext, autoWidget3.vm).show();
                long j3 = autoWidget3.vm.c;
                if (j3 > 0) {
                    com.ledger.jz.core.util.g.a(new com.ledger.jz.setting.auto.billparser.b(0, j3));
                    break;
                }
                break;
            case 4:
                this.f2091b.showImageDialog();
                break;
            case 5:
                com.ledger.jz.setting.currency.c.l(this.f2091b.mContext, new com.ledger.jz.main.home.f(8, this));
                break;
            case 6:
                this.f2091b.showTagList();
                break;
            case 7:
                this.f2091b.showRemarkList();
                break;
            case 8:
                AutoWidget autoWidget4 = this.f2091b;
                com.bumptech.glide.c.l(autoWidget4.mContext, autoWidget4.vm.f6127b.isNotInclude, autoWidget4.vm.f6127b.isReimbursement, new com.ledger.jz.main.home.f(9, this));
                break;
            case 9:
                AutoWidget autoWidget5 = this.f2091b;
                autoWidget5.hideKeyboard();
                autoWidget5.vm.f6127b.isPre = !autoWidget5.vm.f6127b.isPre;
                autoWidget5.updatePreText();
                break;
            case 10:
                AutoWidget autoWidget6 = this.f2091b;
                autoWidget6.hideKeyboard();
                if (autoWidget6.vm.f6127b.bx == 0) {
                    autoWidget6.vm.f6127b.bx = 1;
                } else {
                    autoWidget6.vm.f6127b.bx = 0;
                }
                autoWidget6.updateBxText();
                break;
            case 11:
                this.f2091b.showLinkRefund();
                break;
            case 12:
                this.f2091b.showLinkBx();
                break;
            case 13:
                this.f2091b.showLinkPre();
                break;
            case 14:
                AutoWidget autoWidget7 = this.f2091b;
                DetailRemarkDialog.show(autoWidget7.mContext, autoWidget7.vm.f6127b.remark, autoWidget7.vm.f6127b.detailType, new com.ledger.jz.detail.c(4, this));
                break;
            case 15:
                this.f2091b.save(true);
                break;
            case 16:
                this.f2091b.showHandlingFeeDialog();
                break;
            case 17:
                this.f2091b.showPreferentialDialog();
                break;
            case 18:
                this.f2091b.showInterestDialog();
                break;
            case 19:
                AutoWidget autoWidget8 = this.f2091b;
                if (autoWidget8.mBottomSheetBehavior.getState() == 4) {
                    autoWidget8.mBottomSheetBehavior.setState(3);
                    autoWidget8.toggleExpand(true);
                    autoWidget8.toggleBgView(true);
                }
                break;
            case 20:
                AutoWidget autoWidget9 = this.f2091b;
                autoWidget9.showAccount1(autoWidget9.vm.f6127b.t());
                break;
            case 21:
                AutoWidget autoWidget10 = this.f2091b;
                autoWidget10.showAccount2(autoWidget10.vm.f6127b.u());
                break;
            case 22:
                AutoWidget autoWidget11 = this.f2091b;
                if (autoWidget11.vm.f6133k.getValue() != null) {
                    Toaster.show(com.ledger.jz.R.string.detail_multi_account_transfer);
                } else {
                    AccountEntity target = autoWidget11.vm.f6127b.account.getTarget();
                    autoWidget11.vm.f6127b.account.setTarget(autoWidget11.vm.f6127b.account2.getTarget());
                    autoWidget11.vm.f6127b.account2.setTarget(target);
                    autoWidget11.updateAccountText();
                    autoWidget11.updateAccount2Text();
                }
                break;
            case 23:
                this.f2091b.showMemberList();
                break;
            case 24:
                this.f2091b.showShopList();
                break;
            case 25:
                this.f2091b.showTypeList();
                break;
            case 26:
                this.f2091b.showDateDialog();
                break;
            case 27:
                AutoWidget autoWidget12 = this.f2091b;
                Context context = autoWidget12.mContext;
                DetailEntity detailEntity = autoWidget12.vm.f6127b;
                com.ledger.jz.main.home.f fVar = new com.ledger.jz.main.home.f(10, this);
                if (detailEntity.borrowDate != null) {
                    k0.a.F(new MaterialAlertDialogBuilder(context).setItems(com.ledger.jz.R.array.detail_borrow_date, (DialogInterface.OnClickListener) new com.ledger.jz.account.p(detailEntity, fVar, context, 4, false)).create());
                } else {
                    k0.a.G(context, null, true, ts -> { detailEntity.borrowDate = new java.util.Date(ts); fVar.i(null); });
                }
                break;
            case 28:
                this.f2091b.save(false);
                break;
            default:
                this.f2091b.hide();
                break;
        }
    }
}
