package com.ledger.jz.setting;

import androidx.recyclerview.widget.RecyclerView;
import com.ledger.jz.entity.ConfigEntity;
import com.ledger.jz.entity.HomeOrderModel;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class l0 implements com.yanzhenjie.recyclerview.touch.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ HomeDataSettingActivity.ItemOrderAdapter f2296a;

    public l0(HomeDataSettingActivity.ItemOrderAdapter itemOrderAdapter) {
        this.f2296a = itemOrderAdapter;
    }
    public final boolean a(RecyclerView.ViewHolder viewHolder, RecyclerView.ViewHolder viewHolder2) {
        if (viewHolder.getItemViewType() != viewHolder2.getItemViewType()) {
            return false;
        }
        int adapterPosition = viewHolder.getAdapterPosition();
        int adapterPosition2 = viewHolder2.getAdapterPosition();
        HomeDataSettingActivity.ItemOrderAdapter itemOrderAdapter = this.f2296a;
        List<HomeOrderModel> data = itemOrderAdapter.getData();
        int order = data.get(adapterPosition).getOrder();
        data.get(adapterPosition).setOrder(data.get(adapterPosition2).getOrder());
        data.get(adapterPosition2).setOrder(order);
        Collections.swap(data, adapterPosition, adapterPosition2);
        itemOrderAdapter.notifyItemMoved(adapterPosition, adapterPosition2);
        return true;
    }
    public final void b(RecyclerView.ViewHolder viewHolder, int i10) {
        if (i10 == 0) {
            com.ledger.jz.core.db.h.n(ConfigEntity.class).j(com.ledger.jz.core.state.d.s());
        }
    }
}
