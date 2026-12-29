package com.ledger.jz.detail.widget;

import android.text.TextUtils;
import com.ledger.jz.databinding.DetailCreateHandlingFeeLayoutBinding;
import com.ledger.jz.setting.export.ExportFragment;
import com.ledger.jz.setting.export.vm.ExportViewModel;
import com.google.android.material.button.MaterialButtonToggleGroup;
import com.google.android.material.chip.Chip;
import java.util.Calendar;

/* JADX INFO: loaded from: classes3.dex */
public final class h implements com.google.android.material.button.MaterialButtonToggleGroup.OnButtonCheckedListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1652a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f1653b;
    public final /* synthetic */ Object c;

    public h(DetailCreateHandlingFeeLayoutBinding detailCreateHandlingFeeLayoutBinding, boolean[] zArr) {
        this.f1652a = 0;
        this.f1653b = detailCreateHandlingFeeLayoutBinding;
        this.c = zArr;
    }

    public h(ExportFragment exportFragment, ExportViewModel exportViewModel) {
        this.f1652a = 1;
        this.c = exportFragment;
        this.f1653b = exportViewModel;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r3v22, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r3v26, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r3v29, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r3v32, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r3v35, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r3v38, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r3v40, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    public final void onButtonChecked(MaterialButtonToggleGroup materialButtonToggleGroup, int i10, boolean z4) {
        switch (this.f1652a) {
            case 0:
                if (z4) {
                    int i11 = com.ledger.jz.R.id.rb_amount;
                    DetailCreateHandlingFeeLayoutBinding detailCreateHandlingFeeLayoutBinding = (DetailCreateHandlingFeeLayoutBinding) this.f1653b;
                    if (i10 != i11) {
                        detailCreateHandlingFeeLayoutBinding.input.setHint(com.ledger.jz.R.string.detail_create_handling_fee_dialog_msg3);
                        boolean[] zArr = (boolean[]) this.c;
                        if (!zArr[0]) {
                            zArr[0] = true;
                            String strQ = detailCreateHandlingFeeLayoutBinding.tab.getSelectedTabPosition() == 0 ? com.ledger.jz.core.state.d.q("handling_fee_dialog_rate1", "") : com.ledger.jz.core.state.d.q("handling_fee_dialog_rate2", "");
                            detailCreateHandlingFeeLayoutBinding.edt.setText(strQ);
                            if (!TextUtils.isEmpty(strQ)) {
                                detailCreateHandlingFeeLayoutBinding.edt.selectAll();
                            }
                        } else {
                            detailCreateHandlingFeeLayoutBinding.edt.setText("");
                        }
                    } else {
                        detailCreateHandlingFeeLayoutBinding.input.setHint(com.ledger.jz.R.string.detail_create_handling_fee_dialog_msg);
                        detailCreateHandlingFeeLayoutBinding.edt.setText("");
                    }
                }
                break;
            default:
                if (z4) {
                    int i12 = com.ledger.jz.R.id.custom;
                    ExportFragment exportFragment = (ExportFragment) this.c;
                    if (i10 != i12) {
                        exportFragment.mBinding.layoutDate.setVisibility(8);
                        if (i10 != com.ledger.jz.R.id.all) {
                            ((ExportViewModel) exportFragment.getViewModel()).setAll(false);
                            if (i10 == com.ledger.jz.R.id.current_month) {
                                ((ExportViewModel) exportFragment.getViewModel()).getStartDate().setTime(com.ledger.jz.setting.cycle.m.r(Calendar.getInstance()));
                                ((ExportViewModel) exportFragment.getViewModel()).getEndDate().setTimeInMillis(System.currentTimeMillis());
                            } else if (i10 == com.ledger.jz.R.id.current_year) {
                                ((ExportViewModel) exportFragment.getViewModel()).getStartDate().setTime(com.ledger.jz.setting.cycle.m.v(Calendar.getInstance()));
                                ((ExportViewModel) exportFragment.getViewModel()).getEndDate().setTimeInMillis(System.currentTimeMillis());
                            }
                        } else {
                            ((ExportViewModel) exportFragment.getViewModel()).setAll(true);
                        }
                    } else {
                        ((ExportViewModel) exportFragment.getViewModel()).setAll(false);
                        exportFragment.mBinding.layoutDate.setVisibility(0);
                        Chip chip = exportFragment.mBinding.tvStartDate;
                        ExportViewModel exportViewModel = (ExportViewModel) this.f1653b;
                        chip.setText(o1.h.v(exportViewModel.getStartDate().getTimeInMillis()));
                        exportFragment.mBinding.tvEndDate.setText(o1.h.v(exportViewModel.getEndDate().getTimeInMillis()));
                    }
                }
                break;
        }
    }
}
