package com.cxincx.jz.account;

import android.content.Context;
import android.os.Bundle;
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
import com.cxincx.base.activity.BaseBottomSheetDialog;
import com.cxincx.base.activity.BaseViewModel;
import com.cxincx.jz.account.vm.AccountChartViewModel;
import com.cxincx.jz.base.XxLoadingActivity;
import com.cxincx.jz.base.adapter.XxObjectAdapter;
import com.cxincx.jz.base.adapter.XxViewHolder;
import com.cxincx.jz.databinding.AccountChartActivityBinding;
import com.cxincx.jz.databinding.AccountChartFootLayoutBinding;
import com.cxincx.jz.databinding.AccountChartHeaderLayoutBinding;
import com.cxincx.jz.databinding.AccountChartListAssetsItemBinding;
import com.cxincx.jz.databinding.AccoutChartSettingDialogBinding;
import com.cxincx.jz.entity.AppConfigEntity;
import com.cxincx.jz.entity.DetailEntity;
import com.github.mikephil.charting.charts.LineChart;
import com.github.mikephil.charting.data.Entry;
import com.github.mikephil.charting.data.LineData;
import com.github.mikephil.charting.data.LineDataSet;
import com.github.mikephil.charting.data.PieData;
import com.github.mikephil.charting.data.PieDataSet;
import java.util.ArrayList;
import java.util.List;
import org.greenrobot.eventbus.ThreadMode;

/* JADX INFO: loaded from: classes3.dex */
public class AccountChartActivity extends XxLoadingActivity<AccountChartViewModel> {
    public Adapter mAdapter;
    public AccountChartActivityBinding mBinding;
    public AccountChartFootLayoutBinding mFootBinding;
    public AccountChartHeaderLayoutBinding mHeaderBinding;

    public static class Adapter extends XxObjectAdapter<com.cxincx.jz.account.vm.d, ViewHolder> {
        public Adapter(Context context, List<com.cxincx.jz.account.vm.d> list, int i10) {
            super(context, list, i10);
        }

        /* JADX DEBUG: Method merged with bridge method: doBindViewHolder(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;II)V */
        /* JADX DEBUG: Method merged with bridge method: doBindViewHolder(Lcom/cxincx/jz/base/adapter/XxViewHolder;II)V */
        public void doBindViewHolder(@NonNull ViewHolder viewHolder, int i10, int i11) {
            com.cxincx.jz.account.vm.d item;
            super.doBindViewHolder(viewHolder, i10, i11);
            int itemCount = (getItemCount() - 1) - i10;
            if (itemCount < 0 || itemCount >= getItemCount() || (item = getItem(itemCount)) == null) {
                return;
            }
            viewHolder.mBinding.tvDate.setText(item.f1209a);
            viewHolder.mBinding.tvSum.setText(com.cxincx.jz.utils.b.e(item.f1210b));
            double d = item.c;
            String strE = com.cxincx.jz.utils.b.e(d);
            if (d > 0.0d) {
                strE = androidx.appcompat.app.f.C("+", strE);
                viewHolder.mBinding.tvChange.setTextColor(DetailEntity.q(this.mContext, 1, 0, false));
            } else if (d < 0.0d) {
                viewHolder.mBinding.tvChange.setTextColor(DetailEntity.q(this.mContext, 0, 0, false));
            } else {
                viewHolder.mBinding.tvChange.setTextColor(com.cxincx.jz.core.util.c.j(this.mContext));
            }
            viewHolder.mBinding.tvChange.setText(strE);
        }

