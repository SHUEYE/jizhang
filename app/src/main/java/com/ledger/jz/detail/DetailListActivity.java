package com.ledger.jz.detail;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.animation.AnimationUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.SearchView;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.SimpleItemAnimator;
import com.ledger.base.activity.BaseApplication;
import com.ledger.base.widget.EmptySwipeRecyclerView;
import com.ledger.jz.chart.ChartListActivity;
import com.ledger.jz.databinding.DetailListActivityBinding;
import com.ledger.jz.databinding.DetailListHeaderBinding;
import com.ledger.jz.databinding.WidgetDateTitleBottomLayoutBinding;
import com.ledger.jz.detail.adapter.DetailMonthListAdapter;
import com.ledger.jz.detail.adapter.DetailYearListAdapter;
import com.ledger.jz.detail.search.SearchActivity;
import com.ledger.jz.detail.selector.base.SelectDialogWrapLoadingActivity;
import com.ledger.jz.detail.vm.DetailListViewModel;
import com.ledger.jz.detail.vm.DetailQueryModel;
import com.ledger.jz.entity.DetailEntity;
import com.ledger.jz.widget.datepicker.DetailDatePickerDialog;
import java.util.List;
import org.greenrobot.eventbus.ThreadMode;

/* JADX INFO: loaded from: classes3.dex */
public class DetailListActivity extends SelectDialogWrapLoadingActivity<DetailListViewModel> {
    public com.ledger.jz.detail.base.l mBatchUiHelper;
    public DetailListActivityBinding mBinding;
    public DetailListHeaderBinding mHeaderBinding;
    public DetailMonthListAdapter mMonthAdapter;
    public SearchView mSearchView;
    public WidgetDateTitleBottomLayoutBinding mTimeBinding;
    public final x3.d mVoiceRecordHelper = new x3.d();
    public DetailYearListAdapter mYearAdapter;

    /* JADX DEBUG: Multi-variable search result rejected for r0v0, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: ViewModel */
    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public void onClickTimePicker() {
        DetailDatePickerDialog.show(this, ((DetailListViewModel) getViewModel()).getDateType(), ((DetailListViewModel) getViewModel()).getStartDate(), ((DetailListViewModel) getViewModel()).getEndDate());
    }

    public static void start(Context context) {
        if(context instanceof com.ledger.jz.main.MainActivity){com.ledger.jz.main.MainActivity main=(com.ledger.jz.main.MainActivity)context;main.mBinding.viewpager.setCurrentItem(com.ledger.jz.ui.UiNavigation.pageIndex(main,"bills"),false);return;}
        context.startActivity(new Intent(context, (Class<?>) DetailListActivity.class));
    }

    public static void start(Context context, DetailQueryModel detailQueryModel) {
        Intent intent = new Intent(context, (Class<?>) DetailListActivity.class);
        intent.putExtra("init", detailQueryModel);
        context.startActivity(intent);
    }

    /* JADX DEBUG: Multi-variable search result rejected for r14v10, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r14v12, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r14v4, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r14v6, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r14v8, resolved type: ViewModel */
    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public void startChart(int i10) {
        int i11;
        if (i10 == 0) {
            i11 = com.ledger.jz.R.string.chart_type_speeding_item;
        } else {
            i11 = i10 == 1 ? com.ledger.jz.R.string.chart_type_income : com.ledger.jz.R.string.chart_type_balance_day;
        }
        ChartListActivity.start(this, i11, ((DetailListViewModel) getViewModel()).isYearDate(), null, ((DetailListViewModel) getViewModel()).getStartDate(), ((DetailListViewModel) getViewModel()).getEndDate(), ((DetailListViewModel) getViewModel()).isCustomDate(), true, ((DetailListViewModel) getViewModel()).getSearchModel().H, 5, -1L, null);
    }

    public static void startForBatch(Context context, long j3) {
        Intent intent = new Intent(context, (Class<?>) DetailListActivity.class);
        intent.putExtra("init2", j3);
        context.startActivity(intent);
    }
    public void initContentView() {
        DetailListActivityBinding detailListActivityBindingInflate = DetailListActivityBinding.inflate(getLayoutInflater());
        this.mBinding = detailListActivityBindingInflate;
        setContentView(detailListActivityBindingInflate.getRoot());
    }

