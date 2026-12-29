package com.cxincx.jz.setting.auto;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.SimpleItemAnimator;
import com.cxincx.base.activity.BaseApplication;
import com.cxincx.jz.base.XxLoadingActivity;
import com.cxincx.jz.base.adapter.XxObjectAdapter;
import com.cxincx.jz.base.adapter.XxViewHolder;
import com.cxincx.jz.databinding.SmsActivityBinding;
import com.cxincx.jz.databinding.SmsListItemBinding;
import com.cxincx.jz.entity.SmsEntity;
import com.cxincx.jz.setting.auto.vm.SmsViewModel;
import com.cxincx.jz.setting.v0;
import com.google.android.material.dialog.MaterialAlertDialogBuilder;
import com.hjq.toast.Toaster;
import com.yalantis.ucrop.view.CropImageView;
import java.util.List;
import org.greenrobot.eventbus.ThreadMode;

/* JADX INFO: loaded from: classes3.dex */
public class SmsActivity extends XxLoadingActivity<SmsViewModel> {
    public Adapter mAdapter;
    public SmsActivityBinding mBinding;

    public static class Adapter extends XxObjectAdapter<SmsEntity, ViewHolder> {
        public Adapter(Context context, List<SmsEntity> list, int i10) {
            super(context, list, i10);
        }

        /* JADX DEBUG: Method merged with bridge method: doBindViewHolder(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;II)V */
        /* JADX DEBUG: Method merged with bridge method: doBindViewHolder(Lcom/cxincx/jz/base/adapter/XxViewHolder;II)V */
        public void doBindViewHolder(@NonNull ViewHolder viewHolder, int i10, int i11) {
            super.doBindViewHolder(viewHolder, i10, i11);
            SmsEntity item = getItem(i10);
            viewHolder.mBinding.tvDetail.setText(item.content);
            if (item.read) {
                viewHolder.mBinding.getRoot().setAlpha(0.5f);
            } else {
                viewHolder.mBinding.getRoot().setAlpha(1.0f);
            }
        }

