package com.cxincx.jz.detail;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.lifecycle.ViewModelProvider;
import com.cxincx.jz.databinding.DetailBatchEditActivityBinding;
import com.cxincx.jz.detail.selector.base.SelectDialogWrapActivity;
import com.cxincx.jz.detail.vm.DetailBatchEditViewModel;
import com.cxincx.jz.entity.DetailEntity;
import com.cxincx.jz.entity.MemberEntity;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class DetailBatchEditActivity extends SelectDialogWrapActivity<DetailBatchEditViewModel> {
    public DetailBatchEditActivityBinding mBinding;

    /* JADX INFO: Access modifiers changed from: private */
    public void save() {
        o1.a.w(this, 12, new v1(2, this), null, false);
    }

    public static void start(Context context, int i10, List<Long> list) {
        if (list == null || list.size() == 0 || i10 == 4) {
            return;
        }
        long[] jArr = new long[list.size()];
        Iterator<Long> it = list.iterator();
        int i11 = 0;
        while (it.hasNext()) {
            jArr[i11] = it.next().longValue();
            i11++;
        }
        Intent intent = new Intent(context, (Class<?>) DetailBatchEditActivity.class);
        intent.putExtra("init", i10);
        intent.putExtra("init2", jArr);
        context.startActivity(intent);
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v0, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r0v11, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r0v5, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r1v3, resolved type: ViewModel */
    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public void updateAccount() {
        if (((DetailBatchEditViewModel) getViewModel()).getDetailType() == 3) {
            this.mBinding.tvAccount.setVisibility(8);
            return;
        }
        this.mBinding.tvAccount.setVisibility(0);
        if (DetailEntity.w(((DetailBatchEditViewModel) getViewModel()).getDetailType())) {
            this.mBinding.tvAccount.setTitle(com.cxincx.jz.R.string.auto_widget_account);
        } else {
            this.mBinding.tvAccount.setTitle(com.cxincx.jz.R.string.batch_account);
        }
        if (((DetailBatchEditViewModel) getViewModel()).getAccountEntity() == null) {
            this.mBinding.tvAccount.setText(com.cxincx.jz.R.string.batch_no_change);
            this.mBinding.tvAccount.setTextColor(com.cxincx.jz.core.util.c.f(this));
        } else {
            this.mBinding.tvAccount.setText(((DetailBatchEditViewModel) getViewModel()).getAccountEntity().name);
            this.mBinding.tvAccount.setTextColor(com.cxincx.jz.core.util.c.i(this));
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v0, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r0v7, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r1v3, resolved type: ViewModel */
    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public void updateAccount2() {
        if (((DetailBatchEditViewModel) getViewModel()).getDetailType() != 2) {
            this.mBinding.tvAccount2.setVisibility(8);
            return;
        }
        this.mBinding.tvAccount2.setVisibility(0);
        if (((DetailBatchEditViewModel) getViewModel()).getAccountEntity2() == null) {
            this.mBinding.tvAccount2.setText(com.cxincx.jz.R.string.batch_no_change);
            this.mBinding.tvAccount2.setTextColor(com.cxincx.jz.core.util.c.f(this));
        } else {
            this.mBinding.tvAccount2.setText(((DetailBatchEditViewModel) getViewModel()).getAccountEntity2().name);
            this.mBinding.tvAccount2.setTextColor(com.cxincx.jz.core.util.c.i(this));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateAll() {
        updateDate();
        updateTime();
        updateAccount();
        updateAccount2();
        updateMember();
        updateType();
        updateBudget();
        updateIncludeSpeeding();
        updateBx();
        updateRefund();
        updateRemark();
        updateCurrency();
        updateShop();
        updateTag();
        if (com.cxincx.jz.core.state.d.O) {
            this.mBinding.tvCurrency.setVisibility(8);
        }
        if (com.cxincx.jz.core.state.d.v()) {
            this.mBinding.tvBudget.setVisibility(8);
        }
        if (com.cxincx.jz.core.state.d.L) {
            this.mBinding.tvShop.setVisibility(8);
        }
        if (com.cxincx.jz.core.state.d.K) {
            this.mBinding.tvMember.setVisibility(8);
        }
        if (com.cxincx.jz.core.state.d.M) {
            this.mBinding.tvTag.setVisibility(8);
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v0, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r0v16, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r0v5, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r1v2, resolved type: ViewModel */
    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public void updateBudget() {
        if (((DetailBatchEditViewModel) getViewModel()).getDetailType() != 0 && ((DetailBatchEditViewModel) getViewModel()).getDetailType() != 1) {
            this.mBinding.tvBudget.setVisibility(8);
            return;
        }
        this.mBinding.tvBudget.setVisibility(0);
        if (((DetailBatchEditViewModel) getViewModel()).getBudget() == -1) {
            this.mBinding.tvBudget.setText(com.cxincx.jz.R.string.batch_no_change);
            this.mBinding.tvBudget.setTextColor(com.cxincx.jz.core.util.c.f(this));
        } else {
            this.mBinding.tvBudget.setText(((DetailBatchEditViewModel) getViewModel()).getBudget() == 0 ? com.cxincx.jz.R.string.budget_include_budget : com.cxincx.jz.R.string.budget_not_include);
            this.mBinding.tvBudget.setTextColor(com.cxincx.jz.core.util.c.i(this));
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v0, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r0v7, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r1v3, resolved type: ViewModel */
    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public void updateBx() {
        if (((DetailBatchEditViewModel) getViewModel()).getDetailType() != 0) {
            this.mBinding.tvBx.setVisibility(8);
            return;
        }
        this.mBinding.tvBx.setVisibility(0);
        if (((DetailBatchEditViewModel) getViewModel()).getBx() == -1) {
            this.mBinding.tvBx.setText(com.cxincx.jz.R.string.batch_no_change);
            this.mBinding.tvBx.setTextColor(com.cxincx.jz.core.util.c.f(this));
        } else {
            this.mBinding.tvBx.setText(DetailEntity.g(((DetailBatchEditViewModel) getViewModel()).getBx()));
            this.mBinding.tvBx.setTextColor(com.cxincx.jz.core.util.c.i(this));
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v0, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r1v1, resolved type: ViewModel */
    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public void updateCurrency() {
        if (((DetailBatchEditViewModel) getViewModel()).getCurrency() == -1) {
            this.mBinding.tvCurrency.setText(com.cxincx.jz.R.string.batch_no_change);
            this.mBinding.tvCurrency.setTextColor(com.cxincx.jz.core.util.c.f(this));
        } else {
            this.mBinding.tvCurrency.setText(com.cxincx.jz.setting.currency.c.d(((DetailBatchEditViewModel) getViewModel()).getCurrency()).name);
            this.mBinding.tvCurrency.setTextColor(com.cxincx.jz.core.util.c.i(this));
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v0, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: ViewModel */
    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public void updateDate() {
        if (((DetailBatchEditViewModel) getViewModel()).getDate() == null) {
            this.mBinding.tvDate.setText(com.cxincx.jz.R.string.batch_no_change);
            this.mBinding.tvDate.setTextColor(com.cxincx.jz.core.util.c.f(this));
        } else {
            this.mBinding.tvDate.setText(o1.h.v(((DetailBatchEditViewModel) getViewModel()).getDate().getTimeInMillis()));
            this.mBinding.tvDate.setTextColor(com.cxincx.jz.core.util.c.i(this));
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v0, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r0v16, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r0v5, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r1v2, resolved type: ViewModel */
    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public void updateIncludeSpeeding() {
        if (((DetailBatchEditViewModel) getViewModel()).getDetailType() != 0 && ((DetailBatchEditViewModel) getViewModel()).getDetailType() != 1) {
            this.mBinding.tvInclude.setVisibility(8);
            return;
        }
        this.mBinding.tvInclude.setVisibility(0);
        if (((DetailBatchEditViewModel) getViewModel()).getIncludeSpeeding() == -1) {
            this.mBinding.tvInclude.setText(com.cxincx.jz.R.string.batch_no_change);
            this.mBinding.tvInclude.setTextColor(com.cxincx.jz.core.util.c.f(this));
        } else {
            this.mBinding.tvInclude.setText(((DetailBatchEditViewModel) getViewModel()).getIncludeSpeeding() == 0 ? com.cxincx.jz.R.string.detail_include_speeding : com.cxincx.jz.R.string.detail_not_include_speeding);
            this.mBinding.tvInclude.setTextColor(com.cxincx.jz.core.util.c.i(this));
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v0, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r0v13, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r0v16, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r0v8, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r1v1, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r1v21, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r1v25, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r1v7, resolved type: ViewModel */
    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public void updateMember() {
        if (!DetailEntity.w(((DetailBatchEditViewModel) getViewModel()).getDetailType())) {
            this.mBinding.tvMember.setVisibility(8);
            return;
        }
        this.mBinding.tvMember.setVisibility(0);
        if (((DetailBatchEditViewModel) getViewModel()).isReplaceMember()) {
            this.mBinding.tvMember.setText(com.cxincx.jz.R.string.batch_replace);
            this.mBinding.tvMember.setTextColor(com.cxincx.jz.core.util.c.i(this));
            this.mBinding.layoutMemberReplace.setVisibility(0);
            this.mBinding.tvMemberReplace1.setText(MemberEntity.g(((DetailBatchEditViewModel) getViewModel()).getReplaceMemberFrom()));
            this.mBinding.tvMemberReplace2.setText(MemberEntity.g(((DetailBatchEditViewModel) getViewModel()).getReplaceMemberTo()));
            return;
        }
        this.mBinding.layoutMemberReplace.setVisibility(8);
        if (((DetailBatchEditViewModel) getViewModel()).getMemberEntityList() == null) {
            this.mBinding.tvMember.setText(com.cxincx.jz.R.string.batch_no_change);
            this.mBinding.tvMember.setTextColor(com.cxincx.jz.core.util.c.f(this));
            return;
        }
        String strG = MemberEntity.g(((DetailBatchEditViewModel) getViewModel()).getMemberEntityList());
        if (!((DetailBatchEditViewModel) getViewModel()).isAddMember()) {
            this.mBinding.tvMember.setText(strG);
            this.mBinding.tvMember.setTextColor(com.cxincx.jz.core.util.c.i(this));
        } else if (!k0.a.C(((DetailBatchEditViewModel) getViewModel()).getMemberEntityList())) {
            this.mBinding.tvMember.setText(com.cxincx.jz.R.string.batch_no_change);
            this.mBinding.tvMember.setTextColor(com.cxincx.jz.core.util.c.f(this));
        } else {
            this.mBinding.tvMember.setText(androidx.appcompat.app.f.C("新增：", strG));
            this.mBinding.tvMember.setTextColor(com.cxincx.jz.core.util.c.i(this));
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v0, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r0v7, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r1v3, resolved type: ViewModel */
    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public void updateRefund() {
        if (((DetailBatchEditViewModel) getViewModel()).getDetailType() != 0) {
            this.mBinding.tvRefund.setVisibility(8);
            return;
        }
        this.mBinding.tvRefund.setVisibility(0);
        if (((DetailBatchEditViewModel) getViewModel()).getRefund() == -1) {
            this.mBinding.tvRefund.setText(com.cxincx.jz.R.string.batch_no_change);
            this.mBinding.tvRefund.setTextColor(com.cxincx.jz.core.util.c.f(this));
        } else {
            this.mBinding.tvRefund.setText(((DetailBatchEditViewModel) getViewModel()).getRefund() == 0 ? com.cxincx.jz.R.string.batch_refund_no : com.cxincx.jz.R.string.batch_refund_all);
            this.mBinding.tvRefund.setTextColor(com.cxincx.jz.core.util.c.i(this));
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v3, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r1v16, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r1v19, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r1v3, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r1v7, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r2v2, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r3v0, resolved type: ViewModel */
    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public void updateRemark() {
        if (((DetailBatchEditViewModel) getViewModel()).isAddRemark()) {
            this.mBinding.layoutRemarkReplace.setVisibility(8);
            this.mBinding.tvRemark.setTextColor(com.cxincx.jz.core.util.c.i(this));
            this.mBinding.tvRemark.setText(((DetailBatchEditViewModel) getViewModel()).getRemark());
            this.mBinding.tvRemark.setText(getString(com.cxincx.jz.R.string.batch_remark_add, ((DetailBatchEditViewModel) getViewModel()).getAddRemarkStr()));
            return;
        }
        if (((DetailBatchEditViewModel) getViewModel()).isReplaceRemark()) {
            this.mBinding.layoutRemarkReplace.setVisibility(0);
            this.mBinding.tvRemark.setText(com.cxincx.jz.R.string.batch_replace);
            this.mBinding.tvRemark.setTextColor(com.cxincx.jz.core.util.c.i(this));
            this.mBinding.tvRemarkReplace1.setText(((DetailBatchEditViewModel) getViewModel()).getReplaceRemarkFrom());
            this.mBinding.tvRemarkReplace2.setText(((DetailBatchEditViewModel) getViewModel()).getReplaceRemarkTo());
            return;
        }
        this.mBinding.layoutRemarkReplace.setVisibility(8);
        if (((DetailBatchEditViewModel) getViewModel()).getRemark() == null) {
            this.mBinding.tvRemark.setText(com.cxincx.jz.R.string.batch_no_change);
            this.mBinding.tvRemark.setTextColor(com.cxincx.jz.core.util.c.f(this));
        } else {
            this.mBinding.tvRemark.setTextColor(com.cxincx.jz.core.util.c.i(this));
            this.mBinding.tvRemark.setText(((DetailBatchEditViewModel) getViewModel()).getRemark());
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v0, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r0v11, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r0v8, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r1v2, resolved type: ViewModel */
    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public void updateShop() {
        if (!DetailEntity.w(((DetailBatchEditViewModel) getViewModel()).getDetailType())) {
            this.mBinding.tvShop.setVisibility(8);
            return;
        }
        this.mBinding.tvShop.setVisibility(0);
        if (((DetailBatchEditViewModel) getViewModel()).isClearShop()) {
            this.mBinding.tvShop.setText(com.cxincx.jz.R.string.detail_shop_none);
            this.mBinding.tvShop.setTextColor(com.cxincx.jz.core.util.c.i(this));
        } else if (((DetailBatchEditViewModel) getViewModel()).getShopEntity() == null) {
            this.mBinding.tvShop.setText(com.cxincx.jz.R.string.batch_no_change);
            this.mBinding.tvShop.setTextColor(com.cxincx.jz.core.util.c.f(this));
        } else {
            this.mBinding.tvShop.setText(((DetailBatchEditViewModel) getViewModel()).getShopEntity().name);
            this.mBinding.tvShop.setTextColor(com.cxincx.jz.core.util.c.i(this));
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v0, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r0v5, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r0v8, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r1v1, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r1v22, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r1v26, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r1v7, resolved type: ViewModel */
    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public void updateTag() {
        if (((DetailBatchEditViewModel) getViewModel()).isReplaceTag()) {
            this.mBinding.tvTag.setText(com.cxincx.jz.R.string.batch_replace);
            this.mBinding.tvTag.setTextColor(com.cxincx.jz.core.util.c.i(this));
            this.mBinding.layoutTagReplace.setVisibility(0);
            this.mBinding.tvTagReplace1.setText(com.cxincx.jz.detail.vm.c.c(((DetailBatchEditViewModel) getViewModel()).getReplaceTagFrom()));
            this.mBinding.tvTagReplace2.setText(com.cxincx.jz.detail.vm.c.c(((DetailBatchEditViewModel) getViewModel()).getReplaceTagTo()));
            return;
        }
        this.mBinding.layoutTagReplace.setVisibility(8);
        if (((DetailBatchEditViewModel) getViewModel()).getTagEntityList() == null) {
            this.mBinding.tvTag.setText(com.cxincx.jz.R.string.batch_no_change);
            this.mBinding.tvTag.setTextColor(com.cxincx.jz.core.util.c.f(this));
            return;
        }
        String strC = com.cxincx.jz.detail.vm.c.c(((DetailBatchEditViewModel) getViewModel()).getTagEntityList());
        if (!((DetailBatchEditViewModel) getViewModel()).isAddTag()) {
            this.mBinding.tvTag.setText(strC);
            this.mBinding.tvTag.setTextColor(com.cxincx.jz.core.util.c.i(this));
        } else if (!k0.a.C(((DetailBatchEditViewModel) getViewModel()).getTagEntityList())) {
            this.mBinding.tvTag.setText(com.cxincx.jz.R.string.batch_no_change);
            this.mBinding.tvTag.setTextColor(com.cxincx.jz.core.util.c.f(this));
        } else {
            this.mBinding.tvTag.setText(androidx.appcompat.app.f.C("新增：", strC));
            this.mBinding.tvTag.setTextColor(com.cxincx.jz.core.util.c.i(this));
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v0, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: ViewModel */
    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public void updateTime() {
        if (((DetailBatchEditViewModel) getViewModel()).getTime() == null) {
            this.mBinding.tvTime.setText(com.cxincx.jz.R.string.batch_no_change);
            this.mBinding.tvTime.setTextColor(com.cxincx.jz.core.util.c.f(this));
        } else {
            this.mBinding.tvTime.setText(o1.h.n(((DetailBatchEditViewModel) getViewModel()).getTime().getTimeInMillis()));
            this.mBinding.tvTime.setTextColor(com.cxincx.jz.core.util.c.i(this));
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v0, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r0v5, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r1v2, resolved type: ViewModel */
    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public void updateType() {
        if (((DetailBatchEditViewModel) getViewModel()).getDetailType() == 3) {
            this.mBinding.tvType.setVisibility(8);
            return;
        }
        this.mBinding.tvType.setVisibility(0);
        if (((DetailBatchEditViewModel) getViewModel()).getItemTypeEntity() == null) {
            this.mBinding.tvType.setText(com.cxincx.jz.R.string.batch_no_change);
            this.mBinding.tvType.setTextColor(com.cxincx.jz.core.util.c.f(this));
        } else {
            this.mBinding.tvType.setText(((DetailBatchEditViewModel) getViewModel()).getItemTypeEntity().name);
            this.mBinding.tvType.setTextColor(com.cxincx.jz.core.util.c.i(this));
        }
    }
    public View getAppBarLiftTargetView(View view) {
        return this.mBinding.svContent;
    }
    public void initContentView() {
        DetailBatchEditActivityBinding detailBatchEditActivityBindingInflate = DetailBatchEditActivityBinding.inflate(getLayoutInflater());
        this.mBinding = detailBatchEditActivityBindingInflate;
        setContentView(detailBatchEditActivityBindingInflate.getRoot());
    }
    public void initFitsSystemView(View view) {
        u2.b.b(0, this.mBinding.bottomBar);
    }

    /* JADX DEBUG: Method merged with bridge method: initView(Lcom/cxincx/base/activity/BaseViewModel;)V */
    public void initView(DetailBatchEditViewModel detailBatchEditViewModel) {
        int i10 = 5;
        int i11 = 7;
        int i12 = 6;
        int i13 = 9;
        int i14 = 8;
        int i15 = 3;
        int i16 = 1;
        int i17 = 0;
        int i18 = 2;
        int i19 = 4;
        if (detailBatchEditViewModel.getIds() == null || detailBatchEditViewModel.getIds().length == 0 || detailBatchEditViewModel.getDetailType() == 4) {
            finish();
            return;
        }
        String string = getString(com.cxincx.jz.R.string.batch_info, Integer.valueOf(detailBatchEditViewModel.getIds().length), DetailEntity.i(detailBatchEditViewModel.getDetailType()));
        if (detailBatchEditViewModel.getDetailType() == 3) {
            StringBuilder sbV = androidx.appcompat.app.f.v(string);
            sbV.append(getString(com.cxincx.jz.R.string.batch_info_borrow));
            string = sbV.toString();
        }
        this.mBinding.tvTip.setText(string);
        updateAll();
        this.mBinding.btnRollback.setOnClickListener(new b(this, detailBatchEditViewModel, i19));
        this.mBinding.btnSave.setOnClickListener(new b(this, detailBatchEditViewModel, i14));
        this.mBinding.tvDate.setOnClickListener(new b(this, detailBatchEditViewModel, i13));
        this.mBinding.tvTime.setOnClickListener(new b(this, detailBatchEditViewModel, 10));
        this.mBinding.tvType.setOnClickListener(new b(this, detailBatchEditViewModel, 11));
        this.mBinding.tvCurrency.setOnClickListener(new a(this, i12));
        this.mBinding.tvAccount.setOnClickListener(new a(this, i11));
        this.mBinding.tvAccount2.setOnClickListener(new a(this, i14));
        this.mBinding.tvMember.setOnClickListener(new a(this, i13));
        this.mBinding.tvMemberReplace1.setOnClickListener(new a(this, i17));
        this.mBinding.tvMemberReplace2.setOnClickListener(new a(this, i16));
        this.mBinding.tvTag.setOnClickListener(new a(this, i18));
        this.mBinding.tvTagReplace1.setOnClickListener(new a(this, i15));
        this.mBinding.tvTagReplace2.setOnClickListener(new a(this, i19));
        this.mBinding.tvShop.setOnClickListener(new a(this, i10));
        this.mBinding.tvBudget.setOnClickListener(new b(this, detailBatchEditViewModel, i17));
        this.mBinding.tvInclude.setOnClickListener(new b(this, detailBatchEditViewModel, i16));
        this.mBinding.tvBx.setOnClickListener(new b(this, detailBatchEditViewModel, i18));
        this.mBinding.tvRefund.setOnClickListener(new b(this, detailBatchEditViewModel, i15));
        this.mBinding.tvRemark.setOnClickListener(new b(this, detailBatchEditViewModel, i10));
        this.mBinding.tvRemarkReplace1.setOnClickListener(new b(this, detailBatchEditViewModel, i12));
        this.mBinding.tvRemarkReplace2.setOnClickListener(new b(this, detailBatchEditViewModel, i11));
    }

    /* JADX DEBUG: Method merged with bridge method: initViewModel(Landroid/os/Bundle;)Lcom/cxincx/base/activity/BaseViewModel; */
    public DetailBatchEditViewModel initViewModel(Bundle bundle) {
        return (DetailBatchEditViewModel) new ViewModelProvider(this).get(DetailBatchEditViewModel.class);
    }
}