    public void initListHeader(EmptySwipeRecyclerView emptySwipeRecyclerView) {
    }

    /* JADX DEBUG: Method merged with bridge method: initView(Lcom/ledger/base/activity/BaseViewModel;)V */
    public void initView(DetailListViewModel detailListViewModel) {
        setSupportActionBar(this.mBinding.toolbar);
        WidgetDateTitleBottomLayoutBinding widgetDateTitleBottomLayoutBinding = this.mBinding.layoutTime;
        this.mTimeBinding = widgetDateTitleBottomLayoutBinding;
        new com.ledger.jz.setting.export.p(widgetDateTitleBottomLayoutBinding);
        if (detailListViewModel.getSearchModel().c) {
            setTitle(detailListViewModel.getDate(true));
            this.mTimeBinding.tvTitle.setText(detailListViewModel.getDate(false));
            this.mTimeBinding.tvTitle.setOnClickListener(new e0(this, 3));
            this.mTimeBinding.imgLeft.setOnClickListener(new h0(this, detailListViewModel, 0));
            this.mTimeBinding.imgRight.setOnClickListener(new h0(this, detailListViewModel, 1));
            u2.b.a(f1.b.l(com.ledger.jz.R.dimen.detail_date_picker_bottom_height), this.mBinding.layoutEdit.getRoot());
        } else {
            this.mTimeBinding.getRoot().setVisibility(8);
            setTitle(detailListViewModel.getTitle());
            u2.b.b(0, this.mBinding.layoutEdit.getRoot());
            u2.b.b(f1.b.l(com.ledger.jz.R.dimen.has_batch_list_bottom_margin), this.mBinding.rvList);
        }
        w3.a.a(this.mBinding.fab);
        if (detailListViewModel.getSearchModel().f1546e) {
            this.mBinding.fab.setVisibility(0);
            if (detailListViewModel.getSearchModel().c) {
                u2.b.a(f1.b.j(BaseApplication.f1092a, 88.0f), this.mBinding.fab);
            } else {
                u2.b.a(f1.b.j(BaseApplication.f1092a, 16.0f), this.mBinding.fab);
            }
            this.mBinding.fab.setOnClickListener(new e0(this, 4));
        } else {
            this.mBinding.fab.setVisibility(8);
        }
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(this);
        ((SimpleItemAnimator) this.mBinding.rvList.getItemAnimator()).setSupportsChangeAnimations(false);
        this.mBinding.emptyView.setText(detailListViewModel.getSearchModel().f1545b);
        DetailListActivityBinding detailListActivityBinding = this.mBinding;
        detailListActivityBinding.rvList.setEmptyView(detailListActivityBinding.emptyLayout);
        this.mBinding.rvList.setEmptyListener(new i(1, this));
        this.mBinding.rvList.setHasFixedSize(true);
        this.mBinding.rvList.setLayoutManager(linearLayoutManager);
        this.mBinding.rvList.addItemDecoration(o1.a.f(this, 2.0f));
        this.mBinding.rvList.setOnItemLongClickListener(new i0(this, detailListViewModel));
        this.mBinding.rvList.setOnItemClickListener(new j0(this, detailListViewModel));
        initListHeader(this.mBinding.rvList);
        if (!detailListViewModel.getSearchModel().f1564y) {
            DetailListHeaderBinding detailListHeaderBindingInflate = DetailListHeaderBinding.inflate(getLayoutInflater(), this.mBinding.rvList, false);
            this.mHeaderBinding = detailListHeaderBindingInflate;
            detailListHeaderBindingInflate.tvLeftValue.setTextColor(DetailEntity.q(this, 1, 0, false));
            this.mHeaderBinding.tvCenterValue.setTextColor(DetailEntity.q(this, 0, 0, false));
            if (detailListViewModel.getSearchModel().d) {
                this.mHeaderBinding.layoutCard.setVisibility(0);
                if (detailListViewModel.isTopCardClickable()) {
                    this.mHeaderBinding.layoutLeft.setOnClickListener(new e0(this, 0));
                    this.mHeaderBinding.layoutCenter.setOnClickListener(new e0(this, 1));
                    this.mHeaderBinding.layoutRight.setOnClickListener(new e0(this, 2));
                }
            } else {
                this.mHeaderBinding.layoutCard.setVisibility(8);
            }
            if (detailListViewModel.getSearchModel().g) {
                this.mHeaderBinding.layoutSort.setVisibility(0);
                this.mHeaderBinding.tvSort.setText(detailListViewModel.getSortText());
                this.mHeaderBinding.tvSort.setOnClickListener(new h0(this, detailListViewModel, 2));
            } else {
                this.mHeaderBinding.layoutSort.setVisibility(8);
            }
            this.mBinding.rvList.addHeaderView(this.mHeaderBinding.getRoot());
        }
        this.mVoiceRecordHelper.d(this, this.mBinding.fab);
        com.ledger.jz.detail.base.l lVar = new com.ledger.jz.detail.base.l(this, this.mBinding.layoutEdit, detailListViewModel, new g0(3, this, detailListViewModel));
        this.mBatchUiHelper = lVar;
        lVar.a();
        com.ledger.jz.ui.UiLayouts.bills(this);
    }

