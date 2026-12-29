package com.cxincx.jz.account;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.cxincx.jz.account.vm.AccountTypeSelectViewModel;
import com.cxincx.jz.base.XxLoadingActivity;
import com.cxincx.jz.base.adapter.XxObjectAdapter;
import com.cxincx.jz.base.adapter.XxViewHolder;
import com.cxincx.jz.databinding.AccountTypeListItemBinding;
import com.cxincx.jz.databinding.AccountTypeSelectActivityBinding;
import com.cxincx.jz.entity.AccountGroupEntity;
import java.util.List;
import org.greenrobot.eventbus.ThreadMode;

/* JADX INFO: loaded from: classes3.dex */
public class AccountTypeSelectActivity extends XxLoadingActivity<AccountTypeSelectViewModel> {
    public AccountTypeSelectActivityBinding mBinding;
    public Adapter mItemAdapter;

    public static class Adapter extends XxObjectAdapter<t0, ViewHolder> {
        public Adapter(Context context, List<t0> list) {
            super(context, list, 0);
        }

        /* JADX DEBUG: Method merged with bridge method: doBindViewHolder(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;II)V */
        /* JADX DEBUG: Method merged with bridge method: doBindViewHolder(Lcom/cxincx/jz/base/adapter/XxViewHolder;II)V */
        public void doBindViewHolder(@NonNull ViewHolder viewHolder, int i10, int i11) {
            super.doBindViewHolder(viewHolder, i10, i11);
            t0 item = getItem(i10);
            if (item == null) {
                return;
            }
            viewHolder.mBinding.tvName.setText(item.f1195b);
            viewHolder.mBinding.imgIcon.setImageResource(item.d);
            String str = item.c;
            if (TextUtils.isEmpty(str)) {
                viewHolder.mBinding.tvSubName.setVisibility(8);
            } else {
                viewHolder.mBinding.tvSubName.setText(str);
                viewHolder.mBinding.tvSubName.setVisibility(0);
            }
        }

        /* JADX DEBUG: Method merged with bridge method: doCreateViewHolder(Landroid/view/ViewGroup;I)Landroidx/recyclerview/widget/RecyclerView$ViewHolder; */
        @NonNull
        public ViewHolder doCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
            return new ViewHolder(LayoutInflater.from(this.mContext).inflate(com.cxincx.jz.R.layout.account_type_list_item, viewGroup, false));
        }
    }

    public static class ViewHolder extends XxViewHolder {
        AccountTypeListItemBinding mBinding;

        public ViewHolder(@NonNull View view) {
            super(view);
            this.mBinding = AccountTypeListItemBinding.bind(view);
        }
    }

    public static Intent createForAccountEdit(Context context) {
        Intent intent = new Intent(context, (Class<?>) AccountTypeSelectActivity.class);
        intent.putExtra("init", true);
        return intent;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showDeleteDialog(AccountGroupEntity accountGroupEntity, int i10) {
        com.cxincx.jz.widget.dialog.d.e(this, getString(com.cxincx.jz.R.string.account_type_delete_msg, accountGroupEntity.name), new s0(this, accountGroupEntity, i10));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showItemActionDialog(AccountGroupEntity accountGroupEntity, int i10) {
        com.cxincx.jz.widget.dialog.d.n(this, accountGroupEntity.name, com.cxincx.jz.R.array.account_type_edit, new r0(this, accountGroupEntity, i10));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateList(List<t0> list) {
        Adapter adapter = this.mItemAdapter;
        if (adapter != null) {
            adapter.updateData(list);
            return;
        }
        Adapter adapter2 = new Adapter(getActivity(), list);
        this.mItemAdapter = adapter2;
        adapter2.setOnItemClickListener(new q0(this));
        this.mItemAdapter.setOnItemLongClickListener(new q0(this));
        this.mBinding.rvList.setAdapter(this.mItemAdapter);
    }
    public void initContentView() {
        AccountTypeSelectActivityBinding accountTypeSelectActivityBindingInflate = AccountTypeSelectActivityBinding.inflate(getLayoutInflater());
        this.mBinding = accountTypeSelectActivityBindingInflate;
        setContentView(accountTypeSelectActivityBindingInflate.getRoot());
    }

    /* JADX DEBUG: Method merged with bridge method: initView(Lcom/cxincx/base/activity/BaseViewModel;)V */
    public void initView(AccountTypeSelectViewModel accountTypeSelectViewModel) {
        if (accountTypeSelectViewModel.isAccountEditMode()) {
            setTitle(com.cxincx.jz.R.string.account_type_select_for_edit);
        }
        this.mBinding.rvList.setLayoutManager(new LinearLayoutManager(this));
        this.mBinding.rvList.setHasFixedSize(true);
        this.mBinding.rvList.addItemDecoration(o1.a.f(this, 2.0f));
        accountTypeSelectViewModel.getLiveData().observe(this, new Observer<List<t0>>() { // from class: com.cxincx.jz.account.AccountTypeSelectActivity.1
            /* JADX DEBUG: Method merged with bridge method: onChanged(Ljava/lang/Object;)V */
            public void onChanged(List<t0> list) {
                AccountTypeSelectActivity.this.dismissContentLoading();
                AccountTypeSelectActivity.this.updateList(list);
            }
        });
    }

    /* JADX DEBUG: Method merged with bridge method: initViewModel(Landroid/os/Bundle;)Lcom/cxincx/base/activity/BaseViewModel; */
    public AccountTypeSelectViewModel initViewModel(Bundle bundle) {
        return (AccountTypeSelectViewModel) new ViewModelProvider(this).get(AccountTypeSelectViewModel.class);
    }
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        da.e.b().i(this);
    }
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(com.cxincx.jz.R.menu.common_action_menu_add, menu);
        return true;
    }
    public void onDestroy() {
        super.onDestroy();
        da.e.b().k(this);
    }

    /* JADX DEBUG: Multi-variable search result rejected for r1v1, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    @da.k(threadMode = ThreadMode.MAIN)
    public void onEventAccountCreate(z2.d dVar) {
        ((AccountTypeSelectViewModel) getViewModel()).loadData();
    }

    @da.k(threadMode = ThreadMode.MAIN)
    public void onEventAccountCreate(z2.e eVar) {
        finish();
    }
    public boolean onOptionsItemSelected(@NonNull MenuItem menuItem) {
        if (menuItem.getItemId() != com.cxincx.jz.R.id.action_add) {
            return super.onOptionsItemSelected(menuItem);
        }
        AccountTypeCreateActivity.start(getActivity(), -1L);
        return true;
    }
}
