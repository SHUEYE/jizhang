package com.ledger.jz.setting.export;

import android.text.TextUtils;
import android.view.View;
import com.ledger.jz.detail.DetailListActivity;
import com.ledger.jz.detail.vm.DetailQueryModel;
import com.ledger.jz.entity.ImportBillEntity;

/* JADX INFO: loaded from: classes3.dex */
public final class q implements com.yanzhenjie.recyclerview.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ImportManageActivity f2266a;

    public q(ImportManageActivity importManageActivity) {
        this.f2266a = importManageActivity;
    }
    public final void e(int i10, View view) {
        ImportManageActivity importManageActivity = this.f2266a;
        ImportBillEntity item = importManageActivity.mAdapter.getItem(i10);
        if (item != null) {
            DetailQueryModel detailQueryModel = new DetailQueryModel();
            detailQueryModel.f1544a = !TextUtils.isEmpty(item.remark) ? item.remark : s4.d.b(item.type);
            detailQueryModel.f1545b = com.ledger.jz.R.string.import_manage_empty;
            detailQueryModel.f1563x = 4;
            detailQueryModel.D = item.id;
            detailQueryModel.d = false;
            detailQueryModel.f1546e = false;
            detailQueryModel.c = false;
            detailQueryModel.F = true;
            detailQueryModel.G = true;
            DetailListActivity.start(importManageActivity.getActivity(), detailQueryModel);
        }
    }
}
