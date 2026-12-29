package com.ledger.jz.detail.selector;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.SimpleItemAnimator;
import com.ledger.jz.databinding.DetailShopSelectDialogBinding;
import com.ledger.jz.detail.selector.base.BaseManageEntitySelectDialog;
import com.ledger.jz.entity.ShopEntity;
import com.ledger.jz.entity.ShopGroupEntity;
import com.ledger.jz.setting.base.BaseManageActivity;
import com.ledger.jz.setting.base.BaseManageChildAdapter;
import com.ledger.jz.setting.base.BaseManageGroupAdapter;
import com.ledger.jz.setting.shop.ShopEditActivity;
import com.ledger.jz.setting.shop.ShopGroupEditActivity;
import com.ledger.jz.setting.shop.ShopManageActivity;
import com.ledger.jz.setting.shop.vm.ShopManageViewModel;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class ShopSelectDialog extends BaseManageEntitySelectDialog<ShopManageViewModel, ShopGroupEntity, ShopEntity> {
    public DetailShopSelectDialogBinding mBinding;

    public ShopSelectDialog(@NonNull Context context, Bundle bundle, com.ledger.jz.detail.selector.base.e eVar) {
        super(context, bundle, eVar);
    }

    public static ShopSelectDialog showDialog(Context context, long j3, long j4, com.ledger.jz.detail.selector.base.b bVar) {
        return showDialog(context, j3, j4, bVar, null);
    }

    public static ShopSelectDialog showDialog(Context context, long j3, long j4, com.ledger.jz.detail.selector.base.b bVar, com.ledger.jz.detail.selector.base.e eVar) {
        Bundle bundle = new Bundle();
        bundle.putLong(BaseManageActivity.INIT_BOOK_ID, j3);
        bundle.putLong("init4", j4);
        ShopSelectDialog shopSelectDialog = new ShopSelectDialog(context, bundle, eVar);
        shopSelectDialog.setListener(bVar);
        shopSelectDialog.show();
        return shopSelectDialog;
    }

    public static ShopSelectDialog showDialog(Context context, long j3, com.ledger.jz.detail.selector.base.b bVar) {
        return showDialog(context, j3, -1L, bVar, null);
    }

    /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    public Intent getAddChildIntent() {
        String searchText = getSearchText();
        if (TextUtils.isEmpty(searchText)) {
            com.ledger.jz.detail.selector.base.e eVar = this.mAutoWidgetCallback;
            searchText = eVar != null ? (String) ((j7.d) eVar).f6679b : null;
        }
        String str = searchText;
        ShopGroupEntity shopGroupEntity = (ShopGroupEntity) this.mGroupAdapter.getCurrent();
        return ShopEditActivity.getIntentForCreate(getContext(), ((ShopManageViewModel) getViewModel()).getBookId(), shopGroupEntity == null ? 0L : shopGroupEntity.id, str, 1);
    }

    /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    public Intent getAddGroupIntent() {
        return ShopGroupEditActivity.getIntentForCreate(getContext(), ((ShopManageViewModel) getViewModel()).getBookId());
    }
    public RecyclerView getChildView() {
        return this.mBinding.rvItem;
    }
    public int getDialogTitle() {
        return com.ledger.jz.R.string.detail_shop_title;
    }
    public RecyclerView getGroupView() {
        return this.mBinding.rvGroup;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    public Intent getManageActivityIntent() {
        ShopGroupEntity shopGroupEntity = (ShopGroupEntity) this.mGroupAdapter.getCurrent();
        return ShopManageActivity.create(getContext(), ((ShopManageViewModel) getViewModel()).getBookId(), shopGroupEntity == null ? -1L : shopGroupEntity.id);
    }

    /* JADX DEBUG: Method merged with bridge method: initDialogContentView(Lcom/ledger/base/activity/BaseViewModel;)Landroid/view/View; */
    public View initDialogContentView(ShopManageViewModel shopManageViewModel) {
        DetailShopSelectDialogBinding detailShopSelectDialogBindingInflate = DetailShopSelectDialogBinding.inflate(getLayoutInflater());
        this.mBinding = detailShopSelectDialogBindingInflate;
        detailShopSelectDialogBindingInflate.rvGroup.setLayoutManager(this, new LinearLayoutManager(getContext()), 56, isFromActivity());
        this.mBinding.rvGroup.setHasFixedSize(true);
        ((SimpleItemAnimator) this.mBinding.rvGroup.getItemAnimator()).setSupportsChangeAnimations(false);
        this.mBinding.rvGroup.setLongPressDragEnabled(true, new n(this, 0));
        this.mBinding.rvItem.setLayoutManager(new LinearLayoutManager(getContext()));
        ((SimpleItemAnimator) this.mBinding.rvItem.getItemAnimator()).setSupportsChangeAnimations(false);
        this.mBinding.rvItem.setHasFixedSize(true);
        this.mBinding.rvItem.setLongPressDragEnabled(true, new n(this, 1));
        shopManageViewModel.getGroupLiveData().observe(this, new Observer<List<ShopGroupEntity>>() { // from class: com.ledger.jz.detail.selector.ShopSelectDialog.3
            /* JADX DEBUG: Method merged with bridge method: onChanged(Ljava/lang/Object;)V */
            public void onChanged(List<ShopGroupEntity> list) {
                ShopSelectDialog.this.updateGroupView(list);
            }
        });
        this.mBinding.tvEmpty.setOnClickListener(new com.ledger.jz.book.a(8, this));
        return this.mBinding.getRoot();
    }

    /* JADX DEBUG: Method merged with bridge method: initViewModel()Lcom/ledger/base/activity/BaseViewModel; */
    public ShopManageViewModel initViewModel() {
        return new ShopManageViewModel();
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v2, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r4v1, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference incomplete: some casts might be missing */
    public void updateChildView(List<ShopEntity> list) {
        BaseManageChildAdapter<ShopEntity, ?> baseManageChildAdapter = this.mAdapter;
        if (baseManageChildAdapter != null) {
            baseManageChildAdapter.updateData(list);
            return;
        }
        ShopManageActivity.ItemAdapter itemAdapter = new ShopManageActivity.ItemAdapter(getContext(), list, 0);
        this.mAdapter = itemAdapter;
        itemAdapter.setSelectMode(((ShopManageViewModel) getViewModel()).isBatchMode());
        this.mAdapter.setSelectSet(((ShopManageViewModel) getViewModel()).getSelectSet().getValue());
        this.mAdapter.setOnItemClickListener(new o(this, 1));
        this.mBinding.rvItem.setAdapter(this.mAdapter);
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v0, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r0v5, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r2v3, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r2v8, resolved type: ViewModel */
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
    public void updateGroupView(List<ShopGroupEntity> list) {
        int currentGroupPosition = ((ShopManageViewModel) getViewModel()).getCurrentGroupPosition();
        if (currentGroupPosition < 0 || currentGroupPosition >= list.size()) {
            currentGroupPosition = 0;
        }
        BaseManageGroupAdapter<ShopGroupEntity, ShopEntity, ?> baseManageGroupAdapter = this.mGroupAdapter;
        if (baseManageGroupAdapter == null) {
            ShopManageActivity.GroupAdapter groupAdapter = new ShopManageActivity.GroupAdapter(getContext(), list);
            this.mGroupAdapter = groupAdapter;
            groupAdapter.setSelectSet(((ShopManageViewModel) getViewModel()).getSelectSet().getValue());
            this.mGroupAdapter.setSelectMode(((ShopManageViewModel) getViewModel()).isBatchMode());
            this.mGroupAdapter.setOnItemClickListener(new o(this, 0));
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
            updateChildView(((ShopManageViewModel) getViewModel()).getItemData(list.get(currentGroupPosition)));
        }
    }
}
