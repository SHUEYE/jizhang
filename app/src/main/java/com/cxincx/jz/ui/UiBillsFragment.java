package com.cxincx.jz.ui;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.*;
import android.widget.LinearLayout;
import androidx.annotation.*;
import androidx.appcompat.widget.SearchView;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.SimpleItemAnimator;
import com.cxincx.jz.R;
import com.cxincx.base.activity.BaseApplication;
import com.cxincx.base.adapter.GroupRecyclerAdapter;
import com.cxincx.jz.base.XxFragment;
import com.cxincx.jz.databinding.*;
import com.cxincx.jz.detail.*;
import com.cxincx.jz.detail.adapter.*;
import com.cxincx.jz.detail.vm.*;
import com.cxincx.jz.detail.selector.BookSelectDialog;
import com.cxincx.jz.detail.search.SearchActivity;
import com.cxincx.jz.entity.DetailEntity;
import com.cxincx.jz.main.MainActivity;
import com.cxincx.jz.widget.datepicker.DetailDatePickerDialog;
import java.util.*;
import org.greenrobot.eventbus.ThreadMode;

/** A persistent main-pager page. No Activity/window is created for a root bill tab click. */
public final class UiBillsFragment extends XxFragment<UiBillsViewModel> {
 public DetailListActivityBinding mBinding;
 public DetailListHeaderBinding mHeaderBinding;
 public DetailMonthListAdapter mMonthAdapter;
 public DetailYearListAdapter mYearAdapter;
 public WidgetDateTitleBottomLayoutBinding mTimeBinding;
 private SearchView search;
 private android.widget.TextView bookSubtitle;
 private com.cxincx.jz.detail.base.l batch;
 private BookSelectDialog selectDialog;
 private final x3.d voice=new x3.d();
 private final Handler handler=new Handler(Looper.getMainLooper());
 private final Runnable refresh=()->{if(mBinding!=null&&getViewModel()!=null)getViewModel().loadData();};
 @Override public View inflateLayoutView(@NonNull LayoutInflater inflater,@Nullable ViewGroup parent){mBinding=DetailListActivityBinding.inflate(inflater,parent,false);return mBinding.getRoot();}
 @Override public UiBillsViewModel initViewModel(){return new ViewModelProvider(this).get(UiBillsViewModel.class);}
 @Override public boolean isLazyLoad(){return true;}
 @Override public void lazyLoad(){if(mCanLazyLoad&&getUserVisibleHint()&&getViewModel()!=null){mCanLazyLoad=false;if(getViewModel().getGroupList().getValue()==null)getViewModel().loadData();}}
 @Override public void initView(View view,UiBillsViewModel vm){
  mBinding.toolbar.setTitle(null);mBinding.toolbar.setNavigationIcon(R.drawable.ic_action_menu);mBinding.toolbar.setNavigationOnClickListener(v->((MainActivity)requireActivity()).mBinding.drawerLayout.openDrawer(android.view.Gravity.START));
  mTimeBinding=mBinding.layoutTime;new com.cxincx.jz.setting.export.p(mTimeBinding);bookSubtitle=UiBillHeader.install(requireContext(),mBinding.toolbar,mTimeBinding,com.cxincx.jz.core.state.d.s().a().name);
  mTimeBinding.tvTitle.setText(UiBillHeader.monthLabel(vm,requireContext()));mTimeBinding.tvTitle.setContentDescription("选择月份或日期范围："+vm.getDate(true));mTimeBinding.tvTitle.setOnClickListener(v->DetailDatePickerDialog.show(requireContext(),vm.getDateType(),vm.getStartDate(),vm.getEndDate()));mTimeBinding.imgLeft.setOnClickListener(v->changeMonth(-1));mTimeBinding.imgRight.setOnClickListener(v->changeMonth(1));
  mBinding.rvList.setLayoutManager(new LinearLayoutManager(requireContext()));((SimpleItemAnimator)mBinding.rvList.getItemAnimator()).setSupportsChangeAnimations(false);mBinding.rvList.setHasFixedSize(true);mBinding.rvList.setEmptyView(mBinding.emptyLayout);mBinding.emptyView.setText(R.string.detail_empty_tip);mBinding.rvList.addItemDecoration(o1.a.f(requireContext(),2f));mBinding.rvList.setPadding(0,0,0,UiThemes.dp(requireContext(),8));
  mHeaderBinding=DetailListHeaderBinding.inflate(getLayoutInflater(),mBinding.rvList,false);mHeaderBinding.layoutCard.setVisibility(View.VISIBLE);mHeaderBinding.layoutSort.setVisibility(View.VISIBLE);mHeaderBinding.tvLeftValue.setTextColor(DetailEntity.q(requireContext(),1,0,false));mHeaderBinding.tvCenterValue.setTextColor(DetailEntity.q(requireContext(),0,0,false));mHeaderBinding.layoutLeft.setOnClickListener(v->startChart(1));mHeaderBinding.layoutCenter.setOnClickListener(v->startChart(0));mHeaderBinding.layoutRight.setOnClickListener(v->startChart(2));mHeaderBinding.tvSort.setOnClickListener(v->com.cxincx.jz.widget.dialog.d.q(v,getResources().getStringArray(R.array.detail_list_sort),5,(dialog,which)->vm.setSortByAmount(which)));mBinding.rvList.addHeaderView(mHeaderBinding.getRoot());
  mBinding.rvList.setOnItemClickListener((position,item)->click(position,item,false));mBinding.rvList.setOnItemLongClickListener((position,item)->click(position,item,true));
  mBinding.fab.setOnClickListener(v->DetailCreateStarter.startToCreateNew(requireActivity()));ViewGroup.MarginLayoutParams lp=(ViewGroup.MarginLayoutParams)mBinding.fab.getLayoutParams();lp.bottomMargin=UiThemes.dp(requireContext(),16);mBinding.fab.setLayoutParams(lp);voice.d((MainActivity)requireActivity(),mBinding.fab);if(UiThemes.topNavigation(requireContext())||UiTabBar.floating(requireContext()))mBinding.fab.setVisibility(View.GONE);
  batch=new com.cxincx.jz.detail.base.l((MainActivity)requireActivity(),mBinding.layoutEdit,vm,new com.cxincx.jz.detail.base.k(){public void a(boolean animate){mBinding.fab.setVisibility(View.GONE);}public void f(){if(!UiThemes.topNavigation(requireContext())&&!UiTabBar.floating(requireContext()))mBinding.fab.setVisibility(View.VISIBLE);}public void h(boolean enabled){if(mMonthAdapter!=null){mMonthAdapter.setSelectMode(enabled);mMonthAdapter.notifyDataSetChanged();}if(mYearAdapter!=null){mYearAdapter.setSelectMode(enabled);mYearAdapter.notifyDataSetChanged();}}public void k(BookSelectDialog dialog){selectDialog=dialog;}},getViewLifecycleOwner());batch.a();
  mBinding.toolbar.inflateMenu(R.menu.activity_menu_detail_list);search=(SearchView)mBinding.toolbar.getMenu().findItem(R.id.action_search).getActionView();search.setMaxWidth(f1.b.m());search.setOnQueryTextListener(new SearchView.OnQueryTextListener(){public boolean onQueryTextChange(String value){vm.setKeyWord(value);return true;}public boolean onQueryTextSubmit(String value){return false;}});mBinding.toolbar.setOnMenuItemClickListener(item->{if(item.getItemId()==R.id.action_search_all){startActivity(new Intent(requireContext(),SearchActivity.class));return true;}return false;});
  view.setTag(R.id.ui_nav_host,"bills");UiThemes.polish(view);view.setBackgroundColor(UiThemes.palette(requireContext()).bg);mBinding.appBarLayout.setFitsSystemWindows(false);styleHeader();
  vm.getGroupList().observe(getViewLifecycleOwner(),data->{if(mBinding==null)return;updateListView(data);updateHeaderView();styleHeader();});
 }
 private void styleHeader(){if(mHeaderBinding==null)return;UiThemes.Palette colors=UiThemes.palette(requireContext());if(colors.imported!=null){mHeaderBinding.tvLeftValue.setTextColor(getViewModel().isPreferentialMode()?colors.ink:colors.income);mHeaderBinding.tvCenterValue.setTextColor(colors.expense);mHeaderBinding.tvRightValue.setTextColor(colors.ink);}mHeaderBinding.layoutCard.setMinimumHeight(UiThemes.dp(requireContext(),76));ViewGroup.LayoutParams lp=mHeaderBinding.layoutCard.getLayoutParams();lp.height=-2;mHeaderBinding.layoutCard.setLayoutParams(lp);for(android.widget.TextView v:new android.widget.TextView[]{mHeaderBinding.tvLeftTitle,mHeaderBinding.tvCenterTitle,mHeaderBinding.tvRightTitle})v.setTextSize(11);for(android.widget.TextView v:new android.widget.TextView[]{mHeaderBinding.tvLeftValue,mHeaderBinding.tvCenterValue,mHeaderBinding.tvRightValue})v.setTextSize(15);}
 private void changeMonth(int step){getViewModel().updateDate(step);mTimeBinding.tvTitle.setText(UiBillHeader.monthLabel(getViewModel(),requireContext()));mTimeBinding.tvTitle.setContentDescription("选择月份或日期范围："+getViewModel().getDate(true));}
 private boolean current(){return mBinding!=null&&getActivity()!=null&&"bills".equals(UiNavigation.currentPage((MainActivity)getActivity()))&&getActivity().getLifecycle().getCurrentState().isAtLeast(androidx.lifecycle.Lifecycle.State.RESUMED);}
 private void scheduleRefresh(){if(getViewModel()==null||getViewModel().getGroupList().getValue()==null)return;handler.removeCallbacks(refresh);handler.postDelayed(refresh,80);}
 @Override public void onCreate(@Nullable Bundle state){super.onCreate(state);da.e.b().i(this);}
 @Override public void onDestroyView(){handler.removeCallbacks(refresh);if(selectDialog!=null)selectDialog.dismiss();selectDialog=null;voice.e();mMonthAdapter=null;mYearAdapter=null;mHeaderBinding=null;mBinding=null;super.onDestroyView();}
 @Override public void onDestroy(){da.e.b().k(this);super.onDestroy();}
 @Override public void onStart(){super.onStart();if(selectDialog!=null&&selectDialog.isShowing())selectDialog.refreshData();}
 @Override public void onStop(){voice.f();super.onStop();}
 @Override public boolean onBackPressed(){if(!getUserVisibleHint()||mBinding==null)return false;if(getViewModel().isBatchMode()){batch.d(null);return true;}if(search!=null&&!search.isIconified()){mBinding.toolbar.getMenu().findItem(R.id.action_search).collapseActionView();search.setQuery("",false);search.clearFocus();search.setIconified(true);return true;}return false;}
 @da.k(threadMode=ThreadMode.MAIN) public void dateChanged(com.cxincx.jz.widget.datepicker.h event){if(!current())return;UiBillsViewModel vm=getViewModel();mTimeBinding.imgLeft.setVisibility(event.f2469e?View.GONE:View.VISIBLE);mTimeBinding.imgRight.setVisibility(event.f2469e?View.GONE:View.VISIBLE);vm.setStartDate(event.f2467a);vm.setEndDate(event.f2468b);vm.setCustomDate(event.d);vm.setYearDate(event.c);vm.setResetAdapter(true);mTimeBinding.tvTitle.setText(UiBillHeader.monthLabel(vm,requireContext()));mTimeBinding.tvTitle.setContentDescription("选择月份或日期范围："+vm.getDate(true));vm.loadData();}
 @da.k(threadMode=ThreadMode.MAIN) public void detailChanged(k3.g event){if(mBinding!=null&&event.f7173a==4){getViewModel().selectNone();mBinding.layoutEdit.ckbAll.setChecked(false);}scheduleRefresh();}
 @da.k(threadMode=ThreadMode.MAIN) public void typeChanged(k3.f event){if(event.f7172a==1)scheduleRefresh();}
 @da.k(threadMode=ThreadMode.MAIN) public void bookChanged(e3.c event){if(bookSubtitle!=null)bookSubtitle.setText("账单 · "+com.cxincx.jz.core.state.d.s().a().name);scheduleRefresh();}
 private void click(int position,View view,boolean longClick){UiBillsViewModel vm=getViewModel();DetailEntity detail=null;if(vm.isYearDate()){if(mYearAdapter==null)return;if(mYearAdapter.isParentItem(position)){if(!longClick)mYearAdapter.handleOnClickParent(position);else view.performClick();return;}int group=mYearAdapter.getParentItemPosition(position);detail=(DetailEntity)((com.cxincx.jz.detail.vm.f)mYearAdapter.getGroupList().get(group)).f1093a.get(mYearAdapter.getChildItemPosition(position));}else{if(mMonthAdapter==null)return;com.cxincx.base.adapter.j at=mMonthAdapter.getGroupChildPosition(position);if(mMonthAdapter.getItemType(position)==GroupRecyclerAdapter.ItemType.GROUP_TITLE){if(!longClick&&!vm.isSortByAmount()&&!vm.isBatchMode()){List<DetailEntity> records=mMonthAdapter.getGroup(at.f1106a).f1093a;if(!records.isEmpty())DetailCreateStarter.startToCreateNew(requireActivity(),records.get(0).time.getTime());}return;}detail=(DetailEntity)mMonthAdapter.getGroup(at.f1106a).f1093a.get(at.f1107b);}
  final DetailEntity selected=detail;if(vm.isBatchMode()){vm.selectItem(detail);if(vm.isYearDate())mYearAdapter.notifyItemChanged(position);else mMonthAdapter.notifyItemChanged(position);}else if(longClick){com.cxincx.jz.account.vm.b.u((MainActivity)requireActivity(),detail,true,new com.cxincx.jz.detail.widget.s(){public void j(){batch.d(selected);}public void onDelete(){vm.deleteEntity(selected);}});}else DetailCreateStarter.startToEdit(requireActivity(),detail);
 }
 private void startChart(int type){UiBillsViewModel vm=getViewModel();int title=type==0?R.string.chart_type_speeding_item:type==1?R.string.chart_type_income:R.string.chart_type_balance_day;com.cxincx.jz.chart.ChartListActivity.start(requireContext(),title,vm.isYearDate(),null,vm.getStartDate(),vm.getEndDate(),vm.isCustomDate(),true,vm.getSearchModel().H,5,-1L,null);}
    public void updateHeaderView() {
        DetailListViewModel detailListViewModel = (DetailListViewModel) getViewModel();
        this.mHeaderBinding.tvSort.setText(detailListViewModel.getSortText());
        this.mHeaderBinding.tvCenterValue.setText(com.cxincx.jz.utils.b.e(detailListViewModel.getSumSpeeding()));
        this.mHeaderBinding.tvCenterValue2.setText(detailListViewModel.getAvgSpeeding());
        if (((DetailListViewModel) getViewModel()).isPreferentialMode()) {
            this.mHeaderBinding.tvLeftTitle.setText(com.cxincx.jz.R.string.detail_create_preferential_title);
            this.mHeaderBinding.tvLeftValue.setText(com.cxincx.jz.utils.b.e(detailListViewModel.getSumPreferential()));
            this.mHeaderBinding.tvLeftValue2.setText(detailListViewModel.getAvgPreferential());
            this.mHeaderBinding.layoutRight.setVisibility(8);
        } else {
            this.mHeaderBinding.tvLeftTitle.setText(com.cxincx.jz.R.string.income);
            this.mHeaderBinding.tvLeftValue.setText(com.cxincx.jz.utils.b.e(detailListViewModel.getSumIncome()));
            this.mHeaderBinding.tvLeftValue2.setText(detailListViewModel.getAvgIncome());
            this.mHeaderBinding.layoutRight.setVisibility(0);
            this.mHeaderBinding.tvRightValue.setText(com.cxincx.jz.utils.b.e(detailListViewModel.getSumIncome() - detailListViewModel.getSumSpeeding()));
            this.mHeaderBinding.tvRightValue2.setText(detailListViewModel.getAvgBalance());
        }
        if (detailListViewModel.needShowAvg() && (UiThemes.imported(requireContext())==null||UiThemes.imported(requireContext()).page("bills").get("showDailyAverage").getAsBoolean())) {
            this.mHeaderBinding.tvLeftValue2.setVisibility(0);
            this.mHeaderBinding.tvCenterValue2.setVisibility(0);
            this.mHeaderBinding.tvRightValue2.setVisibility(0);
            com.cxincx.jz.core.util.j.m(f1.b.j(BaseApplication.f1092a, 96.0f), this.mHeaderBinding.layoutCard);
            return;
        }
        this.mHeaderBinding.tvLeftValue2.setVisibility(8);
        this.mHeaderBinding.tvCenterValue2.setVisibility(8);
        this.mHeaderBinding.tvRightValue2.setVisibility(8);
        com.cxincx.jz.core.util.j.m(f1.b.j(BaseApplication.f1092a, 68.0f), this.mHeaderBinding.layoutCard);
    }

    public void updateListView(List<com.cxincx.jz.detail.vm.f> list) {
        DetailListViewModel detailListViewModel = (DetailListViewModel) getViewModel();
        if (detailListViewModel.isYearDate()) {
            if (this.mYearAdapter == null || !detailListViewModel.isCurrentShowYearData() || detailListViewModel.isResetAdapter()) {
                detailListViewModel.setResetAdapter(false);
                DetailYearListAdapter detailYearListAdapter = new DetailYearListAdapter(requireContext(), list, ((DetailListViewModel) getViewModel()).getSelectSet());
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
            DetailMonthListAdapter detailMonthListAdapter = new DetailMonthListAdapter(requireContext(), list, ((DetailListViewModel) getViewModel()).getSelectSet());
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
}
