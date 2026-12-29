package com.ledger.jz.detail;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AnimationUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.view.ViewCompat;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.SimpleItemAnimator;
import com.ledger.base.activity.BaseApplication;
import com.ledger.base.activity.BaseBottomSheetDialog;
import com.ledger.base.activity.BaseViewModel;
import com.ledger.base.adapter.BaseObjectRecyclerViewAdapter;
import com.ledger.jz.account.adapter.AccountListAdapter;
import com.ledger.jz.base.adapter.XxGroupAdapter;
import com.ledger.jz.databinding.CommonTitleSelectBinding;
import com.ledger.jz.databinding.DetailCalendarAccountHeaderBinding;
import com.ledger.jz.databinding.DetailCalendarActivityBinding;
import com.ledger.jz.databinding.DetailCalendarHeaderBinding;
import com.ledger.jz.databinding.DetailCalendarSettingDialogBinding;
import com.ledger.jz.detail.adapter.DetailMonthListAdapter;
import com.ledger.jz.detail.search.SearchFilterActivity;
import com.ledger.jz.detail.search.vm.DetailFilterModel;
import com.ledger.jz.detail.selector.base.SelectDialogWrapLoadingActivity;
import com.ledger.jz.detail.vm.DetailCalendarViewModel;
import com.ledger.jz.entity.AccountEntity;
import com.ledger.jz.entity.AppConfigEntity;
import com.ledger.jz.entity.ConfigEntity;
import com.ledger.jz.entity.DetailEntity;
import java.util.Date;
import java.util.List;
import org.greenrobot.eventbus.ThreadMode;

/* JADX INFO: loaded from: classes3.dex */
public class DetailCalendarActivity extends SelectDialogWrapLoadingActivity<DetailCalendarViewModel> {
    public static final int REQUEST_FILTER = 0;
    public DetailCalendarAccountHeaderBinding mAccountHeaderBinding;
    public com.ledger.jz.detail.base.l mBatchUiHelper;
    public DetailCalendarActivityBinding mBinding;
    public DetailCalendarHeaderBinding mHeaderBinding;
    public MenuItem mMenuItem;
    public DetailMonthListAdapter mMonthAdapter;
    public CommonTitleSelectBinding mTitleBinding;
    public final x3.d mVoiceRecordHelper = new x3.d();

    /* JADX INFO: renamed from: com.ledger.jz.detail.DetailCalendarActivity$2, reason: invalid class name */
    public class AnonymousClass2 implements Observer<List<com.ledger.jz.detail.vm.f>> {
        public DetailCalendarActivity _outer() { return DetailCalendarActivity.this; }
        final /* synthetic */ DetailCalendarViewModel val$vm;

        /* JADX DEBUG: Incorrect args count in method signature: ()V */
        public AnonymousClass2(DetailCalendarViewModel detailCalendarViewModel) {
            this.val$vm = detailCalendarViewModel;
        }

        /* JADX DEBUG: Method merged with bridge method: onChanged(Ljava/lang/Object;)V */
        /* JADX DEBUG: Multi-variable search result rejected for r0v8, resolved type: ViewModel */
        /* JADX DEBUG: Multi-variable search result rejected for r3v4, resolved type: ViewModel */
        /* JADX WARN: Multi-variable type inference failed */
        public void onChanged(List<com.ledger.jz.detail.vm.f> list) {
            DetailCalendarActivity.this.dismissContentLoading();
            DetailCalendarActivity.this.updateCalendar(list);
            if (this.val$vm.isUpdateList()) {
                DetailCalendarActivity.this.mBinding.rvList.removeHeaderView(DetailCalendarActivity.this.mAccountHeaderBinding.getRoot());
                List<AccountEntity> accountData = ((DetailCalendarViewModel) DetailCalendarActivity.this.getViewModel()).getAccountData();
                boolean z4 = false;
                if (k0.a.C(accountData)) {
                    AccountAdapter accountAdapter = new AccountAdapter(DetailCalendarActivity.this.getActivity(), accountData, 0);
                    accountAdapter.setOnItemClickListener(new i(0, this));
                    DetailCalendarActivity.this.mAccountHeaderBinding.tvAmount.setText(((DetailCalendarViewModel) DetailCalendarActivity.this.getViewModel()).getAccountSumRepay(accountData));
                    DetailCalendarActivity.this.mAccountHeaderBinding.rvAccount.setAdapter(accountAdapter);
                    DetailCalendarActivity.this.mBinding.rvList.addHeaderView(DetailCalendarActivity.this.mAccountHeaderBinding.getRoot());
                    z4 = true;
                }
                DetailCalendarActivity.this.updateListView(this.val$vm.getData(list, z4), z4);
            }
        }
    }

