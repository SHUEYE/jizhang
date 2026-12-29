package com.cxincx.jz.detail.selector;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.SimpleItemAnimator;
import com.cxincx.jz.databinding.DetailTypeSelectDialogBinding;
import com.cxincx.jz.detail.selector.base.BaseManageEntitySelectDialog;
import com.cxincx.jz.entity.ItemTypeEntity;
import com.cxincx.jz.entity.TypeEntity;
import com.cxincx.jz.setting.base.BaseManageActivity;
import com.cxincx.jz.setting.base.BaseManageChildAdapter;
import com.cxincx.jz.setting.base.BaseManageGroupAdapter;
import com.cxincx.jz.setting.type.TypeEditActivity;
import com.cxincx.jz.setting.type.TypeManageActivity;
import com.cxincx.jz.setting.type.vm.TypeManageViewModel;
import com.hjq.toast.Toaster;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class TypeSelectDialog extends BaseManageEntitySelectDialog<TypeManageViewModel, TypeEntity, ItemTypeEntity> {
    public DetailTypeSelectDialogBinding mBinding;

    public TypeSelectDialog(@NonNull Context context, Bundle bundle, com.cxincx.jz.detail.selector.base.e eVar) {
        super(context, bundle, eVar);
    }

    public static TypeSelectDialog showDialog(Context context, int i10, long j3, long j4, com.cxincx.jz.detail.selector.base.b bVar) {
        return showDialog(context, i10, j3, j4, bVar, null);
    }

    public static TypeSelectDialog showDialog(Context context, int i10, long j3, long j4, com.cxincx.jz.detail.selector.base.b bVar, com.cxincx.jz.detail.selector.base.e eVar) {
        Bundle bundle = new Bundle();
        bundle.putInt("init", i10);
        bundle.putLong(BaseManageActivity.INIT_BOOK_ID, j3);
        bundle.putLong("init4", j4);
        TypeSelectDialog typeSelectDialog = new TypeSelectDialog(context, bundle, eVar);
        typeSelectDialog.setListener(bVar);
        typeSelectDialog.show();
        return typeSelectDialog;
    }

    public static TypeSelectDialog showDialog(Context context, int i10, long j3, com.cxincx.jz.detail.selector.base.b bVar) {
        return showDialog(context, i10, j3, bVar, (com.cxincx.jz.detail.selector.base.e) null);
    }

    public static TypeSelectDialog showDialog(Context context, int i10, long j3, com.cxincx.jz.detail.selector.base.b bVar, com.cxincx.jz.detail.selector.base.e eVar) {
        return showDialog(context, i10, j3, -1L, bVar, eVar);
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v5, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r0v8, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    public Intent getAddChildIntent() {
        TypeEntity defaultIncomeType = (TypeEntity) this.mGroupAdapter.getCurrent();
        if (defaultIncomeType == null) {
            if (((TypeManageViewModel) getViewModel()).hasGroup()) {
                Toaster.show(com.cxincx.jz.R.string.detail_select_type_add_error);
                return null;
            }
            defaultIncomeType = ((TypeManageViewModel) getViewModel()).getDefaultIncomeType();
        }
        return TypeEditActivity.create(getContext(), defaultIncomeType, getSearchText(), true);
    }

    /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r3v0, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    public Intent getAddGroupIntent() {
        return TypeEditActivity.createAddType(getContext(), ((TypeManageViewModel) getViewModel()).getBookId(), ((TypeManageViewModel) getViewModel()).getDetailType());
    }
    public RecyclerView getChildView() {
        return this.mBinding.rvItem;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v0, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r0v3, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r0v6, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r0v9, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    public int getDialogTitle() {
        if (((TypeManageViewModel) getViewModel()).getDetailType() == 0) {
            return com.cxincx.jz.R.string.speeding;
        }
        if (((TypeManageViewModel) getViewModel()).getDetailType() == 1) {
            return com.cxincx.jz.R.string.income;
        }
        if (((TypeManageViewModel) getViewModel()).getDetailType() == 2) {
            return com.cxincx.jz.R.string.transfer;
        }
        return ((TypeManageViewModel) getViewModel()).getDetailType() == 3 ? com.cxincx.jz.R.string.borrow : com.cxincx.jz.R.string.system;
    }
    public RecyclerView getGroupView() {
        return this.mBinding.rvGroup;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r3v0, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    public Intent getManageActivityIntent() {
        TypeEntity typeEntity = (TypeEntity) this.mGroupAdapter.getCurrent();
        return TypeManageActivity.create(getContext(), ((TypeManageViewModel) getViewModel()).getDetailType(), true, ((TypeManageViewModel) getViewModel()).getBookId(), typeEntity == null ? -1L : typeEntity.id);
    }

    /* JADX DEBUG: Method merged with bridge method: initDialogContentView(Lcom/cxincx/base/activity/BaseViewModel;)Landroid/view/View; */
    public View initDialogContentView(TypeManageViewModel typeManageViewModel) {
        this.mBinding = DetailTypeSelectDialogBinding.inflate(getLayoutInflater());
        if (TypeManageViewModel.isOnlyEditIcon(typeManageViewModel.getDetailType())) {
            Menu menu = getMenu();
            menu.findItem(com.cxincx.jz.R.id.action_add).setVisible(false);
            menu.findItem(com.cxincx.jz.R.id.action_manage).setVisible(false);
            menu.findItem(com.cxincx.jz.R.id.action_search).setVisible(false);
        }
        if (typeManageViewModel.hasGroup()) {
            this.mBinding.rvGroup.setVisibility(0);
            this.mBinding.rvGroup.setLayoutManager(this, new LinearLayoutManager(getContext()), 56, isFromActivity());
            this.mBinding.rvGroup.setHasFixedSize(true);
            ((SimpleItemAnimator) this.mBinding.rvGroup.getItemAnimator()).setSupportsChangeAnimations(false);
            this.mBinding.rvGroup.setLongPressDragEnabled(true, new r(this, 0));
        } else {
            this.mBinding.rvGroup.setVisibility(8);
        }
        this.mBinding.rvItem.setLayoutManager(new LinearLayoutManager(getContext()));
        ((SimpleItemAnimator) this.mBinding.rvItem.getItemAnimator()).setSupportsChangeAnimations(false);
        this.mBinding.rvItem.setHasFixedSize(true);
        this.mBinding.rvItem.setLongPressDragEnabled(true, new r(this, 1));
        typeManageViewModel.getGroupLiveData().observe(this, new Observer<List<TypeEntity>>() { // from class: com.cxincx.jz.detail.selector.TypeSelectDialog.3
            /* JADX DEBUG: Method merged with bridge method: onChanged(Ljava/lang/Object;)V */
            public void onChanged(List<TypeEntity> list) {
                TypeSelectDialog.this.updateGroupView(list);
            }
        });
        return this.mBinding.getRoot();
    }

    /* JADX DEBUG: Method merged with bridge method: initViewModel()Lcom/cxincx/base/activity/BaseViewModel; */
    public TypeManageViewModel initViewModel() {
        return new TypeManageViewModel();
    }

    /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference incomplete: some casts might be missing */
    public void updateChildView(List<ItemTypeEntity> list) {
        BaseManageChildAdapter<ItemTypeEntity, ?> baseManageChildAdapter = this.mAdapter;
        if (baseManageChildAdapter != null) {
            baseManageChildAdapter.updateData(list);
            return;
        }
        TypeManageActivity.ItemAdapter itemAdapter = new TypeManageActivity.ItemAdapter(getContext(), list, ((TypeManageViewModel) getViewModel()).getDetailType(), false);
        this.mAdapter = itemAdapter;
        itemAdapter.setOnItemClickListener(new s(this, 1));
        this.mBinding.rvItem.setAdapter(this.mAdapter);
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v0, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r0v5, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r3v0, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public void updateGroupView(List<TypeEntity> list) {
        int currentGroupPosition = ((TypeManageViewModel) getViewModel()).getCurrentGroupPosition();
        if (currentGroupPosition < 0 || currentGroupPosition >= list.size()) {
            currentGroupPosition = 0;
        }
        BaseManageGroupAdapter<TypeEntity, ItemTypeEntity, ?> baseManageGroupAdapter = this.mGroupAdapter;
        if (baseManageGroupAdapter == null) {
            TypeManageActivity.GroupAdapter groupAdapter = new TypeManageActivity.GroupAdapter(getContext(), list, ((TypeManageViewModel) getViewModel()).getDetailType());
            this.mGroupAdapter = groupAdapter;
            groupAdapter.setOnItemClickListener(new s(this, 0));
            this.mGroupAdapter.setSelectPosition(currentGroupPosition);
            this.mBinding.rvGroup.setCurrentCount(list.size() + 1);
            this.mBinding.rvGroup.setAdapter(this.mGroupAdapter);
        } else {
            baseManageGroupAdapter.setSelectPosition(currentGroupPosition);
            this.mBinding.rvGroup.setCurrentCount(list.size() + 1);
            this.mGroupAdapter.updateData(list);
        }
        if (list.size() <= 0) {
            updateChildView(null);
        } else {
            updateChildView(((TypeManageViewModel) getViewModel()).getItemData(list.get(currentGroupPosition)));
        }
    }
}