    /* JADX DEBUG: Method merged with bridge method: initViewModel(Landroid/os/Bundle;)Lcom/ledger/base/activity/BaseViewModel; */
    public DetailListViewModel initViewModel(Bundle bundle) {
        DetailListViewModel detailListViewModel = (DetailListViewModel) new ViewModelProvider(this).get(DetailListViewModel.class);
        detailListViewModel.getGroupList().observe(this, new Observer<List<com.ledger.jz.detail.vm.f>>() { // from class: com.ledger.jz.detail.DetailListActivity.2
            /* JADX DEBUG: Method merged with bridge method: onChanged(Ljava/lang/Object;)V */
            public void onChanged(List<com.ledger.jz.detail.vm.f> list) {
                DetailListActivity.this.dismissContentLoading();
                DetailListActivity.this.updateListView(list);
                DetailListActivity detailListActivity = DetailListActivity.this;
                if (detailListActivity.mHeaderBinding != null) {
                    detailListActivity.updateHeaderView();
                }
            }
        });
        return detailListViewModel;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v0, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    public boolean onBackPressedCompat() {
        if (!((DetailListViewModel) getViewModel()).isBatchMode()) {
            return false;
        }
        this.mBatchUiHelper.d(null);
        return true;
    }
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        da.e.b().i(this);
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v0, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    public boolean onCreateOptionsMenu(Menu menu) {
        if (!((DetailListViewModel) getViewModel()).getSearchModel().f1547f) {
            return true;
        }
        getMenuInflater().inflate(com.ledger.jz.R.menu.activity_menu_detail_list, menu);
        SearchView searchView = (SearchView) menu.findItem(com.ledger.jz.R.id.action_search).getActionView();
        this.mSearchView = searchView;
        searchView.setMaxWidth(f1.b.m());
        this.mSearchView.setOnQueryTextListener(new SearchView.OnQueryTextListener() { // from class: com.ledger.jz.detail.DetailListActivity.1
            /* JADX DEBUG: Multi-variable search result rejected for r0v1, resolved type: ViewModel */
            /* JADX WARN: Multi-variable type inference failed */
            public boolean onQueryTextChange(String str) {
                ((DetailListViewModel) DetailListActivity.this.getViewModel()).setKeyWord(str);
                return true;
            }
            public boolean onQueryTextSubmit(String str) {
                return false;
            }
        });
        if (showSearchAll()) {
            return true;
        }
        menu.findItem(com.ledger.jz.R.id.action_search_all).setVisible(false);
        return true;
    }
    public void onDestroy() {
        super.onDestroy();
        da.e.b().k(this);
        this.mVoiceRecordHelper.e();
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v4, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    @da.k(threadMode = ThreadMode.MAIN)
    public void onEventDateUpdate(com.ledger.jz.widget.datepicker.h hVar) {
        this.mTimeBinding.imgLeft.setVisibility(hVar.f2469e ? 8 : 0);
        this.mTimeBinding.imgRight.setVisibility(hVar.f2469e ? 8 : 0);
        DetailListViewModel detailListViewModel = (DetailListViewModel) getViewModel();
        detailListViewModel.setStartDate(hVar.f2467a);
        detailListViewModel.setEndDate(hVar.f2468b);
        detailListViewModel.setCustomDate(hVar.d);
        detailListViewModel.setYearDate(hVar.c);
        detailListViewModel.setResetAdapter(true);
        this.mTimeBinding.tvTitle.setText(detailListViewModel.getDate(false));
        setTitle(detailListViewModel.getDate(true));
        detailListViewModel.loadData();
        showContentLoading();
    }

    /* JADX DEBUG: Multi-variable search result rejected for r2v2, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    @da.k(threadMode = ThreadMode.MAIN)
    public void onEventDetailTypeRename(k3.f fVar) {
        if (fVar.f7172a == 1) {
            ((DetailListViewModel) getViewModel()).loadData();
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r2v2, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r2v4, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    @da.k(threadMode = ThreadMode.MAIN)
    public void onEventDetailUpdate(k3.g gVar) {
        if (gVar.f7173a == 4) {
            ((DetailListViewModel) getViewModel()).selectNone();
            this.mBinding.layoutEdit.ckbAll.setChecked(false);
        }
        ((DetailListViewModel) getViewModel()).loadData();
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v0, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    public void onHideBatch() {
        if (((DetailListViewModel) getViewModel()).getSearchModel().f1546e) {
            this.mBinding.fab.setVisibility(0);
            this.mBinding.fab.startAnimation(AnimationUtils.loadAnimation(getActivity(), n2.a.anim_scale_in));
        }
    }
    public boolean onOptionsItemSelected(@NonNull MenuItem menuItem) {
        if (menuItem.getItemId() != com.ledger.jz.R.id.action_search_all) {
            return super.onOptionsItemSelected(menuItem);
        }
        startActivity(new Intent(getActivity(), (Class<?>) SearchActivity.class));
        return true;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v0, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    public void onShowBatch(boolean z4) {
        if (((DetailListViewModel) getViewModel()).getSearchModel().f1546e) {
            this.mBinding.fab.setVisibility(8);
            if (z4) {
                this.mBinding.fab.startAnimation(AnimationUtils.loadAnimation(getActivity(), n2.a.anim_scale_out));
            }
        }
    }
    public void onStart() {
        super.onStart();
        kotlin.reflect.w.z(this);
    }
    public void onStop() {
        super.onStop();
        this.mVoiceRecordHelper.f();
    }

    public void showItemEditDialog(DetailEntity detailEntity) {
        com.ledger.jz.account.vm.b.u(this, detailEntity, true, new g0(0, this, detailEntity));
    }

    public boolean showSearchAll() {
        return true;
    }

    public void startEdit(DetailEntity detailEntity) {
        DetailCreateStarter.startToEdit(getActivity(), detailEntity);
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v0, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r1v6, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    public void updateHeaderView() {
        DetailListViewModel detailListViewModel = (DetailListViewModel) getViewModel();
        this.mHeaderBinding.tvSort.setText(detailListViewModel.getSortText());
        this.mHeaderBinding.tvCenterValue.setText(com.ledger.jz.utils.b.e(detailListViewModel.getSumSpeeding()));
        this.mHeaderBinding.tvCenterValue2.setText(detailListViewModel.getAvgSpeeding());
        if (((DetailListViewModel) getViewModel()).isPreferentialMode()) {
            this.mHeaderBinding.tvLeftTitle.setText(com.ledger.jz.R.string.detail_create_preferential_title);
            this.mHeaderBinding.tvLeftValue.setText(com.ledger.jz.utils.b.e(detailListViewModel.getSumPreferential()));
            this.mHeaderBinding.tvLeftValue2.setText(detailListViewModel.getAvgPreferential());
            this.mHeaderBinding.layoutRight.setVisibility(8);
        } else {
            this.mHeaderBinding.tvLeftTitle.setText(com.ledger.jz.R.string.income);
            this.mHeaderBinding.tvLeftValue.setText(com.ledger.jz.utils.b.e(detailListViewModel.getSumIncome()));
            this.mHeaderBinding.tvLeftValue2.setText(detailListViewModel.getAvgIncome());
            this.mHeaderBinding.layoutRight.setVisibility(0);
            this.mHeaderBinding.tvRightValue.setText(com.ledger.jz.utils.b.e(detailListViewModel.getSumIncome() - detailListViewModel.getSumSpeeding()));
            this.mHeaderBinding.tvRightValue2.setText(detailListViewModel.getAvgBalance());
        }
        if (detailListViewModel.needShowAvg()) {
            this.mHeaderBinding.tvLeftValue2.setVisibility(0);
            this.mHeaderBinding.tvCenterValue2.setVisibility(0);
            this.mHeaderBinding.tvRightValue2.setVisibility(0);
            com.ledger.jz.core.util.j.m(f1.b.j(BaseApplication.f1092a, 96.0f), this.mHeaderBinding.layoutCard);
            return;
        }
        this.mHeaderBinding.tvLeftValue2.setVisibility(8);
        this.mHeaderBinding.tvCenterValue2.setVisibility(8);
        this.mHeaderBinding.tvRightValue2.setVisibility(8);
        com.ledger.jz.core.util.j.m(f1.b.j(BaseApplication.f1092a, 68.0f), this.mHeaderBinding.layoutCard);
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v0, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r1v3, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r2v1, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r3v0, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r3v3, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r5v1, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r5v7, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    public void updateListView(List<com.ledger.jz.detail.vm.f> list) {
        DetailListViewModel detailListViewModel = (DetailListViewModel) getViewModel();
        if (detailListViewModel.isYearDate()) {
            if (this.mYearAdapter == null || !detailListViewModel.isCurrentShowYearData() || detailListViewModel.isResetAdapter()) {
                detailListViewModel.setResetAdapter(false);
                DetailYearListAdapter detailYearListAdapter = new DetailYearListAdapter(this, list, ((DetailListViewModel) getViewModel()).getSelectSet());
                this.mYearAdapter = detailYearListAdapter;
                detailYearListAdapter.setSelectMode(((DetailListViewModel) getViewModel()).isBatchMode());
                this.mBinding.rvList.setAdapter(this.mYearAdapter);
                this.mYearAdapter.expandFirstParent();
            } else {
                this.mYearAdapter.updateData(list);
            }
            detailListViewModel.setCurrentShowYearData(true);
            return;
        }
        if (this.mMonthAdapter == null || detailListViewModel.isCurrentShowYearData() || detailListViewModel.isResetAdapter()) {
            detailListViewModel.setResetAdapter(false);
            DetailMonthListAdapter detailMonthListAdapter = new DetailMonthListAdapter(this, list, ((DetailListViewModel) getViewModel()).getSelectSet());
            this.mMonthAdapter = detailMonthListAdapter;
            detailMonthListAdapter.setSelectMode(((DetailListViewModel) getViewModel()).isBatchMode());
            this.mMonthAdapter.setShowDate(((DetailListViewModel) getViewModel()).showItemDate());
            this.mBinding.rvList.setAdapter(this.mMonthAdapter);
        } else {
            this.mMonthAdapter.setShowDate(((DetailListViewModel) getViewModel()).showItemDate());
            this.mMonthAdapter.updateData(list);
        }
        detailListViewModel.setCurrentShowYearData(false);
    }
    @Override public void setTitle(CharSequence title){super.setTitle(getIntent()!=null&&getIntent().getBooleanExtra("UI_BILLS_TAB",false)?"账单":title);}
    public boolean useSystemActionBar() {
        return false;
    }
}
