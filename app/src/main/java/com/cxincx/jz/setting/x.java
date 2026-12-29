package com.cxincx.jz.setting;

import com.cxincx.jz.entity.ConfigEntity;
import com.cxincx.jz.entity.DetailActionConfig;

/* JADX INFO: loaded from: classes3.dex */
public final class x implements com.cxincx.base.adapter.k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ DetailActionSettingActivity f2399a;

    public x(DetailActionSettingActivity detailActionSettingActivity) {
        this.f2399a = detailActionSettingActivity;
    }
    public final void i(int i10, int i11, int i12) {
        DetailActionSettingActivity detailActionSettingActivity = this.f2399a;
        DetailActionConfig.Item item = detailActionSettingActivity.mAdapter.getGroup(i10).items.get(i11);
        if (!item.hide) {
            o1.a.w(detailActionSettingActivity, 43, new w(this, item, i12), null, true);
            return;
        }
        item.hide = false;
        detailActionSettingActivity.mAdapter.notifyItemChanged(i12);
        com.cxincx.jz.core.db.h.n(ConfigEntity.class).j(com.cxincx.jz.core.state.d.s());
    }
}
