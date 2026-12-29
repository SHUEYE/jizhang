package com.cxincx.jz.detail.widget;

import android.content.Intent;
import android.view.View;
import com.cxincx.jz.detail.vm.DetailCurrencyViewModel;
import com.cxincx.jz.widget.keyboard.KeyboardDialog;
import com.hjq.toast.Toaster;

/* JADX INFO: loaded from: classes3.dex */
public final class d implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1643a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ DetailCurrencyViewModel f1644b;
    public final /* synthetic */ DetailCurrencyActivity c;

    public /* synthetic */ d(DetailCurrencyActivity detailCurrencyActivity, DetailCurrencyViewModel detailCurrencyViewModel, int i10) {
        this.f1643a = i10;
        this.c = detailCurrencyActivity;
        this.f1644b = detailCurrencyViewModel;
    }
    public final void onClick(View view) {
        switch (this.f1643a) {
            case 0:
                DetailCurrencyActivity detailCurrencyActivity = this.c;
                KeyboardDialog keyboardDialog = new KeyboardDialog(detailCurrencyActivity.getActivity());
                keyboardDialog.setSupportNegative(false);
                keyboardDialog.setInitValue(detailCurrencyActivity.mBinding.layoutCurrencyAmount.getText());
                keyboardDialog.setKbOnTextChangeListener(new a2.a(16, this));
                keyboardDialog.show();
                break;
            case 1:
                com.cxincx.jz.setting.currency.c.l(this.c.getActivity(), new a2.a(17, this));
                break;
            case 2:
                DetailCurrencyActivity detailCurrencyActivity2 = this.c;
                KeyboardDialog keyboardDialog2 = new KeyboardDialog(detailCurrencyActivity2.getActivity());
                keyboardDialog2.setSupportNegative(false);
                keyboardDialog2.setInitValue(detailCurrencyActivity2.mBinding.layoutAmount.getText());
                keyboardDialog2.setKbOnTextChangeListener(new a2.a(18, this));
                keyboardDialog2.show();
                break;
            case 3:
                DetailCurrencyActivity detailCurrencyActivity3 = this.c;
                KeyboardDialog keyboardDialog3 = new KeyboardDialog(detailCurrencyActivity3.getActivity());
                keyboardDialog3.setSupportNegative(false);
                keyboardDialog3.setInitValue(detailCurrencyActivity3.mBinding.layoutAccountAmount.getText());
                keyboardDialog3.setKbOnTextChangeListener(new a2.a(19, this));
                keyboardDialog3.show();
                break;
            case 4:
                DetailCurrencyActivity detailCurrencyActivity4 = this.c;
                KeyboardDialog keyboardDialog4 = new KeyboardDialog(detailCurrencyActivity4.getActivity());
                keyboardDialog4.setSupportNegative(false);
                keyboardDialog4.setInitValue(detailCurrencyActivity4.mBinding.layoutAccountAmount2.getText());
                keyboardDialog4.setKbOnTextChangeListener(new a2.a(20, this));
                keyboardDialog4.show();
                break;
            default:
                DetailCurrencyViewModel detailCurrencyViewModel = this.f1644b;
                if (detailCurrencyViewModel.getCurrencyAmount() > 0.0d && (detailCurrencyViewModel.getAmount() == 0.0d || detailCurrencyViewModel.getAccountAmount() == 0.0d || detailCurrencyViewModel.getAccountAmount2() == 0.0d)) {
                    Toaster.show(com.cxincx.jz.R.string.detail_amount_paste_error2);
                } else {
                    Intent intent = new Intent();
                    intent.putExtra("result", detailCurrencyViewModel.getAmount());
                    intent.putExtra("result2", detailCurrencyViewModel.getCurrencyAmount());
                    intent.putExtra("result3", detailCurrencyViewModel.getCurrency());
                    intent.putExtra("result4", detailCurrencyViewModel.getAccountAmount());
                    intent.putExtra("result5", detailCurrencyViewModel.getAccountAmount2());
                    DetailCurrencyActivity detailCurrencyActivity5 = this.c;
                    detailCurrencyActivity5.setResult(-1, intent);
                    detailCurrencyActivity5.finish();
                }
                break;
        }
    }
}
