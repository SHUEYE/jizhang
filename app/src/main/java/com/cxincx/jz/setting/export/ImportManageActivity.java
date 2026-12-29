// Modified for the free edition: billing flows removed; bookkeeping and backup retained.
package com.cxincx.jz.setting.export;

import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.cxincx.base.activity.BaseApplication;
import com.cxincx.jz.base.XxLoadingActivity;
import com.cxincx.jz.base.adapter.XxObjectAdapter;
import com.cxincx.jz.base.adapter.XxViewHolder;
import com.cxincx.jz.databinding.ImportListItemBinding;
import com.cxincx.jz.databinding.ImportManageActivityBinding;
import com.cxincx.jz.entity.ImportBillEntity;
import com.cxincx.jz.setting.export.vm.ImportManageViewModel;
import com.google.android.material.dialog.MaterialAlertDialogBuilder;
import java.util.List;
import org.greenrobot.eventbus.ThreadMode;

/* JADX INFO: loaded from: classes3.dex */
public class ImportManageActivity extends XxLoadingActivity<ImportManageViewModel> {
    public Adapter mAdapter;
    public ImportManageActivityBinding mBinding;

    public class Adapter extends XxObjectAdapter<ImportBillEntity, ViewHolder> {
        public Adapter(Context context, List<ImportBillEntity> list, int i10) {
            super(context, list, i10);
        }

        /* JADX DEBUG: Method merged with bridge method: doBindViewHolder(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;II)V */
        /* JADX DEBUG: Method merged with bridge method: doBindViewHolder(Lcom/cxincx/jz/base/adapter/XxViewHolder;II)V */
        public void doBindViewHolder(@NonNull ViewHolder viewHolder, int i10, int i11) {
            int i12;
            super.doBindViewHolder(viewHolder, i10, i11);
            ImportBillEntity item = getItem(i10);
            if (item != null) {
                viewHolder.mBinding.tvName.setText(!TextUtils.isEmpty(item.remark) ? item.remark : s4.d.b(item.type));
                viewHolder.mBinding.tvSubName.setText(getString(com.cxincx.jz.R.string.import_manage_item_msg, o1.h.y(item.id), Long.valueOf(item.count)));
                ImageView imageView = viewHolder.mBinding.imgIcon;
                int i13 = item.type;
                if (i13 == 1) {
                    i12 = com.cxincx.jz.R.drawable.ic_channel_wechat;
                } else if (i13 == 2) {
                    i12 = com.cxincx.jz.R.drawable.ic_channel_alipay;
                } else if (i13 != 80) {
                    i12 = i13 != 83 ? com.cxincx.jz.R.drawable.ic_excel : com.cxincx.jz.R.drawable.ic_import_jz;
                } else {
                    i12 = com.cxincx.jz.R.drawable.ic_wacai;
                }
                imageView.setImageResource(i12);
            }
        }

        /* JADX DEBUG: Method merged with bridge method: doCreateViewHolder(Landroid/view/ViewGroup;I)Landroidx/recyclerview/widget/RecyclerView$ViewHolder; */
        @NonNull
        public ViewHolder doCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
            return ImportManageActivity.this.new ViewHolder(LayoutInflater.from(this.mContext).inflate(com.cxincx.jz.R.layout.import_list_item, viewGroup, false));
        }
    }

    public class ViewHolder extends XxViewHolder {
        public ImportManageActivity _outer() { return ImportManageActivity.this; }
        public final ImportListItemBinding mBinding;

        public ViewHolder(View view) {
            super(view);
            ImportListItemBinding importListItemBindingBind = ImportListItemBinding.bind(view);
            this.mBinding = importListItemBindingBind;
            importListItemBindingBind.imgCurrent.setOnClickListener(new t(this));
            importListItemBindingBind.imgEdit.setOnClickListener(new u(this));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showDeleteDialog(int i10) {
        boolean[] zArr = {true};
        MaterialAlertDialogBuilder materialAlertDialogBuilder = new MaterialAlertDialogBuilder(this);
        materialAlertDialogBuilder.setTitle(com.cxincx.jz.R.string.import_manage_delete);
        materialAlertDialogBuilder.setPositiveButton(com.cxincx.jz.R.string.action_delete, (DialogInterface.OnClickListener) new r(this, i10, zArr));
        materialAlertDialogBuilder.setNegativeButton(com.cxincx.jz.R.string.action_cancel, (DialogInterface.OnClickListener) null);
        materialAlertDialogBuilder.setMultiChoiceItems((CharSequence[]) new String[]{getString(com.cxincx.jz.R.string.import_manage_delete_msg)}, zArr, (DialogInterface.OnMultiChoiceClickListener) new com.cxincx.jz.setting.base.b(zArr, 2));
        materialAlertDialogBuilder.setCancelable(true);
        materialAlertDialogBuilder.show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showRenameDialog(int i10) {
        ImportBillEntity item = this.mAdapter.getItem(i10);
        if (item == null) {
            return;
        }
        com.cxincx.jz.widget.dialog.d.j(this, com.cxincx.jz.R.string.action_rename, !TextUtils.isEmpty(item.remark) ? item.remark : s4.d.b(item.type), com.cxincx.jz.R.string.common_error_name, 30, new s(this, item, i10));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateList(List<ImportBillEntity> list) {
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
        return this.mBinding.rvList;
    }
    public void initContentView() {
        ImportManageActivityBinding importManageActivityBindingInflate = ImportManageActivityBinding.inflate(getLayoutInflater());
        this.mBinding = importManageActivityBindingInflate;
        setContentView(importManageActivityBindingInflate.getRoot());
    }
    public void initFitsSystemView(View view) {
        u2.b.b(f1.b.j(BaseApplication.f1092a, 16.0f), this.mBinding.rvList);
    }

    /* JADX DEBUG: Method merged with bridge method: initView(Lcom/cxincx/base/activity/BaseViewModel;)V */
    public void initView(ImportManageViewModel importManageViewModel) {
        this.mBinding.rvList.setHasFixedSize(true);
        this.mBinding.rvList.addItemDecoration(o1.a.f(this, 2.0f));
        this.mBinding.rvList.setLayoutManager(new LinearLayoutManager(this));
        ImportManageActivityBinding importManageActivityBinding = this.mBinding;
        importManageActivityBinding.rvList.setEmptyView(importManageActivityBinding.emptyView);
        this.mBinding.rvList.setOnItemClickListener(new q(this));
        importManageViewModel.getLiveData().observe(this, new Observer<List<ImportBillEntity>>() { // from class: com.cxincx.jz.setting.export.ImportManageActivity.2
            /* JADX DEBUG: Method merged with bridge method: onChanged(Ljava/lang/Object;)V */
            public void onChanged(List<ImportBillEntity> list) {
                ImportManageActivity.this.dismissContentLoading();
                ImportManageActivity.this.updateList(list);
            }
        });
    }

    /* JADX DEBUG: Method merged with bridge method: initViewModel(Landroid/os/Bundle;)Lcom/cxincx/base/activity/BaseViewModel; */
    public ImportManageViewModel initViewModel(Bundle bundle) {
        return (ImportManageViewModel) new ViewModelProvider(this).get(ImportManageViewModel.class);
    }
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        da.e.b().i(this);
    }
    public void onDestroy() {
        super.onDestroy();
        da.e.b().k(this);
    }

    /* JADX DEBUG: Multi-variable search result rejected for r2v2, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    @da.k(threadMode = ThreadMode.MAIN)
    public void onEventDetailUpdate(k3.g gVar) {
        if (gVar.f7173a == 2) {
            ((ImportManageViewModel) getViewModel()).loadData();
        }
    }
}
