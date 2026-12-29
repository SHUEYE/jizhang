package com.cxincx.jz.detail;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.SimpleItemAnimator;
import com.cxincx.base.adapter.BaseObjectRecyclerViewAdapter;
import com.cxincx.jz.databinding.DetailSplitActivityBinding;
import com.cxincx.jz.databinding.DetailSplitListItemBinding;
import com.cxincx.jz.detail.selector.base.SelectDialogWrapActivity;
import com.cxincx.jz.detail.vm.DetailSplitViewModel;
import com.cxincx.jz.entity.DetailEntity;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class DetailSplitActivity extends SelectDialogWrapActivity<DetailSplitViewModel> {
    public Adapter mAdapter;
    public DetailSplitActivityBinding mBinding;

    public class Adapter extends BaseObjectRecyclerViewAdapter<com.cxincx.jz.detail.vm.k, ViewHolder> {
        public Adapter(Context context, List<com.cxincx.jz.detail.vm.k> list) {
            super(context, list, 0);
        }

        /* JADX DEBUG: Method merged with bridge method: doBindViewHolder(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;II)V */
        /* JADX DEBUG: Multi-variable search result rejected for r1v1, resolved type: ViewModel */
        /* JADX DEBUG: Multi-variable search result rejected for r2v1, resolved type: ViewModel */
        /* JADX WARN: Multi-variable type inference failed */
        public void doBindViewHolder(@NonNull ViewHolder viewHolder, int i10, int i11) {
            com.cxincx.jz.detail.vm.k item = getItem(i10);
            if (item == null) {
                return;
            }
            viewHolder.mBinding.tvTypeName.setText(item.c.name);
            l3.b.i(item.c, viewHolder.mBinding.imgIcon, ((DetailSplitViewModel) DetailSplitActivity.this.getViewModel()).getDetailEntity().bx, ((DetailSplitViewModel) DetailSplitActivity.this.getViewModel()).getDetailEntity().isNotInclude);
            viewHolder.mBinding.tvAccount.setText(item.f1602b.name);
            com.cxincx.jz.core.db.a.l(item.f1602b, viewHolder.mBinding.imgAccount);
            viewHolder.mBinding.tvAmount.setText(new BigDecimal(item.f1601a).setScale(2, RoundingMode.HALF_UP).toString());
            viewHolder.mBinding.tvRemark.setText(item.d);
        }

        /* JADX DEBUG: Method merged with bridge method: doCreateViewHolder(Landroid/view/ViewGroup;I)Landroidx/recyclerview/widget/RecyclerView$ViewHolder; */
        @NonNull
        public ViewHolder doCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
            return DetailSplitActivity.this.new ViewHolder(LayoutInflater.from(this.mContext).inflate(com.cxincx.jz.R.layout.detail_split_list_item, viewGroup, false));
        }
    }

    public class ViewHolder extends RecyclerView.ViewHolder {
        public DetailSplitActivity _outer() { return DetailSplitActivity.this; }
        DetailSplitListItemBinding mBinding;

        /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: ViewModel */
        /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: ViewModel */
        /* JADX DEBUG: Multi-variable search result rejected for r4v1, resolved type: ViewModel */
        /* JADX WARN: Multi-variable type inference failed */
        public ViewHolder(View view) {
            super(view);
            DetailSplitListItemBinding detailSplitListItemBindingBind = DetailSplitListItemBinding.bind(view);
            this.mBinding = detailSplitListItemBindingBind;
            detailSplitListItemBindingBind.tvAmount.setTextColor(DetailEntity.q(DetailSplitActivity.this.getActivity(), ((DetailSplitViewModel) DetailSplitActivity.this.getViewModel()).getDetailEntity().detailType, ((DetailSplitViewModel) DetailSplitActivity.this.getViewModel()).getDetailEntity().bx, ((DetailSplitViewModel) DetailSplitActivity.this.getViewModel()).getDetailEntity().isNotInclude));
            this.mBinding.layoutRemove.setOnClickListener(new e1(this));
            this.mBinding.layoutAccount.setOnClickListener(new g1(this));
            this.mBinding.layoutType.setOnClickListener(new i1(this));
            this.mBinding.layoutAmount.setOnClickListener(new l1(this));
            this.mBinding.tvRemark.setOnClickListener(new n1(this));
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v0, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r0v5, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r3v0, resolved type: ViewModel */
    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public void doSave() {
        if (!((DetailSplitViewModel) getViewModel()).verifyAmount()) {
            com.cxincx.jz.widget.dialog.d.f(this, getString(com.cxincx.jz.R.string.tip), getString(com.cxincx.jz.R.string.detail_split_error_amount, com.cxincx.jz.utils.b.a(((DetailSplitViewModel) getViewModel()).getSumAmount()), com.cxincx.jz.utils.b.a(((DetailSplitViewModel) getViewModel()).getOldAmount())), getString(com.cxincx.jz.R.string.action_confirm), new f0(12, this));
        } else if (((DetailSplitViewModel) getViewModel()).save()) {
            finish();
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v0, resolved type: ViewModel */
    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public void save() {
        if (((DetailSplitViewModel) getViewModel()).canFreeUse()) {
            doSave();
        } else {
            o1.a.w(this, 44, new v1(12, this), null, true);
        }
    }

    public static void start(Context context, long j3) {
        Intent intent = new Intent(context, (Class<?>) DetailSplitActivity.class);
        intent.putExtra("init", j3);
        context.startActivity(intent);
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v0, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r3v0, resolved type: ViewModel */
    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public void updateView() {
        getSupportActionBar().setSubtitle(getString(com.cxincx.jz.R.string.detail_split_info, com.cxincx.jz.utils.b.f(((DetailSplitViewModel) getViewModel()).getOldAmount(), ((DetailSplitViewModel) getViewModel()).getDetailEntity().currency), Integer.valueOf(((DetailSplitViewModel) getViewModel()).getSplitModels().size())));
    }

    /* JADX DEBUG: Method merged with bridge method: checkViewModel(Lcom/cxincx/base/activity/BaseViewModel;)Z */
    public boolean checkViewModel(DetailSplitViewModel detailSplitViewModel) {
        return detailSplitViewModel.getDetailEntity() != null;
    }
    public View getAppBarLiftTargetView(View view) {
        return this.mBinding.rvList;
    }
    public void initContentView() {
        DetailSplitActivityBinding detailSplitActivityBindingInflate = DetailSplitActivityBinding.inflate(getLayoutInflater());
        this.mBinding = detailSplitActivityBindingInflate;
        setContentView(detailSplitActivityBindingInflate.getRoot());
    }
    public void initFitsSystemView(View view) {
        u2.b.b(0, this.mBinding.bottomBar);
    }

    /* JADX DEBUG: Method merged with bridge method: initView(Lcom/cxincx/base/activity/BaseViewModel;)V */
    public void initView(DetailSplitViewModel detailSplitViewModel) {
        this.mBinding.rvList.setLayoutManager(new LinearLayoutManager(this));
        this.mBinding.rvList.setHasFixedSize(true);
        try {
            ((SimpleItemAnimator) this.mBinding.rvList.getItemAnimator()).setSupportsChangeAnimations(false);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        View viewInflate = LayoutInflater.from(this).inflate(com.cxincx.jz.R.layout.detail_splti_list_foot, (ViewGroup) this.mBinding.rvList, false);
        viewInflate.findViewById(com.cxincx.jz.R.id.btn_add).setOnClickListener(new c1(this, detailSplitViewModel));
        this.mBinding.rvList.addFooterView(viewInflate);
        Adapter adapter = new Adapter(this, detailSplitViewModel.getSplitModels());
        this.mAdapter = adapter;
        this.mBinding.rvList.setAdapter(adapter);
        this.mBinding.btnCancel.setOnClickListener(new d1(this, 0));
        this.mBinding.btnSave.setOnClickListener(new d1(this, 1));
        updateView();
    }

    /* JADX DEBUG: Method merged with bridge method: initViewModel(Landroid/os/Bundle;)Lcom/cxincx/base/activity/BaseViewModel; */
    public DetailSplitViewModel initViewModel(Bundle bundle) {
        return (DetailSplitViewModel) new ViewModelProvider(this).get(DetailSplitViewModel.class);
    }
}