        /* JADX DEBUG: Method merged with bridge method: doCreateViewHolder(Landroid/view/ViewGroup;I)Landroidx/recyclerview/widget/RecyclerView$ViewHolder; */
        @NonNull
        public ViewHolder doCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
            return new ViewHolder(LayoutInflater.from(this.mContext).inflate(com.cxincx.jz.R.layout.sms_list_item, viewGroup, false));
        }
    }

    public static class ViewHolder extends XxViewHolder {
        SmsListItemBinding mBinding;

        public ViewHolder(@NonNull View view) {
            super(view);
            this.mBinding = SmsListItemBinding.bind(view);
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r1v1, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r5v1, resolved type: ViewModel */
    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public void clickItem(int i10) {
        SmsEntity item = this.mAdapter.getItem(i10);
        if (item == null) {
            return;
        }
        if (!item.read) {
            ((SmsViewModel) getViewModel()).readOne();
            item.read = true;
            com.cxincx.jz.core.db.h.n(SmsEntity.class).j(item);
            this.mAdapter.notifyItemChanged(i10);
            da.e.b().e(new z3.b(0));
        }
        parse(this, item, 1, ((SmsViewModel) getViewModel()).getSmsDetailParser());
    }

    public static void parse(Context context, SmsEntity smsEntity, int i10) {
        parse(context, smsEntity, i10, null);
    }

    public static void parse(Context context, SmsEntity smsEntity, int i10, com.cxincx.jz.setting.auto.parser.a aVar) {
        com.cxincx.jz.core.util.g.a(new j0(context, smsEntity, i10, aVar));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showAddDialog() {
        com.cxincx.jz.widget.dialog.d.j(this, com.cxincx.jz.R.string.sms_add_title, "", com.cxincx.jz.R.string.sms_add_msg, CropImageView.DEFAULT_IMAGE_TO_CROP_BOUNDS_ANIM_DURATION, new f0(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void showParseFailureDialog(Context context, String str) {
        MaterialAlertDialogBuilder materialAlertDialogBuilder = new MaterialAlertDialogBuilder(context);
        materialAlertDialogBuilder.setTitle(com.cxincx.jz.R.string.sms_fail_title);
        materialAlertDialogBuilder.setMessage(com.cxincx.jz.R.string.sms_fail_msg);
        materialAlertDialogBuilder.setPositiveButton(com.cxincx.jz.R.string.sms_fail_btn, (DialogInterface.OnClickListener) new com.cxincx.jz.setting.auto.accessibility.f(9, str, context));
        materialAlertDialogBuilder.setNeutralButton(com.cxincx.jz.R.string.sms_fail_btn_update, (DialogInterface.OnClickListener) new r(context, 3));
        materialAlertDialogBuilder.setCancelable(true);
        if (context instanceof Activity) {
            materialAlertDialogBuilder.show();
        } else {
            k0.a.F(materialAlertDialogBuilder.create());
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v0, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r3v0, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r3v4, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    public void updateNum() {
        if (!k0.a.C(((SmsViewModel) getViewModel()).getLiveData().getValue())) {
            this.mBinding.layoutTop.setVisibility(8);
            return;
        }
        this.mBinding.layoutTop.setVisibility(0);
        this.mBinding.tvNum.setText(String.valueOf(((SmsViewModel) getViewModel()).getUnreadNum()));
        this.mBinding.btnReadAll.setVisibility(((SmsViewModel) getViewModel()).getUnreadNum() > 0 ? 0 : 8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateView(List<SmsEntity> list) {
        updateNum();
        Adapter adapter = this.mAdapter;
        if (adapter != null) {
            adapter.updateData(list);
            return;
        }
        Adapter adapter2 = new Adapter(this, list, 0);
        this.mAdapter = adapter2;
        this.mBinding.rvList.setAdapter(adapter2);
    }
    public View getAppBarLiftTargetView(View view) {
        return null;
    }
    public void initContentView() {
        SmsActivityBinding smsActivityBindingInflate = SmsActivityBinding.inflate(getLayoutInflater());
        this.mBinding = smsActivityBindingInflate;
        setContentView(smsActivityBindingInflate.getRoot());
    }
    public void initFitsSystemView(View view) {
        u2.b.b(f1.b.l(com.cxincx.jz.R.dimen.has_fab_list_bottom_margin), this.mBinding.rvList);
        u2.b.a(f1.b.j(BaseApplication.f1092a, 16.0f), this.mBinding.fab);
    }

    /* JADX DEBUG: Method merged with bridge method: initView(Lcom/cxincx/base/activity/BaseViewModel;)V */
    public void initView(SmsViewModel smsViewModel) {
        this.mBinding.fab.setOnClickListener(new g0(this, 0));
        this.mBinding.rvList.setLayoutManager(new LinearLayoutManager(this));
        this.mBinding.rvList.addItemDecoration(o1.a.f(this, 2.0f));
        this.mBinding.rvList.setHasFixedSize(true);
        ((SimpleItemAnimator) this.mBinding.rvList.getItemAnimator()).setSupportsChangeAnimations(false);
        SmsActivityBinding smsActivityBinding = this.mBinding;
        smsActivityBinding.rvList.setEmptyView(smsActivityBinding.emptyView);
        this.mBinding.rvList.setOnItemClickListener(new f0(this));
        this.mBinding.rvList.setOnItemLongClickListener(new i0(this));
        this.mBinding.btnReadAll.setOnClickListener(new g0(this, 1));
        smsViewModel.getLiveData().observe(this, new Observer<List<SmsEntity>>() { // from class: com.cxincx.jz.setting.auto.SmsActivity.7
            /* JADX DEBUG: Method merged with bridge method: onChanged(Ljava/lang/Object;)V */
            public void onChanged(List<SmsEntity> list) {
                SmsActivity.this.dismissContentLoading();
                SmsActivity.this.updateView(list);
            }
        });
    }

    /* JADX DEBUG: Method merged with bridge method: initViewModel(Landroid/os/Bundle;)Lcom/cxincx/base/activity/BaseViewModel; */
    public SmsViewModel initViewModel(Bundle bundle) {
        return (SmsViewModel) new ViewModelProvider(this).get(SmsViewModel.class);
    }
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        da.e.b().i(this);
    }
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(com.cxincx.jz.R.menu.common_action_menu_delete, menu);
        return true;
    }
    public void onDestroy() {
        super.onDestroy();
        da.e.b().k(this);
    }

    /* JADX DEBUG: Multi-variable search result rejected for r1v2, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    @da.k(threadMode = ThreadMode.MAIN)
    public void onEventDateUpdate(z3.b bVar) {
        if (bVar.f9573a) {
            updateNum();
        } else {
            ((SmsViewModel) getViewModel()).loadData();
        }
    }
    public boolean onOptionsItemSelected(@NonNull MenuItem menuItem) {
        if (menuItem.getItemId() != com.cxincx.jz.R.id.action_delete) {
            return super.onOptionsItemSelected(menuItem);
        }
        Adapter adapter = this.mAdapter;
        if (adapter == null || adapter.getItemCount() == 0) {
            Toaster.show(com.cxincx.jz.R.string.sms_list_empty);
            return true;
        }
        com.cxincx.jz.widget.dialog.d.g(this, com.cxincx.jz.R.string.sms_delete_all, com.cxincx.jz.R.string.sms_delete_all_msg, com.cxincx.jz.R.string.action_confirm, new v0(2));
        return true;
    }
}
