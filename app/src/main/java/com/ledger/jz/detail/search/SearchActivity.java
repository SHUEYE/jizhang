// Modified for the free edition: billing flows removed; bookkeeping and backup retained.
package com.ledger.jz.detail.search;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.SimpleItemAnimator;
import com.ledger.base.activity.BaseApplication;
import com.ledger.base.adapter.GroupRecyclerAdapter;
import com.ledger.jz.databinding.DetailListHeaderBinding;
import com.ledger.jz.databinding.MainSearchActivityBinding;
import com.ledger.jz.detail.DetailCreateStarter;
import com.ledger.jz.detail.adapter.DetailMonthListAdapter;
import com.ledger.jz.detail.search.vm.DetailFilterModel;
import com.ledger.jz.detail.search.vm.SearchViewModel;
import com.ledger.jz.detail.selector.base.SelectDialogWrapActivity;
import com.ledger.jz.entity.DetailEntity;
import com.ledger.jz.entity.SearchHistoryEntity;
import com.ledger.jz.setting.lock.LockActivity;
import com.google.android.material.chip.Chip;
import java.util.Calendar;
import java.util.List;
import kotlin.collections.z;
import org.greenrobot.eventbus.ThreadMode;

/* JADX INFO: loaded from: classes3.dex */
public class SearchActivity extends SelectDialogWrapActivity<SearchViewModel> {
    public static final int REQUEST_FILTER = 0;
    public DetailMonthListAdapter mAdapter;
    public com.ledger.jz.detail.base.l mBatchUiHelper;
    public MainSearchActivityBinding mBinding;
    public DetailListHeaderBinding mHeaderBinding;
    public MenuItem mMenuItem;

    public void showItemEditDialog(DetailEntity detailEntity) {
        com.ledger.jz.account.vm.b.u(this, detailEntity, true, new b(this, detailEntity));
    }

    public static void start(Context context, long j3) {
        Intent intent = new Intent(context, (Class<?>) SearchActivity.class);
        intent.putExtra("init", j3);
        context.startActivity(intent);
    }

    public static void startForBatch(Context context, DetailFilterModel detailFilterModel, long j3) {
        Intent intent = new Intent(context, (Class<?>) SearchActivity.class);
        intent.putExtra("init2", detailFilterModel);
        intent.putExtra("init3", j3);
        context.startActivity(intent);
    }

    /* JADX DEBUG: Multi-variable search result rejected for r1v3, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r5v1, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r5v12, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r5v9, resolved type: ViewModel */
    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public void updateListView(List<com.ledger.jz.detail.vm.f> list) {
        if (list != null) {
            this.mBinding.tvTip.setVisibility(8);
            this.mBinding.layoutHistory.setVisibility(8);
            this.mBinding.layout.setVisibility(0);
            DetailMonthListAdapter detailMonthListAdapter = this.mAdapter;
            if (detailMonthListAdapter != null) {
                detailMonthListAdapter.updateData(list);
                return;
            }
            DetailMonthListAdapter detailMonthListAdapter2 = new DetailMonthListAdapter(this, list, ((SearchViewModel) getViewModel()).getSelectSet());
            this.mAdapter = detailMonthListAdapter2;
            detailMonthListAdapter2.setSelectMode(((SearchViewModel) getViewModel()).isBatchMode());
            this.mAdapter.setShowDate(true);
            this.mBinding.mainList.setAdapter(this.mAdapter);
            return;
        }
        this.mBinding.layout.setVisibility(8);
        if (((SearchViewModel) getViewModel()).isForRefundSearch()) {
            this.mBinding.tvTip.setVisibility(8);
            this.mBinding.layoutHistory.setVisibility(8);
            return;
        }
        List<SearchHistoryEntity> value = ((SearchViewModel) getViewModel()).getHistory().getValue();
        if (!k0.a.C(value)) {
            this.mBinding.layoutHistory.setVisibility(8);
            this.mBinding.tvTip.setVisibility(0);
            return;
        }
        this.mBinding.tvTip.setVisibility(8);
        this.mBinding.layoutHistory.setVisibility(0);
        this.mBinding.groupHistory.removeAllViews();
        for (SearchHistoryEntity searchHistoryEntity : value) {
            Chip chip = new Chip(getActivity());
            chip.setText(searchHistoryEntity.text);
            chip.setOnClickListener(new f(this, searchHistoryEntity, 2));
            chip.setOnLongClickListener(new c(this, searchHistoryEntity));
            this.mBinding.groupHistory.addView(chip);
        }
    }
    public void initContentView() {
        if (o1.a.f7875i && !o1.a.g) {
            ;
        }
        MainSearchActivityBinding mainSearchActivityBindingInflate = MainSearchActivityBinding.inflate(getLayoutInflater());
        this.mBinding = mainSearchActivityBindingInflate;
        setContentView(mainSearchActivityBindingInflate.getRoot());
        u2.b.b(0, this.mBinding.layoutEdit.getRoot());
        u2.b.b(f1.b.l(com.ledger.jz.R.dimen.has_batch_list_bottom_margin), this.mBinding.mainList);
    }

