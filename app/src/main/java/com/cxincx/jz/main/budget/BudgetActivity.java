package com.cxincx.jz.main.budget;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import androidx.annotation.NonNull;
import androidx.fragment.app.FragmentManager;
import com.cxincx.base.activity.BaseApplication;
import com.cxincx.base.activity.BaseViewModel;
import com.cxincx.base.view.SimpleOnPageChangeListener;
import com.cxincx.jz.base.XxActivity;
import com.cxincx.jz.databinding.BudgetActivityBinding;
import com.cxincx.jz.entity.AppConfigEntity;
import com.cxincx.jz.main.budget.vm.BudgetViewModel;
import com.cxincx.jz.setting.HelpActivity;
import com.ogaclejapan.smarttablayout.utils.v4.FragmentPagerItemAdapter;
import com.ogaclejapan.smarttablayout.utils.v4.FragmentPagerItems;

/* JADX INFO: loaded from: classes3.dex */
public class BudgetActivity extends XxActivity<BaseViewModel> {
    public BudgetActivityBinding mBinding;

    /* JADX INFO: Access modifiers changed from: private */
    public void add(int i10) {
        if (i10 == 2) {
            o1.a.w(this, 37, new a(this, 0), null, true);
        } else if (i10 == 1) {
            o1.a.w(this, 52, new a(this, 1), null, true);
        } else {
            o1.a.w(this, 3, new b(i10, 0, this), null, true);
        }
    }

    public static void start(Context context) {
        Intent intent = new Intent(context, (Class<?>) BudgetActivity.class);
        intent.putExtra("init", AppConfigEntity.b(BudgetViewModel.KEY_TAB, 0));
        intent.putExtra("init2", false);
        context.startActivity(intent);
    }

    public static void start(Context context, int i10, boolean z4) {
        Intent intent = new Intent(context, (Class<?>) BudgetActivity.class);
        intent.putExtra("init", i10);
        intent.putExtra("init2", z4);
        context.startActivity(intent);
    }
    public void initContentView() {
        BudgetActivityBinding budgetActivityBindingInflate = BudgetActivityBinding.inflate(getLayoutInflater());
        this.mBinding = budgetActivityBindingInflate;
        setContentView(budgetActivityBindingInflate.getRoot());
    }
    public void initView(BaseViewModel baseViewModel) {
        setSupportActionBar(this.mBinding.toolbar);
        boolean booleanExtra = getIntent().getBooleanExtra("init2", false);
        u2.b.a(f1.b.j(BaseApplication.f1092a, 16.0f), this.mBinding.fab);
        if (booleanExtra) {
            this.mBinding.fab.setVisibility(8);
            setTitle(com.cxincx.jz.R.string.budget_show_hide);
        } else {
            this.mBinding.fab.setOnClickListener(new com.cxincx.jz.book.a(13, this));
        }
        Bundle bundle = new Bundle();
        bundle.putInt("init", 0);
        bundle.putBoolean("init2", booleanExtra);
        Bundle bundle2 = new Bundle();
        bundle2.putInt("init", 1);
        bundle2.putBoolean("init2", booleanExtra);
        Bundle bundle3 = new Bundle();
        bundle3.putInt("init", 2);
        bundle3.putBoolean("init2", booleanExtra);
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        i7.b bVarWith = FragmentPagerItems.with(this);
        bVarWith.a(com.cxincx.jz.R.string.budget_speeding, BudgetFragment.class, bundle);
        bVarWith.a(com.cxincx.jz.R.string.budget_income, BudgetFragment.class, bundle2);
        bVarWith.a(com.cxincx.jz.R.string.budget_balance, BudgetFragment.class, bundle3);
        FragmentPagerItemAdapter fragmentPagerItemAdapter = new FragmentPagerItemAdapter(supportFragmentManager, bVarWith.f6501a);
        this.mBinding.viewpager.setOffscreenPageLimit(3);
        this.mBinding.viewpager.setAdapter(fragmentPagerItemAdapter);
        BudgetActivityBinding budgetActivityBinding = this.mBinding;
        budgetActivityBinding.tabs.setupWithViewPager(budgetActivityBinding.viewpager);
        this.mBinding.viewpager.setCurrentItem(getIntent().getIntExtra("init", 0));
        if (booleanExtra) {
            return;
        }
        this.mBinding.viewpager.addOnPageChangeListener(new SimpleOnPageChangeListener() { // from class: com.cxincx.jz.main.budget.BudgetActivity.2
            public void onPageSelected(int i10) {
                AppConfigEntity.d(Integer.valueOf(i10), BudgetViewModel.KEY_TAB);
            }
        });
    }
    public BaseViewModel initViewModel(Bundle bundle) {
        return null;
    }
    public boolean onCreateOptionsMenu(Menu menu) {
        if (getIntent().getBooleanExtra("init2", false)) {
            return true;
        }
        getMenuInflater().inflate(com.cxincx.jz.R.menu.activity_menu_budget, menu);
        return true;
    }
    public boolean onOptionsItemSelected(@NonNull MenuItem menuItem) {
        if (menuItem.getItemId() == com.cxincx.jz.R.id.action_show_hidden) {
            start(this, 0, true);
            return true;
        }
        if (menuItem.getItemId() != com.cxincx.jz.R.id.action_info) {
            return super.onOptionsItemSelected(menuItem);
        }
        HelpActivity.start(this, "file:///android_asset/support/common/14.html");
        return true;
    }
    public boolean useSystemActionBar() {
        return false;
    }
}
