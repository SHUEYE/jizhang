package com.cxincx.jz.setting.bx;

import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.MutableLiveData;
import com.cxincx.jz.core.db.q;
import com.cxincx.base.activity.BaseViewModel;
import com.cxincx.jz.base.XxActivity;
import com.cxincx.jz.databinding.BxActivityBinding;
import com.cxincx.jz.detail.DetailCreateStarter;
import com.cxincx.jz.detail.search.SearchFilterActivity;
import com.cxincx.jz.detail.search.vm.DetailFilterModel;
import com.cxincx.jz.setting.auto.AutoWidget;
import com.cxincx.jz.setting.bx.vm.BxParams;
import com.ogaclejapan.smarttablayout.utils.v4.FragmentPagerItemAdapter;
import com.ogaclejapan.smarttablayout.utils.v4.FragmentPagerItems;

/* JADX INFO: loaded from: classes3.dex */
public class BxActivity extends XxActivity<BaseViewModel> {
    public static final int REQUEST_FILTER = 0;
    public BxActivityBinding mBinding;
    public long mBookId;
    public final MutableLiveData<DetailFilterModel> mFilterModel = new MutableLiveData<>();
    public boolean mFromAuto;
    public MenuItem mMenuItem;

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
        setSupportActionBar(this.mBinding.toolbar);
        if (com.cxincx.jz.core.state.d.I) {
            this.mBinding.title.getRoot().setVisibility(8);
        } else {
            setTitle("");
            this.mBinding.title.tvTitle.setText(q.f(this.mBookId));
            this.mBinding.title.tvTitle.setOnClickListener(new com.cxincx.jz.book.a(21, this));
        }
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        i7.b bVarWith = FragmentPagerItems.with(this);
        bVarWith.b(BxWaitFragment.class, com.cxincx.jz.R.string.bx_wait);
        bVarWith.b(BxFinishFragment.class, com.cxincx.jz.R.string.bx_finish);
        FragmentPagerItemAdapter fragmentPagerItemAdapter = new FragmentPagerItemAdapter(supportFragmentManager, bVarWith.f6501a);
        this.mBinding.viewpager.setOffscreenPageLimit(2);
        this.mBinding.viewpager.setAdapter(fragmentPagerItemAdapter);
        BxActivityBinding bxActivityBinding = this.mBinding;
        bxActivityBinding.tabs.setupWithViewPager(bxActivityBinding.viewpager);
    }
    public BaseViewModel initViewModel(Bundle bundle) {
        this.mFromAuto = getIntent().getBooleanExtra(AutoWidget.INIT_AUTO, false);
        BxParams bxParams = (BxParams) getIntent().getParcelableExtra(AutoWidget.INIT_AUTO_DATA);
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
        if (menuItem.getItemId() == com.cxincx.jz.R.id.action_add) {
            if (o1.a.f7875i || !s5.a.b()) {
                o1.a.w(getActivity(), 2, new com.cxincx.jz.chart.g(21, this), null, false);
                return true;
            }
            DetailCreateStarter.startToCreateNewBx(getActivity(), getBookId());
            return true;
        }
        if (menuItem.getItemId() != com.cxincx.jz.R.id.action_filter) {
            return super.onOptionsItemSelected(menuItem);
        }
        DetailFilterModel value = this.mFilterModel.getValue();
        if (value == null) {
            value = new DetailFilterModel();
        }
        value.f1458f = new long[]{this.mBookId};
        startActivityForResult(SearchFilterActivity.create(this, value, 1, 1), 0);
        return true;
    }
    public boolean useSystemActionBar() {
        return false;
    }
}
