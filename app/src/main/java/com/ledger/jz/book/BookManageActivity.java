package com.ledger.jz.book;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.SearchView;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.ledger.base.activity.BaseApplication;
import com.ledger.base.adapter.BaseObjectRecyclerViewAdapter;
import com.ledger.jz.base.XxLoadingActivity;
import com.ledger.jz.book.vm.BookManageViewModel;
import com.ledger.jz.databinding.BookListActivityBinding;
import com.ledger.jz.databinding.BookListItemBinding;
import com.ledger.jz.entity.AccountBookEntity;
import com.ledger.jz.entity.ConfigEntity;
import com.ledger.jz.widget.appwidget.AppWidget;
import com.hjq.toast.Toaster;
import java.util.List;
import org.greenrobot.eventbus.ThreadMode;

/* JADX INFO: loaded from: classes3.dex */
public class BookManageActivity extends XxLoadingActivity<BookManageViewModel> {
    public Adapter mAdapter;
    public BookListActivityBinding mBinding;

    public class Adapter extends BaseObjectRecyclerViewAdapter<AccountBookEntity, ViewHolder> {
        public Adapter(Context context, List<AccountBookEntity> list, int i10) {
            super(context, list, i10);
        }

        /* JADX DEBUG: Method merged with bridge method: doBindViewHolder(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;II)V */
        public void doBindViewHolder(@NonNull ViewHolder viewHolder, int i10, int i11) {
            AccountBookEntity item = getItem(i10);
            viewHolder.binding.tvName.setText(item.name);
            viewHolder.binding.tvSubName.setText(getString(com.ledger.jz.R.string.book_item_sub, Long.valueOf(item.detailCount)));
            com.ledger.jz.utils.b.m(BookManageActivity.this, item.icon, viewHolder.binding.imgBg);
            if (com.ledger.jz.core.state.d.s().a().id == item.id) {
                viewHolder.binding.tvUse.setVisibility(0);
            } else {
                viewHolder.binding.tvUse.setVisibility(8);
            }
        }

