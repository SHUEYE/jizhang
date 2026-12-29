package com.ledger.jz.detail.search;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.SearchView;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.SimpleItemAnimator;
import com.ledger.base.activity.BaseApplication;
import com.ledger.base.adapter.BaseExpandableAdapter;
import com.ledger.jz.base.XxActivity;
import com.ledger.jz.databinding.MainSearchSelectActivityBinding;
import com.ledger.jz.databinding.MainSearchSelectChildItemBinding;
import com.ledger.jz.databinding.MainSearchSelectHeaderBinding;
import com.ledger.jz.databinding.MainSearchSelectParentItemBinding;
import com.ledger.jz.detail.search.vm.SearchFilterSelectViewModel;
import com.ledger.jz.entity.DetailEntity;
import com.yanzhenjie.recyclerview.ExpandableAdapter;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class SearchFilterSelectActivity extends XxActivity<SearchFilterSelectViewModel> {
    public Adapter mAdapter;
    public MainSearchSelectActivityBinding mBinding;
    public MainSearchSelectHeaderBinding mHeaderBinding;

    public class Adapter extends BaseExpandableAdapter<o3.a, o3.b> {
        public Adapter(Context context, List<o3.a> list) {
            super(context, list);
        }

        /* JADX DEBUG: Multi-variable search result rejected for r4v10, resolved type: ViewModel */
        /* JADX DEBUG: Multi-variable search result rejected for r4v6, resolved type: ViewModel */
        /* JADX WARN: Multi-variable type inference failed */
        public void bindChildHolder(@NonNull ExpandableAdapter.ExpandableViewHolder viewHolder, int i10, int i11) {
            o3.b bVar = (o3.b) getGroupList().get(i10).f1093a.get(i11);
            ChildViewHolder childViewHolder = (ChildViewHolder) viewHolder;
            childViewHolder.mBinding.ckb.setChecked(bVar.f7892a);
            childViewHolder.mBinding.ckb.setText(bVar.c);
            if (((SearchFilterSelectViewModel) SearchFilterSelectActivity.this.getViewModel()).getDetailTypeMode() == 2 || ((SearchFilterSelectViewModel) SearchFilterSelectActivity.this.getViewModel()).getDetailTypeMode() == 1) {
                childViewHolder.mBinding.ckb.setTextColor(com.ledger.jz.core.util.c.i(this.mContext));
            } else {
                childViewHolder.mBinding.ckb.setTextColor(DetailEntity.q(this.mContext, bVar.d, 0, false));
            }
        }

        /* JADX DEBUG: Multi-variable search result rejected for r1v1, resolved type: ViewModel */
        /* JADX DEBUG: Multi-variable search result rejected for r1v17, resolved type: ViewModel */
        /* JADX WARN: Multi-variable type inference failed */
        public void bindParentHolder(@NonNull ExpandableAdapter.ExpandableViewHolder viewHolder, int i10) {
            o3.a aVar = getGroupList().get(i10);
            GroupViewHolder groupViewHolder = (GroupViewHolder) viewHolder;
            if (((SearchFilterSelectViewModel) SearchFilterSelectActivity.this.getViewModel()).getDetailTypeMode() == 2 || ((SearchFilterSelectViewModel) SearchFilterSelectActivity.this.getViewModel()).getDetailTypeMode() == 1) {
                groupViewHolder.mBinding.tvName.setTextColor(com.ledger.jz.core.util.c.i(this.mContext));
            } else {
                groupViewHolder.mBinding.tvName.setTextColor(DetailEntity.q(this.mContext, aVar.g, 0, false));
            }
            groupViewHolder.mBinding.tvName.setText(aVar.c);
            if (aVar.d) {
                groupViewHolder.mBinding.ckb.setCheckedState(1);
            } else if (aVar.f7890e) {
                groupViewHolder.mBinding.ckb.setCheckedState(2);
            } else {
                groupViewHolder.mBinding.ckb.setCheckedState(0);
            }
            if (k0.a.B(aVar.f1093a)) {
                groupViewHolder.mBinding.imgArrow.setVisibility(8);
            } else {
                groupViewHolder.mBinding.imgArrow.setVisibility(0);
                groupViewHolder.mBinding.imgArrow.setImageResource(isExpanded(i10) ? com.ledger.jz.R.drawable.ic_group_arrow_bottom : com.ledger.jz.R.drawable.ic_group_arrow_right);
            }
        }

        /* JADX DEBUG: Method merged with bridge method: createChildHolder(Landroid/view/ViewGroup;I)Lcom/yanzhenjie/recyclerview/ExpandableAdapter$ViewHolder; */
        public ChildViewHolder createChildHolder(@NonNull ViewGroup viewGroup, int i10) {
            return new ChildViewHolder(LayoutInflater.from(this.mContext).inflate(com.ledger.jz.R.layout.main_search_select_child_item, viewGroup, false), this);
        }

        /* JADX DEBUG: Method merged with bridge method: createParentHolder(Landroid/view/ViewGroup;I)Lcom/yanzhenjie/recyclerview/ExpandableAdapter$ViewHolder; */
        public GroupViewHolder createParentHolder(@NonNull ViewGroup viewGroup, int i10) {
            return SearchFilterSelectActivity.this.new GroupViewHolder(LayoutInflater.from(this.mContext).inflate(com.ledger.jz.R.layout.main_search_select_parent_item, viewGroup, false), this);
        }
    }

    public static class ChildViewHolder extends ExpandableAdapter.ExpandableViewHolder {
        MainSearchSelectChildItemBinding mBinding;

        public ChildViewHolder(@NonNull View view, ExpandableAdapter<?> expandableAdapter) {
            super(view, expandableAdapter);
            this.mBinding = MainSearchSelectChildItemBinding.bind(view);
        }
    }

    public class GroupViewHolder extends ExpandableAdapter.ExpandableViewHolder {
        public SearchFilterSelectActivity _outer() { return SearchFilterSelectActivity.this; }
        MainSearchSelectParentItemBinding mBinding;

        public GroupViewHolder(View view, ExpandableAdapter<?> expandableAdapter) {
            super(view, expandableAdapter);
            MainSearchSelectParentItemBinding mainSearchSelectParentItemBindingBind = MainSearchSelectParentItemBinding.bind(view);
            this.mBinding = mainSearchSelectParentItemBindingBind;
            mainSearchSelectParentItemBindingBind.ckb.setOnClickListener(new s(this));
        }
    }

    public static Intent create(Context context, int[] iArr, int i10, long[] jArr, int i11) {
        long[] jArr2;
        if (iArr != null) {
            jArr2 = new long[iArr.length];
            int length = iArr.length;
            for (int i12 = 0; i12 < length; i12++) {
                jArr2[i12] = iArr[i12];
            }
        } else {
            jArr2 = null;
        }
        return create(context, jArr2, i10, jArr, i11);
    }

    public static Intent create(Context context, long[] jArr, int i10, long[] jArr2, int i11) {
        Intent intent = new Intent(context, (Class<?>) SearchFilterSelectActivity.class);
        intent.putExtra("init", jArr);
        intent.putExtra("init2", i10);
        intent.putExtra("init3", jArr2);
        intent.putExtra("init4", i11);
        return intent;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: ViewModel */
    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public void updateCheck() {
        this.mHeaderBinding.ckbAll.setChecked(((SearchFilterSelectViewModel) getViewModel()).isSelectAll(this.mAdapter.getGroupList()));
        Adapter adapter = this.mAdapter;
        adapter.notifyItemRangeChanged(0, adapter.getItemCount());
    }
    public void initContentView() {
        MainSearchSelectActivityBinding mainSearchSelectActivityBindingInflate = MainSearchSelectActivityBinding.inflate(getLayoutInflater());
        this.mBinding = mainSearchSelectActivityBindingInflate;
        setContentView(mainSearchSelectActivityBindingInflate.getRoot());
    }
    public void initFitsSystemView(View view) {
        u2.b.b(f1.b.j(BaseApplication.f1092a, 16.0f), this.mBinding.rvList);
    }

    /* JADX DEBUG: Method merged with bridge method: initView(Lcom/ledger/base/activity/BaseViewModel;)V */
    public void initView(SearchFilterSelectViewModel searchFilterSelectViewModel) {
        setActionBarTitle(searchFilterSelectViewModel.getType());
        ((SimpleItemAnimator) this.mBinding.rvList.getItemAnimator()).setSupportsChangeAnimations(false);
        this.mBinding.rvList.setLayoutManager(new LinearLayoutManager(this));
        this.mBinding.rvList.setHasFixedSize(true);
        MainSearchSelectHeaderBinding mainSearchSelectHeaderBindingInflate = MainSearchSelectHeaderBinding.inflate(getLayoutInflater(), this.mBinding.rvList, false);
        this.mHeaderBinding = mainSearchSelectHeaderBindingInflate;
        mainSearchSelectHeaderBindingInflate.ckbAll.setChecked(searchFilterSelectViewModel.isSelectAll());
        this.mHeaderBinding.getRoot().setOnClickListener(new q(this));
        this.mBinding.rvList.addHeaderView(this.mHeaderBinding.getRoot());
        this.mBinding.rvList.setOnItemClickListener(new r(this));
        Adapter adapter = new Adapter(this, new ArrayList(searchFilterSelectViewModel.getList()));
        this.mAdapter = adapter;
        this.mBinding.rvList.setAdapter(adapter);
        this.mAdapter.updateExpand();
    }

    /* JADX DEBUG: Method merged with bridge method: initViewModel(Landroid/os/Bundle;)Lcom/ledger/base/activity/BaseViewModel; */
    public SearchFilterSelectViewModel initViewModel(Bundle bundle) {
        return (SearchFilterSelectViewModel) new ViewModelProvider(this).get(SearchFilterSelectViewModel.class);
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v0, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    public boolean onBackPressedCompat() {
        long[] result = ((SearchFilterSelectViewModel) getViewModel()).getResult();
        if (TextUtils.equals(com.ledger.jz.utils.a.f(result), ((SearchFilterSelectViewModel) getViewModel()).getInit())) {
            return false;
        }
        Intent intent = new Intent();
        intent.putExtra("result", result);
        setResult(-1, intent);
        return false;
    }
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(com.ledger.jz.R.menu.common_action_menu_search_view, menu);
        SearchView searchView = (SearchView) menu.findItem(com.ledger.jz.R.id.action_search).getActionView();
        searchView.setMaxWidth(f1.b.m());
        searchView.setOnQueryTextListener(new SearchView.OnQueryTextListener() { // from class: com.ledger.jz.detail.search.SearchFilterSelectActivity.1
            /* JADX DEBUG: Multi-variable search result rejected for r0v4, resolved type: ViewModel */
            /* JADX DEBUG: Multi-variable search result rejected for r0v8, resolved type: ViewModel */
            /* JADX DEBUG: Multi-variable search result rejected for r1v1, resolved type: ViewModel */
            /* JADX WARN: Multi-variable type inference failed */
            public boolean onQueryTextChange(String str) {
                if (TextUtils.isEmpty(str)) {
                    SearchFilterSelectActivity.this.mAdapter.updateData(((SearchFilterSelectViewModel) SearchFilterSelectActivity.this.getViewModel()).searchAll());
                } else {
                    SearchFilterSelectActivity.this.mAdapter.updateData(((SearchFilterSelectViewModel) SearchFilterSelectActivity.this.getViewModel()).search(str.trim()));
                }
                SearchFilterSelectActivity.this.mHeaderBinding.ckbAll.setChecked(((SearchFilterSelectViewModel) SearchFilterSelectActivity.this.getViewModel()).isSelectAll(SearchFilterSelectActivity.this.mAdapter.getGroupList()));
                return true;
            }
            public boolean onQueryTextSubmit(String str) {
                return false;
            }
        });
        return super.onCreateOptionsMenu(menu);
    }
}
