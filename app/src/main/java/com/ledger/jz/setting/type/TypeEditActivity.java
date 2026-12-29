package com.ledger.jz.setting.type;

import android.content.Context;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.ledger.base.activity.BaseApplication;
import com.ledger.base.adapter.GroupRecyclerAdapter;
import com.ledger.jz.base.XxActivity;
import com.ledger.jz.databinding.DetailTypeBgEditItemBinding;
import com.ledger.jz.databinding.DetailTypeEditActivityBinding;
import com.ledger.jz.entity.ItemTypeEntity;
import com.ledger.jz.entity.TypeEntity;
import com.ledger.jz.setting.export.p;
import com.ledger.jz.setting.type.vm.TypeEditViewModel;
import com.ledger.jz.setting.type.vm.TypeManageViewModel;
import com.hjq.toast.Toaster;
import kotlin.collections.z;

/* JADX INFO: loaded from: classes3.dex */
public class TypeEditActivity extends XxActivity<TypeEditViewModel> {
    public TypeIconActivity.IconAdapter mAdapter;
    public DetailTypeEditActivityBinding mBinding;

    public class ColorAdapter extends RecyclerView.Adapter<ColorViewHolder> {
        public ColorAdapter() {
        }

        /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x0000: CONSTRUCTOR (r1v0 com.ledger.jz.setting.type.TypeEditActivity) A[MD:(com.ledger.jz.setting.type.TypeEditActivity):void (m)] call: com.ledger.jz.setting.type.TypeEditActivity.ColorAdapter.<init>(com.ledger.jz.setting.type.TypeEditActivity):void type: THIS */
        public /* synthetic */ ColorAdapter(TypeEditActivity typeEditActivity, int i10) {
            this();
        }
        public int getItemCount() {
            return 15;
        }

        /* JADX DEBUG: Method merged with bridge method: onBindViewHolder(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;I)V */
        /* JADX DEBUG: Multi-variable search result rejected for r2v9, resolved type: ViewModel */
        /* JADX DEBUG: Multi-variable search result rejected for r3v2, resolved type: ViewModel */
        /* JADX WARN: Multi-variable type inference failed */
        public void onBindViewHolder(@NonNull ColorViewHolder colorViewHolder, int i10) {
            if (i10 == 0) {
                colorViewHolder.mBinding.imgText.setVisibility(0);
                colorViewHolder.mBinding.imgIcon.setImageResource(com.ledger.jz.R.drawable.bg_type_icon_default);
                colorViewHolder.mBinding.imgIcon.setImageTintList(null);
            } else {
                colorViewHolder.mBinding.imgText.setVisibility(8);
                colorViewHolder.mBinding.imgIcon.setImageResource(com.ledger.jz.R.drawable.bg_circle);
                colorViewHolder.mBinding.imgIcon.setImageTintList(ColorStateList.valueOf(l3.b.d(TypeEditActivity.this.getActivity(), ((TypeEditViewModel) TypeEditActivity.this.getViewModel()).getDetailType(), 0, false, i10)));
            }
            if (i10 == ((TypeEditViewModel) TypeEditActivity.this.getViewModel()).getTint()) {
                colorViewHolder.mBinding.imgSelect.setVisibility(0);
            } else {
                colorViewHolder.mBinding.imgSelect.setVisibility(8);
            }
        }

