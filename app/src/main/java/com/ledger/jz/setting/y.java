package com.ledger.jz.setting;

import androidx.recyclerview.widget.RecyclerView;
import com.ledger.jz.entity.DetailActionConfig;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class y implements com.yanzhenjie.recyclerview.touch.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ DetailActionSettingActivity f2401a;

    public y(DetailActionSettingActivity detailActionSettingActivity) {
        this.f2401a = detailActionSettingActivity;
    }
    public final boolean a(RecyclerView.ViewHolder viewHolder, RecyclerView.ViewHolder viewHolder2) {
        int adapterPosition = viewHolder.getAdapterPosition();
        int adapterPosition2 = viewHolder2.getAdapterPosition();
        DetailActionSettingActivity detailActionSettingActivity = this.f2401a;
        com.ledger.base.adapter.j groupChildPosition = detailActionSettingActivity.mAdapter.getGroupChildPosition(adapterPosition);
        com.ledger.base.adapter.j groupChildPosition2 = detailActionSettingActivity.mAdapter.getGroupChildPosition(adapterPosition2);
        int i10 = groupChildPosition.f1106a;
        if (i10 == -1 || groupChildPosition.f1107b == -1 || groupChildPosition2.f1107b == -1 || i10 != groupChildPosition2.f1106a) {
            return false;
        }
        List<DetailActionConfig.Item> list = detailActionSettingActivity.mAdapter.getGroupList().get(groupChildPosition.f1106a).items;
        int i11 = list.get(groupChildPosition.f1107b).order;
        list.get(groupChildPosition.f1107b).order = list.get(groupChildPosition2.f1107b).order;
        list.get(groupChildPosition2.f1107b).order = i11;
        Collections.swap(list, groupChildPosition.f1107b, groupChildPosition2.f1107b);
        detailActionSettingActivity.mAdapter.notifyItemMoved(adapterPosition, adapterPosition2);
        detailActionSettingActivity.mAdapter.notifyItemChanged(adapterPosition);
        detailActionSettingActivity.mAdapter.notifyItemChanged(adapterPosition2);
        return true;
    }
    public final void b(RecyclerView.ViewHolder viewHolder) {
    }
}
