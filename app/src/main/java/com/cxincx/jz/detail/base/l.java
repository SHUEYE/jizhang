package com.cxincx.jz.detail.base;

import android.view.animation.AnimationUtils;
import androidx.lifecycle.Observer;
import com.cxincx.jz.base.XxActivity;
import com.cxincx.jz.databinding.DetailBatchEditLayoutBinding;
import com.cxincx.jz.detail.vm.DetailBatchEditViewModel;
import com.cxincx.jz.entity.DetailEntity;
import com.cxincx.jz.setting.export.vm.ExportViewModel;
import com.hjq.toast.Toaster;
import java.util.HashSet;

/* JADX INFO: loaded from: classes3.dex */
public final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final XxActivity f1330a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final DetailBatchEditLayoutBinding f1331b;
    public final BaseBatchEditViewModel c;
    public final k d;
    private final androidx.lifecycle.LifecycleOwner owner;

    public l(XxActivity xxActivity, DetailBatchEditLayoutBinding detailBatchEditLayoutBinding, BaseBatchEditViewModel baseBatchEditViewModel, k kVar) {
        this(xxActivity, detailBatchEditLayoutBinding, baseBatchEditViewModel, kVar, xxActivity);
    }
    public l(XxActivity xxActivity, DetailBatchEditLayoutBinding detailBatchEditLayoutBinding, BaseBatchEditViewModel baseBatchEditViewModel, k kVar, androidx.lifecycle.LifecycleOwner owner) {
        this.owner=owner;
        this.f1330a = xxActivity;
        this.f1331b = detailBatchEditLayoutBinding;
        this.c = baseBatchEditViewModel;
        this.d = kVar;
    }

    public final void a() {
        DetailBatchEditLayoutBinding detailBatchEditLayoutBinding = this.f1331b;
        detailBatchEditLayoutBinding.tvMerge.setOnClickListener(new i(this, 0));
        detailBatchEditLayoutBinding.tvLink.setOnClickListener(new i(this, 1));
        detailBatchEditLayoutBinding.tvEdit.setOnClickListener(new i(this, 2));
        detailBatchEditLayoutBinding.tvCheck.setOnClickListener(new i(this, 3));
        detailBatchEditLayoutBinding.tvExport.setOnClickListener(new i(this, 4));
        detailBatchEditLayoutBinding.tvMigrate.setOnClickListener(new i(this, 5));
        detailBatchEditLayoutBinding.tvRemove.setOnClickListener(new i(this, 6));
        detailBatchEditLayoutBinding.ckbAll.setOnCheckedChangeListener(new j(this));
        BaseBatchEditViewModel baseBatchEditViewModel = this.c;
        baseBatchEditViewModel.getSelectSet().observe(this.owner, new Observer<HashSet<DetailEntity>>() { // from class: com.cxincx.jz.detail.base.BatchUiHelper$9
            /* JADX DEBUG: Method merged with bridge method: onChanged(Ljava/lang/Object;)V */
            public void onChanged(HashSet<DetailEntity> hashSet) {
                boolean z4 = (hashSet == null || hashSet.isEmpty()) ? false : true;
                l.this.f1331b.tvEdit.setEnabled(z4);
                l.this.f1331b.tvExport.setEnabled(z4);
                l.this.f1331b.tvMigrate.setEnabled(z4);
                l.this.f1331b.tvRemove.setEnabled(z4);
                l.this.f1331b.tvLink.setEnabled(z4);
                l.this.f1331b.tvCheck.setEnabled(z4);
                l.this.f1331b.tvMerge.setEnabled(z4);
                l.this.f1331b.tvAmount.setText(DetailBatchEditViewModel.getSelectSumAmount(hashSet));
                l lVar = l.this;
                lVar.f1331b.tvCount.setText(lVar.f1330a.getString(com.cxincx.jz.R.string.batch_count, Integer.valueOf(hashSet == null ? 0 : hashSet.size())));
            }
        });
        if (baseBatchEditViewModel.isBatchMode()) {
            c(false);
        }
    }

    public final void b() {
        ExportViewModel exportViewModel = new ExportViewModel();
        if (!exportViewModel.verifyValidCount(this.c.getSelectSet().getValue())) {
            Toaster.show(com.cxincx.jz.R.string.setting_export_failure_count);
        } else {
            this.f1330a.showLoadingDialog(com.cxincx.jz.R.string.setting_exporting);
            new c5.a(2, this, exportViewModel).f(new Void[0]);
        }
    }

    public final void c(boolean z4) {
        this.d.a(z4);
        DetailBatchEditLayoutBinding detailBatchEditLayoutBinding = this.f1331b;
        detailBatchEditLayoutBinding.getRoot().setVisibility(0);
        if (z4) {
            detailBatchEditLayoutBinding.getRoot().startAnimation(AnimationUtils.loadAnimation(this.f1330a, com.cxincx.jz.R.anim.batch_edit_in));
        }
    }

    public final void d(DetailEntity detailEntity) {
        BaseBatchEditViewModel baseBatchEditViewModel = this.c;
        baseBatchEditViewModel.setBatchMode(!baseBatchEditViewModel.isBatchMode());
        boolean zIsBatchMode = baseBatchEditViewModel.isBatchMode();
        k kVar = this.d;
        kVar.h(zIsBatchMode);
        if (baseBatchEditViewModel.isBatchMode()) {
            baseBatchEditViewModel.getSelectSet().getValue().clear();
            if (detailEntity != null) {
                baseBatchEditViewModel.selectItem(detailEntity);
            }
            c(true);
            return;
        }
        DetailBatchEditLayoutBinding detailBatchEditLayoutBinding = this.f1331b;
        detailBatchEditLayoutBinding.ckbAll.setChecked(false);
        kVar.f();
        detailBatchEditLayoutBinding.getRoot().setVisibility(8);
        detailBatchEditLayoutBinding.getRoot().startAnimation(AnimationUtils.loadAnimation(this.f1330a, com.cxincx.jz.R.anim.batch_edit_out));
    }
}
