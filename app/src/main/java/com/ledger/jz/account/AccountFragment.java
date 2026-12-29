package com.ledger.jz.account;

import android.content.Intent;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.Toolbar;
import androidx.core.content.ContextCompat;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.SimpleItemAnimator;
import com.ledger.jz.account.adapter.AccountExpandListAdapter;
import com.ledger.jz.account.vm.AccountFragmentViewModel;
import com.ledger.jz.base.XxLoadingFragment;
import com.ledger.jz.databinding.AccountFragmentBinding;
import com.ledger.jz.databinding.AccountFragmentHeaderBinding;
import com.ledger.jz.entity.AccountBookEntity;
import com.yanzhenjie.recyclerview.SwipeRecyclerView;
import java.util.List;
import org.greenrobot.eventbus.ThreadMode;

/* JADX INFO: loaded from: classes3.dex */
public class AccountFragment extends XxLoadingFragment<AccountFragmentViewModel> {
    public AccountExpandListAdapter mAdapter;
    public AccountFragmentBinding mBinding;
    public AccountFragmentHeaderBinding mHeaderBinding;

    public void updateCover() {
        int color;
        int color2;
        AccountBookEntity accountBookEntityA = com.ledger.jz.core.state.d.s().a();
        com.ledger.jz.utils.b.m(getActivity(), accountBookEntityA.icon, this.mHeaderBinding.imgTop);
        if (accountBookEntityA.useCount == 1) {
            color = getColor(com.ledger.jz.R.color.main_app_bar_text_content2);
            color2 = getColor(com.ledger.jz.R.color.main_app_bar_text_title2);
        } else {
            color = getColor(com.ledger.jz.R.color.main_app_bar_text_content);
            color2 = getColor(com.ledger.jz.R.color.main_app_bar_text_title);
        }
        this.mHeaderBinding.tvBalance1.setTextColor(color);
        this.mHeaderBinding.tvBalance2.setTextColor(color);
        this.mHeaderBinding.tvSum.setTextColor(color);
        this.mHeaderBinding.tvBorrow.setTextColor(color);
        this.mHeaderBinding.tvTitle1.setTextColor(color2);
        this.mHeaderBinding.tvTitle2.setTextColor(color2);
        this.mHeaderBinding.tvTitle3.setTextColor(color2);
        this.mHeaderBinding.imgShowAmount.setImageTintList(ColorStateList.valueOf(color));
        onEventBookHideChangedEvent(new com.ledger.jz.core.event.c(com.ledger.jz.core.state.d.I));
    
        com.ledger.jz.ui.UiLayouts.account(this);
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v4, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r0v7, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r1v3, resolved type: ViewModel */
    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public void updateList(List<com.ledger.jz.account.vm.j> list) {
        AccountExpandListAdapter accountExpandListAdapter = this.mAdapter;
        if (accountExpandListAdapter != null) {
            accountExpandListAdapter.setHideAmount(((AccountFragmentViewModel) getViewModel()).isHideAmount());
            this.mAdapter.setMaskId(((AccountFragmentViewModel) getViewModel()).getMaskId());
            this.mAdapter.updateData(list, false);
            com.ledger.jz.ui.UiLayouts.refreshAccountSpans(this);
            return;
        }
        AccountExpandListAdapter accountExpandListAdapter2 = new AccountExpandListAdapter(getActivity(), list, new f0(this));
        this.mAdapter = accountExpandListAdapter2;
        accountExpandListAdapter2.setShowGroupAmount(true);
        this.mAdapter.setHideAmount(((AccountFragmentViewModel) getViewModel()).isHideAmount());
        this.mAdapter.setMaskId(((AccountFragmentViewModel) getViewModel()).getMaskId());
        this.mBinding.rvList.setAdapter(this.mAdapter);
        this.mAdapter.updateExpand();
        com.ledger.jz.ui.UiLayouts.refreshAccountSpans(this);
    }
    public View inflateLayoutView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup) {
        AccountFragmentBinding accountFragmentBindingInflate = AccountFragmentBinding.inflate(layoutInflater, viewGroup, false);
        this.mBinding = accountFragmentBindingInflate;
        return accountFragmentBindingInflate.getRoot();
    }

