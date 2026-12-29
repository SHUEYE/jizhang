package com.cxincx.jz.detail;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.MutableLiveData;
import com.cxincx.base.activity.BaseViewModel;
import com.cxincx.jz.base.XxActivity;
import com.cxincx.jz.databinding.BxActivityBinding;
import com.cxincx.jz.detail.search.SearchFilterActivity;
import com.cxincx.jz.detail.search.vm.DetailFilterModel;
import com.cxincx.jz.entity.AppConfigEntity;
import com.cxincx.jz.setting.auto.AutoWidget;
import com.cxincx.jz.setting.bx.vm.BxParams;
import com.ogaclejapan.smarttablayout.utils.v4.FragmentPagerItemAdapter;
import com.ogaclejapan.smarttablayout.utils.v4.FragmentPagerItems;

/* JADX INFO: loaded from: classes3.dex */
public class PreActivity extends XxActivity<BaseViewModel> {
    public static final int REQUEST_FILTER = 0;
    public BxActivityBinding mBinding;
    public long mBookId;
    public final MutableLiveData<DetailFilterModel> mFilterModel = new MutableLiveData<>();
    public boolean mFromAuto;
    public MenuItem mMenuItem;
    public BxParams mParams;

    public static void start(Context context, int i10) {
        Intent intent = new Intent(context, (Class<?>) PreActivity.class);
        intent.putExtra("init", i10);
        context.startActivity(intent);
    }

    public long getBookId() {
        return this.mBookId;
    }

    public MutableLiveData<DetailFilterModel> getFilterModel() {
        return this.mFilterModel;
    }
    public void initContentView() {
        BxActivityBinding bxActivityBindingInflate = BxActivityBinding.inflate(getLayoutInflater());
        this.mBinding = bxActivityBindingInflate;
        setContentView(bxActivityBindingInflate.getRoot());
    }
    public void initView(BaseViewModel baseViewModel) {
        FragmentPagerItemAdapter fragmentPagerItemAdapter;
        setSupportActionBar(this.mBinding.toolbar);
        if (com.cxincx.jz.core.state.d.I) {
            this.mBinding.title.getRoot().setVisibility(8);
        } else {
            setTitle("");
            this.mBinding.title.tvTitle.setText(com.cxincx.jz.core.db.q.f(this.mBookId));
            this.mBinding.title.tvTitle.setOnClickListener(new g(5, this));
        }
        Bundle bundle = new Bundle();
        bundle.putInt("init", 1);
        Bundle bundle2 = new Bundle();
        bundle2.putInt("init", 0);
        BxParams bxParams = this.mParams;
        if (bxParams != null) {
            if (bxParams.f2144e == 0) {
                bundle2.putBoolean(AutoWidget.INIT_AUTO, true);
                bundle2.putParcelable(AutoWidget.INIT_AUTO_DATA, this.mParams);
                FragmentManager supportFragmentManager = getSupportFragmentManager();
                i7.b bVarWith = FragmentPagerItems.with(this);
                bVarWith.a(com.cxincx.jz.R.string.pre_speeding, PreFragment.class, bundle2);
                fragmentPagerItemAdapter = new FragmentPagerItemAdapter(supportFragmentManager, bVarWith.f6501a);
            } else {
                bundle.putBoolean(AutoWidget.INIT_AUTO, true);
                bundle.putParcelable(AutoWidget.INIT_AUTO_DATA, this.mParams);
                FragmentManager supportFragmentManager2 = getSupportFragmentManager();
                i7.b bVarWith2 = FragmentPagerItems.with(this);
                bVarWith2.a(com.cxincx.jz.R.string.pre_income, PreFragment.class, bundle);
                fragmentPagerItemAdapter = new FragmentPagerItemAdapter(supportFragmentManager2, bVarWith2.f6501a);
            }
            this.mBinding.viewpager.setOffscreenPageLimit(1);
        } else {
            FragmentManager supportFragmentManager3 = getSupportFragmentManager();
            i7.b bVarWith3 = FragmentPagerItems.with(this);
            bVarWith3.a(com.cxincx.jz.R.string.pre_income, PreFragment.class, bundle);
            bVarWith3.a(com.cxincx.jz.R.string.pre_speeding, PreFragment.class, bundle2);
            FragmentPagerItemAdapter fragmentPagerItemAdapter2 = new FragmentPagerItemAdapter(supportFragmentManager3, bVarWith3.f6501a);
            this.mBinding.viewpager.setOffscreenPageLimit(2);
            fragmentPagerItemAdapter = fragmentPagerItemAdapter2;
        }
        this.mBinding.viewpager.setAdapter(fragmentPagerItemAdapter);
        BxActivityBinding bxActivityBinding = this.mBinding;
        bxActivityBinding.tabs.setupWithViewPager(bxActivityBinding.viewpager);
        if (this.mParams != null) {
            this.mBinding.tabs.setVisibility(8);
        } else if (getIntent().getIntExtra("init", 1) == 0) {
            this.mBinding.viewpager.setCurrentItem(1);
        } else {
            this.mBinding.viewpager.setCurrentItem(0);
        }
        if (AppConfigEntity.a("show_pre_income_tip", false)) {
            return;
        }
        com.cxincx.jz.widget.dialog.d.v(getActivity(), com.cxincx.jz.R.string.pre_title, com.cxincx.jz.R.string.pre_income_tip, false);
        AppConfigEntity.d(Boolean.TRUE, "show_pre_income_tip");
    }
    public BaseViewModel initViewModel(Bundle bundle) {
        this.mFromAuto = getIntent().getBooleanExtra(AutoWidget.INIT_AUTO, false);
        BxParams bxParams = (BxParams) getIntent().getParcelableExtra(AutoWidget.INIT_AUTO_DATA);
        this.mParams = bxParams;
        if (bxParams != null) {
            this.mBookId = bxParams.d;
            return null;
        }
        this.mBookId = com.cxincx.jz.core.state.d.c();
        return null;
    }