    public static class AccountAdapter extends BaseObjectRecyclerViewAdapter<AccountEntity, AccountListAdapter.ItemViewHolder> {
        public AccountAdapter(Context context, List<AccountEntity> list, int i10) {
            super(context, list, i10);
        }

        /* JADX DEBUG: Method merged with bridge method: doBindViewHolder(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;II)V */
        public void doBindViewHolder(@NonNull AccountListAdapter.ItemViewHolder itemViewHolder, int i10, int i11) {
            itemViewHolder.mHelper.a(getItem(i10), false, false, -1L, getItemCount(), i10);
        }

        /* JADX DEBUG: Method merged with bridge method: doCreateViewHolder(Landroid/view/ViewGroup;I)Landroidx/recyclerview/widget/RecyclerView$ViewHolder; */
        @NonNull
        public AccountListAdapter.ItemViewHolder doCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
            return new AccountListAdapter.ItemViewHolder(LayoutInflater.from(this.mContext).inflate(com.ledger.jz.R.layout.account_manage_list_item, viewGroup, false));
        }
    }

    public class SettingDialog extends BaseBottomSheetDialog<BaseViewModel> {
        public DetailCalendarActivity _outer() { return DetailCalendarActivity.this; }
        public DetailCalendarSettingDialogBinding binding;

        public SettingDialog(Context context) {
            super(context, null);
        }
        public View inflateLayoutView(@NonNull LayoutInflater layoutInflater) {
            DetailCalendarSettingDialogBinding detailCalendarSettingDialogBindingInflate = DetailCalendarSettingDialogBinding.inflate(layoutInflater);
            this.binding = detailCalendarSettingDialogBindingInflate;
            return detailCalendarSettingDialogBindingInflate.getRoot();
        }
        public void initView(View view, BaseViewModel baseViewModel) {
            int iB = AppConfigEntity.b("calendar_week_start", 7);
            if (iB == 1) {
                this.binding.rbMon.setChecked(true);
            } else if (iB == 6) {
                this.binding.rbSat.setChecked(true);
            } else {
                this.binding.rbSun.setChecked(true);
            }
            this.binding.rgWeekStart.addOnButtonCheckedListener(new n(this));
            this.binding.ckbLunar.setChecked(com.ledger.jz.core.state.d.f9446d0);
            this.binding.ckbLunar.setOnCheckedChangeListener(new o(this));
        }
        public BaseViewModel initViewModel() {
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showItemEditDialog(DetailEntity detailEntity) {
        com.ledger.jz.account.vm.b.u(this, detailEntity, true, new g0(2, this, detailEntity));
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v2, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: ViewModel */
    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public void updateCalendar(List<com.ledger.jz.detail.vm.f> list) {
        this.mHeaderBinding.calendar.setSchemeDate(((DetailCalendarViewModel) getViewModel()).getCalendarData(this, list));
        this.mHeaderBinding.tvInfo.setText(((DetailCalendarViewModel) getViewModel()).getMonthInfo());
    }

    /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: ViewModel */
    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public void updateHeatMap() {
        this.mHeaderBinding.calendar.setSchemeDate(((DetailCalendarViewModel) getViewModel()).getCalendarData(this, ((DetailCalendarViewModel) getViewModel()).getGroupList().getValue()));
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v0, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r2v1, resolved type: ViewModel */
    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public void updateListView(List<com.ledger.jz.detail.vm.f> list, boolean z4) {
        DetailMonthListAdapter detailMonthListAdapter = this.mMonthAdapter;
        if (detailMonthListAdapter != null) {
            detailMonthListAdapter.updateData(list);
            return;
        }
        DetailMonthListAdapter detailMonthListAdapter2 = new DetailMonthListAdapter(this, list, ((DetailCalendarViewModel) getViewModel()).getSelectSet());
        this.mMonthAdapter = detailMonthListAdapter2;
        detailMonthListAdapter2.setSelectMode(((DetailCalendarViewModel) getViewModel()).isBatchMode());
        this.mMonthAdapter.setCalendar(true);
        this.mBinding.rvList.setAdapter(this.mMonthAdapter);
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v0, resolved type: ViewModel */
    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public void updateToday(int i10, int i11, int i12) {
        if (((DetailCalendarViewModel) getViewModel()).isNeedShowToday(i10, i11, i12)) {
            if (this.mBinding.btnToday.getVisibility() != 0) {
                this.mBinding.btnToday.setVisibility(0);
                this.mBinding.btnToday.startAnimation(AnimationUtils.loadAnimation(this, n2.a.anim_scale_in));
                return;
            }
            return;
        }
        if (this.mBinding.btnToday.getVisibility() == 0) {
            this.mBinding.btnToday.setVisibility(8);
            this.mBinding.btnToday.startAnimation(AnimationUtils.loadAnimation(this, n2.a.anim_scale_out));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateWeekStart() {
        int iB = AppConfigEntity.b("calendar_week_start", 7);
        if (iB == 1) {
            this.mHeaderBinding.calendar.d();
        } else if (iB == 6) {
            this.mHeaderBinding.calendar.e();
        } else {
            this.mHeaderBinding.calendar.f();
        }
    }
    public void initContentView() {
        DetailCalendarActivityBinding detailCalendarActivityBindingInflate = DetailCalendarActivityBinding.inflate(getLayoutInflater());
        this.mBinding = detailCalendarActivityBindingInflate;
        setContentView(detailCalendarActivityBindingInflate.getRoot());
        ViewCompat.setOnApplyWindowInsetsListener(this.mBinding.getRoot(), (v, insets) -> insets);
    }

    /* JADX DEBUG: Method merged with bridge method: initView(Lcom/ledger/base/activity/BaseViewModel;)V */
    public void initView(DetailCalendarViewModel detailCalendarViewModel) {
        detailCalendarViewModel.setTime(new Date());
        setSupportActionBar(this.mBinding.toolbar);
        this.mTitleBinding = this.mBinding.layoutTitle;
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(this);
        ((SimpleItemAnimator) this.mBinding.rvList.getItemAnimator()).setSupportsChangeAnimations(false);
        this.mBinding.rvList.addItemDecoration(o1.a.f(this, 2.0f));
        this.mBinding.rvList.setLayoutManager(linearLayoutManager);
        this.mBinding.rvList.setOnItemLongClickListener(new j(this, detailCalendarViewModel));
        this.mBinding.rvList.setOnItemClickListener(new k(this, detailCalendarViewModel));
        this.mHeaderBinding = DetailCalendarHeaderBinding.inflate(getLayoutInflater(), this.mBinding.rvList, false);
        int iO = com.ledger.jz.core.state.l.o();
        if (iO == 1) {
            this.mHeaderBinding.rbHeatSpeeding.setChecked(true);
        } else if (iO == 2) {
            this.mHeaderBinding.rbHeatIncome.setChecked(true);
        } else if (iO == 3) {
            this.mHeaderBinding.rbHeatBalance.setChecked(true);
        } else {
            this.mHeaderBinding.rbHeatNone.setChecked(true);
        }
        this.mHeaderBinding.rgHeatMap.addOnButtonCheckedListener(new l(this));
        this.mBinding.rvList.addHeaderView(this.mHeaderBinding.getRoot());
        DetailCalendarAccountHeaderBinding detailCalendarAccountHeaderBindingInflate = DetailCalendarAccountHeaderBinding.inflate(getLayoutInflater(), this.mBinding.rvList, false);
        this.mAccountHeaderBinding = detailCalendarAccountHeaderBindingInflate;
        detailCalendarAccountHeaderBindingInflate.rvAccount.setLayoutManager(new LinearLayoutManager(this));
        this.mAccountHeaderBinding.rvAccount.addItemDecoration(o1.a.f(this, 2.0f));
        XxGroupAdapter.updateGroupCardWithLine(this.mAccountHeaderBinding.card, true);
        this.mAccountHeaderBinding.tvName.setText(com.ledger.jz.R.string.cycle_installment_repay_account);
        this.mBinding.rvList.addHeaderView(this.mAccountHeaderBinding.getRoot());
        this.mTitleBinding.tvTitle.setOnClickListener(new m(this, detailCalendarViewModel, 0));
        w3.a.a(this.mBinding.fab);
        if (com.ledger.jz.core.state.d.f9443b != 0) {
            com.ledger.jz.core.util.j.k(f1.b.j(BaseApplication.f1092a, 16.0f), this.mBinding.btnToday);
        } else {
            com.ledger.jz.core.util.j.k(f1.b.j(BaseApplication.f1092a, 88.0f), this.mBinding.btnToday);
        }
        int i10 = 1;
        this.mBinding.fab.setOnClickListener(new m(this, detailCalendarViewModel, i10));
        this.mHeaderBinding.calendar.setOnCalendarInterceptListener(new h(this));
        this.mHeaderBinding.calendar.setOnCalendarSelectListener(new h(this));
        this.mHeaderBinding.calendar.setOnMonthChangeListener(new g0(i10, this, detailCalendarViewModel));
        this.mHeaderBinding.calendar.c(detailCalendarViewModel.getYear(), detailCalendarViewModel.getMonth(), detailCalendarViewModel.getDay());
        updateWeekStart();
        this.mBinding.btnToday.setOnClickListener(new g(0, this));
        this.mVoiceRecordHelper.d(this, this.mBinding.fab);
        this.mVoiceRecordHelper.f9427b = new i(16, detailCalendarViewModel);
        com.ledger.jz.detail.base.l lVar = new com.ledger.jz.detail.base.l(this, this.mBinding.layoutEdit, detailCalendarViewModel, new h(this));
        this.mBatchUiHelper = lVar;
        lVar.a();
    }

    /* JADX DEBUG: Method merged with bridge method: initViewModel(Landroid/os/Bundle;)Lcom/ledger/base/activity/BaseViewModel; */
    public DetailCalendarViewModel initViewModel(Bundle bundle) {
        DetailCalendarViewModel detailCalendarViewModel = (DetailCalendarViewModel) new ViewModelProvider(this).get(DetailCalendarViewModel.class);
        detailCalendarViewModel.getGroupList().observe(this, new AnonymousClass2(detailCalendarViewModel));
        return detailCalendarViewModel;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r2v1, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r3v4, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r3v9, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    public void onActivityResult(int i10, int i11, @Nullable Intent intent) {
        super.onActivityResult(i10, i11, intent);
        if (i11 == -1 && intent != null && i10 == 0) {
            ((DetailCalendarViewModel) getViewModel()).setFilterModel((DetailFilterModel) intent.getParcelableExtra("result"));
            onEventDetailUpdate(new k3.g());
            MenuItem menuItem = this.mMenuItem;
            if (menuItem != null) {
                menuItem.setIcon((((DetailCalendarViewModel) getViewModel()).getFilterModel() == null || ((DetailCalendarViewModel) getViewModel()).getFilterModel().l()) ? com.ledger.jz.R.drawable.ic_action_filter : com.ledger.jz.R.drawable.ic_action_filter_check);
            }
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v0, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    public boolean onBackPressedCompat() {
        if (!((DetailCalendarViewModel) getViewModel()).isBatchMode()) {
            return false;
        }
        this.mBatchUiHelper.d(null);
        return true;
    }
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        da.e.b().i(this);
        ConfigEntity configEntityS = com.ledger.jz.core.state.d.s();
        int i10 = configEntityS.cdc + 1;
        configEntityS.cdc = i10;
        if (i10 > s5.a.q(30, -30)) {
            return;
        }
        com.ledger.jz.core.db.h.n(ConfigEntity.class).j(configEntityS);
    }
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(com.ledger.jz.R.menu.activity_menu_calendar, menu);
        this.mMenuItem = menu.findItem(com.ledger.jz.R.id.action_filter);
        return true;
    }
    public void onDestroy() {
        super.onDestroy();
        da.e.b().k(this);
        this.mVoiceRecordHelper.e();
    }

    /* JADX DEBUG: Multi-variable search result rejected for r1v1, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    @da.k(threadMode = ThreadMode.MAIN)
    public void onEventAccountUpdateEvent(z2.e eVar) {
        showContentLoading();
        ((DetailCalendarViewModel) getViewModel()).loadDataAll();
    }

    /* JADX DEBUG: Multi-variable search result rejected for r1v1, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    @da.k(threadMode = ThreadMode.MAIN)
    public void onEventDateChanged(com.ledger.jz.utils.f fVar) {
        showContentLoading();
        ((DetailCalendarViewModel) getViewModel()).loadDataAll();
    }

    /* JADX DEBUG: Multi-variable search result rejected for r2v2, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    @da.k(threadMode = ThreadMode.MAIN)
    public void onEventDetailTypeRename(k3.f fVar) {
        if (fVar.f7172a == 1) {
            showContentLoading();
            ((DetailCalendarViewModel) getViewModel()).loadDataAll();
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r2v2, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r2v4, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    @da.k(threadMode = ThreadMode.MAIN)
    public void onEventDetailUpdate(k3.g gVar) {
        if (gVar.f7173a == 4) {
            ((DetailCalendarViewModel) getViewModel()).selectNone();
            this.mBinding.layoutEdit.ckbAll.setChecked(false);
        }
        showContentLoading();
        ((DetailCalendarViewModel) getViewModel()).loadDataAll();
    }

    /* JADX DEBUG: Multi-variable search result rejected for r4v3, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    public boolean onOptionsItemSelected(@NonNull MenuItem menuItem) {
        if (menuItem.getItemId() == com.ledger.jz.R.id.action_filter) {
            startActivityForResult(SearchFilterActivity.create(this, ((DetailCalendarViewModel) getViewModel()).getFilterModel(), 5, 0), 0);
            return true;
        }
        if (menuItem.getItemId() != com.ledger.jz.R.id.action_setting) {
            return super.onOptionsItemSelected(menuItem);
        }
        new SettingDialog(this).show();
        return true;
    }
    public void onStart() {
        super.onStart();
        kotlin.reflect.w.z(this);
    }
    public void onStop() {
        super.onStop();
        this.mVoiceRecordHelper.f();
    }
    public boolean useSystemActionBar() {
        return false;
    }
}