        /* JADX DEBUG: Method merged with bridge method: doCreateViewHolder(Landroid/view/ViewGroup;I)Landroidx/recyclerview/widget/RecyclerView$ViewHolder; */
        @NonNull
        public ViewHolder doCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
            return new ViewHolder(LayoutInflater.from(this.mContext).inflate(com.cxincx.jz.R.layout.account_chart_list_assets_item, viewGroup, false));
        }
    }

    public class SettingDialog extends BaseBottomSheetDialog<BaseViewModel> {
        public AccountChartActivity _outer() { return AccountChartActivity.this; }
        public AccoutChartSettingDialogBinding binding;

        public SettingDialog(Context context) {
            super(context, null);
        }
        public View inflateLayoutView(@NonNull LayoutInflater layoutInflater) {
            AccoutChartSettingDialogBinding accoutChartSettingDialogBindingInflate = AccoutChartSettingDialogBinding.inflate(layoutInflater);
            this.binding = accoutChartSettingDialogBindingInflate;
            return accoutChartSettingDialogBindingInflate.getRoot();
        }
        public void initView(View view, BaseViewModel baseViewModel) {
            this.binding.ckb1.setChecked(AppConfigEntity.a("account_chart_show1", true));
            this.binding.ckb1.setOnCheckedChangeListener(new j(this));
            this.binding.ckb2.setChecked(AppConfigEntity.a("account_chart_show2", true));
            this.binding.ckb2.setOnCheckedChangeListener(new k(this));
            String[] strArr = new String[6];
            for (int i10 = 5; i10 <= 10; i10++) {
                strArr[i10 - 5] = String.valueOf(i10);
            }
            this.binding.layoutCount2.setText(String.valueOf(Math.min(10, AppConfigEntity.b("account_pie_item_count", 6))));
            this.binding.layoutCount2.setOnClickListener(new m(this, strArr));
        }
        public BaseViewModel initViewModel() {
            return null;
        }
    }

    public static class ViewHolder extends XxViewHolder {
        AccountChartListAssetsItemBinding mBinding;

        public ViewHolder(@NonNull View view) {
            super(view);
            this.mBinding = AccountChartListAssetsItemBinding.bind(view);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateAssetsPie(AccountChartViewModel accountChartViewModel) {
        PieDataSet pieDataSetA;
        if (!accountChartViewModel.isShowAssets()) {
            this.mHeaderBinding.card1.setVisibility(8);
            return;
        }
        this.mHeaderBinding.card1.setVisibility(0);
        this.mHeaderBinding.chartAssetsToggle.setText(accountChartViewModel.isAssetsPieNotPercent() ? com.cxincx.jz.R.string.chart_not_percent : com.cxincx.jz.R.string.chart_percent);
        this.mHeaderBinding.tvAssets.setText(com.cxincx.jz.utils.b.e(accountChartViewModel.getSumAssets()));
        if (k0.a.C(accountChartViewModel.getAssetsPieList())) {
            pieDataSetA = new PieDataSet(accountChartViewModel.getAssetsPieList(), null);
            h3.j.k(this, pieDataSetA, false);
        } else {
            pieDataSetA = h3.j.a();
            int color = getColor(com.cxincx.jz.R.color.pie_chart_7_50);
            pieDataSetA.setDrawIcons(false);
            pieDataSetA.setDrawValues(false);
            pieDataSetA.setColors(color);
        }
        this.mHeaderBinding.chartAssets.setData(new PieData(pieDataSetA));
        this.mHeaderBinding.chartAssets.invalidate();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateDebtPie(AccountChartViewModel accountChartViewModel) {
        PieDataSet pieDataSetA;
        if (!accountChartViewModel.isShowDebt()) {
            this.mHeaderBinding.card2.setVisibility(8);
            return;
        }
        this.mHeaderBinding.card2.setVisibility(0);
        this.mHeaderBinding.chartDebtToggle.setText(accountChartViewModel.isDebtPieNotPercent() ? com.cxincx.jz.R.string.chart_not_percent : com.cxincx.jz.R.string.chart_percent);
        this.mHeaderBinding.tvDebt.setText(com.cxincx.jz.utils.b.e(accountChartViewModel.getSumDebt()));
        if (k0.a.C(accountChartViewModel.getDebtPieList())) {
            pieDataSetA = new PieDataSet(accountChartViewModel.getDebtPieList(), null);
            h3.j.k(this, pieDataSetA, true);
        } else {
            pieDataSetA = h3.j.a();
            int color = getColor(com.cxincx.jz.R.color.pie_chart_1_50);
            pieDataSetA.setDrawIcons(false);
            pieDataSetA.setDrawValues(false);
            pieDataSetA.setColors(color);
        }
        this.mHeaderBinding.chartDebt.setData(new PieData(pieDataSetA));
        this.mHeaderBinding.chartDebt.invalidate();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateLineData(AccountChartViewModel accountChartViewModel) {
        List list;
        this.mHeaderBinding.chartLine.clear();
        if (k0.a.C(accountChartViewModel.getLineDataList())) {
            this.mHeaderBinding.chartLineTitle.setVisibility(0);
            this.mHeaderBinding.tvBalance.setText(com.cxincx.jz.utils.b.e(accountChartViewModel.getSumBalance()));
            LineChart lineChart = this.mHeaderBinding.chartLine;
            lineChart.setData(accountChartViewModel.getLineChartData(this, lineChart));
        } else {
            this.mHeaderBinding.chartLineTitle.setVisibility(8);
            ArrayList arrayList = new ArrayList(2);
            arrayList.add(new Entry(0.0f, 0.0f));
            arrayList.add(new Entry(1.0f, 0.0f));
            LineDataSet lineDataSet = new LineDataSet(arrayList, null);
            h3.j.g(this, this.mHeaderBinding.chartLine, lineDataSet);
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(lineDataSet);
            this.mHeaderBinding.chartLine.setData(new LineData(arrayList2));
        }
        this.mHeaderBinding.chartLine.invalidate();
        int iQ = s5.a.q(6, -6);
        if (accountChartViewModel.getLineDataList() == null || accountChartViewModel.getLineDataList().size() <= iQ || o1.a.f7875i) {
            List<com.cxincx.jz.account.vm.d> lineDataList = accountChartViewModel.getLineDataList();
            this.mFootBinding.getRoot().setVisibility(4);
            list = lineDataList;
        } else {
            ArrayList arrayList3 = new ArrayList(iQ);
            int size = accountChartViewModel.getLineDataList().size();
            for (int i10 = size - iQ; i10 < size; i10++) {
                arrayList3.add(accountChartViewModel.getLineDataList().get(i10));
            }
            this.mFootBinding.getRoot().setVisibility(0);
            list = arrayList3;
        }
        Adapter adapter = this.mAdapter;
        if (adapter != null) {
            adapter.updateData(list);
            return;
        }
        Adapter adapter2 = new Adapter(this, list, 1);
        this.mAdapter = adapter2;
        this.mBinding.rvList.setAdapter(adapter2);
    }
    public void initContentView() {
        AccountChartActivityBinding accountChartActivityBindingInflate = AccountChartActivityBinding.inflate(getLayoutInflater());
        this.mBinding = accountChartActivityBindingInflate;
        setContentView(accountChartActivityBindingInflate.getRoot());
    }

    /* JADX DEBUG: Method merged with bridge method: initView(Lcom/cxincx/base/activity/BaseViewModel;)V */
    public void initView(AccountChartViewModel accountChartViewModel) {
        this.mBinding.rvList.setLayoutManager(new LinearLayoutManager(this));
        this.mBinding.rvList.setHasFixedSize(true);
        this.mBinding.rvList.addItemDecoration(o1.a.f(this, 2.0f));
        AccountChartHeaderLayoutBinding accountChartHeaderLayoutBindingInflate = AccountChartHeaderLayoutBinding.inflate(getLayoutInflater(), this.mBinding.rvList, false);
        this.mHeaderBinding = accountChartHeaderLayoutBindingInflate;
        h3.j.j(this, accountChartHeaderLayoutBindingInflate.chartAssets);
        h3.j.j(this, this.mHeaderBinding.chartDebt);
        h3.j.f(this, this.mHeaderBinding.chartLine, true, true);
        this.mHeaderBinding.chartLine.setOnTouchListener(new h3.e(new float[2], new boolean[1], this.mBinding.rvList));
        h3.a aVar = new h3.a(this, com.cxincx.jz.R.layout.account_chart_marker_view);
        aVar.setChartView(this.mHeaderBinding.chartLine);
        this.mHeaderBinding.chartLine.setMarker(aVar);
        this.mHeaderBinding.toggleGroup3.check(accountChartViewModel.isYearData() ? com.cxincx.jz.R.id.btnYear : com.cxincx.jz.R.id.btnMonth);
        this.mHeaderBinding.toggleGroup3.addOnButtonCheckedListener(new h(this, 0));
        this.mHeaderBinding.toggleGroup1.check(accountChartViewModel.isAssetsByType() ? com.cxincx.jz.R.id.btnType1 : com.cxincx.jz.R.id.btnAccount1);
        this.mHeaderBinding.toggleGroup1.addOnButtonCheckedListener(new h(this, 1));
        this.mHeaderBinding.chartAssetsToggle.setOnClickListener(new i(this, 0));
        this.mHeaderBinding.toggleGroup2.check(accountChartViewModel.isDebtByType() ? com.cxincx.jz.R.id.btnType2 : com.cxincx.jz.R.id.btnAccount2);
        this.mHeaderBinding.toggleGroup2.addOnButtonCheckedListener(new h(this, 2));
        int i10 = 1;
        this.mHeaderBinding.chartDebtToggle.setOnClickListener(new i(this, i10));
        this.mBinding.rvList.addHeaderView(this.mHeaderBinding.getRoot());
        AccountChartFootLayoutBinding accountChartFootLayoutBindingInflate = AccountChartFootLayoutBinding.inflate(LayoutInflater.from(this), this.mBinding.rvList, false);
        this.mFootBinding = accountChartFootLayoutBindingInflate;
        accountChartFootLayoutBindingInflate.btnMore.setOnClickListener(new c4.a(i10, this, accountChartViewModel));
        this.mBinding.rvList.addFooterView(this.mFootBinding.getRoot());
        accountChartViewModel.getLiveData().observe(this, new Observer<AccountChartViewModel>() { // from class: com.cxincx.jz.account.AccountChartActivity.7
            /* JADX DEBUG: Method merged with bridge method: onChanged(Ljava/lang/Object;)V */
            public void onChanged(AccountChartViewModel accountChartViewModel2) {
                AccountChartActivity.this.dismissContentLoading();
                AccountChartActivity.this.updateAssetsPie(accountChartViewModel2);
                AccountChartActivity.this.updateDebtPie(accountChartViewModel2);
                AccountChartActivity.this.updateLineData(accountChartViewModel2);
            }
        });
    }

    /* JADX DEBUG: Method merged with bridge method: initViewModel(Landroid/os/Bundle;)Lcom/cxincx/base/activity/BaseViewModel; */
    public AccountChartViewModel initViewModel(Bundle bundle) {
        return (AccountChartViewModel) new ViewModelProvider(this).get(AccountChartViewModel.class);
    }
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        da.e.b().i(this);
    }
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(com.cxincx.jz.R.menu.common_action_menu_setting, menu);
        return true;
    }
    public void onDestroy() {
        super.onDestroy();
        da.e.b().k(this);
    }

    /* JADX DEBUG: Multi-variable search result rejected for r1v1, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    @da.k(threadMode = ThreadMode.MAIN)
    public void onDetailUpdateEvent(k3.g gVar) {
        showContentLoading();
        ((AccountChartViewModel) getViewModel()).loadData();
    }
    public boolean onOptionsItemSelected(@NonNull MenuItem menuItem) {
        if (menuItem.getItemId() != com.cxincx.jz.R.id.action_setting) {
            return super.onOptionsItemSelected(menuItem);
        }
        new SettingDialog(this).show();
        return true;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r1v1, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    @da.k(threadMode = ThreadMode.MAIN)
    public void onVipStateChanged(o5.b bVar) {
        updateLineData((AccountChartViewModel) getViewModel());
    }
}
