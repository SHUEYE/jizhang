package com.ledger.jz.detail;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import com.ledger.jz.detail.vm.DetailCreateFragmentViewModel;
import com.ledger.jz.entity.ItemTypeEntity;
import com.google.android.material.button.MaterialButton;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class b0 extends com.ledger.base.adapter.b {
    public final MutableLiveData c;
    public final /* synthetic */ DetailCreateFragment d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b0(DetailCreateFragment detailCreateFragment, FragmentActivity fragmentActivity, List list) {
        super(fragmentActivity, list);
        this.d = detailCreateFragment;
        this.c = new MutableLiveData();
    }

    /* JADX DEBUG: Multi-variable search result rejected for r2v12, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r2v3, resolved type: T */
    /* JADX DEBUG: Multi-variable search result rejected for r3v4, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    public final View getView(int i10, View view, ViewGroup viewGroup) {
        a0 a0Var;
        if (view == null) {
            view = LayoutInflater.from(this.f1095a).inflate(com.ledger.jz.R.layout.detial_type_grid_item, viewGroup, false);
            a0Var = new a0();
            MaterialButton materialButton = (MaterialButton) view.findViewById(com.ledger.jz.R.id.tv_name);
            a0Var.f1292a = materialButton;
            materialButton.setOnClickListener(new g(1, this));
            DetailCreateFragment detailCreateFragment = this.d;
            if (((DetailCreateFragmentViewModel) detailCreateFragment.getViewModel()).getDetailType() == 0 || ((DetailCreateFragmentViewModel) detailCreateFragment.getViewModel()).getDetailType() == 1) {
                a0Var.f1292a.setOnLongClickListener(new x(1, this));
            }
            view.setTag(a0Var);
        } else {
            a0Var = (a0) view.getTag();
        }
        a0Var.f1292a.setTag(com.ledger.jz.R.id.grid_item_type, Integer.valueOf(i10));
        ItemTypeEntity itemTypeEntity = (ItemTypeEntity) getItem(i10);
        a0Var.f1292a.setText(itemTypeEntity.name);
        MaterialButton materialButton2 = a0Var.f1292a;
        MutableLiveData mutableLiveData = this.c;
        materialButton2.setChecked(mutableLiveData.getValue() != null && ((ItemTypeEntity) mutableLiveData.getValue()).id == itemTypeEntity.id);
        com.ledger.jz.ui.UiLayouts.quickCategory(a0Var.f1292a, itemTypeEntity);
        return view;
    }
}
