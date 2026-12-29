package com.ledger.jz.setting.bx;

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
import com.ledger.jz.base.XxLoadingFragment;
import com.ledger.jz.databinding.BxWaitFragmentBinding;
import com.ledger.jz.detail.adapter.DetailSelectYearListAdapter;
import com.ledger.jz.detail.search.vm.DetailFilterModel;
import com.ledger.jz.detail.selector.h;
import com.ledger.jz.entity.DetailEntity;
import com.ledger.jz.setting.auto.AutoWidget;
import com.ledger.jz.setting.bx.vm.BxParams;
import com.ledger.jz.setting.bx.vm.BxWaitViewModel;
import da.k;
import java.util.HashSet;
import java.util.List;
import org.greenrobot.eventbus.ThreadMode;

/* JADX INFO: loaded from: classes3.dex */
public class BxWaitFragment extends XxLoadingFragment<BxWaitViewModel> {
    public DetailSelectYearListAdapter mAdapter;
    public BxWaitFragmentBinding mBinding;

    /* JADX INFO: Access modifiers changed from: private */
    public void showDeleteDialog(List<com.ledger.jz.detail.vm.f> list, int i10, int i11, int i12) {
        DetailEntity detailEntity = (DetailEntity) list.get(i10).f1093a.get(i11);
        com.ledger.jz.account.vm.b.u(getXxActivity(), detailEntity, true, new j7.d(10, this, detailEntity));
    }

