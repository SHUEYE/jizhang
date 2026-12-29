package com.ledger.jz.detail.widget;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.ledger.base.activity.BaseBottomSheetDialog;
import com.ledger.base.activity.BaseViewModel;
import com.ledger.base.adapter.BaseObjectRecyclerViewAdapter;
import com.ledger.jz.databinding.DetailRemarkDialogBinding;
import com.ledger.jz.databinding.DetailRemarkHistoryItemBinding;
import com.ledger.jz.detail.setting.DetailRemarkSettingActivity;
import com.ledger.jz.detail.u1;
import java.util.List;
import kotlin.collections.z;

/* JADX INFO: loaded from: classes3.dex */
public class DetailRemarkDialog extends BaseBottomSheetDialog<BaseViewModel> {
    public DetailRemarkDialogBinding mBinding;
    public v mCallback;
    public int mDetailType;
    public HistoryAdapter mHistoryAdapter;
    public String mRemark;

    public static class HistoryAdapter extends BaseObjectRecyclerViewAdapter<String, ViewHolder> {
        public HistoryAdapter(Context context, List<String> list) {
            super(context, list, 0);
        }

        /* JADX DEBUG: Method merged with bridge method: doBindViewHolder(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;II)V */
        public void doBindViewHolder(@NonNull ViewHolder viewHolder, int i10, int i11) {
            viewHolder.binding.tvRemark.setText(getItem(i10));
        }

        /* JADX DEBUG: Method merged with bridge method: doCreateViewHolder(Landroid/view/ViewGroup;I)Landroidx/recyclerview/widget/RecyclerView$ViewHolder; */
        @NonNull
        public ViewHolder doCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
            return new ViewHolder(LayoutInflater.from(this.mContext).inflate(com.ledger.jz.R.layout.detail_remark_history_item, viewGroup, false));
        }
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        DetailRemarkHistoryItemBinding binding;

        public ViewHolder(@NonNull View view) {
            super(view);
            this.binding = DetailRemarkHistoryItemBinding.bind(view);
        }
    }

    public DetailRemarkDialog(@NonNull Context context, Bundle bundle) {
        super(context, bundle);
    }

    public static void show(Context context, String str, int i10, v vVar) {
        DetailRemarkDialog detailRemarkDialog = new DetailRemarkDialog(context, null);
        detailRemarkDialog.mRemark = str;
        detailRemarkDialog.mDetailType = i10;
        detailRemarkDialog.mCallback = vVar;
        detailRemarkDialog.show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showHistoryRemarkList(String str) {
        new u(this).f(str);
    }
    public View inflateLayoutView(@NonNull LayoutInflater layoutInflater) {
        DetailRemarkDialogBinding detailRemarkDialogBindingInflate = DetailRemarkDialogBinding.inflate(layoutInflater);
        this.mBinding = detailRemarkDialogBindingInflate;
        return detailRemarkDialogBindingInflate.getRoot();
    }
    public void initView(View view, BaseViewModel baseViewModel) {
        this.mBinding.edtRemark.setText(this.mRemark);
        z.p(this.mBinding.edtRemark, getContext(), 200, true);
        this.mBinding.toolbar.setNavigationOnClickListener(new t(this, 0));
        this.mBinding.toolbar.setOnMenuItemClickListener(new Toolbar.OnMenuItemClickListener() { // from class: com.ledger.jz.detail.widget.DetailRemarkDialog.2
            public boolean onMenuItemClick(MenuItem menuItem) {
                if (menuItem.getItemId() != com.ledger.jz.R.id.action_setting) {
                    return false;
                }
                DetailRemarkDialog.this.dismiss();
                if (DetailRemarkDialog.this.mCallback != null) {
                    DetailRemarkDialog.this.mCallback.a();
                }
                Intent intent = new Intent(DetailRemarkDialog.this.getContext(), (Class<?>) DetailRemarkSettingActivity.class);
                if (!DetailRemarkDialog.this.isFromActivity()) {
                    intent.addFlags(268435456);
                    intent.addFlags(8388608);
                }
                DetailRemarkDialog.this.getContext().startActivity(intent);
                return true;
            }
        });
        this.mBinding.btnSave.setOnClickListener(new t(this, 1));
        setOnDismissListener(new com.ledger.biometricprompt.fingerprint.d(1, this));
        if (com.ledger.jz.core.state.d.X || com.ledger.jz.core.state.d.Z) {
            this.mBinding.rvHistory.setLayoutManager(new LinearLayoutManager(getContext()));
            this.mBinding.edtRemark.addTextChangedListener(new u1(1, this));
            showHistoryRemarkList(this.mRemark);
        }
        if (isFromActivity() || !f1.b.q()) {
            return;
        }
        this.mBinding.tvTip.autoVisibility("detail_remark_dialog_tip");
    }
    public BaseViewModel initViewModel() {
        return null;
    }
}
