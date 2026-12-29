package com.ledger.jz.detail;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.Toolbar;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.SimpleItemAnimator;
import com.ledger.base.activity.BaseBottomSheetDialogFragment;
import com.ledger.jz.base.XXBaseActivity;
import com.ledger.jz.base.adapter.XxObjectAdapter;
import com.ledger.jz.base.adapter.XxViewHolder;
import com.ledger.jz.databinding.DetailTemplateActivityBinding;
import com.ledger.jz.databinding.TemplateListItemBinding;
import com.ledger.jz.detail.vm.DetailTemplateViewModel;
import com.ledger.jz.entity.TemplateEntity;
import java.util.List;
import org.greenrobot.eventbus.ThreadMode;

/* JADX INFO: loaded from: classes3.dex */
public class DetailTemplateFragment extends BaseBottomSheetDialogFragment<DetailTemplateViewModel> {
    public Adapter mAdapter;
    public DetailTemplateActivityBinding mBinding;
    public z1 mCallback;

    /* JADX INFO: renamed from: com.ledger.jz.detail.DetailTemplateFragment$1, reason: invalid class name */
    public class AnonymousClass1 implements Toolbar.OnMenuItemClickListener {
        public DetailTemplateFragment _outer() { return DetailTemplateFragment.this; }
        public AnonymousClass1() {
        }
        public boolean onMenuItemClick(MenuItem menuItem) {
            if (menuItem.getItemId() != com.ledger.jz.R.id.action_add) {
                return false;
            }
            if (o1.a.f7875i || DetailTemplateViewModel.getAllCount() >= s5.a.q(2, -2)) {
                o1.a.w((XXBaseActivity) DetailTemplateFragment.this.getActivity(), 24, new v1(0, this), null, false);
                return true;
            }
            DetailTemplateCreateActivity.start(DetailTemplateFragment.this.getActivity(), DetailTemplateFragment.this.getViewModel().getBookId(), -1L);
            return true;
        }
    }

    public class Adapter extends XxObjectAdapter<TemplateEntity, ViewHolder> {
        public Adapter(Context context, List<TemplateEntity> list, int i10) {
            super(context, list, i10);
        }

        /* JADX DEBUG: Method merged with bridge method: doBindViewHolder(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;II)V */
        /* JADX DEBUG: Method merged with bridge method: doBindViewHolder(Lcom/ledger/jz/base/adapter/XxViewHolder;II)V */
        public void doBindViewHolder(@NonNull ViewHolder viewHolder, int i10, int i11) {
            super.doBindViewHolder(viewHolder, i10, i11);
            TemplateEntity item = getItem(i10);
            l3.b.i(item.itemType.getTarget(), viewHolder.mBinding.imgIcon, item.bx, item.isNotInclude);
            viewHolder.mBinding.tvName.setText(item.name);
            viewHolder.mBinding.tvMask.setVisibility(item.isAuto ? 0 : 8);
            if (item.needVip) {
                viewHolder.mBinding.tvSubName.setTextColor(com.ledger.jz.core.util.c.b(this.mContext));
                viewHolder.mBinding.tvSubName.setText(com.ledger.jz.R.string.template_delete_no_vip_tip);
            } else {
                viewHolder.mBinding.tvSubName.setTextColor(com.ledger.jz.core.util.c.j(this.mContext));
                viewHolder.mBinding.tvSubName.setText(item.info);
            }
        }

        /* JADX DEBUG: Method merged with bridge method: doCreateViewHolder(Landroid/view/ViewGroup;I)Landroidx/recyclerview/widget/RecyclerView$ViewHolder; */
        @NonNull
        public ViewHolder doCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
            return DetailTemplateFragment.this.new ViewHolder(LayoutInflater.from(this.mContext).inflate(com.ledger.jz.R.layout.template_list_item, viewGroup, false));
        }
    }

    public class ViewHolder extends XxViewHolder {
        public DetailTemplateFragment _outer() { return DetailTemplateFragment.this; }
        TemplateListItemBinding mBinding;

        public ViewHolder(View view) {
            super(view);
            TemplateListItemBinding templateListItemBindingBind = TemplateListItemBinding.bind(view);
            this.mBinding = templateListItemBindingBind;
            templateListItemBindingBind.imgEdit.setOnClickListener(new a2(this));
            view.setOnLongClickListener(new b2(this));
        }
    }
    public boolean heightMatchParent() {
        return true;
    }
    public View inflateLayoutView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup) {
        DetailTemplateActivityBinding detailTemplateActivityBindingInflate = DetailTemplateActivityBinding.inflate(getLayoutInflater());
        this.mBinding = detailTemplateActivityBindingInflate;
        return detailTemplateActivityBindingInflate.getRoot();
    }

    /* JADX DEBUG: Method merged with bridge method: initView(Landroid/view/View;Lcom/ledger/base/activity/BaseViewModel;)V */
    public void initView(View view, DetailTemplateViewModel detailTemplateViewModel) {
        this.mBinding.toolbar.setOnMenuItemClickListener(new AnonymousClass1());
        this.mBinding.toolbar.setNavigationOnClickListener(new g(4, this));
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(getActivity());
        ((SimpleItemAnimator) this.mBinding.rvList.getItemAnimator()).setSupportsChangeAnimations(false);
        DetailTemplateActivityBinding detailTemplateActivityBinding = this.mBinding;
        detailTemplateActivityBinding.rvList.setEmptyView(detailTemplateActivityBinding.emptyView);
        this.mBinding.rvList.setHasFixedSize(true);
        this.mBinding.rvList.addItemDecoration(o1.a.f(getActivity(), 2.0f));
        this.mBinding.rvList.setLayoutManager(linearLayoutManager);
        this.mBinding.rvList.setOnItemClickListener(new w1(this));
        this.mBinding.rvList.setOnItemMoveListener(new x1(this));
        this.mBinding.rvList.setOnItemStateChangedListener(new y1(this));
        detailTemplateViewModel.getLiveData().observe(this, new Observer<List<TemplateEntity>>() { // from class: com.ledger.jz.detail.DetailTemplateFragment.6
            /* JADX DEBUG: Method merged with bridge method: onChanged(Ljava/lang/Object;)V */
            public void onChanged(List<TemplateEntity> list) {
                if (DetailTemplateFragment.this.mAdapter != null) {
                    DetailTemplateFragment.this.mAdapter.updateData(list);
                    return;
                }
                DetailTemplateFragment detailTemplateFragment = DetailTemplateFragment.this;
                detailTemplateFragment.mAdapter = detailTemplateFragment.new Adapter(detailTemplateFragment.getActivity(), list, 0);
                DetailTemplateFragment.this.mBinding.rvList.setAdapter(DetailTemplateFragment.this.mAdapter);
            }
        });
    }

    /* JADX DEBUG: Method merged with bridge method: initViewModel()Lcom/ledger/base/activity/BaseViewModel; */
    public DetailTemplateViewModel initViewModel() {
        return (DetailTemplateViewModel) new ViewModelProvider(this).get(DetailTemplateViewModel.class);
    }
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        da.e.b().i(this);
    }
    public void onDestroy() {
        super.onDestroy();
        da.e.b().k(this);
    }

    @da.k(threadMode = ThreadMode.MAIN)
    public void onEventDetailTemplateUpdateEvent(k3.d dVar) {
        getViewModel().loadData();
    }

    @da.k(threadMode = ThreadMode.MAIN)
    public void onEventVipStateChangedEvent(o5.b bVar) {
        getViewModel().loadData();
    }

    public void setCallback(z1 z1Var) {
        this.mCallback = z1Var;
    }
}
