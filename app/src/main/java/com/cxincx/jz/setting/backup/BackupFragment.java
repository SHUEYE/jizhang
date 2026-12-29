package com.cxincx.jz.setting.backup;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.cxincx.jz.base.XxLoadingFragment;
import com.cxincx.jz.base.adapter.XxObjectAdapter;
import com.cxincx.jz.base.adapter.XxViewHolder;
import com.cxincx.jz.databinding.BackupImportDialogBinding;
import com.cxincx.jz.setting.auto.s;
import com.cxincx.jz.setting.backup.vm.BackupFragmentViewModel;
import da.k;
import java.util.List;
import org.greenrobot.eventbus.ThreadMode;
import com.cxincx.jz.core.util.j;

/* JADX INFO: loaded from: classes3.dex */
public class BackupFragment extends XxLoadingFragment<BackupFragmentViewModel> {
    public ItemAdapter mAdapter;
    public BackupImportDialogBinding mBinding;

    public class ItemAdapter extends XxObjectAdapter<i4.a, ViewHolder> {
        public ItemAdapter(Context context, List<i4.a> list, int i10) {
            super(context, list, i10);
        }

        /* JADX DEBUG: Method merged with bridge method: doBindViewHolder(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;II)V */
        /* JADX DEBUG: Method merged with bridge method: doBindViewHolder(Lcom/cxincx/jz/base/adapter/XxViewHolder;II)V */
        public void doBindViewHolder(@NonNull ViewHolder viewHolder, int i10, int i11) {
            super.doBindViewHolder(viewHolder, i10, i11);
            i4.a item = getItem(i10);
            viewHolder.tvTime.setText(item.f6489a);
            viewHolder.tvName.setText(item.d);
            viewHolder.imgIcon.setImageResource(item.c);
        }

