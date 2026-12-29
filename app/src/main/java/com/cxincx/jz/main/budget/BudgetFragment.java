package com.cxincx.jz.main.budget;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.SimpleItemAnimator;
import com.cxincx.base.adapter.BaseExpandableAdapter;
import com.cxincx.jz.base.XxLoadingFragment;
import com.cxincx.jz.base.adapter.XxGroupAdapter;
import com.cxincx.jz.databinding.AccountListGroupBinding;
import com.cxincx.jz.databinding.BudgetFragmentBinding;
import com.cxincx.jz.databinding.BudgetFragmentHeaderBinding;
import com.cxincx.jz.databinding.BudgetListItemBinding;
import com.cxincx.jz.entity.BudgetItemEntity;
import com.cxincx.jz.main.budget.vm.BudgetViewModel;
import com.yanzhenjie.recyclerview.ExpandableAdapter;
import java.util.List;
import kotlin.collections.z;
import org.greenrobot.eventbus.ThreadMode;

/* JADX INFO: loaded from: classes3.dex */
public class BudgetFragment extends XxLoadingFragment<BudgetViewModel> {
    public BudgetListAdapter mAdapter;
    public BudgetFragmentBinding mBinding;

    public class BudgetListAdapter extends BaseExpandableAdapter<s3.b, BudgetItemEntity> {
        public BudgetListAdapter(Context context, List<s3.b> list) {
            super(context, list);
        }

        /* JADX DEBUG: Multi-variable search result rejected for r3v1, resolved type: ViewModel */
        /* JADX WARN: Multi-variable type inference failed */
        public void bindChildHolder(@NonNull ExpandableAdapter.ExpandableViewHolder viewHolder, int i10, int i11) {
            ViewHolder viewHolder2 = (ViewHolder) viewHolder;
            List list = BudgetFragment.this.mAdapter.getGroup(i10).f1093a;
            z.s(BudgetFragment.this.getActivity(), (BudgetItemEntity) list.get(i11), viewHolder2.binding, ((BudgetViewModel) BudgetFragment.this.getViewModel()).isSortMode(), false);
            XxGroupAdapter.updateItemCardWithLine(viewHolder2.binding.root, list.size(), i11);
        }
        public void bindParentHolder(@NonNull ExpandableAdapter.ExpandableViewHolder viewHolder, int i10) {
            String str;
            GroupViewHolder groupViewHolder = (GroupViewHolder) viewHolder;
            s3.b bVar = (s3.b) this.mGroupList.get(i10);
            groupViewHolder.mBinding.tvName.setText(bVar.c);
            TextView textView = groupViewHolder.mBinding.tvCount;
            if (bVar.f1094b) {
                str = "";
            } else {
                str = "(" + childItemCount(i10) + ")";
            }
            textView.setText(str);
            groupViewHolder.mBinding.imgArrow.setImageResource(bVar.f1094b ? com.cxincx.jz.R.drawable.ic_group_arrow_bottom : com.cxincx.jz.R.drawable.ic_group_arrow_right);
            XxGroupAdapter.updateGroupCardWithLine(groupViewHolder.mBinding.card, bVar.f1094b);
        }
        public ExpandableAdapter.ExpandableViewHolder createChildHolder(@NonNull ViewGroup viewGroup, int i10) {
            return BudgetFragment.this.new ViewHolder(LayoutInflater.from(this.mContext).inflate(com.cxincx.jz.R.layout.budget_list_item, viewGroup, false), this);
        }
        public ExpandableAdapter.ExpandableViewHolder createParentHolder(@NonNull ViewGroup viewGroup, int i10) {
            return new GroupViewHolder(this.mInflater.inflate(com.cxincx.jz.R.layout.account_list_group, viewGroup, false), this);
        }
    }

    public static class GroupViewHolder extends ExpandableAdapter.ExpandableViewHolder {
        AccountListGroupBinding mBinding;

        public GroupViewHolder(@NonNull View view, ExpandableAdapter<?> expandableAdapter) {
            super(view, expandableAdapter);
            AccountListGroupBinding accountListGroupBindingBind = AccountListGroupBinding.bind(view);
            this.mBinding = accountListGroupBindingBind;
            accountListGroupBindingBind.tvAmount.setVisibility(8);
        }
    }

    public class ViewHolder extends ExpandableAdapter.ExpandableViewHolder {
        public BudgetFragment _outer() { return BudgetFragment.this; }
        BudgetListItemBinding binding;

        public ViewHolder(View view, ExpandableAdapter<?> expandableAdapter) {
            super(view, expandableAdapter);
            BudgetListItemBinding budgetListItemBindingBind = BudgetListItemBinding.bind(view);
            this.binding = budgetListItemBindingBind;
            budgetListItemBindingBind.getRoot().setOnLongClickListener(new j(this));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateList(List<s3.b> list) {
        BudgetListAdapter budgetListAdapter = this.mAdapter;
        if (budgetListAdapter != null) {
            budgetListAdapter.updateData(list);
            return;
        }
        BudgetListAdapter budgetListAdapter2 = new BudgetListAdapter(getContext(), list);
        this.mAdapter = budgetListAdapter2;
        this.mBinding.rvList.setAdapter(budgetListAdapter2);
        this.mAdapter.updateExpand();
    }
    public View inflateLayoutView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup) {
        BudgetFragmentBinding budgetFragmentBindingInflate = BudgetFragmentBinding.inflate(layoutInflater);
        this.mBinding = budgetFragmentBindingInflate;
        return budgetFragmentBindingInflate.getRoot();
    }