    /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: ViewModel */
    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public void updateListView(List<com.ledger.jz.detail.vm.f> list) {
        DetailSelectYearListAdapter detailSelectYearListAdapter = this.mAdapter;
        if (detailSelectYearListAdapter != null) {
            detailSelectYearListAdapter.updateData(list);
            return;
        }
        DetailSelectYearListAdapter detailSelectYearListAdapter2 = new DetailSelectYearListAdapter(getContext(), list, ((BxWaitViewModel) getViewModel()).getSelectSet().getValue());
        this.mAdapter = detailSelectYearListAdapter2;
        detailSelectYearListAdapter2.setOnCheckBoxClickListener(new g(this, 0));
        this.mAdapter.setOnGroupCheckBoxClickListener(new g(this, 1));
        this.mBinding.rvList.setAdapter(this.mAdapter);
        this.mAdapter.expandFirstParent();
    }
    public View inflateLayoutView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup) {
        BxWaitFragmentBinding bxWaitFragmentBindingInflate = BxWaitFragmentBinding.inflate(layoutInflater, viewGroup, false);
        this.mBinding = bxWaitFragmentBindingInflate;
        return bxWaitFragmentBindingInflate.getRoot();
    }

    /* JADX DEBUG: Method merged with bridge method: initView(Landroid/view/View;Lcom/ledger/base/activity/BaseViewModel;)V */
    public void initView(View view, final BxWaitViewModel bxWaitViewModel) {
        u2.b.b(0, this.mBinding.layoutButton);
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(getContext());
        ((SimpleItemAnimator) this.mBinding.rvList.getItemAnimator()).setSupportsChangeAnimations(false);
        BxWaitFragmentBinding bxWaitFragmentBinding = this.mBinding;
        bxWaitFragmentBinding.rvList.setEmptyView(bxWaitFragmentBinding.emptyView);
        this.mBinding.rvList.setLayoutManager(linearLayoutManager);
        this.mBinding.rvList.setHasFixedSize(true);
        this.mBinding.rvList.addItemDecoration(o1.a.f(getContext(), 2.0f));
        this.mBinding.rvList.setEmptyListener(new g(this, 2));
        this.mBinding.rvList.setOnItemClickListener(new g(this, 3));
        this.mBinding.rvList.setOnItemLongClickListener(new g(this, 4));
        this.mBinding.btnBx.setOnClickListener(new c4.a(12, this, bxWaitViewModel));
        bxWaitViewModel.getSelectSet().observe(this, new Observer<HashSet<DetailEntity>>() { // from class: com.ledger.jz.setting.bx.BxWaitFragment.5
            /* JADX DEBUG: Method merged with bridge method: onChanged(Ljava/lang/Object;)V */
            public void onChanged(HashSet<DetailEntity> hashSet) {
                if (BxWaitFragment.this.mAdapter == null) {
                    return;
                }
                BxWaitFragment.this.mBinding.btnBx.setEnabled(!hashSet.isEmpty());
                double d = 0.0d;
                for (DetailEntity detailEntity : hashSet) {
                    d += (detailEntity.amount - detailEntity.refundAmount) - detailEntity.bxAmount;
                }
                BxWaitFragment.this.mBinding.tvAmount.setText(com.ledger.jz.utils.b.a(d));
                if (hashSet.isEmpty()) {
                    BxWaitFragment.this.mBinding.tvCount.setVisibility(8);
                } else {
                    BxWaitFragment.this.mBinding.tvCount.setVisibility(0);
                    BxWaitFragment.this.mBinding.tvCount.setText(BxWaitFragment.this.getString(com.ledger.jz.R.string.account_bx, Integer.valueOf(hashSet.size())));
                }
            }
        });
        this.mBinding.ckbAll.setOnCheckedChangeListener(new h(6, this));
        bxWaitViewModel.getLiveData().observe(this, new Observer<List<com.ledger.jz.detail.vm.f>>() { // from class: com.ledger.jz.setting.bx.BxWaitFragment.7
            /* JADX DEBUG: Method merged with bridge method: onChanged(Ljava/lang/Object;)V */
            public void onChanged(List<com.ledger.jz.detail.vm.f> list) {
                bxWaitViewModel.updateSelect();
                BxWaitFragment.this.dismissContentLoading();
                BxWaitFragment.this.updateListView(list);
            }
        });
        if (getActivity() != null) {
            ((BxActivity) getActivity()).getFilterModel().observe(this, new Observer<DetailFilterModel>() { // from class: com.ledger.jz.setting.bx.BxWaitFragment.8
                /* JADX DEBUG: Method merged with bridge method: onChanged(Ljava/lang/Object;)V */
                public void onChanged(DetailFilterModel detailFilterModel) {
                    if (detailFilterModel != null) {
                        bxWaitViewModel.setFilterModel(detailFilterModel);
                        bxWaitViewModel.loadData();
                    }
                }
            });
        }
    }

    /* JADX DEBUG: Method merged with bridge method: initViewModel()Lcom/ledger/base/activity/BaseViewModel; */
    public BxWaitViewModel initViewModel() {
        BxWaitViewModel bxWaitViewModel = (BxWaitViewModel) new ViewModelProvider(this).get(BxWaitViewModel.class);
        if (getActivity() != null) {
            bxWaitViewModel.setBookId(((BxActivity) getActivity()).getBookId());
            if (((BxActivity) getActivity()).isFromAuto()) {
                bxWaitViewModel.setBxParams((BxParams) getActivity().getIntent().getParcelableExtra(AutoWidget.INIT_AUTO_DATA));
            }
        }
        return bxWaitViewModel;
    }
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        da.e.b().i(this);
    }
    public void onDestroy() {
        super.onDestroy();
        da.e.b().k(this);
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v1, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r4v1, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    @k(threadMode = ThreadMode.MAIN)
    public void onEventBxBookChanged(l4.a aVar) {
        if (isAdded()) {
            ((BxWaitViewModel) getViewModel()).setBookId(aVar.f7594a);
            ((BxWaitViewModel) getViewModel()).loadData();
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r2v2, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    @k(threadMode = ThreadMode.MAIN)
    public void onEventDetailTypeRename(k3.f fVar) {
        if (isAdded() && fVar.f7172a == 1) {
            ((BxWaitViewModel) getViewModel()).loadData();
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r1v2, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    @k(threadMode = ThreadMode.MAIN)
    public void onEventDetailUpdate(k3.g gVar) {
        if (isAdded()) {
            ((BxWaitViewModel) getViewModel()).loadData();
        }
    }
}
