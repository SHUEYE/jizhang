package com.ledger.jz.main.home;

import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.OptIn;
import androidx.appcompat.widget.Toolbar;
import androidx.core.content.ContextCompat;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import com.ledger.jz.core.db.m;
import com.ledger.base.activity.BaseApplication;
import com.ledger.base.adapter.FootRecyclerViewAdapter;
import com.ledger.jz.base.XxLoadingFragment;
import com.ledger.jz.base.adapter.XxObjectAdapter;
import com.ledger.jz.base.adapter.XxViewHolder;
import com.ledger.jz.databinding.BudgetListItemBinding;
import com.ledger.jz.databinding.DetailListItemBinding;
import com.ledger.jz.databinding.MainHomeFragmentBinding;
import com.ledger.jz.databinding.MainHomeFragmentBudgetItemBinding;
import com.ledger.jz.databinding.MainHomeFragmentCalendarBinding;
import com.ledger.jz.databinding.MainHomeFragmentDetailListBinding;
import com.ledger.jz.databinding.MainHomeFragmentQuickEntryBinding;
import com.ledger.jz.databinding.MainHomeListFootBinding;
import com.ledger.jz.detail.DetailCreateActivity;
import com.ledger.jz.detail.DetailListActivity;
import com.ledger.jz.detail.search.SearchActivity;
import com.ledger.jz.detail.u0;
import com.ledger.jz.entity.AccountBookEntity;
import com.ledger.jz.entity.AppConfigEntity;
import com.ledger.jz.entity.BudgetItemEntity;
import com.ledger.jz.entity.DetailEntity;
import com.ledger.jz.entity.HomeOrderConfig;
import com.ledger.jz.entity.HomeOrderModel;
import com.ledger.jz.main.MainActivity;
import com.ledger.jz.main.entry.QuickEntryAdapter;
import com.ledger.jz.main.praise.PraiseModel;
import com.ledger.jz.main.vm.MainViewModel;
import com.ledger.jz.setting.auto.AutoSettingActivity;
import com.ledger.jz.setting.backup.BackupDialog;
import com.ledger.jz.setting.backup.worker.BackupService;
import com.ledger.jz.widget.appwidget.AppWidget;
import com.google.android.material.appbar.MaterialToolbar;
import com.google.android.material.card.MaterialCardView;
import com.umeng.cconfig.UMRemoteConfig;
import com.umeng.commonsdk.statistics.SdkVersion;
import da.k;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.z;
import kotlin.reflect.w;
import org.greenrobot.eventbus.ThreadMode;
import com.ledger.jz.core.event.q;
import com.ledger.jz.core.event.r;
import com.ledger.jz.core.event.s;
import com.ledger.jz.core.event.t;
import com.ledger.jz.core.event.u;
import com.ledger.jz.core.util.j;

/* JADX INFO: loaded from: classes3.dex */
public class HomeFragment extends XxLoadingFragment<HomeViewModel> {
    public DetailListWithFootAdapter mAdapter;
    public com.google.android.material.badge.BadgeDrawable mBackupBadge;
    public MenuItem mBackupMenuItem;
    public View mBackupProgress;
    public MainHomeFragmentBinding mBinding;
    public View mBudgetFootView;
    public MainHomeFragmentBudgetItemBinding mBudgetItemBinding;
    public BudgetListAdapter mBudgetListAdapter;
    public MainHomeFragmentCalendarBinding mCalendarBinding;
    public MainHomeFragmentDetailListBinding mDetailListBinding;
    public QuickEntryAdapter mQuickEntryAdapter;
    public MainHomeFragmentQuickEntryBinding mQuickEntryBinding;
    public final x3.d mVoiceRecordHelper = new x3.d();

    public class BudgetListAdapter extends XxObjectAdapter<BudgetItemEntity, ViewHolder> {
        public BudgetListAdapter(Context context, List<BudgetItemEntity> list) {
            super(context, list, 0);
        }

        /* JADX DEBUG: Method merged with bridge method: doBindViewHolder(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;II)V */
        /* JADX DEBUG: Method merged with bridge method: doBindViewHolder(Lcom/ledger/jz/base/adapter/XxViewHolder;II)V */
        public void doBindViewHolder(@NonNull ViewHolder viewHolder, int i10, int i11) {
            XxObjectAdapter.updateItemCard(viewHolder.binding.root, HomeFragment.this.mBudgetItemBinding.rvBudgetList.getFooterCount() + getItemCount(), i10);
            BudgetItemEntity item = getItem(i10);
            if (item != null) {
                z.s(HomeFragment.this.getContext(), item, viewHolder.binding, false, true);
            }
        }