        /* JADX DEBUG: Method merged with bridge method: onCreateViewHolder(Landroid/view/ViewGroup;I)Landroidx/recyclerview/widget/RecyclerView$ViewHolder; */
        @NonNull
        public ColorViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
            return new ColorViewHolder(LayoutInflater.from(TypeEditActivity.this.getActivity()).inflate(com.ledger.jz.R.layout.detail_type_bg_edit_item, viewGroup, false));
        }
    }

    public static class ColorViewHolder extends RecyclerView.ViewHolder {
        DetailTypeBgEditItemBinding mBinding;

        public ColorViewHolder(@NonNull View view) {
            super(view);
            this.mBinding = DetailTypeBgEditItemBinding.bind(view);
        }
    }

    public static Intent create(Context context, @NonNull TypeEntity typeEntity) {
        Intent intent = new Intent(context, (Class<?>) TypeEditActivity.class);
        intent.putExtra("init", typeEntity.id);
        intent.putExtra("init4", true);
        intent.putExtra("init6", typeEntity.detailType);
        return intent;
    }

    public static Intent create(Context context, @NonNull TypeEntity typeEntity, @Nullable ItemTypeEntity itemTypeEntity) {
        Intent intent = new Intent(context, (Class<?>) TypeEditActivity.class);
        intent.putExtra("init", typeEntity.id);
        if (itemTypeEntity != null) {
            intent.putExtra("init2", itemTypeEntity.id);
        }
        intent.putExtra("init6", typeEntity.detailType);
        return intent;
    }

    public static Intent create(Context context, @NonNull TypeEntity typeEntity, String str, boolean z4) {
        Intent intent = new Intent(context, (Class<?>) TypeEditActivity.class);
        intent.putExtra("init", typeEntity.id);
        intent.putExtra("init3", str);
        intent.putExtra("init6", typeEntity.detailType);
        intent.putExtra("init7", z4);
        return intent;
    }

    public static Intent createAddType(Context context, long j3, int i10) {
        Intent intent = new Intent(context, (Class<?>) TypeEditActivity.class);
        intent.putExtra("init4", true);
        intent.putExtra("init5", j3);
        intent.putExtra("init6", i10);
        return intent;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r1v1, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r1v4, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    public void save() {
        String strTrim = this.mBinding.edtName.getText().toString().trim();
        if (TextUtils.isEmpty(strTrim)) {
            Toaster.show(com.ledger.jz.R.string.detail_select_type_add_hint);
        } else {
            if (!((TypeEditViewModel) getViewModel()).verifyItemName(strTrim)) {
                Toaster.show(com.ledger.jz.R.string.detail_select_type_add_error_name);
                return;
            }
            if (((TypeEditViewModel) getViewModel()).isEditMode()) {
                showLoadingDialog(com.ledger.jz.R.string.doing);
            }
            new e(this, strTrim, this.mBinding.ckbBg.isChecked()).f(new Void[0]);
        }
    }

    /* JADX DEBUG: Method merged with bridge method: checkViewModel(Lcom/ledger/base/activity/BaseViewModel;)Z */
    public boolean checkViewModel(TypeEditViewModel typeEditViewModel) {
        if (typeEditViewModel.isEditBigType()) {
            return typeEditViewModel.getTypeEntity() != null;
        }
        return (typeEditViewModel.getTypeEntity() == null || typeEditViewModel.getItemTypeEntity() == null) ? false : true;
    }
    public View getAppBarLiftTargetView(View view) {
        return null;
    }
    public void initContentView() {
        DetailTypeEditActivityBinding detailTypeEditActivityBindingInflate = DetailTypeEditActivityBinding.inflate(getLayoutInflater());
        this.mBinding = detailTypeEditActivityBindingInflate;
        setContentView(detailTypeEditActivityBindingInflate.getRoot());
    }
    public void initFitsSystemView(View view) {
        u2.b.b(f1.b.l(com.ledger.jz.R.dimen.has_fab_list_bottom_margin), this.mBinding.rvList);
        u2.b.a(f1.b.j(BaseApplication.f1092a, 16.0f), this.mBinding.fab);
    }

    /* JADX DEBUG: Method merged with bridge method: initView(Lcom/ledger/base/activity/BaseViewModel;)V */
    /* JADX DEBUG: Multi-variable search result rejected for r2v10, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    public void initView(TypeEditViewModel typeEditViewModel) {
        this.mBinding.edtName.setText(typeEditViewModel.isEditBigType() ? typeEditViewModel.getTypeEntity().name : typeEditViewModel.getItemTypeEntity().name);
        int i10 = 0;
        if (typeEditViewModel.isOnlyEditIcon()) {
            this.mBinding.edtName.setEnabled(false);
            this.mBinding.tvIconOnlyTip.setVisibility(0);
        }
        if (typeEditViewModel.isEditMode()) {
            setActionBarTitle(getString(com.ledger.jz.R.string.detail_edit_type));
        } else {
            setActionBarTitle(getString(com.ledger.jz.R.string.detail_create_type));
            z.n(this.mBinding.edtName, this);
        }
        if (typeEditViewModel.isOnlyEditIcon() || typeEditViewModel.isEditBigType() || !TypeManageViewModel.hasBigType(typeEditViewModel.getTypeEntity().detailType)) {
            this.mBinding.tvType.setVisibility(8);
        } else {
            this.mBinding.tvType.setVisibility(0);
            this.mBinding.tvType.setText(((TypeEditViewModel) getViewModel()).getTypeEntity().name);
            this.mBinding.tvType.setOnClickListener(new c4.a(18, this, typeEditViewModel));
        }
        if (typeEditViewModel.isEditBigType()) {
            l3.b.j(typeEditViewModel.getTypeEntity(), this.mBinding.imgIcon);
        } else {
            l3.b.i(typeEditViewModel.getItemTypeEntity(), this.mBinding.imgIcon, 0, false);
        }
        GridLayoutManager gridLayoutManager = new GridLayoutManager(this, 5);
        gridLayoutManager.setSpanSizeLookup(new GridLayoutManager.SpanSizeLookup() { // from class: com.ledger.jz.setting.type.TypeEditActivity.2
            public int getSpanSize(int i11) {
                return TypeEditActivity.this.mAdapter.getItemType(i11) == GroupRecyclerAdapter.ItemType.GROUP_TITLE ? 5 : 1;
            }
        });
        this.mBinding.rvList.setLayoutManager(gridLayoutManager);
        this.mBinding.rvList.setHasFixedSize(true);
        this.mBinding.rvList.setOnItemClickListener(new c(this, typeEditViewModel));
        TypeIconActivity.IconAdapter iconAdapter = new TypeIconActivity.IconAdapter(this, TypeIconActivity.getIconData());
        this.mAdapter = iconAdapter;
        this.mBinding.rvList.setAdapter(iconAdapter);
        if (typeEditViewModel.getDetailType() == 0 || typeEditViewModel.getDetailType() == 1) {
            this.mBinding.rvBg.setVisibility(0);
            this.mBinding.rvScrollbar.setVisibility(0);
            this.mBinding.tvBg.setVisibility(0);
            if (typeEditViewModel.isEditMode() && typeEditViewModel.isEditBigType()) {
                this.mBinding.ckbBg.setVisibility(0);
            }
            ColorAdapter colorAdapter = new ColorAdapter(this, i10);
            this.mBinding.rvBg.setLayoutManager(new LinearLayoutManager(this, 0, false));
            this.mBinding.rvBg.setHasFixedSize(true);
            DetailTypeEditActivityBinding detailTypeEditActivityBinding = this.mBinding;
            detailTypeEditActivityBinding.rvScrollbar.a(detailTypeEditActivityBinding.rvBg);
            this.mBinding.rvBg.setOnItemClickListener(new d(this, colorAdapter, typeEditViewModel));
            this.mBinding.rvBg.setAdapter(colorAdapter);
            this.mBinding.rvBg.scrollToPosition(typeEditViewModel.getTint() - 1);
        }
        this.mBinding.fab.setOnClickListener(new com.ledger.jz.book.a(29, this));
    }

    /* JADX DEBUG: Method merged with bridge method: initViewModel(Landroid/os/Bundle;)Lcom/ledger/base/activity/BaseViewModel; */
    public TypeEditViewModel initViewModel(Bundle bundle) {
        return (TypeEditViewModel) new ViewModelProvider(this).get(TypeEditViewModel.class);
    }

    /* JADX DEBUG: Multi-variable search result rejected for r12v1, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    public void onActivityResult(int i10, int i11, @Nullable Intent intent) {
        super.onActivityResult(i10, i11, intent);
        if (i10 != 0 || i11 != -1 || intent == null) {
            h1.a.v(this, i10, i11, intent, new p(6, this), 90, 90, Bitmap.CompressFormat.PNG, false, 1, null);
            return;
        }
        TypeEditViewModel typeEditViewModel = (TypeEditViewModel) getViewModel();
        long longExtra = intent.getLongExtra("result", -1L);
        if (longExtra != -1) {
            typeEditViewModel.setTypeEntity((TypeEntity) com.ledger.jz.core.db.h.n(TypeEntity.class).d(longExtra));
            this.mBinding.tvType.setText(typeEditViewModel.getTypeEntity().name);
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v0, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    public boolean onBackPressedCompat() {
        ((TypeEditViewModel) getViewModel()).clearTempFile();
        return false;
    }
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(com.ledger.jz.R.menu.common_action_menu_save, menu);
        return true;
    }
    public boolean onOptionsItemSelected(@NonNull MenuItem menuItem) {
        if (menuItem.getItemId() != com.ledger.jz.R.id.action_save) {
            return super.onOptionsItemSelected(menuItem);
        }
        save();
        return true;
    }
}
