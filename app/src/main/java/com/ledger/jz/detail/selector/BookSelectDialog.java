package com.ledger.jz.detail.selector;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.ledger.base.adapter.FootRecyclerViewAdapter;
import com.ledger.jz.book.BookManageActivity;
import com.ledger.jz.book.BookTemplateActivity;
import com.ledger.jz.book.vm.BookManageViewModel;
import com.ledger.jz.databinding.BookSelectDialogBinding;
import com.ledger.jz.databinding.BookSelectListItemBinding;
import com.ledger.jz.detail.selector.base.BaseManageEntitySelectDialog;
import com.ledger.jz.entity.AccountBookEntity;
import com.ledger.jz.setting.base.BaseManageChildAdapter;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class BookSelectDialog extends BaseManageEntitySelectDialog<BookManageViewModel, com.ledger.jz.setting.base.i, AccountBookEntity> {
    public BookSelectDialogBinding mBinding;

    public static class ItemAdapter extends BaseManageChildAdapter<AccountBookEntity, ViewHolder> {
        public ItemAdapter(Context context, List<AccountBookEntity> list, int i10) {
            super(context, list, i10);
        }

        /* JADX DEBUG: Method merged with bridge method: doBindViewHolder(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;II)V */
        /* JADX DEBUG: Multi-variable search result rejected for r4v1, resolved type: Type */
        /* JADX WARN: Multi-variable type inference failed */
        public void doBindViewHolder(@NonNull ViewHolder viewHolder, int i10, int i11) {
            if (i11 == 0) {
                AccountBookEntity accountBookEntity = (AccountBookEntity) getItem(i10);
                viewHolder.mBinding.tvName.setText(accountBookEntity.name);
                com.ledger.jz.utils.b.m(this.mContext, accountBookEntity.icon, viewHolder.mBinding.imgCover);
                if (accountBookEntity.disable) {
                    viewHolder.mBinding.tvName.setTextColor(com.ledger.jz.core.util.c.f(this.mContext));
                    viewHolder.mBinding.imgCover.setAlpha(0.5f);
                } else {
                    viewHolder.mBinding.tvName.setTextColor(com.ledger.jz.core.util.c.i(this.mContext));
                    viewHolder.mBinding.imgCover.setAlpha(1.0f);
                }
            }
        }

        /* JADX DEBUG: Method merged with bridge method: doCreateViewHolder(Landroid/view/ViewGroup;I)Landroidx/recyclerview/widget/RecyclerView$ViewHolder; */
        @NonNull
        public ViewHolder doCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
            return i10 == 1 ? new ViewHolder(LayoutInflater.from(this.mContext).inflate(com.ledger.jz.R.layout.detail_type_manage_list_add_item, viewGroup, false), i10) : new ViewHolder(LayoutInflater.from(this.mContext).inflate(com.ledger.jz.R.layout.book_select_list_item, viewGroup, false), i10);
        }
    }

    public static class ViewHolder extends FootRecyclerViewAdapter.FootViewHolder {
        BookSelectListItemBinding mBinding;

        public ViewHolder(@NonNull View view, int i10) {
            super(view, i10);
            if (i10 == 0) {
                this.mBinding = BookSelectListItemBinding.bind(view);
            } else {
                ((TextView) view.findViewById(com.ledger.jz.R.id.tv_name)).setText(com.ledger.jz.R.string.book_add);
            }
        }
    }

    public BookSelectDialog(@NonNull Context context, Bundle bundle, com.ledger.jz.detail.selector.base.e eVar) {
        super(context, bundle, eVar);
    }

    public static BookSelectDialog showDialog(Context context, boolean z4, com.ledger.jz.detail.selector.base.b bVar) {
        return showDialog(context, z4, bVar, (com.ledger.jz.detail.selector.base.e) null);
    }

    public static BookSelectDialog showDialog(Context context, boolean z4, com.ledger.jz.detail.selector.base.b bVar, com.ledger.jz.detail.selector.base.e eVar) {
        return showDialog(context, z4, false, bVar, eVar);
    }

    public static BookSelectDialog showDialog(Context context, boolean z4, boolean z7, com.ledger.jz.detail.selector.base.b bVar) {
        return showDialog(context, z4, z7, bVar, null);
    }

    public static BookSelectDialog showDialog(Context context, boolean z4, boolean z7, com.ledger.jz.detail.selector.base.b bVar, com.ledger.jz.detail.selector.base.e eVar) {
        Bundle bundle = new Bundle();
        bundle.putBoolean("init3", z4);
        bundle.putBoolean("init4", z7);
        BookSelectDialog bookSelectDialog = new BookSelectDialog(context, bundle, eVar);
        bookSelectDialog.setListener(bVar);
        bookSelectDialog.show();
        return bookSelectDialog;
    }
    public Intent getAddChildIntent() {
        return BookTemplateActivity.getIntentForCreate(getContext(), getSearchText());
    }
    public Intent getAddGroupIntent() {
        return null;
    }
    public RecyclerView getChildView() {
        return this.mBinding.rvList;
    }
    public int getDialogTitle() {
        return com.ledger.jz.R.string.book;
    }
    public RecyclerView getGroupView() {
        return null;
    }
    public Intent getManageActivityIntent() {
        return BookManageActivity.create(getContext(), false, true);
    }

    /* JADX DEBUG: Method merged with bridge method: initDialogContentView(Lcom/ledger/base/activity/BaseViewModel;)Landroid/view/View; */
    public View initDialogContentView(BookManageViewModel bookManageViewModel) {
        BookSelectDialogBinding bookSelectDialogBindingInflate = BookSelectDialogBinding.inflate(getLayoutInflater());
        this.mBinding = bookSelectDialogBindingInflate;
        bookSelectDialogBindingInflate.rvList.setLayoutManager(new LinearLayoutManager(getContext()));
        this.mBinding.rvList.setHasFixedSize(true);
        this.mBinding.rvList.setLongPressDragEnabled(true, new g(0, this));
        if (bookManageViewModel.isCanSelectAll()) {
            View viewInflate = LayoutInflater.from(getContext()).inflate(com.ledger.jz.R.layout.book_select_list_item_header, (ViewGroup) this.mBinding.rvList, false);
            viewInflate.findViewById(com.ledger.jz.R.id.btn_all).setOnClickListener(new com.ledger.jz.book.a(7, this));
            this.mBinding.rvList.addHeaderView(viewInflate);
        }
        bookManageViewModel.getChildLiveData().observe(this, new Observer<List<AccountBookEntity>>() { // from class: com.ledger.jz.detail.selector.BookSelectDialog.3
            /* JADX DEBUG: Method merged with bridge method: onChanged(Ljava/lang/Object;)V */
            public void onChanged(List<AccountBookEntity> list) {
                BookSelectDialog.this.updateChildView(list);
            }
        });
        return this.mBinding.getRoot();
    }

    /* JADX DEBUG: Method merged with bridge method: initViewModel()Lcom/ledger/base/activity/BaseViewModel; */
    public BookManageViewModel initViewModel() {
        BookManageViewModel bookManageViewModel = new BookManageViewModel();
        bookManageViewModel.setNeedLoadDetailCount(false);
        return bookManageViewModel;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v0, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference incomplete: some casts might be missing */
    public void updateChildView(List<AccountBookEntity> list) {
        if (((BookManageViewModel) getViewModel()).isShowHasOtherBooksTip()) {
            this.mBinding.tipView.autoVisibility("book_select_dialog_tip");
        } else {
            this.mBinding.tipView.setVisibility(8);
        }
        BaseManageChildAdapter<AccountBookEntity, ?> baseManageChildAdapter = this.mAdapter;
        if (baseManageChildAdapter != null) {
            baseManageChildAdapter.updateData(list);
            return;
        }
        ItemAdapter itemAdapter = new ItemAdapter(getContext(), list, ((BookManageViewModel) getViewModel()).isCanSelectAll() ? 1 : 0);
        this.mAdapter = itemAdapter;
        itemAdapter.setOnItemClickListener(new a2.a(12, this));
        this.mBinding.rvList.setAdapter(this.mAdapter);
    }
    public void updateGroupView(List<com.ledger.jz.setting.base.i> list) {
    }
}