        /* JADX DEBUG: Method merged with bridge method: doCreateViewHolder(Landroid/view/ViewGroup;I)Landroidx/recyclerview/widget/RecyclerView$ViewHolder; */
        @NonNull
        public ViewHolder doCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
            return new ViewHolder(LayoutInflater.from(this.mContext).inflate(com.ledger.jz.R.layout.budget_list_item, viewGroup, false));
        }
    }

    public class DetailListWithFootAdapter extends FootRecyclerViewAdapter<DetailEntity, DetailListWithFootViewHolder> {
        public DetailListWithFootAdapter(Context context, List<DetailEntity> list) {
            super(context, list, 0);
        }

        /* JADX DEBUG: Method merged with bridge method: doBindViewHolder(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;II)V */
        public void doBindViewHolder(@NonNull DetailListWithFootViewHolder detailListWithFootViewHolder, int i10, int i11) {
            if (i11 == 0) {
                DetailEntity item = getItem(i10);
                detailListWithFootViewHolder.mHelper.c(item, true, false, false);
                detailListWithFootViewHolder.mHelper.d(item, true, true);
                XxObjectAdapter.updateItemCard(detailListWithFootViewHolder.mBinding.root, getItemCount(), i10);
            }
        }

        /* JADX DEBUG: Method merged with bridge method: doCreateViewHolder(Landroid/view/ViewGroup;I)Landroidx/recyclerview/widget/RecyclerView$ViewHolder; */
        @NonNull
        public DetailListWithFootViewHolder doCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
            return i10 == 1 ? HomeFragment.this.new DetailListWithFootViewHolder(LayoutInflater.from(this.mContext).inflate(com.ledger.jz.R.layout.main_home_list_foot, viewGroup, false), i10) : HomeFragment.this.new DetailListWithFootViewHolder(LayoutInflater.from(this.mContext).inflate(com.ledger.jz.R.layout.detail_list_item, viewGroup, false), i10);
        }
    }

    public class DetailListWithFootViewHolder extends FootRecyclerViewAdapter.FootViewHolder {
        DetailListItemBinding mBinding;
        com.ledger.jz.detail.adapter.b mHelper;

        public DetailListWithFootViewHolder(View view, int i10) {
            super(view, i10);
            if (i10 != 0) {
                XxObjectAdapter.updateItemCard((MaterialCardView) view.findViewById(com.ledger.jz.R.id.root), 2, 1);
            } else {
                this.mBinding = DetailListItemBinding.bind(view);
                this.mHelper = new com.ledger.jz.detail.adapter.b(HomeFragment.this.getContext(), this.mBinding, true);
            }
        }
    }

    public static class ViewHolder extends XxViewHolder {
        BudgetListItemBinding binding;

        public ViewHolder(@NonNull View view) {
            super(view);
            this.binding = BudgetListItemBinding.bind(view);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clickAddButton() {
        startActivity(new Intent(getContext(), (Class<?>) DetailCreateActivity.class));
    }

    public void initContentLayout(boolean z4) {
        if(!z4)com.ledger.jz.ui.UiPackagePages.beforeHomeContent(this);
        j7.c.a("initContentLayout " + z4);
        HomeOrderConfig homeOrderConfigH = com.ledger.jz.core.state.d.s().h();
        if (!z4) {
            this.mBinding.contentLayout.removeAllViews();
        }
        int dimensionPixelSize = getResources().getDimensionPixelSize(com.ledger.jz.R.dimen.content_margin);
        int dimensionPixelSize2 = getResources().getDimensionPixelSize(com.ledger.jz.R.dimen.card_margin);
        Iterator<HomeOrderModel> it = homeOrderConfigH.list.iterator();
        while (it.hasNext()) {
            int i10 = it.next().type;
            if (i10 == 0) {
                if (z4) {
                    this.mDetailListBinding = MainHomeFragmentDetailListBinding.inflate(getLayoutInflater());
                }
                FrameLayout root = this.mDetailListBinding.getRoot();
                this.mBinding.contentLayout.addView(root);
                j.g(root, 0, dimensionPixelSize2, 0);
            } else if (i10 == 2) {
                if (z4) {
                    this.mBudgetItemBinding = MainHomeFragmentBudgetItemBinding.inflate(getLayoutInflater());
                }
                FrameLayout root2 = this.mBudgetItemBinding.getRoot();
                this.mBinding.contentLayout.addView(root2);
                j.g(root2, dimensionPixelSize, dimensionPixelSize2, dimensionPixelSize);
            } else if (i10 == 3) {
                if (z4) {
                    this.mQuickEntryBinding = MainHomeFragmentQuickEntryBinding.inflate(getLayoutInflater());
                }
                MaterialCardView root3 = this.mQuickEntryBinding.getRoot();
                this.mBinding.contentLayout.addView(root3);
                j.g(root3, dimensionPixelSize, dimensionPixelSize2, dimensionPixelSize);
            } else if (i10 == 8) {
                if (z4) {
                    this.mCalendarBinding = MainHomeFragmentCalendarBinding.inflate(getLayoutInflater());
                }
                MaterialCardView root4 = this.mCalendarBinding.getRoot();
                this.mBinding.contentLayout.addView(root4);
                j.g(root4, dimensionPixelSize, dimensionPixelSize2, dimensionPixelSize);
            }
        }
        if(!z4)com.ledger.jz.ui.UiLayouts.home(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onHomeRefresh() {
        int i10 = com.ledger.jz.core.state.d.s().i();
        if (i10 == 1) {
            this.mBinding.refresh.setRefreshing(false);
            BackupDialog.showDialog(getXxActivity(), true);
            return;
        }
        if (i10 == 2) {
            this.mBinding.refresh.setRefreshing(false);
            BackupService.b(getContext(), true);
        } else if (i10 == 3) {
            this.mBinding.refresh.setRefreshing(false);
            clickAddButton();
        } else if (i10 != 4) {
            m.h();
        } else {
            this.mBinding.refresh.setRefreshing(false);
            DetailListActivity.start(getActivity());
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v0, resolved type: ViewModel */
    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public void showBackupGuideOrPraise() {
        int backupGuide = ((HomeViewModel) getViewModel()).getBackupGuide();
        if (backupGuide != 0) {
            this.mBinding.layoutPraise.setVisibility(8);
            this.mBinding.layoutBackup.setVisibility(0);
            if (backupGuide == 1) {
                this.mBinding.layoutBackup.removeCloseButton();
                this.mBinding.layoutBackup.setText(com.ledger.jz.R.string.setting_backup_guide_msg);
                return;
            }
            this.mBinding.layoutBackup.showCloseButton();
            if (backupGuide == 3) {
                this.mBinding.layoutBackup.setText(com.ledger.jz.R.string.setting_backup_guide_web_ali);
                this.mBinding.layoutBackup.setOnClickCloseButtonListener(new a(this, 13));
                return;
            } else {
                if (backupGuide == 2) {
                    this.mBinding.layoutBackup.setText(com.ledger.jz.R.string.setting_backup_guide_web_no_auto);
                    this.mBinding.layoutBackup.setOnClickCloseButtonListener(new a(this, 14));
                    return;
                }
                return;
            }
        }
        this.mBinding.layoutBackup.setVisibility(8);
        if (this.mBinding.layoutPraise.getVisibility() != 0) {
            Context context = getContext();
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (Math.abs(jCurrentTimeMillis - kotlin.text.m.c) < 10800000) {
                w.K("PraiseHelper last");
                return;
            }
            kotlin.text.m.c = jCurrentTimeMillis;
            if (com.bumptech.glide.c.d(BaseApplication.f1092a).contains("beta")) {
                return;
            }
            if (AppConfigEntity.a("praise_finish", false)) {
                w.K("PraiseHelper db");
                return;
            }
            if (false) {
                PraiseModel praiseModel = (PraiseModel) com.ledger.jz.utils.a.b(PraiseModel.class, com.ledger.jz.core.state.d.q("praise_data", ""));
                if (praiseModel != null) {
                    if (praiseModel.finish) {
                        w.K("PraiseHelper finish");
                        return;
                    } else if (praiseModel.count >= 3) {
                        w.K("PraiseHelper count");
                        return;
                    } else if (praiseModel.time > 0 && com.ledger.jz.setting.cycle.m.j(new Date(praiseModel.time), new Date()) < 21) {
                        w.K("PraiseHelper time");
                        return;
                    }
                }
                if (AutoSettingActivity.canUse() && com.ledger.jz.core.state.d.g && !k0.a.y(context)) {
                    w.K("PraiseHelper auto");
                    return;
                }
                int iJ = com.ledger.jz.setting.cycle.m.j(new Date(), new Date(com.ledger.jz.core.state.d.o("praise_init_time", jCurrentTimeMillis)));
                w.K("PraiseHelper installDay " + iJ);
                if (iJ < 3 || com.ledger.jz.core.db.h.q() <= 10) {
                    return;
                }
                this.mBinding.layoutPraise.setVisibility(0);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showDeleteDialog(int i10, DetailEntity detailEntity) {
        com.ledger.jz.account.vm.b.u(getXxActivity(), detailEntity, true, new h(this, detailEntity, i10, 0));
    }

    public void updateCover() {
        int color;
        int color2;
        AccountBookEntity accountBookEntityA = com.ledger.jz.core.state.d.s().a();
        com.ledger.jz.utils.b.m(getActivity(), accountBookEntityA.icon, this.mBinding.imgTop);
        if (accountBookEntityA.useCount == 1) {
            color = getColor(com.ledger.jz.R.color.main_app_bar_text_content2);
            color2 = getColor(com.ledger.jz.R.color.main_app_bar_text_title2);
        } else {
            color = getColor(com.ledger.jz.R.color.main_app_bar_text_content);
            color2 = getColor(com.ledger.jz.R.color.main_app_bar_text_title);
        }
        this.mBinding.tvMonthBalance1.setTextColor(color);
        this.mBinding.tvMonthBalance2.setTextColor(color);
        this.mBinding.tvMonthIncome.setTextColor(color);
        this.mBinding.tvMonthSpeeding.setTextColor(color);
        this.mBinding.tvTitle1.setTextColor(color2);
        this.mBinding.tvTitle2.setTextColor(color2);
        this.mBinding.tvTitle3.setTextColor(color2);
        onEventBookHideChangedEvent(new com.ledger.jz.core.event.c(com.ledger.jz.core.state.d.I));
    
        com.ledger.jz.ui.UiLayouts.home(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateListView(List<DetailEntity> list) {
        DetailListWithFootAdapter detailListWithFootAdapter = this.mAdapter;
        if (detailListWithFootAdapter != null) {
            detailListWithFootAdapter.updateData(list);
            return;
        }
        DetailListWithFootAdapter detailListWithFootAdapter2 = new DetailListWithFootAdapter(getContext(), list);
        this.mAdapter = detailListWithFootAdapter2;
        detailListWithFootAdapter2.setOnItemClickListener(new d(this));
        this.mAdapter.setOnItemLongClickListener(new d(this));
        this.mDetailListBinding.rvList.setAdapter(this.mAdapter);
        com.ledger.jz.ui.UiPackagePages.home(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateMonthInfo(i iVar) {
        this.mBinding.tvMonthSpeeding.setText(com.ledger.jz.utils.b.e(iVar.f2005a));
        this.mBinding.tvMonthIncome.setText(com.ledger.jz.utils.b.e(iVar.f2006b));
        String strE = com.ledger.jz.utils.b.e(iVar.c);
        if (strE.indexOf(".") != -1) {
            this.mBinding.tvMonthBalance1.setText(strE.substring(0, strE.indexOf(".")));
            this.mBinding.tvMonthBalance2.setText(strE.substring(strE.indexOf(".")));
        } else {
            this.mBinding.tvMonthBalance1.setText(strE);
            this.mBinding.tvMonthBalance2.setText("");
        }
        this.mBinding.tvTitle1.setText(com.ledger.jz.core.state.d.s().b().getH1Name());
        this.mBinding.tvTitle2.setText(com.ledger.jz.core.state.d.s().b().getH2Name());
        this.mBinding.tvTitle3.setText(com.ledger.jz.core.state.d.s().b().getH3Name());
        MaterialCardView materialCardView = this.mBinding.cardTop;
        com.ledger.jz.ui.UiLayouts.home(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateQuickEntry() {
        boolean zBefore = true;
        if (!AppConfigEntity.a("home_show_quick_entry", true)) {
            this.mQuickEntryBinding.getRoot().setVisibility(8);
            return;
        }
        this.mQuickEntryBinding.getRoot().setVisibility(0);
        ArrayList arrayListB = com.ledger.jz.main.entry.d.b(getContext(), true);
        QuickEntryAdapter quickEntryAdapter = this.mQuickEntryAdapter;
        if (quickEntryAdapter == null) {
            QuickEntryAdapter quickEntryAdapter2 = new QuickEntryAdapter(getContext(), arrayListB, false);
            this.mQuickEntryAdapter = quickEntryAdapter2;
            this.mQuickEntryBinding.rvList.setAdapter(quickEntryAdapter2);
        } else {
            quickEntryAdapter.updateData(arrayListB);
        }
        if (!o1.a.f7875i) {
            if (com.ledger.jz.core.state.d.s().useDayCache > 30) {
                try {
                    zBefore = new Date().before(o1.h.l("2026-03-05", "yyyy-MM-dd"));
                } catch (Exception unused) {
                    zBefore = false;
                }
            }
            if (!zBefore) {
                this.mQuickEntryBinding.tvQuickTip.setVisibility(0);
                return;
            }
        }
        this.mQuickEntryBinding.tvQuickTip.setVisibility(8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateTodayInfo(w3.b bVar) {
        this.mCalendarBinding.imgIcon.setImageResource(bVar.d ? com.ledger.jz.R.drawable.ic_today : com.ledger.jz.R.drawable.ic_today_empty);
        this.mCalendarBinding.tvToday.setText(bVar.f9222a);
        this.mCalendarBinding.tvTodayIncome.setText(com.ledger.jz.utils.b.g(bVar.c));
        this.mCalendarBinding.tvTodayIncome.setTextColor(DetailEntity.q(getContext(), 1, 0, false));
        this.mCalendarBinding.tvTodaySpeeding.setText(com.ledger.jz.utils.b.g(bVar.f9223b));
        this.mCalendarBinding.tvTodaySpeeding.setTextColor(DetailEntity.q(getContext(), 0, 0, false));
    }
    public View inflateLayoutView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup) {
        MainHomeFragmentBinding mainHomeFragmentBindingInflate = MainHomeFragmentBinding.inflate(layoutInflater, viewGroup, false);
        this.mBinding = mainHomeFragmentBindingInflate;
        return mainHomeFragmentBindingInflate.getRoot();
    }

    /* JADX DEBUG: Method merged with bridge method: initView(Landroid/view/View;Lcom/ledger/base/activity/BaseViewModel;)V */
    public void initView(View view, HomeViewModel homeViewModel) {
        initContentLayout(true);
        updateCover();
        this.mBinding.title.tvTitle.setText(com.ledger.jz.core.state.d.s().a().name);
        this.mBackupMenuItem = this.mBinding.toolbar.getMenu().findItem(com.ledger.jz.R.id.action_backup);
        com.google.android.material.badge.BadgeDrawable aVar = com.google.android.material.badge.BadgeDrawable.create(getContext());
        this.mBackupBadge = aVar;
        MaterialToolbar materialToolbar = this.mBinding.toolbar;
        materialToolbar.post(() -> com.google.android.material.badge.BadgeUtils.attachBadgeDrawable(aVar, materialToolbar, com.ledger.jz.R.id.action_backup));
        boolean z4 = !com.ledger.jz.core.state.d.b("home_backup_click", false);
        this.mBackupBadge.setVisible(z4);
        View viewInflate = getLayoutInflater().inflate(com.ledger.jz.R.layout.main_home_backup_menu, (ViewGroup) null);
        this.mBackupProgress = viewInflate;
        viewInflate.setOnClickListener(new u0(2));
        this.mBinding.toolbar.setNavigationOnClickListener(new a(this, 0));
        this.mBinding.toolbar.setOnMenuItemClickListener(new Toolbar.OnMenuItemClickListener() { // from class: com.ledger.jz.main.home.HomeFragment.11
            public boolean onMenuItemClick(MenuItem menuItem) {
                if (menuItem.getItemId() != com.ledger.jz.R.id.action_backup) {
                    if (menuItem.getItemId() != com.ledger.jz.R.id.action_search) {
                        return false;
                    }
                    HomeFragment.this.startActivity(new Intent(HomeFragment.this.getActivity(), (Class<?>) SearchActivity.class));
                    return true;
                }
                if (HomeFragment.this.mBackupBadge.isVisible()) {
                    HomeFragment.this.mBackupBadge.setVisible(false);
                    com.ledger.jz.core.state.d.A(Boolean.TRUE, "home_backup_click");
                }
                BackupDialog.showDialog(HomeFragment.this.getXxActivity(), true);
                return true;
            }
        });
        this.mBinding.layoutDraft.removeCloseButton();
        this.mBinding.layoutDraft.setOnClickListener(new a(this, 1));
        this.mBinding.layoutSms.removeCloseButton();
        this.mBinding.layoutSms.setOnClickListener(new a(this, 2));
        this.mBinding.layoutBackup.setOnClickListener(new a(this, 3));
        this.mBinding.layoutRecycle.setOnClickListener(new a(this, 4));
        if (com.ledger.jz.core.state.d.b("show_home_setting_tip", false)) {
            this.mBinding.homeSettingTip.getRoot().setVisibility(8);
        } else {
            this.mBinding.homeSettingTip.tvTip.setText("点击封面可进入首页设置");
            this.mBinding.homeSettingTip.getRoot().setVisibility(0);
        }
        this.mBinding.cardTop.setOnClickListener(new c4.a(8, this, homeViewModel));
        this.mDetailListBinding.mainEmptyView.setOnClickListener(new a(this, 5));
        this.mDetailListBinding.rvList.addItemDecoration(o1.a.f(getContext(), 2.0f));
        MainHomeFragmentDetailListBinding mainHomeFragmentDetailListBinding = this.mDetailListBinding;
        mainHomeFragmentDetailListBinding.rvList.setEmptyView(mainHomeFragmentDetailListBinding.mainEmptyView, 1);
        this.mDetailListBinding.rvList.setLayoutManager(new LinearLayoutManager(getContext()));
        this.mCalendarBinding.layoutToday.setOnClickListener(new a(this, 6));
        this.mBudgetItemBinding.rvBudgetList.setLayoutManager(new LinearLayoutManager(getContext()));
        this.mBudgetItemBinding.rvBudgetList.addItemDecoration(o1.a.f(getContext(), 2.0f));
        MainHomeFragmentBudgetItemBinding mainHomeFragmentBudgetItemBinding = this.mBudgetItemBinding;
        mainHomeFragmentBudgetItemBinding.rvBudgetList.setEmptyView(mainHomeFragmentBudgetItemBinding.emptyView);
        this.mBudgetItemBinding.rvBudgetList.setOnItemClickListener(new b(this));
        this.mBudgetItemBinding.rvBudgetList.setOnItemLongClickListener(new c(this));
        this.mBudgetItemBinding.emptyView.setOnClickListener(new a(this, 7));
        MainHomeListFootBinding mainHomeListFootBindingInflate = MainHomeListFootBinding.inflate(getLayoutInflater(), this.mBudgetItemBinding.rvBudgetList, false);
        j.j(mainHomeListFootBindingInflate.getRoot());
        mainHomeListFootBindingInflate.tvFooterName.setText(com.ledger.jz.R.string.home_budget_list_foot);
        XxObjectAdapter.updateItemCard(mainHomeListFootBindingInflate.getRoot(), 2, 1);
        mainHomeListFootBindingInflate.getRoot().setOnClickListener(new a(this, 8));
        this.mBudgetFootView = mainHomeListFootBindingInflate.getRoot();
        s sVar = new s();
        sVar.f8396a = AppConfigEntity.a("hide_budget_more", false);
        onHomeHideBudgetMoreChangedEvent(sVar);
        this.mQuickEntryBinding.rvList.setLayoutManager(new GridLayoutManager(getContext(), com.ledger.jz.main.entry.d.c()));
        this.mQuickEntryBinding.rvList.setOnItemClickListener(new d(this));
        this.mQuickEntryBinding.rvList.setLongPressDragEnabled(true, new e(this));
        this.mQuickEntryBinding.tvQuickTip.setOnClickListener(new a(this, 9));
        w3.a.a(this.mBinding.fab);
        this.mBinding.fab.setOnClickListener(new a(this, 10));
        this.mVoiceRecordHelper.d(getXxActivity(), this.mBinding.fab);
        this.mBinding.refresh.setOnRefreshListener(new SwipeRefreshLayout.OnRefreshListener() { // from class: com.ledger.jz.main.home.HomeFragment.27
            public void onRefresh() {
                HomeFragment.this.onHomeRefresh();
            }
        });
        this.mBinding.layoutPraise.setOnClickListener(new a(this, 11));
        this.mBinding.layoutPraise.setOnClickCloseButtonListener(new a(this, 12));
    
        com.ledger.jz.ui.UiLayouts.home(this);
    }

    /* JADX DEBUG: Method merged with bridge method: initViewModel()Lcom/ledger/base/activity/BaseViewModel; */
    public HomeViewModel initViewModel() {
        HomeViewModel homeViewModel = (HomeViewModel) new ViewModelProvider(this).get(HomeViewModel.class);
        homeViewModel.getMonthDataModel().observe(this, new Observer<i>() { // from class: com.ledger.jz.main.home.HomeFragment.1
            /* JADX DEBUG: Method merged with bridge method: onChanged(Ljava/lang/Object;)V */
            public void onChanged(i iVar) {
                HomeFragment.this.updateMonthInfo(iVar);
            }
        });
        homeViewModel.getDetailList().observe(this, new Observer<List<DetailEntity>>() { // from class: com.ledger.jz.main.home.HomeFragment.2
            /* JADX DEBUG: Method merged with bridge method: onChanged(Ljava/lang/Object;)V */
            public void onChanged(List<DetailEntity> list) {
                HomeFragment.this.updateListView(list);
                HomeFragment.this.showBackupGuideOrPraise();
            }
        });
        homeViewModel.getTodayData().observe(this, new Observer<w3.b>() { // from class: com.ledger.jz.main.home.HomeFragment.3
            /* JADX DEBUG: Method merged with bridge method: onChanged(Ljava/lang/Object;)V */
            public void onChanged(w3.b bVar) {
                HomeFragment.this.updateTodayInfo(bVar);
            }
        });
        homeViewModel.getLoadData().observe(this, new Observer<Void>() { // from class: com.ledger.jz.main.home.HomeFragment.4
            /* JADX DEBUG: Method merged with bridge method: onChanged(Ljava/lang/Object;)V */
            public void onChanged(Void r2) {
                HomeFragment.this.updateQuickEntry();
                HomeFragment.this.dismissContentLoading();
                HomeFragment.this.mBinding.refresh.setRefreshing(false);
            }
        });
        homeViewModel.getRecycleTip().observe(this, new Observer<Boolean>() { // from class: com.ledger.jz.main.home.HomeFragment.5
            /* JADX DEBUG: Method merged with bridge method: onChanged(Ljava/lang/Object;)V */
            public void onChanged(Boolean bool) {
                if (bool.booleanValue()) {
                    HomeFragment.this.mBinding.layoutRecycle.setVisibility(0);
                } else {
                    HomeFragment.this.mBinding.layoutRecycle.setVisibility(8);
                }
            }
        });
        homeViewModel.getSmsData().observe(this, new Observer<Long>() { // from class: com.ledger.jz.main.home.HomeFragment.6
            /* JADX DEBUG: Method merged with bridge method: onChanged(Ljava/lang/Object;)V */
            public void onChanged(Long l7) {
                if (l7.longValue() <= 0) {
                    HomeFragment.this.mBinding.layoutSms.setVisibility(8);
                } else {
                    HomeFragment.this.mBinding.layoutSms.setVisibility(0);
                    HomeFragment.this.mBinding.layoutSms.setText(HomeFragment.this.getString(com.ledger.jz.R.string.sms_home_tip, l7));
                }
            }
        });
        homeViewModel.getDraftData().observe(this, new Observer<Long>() { // from class: com.ledger.jz.main.home.HomeFragment.7
            /* JADX DEBUG: Method merged with bridge method: onChanged(Ljava/lang/Object;)V */
            public void onChanged(Long l7) {
                if (l7.longValue() <= 0) {
                    HomeFragment.this.mBinding.layoutDraft.setVisibility(8);
                } else {
                    HomeFragment.this.mBinding.layoutDraft.setVisibility(0);
                    HomeFragment.this.mBinding.layoutDraft.setText(HomeFragment.this.getString(com.ledger.jz.R.string.auto_draft_home_tip, l7));
                }
            }
        });
        homeViewModel.getBudgetItemList().observe(this, new Observer<List<BudgetItemEntity>>() { // from class: com.ledger.jz.main.home.HomeFragment.8
            /* JADX DEBUG: Method merged with bridge method: onChanged(Ljava/lang/Object;)V */
            public void onChanged(List<BudgetItemEntity> list) {
                if (com.ledger.jz.core.state.d.v() || com.ledger.jz.core.state.d.s().hideBudgetItem) {
                    HomeFragment.this.mBudgetItemBinding.cardBudget.setVisibility(8);
                    return;
                }
                HomeFragment.this.mBudgetItemBinding.cardBudget.setVisibility(0);
                if (HomeFragment.this.mBudgetListAdapter != null) {
                    HomeFragment.this.mBudgetListAdapter.updateData(list);
                    com.ledger.jz.ui.UiPackagePages.home(HomeFragment.this);
                    return;
                }
                HomeFragment homeFragment = HomeFragment.this;
                homeFragment.mBudgetListAdapter = homeFragment.new BudgetListAdapter(homeFragment.getContext(), list);
                HomeFragment.this.mBudgetItemBinding.rvBudgetList.setAdapter(HomeFragment.this.mBudgetListAdapter);
                com.ledger.jz.ui.UiPackagePages.home(HomeFragment.this);
            }
        });
        return homeViewModel;
    }
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        da.e.b().i(this);
    }
    public void onDestroy() {
        super.onDestroy();
        da.e.b().k(this);
        this.mVoiceRecordHelper.e();
    }

    @k(threadMode = ThreadMode.MAIN)
    public void onEventAccountUpdateEvent(z2.e eVar) {
        if (eVar.f9570a && com.ledger.jz.core.state.d.f9461q) {
            com.ledger.jz.core.util.g.a(new g(this, 1));
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r1v1, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    @k(threadMode = ThreadMode.MAIN)
    public void onEventAutoDraftUpdateEvent(z3.a aVar) {
        ((HomeViewModel) getViewModel()).loadDraftData();
    }

    /* JADX DEBUG: Multi-variable search result rejected for r2v2, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    @k(threadMode = ThreadMode.MAIN)
    public void onEventBookChangedEvent(e3.c cVar) {
        MainHomeFragmentBinding mainHomeFragmentBinding = this.mBinding;
        if (mainHomeFragmentBinding != null) {
            mainHomeFragmentBinding.title.tvTitle.setText(com.ledger.jz.core.state.d.s().a().name);
            updateCover();
        }
        ((HomeViewModel) getViewModel()).loadData();
    }

    @k(threadMode = ThreadMode.MAIN)
    public void onEventBookCoverUpdateEvent(e3.a aVar) {
        updateCover();
    }

    @k(threadMode = ThreadMode.MAIN)
    public void onEventBookHideChangedEvent(com.ledger.jz.core.event.c cVar) {
        if (cVar.f8393a) {
            this.mBinding.title.tvTitle.setCompoundDrawables(null, null, null, null);
            this.mBinding.title.tvTitle.setOnClickListener(new a(this, 15));
            return;
        }
        TextView textView = this.mBinding.title.tvTitle;
        Drawable drawable = ContextCompat.getDrawable(textView.getContext(), com.ledger.jz.R.drawable.ic_menu_down);
        if (drawable != null) {
            drawable.setBounds(0, 0, drawable.getMinimumWidth(), drawable.getMinimumHeight());
            textView.setCompoundDrawables(null, null, drawable, null);
        }
        this.mBinding.title.tvTitle.setOnClickListener(new a(this, 16));
    }

    @k(threadMode = ThreadMode.MAIN)
    public void onEventBookUpdateEvent(e3.b bVar) {
        this.mBinding.title.tvTitle.setText(com.ledger.jz.core.state.d.s().a().name);
        updateCover();
        AppWidget.b();
    }

    /* JADX DEBUG: Multi-variable search result rejected for r1v1, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r1v3, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    @k(threadMode = ThreadMode.MAIN)
    public void onEventBudgetItemUpdateEvent(r3.a aVar) {
        ((HomeViewModel) getViewModel()).loadMonthData();
        ((HomeViewModel) getViewModel()).loadBudgetData();
    }

    /* JADX DEBUG: Multi-variable search result rejected for r1v1, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    @k(threadMode = ThreadMode.MAIN)
    public void onEventBudgetStateChanged(com.ledger.jz.core.event.e eVar) {
        ((HomeViewModel) getViewModel()).loadBudgetData();
    }

    @k(threadMode = ThreadMode.MAIN)
    public void onEventCycleUpdate(o4.a aVar) {
        updateQuickEntry();
    }

    /* JADX DEBUG: Multi-variable search result rejected for r1v1, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r1v6, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    @k(threadMode = ThreadMode.MAIN)
    public void onEventDateChanged(com.ledger.jz.utils.f fVar) {
        ((HomeViewModel) getViewModel()).loadData();
        if (getActivity() != null) {
            ((MainViewModel) ((MainActivity) getActivity()).getViewModel()).requestNetworkTime();
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r2v2, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    @k(threadMode = ThreadMode.MAIN)
    public void onEventDetailStyleChangedEvent(com.ledger.jz.core.event.h hVar) {
        DetailListWithFootAdapter detailListWithFootAdapter = this.mAdapter;
        if (detailListWithFootAdapter != null && detailListWithFootAdapter.getData() != null) {
            this.mAdapter.notifyDataSetChanged();
        }
        if (hVar.f8395a == 4) {
            w3.b value = ((HomeViewModel) getViewModel()).getTodayData().getValue();
            if (value != null) {
                updateTodayInfo(value);
            }
            BudgetListAdapter budgetListAdapter = this.mBudgetListAdapter;
            if (budgetListAdapter != null) {
                budgetListAdapter.notifyDataSetChanged();
            }
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r2v2, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    @k(threadMode = ThreadMode.MAIN)
    public void onEventDetailTypeRename(k3.f fVar) {
        if (fVar.f7172a == 1) {
            ((HomeViewModel) getViewModel()).loadData();
        }
    }

    @k(threadMode = ThreadMode.MAIN)
    public void onEventHideIncomeBigTypeChangedEvent(com.ledger.jz.core.event.l lVar) {
        QuickEntryAdapter quickEntryAdapter = this.mQuickEntryAdapter;
        if (quickEntryAdapter != null) {
            quickEntryAdapter.notifyDataSetChanged();
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r1v1, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    @k(threadMode = ThreadMode.MAIN)
    public void onEventHomeDataSettingChangedEvent(q qVar) {
        ((HomeViewModel) getViewModel()).loadData();
    }

    @k(threadMode = ThreadMode.MAIN)
    public void onEventHomeDetailCountChangedEvent(r rVar) {
        this.mBinding.appBarLayout.setExpanded(true, false);
        com.ledger.jz.core.util.g.a(new g(this, 0));
    }

    @k(threadMode = ThreadMode.MAIN)
    public void onEventHomeOrderChangedEvent(t tVar) {
        initContentLayout(false);
    }

    /* JADX DEBUG: Multi-variable search result rejected for r1v1, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    @k(threadMode = ThreadMode.MAIN)
    public void onEventMonthStartDayChangedEvent(u uVar) {
        ((HomeViewModel) getViewModel()).loadData();
    }

    /* JADX DEBUG: Multi-variable search result rejected for r1v1, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    @k(threadMode = ThreadMode.MAIN)
    public void onEventSmsUpdateEvent(z3.b bVar) {
        ((HomeViewModel) getViewModel()).loadSmsData();
    }

    /* JADX DEBUG: Multi-variable search result rejected for r1v1, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    @k(threadMode = ThreadMode.MAIN)
    public void onEventUpdateList(k3.g gVar) {
        ((HomeViewModel) getViewModel()).loadData();
    }

    /* JADX DEBUG: Multi-variable search result rejected for r3v4, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    @k(threadMode = ThreadMode.MAIN)
    public void onEventVipChanged(o5.b bVar) {
        com.ledger.jz.utils.b.m(getActivity(), com.ledger.jz.core.state.d.s().a().icon, this.mBinding.imgTop);
        ((HomeViewModel) getViewModel()).loadBudgetData();
        updateQuickEntry();
    }

    @k(threadMode = ThreadMode.MAIN)
    public void onEventWebBackupEvent(f4.b bVar) {
        if (bVar.f6274a) {
            this.mBackupMenuItem.setActionView(this.mBackupProgress);
            this.mBackupProgress.setVisibility(0);
        } else {
            this.mBackupProgress.setVisibility(8);
            this.mBackupMenuItem.setActionView((View) null);
        }
    }

    @k(threadMode = ThreadMode.MAIN)
    public void onFabPositionChangedEvent(com.ledger.jz.core.event.j jVar) {
        w3.a.a(this.mBinding.fab);
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v0, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    @k(threadMode = ThreadMode.MAIN)
    public void onHomeHideBudgetMoreChangedEvent(s sVar) {
        ((HomeViewModel) getViewModel()).setHideBudgetMore(sVar.f8396a);
        if (sVar.f8396a) {
            if (this.mBudgetItemBinding.rvBudgetList.getFooterCount() > 0) {
                this.mBudgetItemBinding.rvBudgetList.removeFooterView(this.mBudgetFootView);
            }
        } else if (this.mBudgetItemBinding.rvBudgetList.getFooterCount() == 0) {
            this.mBudgetItemBinding.rvBudgetList.addFooterView(this.mBudgetFootView);
        }
        BudgetListAdapter budgetListAdapter = this.mBudgetListAdapter;
        if (budgetListAdapter != null) {
            budgetListAdapter.notifyDataSetChanged();
        }
    }
    public void onStart() {
        super.onStart();
        showBackupGuideOrPraise();
    }
    public void onStop() {
        super.onStop();
        this.mVoiceRecordHelper.f();
    }
}
