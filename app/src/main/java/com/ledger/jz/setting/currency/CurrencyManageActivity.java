package com.ledger.jz.setting.currency;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.ledger.base.adapter.FootRecyclerViewAdapter;
import com.ledger.jz.databinding.CurrencyListItemBinding;
import com.ledger.jz.databinding.CurrencyManageActivityBinding;
import com.ledger.jz.detail.selector.g;
import com.ledger.jz.entity.CurrencyEntity;
import com.ledger.jz.setting.base.BaseManageActivity;
import com.ledger.jz.setting.base.BaseManageChildAdapter;
import com.ledger.jz.setting.base.i;
import com.ledger.jz.setting.currency.vm.CurrencyManageViewModel;
import java.text.DecimalFormat;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class CurrencyManageActivity extends BaseManageActivity<CurrencyManageViewModel, i, CurrencyEntity> {
    public static final int REQUEST_EDIT = 0;
    public CurrencyManageActivityBinding mBinding;

    public class ItemAdapter extends BaseManageChildAdapter<CurrencyEntity, ViewHolder> {
        public ItemAdapter(Context context, List<CurrencyEntity> list) {
            super(context, list, 0);
        }

        /* JADX DEBUG: Method merged with bridge method: doBindViewHolder(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;II)V */
        /* JADX DEBUG: Multi-variable search result rejected for r9v1, resolved type: Type */
        /* JADX WARN: Multi-variable type inference failed */
        public void doBindViewHolder(@NonNull ViewHolder viewHolder, int i10, int i11) {
            int i12 = 0;
            if (i11 == 0) {
                CurrencyEntity currencyEntity = (CurrencyEntity) getItem(i10);
                viewHolder.mBinding.tvName.setText(currencyEntity.name);
                viewHolder.mBinding.tvSubName.setText(getString(com.ledger.jz.R.string.currency_sub_name, currencyEntity.code, new DecimalFormat("#############.####").format(currencyEntity.f())));
                viewHolder.mBinding.ckb.setChecked(currencyEntity.use);
                ImageView imageView = viewHolder.mBinding.tvCustom;
                if (!currencyEntity.custom && currencyEntity.auto) {
                    i12 = 8;
                }
                imageView.setVisibility(i12);
            }
        }

        /* JADX DEBUG: Method merged with bridge method: doCreateViewHolder(Landroid/view/ViewGroup;I)Landroidx/recyclerview/widget/RecyclerView$ViewHolder; */
        @NonNull
        public ViewHolder doCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
            return i10 == 1 ? CurrencyManageActivity.this.new ViewHolder(LayoutInflater.from(this.mContext).inflate(com.ledger.jz.R.layout.detail_type_manage_list_add_item, viewGroup, false), i10) : CurrencyManageActivity.this.new ViewHolder(LayoutInflater.from(this.mContext).inflate(com.ledger.jz.R.layout.currency_list_item, viewGroup, false), i10);
        }
    }

    public class ViewHolder extends FootRecyclerViewAdapter.FootViewHolder {
        public CurrencyManageActivity _outer() { return CurrencyManageActivity.this; }
        CurrencyListItemBinding mBinding;

        public ViewHolder(View view, int i10) {
            super(view, i10);
            if (i10 != 0) {
                ((TextView) view.findViewById(com.ledger.jz.R.id.tv_name)).setText(com.ledger.jz.R.string.currency_create_label);
                return;
            }
            CurrencyListItemBinding currencyListItemBindingBind = CurrencyListItemBinding.bind(view);
            this.mBinding = currencyListItemBindingBind;
            currencyListItemBindingBind.ckb.setOnCheckedChangeListener(new e(this));
        }
    }
    public RecyclerView getChildView() {
        return this.mBinding.rvList;
    }
    public RecyclerView getGroupView() {
        return null;
    }
    public void initContentView() {
        CurrencyManageActivityBinding currencyManageActivityBindingInflate = CurrencyManageActivityBinding.inflate(getLayoutInflater());
        this.mBinding = currencyManageActivityBindingInflate;
        setContentView(currencyManageActivityBindingInflate.getRoot());
    }

    /* JADX DEBUG: Method merged with bridge method: initView(Lcom/ledger/base/activity/BaseViewModel;)V */
    public void initView(CurrencyManageViewModel currencyManageViewModel) {
        this.mBinding.rvList.setLayoutManager(new LinearLayoutManager(this));
        this.mBinding.rvList.setHasFixedSize(true);
        this.mBinding.rvList.setLongPressDragEnabled(true, new g(2, this));
        currencyManageViewModel.getChildLiveData().observe(this, new Observer<List<CurrencyEntity>>() { // from class: com.ledger.jz.setting.currency.CurrencyManageActivity.3
            /* JADX DEBUG: Method merged with bridge method: onChanged(Ljava/lang/Object;)V */
            public void onChanged(List<CurrencyEntity> list) {
                CurrencyManageActivity.this.updateChildView(list);
            }
        });
    }

    /* JADX DEBUG: Method merged with bridge method: initViewModel(Landroid/os/Bundle;)Lcom/ledger/base/activity/BaseViewModel; */
    public CurrencyManageViewModel initViewModel(Bundle bundle) {
        return (CurrencyManageViewModel) new ViewModelProvider(this).get(CurrencyManageViewModel.class);
    }
    public void onActivityResult(int i10, int i11, @Nullable Intent intent) {
        super.onActivityResult(i10, i11, intent);
        if (i10 == 0 && i11 == -1) {
            loadData();
        }
    }
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        d dVar = new d(this);
        j7.c.a("request currency rate");
        com.ledger.jz.core.util.g.a(new com.ledger.jz.chart.g(22, dVar));
    }

    /* JADX DEBUG: Method merged with bridge method: showChildItemDetailActivity(Lcom/ledger/jz/setting/base/h;)V */
    public void showChildItemDetailActivity(CurrencyEntity currencyEntity) {
    }

    /* JADX DEBUG: Method merged with bridge method: showChildItemEditActivity(Lcom/ledger/jz/setting/base/h;)V */
    public void showChildItemEditActivity(CurrencyEntity currencyEntity) {
    }

    /* JADX DEBUG: Method merged with bridge method: showDeleteChildDialog(Lcom/ledger/jz/setting/base/h;)V */
    public void showDeleteChildDialog(CurrencyEntity currencyEntity) {
    }
    public void showDeleteGroupDialog(i iVar) {
    }
    public void showGroupItemDetailActivity(i iVar) {
    }
    public void showGroupItemEditActivity(i iVar) {
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    public void updateChildView(List<CurrencyEntity> list) {
        BaseManageChildAdapter<CurrencyEntity, ?> baseManageChildAdapter = this.mAdapter;
        if (baseManageChildAdapter != null) {
            baseManageChildAdapter.updateData(list);
            return;
        }
        ItemAdapter itemAdapter = new ItemAdapter(this, list);
        this.mAdapter = itemAdapter;
        itemAdapter.setOnItemClickListener(new d(this));
        this.mBinding.rvList.setAdapter(this.mAdapter);
    }
    public void updateGroupView(List<i> list) {
    }
}