    /* JADX DEBUG: Method merged with bridge method: initView(Landroid/view/View;Lcom/ledger/base/activity/BaseViewModel;)V */
    public void initView(View view, AccountFragmentViewModel accountFragmentViewModel) {
        this.mBinding.toolbar.setNavigationOnClickListener(new e0(this, 1));
        this.mBinding.toolbar.setOnMenuItemClickListener(new Toolbar.OnMenuItemClickListener() { // from class: com.ledger.jz.account.AccountFragment.3
            /* JADX DEBUG: Multi-variable search result rejected for r5v7, resolved type: ViewModel */
            /* JADX WARN: Multi-variable type inference failed */
            public boolean onMenuItemClick(MenuItem menuItem) {
                if (menuItem.getItemId() == com.ledger.jz.R.id.action_add) {
                    AccountFragment.this.startActivity(new Intent(AccountFragment.this.getActivity(), (Class<?>) AccountTypeSelectActivity.class));
                    return true;
                }
                if (menuItem.getItemId() == com.ledger.jz.R.id.action_chart) {
                    AccountFragment.this.startActivity(new Intent(AccountFragment.this.getActivity(), (Class<?>) AccountChartActivity.class));
                    return true;
                }
                if (menuItem.getItemId() == com.ledger.jz.R.id.action_sort_manage) {
                    AccountFragment.this.startActivity(new Intent(AccountFragment.this.getActivity(), (Class<?>) AccountSortHomeActivity.class));
                    return true;
                }
                if (menuItem.getItemId() == com.ledger.jz.R.id.action_show_hidden) {
                    AccountListActivity.start(AccountFragment.this.getActivity(), true);
                    return true;
                }
                if (menuItem.getItemId() == com.ledger.jz.R.id.action_search) {
                    AccountListActivity.start(AccountFragment.this.getActivity(), false);
                    return true;
                }
                if (menuItem.getItemId() != com.ledger.jz.R.id.action_expand) {
                    return false;
                }
                if (AccountFragment.this.mAdapter != null) {
                    AccountFragment.this.mAdapter.toggleAll();
                    ((AccountFragmentViewModel) AccountFragment.this.getViewModel()).updateExpand();
                }
                return true;
            }
        });
        this.mBinding.title.tvTitle.setText(getString(com.ledger.jz.R.string.menu_account));
        this.mBinding.rvList.setLayoutManager(new LinearLayoutManager(getContext()));
        this.mBinding.rvList.setHasFixedSize(true);
        this.mBinding.rvList.addItemDecoration(o1.a.f(getContext(), 2.0f));
        ((SimpleItemAnimator) this.mBinding.rvList.getItemAnimator()).setSupportsChangeAnimations(false);
        this.mHeaderBinding = AccountFragmentHeaderBinding.inflate(getLayoutInflater(), this.mBinding.rvList, false);
        updateCover();
        this.mHeaderBinding.cardTop.setOnClickListener(new c4.a(3, this, accountFragmentViewModel));
        this.mHeaderBinding.imgShowAmount.setOnClickListener(new u(1, accountFragmentViewModel));
        this.mHeaderBinding.cardBx.getRoot().setOnClickListener(new e0(this, 2));
        this.mHeaderBinding.cardBx.getRoot().setOnLongClickListener(new r(1, this));
        this.mHeaderBinding.cardBx.tvName.setText(com.ledger.jz.R.string.bx_wait);
        this.mBinding.rvList.addHeaderView(this.mHeaderBinding.getRoot());
        this.mBinding.rvList.setOnItemClickListener(new b(8, this));
        SwipeRecyclerView swipeRecyclerView = this.mBinding.rvList;
        swipeRecyclerView.setItemDragListener(new g0(this, swipeRecyclerView, 0));
    
        com.ledger.jz.ui.UiLayouts.account(this);
    }

