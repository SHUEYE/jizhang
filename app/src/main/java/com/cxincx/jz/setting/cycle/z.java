package com.cxincx.jz.setting.cycle;

import android.content.DialogInterface;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.app.AlertDialog;
import com.cxincx.jz.base.XXBaseActivity;
import com.cxincx.jz.entity.CycleEntity;
import com.cxincx.jz.setting.cycle.vm.InstallmentDetailViewModel;
import com.cxincx.jz.setting.cycle.vm.InstallmentModel;
import com.google.android.material.dialog.MaterialAlertDialogBuilder;
import com.google.android.material.textfield.TextInputEditText;

/* JADX INFO: loaded from: classes3.dex */
public final class z implements com.cxincx.base.adapter.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ InstallmentDetailViewModel f2226a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ InstallmentDetailActivity f2227b;

    public z(InstallmentDetailActivity installmentDetailActivity, InstallmentDetailViewModel installmentDetailViewModel) {
        this.f2227b = installmentDetailActivity;
        this.f2226a = installmentDetailViewModel;
    }
    public final void k(View view, int i10, Object obj, int i11) {
        InstallmentModel installmentModel = (InstallmentModel) obj;
        if (installmentModel.f2220e == null) {
            CycleEntity.CustomItem customItem = new CycleEntity.CustomItem();
            installmentModel.f2220e = customItem;
            customItem.index = i10;
            customItem.amount = installmentModel.f2219b;
            customItem.fee = installmentModel.c;
        }
        XXBaseActivity<?> activity = this.f2227b.getActivity();
        CycleEntity.CustomItem customItem2 = installmentModel.f2220e;
        this.f2226a.isRepay();
        y yVar = new y(this, i10);
        View viewInflate = LayoutInflater.from(activity).inflate(com.cxincx.jz.R.layout.installment_edit_dialog, (ViewGroup) null);
        TextInputEditText textInputEditText = (TextInputEditText) viewInflate.findViewById(com.cxincx.jz.R.id.edt_amount);
        TextInputEditText textInputEditText2 = (TextInputEditText) viewInflate.findViewById(com.cxincx.jz.R.id.edt_interest);
        textInputEditText.setText(com.cxincx.jz.utils.b.i(customItem2.amount));
        textInputEditText.setSelection(textInputEditText.getText().length());
        textInputEditText2.setText(com.cxincx.jz.utils.b.i(customItem2.fee));
        kotlin.collections.z.p(textInputEditText, activity, 200, false);
        MaterialAlertDialogBuilder materialAlertDialogBuilder = new MaterialAlertDialogBuilder(activity);
        materialAlertDialogBuilder.setTitle((CharSequence) activity.getString(com.cxincx.jz.R.string.cycle_installment_item_count, Integer.valueOf(customItem2.index + 1)));
        materialAlertDialogBuilder.setView(viewInflate);
        materialAlertDialogBuilder.setPositiveButton(com.cxincx.jz.R.string.action_confirm, (DialogInterface.OnClickListener) null);
        materialAlertDialogBuilder.setNegativeButton(com.cxincx.jz.R.string.action_cancel, (DialogInterface.OnClickListener) new c0(activity));
        materialAlertDialogBuilder.setCancelable(true);
        AlertDialog alertDialogCreate = materialAlertDialogBuilder.create();
        alertDialogCreate.show();
        alertDialogCreate.getButton(-1).setOnClickListener(new d0(customItem2, textInputEditText, textInputEditText2, activity, alertDialogCreate, yVar));
    }
}
