package com.ledger.jz.setting;

import android.content.DialogInterface;
import android.content.Intent;
import android.view.View;
import com.ledger.jz.detail.setting.DetailRemarkSettingActivity;
import com.ledger.jz.entity.DetailRestartConfig;
import com.google.android.material.dialog.MaterialAlertDialogBuilder;

/* JADX INFO: loaded from: classes3.dex */
public final class e0 implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2236a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ DetailCreateSettingActivity f2237b;

    public /* synthetic */ e0(DetailCreateSettingActivity detailCreateSettingActivity, int i10) {
        this.f2236a = i10;
        this.f2237b = detailCreateSettingActivity;
    }
    public final void onClick(View view) {
        DetailCreateSettingActivity detailCreateSettingActivity = this.f2237b;
        switch (this.f2236a) {
            case 0:
                detailCreateSettingActivity.startActivity(new Intent(detailCreateSettingActivity.getActivity(), (Class<?>) DetailRemarkSettingActivity.class));
                break;
            case 1:
                DetailRestartConfig detailRestartConfig = (DetailRestartConfig) com.ledger.jz.core.db.h.n(DetailRestartConfig.class).d(1L);
                if (detailRestartConfig == null) {
                    detailRestartConfig = new DetailRestartConfig();
                    detailRestartConfig.id = 1L;
                    com.ledger.jz.core.db.h.n(DetailRestartConfig.class).j(detailRestartConfig);
                }
                MaterialAlertDialogBuilder materialAlertDialogBuilderA = com.ledger.jz.widget.dialog.d.a(detailCreateSettingActivity.getActivity());
                materialAlertDialogBuilderA.setTitle(com.ledger.jz.R.string.setting_create_restart_title);
                materialAlertDialogBuilderA.setMultiChoiceItems(com.ledger.jz.R.array.restart_config, new boolean[]{detailRestartConfig.clearAmount, detailRestartConfig.clearRemark, detailRestartConfig.clearImage, detailRestartConfig.clearDate, detailRestartConfig.clearTag, detailRestartConfig.clearMember, detailRestartConfig.clearShop}, (DialogInterface.OnMultiChoiceClickListener) new com.ledger.jz.detail.widget.l(1, detailRestartConfig));
                materialAlertDialogBuilderA.setPositiveButton(com.ledger.jz.R.string.action_close, (DialogInterface.OnClickListener) null);
                materialAlertDialogBuilderA.show();
                break;
            case 2:
                HelpActivity.start(detailCreateSettingActivity.getActivity(), "file:///android_asset/support/common/17.html");
                break;
            case 3:
                detailCreateSettingActivity.mChange = true;
                detailCreateSettingActivity.startActivity(new Intent(detailCreateSettingActivity.getActivity(), (Class<?>) DetailActionSettingActivity.class));
                break;
            default:
                com.ledger.jz.widget.dialog.d.l(detailCreateSettingActivity.getActivity(), detailCreateSettingActivity.getResources().getStringArray(com.ledger.jz.R.array.image_quality_selector), new com.ledger.jz.book.f(13, this));
                break;
        }
    }
}
