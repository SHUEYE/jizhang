package com.ledger.jz.setting;

import android.os.Bundle;
import com.ledger.base.activity.BaseViewModel;
import com.ledger.jz.base.XxSettingActivity;
import com.ledger.jz.databinding.SettingBookActivityBinding;
import com.ledger.jz.entity.CurrencyEntity;
import com.ledger.jz.entity.MemberEntity;
import com.ledger.jz.entity.MemberEntity_;
import com.ledger.jz.entity.ShopEntity;
import com.ledger.jz.entity.ShopEntity_;
import com.ledger.jz.entity.TagEntity;
import com.ledger.jz.entity.TagEntity_;
import com.ledger.jz.widget.CommonSettingTextView;
import io.objectbox.query.Query;
import io.objectbox.query.QueryBuilder;

/* JADX INFO: loaded from: classes3.dex */
public class SettingBookActivity extends XxSettingActivity<BaseViewModel> {
    public SettingBookActivityBinding mBinding;

    /* JADX INFO: Access modifiers changed from: private */
    public void showBaseCurrencyDialog() {
        com.ledger.jz.setting.currency.c.l(getActivity(), new com.ledger.jz.main.home.f(4, this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateBaseCurrency(CurrencyEntity currencyEntity) {
        if (currencyEntity.id == com.ledger.jz.core.state.d.s().a().currency) {
            return;
        }
        showLoadingDialog(com.ledger.jz.R.string.doing);
        new c5.a(3, this, currencyEntity).f(new Void[0]);
    }

    public void updateDataCountChanged() {
        this.mBinding.tvSpeedingType.setText(String.valueOf(com.ledger.jz.core.db.q.M(0)));
        this.mBinding.tvIncomeType.setText(String.valueOf(com.ledger.jz.core.db.q.M(1)));
        this.mBinding.tvTransferType.setText(String.valueOf(com.ledger.jz.core.db.q.M(2)));
        this.mBinding.tvBorrowType.setText(String.valueOf(com.ledger.jz.core.db.q.M(3)));
        this.mBinding.tvSystemType.setText(String.valueOf(com.ledger.jz.core.db.q.M(4)));
        CommonSettingTextView commonSettingTextView = this.mBinding.tvTag;
        QueryBuilder queryBuilderL = com.ledger.jz.core.db.h.n(TagEntity.class).l();
        queryBuilderL.equal(TagEntity_.bookId, com.ledger.jz.core.state.d.s().a().id);
        queryBuilderL.equal(TagEntity_.isDelete, false);
        Query queryD = queryBuilderL.build();
        long jD = queryD.count();
        queryD.close();
        commonSettingTextView.setText(String.valueOf(jD));
        CommonSettingTextView commonSettingTextView2 = this.mBinding.tvShop;
        QueryBuilder queryBuilderL2 = com.ledger.jz.core.db.h.n(ShopEntity.class).l();
        queryBuilderL2.equal(ShopEntity_.bookId, com.ledger.jz.core.state.d.s().a().id);
        queryBuilderL2.equal(ShopEntity_.isDelete, false);
        Query queryD2 = queryBuilderL2.build();
        long jD2 = queryD2.count();
        queryD2.close();
        commonSettingTextView2.setText(String.valueOf(jD2));
        CommonSettingTextView commonSettingTextView3 = this.mBinding.tvMember;
        QueryBuilder queryBuilderL3 = com.ledger.jz.core.db.h.n(MemberEntity.class).l();
        queryBuilderL3.equal(MemberEntity_.bookId, com.ledger.jz.core.state.d.s().a().id);
        queryBuilderL3.equal(MemberEntity_.isDelete, false);
        Query queryD3 = queryBuilderL3.build();
        long jD3 = queryD3.count();
        queryD3.close();
        commonSettingTextView3.setText(String.valueOf(jD3));
    }
    public void initContentView() {
        SettingBookActivityBinding settingBookActivityBindingInflate = SettingBookActivityBinding.inflate(getLayoutInflater());
        this.mBinding = settingBookActivityBindingInflate;
        setContentView(settingBookActivityBindingInflate.getRoot());
    }
    public void initView(BaseViewModel baseViewModel) {
        this.mBinding.tvBaseCurrency.setText(com.ledger.jz.setting.currency.c.d(com.ledger.jz.core.state.d.s().a().currency).name);
        this.mBinding.tvBaseCurrency.setOnClickListener(new t0(this, 0));
        this.mBinding.tvSpeedingType.setOnClickListener(new t0(this, 1));
        this.mBinding.tvIncomeType.setOnClickListener(new t0(this, 2));
        this.mBinding.tvTransferType.setOnClickListener(new t0(this, 3));
        this.mBinding.tvBorrowType.setOnClickListener(new t0(this, 4));
        this.mBinding.tvSystemType.setOnClickListener(new t0(this, 5));
        this.mBinding.tvMember.setOnClickListener(new t0(this, 6));
        this.mBinding.tvTag.setOnClickListener(new t0(this, 7));
        this.mBinding.tvShop.setOnClickListener(new t0(this, 8));
        this.mBinding.tvShop.setVisibility(com.ledger.jz.core.state.d.L ? 8 : 0);
        this.mBinding.tvMember.setVisibility(com.ledger.jz.core.state.d.K ? 8 : 0);
        this.mBinding.tvTag.setVisibility(com.ledger.jz.core.state.d.M ? 8 : 0);
    }
    public BaseViewModel initViewModel(Bundle bundle) {
        return null;
    }
    public void onStart() {
        super.onStart();
        updateDataCountChanged();
    }
}
