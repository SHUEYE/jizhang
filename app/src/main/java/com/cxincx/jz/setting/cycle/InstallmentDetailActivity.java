package com.cxincx.jz.setting.cycle;

import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.cxincx.base.activity.BaseApplication;
import com.cxincx.jz.base.XxActivity;
import com.cxincx.jz.base.adapter.XxObjectAdapter;
import com.cxincx.jz.base.adapter.XxViewHolder;
import com.cxincx.jz.databinding.InstallmentDetailActivityBinding;
import com.cxincx.jz.databinding.InstallmentItemBinding;
import com.cxincx.jz.databinding.InstallmentItemHeaderBinding;
import com.cxincx.jz.entity.CycleEntity;
import com.cxincx.jz.entity.DetailEntity;
import com.cxincx.jz.setting.cycle.vm.InstallmentDetailViewModel;
import com.cxincx.jz.setting.cycle.vm.InstallmentModel;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.dialog.MaterialAlertDialogBuilder;
import com.hjq.toast.Toaster;
import java.util.ArrayList;
import java.util.List;
import org.greenrobot.eventbus.ThreadMode;

/* JADX INFO: loaded from: classes3.dex */
public class InstallmentDetailActivity extends XxActivity<InstallmentDetailViewModel> {
    public Adapter mAdapter;
    public InstallmentDetailActivityBinding mBinding;
    public InstallmentItemHeaderBinding mHeaderBinding;

    public class Adapter extends XxObjectAdapter<InstallmentModel, ViewHolder> {
        int mAddCount;

        public Adapter(Context context, List<InstallmentModel> list, int i10) {
            super(context, list, 1);
            this.mAddCount = i10;
        }

        /* JADX DEBUG: Method merged with bridge method: doBindViewHolder(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;II)V */
        /* JADX DEBUG: Method merged with bridge method: doBindViewHolder(Lcom/cxincx/jz/base/adapter/XxViewHolder;II)V */
        /* JADX DEBUG: Multi-variable search result rejected for r13v10, resolved type: ViewModel */
        /* JADX WARN: Multi-variable type inference failed */
        public void doBindViewHolder(@NonNull ViewHolder viewHolder, int i10, int i11) {
            int iF;
            super.doBindViewHolder(viewHolder, i10, i11);
            InstallmentModel item = getItem(i10);
            double dK = item.k();
            double dL = item.l();
            viewHolder.mBinding.tvAmount.setText(com.cxincx.jz.utils.b.f((dK + dL) * (-1.0d), item.d));
            if (dL > 0.0d) {
                viewHolder.mBinding.tvAmountSub.setText(getString(com.cxincx.jz.R.string.cycle_installment_item_amount, com.cxincx.jz.utils.b.e(dK), com.cxincx.jz.utils.b.e(dL)));
            } else {
                viewHolder.mBinding.tvAmountSub.setText(getString(com.cxincx.jz.R.string.cycle_installment_item_amount2, com.cxincx.jz.utils.b.e(dK)));
            }
            viewHolder.mBinding.tvCount.setText(getString(com.cxincx.jz.R.string.cycle_installment_item_count, Integer.valueOf(i10 + 1)));
            if (i10 >= this.mAddCount) {
                viewHolder.mBinding.tvAmount.setTextColor(DetailEntity.q(this.mContext, 0, 0, false));
                viewHolder.mBinding.tvCount.setTextColor(com.cxincx.jz.core.util.c.i(this.mContext));
                viewHolder.mBinding.tvDate.setTextColor(com.cxincx.jz.core.util.c.j(this.mContext));
                viewHolder.mBinding.tvDate.setText(getString(com.cxincx.jz.R.string.cycle_installment_item_date, o1.h.v(item.f2218a.getTime())));
                return;
            }
            if (((InstallmentDetailViewModel) InstallmentDetailActivity.this.getViewModel()).isPreview()) {
                iF = com.cxincx.jz.core.util.c.b(this.mContext);
                viewHolder.mBinding.tvDate.setText(getString(com.cxincx.jz.R.string.cycle_installment_item_date2, o1.h.v(item.f2218a.getTime())));
            } else {
                iF = com.cxincx.jz.core.util.c.f(this.mContext);
                viewHolder.mBinding.tvDate.setText(getString(com.cxincx.jz.R.string.cycle_installment_item_date, o1.h.v(item.f2218a.getTime())));
            }
            viewHolder.mBinding.tvCount.setTextColor(iF);
            viewHolder.mBinding.tvDate.setTextColor(iF);
            viewHolder.mBinding.tvAmount.setTextColor(iF);
        }

