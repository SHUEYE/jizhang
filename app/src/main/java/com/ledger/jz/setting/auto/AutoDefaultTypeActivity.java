package com.ledger.jz.setting.auto;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.ledger.base.activity.BaseViewModel;
import com.ledger.base.adapter.BaseObjectRecyclerViewAdapter;
import com.ledger.jz.databinding.AutoDefaultTypeActivityBinding;
import com.ledger.jz.databinding.AutoDefaultTypeItemBinding;
import com.ledger.jz.detail.selector.TypeSelectDialog;
import com.ledger.jz.detail.selector.base.SelectDialogWrapActivity;
import com.ledger.jz.entity.AccountBookEntity;
import com.ledger.jz.entity.ItemTypeEntity;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class AutoDefaultTypeActivity extends SelectDialogWrapActivity<BaseViewModel> {
    public Adapter mAdapter;
    public AutoDefaultTypeActivityBinding mBinding;

    public class Adapter extends BaseObjectRecyclerViewAdapter<AccountBookEntity, ViewHolder> {
        public Adapter(Context context, List<AccountBookEntity> list, int i10) {
            super(context, list, i10);
        }

        /* JADX DEBUG: Method merged with bridge method: doBindViewHolder(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;II)V */
        /* JADX WARN: Code duplicated, block: B:9:0x0058  */
        public void doBindViewHolder(@NonNull ViewHolder viewHolder, int i10, int i11) {
            AccountBookEntity item = getItem(i10);
            viewHolder.mBinding.tvName.setText(item.name);
            com.ledger.jz.utils.b.m(this.mContext, item.icon, viewHolder.mBinding.imgCover);
            ItemTypeEntity target = item.defSpeeding.getTarget();
            if (target != null) {
                if (target.bookId != item.id || target.isDelete) {
                    viewHolder.mBinding.tvNameSpeeding.setText(com.ledger.jz.R.string.auto_default_type_speeding_none);
                    viewHolder.mBinding.tvNameSpeeding.setTextColor(com.ledger.jz.core.util.c.j(this.mContext));
                    viewHolder.mBinding.imgIconSpeeding.setVisibility(8);
                } else {
                    viewHolder.mBinding.tvNameSpeeding.setText(target.name);
                    viewHolder.mBinding.tvNameSpeeding.setTextColor(com.ledger.jz.core.util.c.i(this.mContext));
                    viewHolder.mBinding.imgIconSpeeding.setVisibility(0);
                    l3.b.i(target, viewHolder.mBinding.imgIconSpeeding, 0, false);
                }
            } else {
                viewHolder.mBinding.tvNameSpeeding.setText(com.ledger.jz.R.string.auto_default_type_speeding_none);
                viewHolder.mBinding.tvNameSpeeding.setTextColor(com.ledger.jz.core.util.c.j(this.mContext));
                viewHolder.mBinding.imgIconSpeeding.setVisibility(8);
            }
            ItemTypeEntity target2 = item.defIncome.getTarget();
            if (target2 != null) {
                if (target2.bookId == item.id && !target2.isDelete) {
                    viewHolder.mBinding.tvNameIncome.setText(target2.name);
                    viewHolder.mBinding.tvNameIncome.setTextColor(com.ledger.jz.core.util.c.i(this.mContext));
                    viewHolder.mBinding.imgIconIncome.setVisibility(0);
                    l3.b.i(target2, viewHolder.mBinding.imgIconIncome, 0, false);
                    return;
                }
            }
            viewHolder.mBinding.tvNameIncome.setText(com.ledger.jz.R.string.auto_default_type_income_none);
            viewHolder.mBinding.tvNameIncome.setTextColor(com.ledger.jz.core.util.c.j(this.mContext));
            viewHolder.mBinding.imgIconIncome.setVisibility(8);
        }

        /* JADX DEBUG: Method merged with bridge method: doCreateViewHolder(Landroid/view/ViewGroup;I)Landroidx/recyclerview/widget/RecyclerView$ViewHolder; */
        @NonNull
        public ViewHolder doCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
            return AutoDefaultTypeActivity.this.new ViewHolder(LayoutInflater.from(this.mContext).inflate(com.ledger.jz.R.layout.auto_default_type_item, viewGroup, false));
        }
    }

    public class ViewHolder extends RecyclerView.ViewHolder {
        public AutoDefaultTypeActivity _outer() { return AutoDefaultTypeActivity.this; }
        AutoDefaultTypeItemBinding mBinding;

        public ViewHolder(View view) {
            super(view);
            AutoDefaultTypeItemBinding autoDefaultTypeItemBindingBind = AutoDefaultTypeItemBinding.bind(view);
            this.mBinding = autoDefaultTypeItemBindingBind;
            autoDefaultTypeItemBindingBind.layoutSpeeding.setOnClickListener(new j(this));
            this.mBinding.layoutIncome.setOnClickListener(new l(this));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void save(AccountBookEntity accountBookEntity) {
        com.ledger.jz.core.db.h.n(AccountBookEntity.class).j(accountBookEntity);
        if (com.ledger.jz.core.state.d.s().a().id == accountBookEntity.id) {
            com.ledger.jz.core.state.d.s().defaultBook.setTarget(accountBookEntity);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showIncome(int i10, AccountBookEntity accountBookEntity) {
        this.mSelectDialog = TypeSelectDialog.showDialog(this, 1, accountBookEntity.id, new h(i10, accountBookEntity, this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showSpeeding(int i10, AccountBookEntity accountBookEntity) {
        this.mSelectDialog = TypeSelectDialog.showDialog(this, 0, accountBookEntity.id, new g(i10, accountBookEntity, this));
    }
    public View getAppBarLiftTargetView(View view) {
        return this.mBinding.rvList;
    }
    public void initContentView() {
        AutoDefaultTypeActivityBinding autoDefaultTypeActivityBindingInflate = AutoDefaultTypeActivityBinding.inflate(getLayoutInflater());
        this.mBinding = autoDefaultTypeActivityBindingInflate;
        setContentView(autoDefaultTypeActivityBindingInflate.getRoot());
    }
    public void initFitsSystemView(View view) {
        u2.b.b(0, this.mBinding.rvList);
    }
    public void initView(BaseViewModel baseViewModel) {
        this.mBinding.tipView.autoVisibility("auto_default_type_tip");
        this.mBinding.rvList.setLayoutManager(new LinearLayoutManager(this));
        this.mBinding.rvList.setHasFixedSize(true);
        Adapter adapter = new Adapter(this, com.ledger.jz.core.db.q.e(), 0);
        this.mAdapter = adapter;
        this.mBinding.rvList.setAdapter(adapter);
    }
    public BaseViewModel initViewModel(Bundle bundle) {
        return null;
    }
}
