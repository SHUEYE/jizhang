// Modified for the free edition: billing flows removed; bookkeeping and backup retained.
package com.cxincx.jz.detail.widget;

import android.content.Context;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.widget.EditText;
import androidx.appcompat.app.AlertDialog;
import com.cxincx.jz.databinding.DetailCreateHandlingFeeLayoutBinding;
import com.cxincx.jz.databinding.WidgetEditDialogBinding;
import com.cxincx.jz.entity.CycleEntity;
import com.cxincx.jz.entity.DetailEntity;
import com.cxincx.jz.setting.cycle.InstallmentCreateActivity;
import com.cxincx.jz.setting.cycle.vm.InstallmentCreateViewModel;
import com.cxincx.jz.widget.CommonTipView;
import com.cxincx.jz.about.FreeEditionActivity;
import com.hjq.toast.Toaster;
import kotlin.collections.z;

/* JADX INFO: loaded from: classes3.dex */
public final class i implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1654a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f1655b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ i(KeyEvent.Callback callback, Object obj, Object obj2, int i10) {
        this.f1654a = i10;
        this.d = callback;
        this.f1655b = obj;
        this.c = obj2;
    }

    public i(AlertDialog alertDialog, DetailCreateHandlingFeeLayoutBinding detailCreateHandlingFeeLayoutBinding, Context context) {
        this.f1654a = 0;
        this.f1655b = alertDialog;
        this.c = detailCreateHandlingFeeLayoutBinding;
        this.d = context;
    }

    public i(com.cxincx.jz.widget.dialog.b bVar, AlertDialog alertDialog, EditText editText) {
        this.f1654a = 3;
        this.c = bVar;
        this.f1655b = alertDialog;
        this.d = editText;
    }

    public /* synthetic */ i(Object obj, Object obj2, AlertDialog alertDialog, int i10) {
        this.f1654a = i10;
        this.d = obj;
        this.c = obj2;
        this.f1655b = alertDialog;
    }
    public final void onClick(View view) {
        switch (this.f1654a) {
            case 0:
                boolean zB = com.cxincx.jz.core.state.d.b("handling_fee_dialog_type", false);
                com.cxincx.jz.core.state.d.A(Boolean.valueOf(!zB), "handling_fee_dialog_type");
                Context context = (Context) this.d;
                AlertDialog alertDialog = (AlertDialog) this.f1655b;
                DetailCreateHandlingFeeLayoutBinding detailCreateHandlingFeeLayoutBinding = (DetailCreateHandlingFeeLayoutBinding) this.c;
                if (!zB) {
                    alertDialog.setTitle(com.cxincx.jz.R.string.detail_create_handling_fee_dialog_title2);
                    detailCreateHandlingFeeLayoutBinding.layoutOther.setVisibility(0);
                    detailCreateHandlingFeeLayoutBinding.layoutNormal.setVisibility(8);
                    z.o(detailCreateHandlingFeeLayoutBinding.edtOther, context);
                } else {
                    alertDialog.setTitle(com.cxincx.jz.R.string.detail_create_handling_fee_dialog_title3);
                    detailCreateHandlingFeeLayoutBinding.layoutOther.setVisibility(8);
                    detailCreateHandlingFeeLayoutBinding.layoutNormal.setVisibility(0);
                    z.o(detailCreateHandlingFeeLayoutBinding.edt, context);
                }
                break;
            case 1:
                CycleEntity cycleEntity = (CycleEntity) this.f1655b;
                if (cycleEntity.h()) {
                    DetailEntity detailEntity = cycleEntity.detailEntity;
                    if (detailEntity == null || detailEntity.h() <= 0.0d) {
                        Toaster.show(com.cxincx.jz.R.string.common_error_amount_invalid);
                    } else if (cycleEntity.detailEntity.account.getTarget() == null) {
                        Toaster.show(com.cxincx.jz.R.string.new_detail_tip_account_error);
                    }
                } else if (cycleEntity.data == null) {
                    Toaster.show(com.cxincx.jz.R.string.cycle_tip_no_detail);
                }
                if (System.currentTimeMillis() - cycleEntity.startTime > 946080000000L) {
                    Toaster.show(com.cxincx.jz.R.string.cycle_tip_start);
                } else if (cycleEntity.endMode == 2 && cycleEntity.executeCount <= 0) {
                    Toaster.show(com.cxincx.jz.R.string.cycle_installment_count_tip);
                } else {
                    boolean zIsEditMode = ((InstallmentCreateViewModel) this.c).isEditMode();
                    InstallmentCreateActivity installmentCreateActivity = (InstallmentCreateActivity) this.d;
                    if (!zIsEditMode) {
                        installmentCreateActivity.startPreview(cycleEntity);
                    } else {
                        installmentCreateActivity.showSaveDialog(cycleEntity);
                    }
                }
                break;
            case 2:
                String str = (String) this.f1655b;
                boolean zIsEmpty = TextUtils.isEmpty(str);
                CommonTipView commonTipView = (CommonTipView) this.d;
                String str2 = (String) this.c;
                if (!zIsEmpty) {
                    com.cxincx.jz.widget.dialog.d.t(commonTipView.getContext(), str, str2);
                } else {
                    com.cxincx.jz.widget.dialog.d.s(commonTipView.getContext(), str2);
                }
                break;
            case 3:
                com.cxincx.jz.widget.dialog.b bVar = (com.cxincx.jz.widget.dialog.b) this.c;
                if (bVar != null) {
                    bVar.f((AlertDialog) this.f1655b, ((EditText) this.d).getText().toString().trim());
                }
                break;
            case 4:
                WidgetEditDialogBinding widgetEditDialogBinding = (WidgetEditDialogBinding) this.c;
                String strK = androidx.appcompat.app.f.k(widgetEditDialogBinding.edt);
                com.cxincx.jz.widget.dialog.e eVar = (com.cxincx.jz.widget.dialog.e) this.d;
                if (eVar.f2482j && TextUtils.isEmpty(strK)) {
                    widgetEditDialogBinding.layout.setError("必填项");
                } else {
                    com.cxincx.jz.widget.dialog.f fVar = eVar.f2484l;
                    if (fVar != null) {
                        fVar.e((AlertDialog) this.f1655b, widgetEditDialogBinding.layout, strK);
                    }
                }
                break;
            default: return;
        }
    }
}
