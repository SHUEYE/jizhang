package com.cxincx.jz.detail;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.animation.AnimationUtils;
import android.widget.TextView;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.widget.Toolbar;
import com.cxincx.jz.databinding.WidgetLinkBottomLayoutBinding;
import com.cxincx.jz.detail.vm.DetailListViewModel;
import com.cxincx.jz.detail.vm.DetailQueryModel;
import com.cxincx.jz.entity.DetailEntity;
import com.cxincx.jz.entity.DetailLinkEntity;
import com.hjq.toast.Toaster;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class DetailLinkActivity extends DetailListActivity {
    public static final String INIT_LINK_DETAIL_ID = "INIT_LINK_DETAIL_ID";
    public WidgetLinkBottomLayoutBinding mBottomBinding;
    public long mCurrentDetailId;
    public DetailLinkEntity mLinkEntity;

    /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: ViewModel */
    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public void copyAll() {
        int i10 = 1;
        List<DetailEntity> detailList = ((DetailListViewModel) getViewModel()).getDetailList();
        if (k0.a.B(detailList)) {
            Toaster.show(com.cxincx.jz.R.string.error);
        } else {
            com.cxincx.jz.widget.dialog.d.i(this, getString(com.cxincx.jz.R.string.detail_link_copy), getString(com.cxincx.jz.R.string.detail_link_copy_msg, Integer.valueOf(detailList.size())), getString(com.cxincx.jz.R.string.action_confirm), new d0(this, detailList, i10), getString(com.cxincx.jz.R.string.action_cancel));
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: ViewModel */
    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public void linkOff() {
        int i10 = 0;
        List<DetailEntity> detailList = ((DetailListViewModel) getViewModel()).getDetailList();
        if (k0.a.B(detailList)) {
            Toaster.show(com.cxincx.jz.R.string.error);
        } else {
            com.cxincx.jz.widget.dialog.d.i(this, getString(com.cxincx.jz.R.string.detail_cancel_link), getString(com.cxincx.jz.R.string.detail_link_off_msg, Integer.valueOf(detailList.size())), getString(com.cxincx.jz.R.string.action_confirm), new d0(this, detailList, i10), getString(com.cxincx.jz.R.string.action_cancel));
        }
    }

    public void setupToolbarTitleAutoSize(Toolbar toolbar) {
        for (int i10 = 0; i10 < toolbar.getChildCount(); i10++) {
            View childAt = toolbar.getChildAt(i10);
            if (childAt instanceof TextView) {
                TextView textView = (TextView) childAt;
                if (textView.getText().equals(toolbar.getTitle())) {
                    textView.setOnClickListener(new c0(this, 4));
                    return;
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showRenameDialog() {
        com.cxincx.jz.widget.dialog.e eVar = new com.cxincx.jz.widget.dialog.e(this);
        eVar.f2477b = getString(com.cxincx.jz.R.string.action_rename);
        eVar.c = getString(com.cxincx.jz.R.string.common_error_name);
        eVar.d = this.mLinkEntity.name;
        eVar.f2480h = 30;
        eVar.f2481i = true;
        eVar.f2482j = true;
        eVar.f2483k = true;
        eVar.f2484l = new i(27, this);
        eVar.a();
    }

    public static void start(Context context, DetailLinkEntity detailLinkEntity, long j3, boolean z4) {
        Intent intent = new Intent(context, (Class<?>) DetailLinkActivity.class);
        DetailQueryModel detailQueryModel = new DetailQueryModel();
        detailQueryModel.F = true;
        detailQueryModel.G = true;
        detailQueryModel.c = false;
        detailQueryModel.f1547f = true;
        detailQueryModel.f1546e = false;
        detailQueryModel.f1545b = com.cxincx.jz.R.string.detail_link_empty;
        detailQueryModel.f1555o = new int[]{0, 1, 2, 3, 4};
        detailQueryModel.f1544a = detailLinkEntity.name;
        detailQueryModel.E = detailLinkEntity.id;
        intent.putExtra("init", detailQueryModel);
        intent.putExtra(INIT_LINK_DETAIL_ID, j3);
        if (z4) {
            intent.setFlags(268435456);
            intent.addFlags(8388608);
        }
        context.startActivity(intent);
    }

    public void updateCurrentDetail() {
        if (this.mCurrentDetailId <= 0) {
            this.mBottomBinding.tvDetail.setVisibility(8);
            return;
        }
        DetailEntity detailEntity = (DetailEntity) com.cxincx.jz.core.db.h.n(DetailEntity.class).d(this.mCurrentDetailId);
        this.mBottomBinding.tvDetail.setText(detailEntity.itemTypeName);
        this.mBottomBinding.tvDetail.setOnClickListener(new t(1, this, detailEntity));
    }

    /* JADX DEBUG: Method merged with bridge method: checkViewModel(Lcom/cxincx/base/activity/BaseViewModel;)Z */
    /* JADX DEBUG: Multi-variable search result rejected for r0v2, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    public boolean checkViewModel(DetailListViewModel detailListViewModel) {
        if (detailListViewModel.getSearchModel() != null && detailListViewModel.getSearchModel().E > 0) {
            this.mLinkEntity = (DetailLinkEntity) com.cxincx.jz.core.db.h.n(DetailLinkEntity.class).d(((DetailListViewModel) getViewModel()).getSearchModel().E);
        }
        return this.mLinkEntity != null;
    }

    /* JADX DEBUG: Method merged with bridge method: initView(Lcom/cxincx/base/activity/BaseViewModel;)V */
    public void initView(DetailListViewModel detailListViewModel) {
        super.initView(detailListViewModel);
        setupToolbarTitleAutoSize(this.mBinding.toolbar);
        WidgetLinkBottomLayoutBinding widgetLinkBottomLayoutBindingInflate = WidgetLinkBottomLayoutBinding.inflate(LayoutInflater.from(this));
        this.mBottomBinding = widgetLinkBottomLayoutBindingInflate;
        widgetLinkBottomLayoutBindingInflate.tvLinkOff.setOnClickListener(new c0(this, 1));
        this.mBottomBinding.tvCopy.setOnClickListener(new c0(this, 2));
        this.mBottomBinding.tvBatch.setOnClickListener(new c0(this, 0));
        if ("退款关联".equals(this.mLinkEntity.name)) {
            this.mBottomBinding.tvRename.setVisibility(8);
        } else {
            this.mBottomBinding.tvRename.setOnClickListener(new c0(this, 3));
        }
        this.mCurrentDetailId = getIntent().getLongExtra(INIT_LINK_DETAIL_ID, -1L);
        updateCurrentDetail();
        this.mBinding.customBottomLayout.setVisibility(0);
        this.mBinding.customBottomLayout.addView(this.mBottomBinding.getRoot());
        u2.b.b(0, this.mBottomBinding.bottomBar);
    }
    public void onEventDetailUpdate(k3.g gVar) {
        if (gVar.f7173a == 5) {
            return;
        }
        updateCurrentDetail();
        super.onEventDetailUpdate(gVar);
    }
    public void onHideBatch() {
        super.onHideBatch();
        this.mBinding.customBottomLayout.setVisibility(0);
        this.mBinding.customBottomLayout.startAnimation(AnimationUtils.loadAnimation(this, com.cxincx.jz.R.anim.batch_edit_in));
    }
    public void onShowBatch(boolean z4) {
        super.onShowBatch(z4);
        this.mBinding.customBottomLayout.setVisibility(8);
        if (z4) {
            this.mBinding.customBottomLayout.startAnimation(AnimationUtils.loadAnimation(this, com.cxincx.jz.R.anim.batch_edit_out));
        }
    }
    public boolean showSearchAll() {
        return false;
    }
    public void startEdit(DetailEntity detailEntity) {
        DetailCreateStarter.startToEdit(this, detailEntity);
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v1, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r5v1, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r5v4, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    public void updateListView(List<com.cxincx.jz.detail.vm.f> list) {
        super.updateListView(list);
        if (((DetailListViewModel) getViewModel()).getSearchModel() == null || ((DetailListViewModel) getViewModel()).getSearchModel().E <= 0) {
            return;
        }
        DetailLinkEntity detailLinkEntity = (DetailLinkEntity) com.cxincx.jz.core.db.h.n(DetailLinkEntity.class).d(((DetailListViewModel) getViewModel()).getSearchModel().E);
        ActionBar supportActionBar = getSupportActionBar();
        if (supportActionBar == null || detailLinkEntity == null) {
            return;
        }
        String string = null;
        if (detailLinkEntity.c() && !"报销关联".equals(detailLinkEntity.name)) {
            if ("退款关联".equals(detailLinkEntity.name)) {
                StringBuilder sb = new StringBuilder("退款 ");
                sb.append(com.cxincx.jz.core.state.d.v ? com.cxincx.jz.utils.b.e(detailLinkEntity.a()) : com.cxincx.jz.utils.b.a(detailLinkEntity.a()));
                string = sb.toString();
            } else {
                StringBuilder sb2 = new StringBuilder("合计 ");
                sb2.append(com.cxincx.jz.core.state.d.v ? com.cxincx.jz.utils.b.e(detailLinkEntity.a()) : com.cxincx.jz.utils.b.a(detailLinkEntity.a()));
                string = sb2.toString();
            }
        }
        supportActionBar.setSubtitle(string);
    }
}
