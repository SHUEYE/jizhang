package com.ledger.jz.detail;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.ledger.base.activity.BaseApplication;
import com.ledger.jz.base.XxActivity;
import com.ledger.jz.base.adapter.XxObjectAdapter;
import com.ledger.jz.base.adapter.XxViewHolder;
import com.ledger.jz.databinding.DetailRefundItemBinding;
import com.ledger.jz.databinding.DetailRefundListActivityBinding;
import com.ledger.jz.detail.search.vm.RefundParams;
import com.ledger.jz.detail.vm.DetailRefundListViewModel;
import com.ledger.jz.detail.vm.DetailRefundModel;
import com.ledger.jz.entity.DetailEntity;
import com.ledger.jz.setting.auto.AutoWidget;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class DetailRefundListActivity extends XxActivity<DetailRefundListViewModel> {
    public static final int REQUEST_ADD = 0;
    public static final int REQUEST_EDIT = 1;
    public Adapter mAdapter;
    public DetailRefundListActivityBinding mBinding;
    public int mEditPosition = -1;

    public static class Adapter extends XxObjectAdapter<DetailRefundModel, ViewHolder> {
        public final boolean mIncome;

        public Adapter(Context context, List<DetailRefundModel> list, boolean z4) {
            super(context, list, 0);
            this.mIncome = z4;
        }

        /* JADX DEBUG: Method merged with bridge method: doBindViewHolder(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;II)V */
        /* JADX DEBUG: Method merged with bridge method: doBindViewHolder(Lcom/ledger/jz/base/adapter/XxViewHolder;II)V */
        @SuppressLint({"SetTextI18n"})
        public void doBindViewHolder(@NonNull ViewHolder viewHolder, int i10, int i11) {
            String string;
            super.doBindViewHolder(viewHolder, i10, i11);
            DetailRefundModel item = getItem(i10);
            int iQ = DetailEntity.q(this.mContext, !this.mIncome ? 1 : 0, 0, false);
            viewHolder.mBinding.tvAmount.setTextColor(iQ);
            StringBuilder sb = new StringBuilder();
            sb.append(this.mIncome ? "-" : "+");
            sb.append(com.ledger.jz.utils.b.b(item.f1567b, item.f1569f));
            viewHolder.mBinding.tvAmount.setText(sb.toString());
            viewHolder.mBinding.tvAmountSub.setText(item.g);
            viewHolder.mBinding.tvDate.setText(o1.h.y(item.c));
            if (com.ledger.jz.core.state.d.J) {
                string = o1.h.h(item.c, false, false, false);
            } else {
                string = o1.h.h(item.c, false, false, false) + " " + o1.h.n(item.c);
            }
            String str = item.f1568e;
            if (str != null && !str.endsWith("-退款")) {
                StringBuilder sbW = androidx.appcompat.app.f.w(string, "  ");
                sbW.append(item.f1568e);
                string = sbW.toString();
            }
            viewHolder.mBinding.tvDate.setText(string);
            if (item.f1570h <= 0.0d) {
                viewHolder.mBinding.tvAmount2.setVisibility(8);
                return;
            }
            viewHolder.mBinding.tvAmount2.setVisibility(0);
            viewHolder.mBinding.tvAmount2.setTextColor(iQ);
            viewHolder.mBinding.tvAmount2.setText(getString(com.ledger.jz.R.string.detail_refund_amount2, com.ledger.jz.utils.b.b(item.f1570h, item.f1569f)));
        }

        /* JADX DEBUG: Method merged with bridge method: doCreateViewHolder(Landroid/view/ViewGroup;I)Landroidx/recyclerview/widget/RecyclerView$ViewHolder; */
        @NonNull
        public ViewHolder doCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
            return new ViewHolder(LayoutInflater.from(this.mContext).inflate(com.ledger.jz.R.layout.detail_refund_item, viewGroup, false));
        }
    }

    public static class ViewHolder extends XxViewHolder {
        DetailRefundItemBinding mBinding;

        public ViewHolder(@NonNull View view) {
            super(view);
            this.mBinding = DetailRefundItemBinding.bind(view);
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v0, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r9v1, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r9v5, resolved type: ViewModel */
    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public void add(double d) {
        DetailRefundModel detailRefundModel = new DetailRefundModel();
        detailRefundModel.f1569f = ((DetailRefundListViewModel) getViewModel()).getCurrency();
        detailRefundModel.f1566a = d;
        detailRefundModel.f1567b = d;
        detailRefundModel.d = ((DetailRefundListViewModel) getViewModel()).getAccountId();
        detailRefundModel.c = System.currentTimeMillis();
        startActivityForResult(DetailRefundActivity.create(getActivity(), ((DetailRefundListViewModel) getViewModel()).getType(), detailRefundModel, false, false, -1L, (RefundParams) getIntent().getParcelableExtra(AutoWidget.INIT_AUTO_DATA)), 0);
    }

    public static Intent create(Context context, int i10, ArrayList<DetailRefundModel> arrayList, double d, long j3, int i11, boolean z4, long j4, RefundParams refundParams) {
        Intent intent = new Intent(context, (Class<?>) DetailRefundListActivity.class);
        intent.putParcelableArrayListExtra("init", arrayList);
        intent.putExtra("init2", d);
        intent.putExtra("init3", j3);
        intent.putExtra("init4", i11);
        intent.putExtra("init5", i10);
        intent.putExtra("init6", z4);
        intent.putExtra("init7", j4);
        intent.putExtra(AutoWidget.INIT_AUTO_DATA, refundParams);
        return intent;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showDeleteDialog(int i10) {
        com.ledger.jz.widget.dialog.d.g(this, com.ledger.jz.R.string.action_delete, com.ledger.jz.R.string.detail_refund_delete, com.ledger.jz.R.string.action_confirm, new b1(this, i10));
    }

    /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r2v4, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r4v1, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r4v4, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r4v8, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r6v0, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r6v3, resolved type: ViewModel */
    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public void updateTitle() {
        if (((DetailRefundListViewModel) getViewModel()).getSum() <= 0.0d) {
            getSupportActionBar().setSubtitle(com.ledger.jz.R.string.detail_refund_amount_none);
        } else if (((DetailRefundListViewModel) getViewModel()).getSum() < ((DetailRefundListViewModel) getViewModel()).getMax()) {
            getSupportActionBar().setSubtitle(getString(com.ledger.jz.R.string.detail_refund_amount, com.ledger.jz.utils.b.b(((DetailRefundListViewModel) getViewModel()).getSum(), ((DetailRefundListViewModel) getViewModel()).getCurrency())));
        } else {
            getSupportActionBar().setSubtitle(getString(com.ledger.jz.R.string.detail_refund_amount_all, com.ledger.jz.utils.b.b(((DetailRefundListViewModel) getViewModel()).getSum(), ((DetailRefundListViewModel) getViewModel()).getCurrency())));
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    public void updateView(List<DetailRefundModel> list) {
        updateTitle();
        Adapter adapter = this.mAdapter;
        if (adapter != null) {
            adapter.updateData(list);
            return;
        }
        Adapter adapter2 = new Adapter(this, list, ((DetailRefundListViewModel) getViewModel()).getType() == 1);
        this.mAdapter = adapter2;
        adapter2.setOnItemClickListener(new a1(this));
        this.mAdapter.setOnItemLongClickListener(new a1(this));
        this.mBinding.rvList.setAdapter(this.mAdapter);
    }
    public View getAppBarLiftTargetView(View view) {
        return this.mBinding.rvList;
    }
    public void initContentView() {
        DetailRefundListActivityBinding detailRefundListActivityBindingInflate = DetailRefundListActivityBinding.inflate(getLayoutInflater());
        this.mBinding = detailRefundListActivityBindingInflate;
        setContentView(detailRefundListActivityBindingInflate.getRoot());
    }
    public void initFitsSystemView(View view) {
        u2.b.b(f1.b.l(com.ledger.jz.R.dimen.has_fab_list_bottom_margin), this.mBinding.rvList);
        u2.b.a(f1.b.j(BaseApplication.f1092a, 16.0f), this.mBinding.fab);
    }

    /* JADX DEBUG: Method merged with bridge method: initView(Lcom/ledger/base/activity/BaseViewModel;)V */
    public void initView(DetailRefundListViewModel detailRefundListViewModel) {
        this.mBinding.fab.setOnClickListener(new g(3, this));
        this.mBinding.rvList.setLayoutManager(new LinearLayoutManager(this));
        this.mBinding.rvList.addItemDecoration(o1.a.f(this, 2.0f));
        this.mBinding.rvList.setHasFixedSize(true);
        updateView(detailRefundListViewModel.getRefundModels());
    }

    /* JADX DEBUG: Method merged with bridge method: initViewModel(Landroid/os/Bundle;)Lcom/ledger/base/activity/BaseViewModel; */
    public DetailRefundListViewModel initViewModel(Bundle bundle) {
        return (DetailRefundListViewModel) new ViewModelProvider(this).get(DetailRefundListViewModel.class);
    }

    /* JADX DEBUG: Multi-variable search result rejected for r3v2, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r3v4, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r3v7, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r3v9, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    public void onActivityResult(int i10, int i11, @Nullable Intent intent) {
        super.onActivityResult(i10, i11, intent);
        if (i11 != -1 || intent == null) {
            return;
        }
        if (i10 == 0) {
            ((DetailRefundListViewModel) getViewModel()).add(intent.getParcelableArrayListExtra("result"));
            updateView(((DetailRefundListViewModel) getViewModel()).getRefundModels());
        } else {
            if (i10 != 1 || this.mEditPosition == -1) {
                return;
            }
            ((DetailRefundListViewModel) getViewModel()).change(this.mEditPosition, (DetailRefundModel) intent.getParcelableExtra("result"));
            updateView(((DetailRefundListViewModel) getViewModel()).getRefundModels());
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    public boolean onBackPressedCompat() {
        Intent intent = new Intent();
        intent.putParcelableArrayListExtra("result", ((DetailRefundListViewModel) getViewModel()).getRefundModels());
        setResult(-1, intent);
        return false;
    }
}
