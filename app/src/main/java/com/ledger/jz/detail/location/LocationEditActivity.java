package com.ledger.jz.detail.location;

import android.content.Intent;
import android.os.Bundle;
import androidx.lifecycle.ViewModelProvider;
import com.ledger.jz.base.XxSettingActivity;
import com.ledger.jz.databinding.LocationEditActivityBinding;
import com.ledger.jz.detail.DetailCreateFragment;
import com.ledger.jz.detail.location.vm.LocationEditViewModel;
import com.ledger.jz.setting.type.g;
import com.google.android.material.textfield.TextInputEditText;

/* JADX INFO: loaded from: classes3.dex */
public class LocationEditActivity extends XxSettingActivity<LocationEditViewModel> {
    public LocationEditActivityBinding mBinding;

    public static void startForResult(DetailCreateFragment detailCreateFragment, long j3, int i10) {
        Intent intent = new Intent(detailCreateFragment.getContext(), (Class<?>) LocationEditActivity.class);
        intent.putExtra("init", j3);
        detailCreateFragment.startActivityForResult(intent, i10);
    }

    /* JADX DEBUG: Method merged with bridge method: checkViewModel(Lcom/ledger/base/activity/BaseViewModel;)Z */
    public boolean checkViewModel(LocationEditViewModel locationEditViewModel) {
        return locationEditViewModel.getEditEntity() != null;
    }
    public void initContentView() {
        LocationEditActivityBinding locationEditActivityBindingInflate = LocationEditActivityBinding.inflate(getLayoutInflater());
        this.mBinding = locationEditActivityBindingInflate;
        setContentView(locationEditActivityBindingInflate.getRoot());
    }

    /* JADX DEBUG: Method merged with bridge method: initView(Lcom/ledger/base/activity/BaseViewModel;)V */
    public void initView(LocationEditViewModel locationEditViewModel) {
        TextInputEditText textInputEditText = this.mBinding.edtName;
        String str = locationEditViewModel.getEditEntity().address;
        if (str == null) {
            str = "";
        }
        textInputEditText.setText(str);
        TextInputEditText textInputEditText2 = this.mBinding.edtName2;
        String str2 = locationEditViewModel.getEditEntity().addressDetail;
        textInputEditText2.setText(str2 != null ? str2 : "");
        this.mBinding.btnSave.setOnClickListener(new g(9, this));
    }

    /* JADX DEBUG: Method merged with bridge method: initViewModel(Landroid/os/Bundle;)Lcom/ledger/base/activity/BaseViewModel; */
    public LocationEditViewModel initViewModel(Bundle bundle) {
        return (LocationEditViewModel) new ViewModelProvider(this).get(LocationEditViewModel.class);
    }
}