        /* JADX DEBUG: Method merged with bridge method: doCreateViewHolder(Landroid/view/ViewGroup;I)Landroidx/recyclerview/widget/RecyclerView$ViewHolder; */
        @NonNull
        public ViewHolder doCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
            return new ViewHolder(LayoutInflater.from(this.mContext).inflate(com.cxincx.jz.R.layout.installment_item, viewGroup, false));
        }
    }

    public static class ViewHolder extends XxViewHolder {
        InstallmentItemBinding mBinding;

        public ViewHolder(@NonNull View view) {
            super(view);
            this.mBinding = InstallmentItemBinding.bind(view);
        }
    }

    public static Intent create(Context context, ArrayList<InstallmentModel> arrayList, int i10, double d, double d7, boolean z4, boolean z7) {
        Intent intent = new Intent(context, (Class<?>) InstallmentDetailActivity.class);
        intent.putParcelableArrayListExtra("init", arrayList);
        intent.putExtra("init3", i10);
        intent.putExtra("init5", d);
        intent.putExtra("init6", d7);
        intent.putExtra("init7", z4);
        intent.putExtra("init8", z7);
        return intent;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v0, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: ViewModel */
    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public void save() {
        CycleEntity.CustomData result = ((InstallmentDetailViewModel) getViewModel()).getResult();
        if (result == null) {
            save(null);
            return;
        }
        String strVerifyResult = ((InstallmentDetailViewModel) getViewModel()).verifyResult();
        if (strVerifyResult == null) {
            save(result);
            return;
        }
        MaterialAlertDialogBuilder materialAlertDialogBuilder = new MaterialAlertDialogBuilder(this);
        materialAlertDialogBuilder.setTitle(com.cxincx.jz.R.string.cycle_installment_edit_tip_amount_title);
        materialAlertDialogBuilder.setMessage((CharSequence) strVerifyResult);
        materialAlertDialogBuilder.setPositiveButton(com.cxincx.jz.R.string.action_confirm, (DialogInterface.OnClickListener) new a0(this, result));
        materialAlertDialogBuilder.setNegativeButton(com.cxincx.jz.R.string.action_cancel, (DialogInterface.OnClickListener) null);
        materialAlertDialogBuilder.setNeutralButton(com.cxincx.jz.R.string.cycle_installment_edit_tip_amount_reset, (DialogInterface.OnClickListener) new b0(this));
        materialAlertDialogBuilder.setCancelable(true);
        materialAlertDialogBuilder.show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void save(CycleEntity.CustomData customData) {
        Intent intent = new Intent();
        intent.putExtra("result", customData);
        setResult(-1, intent);
        finish();
    }

    public static void start(Context context, long j3) {
        Intent intent = new Intent(context, (Class<?>) InstallmentDetailActivity.class);
        intent.putExtra("init2", j3);
        context.startActivity(intent);
    }

    /* JADX DEBUG: Method merged with bridge method: checkViewModel(Lcom/cxincx/base/activity/BaseViewModel;)Z */
    public boolean checkViewModel(InstallmentDetailViewModel installmentDetailViewModel) {
        if (installmentDetailViewModel.isPreview() || installmentDetailViewModel.getCycleEntity() != null) {
            return super.checkViewModel(installmentDetailViewModel);
        }
        Toaster.show((CharSequence) "数据不存在");
        return false;
    }
    public View getAppBarLiftTargetView(View view) {
        return this.mBinding.rvList;
    }
    public void initContentView() {
        InstallmentDetailActivityBinding installmentDetailActivityBindingInflate = InstallmentDetailActivityBinding.inflate(getLayoutInflater());
        this.mBinding = installmentDetailActivityBindingInflate;
        setContentView(installmentDetailActivityBindingInflate.getRoot());
    }
    public void initFitsSystemView(View view) {
    }

    /* JADX DEBUG: Method merged with bridge method: initView(Lcom/cxincx/base/activity/BaseViewModel;)V */
    public void initView(InstallmentDetailViewModel installmentDetailViewModel) {
        boolean z4 = false;
        if (installmentDetailViewModel.isPreview()) {
            this.mBinding.tvTip.autoVisibility("show_installment_edit_tip");
            this.mBinding.layoutSave.setVisibility(0);
            u2.b.b(0, this.mBinding.layoutSave);
            this.mBinding.btnSave.setOnClickListener(new x(this, 0));
            if (installmentDetailViewModel.isEditMode()) {
                this.mBinding.btnSave.setText(com.cxincx.jz.R.string.cycle_installment_detail_btn_edit);
            }
        } else {
            u2.b.b(f1.b.j(BaseApplication.f1092a, 16.0f), this.mBinding.rvList);
        }
        this.mBinding.rvList.setLayoutManager(new LinearLayoutManager(this));
        this.mBinding.rvList.addItemDecoration(o1.a.f(this, 2.0f));
        this.mBinding.rvList.setHasFixedSize(true);
        InstallmentItemHeaderBinding installmentItemHeaderBindingInflate = InstallmentItemHeaderBinding.inflate(getLayoutInflater(), this.mBinding.rvList, false);
        this.mHeaderBinding = installmentItemHeaderBindingInflate;
        installmentItemHeaderBindingInflate.tvLabel.setText(getResources().getStringArray(com.cxincx.jz.R.array.cycle_create2)[installmentDetailViewModel.isRepay() ? 1 : 0]);
        this.mHeaderBinding.tvTitle.setText(installmentDetailViewModel.getTitle());
        if (!installmentDetailViewModel.isPreview()) {
            this.mHeaderBinding.layoutEdit.setVisibility(0);
            this.mHeaderBinding.tvDetail.setOnClickListener(new c4.a(16, this, installmentDetailViewModel));
            this.mHeaderBinding.tvRepay.setOnClickListener(new x(this, 1));
            MaterialButton materialButton = this.mHeaderBinding.tvRepay;
            if (installmentDetailViewModel.getCycleEntity() != null && !installmentDetailViewModel.getCycleEntity().i()) {
                z4 = true;
            }
            materialButton.setEnabled(z4);
        }
        this.mBinding.rvList.addHeaderView(this.mHeaderBinding.getRoot());
        this.mAdapter = new Adapter(this, installmentDetailViewModel.getList(), installmentDetailViewModel.getAddCount());
        if (installmentDetailViewModel.isPreview()) {
            this.mAdapter.setOnItemClickListener(new z(this, installmentDetailViewModel));
        }
        this.mBinding.rvList.setAdapter(this.mAdapter);
    }

    /* JADX DEBUG: Method merged with bridge method: initViewModel(Landroid/os/Bundle;)Lcom/cxincx/base/activity/BaseViewModel; */
    public InstallmentDetailViewModel initViewModel(Bundle bundle) {
        return (InstallmentDetailViewModel) new ViewModelProvider(this).get(InstallmentDetailViewModel.class);
    }
    public void onActivityResult(int i10, int i11, @Nullable Intent intent) {
        super.onActivityResult(i10, i11, intent);
        if (i10 == 0 && i11 == -1) {
            finish();
        }
    }
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        da.e.b().i(this);
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v2, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(com.cxincx.jz.R.menu.common_action_menu_edit, menu);
        menu.findItem(com.cxincx.jz.R.id.action_edit).setVisible(!((InstallmentDetailViewModel) getViewModel()).isPreview());
        return true;
    }
    public void onDestroy() {
        super.onDestroy();
        da.e.b().k(this);
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v0, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r0v3, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r0v6, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r2v1, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r2v4, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    @da.k(threadMode = ThreadMode.MAIN)
    public void onEventCycleUpdate(o4.a aVar) {
        if (((InstallmentDetailViewModel) getViewModel()).isPreview()) {
            return;
        }
        ((InstallmentDetailViewModel) getViewModel()).updateList();
        this.mHeaderBinding.tvTitle.setText(((InstallmentDetailViewModel) getViewModel()).getTitle());
        this.mAdapter.mAddCount = ((InstallmentDetailViewModel) getViewModel()).getAddCount();
        this.mAdapter.updateData(((InstallmentDetailViewModel) getViewModel()).getList());
    }

    /* JADX DEBUG: Multi-variable search result rejected for r7v2, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r7v4, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    public boolean onOptionsItemSelected(@NonNull MenuItem menuItem) {
        if (menuItem.getItemId() != com.cxincx.jz.R.id.action_edit) {
            return super.onOptionsItemSelected(menuItem);
        }
        startActivityForResult(InstallmentCreateActivity.create(this, ((InstallmentDetailViewModel) getViewModel()).getCycleId(), -1L, ((InstallmentDetailViewModel) getViewModel()).isRepay()), 0);
        return true;
    }
}
