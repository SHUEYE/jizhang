package com.ledger.jz.setting.type;

import android.content.Context;
import android.content.Intent;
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
import com.ledger.base.activity.BaseApplication;
import com.ledger.base.adapter.FootRecyclerViewAdapter;
import com.ledger.jz.base.XxActivity;
import com.ledger.jz.databinding.DetailTypeManageActivityBinding;
import com.ledger.jz.entity.TypeEntity;
import com.ledger.jz.setting.export.p;
import com.ledger.jz.setting.type.vm.TypeManageViewModel;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class BigTypeSelectActivity extends XxActivity<TypeManageViewModel> {
    public static final int REQUEST_CREATE_TYPE = 2;
    public DetailTypeManageActivityBinding mBinding;
    public ItemAdapter mItemAdapter;

    public static class ItemAdapter extends FootRecyclerViewAdapter<TypeEntity, ViewHolder> {
        public int detailType;

        public ItemAdapter(Context context, List<TypeEntity> list) {
            super(context, list, 0);
        }

        /* JADX DEBUG: Method merged with bridge method: doBindViewHolder(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;II)V */
        public void doBindViewHolder(@NonNull ViewHolder viewHolder, int i10, int i11) {
            if (i11 != 0) {
                viewHolder.tvName.setText(this.mContext.getString(com.ledger.jz.R.string.detail_select_type_add));
                return;
            }
            TypeEntity item = getItem(i10);
            viewHolder.tvName.setText(item.name);
            l3.b.j(item, viewHolder.imgIcon);
        }

        /* JADX DEBUG: Method merged with bridge method: doCreateViewHolder(Landroid/view/ViewGroup;I)Landroidx/recyclerview/widget/RecyclerView$ViewHolder; */
        @NonNull
        public ViewHolder doCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
            return i10 == 1 ? new ViewHolder(LayoutInflater.from(this.mContext).inflate(com.ledger.jz.R.layout.detail_type_manage_list_add_item2, viewGroup, false), i10, false) : new ViewHolder(LayoutInflater.from(this.mContext).inflate(com.ledger.jz.R.layout.detail_type_manage_list_item, viewGroup, false), i10, false);
        }
    }

    public static class ViewHolder extends FootRecyclerViewAdapter.FootViewHolder {
        ImageView imgIcon;
        TextView tvName;

        public ViewHolder(@NonNull View view, int i10, boolean z4) {
            super(view, i10);
            this.imgIcon = (ImageView) view.findViewById(com.ledger.jz.R.id.img_icon);
            this.tvName = (TextView) view.findViewById(com.ledger.jz.R.id.tv_name);
        }
    }

    public static Intent create(Context context, int i10) {
        Intent intent = new Intent(context, (Class<?>) BigTypeSelectActivity.class);
        intent.putExtra("init", i10);
        return intent;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void finish(long j3) {
        Intent intent = new Intent();
        intent.putExtra("result", j3);
        setResult(-1, intent);
        finish();
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v0, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: ViewModel */
    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public void showAddDialog() {
        startActivityForResult(TypeEditActivity.createAddType(this, ((TypeManageViewModel) getViewModel()).getBookId(), ((TypeManageViewModel) getViewModel()).getDetailType()), 2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateGroup(List<TypeEntity> list) {
        ItemAdapter itemAdapter = new ItemAdapter(this, list);
        this.mItemAdapter = itemAdapter;
        itemAdapter.setOnItemClickListener(new p(5, this));
        this.mBinding.rvItem.setAdapter(this.mItemAdapter);
    }
    public View getAppBarLiftTargetView(View view) {
        return this.mBinding.rvItem;
    }
    public void initContentView() {
        DetailTypeManageActivityBinding detailTypeManageActivityBindingInflate = DetailTypeManageActivityBinding.inflate(getLayoutInflater());
        this.mBinding = detailTypeManageActivityBindingInflate;
        setContentView(detailTypeManageActivityBindingInflate.getRoot());
    }
    public void initFitsSystemView(View view) {
        u2.b.b(f1.b.j(BaseApplication.f1092a, 16.0f), this.mBinding.rvItem);
    }

    /* JADX DEBUG: Method merged with bridge method: initView(Lcom/ledger/base/activity/BaseViewModel;)V */
    public void initView(TypeManageViewModel typeManageViewModel) {
        if (typeManageViewModel.getDetailType() == 1) {
            getSupportActionBar().setTitle(com.ledger.jz.R.string.detail_select_big_type_title_income);
        } else {
            getSupportActionBar().setTitle(com.ledger.jz.R.string.detail_select_big_type_title_speeding);
        }
        this.mBinding.rvGroup.setVisibility(8);
        this.mBinding.rvItem.setLayoutManager(new LinearLayoutManager(this));
        this.mBinding.rvItem.setHasFixedSize(true);
        typeManageViewModel.getGroupLiveData().observe(this, new Observer<List<TypeEntity>>() { // from class: com.ledger.jz.setting.type.BigTypeSelectActivity.1
            /* JADX DEBUG: Method merged with bridge method: onChanged(Ljava/lang/Object;)V */
            public void onChanged(List<TypeEntity> list) {
                BigTypeSelectActivity.this.updateGroup(list);
            }
        });
    }

    /* JADX DEBUG: Method merged with bridge method: initViewModel(Landroid/os/Bundle;)Lcom/ledger/base/activity/BaseViewModel; */
    public TypeManageViewModel initViewModel(Bundle bundle) {
        return (TypeManageViewModel) new ViewModelProvider(this).get(TypeManageViewModel.class);
    }

    /* JADX DEBUG: Multi-variable search result rejected for r5v2, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r7v1, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r7v6, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    public void onActivityResult(int i10, int i11, @Nullable Intent intent) {
        TypeEntity typeEntity;
        super.onActivityResult(i10, i11, intent);
        if (i10 == 2 && i11 == -1 && intent != null) {
            ((TypeManageViewModel) getViewModel()).setEditChanged(true);
            long longExtra = intent.getLongExtra("result", -1L);
            if (longExtra == -1 || (typeEntity = (TypeEntity) com.ledger.jz.core.db.h.n(TypeEntity.class).d(longExtra)) == null) {
                return;
            }
            ((TypeManageViewModel) getViewModel()).getGroupLiveData().getValue().add(typeEntity);
            this.mItemAdapter.notifyItemInserted(((TypeManageViewModel) getViewModel()).getChildLiveData().getValue().size() - 1);
            this.mBinding.rvItem.scrollToPosition(this.mItemAdapter.getItemCount() - 1);
        }
    }
}
