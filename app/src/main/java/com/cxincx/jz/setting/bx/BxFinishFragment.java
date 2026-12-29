package com.cxincx.jz.setting.bx;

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
import com.cxincx.base.activity.BaseApplication;
import com.cxincx.jz.base.XxLoadingFragment;
import com.cxincx.jz.databinding.BxFinishFragmentBinding;
import com.cxincx.jz.detail.adapter.DetailYearListAdapter;
import com.cxincx.jz.detail.search.vm.DetailFilterModel;
import com.cxincx.jz.entity.DetailEntity;
import com.cxincx.jz.setting.bx.vm.BxFinishViewModel;
import da.k;
import java.util.List;
import org.greenrobot.eventbus.ThreadMode;

/* JADX INFO: loaded from: classes3.dex */
public class BxFinishFragment extends XxLoadingFragment<BxFinishViewModel> {
    public BxFinishFragmentBinding mBinding;
    public DetailYearListAdapter mYearAdapter;

    /* JADX INFO: Access modifiers changed from: private */
    public void showDeleteDialog(List<com.cxincx.jz.detail.vm.f> list, int i10, int i11, int i12) {
        DetailEntity detailEntity = (DetailEntity) list.get(i10).f1093a.get(i11);
        com.cxincx.jz.account.vm.b.u(getXxActivity(), detailEntity, true, new com.cxincx.jz.detail.widget.s() {
            public void j() {
                com.cxincx.jz.detail.search.vm.DetailFilterModel filterModel = ((com.cxincx.jz.setting.bx.vm.BxFinishViewModel) BxFinishFragment.this.getViewModel()).getFilterModel();
                if (filterModel == null) { filterModel = new com.cxincx.jz.detail.search.vm.DetailFilterModel(); }
                filterModel.f1464m = new int[]{2};
                filterModel.f1458f = new long[]{((com.cxincx.jz.setting.bx.vm.BxFinishViewModel) BxFinishFragment.this.getViewModel()).getBookId()};
                filterModel.f1470s = 0;
                com.cxincx.jz.detail.search.SearchActivity.startForBatch(BxFinishFragment.this.getActivity(), filterModel, detailEntity.id);
            }
            public void onDelete() { com.cxincx.jz.core.db.m.g(detailEntity, true); }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateListView(List<com.cxincx.jz.detail.vm.f> list) {
        DetailYearListAdapter detailYearListAdapter = this.mYearAdapter;
        if (detailYearListAdapter != null) {
            detailYearListAdapter.updateData(list);
            return;
        }
        DetailYearListAdapter detailYearListAdapter2 = new DetailYearListAdapter(getContext(), list);
        this.mYearAdapter = detailYearListAdapter2;
        detailYearListAdapter2.setBx(true);
        this.mBinding.rvList.setAdapter(this.mYearAdapter);
        this.mYearAdapter.expandFirstParent();
    }
    public View inflateLayoutView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup) {
        BxFinishFragmentBinding bxFinishFragmentBindingInflate = BxFinishFragmentBinding.inflate(layoutInflater, viewGroup, false);
        this.mBinding = bxFinishFragmentBindingInflate;
        return bxFinishFragmentBindingInflate.getRoot();
    }

    /* JADX DEBUG: Method merged with bridge method: initView(Landroid/view/View;Lcom/cxincx/base/activity/BaseViewModel;)V */
    public void initView(View view, final BxFinishViewModel bxFinishViewModel) {
        u2.b.b(f1.b.j(BaseApplication.f1092a, 10.0f), this.mBinding.rvList);
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(getContext());
        BxFinishFragmentBinding bxFinishFragmentBinding = this.mBinding;
        bxFinishFragmentBinding.rvList.setEmptyView(bxFinishFragmentBinding.emptyView);
        this.mBinding.rvList.setLayoutManager(linearLayoutManager);
        this.mBinding.rvList.setHasFixedSize(true);
        this.mBinding.rvList.addItemDecoration(o1.a.f(getContext(), 2.0f));
        ((SimpleItemAnimator) this.mBinding.rvList.getItemAnimator()).setSupportsChangeAnimations(false);
        this.mBinding.rvList.setOnItemLongClickListener(new f(this));
        this.mBinding.rvList.setOnItemClickListener(new f(this));
        bxFinishViewModel.getDetailList().observe(this, new Observer<List<com.cxincx.jz.detail.vm.f>>() { // from class: com.cxincx.jz.setting.bx.BxFinishFragment.3
            /* JADX DEBUG: Method merged with bridge method: onChanged(Ljava/lang/Object;)V */
            public void onChanged(List<com.cxincx.jz.detail.vm.f> list) {
                BxFinishFragment.this.dismissContentLoading();
                BxFinishFragment.this.updateListView(list);
            }
        });
        if (getActivity() != null) {
            ((BxActivity) getActivity()).getFilterModel().observe(this, new Observer<DetailFilterModel>() { // from class: com.cxincx.jz.setting.bx.BxFinishFragment.4
                /* JADX DEBUG: Method merged with bridge method: onChanged(Ljava/lang/Object;)V */
                public void onChanged(DetailFilterModel detailFilterModel) {
                    if (detailFilterModel != null) {
                        bxFinishViewModel.setFilterModel(detailFilterModel);
                        bxFinishViewModel.loadData();
                    }
                }
            });
        }
    }

    /* JADX DEBUG: Method merged with bridge method: initViewModel()Lcom/cxincx/base/activity/BaseViewModel; */
    public BxFinishViewModel initViewModel() {
        BxFinishViewModel bxFinishViewModel = (BxFinishViewModel) new ViewModelProvider(this).get(BxFinishViewModel.class);
        if (getActivity() != null) {
            bxFinishViewModel.setBookId(((BxActivity) getActivity()).getBookId());
        }
        return bxFinishViewModel;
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
            ((BxFinishViewModel) getViewModel()).setBookId(aVar.f7594a);
            ((BxFinishViewModel) getViewModel()).loadData();
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r2v2, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    @k(threadMode = ThreadMode.MAIN)
    public void onEventDetailTypeRename(k3.f fVar) {
        if (isAdded() && fVar.f7172a == 1) {
            ((BxFinishViewModel) getViewModel()).loadData();
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r1v2, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    @k(threadMode = ThreadMode.MAIN)
    public void onEventDetailUpdate(k3.g gVar) {
        if (isAdded()) {
            ((BxFinishViewModel) getViewModel()).loadData();
        }
    }
}
