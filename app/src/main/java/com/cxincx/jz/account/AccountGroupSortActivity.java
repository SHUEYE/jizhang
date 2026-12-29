package com.cxincx.jz.account;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.cxincx.base.adapter.BaseObjectRecyclerViewAdapter;
import com.cxincx.jz.account.vm.AccountGroupSortViewModel;
import com.cxincx.jz.base.XxActivity;
import com.cxincx.jz.databinding.AccountSortGroupActivityBinding;
import com.cxincx.jz.entity.AccountGroupEntity;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class AccountGroupSortActivity extends XxActivity<AccountGroupSortViewModel> {
    public Adapter mAdapter;
    public AccountSortGroupActivityBinding mBinding;
    public boolean mChanged = false;

    public class Adapter extends BaseObjectRecyclerViewAdapter<com.cxincx.jz.account.vm.j, ViewHolder> {
        public Adapter(Context context, List<com.cxincx.jz.account.vm.j> list) {
            super(context, list, 0);
        }

        /* JADX DEBUG: Method merged with bridge method: doBindViewHolder(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;II)V */
        public void doBindViewHolder(@NonNull ViewHolder viewHolder, int i10, int i11) {
            com.cxincx.jz.account.vm.j item = getItem(i10);
            viewHolder.tvName.setText(item.c);
            viewHolder.imgIcon.setImageResource(AccountGroupEntity.a(item.d));
        }

        /* JADX DEBUG: Method merged with bridge method: doCreateViewHolder(Landroid/view/ViewGroup;I)Landroidx/recyclerview/widget/RecyclerView$ViewHolder; */
        @NonNull
        public ViewHolder doCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
            return AccountGroupSortActivity.this.new ViewHolder(LayoutInflater.from(this.mContext).inflate(com.cxincx.jz.R.layout.account_sort_group_list_item, viewGroup, false));
        }
    }

    public class ViewHolder extends RecyclerView.ViewHolder implements View.OnTouchListener {
        ImageView imgIcon;
        TextView tvName;

        public ViewHolder(View view) {
            super(view);
            this.tvName = (TextView) view.findViewById(com.cxincx.jz.R.id.tv_name);
            this.imgIcon = (ImageView) view.findViewById(com.cxincx.jz.R.id.img_icon);
            view.findViewById(com.cxincx.jz.R.id.img_sort).setOnTouchListener(this);
        }
        public boolean onTouch(View view, MotionEvent motionEvent) {
            if (motionEvent.getAction() != 0) {
                return false;
            }
            AccountGroupSortActivity.this.mBinding.rvList.startDrag(this);
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateList(List<com.cxincx.jz.account.vm.j> list) {
        Adapter adapter = new Adapter(getActivity(), list);
        this.mAdapter = adapter;
        this.mBinding.rvList.setAdapter(adapter);
    }
    public void initContentView() {
        AccountSortGroupActivityBinding accountSortGroupActivityBindingInflate = AccountSortGroupActivityBinding.inflate(getLayoutInflater());
        this.mBinding = accountSortGroupActivityBindingInflate;
        setContentView(accountSortGroupActivityBindingInflate.getRoot());
    }

    /* JADX DEBUG: Method merged with bridge method: initView(Lcom/cxincx/base/activity/BaseViewModel;)V */
    public void initView(AccountGroupSortViewModel accountGroupSortViewModel) {
        this.mBinding.rvList.addItemDecoration(o1.a.f(this, 2.0f));
        this.mBinding.rvList.setLayoutManager(new LinearLayoutManager(this));
        this.mBinding.rvList.setHasFixedSize(true);
        this.mBinding.rvList.addFooterView(LayoutInflater.from(this).inflate(com.cxincx.jz.R.layout.account_sort_tip, (ViewGroup) this.mBinding.rvList, false));
        this.mBinding.rvList.setOnItemMoveListener(new h0(this));
        this.mBinding.rvList.setOnItemStateChangedListener(new i0(this));
        accountGroupSortViewModel.getLiveData().observe(this, new Observer<List<com.cxincx.jz.account.vm.j>>() { // from class: com.cxincx.jz.account.AccountGroupSortActivity.3
            /* JADX DEBUG: Method merged with bridge method: onChanged(Ljava/lang/Object;)V */
            public void onChanged(List<com.cxincx.jz.account.vm.j> list) {
                AccountGroupSortActivity.this.updateList(list);
            }
        });
    }

    /* JADX DEBUG: Method merged with bridge method: initViewModel(Landroid/os/Bundle;)Lcom/cxincx/base/activity/BaseViewModel; */
    public AccountGroupSortViewModel initViewModel(Bundle bundle) {
        return (AccountGroupSortViewModel) new ViewModelProvider(this).get(AccountGroupSortViewModel.class);
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v3, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    public boolean onBackPressedCompat() {
        if (!this.mChanged) {
            return false;
        }
        j7.c.a("update sort");
        ((AccountGroupSortViewModel) getViewModel()).update();
        return false;
    }
}
