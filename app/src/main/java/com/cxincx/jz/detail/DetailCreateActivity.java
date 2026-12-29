// Modified for the free edition: billing flows removed; bookkeeping and backup retained.
package com.cxincx.jz.detail;

import android.R;
import android.content.Intent;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.animation.AnimationUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.ViewModelProvider;
import com.cxincx.base.activity.BaseApplication;
import com.cxincx.base.view.SimpleOnPageChangeListener;
import com.cxincx.jz.databinding.DetailCreateActivityBinding;
import com.cxincx.jz.detail.selector.BookSelectDialog;
import com.cxincx.jz.detail.vm.DetailCreateActivityViewModel;
import com.cxincx.jz.detail.vm.DetailCreateFragmentViewModel;
import com.cxincx.jz.detail.widget.DetailRemarkDialog;
import com.cxincx.jz.entity.AppConfigEntity;
import com.cxincx.jz.entity.DetailEntity;
import com.cxincx.jz.entity.DetailRestartConfig;
import com.cxincx.jz.entity.ItemTypeEntity;
import com.cxincx.jz.entity.MemberEntity;
import com.cxincx.jz.entity.ShopEntity;
import com.cxincx.jz.entity.TagEntity;
import com.cxincx.jz.setting.DetailCreateSettingActivity;
import com.cxincx.jz.setting.cycle.InstallmentCreateActivity;
import com.cxincx.jz.setting.cycle.vm.CycleDetailModel;
import com.cxincx.jz.setting.lock.LockActivity;
import com.cxincx.jz.widget.keyboard.KeyboardDialog;
import com.cxincx.jz.widget.keyboard.KeyboardWidget;
import com.hjq.toast.Toaster;
import com.ogaclejapan.smarttablayout.utils.v4.FragmentPagerItemAdapter;
import com.ogaclejapan.smarttablayout.utils.v4.FragmentPagerItems;
import com.yalantis.ucrop.view.CropImageView;
import java.util.ArrayList;
import java.util.List;
import org.greenrobot.eventbus.ThreadMode;

/* JADX INFO: loaded from: classes3.dex */
public class DetailCreateActivity extends DetailCreateStarter {
    public FragmentPagerItemAdapter mAdapter;
    public DetailCreateActivityBinding mBinding;
    public int mCurrentIndex = 0;
    public DetailTemplateFragment mTemplateFragment;

