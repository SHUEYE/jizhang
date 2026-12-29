package com.cxincx.jz.detail.search;

import android.os.Bundle;
import android.view.Menu;
import android.view.View;
import com.cxincx.base.adapter.GroupRecyclerAdapter;
import com.cxincx.jz.detail.search.vm.DetailFilterModel;
import com.cxincx.jz.detail.search.vm.RefundParams;
import com.cxincx.jz.detail.search.vm.SearchViewModel;
import com.cxincx.jz.entity.DetailEntity;
import com.cxincx.jz.setting.auto.AutoWidget;

/* JADX INFO: loaded from: classes3.dex */
public class RefundSearchActivity extends SearchActivity {
    public static final String INIT_DETAIL_TYPE = "INIT_DETAIL_TYPE";
    public RefundParams mRefundParams;

    /* JADX DEBUG: Method merged with bridge method: initView(Lcom/cxincx/base/activity/BaseViewModel;)V */
    public void initView(SearchViewModel searchViewModel) {
        super.initView(searchViewModel);
        this.mBinding.layoutHistory.setVisibility(8);
        this.mBinding.tvTip1.setVisibility(8);
        this.mBinding.tvTip2.setVisibility(8);
        this.mBinding.edt.setHint("请搜索原账单进行退款");
        this.mHeaderBinding.layoutCard.setVisibility(8);
    }

    /* JADX DEBUG: Method merged with bridge method: initViewModel(Landroid/os/Bundle;)Lcom/cxincx/base/activity/BaseViewModel; */
    public SearchViewModel initViewModel(Bundle bundle) {
        SearchViewModel searchViewModelInitViewModel = super.initViewModel(bundle);
        this.mRefundParams = (RefundParams) getIntent().getParcelableExtra(AutoWidget.INIT_AUTO_DATA);
        DetailFilterModel detailFilterModel = new DetailFilterModel();
        detailFilterModel.f1470s = getIntent().getIntExtra(INIT_DETAIL_TYPE, 0);
        RefundParams refundParams = this.mRefundParams;
        if (refundParams != null) {
            detailFilterModel.f1458f = new long[]{refundParams.f1475a};
        }
        searchViewModelInitViewModel.setFilterModel(detailFilterModel);
        searchViewModelInitViewModel.setForRefundSearch(true);
        return searchViewModelInitViewModel;
    }
    public boolean onCreateOptionsMenu(Menu menu) {
        boolean zOnCreateOptionsMenu = super.onCreateOptionsMenu(menu);
        this.mMenuItem.setVisible(false);
        return zOnCreateOptionsMenu;
    }
    public void onListItemClick(int i10) {
        if (this.mAdapter.getItemType(i10) != GroupRecyclerAdapter.ItemType.GROUP_TITLE) {
            com.cxincx.base.adapter.j groupChildPosition = this.mAdapter.getGroupChildPosition(i10);
            c0.b.o(this, (DetailEntity) this.mAdapter.getGroup(groupChildPosition.f1106a).f1093a.get(groupChildPosition.f1107b), this.mRefundParams);
        }
    }
    public void onListItemLongClick(View view, int i10) {
        onListItemClick(i10);
    }
}