    /* JADX DEBUG: Method merged with bridge method: initViewModel()Lcom/ledger/base/activity/BaseViewModel; */
    public AccountFragmentViewModel initViewModel() {
        final AccountFragmentViewModel accountFragmentViewModel = (AccountFragmentViewModel) new ViewModelProvider(this).get(AccountFragmentViewModel.class);
        accountFragmentViewModel.getSumModelLiveData().observe(this, new Observer<com.ledger.jz.account.vm.k>() { // from class: com.ledger.jz.account.AccountFragment.1
            /* JADX DEBUG: Method merged with bridge method: onChanged(Ljava/lang/Object;)V */
            public void onChanged(com.ledger.jz.account.vm.k kVar) {
                AccountFragment.this.dismissContentLoading();
                AccountFragment.this.updateList(accountFragmentViewModel.getAccountGroupModelLiveData().getValue());
                if (accountFragmentViewModel.isHideAmount()) {
                    AccountFragment.this.mHeaderBinding.imgShowAmount.setImageResource(com.ledger.jz.R.drawable.ic_eye_hide);
                    AccountFragment.this.mHeaderBinding.tvSum.setText(com.ledger.jz.R.string.account_hide_amount);
                    AccountFragment.this.mHeaderBinding.tvBorrow.setText(com.ledger.jz.R.string.account_hide_amount);
                    AccountFragment.this.mHeaderBinding.tvBalance1.setText(com.ledger.jz.R.string.account_hide_amount);
                    AccountFragment.this.mHeaderBinding.tvBalance2.setText("");
                } else {
                    AccountFragment.this.mHeaderBinding.imgShowAmount.setImageResource(com.ledger.jz.R.drawable.ic_eye_show);
                    AccountFragment.this.mHeaderBinding.tvSum.setText(com.ledger.jz.utils.b.e(kVar.f1229a));
                    AccountFragment.this.mHeaderBinding.tvBorrow.setText(com.ledger.jz.utils.b.e(kVar.f1230b));
                    String strE = com.ledger.jz.utils.b.e(kVar.c);
                    int iIndexOf = strE.indexOf(".");
                    if (iIndexOf != -1) {
                        AccountFragment.this.mHeaderBinding.tvBalance1.setText(strE.substring(0, iIndexOf));
                        AccountFragment.this.mHeaderBinding.tvBalance2.setText(strE.substring(iIndexOf));
                    } else {
                        AccountFragment.this.mHeaderBinding.tvBalance1.setText(strE);
                        AccountFragment.this.mHeaderBinding.tvBalance2.setText("");
                    }
                }
                com.ledger.jz.ui.UiAccountModules.attach(AccountFragment.this);
                if (kVar.f1231e <= 0 || com.ledger.jz.core.state.d.s().bxNotShow) {
                    AccountFragment.this.mHeaderBinding.cardBx.getRoot().setVisibility(8);
                    return;
                }
                AccountFragment.this.mHeaderBinding.cardBx.getRoot().setVisibility(0);
                AccountFragment.this.mHeaderBinding.cardBx.tvCount.setText("(" + kVar.f1231e + ")");
                if (accountFragmentViewModel.isHideAmount()) {
                    AccountFragment.this.mHeaderBinding.cardBx.tvAmount.setText("");
                    return;
                }
                AccountFragment.this.mHeaderBinding.cardBx.tvAmount.setText(com.ledger.jz.utils.b.e(kVar.d));
                if (com.ledger.jz.core.state.d.s().bxNotInclude) {
                    AccountFragment.this.mHeaderBinding.cardBx.tvAmount.setTextColor(com.ledger.jz.core.util.c.f(AccountFragment.this.getContext()));
                } else {
                    AccountFragment.this.mHeaderBinding.cardBx.tvAmount.setTextColor(com.ledger.jz.core.util.c.i(AccountFragment.this.getContext()));
                }
            }
        });
        return accountFragmentViewModel;
    }
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        da.e.b().i(this);
    }
    public void onDestroy() {
        super.onDestroy();
        da.e.b().k(this);
    }

    /* JADX DEBUG: Multi-variable search result rejected for r1v2, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    @da.k(threadMode = ThreadMode.MAIN)
    public void onEventBookChangedEvent(e3.c cVar) {
        if (this.mBinding != null) {
            updateCover();
        }
        ((AccountFragmentViewModel) getViewModel()).loadData();
    }

    @da.k(threadMode = ThreadMode.MAIN)
    public void onEventBookCoverUpdateEvent(e3.a aVar) {
        updateCover();
    }

    @da.k(threadMode = ThreadMode.MAIN)
    public void onEventBookHideChangedEvent(com.ledger.jz.core.event.c cVar) {
        if (cVar.f8393a) {
            this.mBinding.title.tvTitle.setCompoundDrawables(null, null, null, null);
            this.mBinding.title.tvTitle.setOnClickListener(null);
            return;
        }
        TextView textView = this.mBinding.title.tvTitle;
        Drawable drawable = ContextCompat.getDrawable(textView.getContext(), com.ledger.jz.R.drawable.ic_menu_down);
        if (drawable != null) {
            drawable.setBounds(0, 0, drawable.getMinimumWidth(), drawable.getMinimumHeight());
            textView.setCompoundDrawables(null, null, drawable, null);
        }
        this.mBinding.title.tvTitle.setOnClickListener(new e0(this, 0));
    }

    @da.k(threadMode = ThreadMode.MAIN)
    public void onEventBookUpdateEvent(e3.b bVar) {
        updateCover();
    }

    /* JADX DEBUG: Multi-variable search result rejected for r1v1, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    @da.k(threadMode = ThreadMode.MAIN)
    public void onEventDateChanged(com.ledger.jz.utils.f fVar) {
        ((AccountFragmentViewModel) getViewModel()).loadData();
    }

    @da.k(threadMode = ThreadMode.MAIN)
    public void onEventShowAccountCountChangedEvent(com.ledger.jz.core.event.v vVar) {
        AccountExpandListAdapter accountExpandListAdapter = this.mAdapter;
        if (accountExpandListAdapter != null) {
            accountExpandListAdapter.notifyDataSetChanged();
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r1v1, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    @da.k(threadMode = ThreadMode.MAIN)
    public void onEventUpdateList(k3.g gVar) {
        ((AccountFragmentViewModel) getViewModel()).loadData();
    }

    /* JADX DEBUG: Multi-variable search result rejected for r1v1, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    @da.k(threadMode = ThreadMode.MAIN)
    public void onEventUpdateList(z2.d dVar) {
        ((AccountFragmentViewModel) getViewModel()).loadData();
    }

    /* JADX DEBUG: Multi-variable search result rejected for r1v1, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    @da.k(threadMode = ThreadMode.MAIN)
    public void onEventUpdateList(z2.e eVar) {
        ((AccountFragmentViewModel) getViewModel()).loadData();
    }

    /* JADX DEBUG: Multi-variable search result rejected for r1v1, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    @da.k(threadMode = ThreadMode.MAIN)
    public void onEventUpdateList(z2.f fVar) {
        ((AccountFragmentViewModel) getViewModel()).loadData();
    }
}