    /* JADX DEBUG: Multi-variable search result rejected for r0v1, resolved type: ViewModel */
    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public void doSave(boolean z4, boolean z7, boolean z10) {
        DetailCreateFragment current = getCurrent();
        if (current == null || !current.verifyVip()) {
            return;
        }
        DetailEntity detailEntityBuildSaveEntity = current.buildSaveEntity();
        if (z10) {
            detailEntityBuildSaveEntity.from = 6;
        }
        DetailCreateFragmentViewModel detailCreateFragmentViewModel = (DetailCreateFragmentViewModel) current.getViewModel();
        if (((DetailCreateActivityViewModel) getViewModel()).save(detailEntityBuildSaveEntity, detailCreateFragmentViewModel.getHandlingFee(), detailCreateFragmentViewModel.isOutIncludeHandlingFee(), detailCreateFragmentViewModel.getInterest())) {
            d3.b.a("save_detail");
            if (((DetailCreateActivityViewModel) getViewModel()).isForCycle()) {
                Intent intent = new Intent();
                CycleDetailModel cycleDetailModel = new CycleDetailModel();
                cycleDetailModel.k(detailEntityBuildSaveEntity, detailCreateFragmentViewModel.getHandlingFee(), detailCreateFragmentViewModel.isOutIncludeHandlingFee(), detailCreateFragmentViewModel.getInterest());
                intent.putExtra("result", cycleDetailModel);
                setResult(-1, intent);
                finish();
            } else if (z7) {
                InstallmentCreateActivity.start(getActivity(), detailEntityBuildSaveEntity.id, false);
                finish();
            } else if (z4) {
                Toaster.show(com.cxincx.jz.R.string.save_success);
                this.mBinding.keyboard.setValue("0");
                if (this.mBinding.keyboard.getVisibility() == 8) {
                    updateBottomBar(true);
                }
                DetailRestartConfig detailRestartConfig = (DetailRestartConfig) com.cxincx.jz.core.db.h.n(DetailRestartConfig.class).d(1L);
                if (detailRestartConfig == null) {
                    detailRestartConfig = new DetailRestartConfig();
                    detailRestartConfig.id = 1L;
                    com.cxincx.jz.core.db.h.n(DetailRestartConfig.class).j(detailRestartConfig);
                }
                ((DetailCreateActivityViewModel) getViewModel()).restart(detailRestartConfig);
                double dA = ((DetailCreateActivityViewModel) getViewModel()).getCommonModelLiveData().getValue().a();
                if (dA > 0.0d) {
                    this.mBinding.keyboard.setInitValue(com.cxincx.jz.utils.b.a(dA));
                }
                da.e eVarB = da.e.b();
                k3.c cVar = new k3.c();
                cVar.f7170a = detailRestartConfig;
                eVarB.e(cVar);
            } else {
                if (z10 || detailCreateFragmentViewModel.isFromAuto()) {
                    Toaster.show(com.cxincx.jz.R.string.save_success);
                }
                finish();
            }
            com.cxincx.jz.detail.vm.j detailPhotoAutoDeleter = detailCreateFragmentViewModel.getDetailPhotoAutoDeleter();
            ArrayList arrayList = detailPhotoAutoDeleter.f1600a;
            if (arrayList == null || arrayList.isEmpty() || !AppConfigEntity.a("image_auto_delete", false)) {
                return;
            }
            com.cxincx.jz.core.util.g.a(new com.cxincx.jz.detail.vm.d(1, detailPhotoAutoDeleter));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Nullable
    public DetailCreateFragment getCurrent() {
        return (DetailCreateFragment) this.mAdapter.getPage(this.mBinding.tabs.getSelectedTabPosition());
    }

    /* JADX DEBUG: Multi-variable search result rejected for r10v12, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r10v15, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r3v0, resolved type: ViewModel */
    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public void initFragment(int i10) {
        Bundle bundle = new Bundle();
        bundle.putInt(DetailCreateFragment.KEY_TYPE, 0);
        if (((DetailCreateActivityViewModel) getViewModel()).isForInstallment()) {
            FragmentManager supportFragmentManager = getSupportFragmentManager();
            i7.b bVarWith = FragmentPagerItems.with(this);
            bVarWith.a(com.cxincx.jz.R.string.speeding, DetailCreateFragment.class, bundle);
            this.mAdapter = new FragmentPagerItemAdapter(supportFragmentManager, bVarWith.f6501a);
            this.mBinding.viewpager.setOffscreenPageLimit(1);
            this.mBinding.tabs.setVisibility(8);
            i10 = 0;
        } else {
            Bundle bundle2 = new Bundle();
            bundle2.putInt(DetailCreateFragment.KEY_TYPE, 1);
            Bundle bundle3 = new Bundle();
            bundle3.putInt(DetailCreateFragment.KEY_TYPE, 2);
            Bundle bundle4 = new Bundle();
            bundle4.putInt(DetailCreateFragment.KEY_TYPE, 3);
            FragmentManager supportFragmentManager2 = getSupportFragmentManager();
            i7.b bVarWith2 = FragmentPagerItems.with(this);
            bVarWith2.a(com.cxincx.jz.R.string.speeding, DetailCreateFragment.class, bundle);
            bVarWith2.a(com.cxincx.jz.R.string.income, DetailCreateFragment.class, bundle2);
            bVarWith2.a(com.cxincx.jz.R.string.transfer, DetailCreateFragment.class, bundle3);
            bVarWith2.a(com.cxincx.jz.R.string.borrow, DetailCreateFragment.class, bundle4);
            this.mAdapter = new FragmentPagerItemAdapter(supportFragmentManager2, bVarWith2.f6501a);
            this.mBinding.viewpager.setOffscreenPageLimit(4);
        }
        this.mCurrentIndex = i10;
        this.mBinding.viewpager.setAdapter(this.mAdapter);
        DetailCreateActivityBinding detailCreateActivityBinding = this.mBinding;
        detailCreateActivityBinding.tabs.setupWithViewPager(detailCreateActivityBinding.viewpager);
        this.mBinding.viewpager.setCurrentItem(i10);
        this.mBinding.viewpager.addOnPageChangeListener(new SimpleOnPageChangeListener() { // from class: com.cxincx.jz.detail.DetailCreateActivity.10
            /* JADX DEBUG: Multi-variable search result rejected for r0v2, resolved type: ViewModel */
            /* JADX WARN: Multi-variable type inference failed */
            public void onPageSelected(int i11) {
                DetailCreateFragment detailCreateFragment;
                DetailCreateActivity.this.mCurrentIndex = i11;
                if (((DetailCreateActivityViewModel) DetailCreateActivity.this.getViewModel()).isEditMode() || (detailCreateFragment = (DetailCreateFragment) DetailCreateActivity.this.mAdapter.getPage(i11)) == null) {
                    return;
                }
                detailCreateFragment.updateAmountOnPageSelected();
            }
        });
        this.mBinding.viewpager.startAnimation(AnimationUtils.loadAnimation(getActivity(), R.anim.fade_in));
        if (((DetailCreateActivityViewModel) getViewModel()).isCopyMode()) {
            ((DetailCreateActivityViewModel) getViewModel()).copy();
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v0, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r0v4, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r0v8, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    public boolean isRefundChanged() {
        FragmentPagerItemAdapter fragmentPagerItemAdapter;
        DetailCreateFragment detailCreateFragment;
        if (!((DetailCreateActivityViewModel) getViewModel()).isEditMode() || ((DetailCreateActivityViewModel) getViewModel()).isForCycle() || ((DetailCreateActivityViewModel) getViewModel()).isFromAuto() || (fragmentPagerItemAdapter = this.mAdapter) == null || (detailCreateFragment = (DetailCreateFragment) fragmentPagerItemAdapter.getPage(this.mBinding.tabs.getSelectedTabPosition())) == null || !detailCreateFragment.isRefundChanged()) {
            return false;
        }
        com.cxincx.jz.widget.dialog.d.h(getActivity(), com.cxincx.jz.R.string.detail_refund_change_title, com.cxincx.jz.R.string.detail_refund_change, com.cxincx.jz.R.string.action_save, new q(this, 0), com.cxincx.jz.R.string.action_cancel, new q(this, 1));
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showBookList() {
        this.mSelectDialog = BookSelectDialog.showDialog(this, true, new p(this, 0));
    }

    /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    public void showTemplate() {
        DetailTemplateFragment detailTemplateFragment = this.mTemplateFragment;
        if (detailTemplateFragment == null || !detailTemplateFragment.isAdded()) {
            this.mTemplateFragment = new DetailTemplateFragment();
            Bundle bundle = new Bundle();
            bundle.putLong("init", ((DetailCreateActivityViewModel) getViewModel()).getCommonModelLiveData().getValue().d.id);
            this.mTemplateFragment.setArguments(bundle);
            this.mTemplateFragment.setCallback(new p(this, 1));
            this.mTemplateFragment.show(getSupportFragmentManager(), "template");
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r4v7, resolved type: ViewModel */
    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public void updateBottomBar(boolean z4) {
        if (z4) {
            this.mBinding.keyboard.setVisibility(0);
            this.mBinding.layoutSave.setVisibility(8);
            float fJ = f1.b.j(BaseApplication.f1092a, 24.0f);
            com.cxincx.jz.core.util.j.c(this.mBinding.card, 0.0f, 0.0f, fJ, fJ);
            this.mBinding.tvChecked.setVisibility(8);
            this.mBinding.fabLink.setVisibility(8);
            return;
        }
        this.mBinding.keyboard.setVisibility(8);
        this.mBinding.layoutSave.setVisibility(0);
        com.cxincx.jz.core.util.j.c(this.mBinding.card, 0.0f, 0.0f, 0.0f, 0.0f);
        if (((DetailCreateActivityViewModel) getViewModel()).isForCycle()) {
            this.mBinding.btnCopy.setVisibility(8);
            this.mBinding.btnDelete.setVisibility(8);
            this.mBinding.btnSaveRestart.setVisibility(8);
            this.mBinding.btnSave.setText(com.cxincx.jz.R.string.action_confirm);
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v4, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r0v7, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    public void executeSave(boolean z4, boolean z7, boolean z10) {
        boolean zX;
        synchronized (com.cxincx.jz.core.util.d.class) {
            zX = com.cxincx.jz.core.util.d.x(CropImageView.DEFAULT_IMAGE_TO_CROP_BOUNDS_ANIM_DURATION);
        }
        if (zX || this.mAdapter == null) {
            return;
        }
        if (((DetailCreateActivityViewModel) getViewModel()).isEditMode() && ((DetailCreateActivityViewModel) getViewModel()).getEditEntity().v()) {
            com.cxincx.jz.widget.dialog.d.h(this, com.cxincx.jz.R.string.account_reconciliation_edit_title, com.cxincx.jz.R.string.account_reconciliation_edit_msg, com.cxincx.jz.R.string.account_reconciliation_edit_ok, new r(this, z4, z7, z10), com.cxincx.jz.R.string.account_reconciliation_edit_cancel, new q(this, 2));
        } else {
            doSave(z4, z7, z10);
        }
    }

    public KeyboardWidget getKeyboard() {
        return this.mBinding.keyboard;
    }
    public void initContentView() {
        if (o1.a.f7875i && !o1.a.g) {
            ;
        }
        DetailCreateActivityBinding detailCreateActivityBindingInflate = DetailCreateActivityBinding.inflate(getLayoutInflater());
        this.mBinding = detailCreateActivityBindingInflate;
        setContentView(detailCreateActivityBindingInflate.getRoot());
        u2.b.b(0, this.mBinding.keyboard);
        u2.b.b(0, this.mBinding.layoutSave);
    }

    /* JADX DEBUG: Method merged with bridge method: initView(Lcom/cxincx/base/activity/BaseViewModel;)V */
    /* JADX DEBUG: Multi-variable search result rejected for r6v4, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    public void initView(DetailCreateActivityViewModel detailCreateActivityViewModel) {
        int i10 = 2;
        int i11 = 4;
        int i12 = 1;
        int i13 = 0;
        setSupportActionBar(this.mBinding.toolbar);
        if (com.cxincx.jz.core.state.d.I) {
            setTitle(com.cxincx.jz.R.string.new_detail_label);
            this.mBinding.title.getRoot().setVisibility(8);
        } else {
            setTitle("");
            this.mBinding.title.tvTitle.setText(detailCreateActivityViewModel.getCommonModelLiveData().getValue().d.name);
            this.mBinding.title.getRoot().setOnClickListener(new s(this, i13));
        }
        this.mBinding.keyboard.setKbOnTextChangeListener(new p(this, i11));
        double dA = detailCreateActivityViewModel.getCommonModelLiveData().getValue().a();
        if (dA > 0.0d) {
            this.mBinding.keyboard.setInitValue(com.cxincx.jz.utils.b.a(dA));
        }
        updateBottomBar(!detailCreateActivityViewModel.isEditMode() || detailCreateActivityViewModel.isCopyMode());
        if (detailCreateActivityViewModel.isEditMode() && !detailCreateActivityViewModel.isCopyMode()) {
            this.mBinding.tvChecked.setVisibility(((DetailCreateActivityViewModel) getViewModel()).getEditEntity().v() ? 0 : 8);
            if (!getIntent().getBooleanExtra(DetailCreateStarter.INIT_FROM_LINK, false) && detailCreateActivityViewModel.getEditEntity().link != null && detailCreateActivityViewModel.getEditEntity().link.getTarget() != null && detailCreateActivityViewModel.getEditEntity().link.getTarget().c()) {
                this.mBinding.fabLink.setVisibility(0);
                this.mBinding.fabLink.setText(getString(com.cxincx.jz.R.string.detail_link_count, Integer.valueOf(detailCreateActivityViewModel.getEditEntity().link.getTarget().b())));
                this.mBinding.fabLink.setOnClickListener(new t(i13, this, detailCreateActivityViewModel));
            }
            this.mBinding.btnCopy.setOnClickListener(new s(this, i12));
            this.mBinding.btnDelete.setOnClickListener(new s(this, i10));
        }
        if (detailCreateActivityViewModel.isForCycle()) {
            this.mBinding.keyboard.setType(2);
            this.mBinding.keyboard.setBtnSaveText(com.cxincx.jz.R.string.action_confirm);
        }
        this.mBinding.keyboard.setKbOnConfirmListener(new p(this, 5));
        this.mBinding.btnSave.setOnClickListener(new s(this, 3));
        this.mBinding.btnSaveRestart.setOnClickListener(new s(this, i11));
        this.mBinding.viewpager.post(new v1(i11, this));
        if (getIntent().getBooleanExtra("INIT_TEMPLATE", false)) {
            getIntent().putExtra("INIT_TEMPLATE", false);
            showTemplate();
        }
        if (detailCreateActivityViewModel.isFromAuto()) {
            if (detailCreateActivityViewModel.getAutoParams().f1590f != null) {
                Intent intent = new Intent();
                intent.setComponent(detailCreateActivityViewModel.getAutoParams().f1590f);
                if (detailCreateActivityViewModel.getAutoParams().f1589e != null) {
                    intent.putExtras(detailCreateActivityViewModel.getAutoParams().f1589e);
                }
                startActivity(intent);
                return;
            }
            if (detailCreateActivityViewModel.getAutoParams().g == 2) {
                if (o1.a.f7875i || !s5.a.c()) {
                    o1.a.w(this, 13, new com.cxincx.jz.widget.m(this, i12), null, false);
                    return;
                } else {
                    h1.a.w(this, true);
                    return;
                }
            }
            if (detailCreateActivityViewModel.getAutoParams().g == 1) {
                if (o1.a.f7875i || !s5.a.c()) {
                    o1.a.w(this, 13, new com.cxincx.jz.widget.m(this, i13), null, false);
                } else {
                    h1.a.z(this);
                }
            }
        }
    }

    /* JADX DEBUG: Method merged with bridge method: initViewModel(Landroid/os/Bundle;)Lcom/cxincx/base/activity/BaseViewModel; */
    public DetailCreateActivityViewModel initViewModel(Bundle bundle) {
        return (DetailCreateActivityViewModel) new ViewModelProvider(this).get(DetailCreateActivityViewModel.class);
    }

    public boolean isCurrentPage(DetailCreateFragment detailCreateFragment) {
        FragmentPagerItemAdapter fragmentPagerItemAdapter = this.mAdapter;
        return fragmentPagerItemAdapter != null && fragmentPagerItemAdapter.getPage(this.mCurrentIndex) == detailCreateFragment;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v1, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    public void onActivityResult(int i10, int i11, @Nullable Intent intent) {
        super.onActivityResult(i10, i11, intent);
        p pVar = new p(this, 2);
        com.cxincx.jz.detail.vm.j autoDeleter = ((DetailCreateActivityViewModel) getViewModel()).getAutoDeleter();
        boolean z4 = com.cxincx.jz.core.state.d.f9442a0;
        h1.a.v(this, i10, i11, intent, pVar, z4 ? 612 : -1, z4 ? 816 : -1, Bitmap.CompressFormat.JPEG, true, Integer.MAX_VALUE, autoDeleter);
    }
    public boolean onBackPressedCompat() {
        return isRefundChanged();
    }
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        da.e.b().i(this);
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v0, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r0v10, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r0v3, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r0v6, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    public boolean onCreateOptionsMenu(Menu menu) {
        if (!((DetailCreateActivityViewModel) getViewModel()).isForCycle() && !((DetailCreateActivityViewModel) getViewModel()).isFromAuto()) {
            if (((DetailCreateActivityViewModel) getViewModel()).isEditMode() || ((DetailCreateActivityViewModel) getViewModel()).isCopyMode()) {
                getMenuInflater().inflate(com.cxincx.jz.R.menu.common_action_menu_setting, menu);
            } else {
                getMenuInflater().inflate(com.cxincx.jz.R.menu.activity_menu_detail_create, menu);
            }
        }
        return true;
    }
    public void onDestroy() {
        super.onDestroy();
        da.e.b().k(this);
    }

    @da.k(threadMode = ThreadMode.MAIN)
    public void onEventItemTypeEdit(k3.h hVar) {
        FragmentPagerItemAdapter fragmentPagerItemAdapter;
        DetailCreateFragment detailCreateFragment;
        if (!(hVar.f7175b ? hVar.c : false) || (fragmentPagerItemAdapter = this.mAdapter) == null || (detailCreateFragment = (DetailCreateFragment) fragmentPagerItemAdapter.getPage(this.mBinding.tabs.getSelectedTabPosition())) == null) {
            return;
        }
        detailCreateFragment.closeSelectDialog();
        detailCreateFragment.selectItemType((ItemTypeEntity) com.cxincx.jz.core.db.h.n(ItemTypeEntity.class).d(hVar.f7174a));
    }

    /* JADX DEBUG: Multi-variable search result rejected for r1v4, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r1v6, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r6v3, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    @da.k(threadMode = ThreadMode.MAIN)
    public void onEventMemberEdit(x4.a aVar) {
        int i10;
        FragmentPagerItemAdapter fragmentPagerItemAdapter;
        DetailCreateFragment detailCreateFragment;
        if (!aVar.f2119b || (i10 = aVar.c) == 0 || i10 == 2 || (fragmentPagerItemAdapter = this.mAdapter) == null || (detailCreateFragment = (DetailCreateFragment) fragmentPagerItemAdapter.getPage(this.mBinding.tabs.getSelectedTabPosition())) == null) {
            return;
        }
        detailCreateFragment.closeSelectDialog();
        ((DetailCreateFragmentViewModel) detailCreateFragment.getViewModel()).setSelectMemberFromUser(true);
        List<MemberEntity> value = ((DetailCreateFragmentViewModel) detailCreateFragment.getViewModel()).getMemberEntity().getValue();
        if (value == null) {
            value = new ArrayList<>();
        } else {
            value.clear();
        }
        value.add((MemberEntity) com.cxincx.jz.core.db.h.n(MemberEntity.class).d(aVar.f2118a));
        ((DetailCreateFragmentViewModel) detailCreateFragment.getViewModel()).getMemberEntity().setValue(value);
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v0, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r1v7, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    @da.k(threadMode = ThreadMode.MAIN)
    public void onEventShopEdit(d5.a aVar) {
        com.cxincx.jz.detail.vm.c value = ((DetailCreateActivityViewModel) getViewModel()).getCommonModelLiveData().getValue();
        ShopEntity shopEntity = value.f1580i;
        boolean z4 = aVar.f2119b;
        long j3 = aVar.f2118a;
        if (z4) {
            if (!z4 || aVar.c == 0) {
                return;
            }
        } else if (shopEntity == null || shopEntity.id != j3) {
            return;
        }
        value.f1580i = (ShopEntity) com.cxincx.jz.core.db.h.n(ShopEntity.class).d(j3);
        ((DetailCreateActivityViewModel) getViewModel()).getCommonModelLiveData().setValue(value);
        if (aVar.f2119b) {
            closeFragmentSelectDialog();
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v2, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r6v3, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    @da.k(threadMode = ThreadMode.MAIN)
    public void onEventTagEdit(f5.a aVar) {
        if (!aVar.f2119b || aVar.c == 0) {
            return;
        }
        closeFragmentSelectDialog();
        com.cxincx.jz.detail.vm.c value = ((DetailCreateActivityViewModel) getViewModel()).getCommonModelLiveData().getValue();
        if (value.f1578f == null) {
            value.f1578f = new ArrayList();
        }
        if (aVar.c != 2) {
            value.f1578f.clear();
        }
        value.f1578f.add((TagEntity) com.cxincx.jz.core.db.h.n(TagEntity.class).d(aVar.f2118a));
        ((DetailCreateActivityViewModel) getViewModel()).getCommonModelLiveData().setValue(value);
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v3, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    public void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        if ((getViewModel() == null || !((DetailCreateActivityViewModel) getViewModel()).isEditMode()) && intent.getBooleanExtra("INIT_TEMPLATE", false)) {
            intent.putExtra("INIT_TEMPLATE", false);
            showTemplate();
            return;
        }
        finish();
        Intent intent2 = new Intent(this, (Class<?>) DetailCreateActivity.class);
        Bundle extras = intent.getExtras();
        if (extras != null) {
            intent2.putExtras(extras);
        }
        startActivity(intent2);
    }
    public boolean onOptionsItemSelected(@NonNull MenuItem menuItem) {
        if (menuItem.getItemId() == com.cxincx.jz.R.id.action_template) {
            showTemplate();
            return true;
        }
        if (menuItem.getItemId() != com.cxincx.jz.R.id.action_setting) {
            return super.onOptionsItemSelected(menuItem);
        }
        Intent intent = new Intent(this, (Class<?>) DetailCreateSettingActivity.class);
        intent.putExtra("init", true);
        startActivity(intent);
        return true;
    }
    public void onStart() {
        super.onStart();
        if (com.cxincx.jz.core.state.d.G || !com.cxincx.jz.core.state.l.t()) {
            return;
        }
        LockActivity.start(getActivity(), false);
    }

    public void showDeleteDialog() {
        com.cxincx.jz.widget.dialog.d.e(this, getString(com.cxincx.jz.R.string.new_detail_delete_msg), new q(this, 3));
    }

    public void showKeyboardDialog() {
        KeyboardDialog keyboardDialog = new KeyboardDialog(this);
        keyboardDialog.setInitValue(this.mBinding.keyboard.getValue());
        keyboardDialog.setSupportNegative(false);
        keyboardDialog.setKbOnTextChangeListener(new p(this, 3));
        keyboardDialog.show();
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v0, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r1v3, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    public void showRemarkDialog() {
        com.cxincx.jz.detail.vm.c value = ((DetailCreateActivityViewModel) getViewModel()).getCommonModelLiveData().getValue();
        DetailCreateFragment current = getCurrent();
        DetailRemarkDialog.show(this, value.f1576b, current != null ? ((DetailCreateFragmentViewModel) current.getViewModel()).getDetailType() : -1, new c(1, this));
    }
    public boolean useSystemActionBar() {
        return false;
    }
}
