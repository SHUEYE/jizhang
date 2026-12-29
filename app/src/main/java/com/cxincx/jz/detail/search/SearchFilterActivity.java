package com.cxincx.jz.detail.search;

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
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.cxincx.base.adapter.BaseObjectRecyclerViewAdapter;
import com.cxincx.jz.base.XxActivity;
import com.cxincx.jz.databinding.MainSearchFilterActivityBinding;
import com.cxincx.jz.databinding.SearchCommonFilterItemBinding;
import com.cxincx.jz.detail.search.vm.DetailFilterModel;
import com.cxincx.jz.detail.search.vm.SearchFilterViewModel;
import com.cxincx.jz.entity.CommonFilterEntity;
import com.cxincx.jz.entity.ConfigEntity;
import com.google.android.material.chip.Chip;
import java.util.Calendar;
import java.util.Date;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class SearchFilterActivity extends XxActivity<SearchFilterViewModel> {
    public static final int DETAIL_TYPE_ALL = 0;
    public static final int DETAIL_TYPE_ONLY_INCOME = 2;
    public static final int DETAIL_TYPE_ONLY_SPEEDING = 1;
    public static final int DETAIL_TYPE_ONLY_SPEEDING_INCOME = 3;
    public static final int FROM_ACCOUNT = 3;
    public static final int FROM_BX = 1;
    public static final int FROM_CALENDAR = 5;
    public static final int FROM_CHART = 2;
    public static final int FROM_PRE_INCOME = 4;
    public static final int FROM_SEARCH = 0;
    public static final int REQUEST_ACCOUNT = 1;
    public static final int REQUEST_BOOK = 6;
    public static final int REQUEST_BUDGET = 8;
    public static final int REQUEST_BX = 4;
    public static final int REQUEST_CHECK = 11;
    public static final int REQUEST_CURRENCY = 7;
    public static final int REQUEST_FROM = 5;
    public static final int REQUEST_MEMBER = 2;
    public static final int REQUEST_PRE = 10;
    public static final int REQUEST_SHOP = 9;
    public static final int REQUEST_TAG = 3;
    public static final int REQUEST_TYPE = 0;
    public CommonListAdapter mAdapter;
    public MainSearchFilterActivityBinding mBinding;

    public static class CommonListAdapter extends BaseObjectRecyclerViewAdapter<CommonFilterEntity, ViewHolder> {
        public CommonListAdapter(Context context, List<CommonFilterEntity> list, int i10) {
            super(context, list, i10);
        }

        /* JADX DEBUG: Method merged with bridge method: doBindViewHolder(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;II)V */
        public void doBindViewHolder(@NonNull ViewHolder viewHolder, int i10, int i11) {
            CommonFilterEntity item = getItem(i10);
            if (item != null) {
                viewHolder.binding.tvName.setText(item.text);
            }
        }

        /* JADX DEBUG: Method merged with bridge method: doCreateViewHolder(Landroid/view/ViewGroup;I)Landroidx/recyclerview/widget/RecyclerView$ViewHolder; */
        @NonNull
        public ViewHolder doCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
            return new ViewHolder(LayoutInflater.from(this.mContext).inflate(com.cxincx.jz.R.layout.search_common_filter_item, viewGroup, false));
        }
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        SearchCommonFilterItemBinding binding;

        public ViewHolder(@NonNull View view) {
            super(view);
            this.binding = SearchCommonFilterItemBinding.bind(view);
        }
    }

    public static Intent create(Context context, DetailFilterModel detailFilterModel) {
        Intent intent = new Intent(context, (Class<?>) SearchFilterActivity.class);
        intent.putExtra("init", detailFilterModel);
        intent.putExtra("init2", 0);
        return intent;
    }

    public static Intent create(Context context, DetailFilterModel detailFilterModel, int i10, int i11) {
        Intent intent = new Intent(context, (Class<?>) SearchFilterActivity.class);
        intent.putExtra("init", detailFilterModel);
        intent.putExtra("init2", i10);
        intent.putExtra("init3", i11);
        return intent;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v2, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r0v5, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r6v12, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r6v15, resolved type: ViewModel */
    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public void onChipClick(int i10) {
        if (i10 == -1) {
            ((SearchFilterViewModel) getViewModel()).getFilterModel().f1455a = null;
            ((SearchFilterViewModel) getViewModel()).getFilterModel().f1456b = null;
            this.mBinding.tvDateStart.setText(com.cxincx.jz.R.string.date_picker_date_start);
            this.mBinding.tvDateEnd.setText(com.cxincx.jz.R.string.date_picker_date_end);
            this.mBinding.tvDateStart.setTextColor(com.cxincx.jz.core.util.c.f(this));
            this.mBinding.tvDateEnd.setTextColor(com.cxincx.jz.core.util.c.f(this));
            return;
        }
        Calendar calendarP = com.cxincx.jz.setting.cycle.m.p(new Date(), Boolean.FALSE);
        Date time = calendarP.getTime();
        if (i10 == 365) {
            calendarP.add(1, -1);
        } else {
            calendarP.add(5, (-i10) + 1);
        }
        Date dateO = com.cxincx.jz.setting.cycle.m.o(calendarP.getTime());
        ((SearchFilterViewModel) getViewModel()).getFilterModel().f1455a = dateO;
        ((SearchFilterViewModel) getViewModel()).getFilterModel().f1456b = time;
        this.mBinding.tvDateStart.setText(o1.h.v(dateO.getTime()));
        this.mBinding.tvDateEnd.setText(o1.h.v(time.getTime()));
        this.mBinding.tvDateStart.setTextColor(com.cxincx.jz.core.util.c.d(this));
        this.mBinding.tvDateEnd.setTextColor(com.cxincx.jz.core.util.c.d(this));
    }

    /* JADX DEBUG: Multi-variable search result rejected for r1v3, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r1v6, resolved type: ViewModel */
    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public void onChipClick(View view) {
        Date dateV;
        Date dateU;
        Date date = new Date();
        if (view.getId() == com.cxincx.jz.R.id.tv_week) {
            dateV = com.cxincx.jz.setting.cycle.m.t(date);
            Calendar calendar = Calendar.getInstance();
            calendar.setTime(com.cxincx.jz.setting.cycle.m.t(date));
            calendar.add(7, 6);
            dateU = com.cxincx.jz.setting.cycle.m.n(calendar.getTime());
        } else if (view.getId() == com.cxincx.jz.R.id.tv_month) {
            Calendar calendar2 = Calendar.getInstance();
            calendar2.setTime(date);
            dateV = com.cxincx.jz.setting.cycle.m.r(calendar2);
            Calendar calendar3 = Calendar.getInstance();
            calendar3.setTime(date);
            dateU = com.cxincx.jz.setting.cycle.m.q(calendar3);
        } else {
            Calendar calendar4 = Calendar.getInstance();
            calendar4.setTime(date);
            dateV = com.cxincx.jz.setting.cycle.m.v(calendar4);
            dateU = com.cxincx.jz.setting.cycle.m.u(date);
        }
        ((SearchFilterViewModel) getViewModel()).getFilterModel().f1455a = dateV;
        ((SearchFilterViewModel) getViewModel()).getFilterModel().f1456b = dateU;
        this.mBinding.tvDateStart.setText(o1.h.v(dateV.getTime()));
        this.mBinding.tvDateEnd.setText(o1.h.v(dateU.getTime()));
        this.mBinding.tvDateStart.setTextColor(com.cxincx.jz.core.util.c.d(this));
        this.mBinding.tvDateEnd.setTextColor(com.cxincx.jz.core.util.c.d(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void save(DetailFilterModel detailFilterModel) {
        ConfigEntity configEntityS = com.cxincx.jz.core.state.d.s();
        int i10 = configEntityS.sxc + 1;
        configEntityS.sxc = i10;
        if (i10 <= s5.a.n()) {
            com.cxincx.jz.core.db.h.n(ConfigEntity.class).j(configEntityS);
        }
        if (detailFilterModel != null) {
            com.cxincx.jz.setting.cycle.m.A(detailFilterModel.f1455a, detailFilterModel.f1456b);
        }
        Intent intent = new Intent();
        intent.putExtra("result", detailFilterModel);
        setResult(-1, intent);
        finish();
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v0, resolved type: ViewModel */
    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public void saveCommon(CommonFilterEntity commonFilterEntity) {
        ((SearchFilterViewModel) getViewModel()).useCommon(commonFilterEntity);
        save(commonFilterEntity.filter);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateCommonList(List<CommonFilterEntity> list) {
        CommonListAdapter commonListAdapter = this.mAdapter;
        if (commonListAdapter != null) {
            commonListAdapter.updateData(list);
            return;
        }
        CommonListAdapter commonListAdapter2 = new CommonListAdapter(this, list, 0);
        this.mAdapter = commonListAdapter2;
        commonListAdapter2.setOnItemClickListener(new n(this));
        this.mAdapter.setOnItemLongClickListener(new n(this));
        this.mBinding.rvCommonList.setAdapter(this.mAdapter);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateView(SearchFilterViewModel searchFilterViewModel) {
        DetailFilterModel filterModel = searchFilterViewModel.getFilterModel();
        Date date = filterModel.f1455a;
        if (date == null) {
            this.mBinding.tvDateStart.setText(com.cxincx.jz.R.string.date_picker_date_start);
            this.mBinding.tvDateStart.setTextColor(com.cxincx.jz.core.util.c.f(this));
        } else {
            this.mBinding.tvDateStart.setText(o1.h.v(date.getTime()));
            this.mBinding.tvDateStart.setTextColor(com.cxincx.jz.core.util.c.d(this));
        }
        Date date2 = filterModel.f1456b;
        if (date2 == null) {
            this.mBinding.tvDateEnd.setText(com.cxincx.jz.R.string.date_picker_date_end);
            this.mBinding.tvDateEnd.setTextColor(com.cxincx.jz.core.util.c.f(this));
        } else {
            this.mBinding.tvDateEnd.setText(o1.h.v(date2.getTime()));
            this.mBinding.tvDateEnd.setTextColor(com.cxincx.jz.core.util.c.d(this));
        }
        double d = filterModel.c;
        if (d != -1.0d) {
            this.mBinding.tvAmountStart.setText(com.cxincx.jz.utils.b.a(d));
            this.mBinding.tvAmountStart.setTextColor(com.cxincx.jz.core.util.c.d(this));
        } else {
            this.mBinding.tvAmountStart.setText(com.cxincx.jz.R.string.detail_filter_min_amount);
            this.mBinding.tvAmountStart.setTextColor(com.cxincx.jz.core.util.c.f(this));
        }
        double d7 = filterModel.d;
        if (d7 != -1.0d) {
            this.mBinding.tvAmountEnd.setText(com.cxincx.jz.utils.b.a(d7));
            this.mBinding.tvAmountEnd.setTextColor(com.cxincx.jz.core.util.c.d(this));
        } else {
            this.mBinding.tvAmountEnd.setText(com.cxincx.jz.R.string.detail_filter_max_amount);
            this.mBinding.tvAmountEnd.setTextColor(com.cxincx.jz.core.util.c.f(this));
        }
        this.mBinding.tvRemark.setText(filterModel.f1457e);
        this.mBinding.tvAddress.setText(filterModel.v);
        this.mBinding.tvLink.setText(filterModel.f1473w);
        long[] jArr = filterModel.f1458f;
        if (jArr == null) {
            this.mBinding.tvBook.setText(com.cxincx.jz.R.string.detail_type_all);
        } else {
            this.mBinding.tvBook.setText(SearchFilterViewModel.getBookName(jArr));
        }
        int[] iArr = filterModel.g;
        if (iArr == null) {
            this.mBinding.tvFrom.setText(com.cxincx.jz.R.string.detail_type_all);
        } else {
            this.mBinding.tvFrom.setText(SearchFilterViewModel.getFromName(iArr));
        }
        int[] iArr2 = filterModel.f1464m;
        if (iArr2 == null) {
            this.mBinding.tvBx.setText(com.cxincx.jz.R.string.detail_type_all);
        } else {
            this.mBinding.tvBx.setText(SearchFilterViewModel.getBxName(iArr2));
        }
        long[] jArr2 = filterModel.f1459h;
        if (jArr2 == null) {
            this.mBinding.tvType.setText(com.cxincx.jz.R.string.detail_type_all);
        } else {
            this.mBinding.tvType.setText(SearchFilterViewModel.getTypeName(jArr2));
        }
        long[] jArr3 = filterModel.f1460i;
        if (jArr3 == null) {
            this.mBinding.tvAccount.setText(com.cxincx.jz.R.string.detail_type_all);
        } else {
            this.mBinding.tvAccount.setText(SearchFilterViewModel.getAccountName(jArr3));
        }
        long[] jArr4 = filterModel.f1461j;
        if (jArr4 == null) {
            this.mBinding.tvTag.setText(com.cxincx.jz.R.string.detail_type_all);
        } else {
            this.mBinding.tvTag.setText(SearchFilterViewModel.getTagName(jArr4));
        }
        long[] jArr5 = filterModel.f1463l;
        if (jArr5 == null) {
            this.mBinding.tvShop.setText(com.cxincx.jz.R.string.detail_type_all);
        } else {
            this.mBinding.tvShop.setText(SearchFilterViewModel.getShopName(jArr5));
        }
        long[] jArr6 = filterModel.f1462k;
        if (jArr6 == null) {
            this.mBinding.tvMember.setText(com.cxincx.jz.R.string.detail_type_all);
        } else {
            this.mBinding.tvMember.setText(SearchFilterViewModel.getMemberName(jArr6));
        }
        int[] iArr3 = filterModel.f1465n;
        if (iArr3 == null) {
            this.mBinding.tvCurrency.setText(com.cxincx.jz.R.string.detail_type_all);
        } else {
            this.mBinding.tvCurrency.setText(SearchFilterViewModel.getCurrencyName(iArr3));
        }
        int[] iArr4 = filterModel.f1468q;
        if (iArr4 == null) {
            this.mBinding.tvBudget.setText(com.cxincx.jz.R.string.detail_type_all);
        } else {
            this.mBinding.tvBudget.setText(SearchFilterViewModel.getBudgetName(iArr4));
        }
        int[] iArr5 = filterModel.f1471t;
        if (iArr5 == null) {
            this.mBinding.tvPre.setText(com.cxincx.jz.R.string.detail_type_all);
        } else {
            this.mBinding.tvPre.setText(SearchFilterViewModel.getPreName(iArr5));
        }
        int[] iArr6 = filterModel.f1472u;
        if (iArr6 == null) {
            this.mBinding.tvCheck.setText(com.cxincx.jz.R.string.detail_type_all);
        } else {
            this.mBinding.tvCheck.setText(SearchFilterViewModel.getCheckName(iArr6));
        }
        this.mBinding.chipRefund.setChecked(filterModel.f1466o);
        this.mBinding.chipImage.setChecked(filterModel.f1474x);
        this.mBinding.chipInclude.setChecked(filterModel.f1469r);
        this.mBinding.chipPreferential.setChecked(filterModel.f1467p);
        Chip chip = this.mBinding.chipBxWait;
        int[] iArr7 = filterModel.f1464m;
        boolean z4 = false;
        chip.setChecked(iArr7 != null && k0.a.z(iArr7, 1));
        Chip chip2 = this.mBinding.chipBxFinish;
        int[] iArr8 = filterModel.f1464m;
        if (iArr8 != null && k0.a.z(iArr8, 2)) {
            z4 = true;
        }
        chip2.setChecked(z4);
    }
    public View getAppBarLiftTargetView(View view) {
        return this.mBinding.scrollView;
    }
    public void initContentView() {
        MainSearchFilterActivityBinding mainSearchFilterActivityBindingInflate = MainSearchFilterActivityBinding.inflate(getLayoutInflater());
        this.mBinding = mainSearchFilterActivityBindingInflate;
        setContentView(mainSearchFilterActivityBindingInflate.getRoot());
    }
    public void initFitsSystemView(View view) {
        u2.b.b(0, this.mBinding.bottomBar);
    }

    /* JADX DEBUG: Method merged with bridge method: initView(Lcom/cxincx/base/activity/BaseViewModel;)V */
    public void initView(SearchFilterViewModel searchFilterViewModel) {
        updateView(searchFilterViewModel);
        this.mBinding.tvAmountStart.setOnClickListener(new h(this, searchFilterViewModel, 13));
        this.mBinding.tvAmountEnd.setOnClickListener(new h(this, searchFilterViewModel, 14));
        this.mBinding.tvDateStart.setOnClickListener(new h(this, searchFilterViewModel, 15));
        this.mBinding.tvDateEnd.setOnClickListener(new h(this, searchFilterViewModel, 16));
        this.mBinding.tvRemark.setOnClickListener(new h(this, searchFilterViewModel, 17));
        this.mBinding.tvAddress.setOnClickListener(new h(this, searchFilterViewModel, 18));
        this.mBinding.tvLink.setOnClickListener(new h(this, searchFilterViewModel, 19));
        this.mBinding.btnSave.setOnClickListener(new l(10, this));
        this.mBinding.btnRollback.setOnClickListener(new h(this, searchFilterViewModel, 0));
        this.mBinding.tvCurrency.setOnClickListener(new h(this, searchFilterViewModel, 1));
        this.mBinding.tvBook.setOnClickListener(new h(this, searchFilterViewModel, 2));
        this.mBinding.tvFrom.setOnClickListener(new h(this, searchFilterViewModel, 3));
        this.mBinding.tvType.setOnClickListener(new h(this, searchFilterViewModel, 4));
        this.mBinding.tvAccount.setOnClickListener(new h(this, searchFilterViewModel, 5));
        this.mBinding.tvCheck.setOnClickListener(new h(this, searchFilterViewModel, 6));
        this.mBinding.tvShop.setOnClickListener(new h(this, searchFilterViewModel, 7));
        this.mBinding.tvMember.setOnClickListener(new h(this, searchFilterViewModel, 8));
        this.mBinding.tvTag.setOnClickListener(new h(this, searchFilterViewModel, 9));
        this.mBinding.tvBx.setOnClickListener(new h(this, searchFilterViewModel, 10));
        this.mBinding.tvPre.setOnClickListener(new h(this, searchFilterViewModel, 11));
        this.mBinding.tvBudget.setOnClickListener(new h(this, searchFilterViewModel, 12));
        this.mBinding.chipPreferential.setOnCheckedChangeListener(new k(searchFilterViewModel, 0));
        this.mBinding.chipRefund.setOnCheckedChangeListener(new k(searchFilterViewModel, 1));
        this.mBinding.chipImage.setOnCheckedChangeListener(new k(searchFilterViewModel, 2));
        this.mBinding.chipInclude.setOnCheckedChangeListener(new k(searchFilterViewModel, 3));
        this.mBinding.chipBxWait.setOnCheckedChangeListener(new k(searchFilterViewModel, 4));
        this.mBinding.chipBxFinish.setOnCheckedChangeListener(new k(searchFilterViewModel, 5));
        this.mBinding.tv1.setOnClickListener(new l(0, this));
        this.mBinding.tv7.setOnClickListener(new l(1, this));
        this.mBinding.tv30.setOnClickListener(new l(2, this));
        this.mBinding.tv90.setOnClickListener(new l(3, this));
        this.mBinding.tv180.setOnClickListener(new l(4, this));
        this.mBinding.tv365.setOnClickListener(new l(5, this));
        this.mBinding.tvAll.setOnClickListener(new l(6, this));
        this.mBinding.tvWeek.setOnClickListener(new l(7, this));
        this.mBinding.tvMonth.setOnClickListener(new l(8, this));
        this.mBinding.tvYear.setOnClickListener(new l(9, this));
        if (searchFilterViewModel.isFromAccount()) {
            this.mBinding.tvAccount.setVisibility(8);
            this.mBinding.tvCheck.setVisibility(8);
            this.mBinding.tvPre.setVisibility(8);
        } else if (searchFilterViewModel.isFromBx()) {
            this.mBinding.tvBx.setVisibility(8);
            this.mBinding.chipInclude.setVisibility(8);
            this.mBinding.tvPre.setVisibility(8);
            this.mBinding.tvCheck.setVisibility(8);
        } else if (searchFilterViewModel.isFromPreIncome()) {
            this.mBinding.tvBx.setVisibility(8);
            this.mBinding.chipRefund.setVisibility(8);
            this.mBinding.chipPreferential.setVisibility(8);
            this.mBinding.tvPre.setVisibility(8);
            this.mBinding.tvCheck.setVisibility(8);
        } else if (searchFilterViewModel.isFromChart()) {
            if (!com.cxincx.jz.core.state.d.I) {
                this.mBinding.tvBook.setVisibility(0);
            }
            this.mBinding.tvBx.setVisibility(8);
            this.mBinding.layoutDate.setVisibility(8);
            this.mBinding.layoutChipDate.setVisibility(8);
            this.mBinding.chipRefund.setVisibility(8);
            this.mBinding.chipInclude.setVisibility(8);
            this.mBinding.chipBxFinish.setVisibility(0);
            this.mBinding.chipBxWait.setVisibility(0);
        } else if (searchFilterViewModel.isFromSearch()) {
            if (!com.cxincx.jz.core.state.d.I) {
                this.mBinding.tvBook.setVisibility(0);
            }
        } else if (searchFilterViewModel.isFromCalendar()) {
            if (!com.cxincx.jz.core.state.d.I) {
                this.mBinding.tvBook.setVisibility(0);
            }
            this.mBinding.layoutDate.setVisibility(8);
            this.mBinding.layoutChipDate.setVisibility(8);
        }
        if (com.cxincx.jz.core.state.d.K) {
            this.mBinding.tvMember.setVisibility(8);
        }
        if (com.cxincx.jz.core.state.d.L) {
            this.mBinding.tvShop.setVisibility(8);
        }
        if (com.cxincx.jz.core.state.d.M) {
            this.mBinding.tvTag.setVisibility(8);
        }
        if (com.cxincx.jz.core.state.d.v()) {
            this.mBinding.tvBudget.setVisibility(8);
        }
        if (com.cxincx.jz.core.state.d.O) {
            this.mBinding.tvCurrency.setVisibility(8);
        }
        if (com.cxincx.jz.core.state.d.P) {
            this.mBinding.chipPreferential.setVisibility(8);
        }
        if (this.mBinding.chipInclude.getVisibility() != 0 && this.mBinding.chipImage.getVisibility() != 0 && this.mBinding.chipRefund.getVisibility() != 0 && this.mBinding.chipPreferential.getVisibility() != 0) {
            this.mBinding.cardOther.setVisibility(8);
        }
        this.mBinding.rvCommonList.setLayoutManager(new LinearLayoutManager(this, 0, false));
        searchFilterViewModel.getLiveData().observe(this, new Observer<List<CommonFilterEntity>>() { // from class: com.cxincx.jz.detail.search.SearchFilterActivity.39
            /* JADX DEBUG: Method merged with bridge method: onChanged(Ljava/lang/Object;)V */
            public void onChanged(List<CommonFilterEntity> list) {
                SearchFilterActivity.this.updateCommonList(list);
            }
        });
    }

    /* JADX DEBUG: Method merged with bridge method: initViewModel(Landroid/os/Bundle;)Lcom/cxincx/base/activity/BaseViewModel; */
    public SearchFilterViewModel initViewModel(Bundle bundle) {
        return (SearchFilterViewModel) new ViewModelProvider(this).get(SearchFilterViewModel.class);
    }

    /* JADX DEBUG: Multi-variable search result rejected for r2v1, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r2v10, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r2v13, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r2v16, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r2v19, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r2v22, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r2v25, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r2v28, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r2v31, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r2v34, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r2v36, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r2v4, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r2v7, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    public void onActivityResult(int i10, int i11, @Nullable Intent intent) {
        super.onActivityResult(i10, i11, intent);
        if (i11 != -1 || intent == null) {
            return;
        }
        if (i10 == 0) {
            ((SearchFilterViewModel) getViewModel()).getFilterModel().f1459h = intent.getLongArrayExtra("result");
        } else if (i10 == 1) {
            ((SearchFilterViewModel) getViewModel()).getFilterModel().f1460i = intent.getLongArrayExtra("result");
        } else if (i10 == 3) {
            ((SearchFilterViewModel) getViewModel()).getFilterModel().f1461j = intent.getLongArrayExtra("result");
        } else if (i10 == 4) {
            ((SearchFilterViewModel) getViewModel()).getFilterModel().f1464m = k0.a.i(intent.getLongArrayExtra("result"));
        } else if (i10 == 8) {
            ((SearchFilterViewModel) getViewModel()).getFilterModel().f1468q = k0.a.i(intent.getLongArrayExtra("result"));
        } else if (i10 == 10) {
            ((SearchFilterViewModel) getViewModel()).getFilterModel().f1471t = k0.a.i(intent.getLongArrayExtra("result"));
        } else if (i10 == 11) {
            ((SearchFilterViewModel) getViewModel()).getFilterModel().f1472u = k0.a.i(intent.getLongArrayExtra("result"));
        } else if (i10 == 2) {
            ((SearchFilterViewModel) getViewModel()).getFilterModel().f1462k = intent.getLongArrayExtra("result");
        } else if (i10 == 5) {
            ((SearchFilterViewModel) getViewModel()).getFilterModel().g = k0.a.i(intent.getLongArrayExtra("result"));
        } else if (i10 == 6) {
            ((SearchFilterViewModel) getViewModel()).getFilterModel().f1458f = intent.getLongArrayExtra("result");
        } else if (i10 == 7) {
            ((SearchFilterViewModel) getViewModel()).getFilterModel().f1465n = k0.a.i(intent.getLongArrayExtra("result"));
        } else if (i10 == 9) {
            ((SearchFilterViewModel) getViewModel()).getFilterModel().f1463l = intent.getLongArrayExtra("result");
        }
        updateView((SearchFilterViewModel) getViewModel());
    }
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(com.cxincx.jz.R.menu.activity_menu_filter, menu);
        return true;
    }
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() != com.cxincx.jz.R.id.action_save) {
            return super.onOptionsItemSelected(menuItem);
        }
        com.cxincx.jz.widget.dialog.e eVar = new com.cxincx.jz.widget.dialog.e(this);
        eVar.f2477b = getString(com.cxincx.jz.R.string.detail_filter_save_common_title);
        eVar.c = getString(com.cxincx.jz.R.string.detail_filter_save_common_hint);
        eVar.f2478e = getString(com.cxincx.jz.R.string.detail_filter_save_common_msg);
        eVar.f2479f = getString(com.cxincx.jz.R.string.action_save);
        eVar.f2480h = 6;
        eVar.f2481i = true;
        eVar.f2482j = true;
        eVar.f2484l = new i(this);
        eVar.a();
        return true;
    }
}