        /* JADX DEBUG: Method merged with bridge method: doCreateViewHolder(Landroid/view/ViewGroup;I)Landroidx/recyclerview/widget/RecyclerView$ViewHolder; */
        @NonNull
        public ViewHolder doCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
            return new ViewHolder(LayoutInflater.from(BackupFragment.this.getContext()).inflate(com.cxincx.jz.R.layout.backup_web_item, viewGroup, false));
        }
    }

    public static class ViewHolder extends XxViewHolder {
        public final ImageView imgIcon;
        public final TextView tvName;
        public final TextView tvTime;

        public ViewHolder(@NonNull View view) {
            super(view);
            this.tvName = (TextView) view.findViewById(com.cxincx.jz.R.id.tv_name);
            this.tvTime = (TextView) view.findViewById(com.cxincx.jz.R.id.tv_time);
            this.imgIcon = (ImageView) view.findViewById(com.cxincx.jz.R.id.img_icon);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void dismiss() {
        try {
            ((BackupDialog) getParentFragment()).dismissAllowingStateLoss();
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onClickPermission() {
        com.cxincx.jz.widget.dialog.d.g(getActivity(), com.cxincx.jz.R.string.permission_tip_title, com.cxincx.jz.R.string.setting_import_permission_tip, com.cxincx.jz.R.string.tip_confirm, new s(7, this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showDeleteDialog(i4.a aVar, int i10) {
        com.cxincx.jz.widget.dialog.d.f(getContext(), getContext().getString(com.cxincx.jz.R.string.action_delete), getContext().getString(com.cxincx.jz.R.string.backup_web_delete_msg, aVar.d), getContext().getString(com.cxincx.jz.R.string.action_confirm), new f(i10, this, aVar));
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v0, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r0v23, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r0v4, resolved type: ViewModel */
    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public void updateEmptyText() {
        if (((BackupFragmentViewModel) getViewModel()).getManager().o()) {
            if (!((BackupFragmentViewModel) getViewModel()).isLocal()) {
                j.f(this.mBinding.tvEmpty, com.cxincx.jz.R.drawable.ic_backup_web_empty);
                this.mBinding.tvEmpty.setText(com.cxincx.jz.R.string.backup_web_empty2);
                this.mBinding.btnEmpty.setVisibility(8);
                return;
            } else {
                j.f(this.mBinding.tvEmpty, com.cxincx.jz.R.drawable.ic_backup_local_empty);
                this.mBinding.tvEmpty.setText(com.cxincx.jz.R.string.backup_web_empty_local2);
                this.mBinding.btnEmpty.setText(com.cxincx.jz.R.string.backup_web_empty_local_tip);
                this.mBinding.btnEmpty.setOnClickListener(new d(this, 0));
                return;
            }
        }
        if (((BackupFragmentViewModel) getViewModel()).isLocal()) {
            j.f(this.mBinding.tvEmpty, com.cxincx.jz.R.drawable.ic_backup_local_empty);
            this.mBinding.tvEmpty.setText(com.cxincx.jz.R.string.backup_web_empty_local);
            this.mBinding.btnEmpty.setText(com.cxincx.jz.R.string.backup_web_empty_local_btn);
            this.mBinding.btnEmpty.setOnClickListener(new d(this, 1));
            return;
        }
        j.f(this.mBinding.tvEmpty, com.cxincx.jz.R.drawable.ic_backup_web_empty);
        this.mBinding.tvEmpty.setText(com.cxincx.jz.R.string.backup_web_empty);
        this.mBinding.btnEmpty.setText(com.cxincx.jz.R.string.backup_web_login_label);
        this.mBinding.btnEmpty.setOnClickListener(new d(this, 2));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateList(List<i4.a> list) {
        ItemAdapter itemAdapter = this.mAdapter;
        if (itemAdapter != null) {
            itemAdapter.updateData(list);
            return;
        }
        ItemAdapter itemAdapter2 = new ItemAdapter(getContext(), list, 0);
        this.mAdapter = itemAdapter2;
        itemAdapter2.setOnItemClickListener(new e(this));
        this.mAdapter.setOnItemLongClickListener(new com.cxincx.jz.main.home.f(13, this));
        this.mBinding.rvList.setAdapter(this.mAdapter);
    }
    public View inflateLayoutView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup) {
        BackupImportDialogBinding backupImportDialogBindingInflate = BackupImportDialogBinding.inflate(layoutInflater);
        this.mBinding = backupImportDialogBindingInflate;
        return backupImportDialogBindingInflate.getRoot();
    }

    /* JADX DEBUG: Method merged with bridge method: initView(Landroid/view/View;Lcom/cxincx/base/activity/BaseViewModel;)V */
    public void initView(View view, BackupFragmentViewModel backupFragmentViewModel) {
        BackupImportDialogBinding backupImportDialogBinding = this.mBinding;
        backupImportDialogBinding.rvList.setEmptyView(backupImportDialogBinding.emptyView);
        this.mBinding.rvList.setLayoutManager(new LinearLayoutManager(getContext()));
        this.mBinding.rvList.setHasFixedSize(true);
        this.mBinding.rvList.addItemDecoration(o1.a.f(getContext(), 2.0f));
        backupFragmentViewModel.getLiveData().observe(this, new Observer<List<i4.a>>() { // from class: com.cxincx.jz.setting.backup.BackupFragment.1
            /* JADX DEBUG: Method merged with bridge method: onChanged(Ljava/lang/Object;)V */
            public void onChanged(List<i4.a> list) {
                BackupFragment.this.dismissContentLoading();
                BackupFragment.this.updateEmptyText();
                BackupFragment.this.updateList(list);
            }
        });
    }

    /* JADX DEBUG: Method merged with bridge method: initViewModel()Lcom/cxincx/base/activity/BaseViewModel; */
    public BackupFragmentViewModel initViewModel() {
        BackupFragmentViewModel backupFragmentViewModel = (BackupFragmentViewModel) new ViewModelProvider(this).get(BackupFragmentViewModel.class);
        Bundle arguments = getArguments();
        if (arguments != null) {
            backupFragmentViewModel.setArguments(arguments);
        }
        return backupFragmentViewModel;
    }
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        da.e.b().i(this);
    }
    public void onDestroy() {
        super.onDestroy();
        da.e.b().k(this);
    }

    /* JADX DEBUG: Multi-variable search result rejected for r1v1, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r1v4, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r1v6, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    @k(threadMode = ThreadMode.MAIN)
    public void onEvent(f4.a aVar) {
        if (((BackupFragmentViewModel) getViewModel()).isLocal()) {
            return;
        }
        showContentLoading();
        ((BackupFragmentViewModel) getViewModel()).resetManage();
        ((BackupFragmentViewModel) getViewModel()).loadData();
    }
}
