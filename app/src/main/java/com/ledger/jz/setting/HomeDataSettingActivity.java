package com.ledger.jz.setting;

import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.ledger.base.activity.BaseViewModel;
import com.ledger.base.adapter.BaseObjectRecyclerViewAdapter;
import com.ledger.jz.base.XxSettingActivity;
import com.ledger.jz.databinding.HomeOrderItemBinding;
import com.ledger.jz.databinding.SettingHomeDataActivityBinding;
import com.ledger.jz.entity.AccountBookEntity;
import com.ledger.jz.entity.AppConfigEntity;
import com.ledger.jz.entity.ConfigEntity;
import com.ledger.jz.entity.HomeOrderModel;
import com.ledger.jz.widget.appwidget.MiuiWidget2;
import com.google.android.material.card.MaterialCardView;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class HomeDataSettingActivity extends XxSettingActivity<BaseViewModel> {
    public SettingHomeDataActivityBinding mBinding;
    public ConfigEntity.DataConfig mDataConfig;
    public String mInitOrder;

    public static class ItemOrderAdapter extends BaseObjectRecyclerViewAdapter<HomeOrderModel, ViewHolder> {
        public ItemOrderAdapter(Context context, List<HomeOrderModel> list, int i10) {
            super(context, list, i10);
        }

        /* JADX DEBUG: Method merged with bridge method: doBindViewHolder(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;II)V */
        public void doBindViewHolder(@NonNull ViewHolder viewHolder, int i10, int i11) {
            viewHolder.mBinding.tvName.setText(getItem(i10).getName());
        }

        /* JADX DEBUG: Method merged with bridge method: doCreateViewHolder(Landroid/view/ViewGroup;I)Landroidx/recyclerview/widget/RecyclerView$ViewHolder; */
        @NonNull
        public ViewHolder doCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
            return new ViewHolder(LayoutInflater.from(this.mContext).inflate(com.ledger.jz.R.layout.home_order_item, viewGroup, false));
        }
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        public HomeOrderItemBinding mBinding;

        public ViewHolder(@NonNull View view) {
            super(view);
            this.mBinding = HomeOrderItemBinding.bind(view);
        }
    }

    public static Intent create(Context context, double d, double d7, double d10) {
        Intent intent = new Intent(context, (Class<?>) HomeDataSettingActivity.class);
        intent.putExtra("init", d);
        intent.putExtra("init2", d7);
        intent.putExtra("init3", d10);
        return intent;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showItems(DialogInterface.OnClickListener onClickListener) {
        com.ledger.jz.widget.dialog.d.o(this, ConfigEntity.k(), true, onClickListener);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateTextColor(int i10) {
        int color;
        int color2;
        this.mBinding.layoutCoverText.setText(getResources().getStringArray(com.ledger.jz.R.array.book_cover_text)[i10]);
        if (i10 == 1) {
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
    }
    public void initContentView() {
        SettingHomeDataActivityBinding settingHomeDataActivityBindingInflate = SettingHomeDataActivityBinding.inflate(getLayoutInflater());
        this.mBinding = settingHomeDataActivityBindingInflate;
        setContentView(settingHomeDataActivityBindingInflate.getRoot());
    }
    public void initView(BaseViewModel baseViewModel) {
        String str = com.ledger.jz.core.state.d.s().a().icon;
        updateTextColor((int) com.ledger.jz.core.state.d.s().a().useCount);
        com.ledger.jz.utils.b.m(this, str, this.mBinding.imgCover);
        com.ledger.jz.utils.b.m(this, str, this.mBinding.imgTop);
        this.mBinding.layoutCover.setOnClickListener(new m0(this, 0));
        this.mBinding.layoutCoverText.setOnClickListener(new m0(this, 1));
        this.mBinding.tvTitle1.setText(this.mDataConfig.getH1Name());
        this.mBinding.tvTitle2.setText(this.mDataConfig.getH2Name());
        this.mBinding.tvTitle3.setText(this.mDataConfig.getH3Name());
        this.mBinding.layout1.setText(this.mDataConfig.getH1Name());
        this.mBinding.layout2.setText(this.mDataConfig.getH2Name());
        this.mBinding.layout3.setText(this.mDataConfig.getH3Name());
        this.mBinding.tvMonthSpeeding.setText(com.ledger.jz.utils.b.e(getIntent().getDoubleExtra("init3", 0.0d)));
        this.mBinding.tvMonthIncome.setText(com.ledger.jz.utils.b.e(getIntent().getDoubleExtra("init2", 0.0d)));
        String strE = com.ledger.jz.utils.b.e(getIntent().getDoubleExtra("init", 0.0d));
        if (strE.indexOf(".") != -1) {
            this.mBinding.tvMonthBalance1.setText(strE.substring(0, strE.indexOf(".")));
            this.mBinding.tvMonthBalance2.setText(strE.substring(strE.indexOf(".")));
        } else {
            this.mBinding.tvMonthBalance1.setText(strE);
            this.mBinding.tvMonthBalance2.setText("");
        }
        MaterialCardView materialCardView = this.mBinding.cardTop;
        materialCardView.post(() -> materialCardView.requestLayout());
        this.mBinding.layout1.setOnClickListener(new m0(this, 2));
        this.mBinding.layout2.setOnClickListener(new m0(this, 3));
        this.mBinding.layout3.setOnClickListener(new m0(this, 4));
        String[] strArr = {"4条", "5条", "6条"};
        this.mBinding.tvDetailCount.setText(strArr[Math.min(AppConfigEntity.b("home_detail_count", 4), 6) - 4]);
        this.mBinding.tvDetailCount.setOnClickListener(new Setting_K0(this, strArr, 1));
        if (com.ledger.jz.core.state.d.v()) {
            this.mBinding.switchBudgetItem.setVisibility(8);
            this.mBinding.switchBudgetHideMore.setVisibility(8);
        } else {
            this.mBinding.switchBudgetItem.setChecked(!com.ledger.jz.core.state.d.s().hideBudgetItem);
            this.mBinding.switchBudgetItem.setOnCheckedChangeListener(new com.ledger.jz.detail.selector.h(1, this));
            this.mBinding.switchBudgetHideMore.setChecked(AppConfigEntity.a("hide_budget_more", false));
            this.mBinding.switchBudgetHideMore.setOnCheckedChangeListener(new com.ledger.jz.detail.setting.f(15));
            SettingHomeDataActivityBinding settingHomeDataActivityBinding = this.mBinding;
            settingHomeDataActivityBinding.switchBudgetHideMore.setVisibility(settingHomeDataActivityBinding.switchBudgetItem.c.isChecked() ? 0 : 8);
        }
        if (com.ledger.jz.core.state.d.I) {
            this.mBinding.switchEnterBook.setVisibility(8);
        } else {
            this.mBinding.switchEnterBook.setChecked(AppConfigEntity.a("click_cover_to_book", false));
            this.mBinding.switchEnterBook.setOnCheckedChangeListener(new com.ledger.jz.detail.setting.f(16));
        }
        this.mBinding.switchQuickEntry.getSwitch().setChecked(AppConfigEntity.a("home_show_quick_entry", true));
        this.mBinding.switchQuickEntry.getSwitch().setOnCheckedChangeListener(new com.ledger.jz.detail.setting.f(14));
        String[] stringArray = getResources().getStringArray(com.ledger.jz.R.array.setting_refresh);
        this.mBinding.tvRefresh.setText(stringArray[com.ledger.jz.core.state.d.s().i()]);
        this.mBinding.tvRefresh.setOnClickListener(new Setting_K0(this, stringArray, 0));
        ItemOrderAdapter itemOrderAdapter = new ItemOrderAdapter(this, com.ledger.jz.core.state.d.s().h().list, 0);
        this.mBinding.rvList.setLayoutManager(new LinearLayoutManager(this));
        this.mBinding.rvList.addItemDecoration(o1.a.f(this, 8.0f));
        this.mBinding.rvList.setLongPressDragEnabled(true, new l0(itemOrderAdapter));
        this.mBinding.rvList.setAdapter(itemOrderAdapter);
    }
    public BaseViewModel initViewModel(Bundle bundle) {
        this.mDataConfig = new ConfigEntity.DataConfig(com.ledger.jz.core.state.d.s().b());
        this.mInitOrder = com.ledger.jz.utils.a.f(com.ledger.jz.core.state.d.s().h());
        return null;
    }
    public void onActivityResult(int i10, int i11, @Nullable Intent intent) {
        super.onActivityResult(i10, i11, intent);
        if (i10 == 0 && i11 == -1 && intent != null) {
            String stringExtra = intent.getStringExtra("result");
            AccountBookEntity accountBookEntityA = com.ledger.jz.core.state.d.s().a();
            accountBookEntityA.f(stringExtra);
            com.ledger.jz.core.db.h.n(AccountBookEntity.class).j(accountBookEntityA);
            com.ledger.jz.utils.b.m(this, stringExtra, this.mBinding.imgCover);
            com.ledger.jz.utils.b.m(this, stringExtra, this.mBinding.imgTop);
            da.e.b().e(new e3.a());
            int i12 = MiuiWidget2.f2444a;
            com.ledger.jz.core.util.i.t(new com.ledger.jz.core.db.e(16));
        }
    }
    public boolean onBackPressedCompat() {
        boolean z4;
        boolean z7;
        boolean z10 = true;
        if (this.mDataConfig.equals(com.ledger.jz.core.state.d.s().b())) {
            z4 = false;
        } else {
            ConfigEntity configEntityS = com.ledger.jz.core.state.d.s();
            ConfigEntity.DataConfig dataConfig = this.mDataConfig;
            AccountBookEntity accountBookEntityA = configEntityS.a();
            accountBookEntityA.dataConfig = dataConfig;
            com.ledger.jz.core.db.h.n(AccountBookEntity.class).j(accountBookEntityA);
            z4 = true;
        }
        String str = this.mInitOrder;
        if (str == null || str.equals(com.ledger.jz.utils.a.f(com.ledger.jz.core.state.d.s().h()))) {
            z10 = z4;
            z7 = false;
        } else {
            z7 = true;
        }
        if (z10) {
            if (z7) {
                da.e.b().e(new com.ledger.jz.core.event.t());
            }
            da.e.b().e(new com.ledger.jz.core.event.q());
        }
        return false;
    }
}
