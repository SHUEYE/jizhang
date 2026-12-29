package com.cxincx.jz.detail.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.cxincx.base.adapter.BaseObjectRecyclerViewAdapter;
import com.cxincx.jz.base.adapter.XxObjectAdapter;
import com.cxincx.jz.base.adapter.XxViewHolder;
import com.cxincx.jz.databinding.DetailListItemBinding;
import com.cxincx.jz.entity.AccountEntity;
import com.cxincx.jz.entity.DetailEntity;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class DetailReconciliationListAdapter extends XxObjectAdapter<DetailEntity, DetailReconciliationListAdapter.ViewHolder> {
    public final AccountEntity mAccountEntity;
    public com.cxincx.base.adapter.e mCheckBoxClickListener;

    public class ViewHolder extends XxViewHolder {
        public DetailReconciliationListAdapter _outer() { return DetailReconciliationListAdapter.this; }
        public DetailListItemBinding mBinding;
        public b mHelper;

        public ViewHolder(View view) {
            super(view);
            this.mBinding = DetailListItemBinding.bind(view);
            this.mHelper = new b(((BaseObjectRecyclerViewAdapter) DetailReconciliationListAdapter.this).mContext, this.mBinding, false);
            this.mBinding.ckb.setVisibility(0);
            this.mBinding.imgIcon.setVisibility(8);
            if (DetailReconciliationListAdapter.this.mCheckBoxClickListener != null) {
                this.mBinding.ckb.setOnClickListener(new c(this));
            }
        }
    }

    public DetailReconciliationListAdapter(Context context, List<DetailEntity> list, AccountEntity accountEntity) {
        super(context, list, 0);
        this.mAccountEntity = accountEntity;
    }

    /* JADX DEBUG: Method merged with bridge method: doBindViewHolder(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;II)V */
    /* JADX DEBUG: Method merged with bridge method: doBindViewHolder(Lcom/cxincx/jz/base/adapter/XxViewHolder;II)V */
    public void doBindViewHolder(@NonNull ViewHolder viewHolder, int i10, int i11) {
        super.doBindViewHolder(viewHolder, i10, i11);
        DetailEntity item = getItem(i10);
        viewHolder.mHelper.c(item, false, false, true);
        viewHolder.mHelper.d(item, true, false);
        viewHolder.mBinding.ckb.setChecked(item.v());
        AccountEntity accountEntity = this.mAccountEntity;
        if (accountEntity != null) {
            String strP = DetailEntity.p(com.cxincx.jz.setting.currency.c.h(accountEntity.currency, item), item.detailType);
            int i12 = item.detailType;
            if (i12 == 3 || i12 == 2) {
                strP = item.account.getTarget().id == this.mAccountEntity.id ? androidx.appcompat.app.f.C("-", strP) : androidx.appcompat.app.f.C("+", strP);
            }
            if (item.x()) {
                double d = item.refundAmount;
                if (d > 0.0d) {
                    TextView textView = viewHolder.mBinding.tvRefund;
                    Context context = this.mContext;
                    int i13 = com.cxincx.jz.R.string.detail_refund_amount_for_list;
                    int i14 = this.mAccountEntity.currency;
                    textView.setText(context.getString(i13, com.cxincx.jz.utils.b.c(this.mAccountEntity.currency, com.cxincx.jz.utils.b.g(item.currency == i14 ? item.m() : com.cxincx.jz.setting.currency.c.c(d, i14)))));
                }
            }
            viewHolder.mBinding.tvAmount.setText(strP);
            viewHolder.mBinding.tvAmount.setTextColor(DetailEntity.q(this.mContext, item.detailType, item.bx, item.isNotInclude));
        }
    }

    /* JADX DEBUG: Method merged with bridge method: doCreateViewHolder(Landroid/view/ViewGroup;I)Landroidx/recyclerview/widget/RecyclerView$ViewHolder; */
    @NonNull
    public ViewHolder doCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
        return new ViewHolder(LayoutInflater.from(this.mContext).inflate(com.cxincx.jz.R.layout.detail_list_item, viewGroup, false));
    }

    public void setOnCheckBoxClickListener(com.cxincx.base.adapter.e eVar) {
        this.mCheckBoxClickListener = eVar;
    }
}