    public boolean isFromAuto() {
        return this.mFromAuto;
    }
    public void onActivityResult(int i10, int i11, @Nullable Intent intent) {
        super.onActivityResult(i10, i11, intent);
        if (i11 == -1 && intent != null && i10 == 0) {
            this.mFilterModel.setValue((DetailFilterModel) intent.getParcelableExtra("result"));
            MenuItem menuItem = this.mMenuItem;
            if (menuItem != null) {
                menuItem.setIcon((this.mFilterModel.getValue() == null || this.mFilterModel.getValue().l()) ? com.cxincx.jz.R.drawable.ic_action_filter : com.cxincx.jz.R.drawable.ic_action_filter_check);
            }
        }
    }
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(com.cxincx.jz.R.menu.activity_menu_bx, menu);
        this.mMenuItem = menu.findItem(com.cxincx.jz.R.id.action_filter);
        return true;
    }
    public boolean onOptionsItemSelected(@NonNull MenuItem menuItem) {
        BxParams bxParams = this.mParams;
        boolean z4 = bxParams == null ? this.mBinding.viewpager.getCurrentItem() == 1 : bxParams.f2144e == 0;
        if (menuItem.getItemId() != com.cxincx.jz.R.id.action_add) {
            if (menuItem.getItemId() != com.cxincx.jz.R.id.action_filter) {
                return super.onOptionsItemSelected(menuItem);
            }
            DetailFilterModel value = this.mFilterModel.getValue();
            if (value == null) {
                value = new DetailFilterModel();
            }
            value.f1458f = new long[]{this.mBookId};
            startActivityForResult(SearchFilterActivity.create(this, value, 4, 3), 0);
            return true;
        }
        if (o1.a.f7875i || com.cxincx.jz.core.state.d.s().pc >= s5.a.k()) {
            o1.a.w(getActivity(), z4 ? 31 : 22, () -> { if (z4) { DetailCreateStarter.startToCreateNewPreSpeeding(getActivity()); } else { DetailCreateStarter.startToCreateNewPreIncome(getActivity(), getBookId()); } }, null, false);
            return true;
        }
        if (z4) {
            DetailCreateStarter.startToCreateNewPreSpeeding(getActivity());
            return true;
        }
        DetailCreateStarter.startToCreateNewPreIncome(getActivity(), getBookId());
        return true;
    }
    public boolean useSystemActionBar() {
        return false;
    }
}