    /* JADX DEBUG: Method merged with bridge method: initView(Landroid/view/View;Lcom/cxincx/base/activity/BaseViewModel;)V */
    public void initView(View view, BudgetViewModel budgetViewModel) {
        u2.b.b(f1.b.l(com.cxincx.jz.R.dimen.has_fab_list_bottom_margin), this.mBinding.rvList);
        this.mBinding.rvList.setLayoutManager(new LinearLayoutManager(getContext()));
        this.mBinding.rvList.setHasFixedSize(true);
        this.mBinding.rvList.addItemDecoration(o1.a.f(getContext(), 2.0f));
        ((SimpleItemAnimator) this.mBinding.rvList.getItemAnimator()).setSupportsChangeAnimations(false);
        BudgetFragmentBinding budgetFragmentBinding = this.mBinding;
        budgetFragmentBinding.rvList.setEmptyView(budgetFragmentBinding.emptyView, new a2.a(28, this));
        BudgetFragmentHeaderBinding budgetFragmentHeaderBindingInflate = BudgetFragmentHeaderBinding.inflate(getLayoutInflater(), this.mBinding.rvList, false);
        if (budgetViewModel.getDetailType() != 0) {
            budgetFragmentHeaderBindingInflate.btnMonth.setText(com.cxincx.jz.R.string.budget_type_month2);
            budgetFragmentHeaderBindingInflate.btnYear.setText(com.cxincx.jz.R.string.budget_type_year2);
            budgetFragmentHeaderBindingInflate.btnWeek.setText(com.cxincx.jz.R.string.budget_type_week2);
        }
        if (budgetViewModel.getDateType() == 0) {
            budgetFragmentHeaderBindingInflate.toggle.check(com.cxincx.jz.R.id.btn_month);
        } else if (budgetViewModel.getDateType() == 1) {
            budgetFragmentHeaderBindingInflate.toggle.check(com.cxincx.jz.R.id.btn_year);
        } else if (budgetViewModel.getDateType() == 2) {
            budgetFragmentHeaderBindingInflate.toggle.check(com.cxincx.jz.R.id.btn_week);
        } else if (budgetViewModel.getDateType() == -1) {
            budgetFragmentHeaderBindingInflate.toggle.check(com.cxincx.jz.R.id.btn_custom);
        } else {
            budgetFragmentHeaderBindingInflate.toggle.check(com.cxincx.jz.R.id.btn_all);
        }
        budgetFragmentHeaderBindingInflate.toggle.addOnButtonCheckedListener(new com.cxincx.jz.chart.l(4, this));
        this.mBinding.rvList.addHeaderView(budgetFragmentHeaderBindingInflate.getRoot());
        this.mBinding.rvList.setOnItemClickListener(new h(this));
        this.mBinding.rvList.setItemDragListener(new i(this));
        budgetViewModel.getLiveData().observe(this, new Observer<List<s3.b>>() { // from class: com.cxincx.jz.main.budget.BudgetFragment.5
            /* JADX DEBUG: Method merged with bridge method: onChanged(Ljava/lang/Object;)V */
            public void onChanged(List<s3.b> list) {
                BudgetFragment.this.dismissContentLoading();
                BudgetFragment.this.updateList(list);
            }
        });
    }

    /* JADX DEBUG: Method merged with bridge method: initViewModel()Lcom/cxincx/base/activity/BaseViewModel; */
    public BudgetViewModel initViewModel() {
        return (BudgetViewModel) new ViewModelProvider(this).get(BudgetViewModel.class);
    }
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        da.e.b().i(this);
    }
    public void onDestroy() {
        super.onDestroy();
        da.e.b().k(this);
    }

    /* JADX DEBUG: Multi-variable search result rejected for r1v1, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    @da.k(threadMode = ThreadMode.MAIN)
    public void onEventUpdateList(com.cxincx.jz.utils.f fVar) {
        ((BudgetViewModel) getViewModel()).loadData();
    }

    /* JADX DEBUG: Multi-variable search result rejected for r1v1, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    @da.k(threadMode = ThreadMode.MAIN)
    public void onEventUpdateList(k3.g gVar) {
        ((BudgetViewModel) getViewModel()).loadData();
    }

    /* JADX DEBUG: Multi-variable search result rejected for r1v1, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    @da.k(threadMode = ThreadMode.MAIN)
    public void onEventUpdateList(o5.b bVar) {
        ((BudgetViewModel) getViewModel()).loadData();
    }

    /* JADX DEBUG: Multi-variable search result rejected for r1v2, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    @da.k(threadMode = ThreadMode.MAIN)
    public void onEventUpdateList(r3.a aVar) {
        if (aVar.f8859a) {
            return;
        }
        ((BudgetViewModel) getViewModel()).loadData();
    }
}
