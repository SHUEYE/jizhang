package com.cxincx.jz.detail;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.SimpleItemAnimator;
import com.cxincx.jz.base.XxLoadingFragment;
import com.cxincx.jz.databinding.PreIncomeActivityBinding;
import com.cxincx.jz.detail.adapter.DetailSelectYearListAdapter;
import com.cxincx.jz.detail.search.vm.DetailFilterModel;
import com.cxincx.jz.detail.vm.PreFragmentViewModel;
import com.cxincx.jz.entity.DetailEntity;
import java.util.HashSet;
import java.util.List;
import org.greenrobot.eventbus.ThreadMode;

/* JADX INFO: loaded from: classes3.dex */
public class PreFragment extends XxLoadingFragment<PreFragmentViewModel> {
    public DetailSelectYearListAdapter mAdapter;
    public PreIncomeActivityBinding mBinding;

    /* JADX INFO: Access modifiers changed from: private */
    public void showDeleteDialog(List<com.cxincx.jz.detail.vm.f> list, int i10, int i11, int i12) {
        DetailEntity detailEntity = (DetailEntity) list.get(i10).f1093a.get(i11);
        com.cxincx.jz.account.vm.b.u(getXxActivity(), detailEntity, true, new g0(4, this, detailEntity));
    }

    /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: ViewModel */
    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public void updateListView(List<com.cxincx.jz.detail.vm.f> list) {
        DetailSelectYearListAdapter detailSelectYearListAdapter = this.mAdapter;
        if (detailSelectYearListAdapter != null) {
            detailSelectYearListAdapter.updateData(list);
            return;
        }
        DetailSelectYearListAdapter detailSelectYearListAdapter2 = new DetailSelectYearListAdapter(getContext(), list, ((PreFragmentViewModel) getViewModel()).getSelectSet().getValue());
        this.mAdapter = detailSelectYearListAdapter2;
        detailSelectYearListAdapter2.setPreMode(true);
        this.mAdapter.setOnGroupCheckBoxClickListener(new c2(this, 4));
        this.mAdapter.setOnCheckBoxClickListener(new c2(this, 0));
        this.mBinding.rvList.setAdapter(this.mAdapter);
        this.mAdapter.expandFirstParent();
    }
    public View inflateLayoutView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup) {
        PreIncomeActivityBinding preIncomeActivityBindingInflate = PreIncomeActivityBinding.inflate(layoutInflater, viewGroup, false);
        this.mBinding = preIncomeActivityBindingInflate;
        return preIncomeActivityBindingInflate.getRoot();
    }

    /* JADX DEBUG: Method merged with bridge method: initView(Landroid/view/View;Lcom/cxincx/base/activity/BaseViewModel;)V */
    public void initView(View view, final PreFragmentViewModel preFragmentViewModel) {
        u2.b.b(0, this.mBinding.layoutButton);
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(getContext());
        ((SimpleItemAnimator) this.mBinding.rvList.getItemAnimator()).setSupportsChangeAnimations(false);
        PreIncomeActivityBinding preIncomeActivityBinding = this.mBinding;
        preIncomeActivityBinding.rvList.setEmptyView(preIncomeActivityBinding.emptyView);
        this.mBinding.rvList.setLayoutManager(linearLayoutManager);
        this.mBinding.rvList.setHasFixedSize(true);
        this.mBinding.rvList.addItemDecoration(o1.a.f(getContext(), 2.0f));
        this.mBinding.rvList.setEmptyListener(new c2(this, 1));
        this.mBinding.rvList.setOnItemClickListener(new c2(this, 2));
        this.mBinding.rvList.setOnItemLongClickListener(new c2(this, 3));
        this.mBinding.btnConfirm.setOnClickListener(new t(2, this, preFragmentViewModel));
        preFragmentViewModel.getSelectSet().observe(this, new Observer<HashSet<DetailEntity>>() { // from class: com.cxincx.jz.detail.PreFragment.5
            /* JADX DEBUG: Method merged with bridge method: onChanged(Ljava/lang/Object;)V */
            public void onChanged(HashSet<DetailEntity> hashSet) {
                if (PreFragment.this.mAdapter == null) {
                    return;
                }
                PreFragment.this.mBinding.btnConfirm.setEnabled(!hashSet.isEmpty());
                double dH = 0.0d;
                for (DetailEntity detailEntity : hashSet) {
                    dH += detailEntity.h() - detailEntity.m();
                }
                PreFragment.this.mBinding.tvAmount.setText(com.cxincx.jz.utils.b.a(dH));
                if (hashSet.isEmpty()) {
                    PreFragment.this.mBinding.tvCount.setVisibility(8);
                } else {
                    PreFragment.this.mBinding.tvCount.setVisibility(0);
                    PreFragment.this.mBinding.tvCount.setText(PreFragment.this.getString(com.cxincx.jz.R.string.account_bx, Integer.valueOf(hashSet.size())));
                }
            }
        });
        this.mBinding.ckbAll.setOnCheckedChangeListener(new r1(5, this));
        preFragmentViewModel.getLiveData().observe(this, new Observer<List<com.cxincx.jz.detail.vm.f>>() { // from class: com.cxincx.jz.detail.PreFragment.7
            /* JADX DEBUG: Method merged with bridge method: onChanged(Ljava/lang/Object;)V */
            public void onChanged(List<com.cxincx.jz.detail.vm.f> list) {
                preFragmentViewModel.updateSelect();
                PreFragment.this.dismissContentLoading();
                PreFragment.this.updateListView(list);
            }
        });
        if (getActivity() != null) {
            ((PreActivity) getActivity()).getFilterModel().observe(this, new Observer<DetailFilterModel>() { // from class: com.cxincx.jz.detail.PreFragment.8
                /* JADX DEBUG: Method merged with bridge method: onChanged(Ljava/lang/Object;)V */
                public void onChanged(DetailFilterModel detailFilterModel) {
                    if (detailFilterModel != null) {
                        preFragmentViewModel.setFilterModel(detailFilterModel);
                        preFragmentViewModel.loadData();
                    }
                }
            });
        }
        if (preFragmentViewModel.isPreSpeeding()) {
            this.mBinding.btnConfirm.setText(com.cxincx.jz.R.string.pre_speeding_confirm);
            this.mBinding.emptyView.setText(com.cxincx.jz.R.string.pre_speeding_empty);
        }
    }

    /* JADX DEBUG: Method merged with bridge method: initViewModel()Lcom/cxincx/base/activity/BaseViewModel; */
    public PreFragmentViewModel initViewModel() {
        PreFragmentViewModel preFragmentViewModel = (PreFragmentViewModel) new ViewModelProvider(this).get(PreFragmentViewModel.class);
        if (getActivity() != null) {
            preFragmentViewModel.setBookId(((PreActivity) getActivity()).getBookId());
        }
        return preFragmentViewModel;
    }
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        da.e.b().i(this);
    }
    public void onDestroy() {
        super.onDestroy();
        da.e.b().k(this);
    }

    /* JADX DEBUG: Multi-variable search result rejected for r2v2, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    @da.k(threadMode = ThreadMode.MAIN)
    public void onEventDetailTypeRename(k3.f fVar) {
        if (fVar.f7172a == 1) {
            ((PreFragmentViewModel) getViewModel()).loadData();
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r1v1, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    @da.k(threadMode = ThreadMode.MAIN)
    public void onEventDetailUpdate(k3.g gVar) {
        ((PreFragmentViewModel) getViewModel()).loadData();
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v1, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r4v1, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    @da.k(threadMode = ThreadMode.MAIN)
    public void onEventPreBookChanged(k3.i iVar) {
        if (isAdded()) {
            ((PreFragmentViewModel) getViewModel()).setBookId(iVar.f7176a);
            ((PreFragmentViewModel) getViewModel()).loadData();
        }
    }
}
