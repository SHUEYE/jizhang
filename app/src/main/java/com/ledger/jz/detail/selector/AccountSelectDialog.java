package com.ledger.jz.detail.selector;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.SimpleItemAnimator;
import com.ledger.base.adapter.BaseObjectRecyclerViewAdapter;
import com.ledger.base.widget.EmptySwipeRecyclerView;
import com.ledger.jz.account.AccountBankSelectActivity;
import com.ledger.jz.account.AccountEditActivity;
import com.ledger.jz.account.AccountTypeSelectActivity;
import com.ledger.jz.account.adapter.AccountExpandListAdapter;
import com.ledger.jz.account.g0;
import com.ledger.jz.account.vm.AccountSelectViewModel;
import com.ledger.jz.databinding.AccountManageListItemBinding;
import com.ledger.jz.databinding.AccountSelectDialogBinding;
import com.ledger.jz.detail.selector.base.BaseSelectDialog;
import com.ledger.jz.entity.AccountEntity;
import com.ledger.jz.entity.ConfigEntity;
import com.google.android.material.button.MaterialButtonToggleGroup;
import com.google.android.material.chip.Chip;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class AccountSelectDialog extends BaseSelectDialog<AccountSelectViewModel> {
    public static final int STYLE_GROUP = 1;
    public static final int STYLE_SINGLE = 0;
    public AccountExpandListAdapter mAdapter;
    public MenuItem mAmountMenu;
    public AccountSelectDialogBinding mBinding;
    public com.ledger.jz.detail.selector.base.b mCallback;
    public boolean mCanMulti;
    public GroupAdapter mGroupAdapter;
    public ItemAdapter mItemAdapter;
    public MutableLiveData<List<e>> mMultiAccounts;
    public double mMultiSumAmount;

    public static class GroupAdapter extends BaseObjectRecyclerViewAdapter<com.ledger.jz.account.vm.j, ViewHolder> {
        public final int mSelectBgColor;
        public int mSelectPosition;

        public GroupAdapter(Context context, List<com.ledger.jz.account.vm.j> list, int i10) {
            super(context, list, i10);
            this.mSelectPosition = 0;
            this.mSelectBgColor = com.ledger.jz.core.util.c.h(context);
        }

        /* JADX DEBUG: Method merged with bridge method: doBindViewHolder(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;II)V */
        public void doBindViewHolder(@NonNull ViewHolder viewHolder, int i10, int i11) {
            if (this.mSelectPosition == i10) {
                viewHolder.tvName.setTextColor(com.ledger.jz.core.util.c.g(this.mContext));
                viewHolder.imgIcon.setVisibility(0);
                viewHolder.itemView.setBackgroundColor(this.mSelectBgColor);
            } else {
                viewHolder.tvName.setTextColor(com.ledger.jz.core.util.c.i(this.mContext));
                viewHolder.imgIcon.setVisibility(4);
                viewHolder.itemView.setBackgroundColor(0);
            }
            viewHolder.tvName.setText(getItem(i10).c);
        }

        /* JADX DEBUG: Method merged with bridge method: doCreateViewHolder(Landroid/view/ViewGroup;I)Landroidx/recyclerview/widget/RecyclerView$ViewHolder; */
        @NonNull
        public ViewHolder doCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
            return new ViewHolder(LayoutInflater.from(this.mContext).inflate(com.ledger.jz.R.layout.detail_type_manage_type_list_item, viewGroup, false));
        }

        public int getSelectPosition() {
            return this.mSelectPosition;
        }

        public void setSelectPosition(int i10) {
            this.mSelectPosition = i10;
        }
    }

    public class ItemAdapter extends BaseObjectRecyclerViewAdapter<AccountEntity, ItemViewHolder> {
        public ItemAdapter(Context context, List<AccountEntity> list, int i10) {
            super(context, list, i10);
        }

        /* JADX DEBUG: Method merged with bridge method: doBindViewHolder(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;II)V */
        /* JADX DEBUG: Multi-variable search result rejected for r9v3, resolved type: ViewModel */
        /* JADX WARN: Multi-variable type inference failed */
        public void doBindViewHolder(@NonNull ItemViewHolder itemViewHolder, int i10, int i11) {
            itemViewHolder.mHelper.a(getItem(i10), !((AccountSelectViewModel) AccountSelectDialog.this.getViewModel()).isShowAmount(), false, -1L, getItemCount(), i10);
        }

        /* JADX DEBUG: Method merged with bridge method: doCreateViewHolder(Landroid/view/ViewGroup;I)Landroidx/recyclerview/widget/RecyclerView$ViewHolder; */
        @NonNull
        public ItemViewHolder doCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
            AccountSelectDialog accountSelectDialog = AccountSelectDialog.this;
            return accountSelectDialog.new ItemViewHolder(LayoutInflater.from(accountSelectDialog.getContext()).inflate(com.ledger.jz.R.layout.account_manage_list_item, viewGroup, false));
        }
    }

    public class ItemViewHolder extends RecyclerView.ViewHolder {
        AccountManageListItemBinding mBinding;
        com.ledger.jz.account.adapter.b mHelper;

        public ItemViewHolder(View view) {
            super(view);
            this.mBinding = AccountManageListItemBinding.bind(view);
            this.mHelper = new com.ledger.jz.account.adapter.b(AccountSelectDialog.this.getContext(), this.mBinding, 0);
        }
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        public ImageView imgBg;
        public ImageView imgIcon;
        public TextView tvName;

        public ViewHolder(@NonNull View view) {
            super(view);
            this.tvName = (TextView) view.findViewById(com.ledger.jz.R.id.tv_name);
            this.imgIcon = (ImageView) view.findViewById(com.ledger.jz.R.id.img_icon);
            this.imgBg = (ImageView) view.findViewById(com.ledger.jz.R.id.img_bg);
        }
    }

    public AccountSelectDialog(@NonNull Context context, Bundle bundle, com.ledger.jz.detail.selector.base.e eVar) {
        super(context, bundle, eVar);
    }

    public void addChipView(e eVar) {
        Chip chip = (Chip) LayoutInflater.from(getContext()).inflate(com.ledger.jz.R.layout.detail_tag_chip, (ViewGroup) this.mBinding.chipMulti, false);
        chip.setText(eVar.f1486a.name + " " + com.ledger.jz.utils.b.a(eVar.f1487b));
        chip.setOnClickListener(new c4.a(6, this, eVar));
        this.mBinding.chipMulti.addView(chip);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addMultiAccount(AccountEntity accountEntity, double d) {
        List<e> value = this.mMultiAccounts.getValue();
        if (value == null) {
            value = new ArrayList<>();
        }
        for (e eVar : value) {
            if (eVar.f1486a.id == accountEntity.id) {
                eVar.f1487b = d;
                this.mMultiAccounts.setValue(value);
                return;
            }
        }
        value.add(new e(accountEntity, d));
        this.mMultiAccounts.setValue(value);
    }

    public double getLastMultiAmount() {
        double d;
        List<e> value = this.mMultiAccounts.getValue();
        if (value != null) {
            Iterator<e> it = value.iterator();
            d = 0.0d;
            while (it.hasNext()) {
                d += it.next().f1487b;
            }
        } else {
            d = 0.0d;
        }
        return com.ledger.jz.core.util.d.A(Math.max(0.0d, this.mMultiSumAmount - d));
    }

    public void initGroupStyle(AccountSelectViewModel accountSelectViewModel) {
        this.mBinding.rvGroup.setLayoutManager(this, new LinearLayoutManager(getContext()), 56, isFromActivity());
        this.mBinding.rvGroup.setHasFixedSize(true);
        ((SimpleItemAnimator) this.mBinding.rvGroup.getItemAnimator()).setSupportsChangeAnimations(false);
        this.mBinding.rvItem.setLayoutManager(new LinearLayoutManager(getContext()));
        ((SimpleItemAnimator) this.mBinding.rvItem.getItemAnimator()).setSupportsChangeAnimations(false);
        this.mBinding.rvItem.setHasFixedSize(true);
        this.mBinding.rvItem.setLongPressDragEnabled(true, new b(this));
    }

    public static void initMulti(AccountSelectDialog accountSelectDialog, f fVar) {
        boolean z4 = fVar != null;
        accountSelectDialog.mCanMulti = z4;
        if (z4) {
            MutableLiveData<List<e>> mutableLiveData = fVar.f1488a;
            if (mutableLiveData == null) {
                throw new IllegalArgumentException("canMulti, but multiAccountModels is null");
            }
            accountSelectDialog.mMultiSumAmount = fVar.f1489b;
            accountSelectDialog.mMultiAccounts = mutableLiveData;
        }
    }

    public void initSingleStyle(AccountSelectViewModel accountSelectViewModel) {
        this.mBinding.rvList.setHasFixedSize(true);
        this.mBinding.rvList.addItemDecoration(o1.a.f(getContext(), 2.0f));
        this.mBinding.rvList.setLayoutManager(new LinearLayoutManager(getContext()));
        ((SimpleItemAnimator) this.mBinding.rvList.getItemAnimator()).setSupportsChangeAnimations(false);
        this.mBinding.rvList.setOnItemClickListener(new a(this));
        EmptySwipeRecyclerView emptySwipeRecyclerView = this.mBinding.rvList;
        emptySwipeRecyclerView.setItemDragListener(new g0(this, emptySwipeRecyclerView, 1));
        if (accountSelectViewModel.getShowType() == 1) {
            this.mBinding.emptyView.setText(com.ledger.jz.R.string.account_empty_tip_borrow);
        } else if (accountSelectViewModel.getShowType() == 4) {
            this.mBinding.emptyView.setText(com.ledger.jz.R.string.account_empty_tip_credit);
        }
        this.mBinding.emptyView.setOnClickListener(new com.ledger.jz.book.a(6, this));
        AccountSelectDialogBinding accountSelectDialogBinding = this.mBinding;
        accountSelectDialogBinding.rvList.setEmptyView(accountSelectDialogBinding.emptyView);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void selectAccount(AccountEntity accountEntity) {
        if (!this.mCanMulti || this.mBinding.rgType.getCheckedButtonId() != com.ledger.jz.R.id.rb_many) {
            MutableLiveData<List<e>> mutableLiveData = this.mMultiAccounts;
            if (mutableLiveData != null) {
                mutableLiveData.setValue(null);
            }
            this.mCallback.j(accountEntity.id, accountEntity);
            dismiss();
            return;
        }
        double lastMultiAmount = getLastMultiAmount();
        Context realContext = getRealContext();
        int i10 = com.ledger.jz.R.string.account_multi_amount;
        if (lastMultiAmount == this.mMultiSumAmount) {
            lastMultiAmount = 0.0d;
        }
        com.ledger.jz.widget.dialog.d.b(realContext, i10, lastMultiAmount, com.ledger.jz.R.string.common_error_amount_invalid, new j7.d(8, this, accountEntity));
    }

    public static AccountSelectDialog showDialog(Context context, int i10, long j3, com.ledger.jz.detail.selector.base.b bVar) {
        return showDialog(context, i10, j3, null, bVar);
    }

    public static AccountSelectDialog showDialog(Context context, int i10, long j3, f fVar, com.ledger.jz.detail.selector.base.b bVar) {
        Bundle bundle = new Bundle();
        bundle.putInt("init", i10);
        bundle.putLong("init2", j3);
        AccountSelectDialog accountSelectDialog = new AccountSelectDialog(context, bundle, null);
        accountSelectDialog.setCallback(bVar);
        initMulti(accountSelectDialog, fVar);
        accountSelectDialog.show();
        return accountSelectDialog;
    }

    public static AccountSelectDialog showDialog(Context context, boolean z4, long j3, com.ledger.jz.detail.selector.base.b bVar) {
        return showDialog(context, z4, j3, null, bVar, null);
    }

    public static AccountSelectDialog showDialog(Context context, boolean z4, long j3, f fVar, com.ledger.jz.detail.selector.base.b bVar, com.ledger.jz.detail.selector.base.e eVar) {
        Bundle bundle = new Bundle();
        bundle.putInt("init", z4 ? 1 : 2);
        bundle.putLong("init2", j3);
        AccountSelectDialog accountSelectDialog = new AccountSelectDialog(context, bundle, eVar);
        accountSelectDialog.setCallback(bVar);
        initMulti(accountSelectDialog, fVar);
        accountSelectDialog.show();
        return accountSelectDialog;
    }

    public static AccountSelectDialog showDialog(Context context, boolean z4, com.ledger.jz.detail.selector.base.b bVar) {
        Bundle bundle = new Bundle();
        bundle.putInt("init", z4 ? 1 : 2);
        AccountSelectDialog accountSelectDialog = new AccountSelectDialog(context, bundle, null);
        accountSelectDialog.setCallback(bVar);
        accountSelectDialog.show();
        return accountSelectDialog;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateChildView(List<AccountEntity> list) {
        ItemAdapter itemAdapter = this.mItemAdapter;
        if (itemAdapter != null) {
            itemAdapter.updateData(list);
            return;
        }
        ItemAdapter itemAdapter2 = new ItemAdapter(getContext(), list, 0);
        this.mItemAdapter = itemAdapter2;
        itemAdapter2.setOnItemClickListener(new a(this));
        this.mBinding.rvItem.setAdapter(this.mItemAdapter);
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v0, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r0v10, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r0v21, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r0v23, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r1v1, resolved type: ViewModel */
    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public void updateList(List<com.ledger.jz.account.vm.j> list) {
        if (((AccountSelectViewModel) getViewModel()).getAccountStyle() == 0 || !TextUtils.isEmpty(getSearchText())) {
            this.mBinding.layoutGroup.setVisibility(8);
            this.mBinding.layoutSingle.setVisibility(0);
            AccountExpandListAdapter accountExpandListAdapter = this.mAdapter;
            if (accountExpandListAdapter == null) {
                AccountExpandListAdapter accountExpandListAdapter2 = new AccountExpandListAdapter(getContext(), list, new c(this));
                this.mAdapter = accountExpandListAdapter2;
                accountExpandListAdapter2.setShowGroupAmount(false);
                this.mAdapter.setInDialog(true);
                this.mAdapter.setHideAmount(!((AccountSelectViewModel) getViewModel()).isShowAmount());
                this.mBinding.rvList.setAdapter(this.mAdapter);
            } else {
                accountExpandListAdapter.setHideAmount(!((AccountSelectViewModel) getViewModel()).isShowAmount());
                this.mAdapter.updateData(list);
            }
            this.mAdapter.updateExpand();
            return;
        }
        this.mBinding.layoutGroup.setVisibility(0);
        this.mBinding.layoutSingle.setVisibility(8);
        ((AccountSelectViewModel) getViewModel()).initCurrentGroupPosition(list);
        int currentGroupPosition = ((AccountSelectViewModel) getViewModel()).getCurrentGroupPosition();
        if (currentGroupPosition < 0 || currentGroupPosition >= list.size()) {
            currentGroupPosition = 0;
        }
        GroupAdapter groupAdapter = this.mGroupAdapter;
        if (groupAdapter == null) {
            GroupAdapter groupAdapter2 = new GroupAdapter(getContext(), list, 0);
            this.mGroupAdapter = groupAdapter2;
            groupAdapter2.setOnItemClickListener(new d(this));
            this.mGroupAdapter.setSelectPosition(currentGroupPosition);
            this.mBinding.rvGroup.setCurrentCount(list.size() + 1);
            this.mBinding.rvGroup.setAdapter(this.mGroupAdapter);
        } else {
            groupAdapter.setSelectPosition(currentGroupPosition);
            this.mBinding.rvGroup.setCurrentCount(list.size() + 1);
            this.mGroupAdapter.updateData(list);
        }
        if (list.size() > 0) {
            updateChildView(new ArrayList(list.get(currentGroupPosition).f1093a));
        } else {
            updateChildView(null);
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v0, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    public void updateMenu() {
        if (((AccountSelectViewModel) getViewModel()).isShowAmount()) {
            this.mAmountMenu.setIcon(com.ledger.jz.R.drawable.ic_eye_off_outline);
        } else {
            this.mAmountMenu.setIcon(com.ledger.jz.R.drawable.ic_eye_outline);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateMultiView() {
        this.mBinding.chipMulti.removeAllViews();
        List<e> value = this.mMultiAccounts.getValue();
        if (k0.a.B(value)) {
            this.mBinding.chipMulti.setVisibility(8);
            this.mBinding.tvEmpty.setVisibility(0);
        } else {
            this.mBinding.tvEmpty.setVisibility(8);
            this.mBinding.chipMulti.setVisibility(0);
            Iterator<e> it = value.iterator();
            while (it.hasNext()) {
                addChipView(it.next());
            }
        }
        this.mBinding.rvGroup.updateInterceptCount();
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v0, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r0v3, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    public Intent getAddChildIntent() {
        if (((AccountSelectViewModel) getViewModel()).getShowType() == 1) {
            return AccountEditActivity.create(getContext(), 7, com.ledger.jz.R.drawable.ic_account_borrow, "", getContext().getResources().getStringArray(com.ledger.jz.R.array.account_type_name)[7]);
        }
        return ((AccountSelectViewModel) getViewModel()).getShowType() == 4 ? AccountBankSelectActivity.create(getContext(), 2) : new Intent(getContext(), (Class<?>) AccountTypeSelectActivity.class);
    }
    public Intent getAddGroupIntent() {
        return null;
    }
    public int getDialogTitle() {
        return com.ledger.jz.R.string.auto_widget_account;
    }
    public Intent getManageActivityIntent() {
        return null;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v1, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r2v3, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    public void handleQueryTextChange(String str) {
        if (TextUtils.isEmpty(str)) {
            updateList(((AccountSelectViewModel) getViewModel()).loadList());
        } else {
            updateList(((AccountSelectViewModel) getViewModel()).query(str.trim()));
        }
    }

    /* JADX DEBUG: Method merged with bridge method: initDialogContentView(Lcom/ledger/base/activity/BaseViewModel;)Landroid/view/View; */
    public View initDialogContentView(AccountSelectViewModel accountSelectViewModel) {
        MenuItem menuItemFindItem = getMenu().findItem(com.ledger.jz.R.id.action_account_amount);
        this.mAmountMenu = menuItemFindItem;
        menuItemFindItem.setVisible(true);
        updateMenu();
        AccountSelectDialogBinding accountSelectDialogBindingInflate = AccountSelectDialogBinding.inflate(getLayoutInflater());
        this.mBinding = accountSelectDialogBindingInflate;
        if (this.mCanMulti) {
            accountSelectDialogBindingInflate.rgType.setVisibility(0);
            this.mBinding.rgType.addOnButtonCheckedListener(new com.ledger.jz.chart.l(1, this));
            MaterialButtonToggleGroup materialButtonToggleGroup = this.mBinding.rgType;
            MutableLiveData<List<e>> mutableLiveData = this.mMultiAccounts;
            materialButtonToggleGroup.check((mutableLiveData == null || mutableLiveData.getValue() == null) ? com.ledger.jz.R.id.rb_single : com.ledger.jz.R.id.rb_many);
            updateMultiView();
        } else {
            accountSelectDialogBindingInflate.rgType.setVisibility(8);
            this.mBinding.layoutMulti.setVisibility(8);
        }
        initSingleStyle(accountSelectViewModel);
        initGroupStyle(accountSelectViewModel);
        return this.mBinding.getRoot();
    }

    /* JADX DEBUG: Method merged with bridge method: initViewModel()Lcom/ledger/base/activity/BaseViewModel; */
    public AccountSelectViewModel initViewModel() {
        AccountSelectViewModel accountSelectViewModel = new AccountSelectViewModel();
        accountSelectViewModel.setShowHidden(true);
        accountSelectViewModel.getAccountGroupModelLiveData().observe(this, new Observer<List<com.ledger.jz.account.vm.j>>() { // from class: com.ledger.jz.detail.selector.AccountSelectDialog.6
            /* JADX DEBUG: Method merged with bridge method: onChanged(Ljava/lang/Object;)V */
            public void onChanged(List<com.ledger.jz.account.vm.j> list) {
                AccountSelectDialog.this.updateList(list);
            }
        });
        return accountSelectViewModel;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v0, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r0v3, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    public boolean isHideListStyleMenu() {
        return ((AccountSelectViewModel) getViewModel()).getShowType() == 1 || ((AccountSelectViewModel) getViewModel()).getShowType() == 4;
    }
    public boolean isHideManageMenu() {
        return true;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r3v4, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    public void onChangeListStyle(MenuItem menuItem) {
        if (com.ledger.jz.core.state.d.s().accountStyle == 0) {
            ConfigEntity configEntityS = com.ledger.jz.core.state.d.s();
            configEntityS.accountStyle = 1;
            com.ledger.jz.core.db.h.n(ConfigEntity.class).j(configEntityS);
        } else {
            ConfigEntity configEntityS2 = com.ledger.jz.core.state.d.s();
            configEntityS2.accountStyle = 0;
            com.ledger.jz.core.db.h.n(ConfigEntity.class).j(configEntityS2);
        }
        ((AccountSelectViewModel) getViewModel()).loadData();
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v1, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r3v3, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r3v5, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    public boolean onToolbarMenuItemClick(MenuItem menuItem) {
        if (menuItem.getItemId() != com.ledger.jz.R.id.action_account_amount) {
            return false;
        }
        ((AccountSelectViewModel) getViewModel()).setShowAmount(!((AccountSelectViewModel) getViewModel()).isShowAmount());
        updateMenu();
        updateList(((AccountSelectViewModel) getViewModel()).getAccountGroupModelLiveData().getValue());
        return true;
    }

    public void setCallback(com.ledger.jz.detail.selector.base.b bVar) {
        this.mCallback = bVar;
    }
}
