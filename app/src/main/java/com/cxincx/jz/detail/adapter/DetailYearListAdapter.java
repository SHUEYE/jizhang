package com.cxincx.jz.detail.adapter;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.lifecycle.MutableLiveData;
import com.cxincx.base.adapter.BaseExpandableAdapter;
import com.cxincx.jz.base.adapter.XxExpandableAdapter;
import com.cxincx.jz.databinding.DetailListGroupYearBinding;
import com.cxincx.jz.databinding.DetailListItemBinding;
import com.cxincx.jz.entity.AccountEntity;
import com.cxincx.jz.entity.DetailEntity;
import com.yanzhenjie.recyclerview.ExpandableAdapter;
import java.util.HashSet;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class DetailYearListAdapter extends XxExpandableAdapter<com.cxincx.jz.detail.vm.f, DetailEntity> {
    public boolean isAccountDetail;
    public boolean isBx;
    public AccountEntity mAccountEntity;
    public boolean mSelectMode;
    public final MutableLiveData<HashSet<DetailEntity>> mSelectSet;

    public class ChildHolder extends XxExpandableAdapter.ChildViewHolder {
        AccountEntity accountEntity;
        boolean isAccountDetail;
        boolean isBx;
        DetailListItemBinding mBinding;
        b mHelper;

        /* JADX DEBUG: Multi-variable search result rejected for r3v3, resolved type: T */
        /* JADX WARN: Multi-variable type inference failed */
        public ChildHolder(View view, ExpandableAdapter<?> expandableAdapter, boolean z4, AccountEntity accountEntity, boolean z7) {
            super(view, expandableAdapter);
            this.mBinding = DetailListItemBinding.bind(view);
            this.mHelper = new b(((BaseExpandableAdapter) DetailYearListAdapter.this).mContext, this.mBinding, false);
            if (DetailYearListAdapter.this.mSelectSet != null) {
                this.mHelper.f1299e = (HashSet) DetailYearListAdapter.this.mSelectSet.getValue();
            }
            this.isBx = z7;
            this.isAccountDetail = z4;
            this.accountEntity = accountEntity;
            if (z4) {
                this.mHelper.b(true);
            }
        }

        public void setData(DetailEntity detailEntity) {
            AccountEntity accountEntity;
            this.mHelper.c = DetailYearListAdapter.this.mSelectMode;
            this.mHelper.c(detailEntity, !this.isAccountDetail, false, false);
            this.mHelper.d(detailEntity, true, !this.isAccountDetail);if(com.cxincx.jz.ui.UiThemes.imported(itemView.getContext())!=null)com.cxincx.jz.ui.UiThemes.polish(itemView);
            if (!this.isAccountDetail || (accountEntity = this.accountEntity) == null) {
                return;
            }
            String strP = DetailEntity.p(com.cxincx.jz.setting.currency.c.h(accountEntity.currency, detailEntity), detailEntity.detailType);
            int i10 = detailEntity.detailType;
            if (i10 == 3 || i10 == 2) {
                strP = detailEntity.account.getTarget().id == this.accountEntity.id ? androidx.appcompat.app.f.C("-", strP) : androidx.appcompat.app.f.C("+", strP);
            }
            if (detailEntity.x() && detailEntity.refundAmount > 0.0d) {
                TextView textView = this.mBinding.tvRefund;
                Context context = ((BaseExpandableAdapter) DetailYearListAdapter.this).mContext;
                int i11 = com.cxincx.jz.R.string.detail_refund_amount_for_list;
                int i12 = this.accountEntity.currency;
                textView.setText(context.getString(i11, com.cxincx.jz.utils.b.c(this.accountEntity.currency, com.cxincx.jz.utils.b.g(detailEntity.currency == i12 ? detailEntity.m() : com.cxincx.jz.setting.currency.c.c(detailEntity.refundAmount, i12)))));
            }
            this.mBinding.tvAmount.setText(strP);
            this.mBinding.tvAmount.setTextColor(DetailEntity.q(((BaseExpandableAdapter) DetailYearListAdapter.this).mContext, detailEntity.detailType, detailEntity.bx, detailEntity.isNotInclude));
        }
    }

    public static class ParentHolder extends ExpandableAdapter.ExpandableViewHolder {
        AccountEntity accountEntity;
        boolean isAccountDetail;
        boolean isBx;
        DetailListGroupYearBinding mBinding;

        public ParentHolder(@NonNull View view, ExpandableAdapter<?> expandableAdapter, boolean z4, AccountEntity accountEntity, boolean z7) {
            super(view, expandableAdapter);
            this.isBx = z7;
            this.isAccountDetail = z4;
            this.accountEntity = accountEntity;
            DetailListGroupYearBinding detailListGroupYearBindingBind = DetailListGroupYearBinding.bind(view);
            this.mBinding = detailListGroupYearBindingBind;
            if ((accountEntity == null || accountEntity.type != 2) && !z7) {
                return;
            }
            detailListGroupYearBindingBind.layoutSpeeding.setVisibility(8);
            this.mBinding.layoutIncome.setVisibility(8);
            if (z7) {
                this.mBinding.tvBalanceTitle.setVisibility(8);
            }
        }

        public void setData(com.cxincx.jz.detail.vm.f fVar) {
            Context context = this.mBinding.getRoot().getContext();
            if (fVar.f1094b) {
                this.mBinding.tvMonthBalance.setTextColor(com.cxincx.jz.core.util.c.j(context));
            } else {
                this.mBinding.tvMonthBalance.setTextColor(com.cxincx.jz.core.util.c.i(context));
            }
            if (fVar.g == null || fVar.f1593h == null) {
                this.mBinding.tvMonth.setText(fVar.c);
                this.mBinding.tvYear.setVisibility(8);
            } else {
                this.mBinding.tvYear.setVisibility(0);
                this.mBinding.tvYear.setText(fVar.g);
                this.mBinding.tvMonth.setText(fVar.f1593h);
            }
            this.mBinding.imgArrow.setImageResource(fVar.f1094b ? com.cxincx.jz.R.drawable.ic_group_arrow_bottom : com.cxincx.jz.R.drawable.ic_group_arrow_right);
            this.mBinding.tvMonthBalance.setText(com.cxincx.jz.utils.b.g(fVar.f1592f));
            if (this.isBx) {
                return;
            }
            if (!this.isAccountDetail) {
                this.mBinding.tvBalanceTitle.setVisibility(0);
                this.mBinding.tvBalanceTitle.setText(com.cxincx.jz.R.string.balance);
                this.mBinding.tvSpeedingTitle.setText(com.cxincx.jz.R.string.speeding_sample);
                this.mBinding.tvSpeeding.setText(com.cxincx.jz.utils.b.g(fVar.f1591e));
                this.mBinding.tvSpeeding.setTextColor(DetailEntity.q(context, 0, 0, false));
                this.mBinding.tvIncomeTitle.setText(com.cxincx.jz.R.string.income_sample);
                this.mBinding.tvIncome.setText(com.cxincx.jz.utils.b.g(fVar.d));
                this.mBinding.tvIncome.setTextColor(DetailEntity.q(context, 1, 0, false));
                return;
            }
            AccountEntity accountEntity = this.accountEntity;
            if (accountEntity != null) {
                if (accountEntity.type == 2) {
                    this.mBinding.tvBalanceTitle.setVisibility(0);
                    this.mBinding.tvBalanceTitle.setText(com.cxincx.jz.R.string.balance3);
                    return;
                }
                this.mBinding.tvBalanceTitle.setVisibility(8);
                this.mBinding.tvSpeedingTitle.setText(com.cxincx.jz.R.string.account_detail_out);
                this.mBinding.tvSpeeding.setText(com.cxincx.jz.utils.b.g(fVar.f1591e));
                this.mBinding.tvIncomeTitle.setText(com.cxincx.jz.R.string.account_detail_in);
                this.mBinding.tvIncome.setText(com.cxincx.jz.utils.b.g(fVar.d));
            }
        }
    }

    public DetailYearListAdapter(Context context, List<com.cxincx.jz.detail.vm.f> list) {
        super(context, list);
        this.isAccountDetail = false;
        this.isBx = false;
        this.mSelectMode = false;
        this.mSelectSet = null;
    }

    public DetailYearListAdapter(Context context, List<com.cxincx.jz.detail.vm.f> list, MutableLiveData<HashSet<DetailEntity>> mutableLiveData) {
        super(context, list);
        this.isAccountDetail = false;
        this.isBx = false;
        this.mSelectMode = false;
        this.mSelectSet = mutableLiveData;
    }
    public void bindChildHolder(@NonNull ExpandableAdapter.ExpandableViewHolder viewHolder, int i10, int i11) {
        super.bindChildHolder(viewHolder, i10, i11);
        ((ChildHolder) viewHolder).setData((DetailEntity) ((com.cxincx.jz.detail.vm.f) this.mGroupList.get(i10)).f1093a.get(i11));
    }
    public void bindParentHolder(@NonNull ExpandableAdapter.ExpandableViewHolder viewHolder, int i10) {
        super.bindParentHolder(viewHolder, i10);
        ((ParentHolder) viewHolder).setData((com.cxincx.jz.detail.vm.f) this.mGroupList.get(i10));
    }
    public ExpandableAdapter.ExpandableViewHolder createChildHolder(@NonNull ViewGroup viewGroup, int i10) {
        return new ChildHolder(this.mInflater.inflate(com.cxincx.jz.R.layout.detail_list_item, viewGroup, false), this, this.isAccountDetail, this.mAccountEntity, this.isBx);
    }
    public ExpandableAdapter.ExpandableViewHolder createParentHolder(@NonNull ViewGroup viewGroup, int i10) {
        return new ParentHolder(this.mInflater.inflate(com.cxincx.jz.R.layout.detail_list_group_year, viewGroup, false), this, this.isAccountDetail, this.mAccountEntity, this.isBx);
    }

    public AccountEntity getAccountEntity() {
        return this.mAccountEntity;
    }

    public void setAccountDetail(boolean z4, AccountEntity accountEntity) {
        this.isAccountDetail = z4;
        this.mAccountEntity = accountEntity;
    }

    public void setBx(boolean z4) {
        this.isBx = z4;
    }

    public void setSelectMode(boolean z4) {
        this.mSelectMode = z4;
    }
}