    /* JADX DEBUG: Method merged with bridge method: initView(Lcom/ledger/base/activity/BaseViewModel;)V */
    /* JADX DEBUG: Multi-variable search result rejected for r0v8, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    public void initView(SearchViewModel searchViewModel) {
        setSupportActionBar(this.mBinding.toolbar);
        this.mBinding.edt.addTextChangedListener(new d(this, searchViewModel));
        this.mBinding.edt.setOnEditorActionListener(new e(this, searchViewModel));
        this.mBinding.imgClear.setOnClickListener(new f(this, searchViewModel, 0));
        if (!((SearchViewModel) getViewModel()).isBatchMode()) {
            z.n(this.mBinding.edt, getActivity());
        }
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(this);
        MainSearchActivityBinding mainSearchActivityBinding = this.mBinding;
        mainSearchActivityBinding.mainList.setEmptyView(mainSearchActivityBinding.emptyView);
        this.mBinding.mainList.setLayoutManager(linearLayoutManager);
        this.mBinding.mainList.setHasFixedSize(true);
        this.mBinding.mainList.addItemDecoration(o1.a.f(this, 2.0f));
        ((SimpleItemAnimator) this.mBinding.mainList.getItemAnimator()).setSupportsChangeAnimations(false);
        DetailListHeaderBinding detailListHeaderBindingInflate = DetailListHeaderBinding.inflate(getLayoutInflater(), this.mBinding.mainList, false);
        this.mHeaderBinding = detailListHeaderBindingInflate;
        detailListHeaderBindingInflate.tvLeftValue.setTextColor(DetailEntity.q(this, 1, 0, false));
        this.mHeaderBinding.tvCenterValue.setTextColor(DetailEntity.q(this, 0, 0, false));
        this.mHeaderBinding.layoutSort.setVisibility(0);
        this.mHeaderBinding.tvCenterValue2.setVisibility(8);
        this.mHeaderBinding.tvLeftValue2.setVisibility(8);
        this.mHeaderBinding.tvRightValue2.setVisibility(8);
        com.ledger.jz.core.util.j.m(f1.b.j(BaseApplication.f1092a, 68.0f), this.mHeaderBinding.layoutCard);
        this.mHeaderBinding.tvListTitle.setText("");
        this.mHeaderBinding.tvSort.setText(searchViewModel.getSortText());
        this.mHeaderBinding.tvSort.setOnClickListener(new f(this, searchViewModel, 1));
        this.mBinding.mainList.addHeaderView(this.mHeaderBinding.getRoot());
        this.mBinding.mainList.setOnItemLongClickListener(new a(this));
        this.mBinding.mainList.setOnItemClickListener(new a(this));
        this.mBinding.tvClearHistory.setOnClickListener(new l(11, searchViewModel));
        com.ledger.jz.detail.base.l lVar = new com.ledger.jz.detail.base.l(this, this.mBinding.layoutEdit, searchViewModel, new a(this));
        this.mBatchUiHelper = lVar;
        lVar.a();
        searchViewModel.loadHistory();
    }

    /* JADX DEBUG: Method merged with bridge method: initViewModel(Landroid/os/Bundle;)Lcom/ledger/base/activity/BaseViewModel; */
    public SearchViewModel initViewModel(Bundle bundle) {
        final SearchViewModel searchViewModel = (SearchViewModel) new ViewModelProvider(this).get(SearchViewModel.class);
        searchViewModel.getLiveData().observe(this, new Observer<o3.f>() { // from class: com.ledger.jz.detail.search.SearchActivity.1
            /* JADX DEBUG: Method merged with bridge method: onChanged(Ljava/lang/Object;)V */
            /* JADX DEBUG: Multi-variable search result rejected for r1v5, resolved type: ViewModel */
            /* JADX WARN: Multi-variable type inference failed */
            public void onChanged(o3.f fVar) {
                if (fVar == null) {
                    SearchActivity.this.updateListView(null);
                    return;
                }
                SearchActivity.this.updateListView(fVar.f7898a);
                SearchActivity.this.mHeaderBinding.tvCenterValue.setText(com.ledger.jz.utils.b.e(fVar.f7899b));
                if (((SearchViewModel) SearchActivity.this.getViewModel()).isPreferentialMode()) {
                    SearchActivity.this.mHeaderBinding.tvLeftTitle.setText(com.ledger.jz.R.string.detail_create_preferential_title);
                    SearchActivity.this.mHeaderBinding.tvLeftValue.setText(com.ledger.jz.utils.b.e(fVar.d));
                    SearchActivity.this.mHeaderBinding.layoutRight.setVisibility(8);
                } else {
                    SearchActivity.this.mHeaderBinding.tvLeftTitle.setText(com.ledger.jz.R.string.income);
                    SearchActivity.this.mHeaderBinding.tvLeftValue.setText(com.ledger.jz.utils.b.e(fVar.c));
                    SearchActivity.this.mHeaderBinding.layoutRight.setVisibility(0);
                    SearchActivity.this.mHeaderBinding.tvRightValue.setText(com.ledger.jz.utils.b.e(fVar.c - fVar.f7899b));
                }
                SearchActivity.this.mHeaderBinding.tvSort.setText(searchViewModel.getSortText());
                if (k0.a.B(fVar.f7898a) && searchViewModel.isBatchMode()) {
                    SearchActivity.this.mBatchUiHelper.d(null);
                }
            }
        });
        searchViewModel.getHistory().observe(this, new Observer<List<SearchHistoryEntity>>() { // from class: com.ledger.jz.detail.search.SearchActivity.2
            /* JADX DEBUG: Method merged with bridge method: onChanged(Ljava/lang/Object;)V */
            public void onChanged(List<SearchHistoryEntity> list) {
                if (searchViewModel.getLiveData().getValue() == null) {
                    SearchActivity.this.updateListView(null);
                }
            }
        });
        return searchViewModel;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r2v1, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r2v3, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r3v4, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r3v9, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    public void onActivityResult(int i10, int i11, @Nullable Intent intent) {
        super.onActivityResult(i10, i11, intent);
        if (i11 == -1 && intent != null && i10 == 0) {
            ((SearchViewModel) getViewModel()).setFilterModel((DetailFilterModel) intent.getParcelableExtra("result"));
            ((SearchViewModel) getViewModel()).loadData();
            MenuItem menuItem = this.mMenuItem;
            if (menuItem != null) {
                menuItem.setIcon((((SearchViewModel) getViewModel()).getFilterModel() == null || ((SearchViewModel) getViewModel()).getFilterModel().l()) ? com.ledger.jz.R.drawable.ic_action_filter : com.ledger.jz.R.drawable.ic_action_filter_check);
            }
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v0, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r0v3, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    public boolean onBackPressedCompat() {
        if (((SearchViewModel) getViewModel()).isBatchMode()) {
            this.mBatchUiHelper.d(null);
            return true;
        }
        ((SearchViewModel) getViewModel()).addHistory(this.mBinding.edt.getText().toString().trim());
        return false;
    }
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        da.e.b().i(this);
    }
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(com.ledger.jz.R.menu.common_action_menu_filter, menu);
        this.mMenuItem = menu.findItem(com.ledger.jz.R.id.action_filter);
        return true;
    }
    public void onDestroy() {
        super.onDestroy();
        da.e.b().k(this);
    }

    /* JADX DEBUG: Multi-variable search result rejected for r2v2, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    @da.k(threadMode = ThreadMode.MAIN)
    public void onEventDetailUpdate(k3.g gVar) {
        if (gVar.f7173a == 4) {
            ((SearchViewModel) getViewModel()).selectNone();
            this.mBinding.layoutEdit.ckbAll.setChecked(false);
            this.mAdapter.notifyDataSetChanged();
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r1v11, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r1v8, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    public void onListItemClick(int i10) {
        if (this.mAdapter.getItemType(i10) != GroupRecyclerAdapter.ItemType.GROUP_TITLE) {
            com.ledger.base.adapter.j groupChildPosition = this.mAdapter.getGroupChildPosition(i10);
            DetailEntity detailEntity = (DetailEntity) this.mAdapter.getGroup(groupChildPosition.f1106a).f1093a.get(groupChildPosition.f1107b);
            if (!((SearchViewModel) getViewModel()).isBatchMode()) {
                DetailCreateStarter.startToEdit(getActivity(), detailEntity);
                return;
            } else {
                ((SearchViewModel) getViewModel()).selectItem(detailEntity);
                this.mAdapter.notifyItemChanged(i10);
                return;
            }
        }
        List list = this.mAdapter.getGroup(this.mAdapter.getGroupChildPosition(i10).f1106a).f1093a;
        if (k0.a.C(list)) {
            DetailEntity detailEntity2 = (DetailEntity) list.get(0);
            Calendar calendar = Calendar.getInstance();
            calendar.setTime(detailEntity2.time);
            Calendar calendar2 = Calendar.getInstance();
            calendar2.set(calendar.get(1), calendar.get(2), calendar.get(5));
            DetailCreateStarter.startToCreateNew(getActivity(), calendar2.getTimeInMillis());
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v0, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    public void onListItemLongClick(View view, int i10) {
        if (((SearchViewModel) getViewModel()).isBatchMode()) {
            view.performClick();
        } else if (this.mAdapter.getItemType(i10) != GroupRecyclerAdapter.ItemType.GROUP_TITLE) {
            com.ledger.base.adapter.j groupChildPosition = this.mAdapter.getGroupChildPosition(i10);
            showItemEditDialog((DetailEntity) this.mAdapter.getGroup(groupChildPosition.f1106a).f1093a.get(groupChildPosition.f1107b));
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r3v2, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r3v5, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    public boolean onOptionsItemSelected(@NonNull MenuItem menuItem) {
        if (menuItem.getItemId() != com.ledger.jz.R.id.action_filter) {
            return super.onOptionsItemSelected(menuItem);
        }
        if (((SearchViewModel) getViewModel()).isBatchMode()) {
            this.mBatchUiHelper.d(null);
        }
        z.h(this);
        startActivityForResult(SearchFilterActivity.create(this, ((SearchViewModel) getViewModel()).getFilterModel()), 0);
        return true;
    }
    public void onStart() {
        super.onStart();
        if (com.ledger.jz.core.state.l.t()) {
            LockActivity.start(getActivity(), false);
        }
    }
    public boolean useSystemActionBar() {
        return false;
    }
}