        /* JADX DEBUG: Method merged with bridge method: doCreateViewHolder(Landroid/view/ViewGroup;I)Landroidx/recyclerview/widget/RecyclerView$ViewHolder; */
        @NonNull
        public ViewHolder doCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
            return BookManageActivity.this.new ViewHolder(LayoutInflater.from(this.mContext).inflate(com.ledger.jz.R.layout.book_list_item, viewGroup, false));
        }
    }

    public class ViewHolder extends RecyclerView.ViewHolder {
        public BookManageActivity _outer() { return BookManageActivity.this; }
        public final BookListItemBinding binding;

        /* JADX DEBUG: Multi-variable search result rejected for r5v1, resolved type: ViewModel */
        /* JADX WARN: Multi-variable type inference failed */
        @SuppressLint({"ClickableViewAccessibility"})
        public ViewHolder(View view) {
            super(view);
            BookListItemBinding bookListItemBindingBind = BookListItemBinding.bind(view);
            this.binding = bookListItemBindingBind;
            com.ledger.jz.core.util.j.m((int) ((f1.b.m() - f1.b.j(BaseApplication.f1092a, 36.0f)) / 4.0f), bookListItemBindingBind.layoutCover);
            bookListItemBindingBind.btnEdit.setVisibility(((BookManageViewModel) BookManageActivity.this.getViewModel()).isEditMode() ? 8 : 0);
            bookListItemBindingBind.btnEdit.setOnClickListener(new i(this));
            bookListItemBindingBind.getRoot().setOnClickListener(new k(this));
            bookListItemBindingBind.getRoot().setOnLongClickListener(new l(this));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void changeBook(long j3) {
        int i10 = com.ledger.jz.core.state.d.s().a().currency;
        ConfigEntity configEntityS = com.ledger.jz.core.state.d.s();
        configEntityS.defaultBook.setTarget((AccountBookEntity) com.ledger.jz.core.db.h.n(AccountBookEntity.class).d(j3));
        com.ledger.jz.core.db.h.n(ConfigEntity.class).j(configEntityS);
        int i11 = com.ledger.jz.core.state.d.s().a().currency;
        if (i10 == i11) {
            AppWidget.b();
            da.e.b().e(new e3.c());
        } else {
            j7.c.a("change base currency");
            showLoadingDialog(com.ledger.jz.R.string.doing);
            new com.ledger.jz.account.g(i11, 1, this).f(new Void[0]);
        }
    }

    public static Intent create(Context context, boolean z4, boolean z7) {
        Intent intent = new Intent(context, (Class<?>) BookManageActivity.class);
        intent.putExtra("init", z4);
        intent.putExtra("init2", z7);
        return intent;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateList(List<AccountBookEntity> list) {
        Adapter adapter = this.mAdapter;
        if (adapter != null) {
            adapter.updateData(list);
            return;
        }
        Adapter adapter2 = new Adapter(this, list, 0);
        this.mAdapter = adapter2;
        this.mBinding.rvList.setAdapter(adapter2);
    }
    public View getAppBarLiftTargetView(View view) {
        return this.mBinding.rvList;
    }
    public void initContentView() {
        BookListActivityBinding bookListActivityBindingInflate = BookListActivityBinding.inflate(getLayoutInflater());
        this.mBinding = bookListActivityBindingInflate;
        setContentView(bookListActivityBindingInflate.getRoot());
    }
    public void initFitsSystemView(View view) {
        u2.b.b(0, this.mBinding.rvList);
    }

    /* JADX DEBUG: Method merged with bridge method: initView(Lcom/ledger/base/activity/BaseViewModel;)V */
    public void initView(BookManageViewModel bookManageViewModel) {
        if (com.ledger.jz.core.state.d.I) {
            Toaster.show(com.ledger.jz.R.string.home_book_no_open_tip);
            finish();
            return;
        }
        if (bookManageViewModel.isEditMode()) {
            setActionBarTitle(com.ledger.jz.R.string.book_edit);
        }
        this.mBinding.rvList.setHasFixedSize(true);
        this.mBinding.rvList.setLayoutManager(new GridLayoutManager(this, 2));
        this.mBinding.rvList.addItemDecoration(o1.a.f(this, 12.0f));
        this.mBinding.rvList.setOnItemMoveListener(new g(this));
        this.mBinding.rvList.setOnItemStateChangedListener(new h(this));
        if (bookManageViewModel.isHide()) {
            getSupportActionBar().setTitle(com.ledger.jz.R.string.book_hide_title);
            BookListActivityBinding bookListActivityBinding = this.mBinding;
            bookListActivityBinding.rvList.setEmptyView(bookListActivityBinding.emptyView);
        }
        bookManageViewModel.getChildLiveData().observe(this, new Observer<List<AccountBookEntity>>() { // from class: com.ledger.jz.book.BookManageActivity.4
            /* JADX DEBUG: Method merged with bridge method: onChanged(Ljava/lang/Object;)V */
            public void onChanged(List<AccountBookEntity> list) {
                BookManageActivity.this.dismissContentLoading();
                BookManageActivity.this.updateList(list);
            }
        });
    }

    /* JADX DEBUG: Method merged with bridge method: initViewModel(Landroid/os/Bundle;)Lcom/ledger/base/activity/BaseViewModel; */
    public BookManageViewModel initViewModel(Bundle bundle) {
        return (BookManageViewModel) new ViewModelProvider(this).get(BookManageViewModel.class);
    }
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        da.e.b().i(this);
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v0, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    public boolean onCreateOptionsMenu(Menu menu) {
        if (((BookManageViewModel) getViewModel()).isHide()) {
            getMenuInflater().inflate(com.ledger.jz.R.menu.common_action_menu_search_view, menu);
        } else {
            getMenuInflater().inflate(com.ledger.jz.R.menu.activity_menu_book, menu);
        }
        SearchView searchView = (SearchView) menu.findItem(com.ledger.jz.R.id.action_search).getActionView();
        searchView.setMaxWidth(f1.b.m());
        searchView.setOnQueryTextListener(new SearchView.OnQueryTextListener() { // from class: com.ledger.jz.book.BookManageActivity.1
            /* JADX DEBUG: Multi-variable search result rejected for r0v1, resolved type: ViewModel */
            /* JADX DEBUG: Multi-variable search result rejected for r0v4, resolved type: ViewModel */
            /* JADX WARN: Multi-variable type inference failed */
            public boolean onQueryTextChange(String str) {
                ((BookManageViewModel) BookManageActivity.this.getViewModel()).getChildLiveData().setValue(((BookManageViewModel) BookManageActivity.this.getViewModel()).searchKeyword(str.trim()));
                return true;
            }
            public boolean onQueryTextSubmit(String str) {
                return false;
            }
        });
        return true;
    }
    public void onDestroy() {
        super.onDestroy();
        da.e.b().k(this);
    }

    /* JADX DEBUG: Multi-variable search result rejected for r1v1, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    @da.k(threadMode = ThreadMode.MAIN)
    public void onEventBookUpdate(e3.b bVar) {
        ((BookManageViewModel) getViewModel()).loadData();
    }

    @da.k(threadMode = ThreadMode.MAIN)
    public void onEventBookUpdate(e3.c cVar) {
        finish();
    }

    /* JADX DEBUG: Multi-variable search result rejected for r4v4, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    public boolean onOptionsItemSelected(@NonNull MenuItem menuItem) {
        if (menuItem.getItemId() == com.ledger.jz.R.id.action_show_hidden) {
            startActivity(create(this, true, ((BookManageViewModel) getViewModel()).isEditMode()));
            return true;
        }
        if (menuItem.getItemId() != com.ledger.jz.R.id.action_add) {
            return super.onOptionsItemSelected(menuItem);
        }
        startActivity(BookTemplateActivity.getIntentForCreate(getActivity(), null));
        return true;
    }
}
