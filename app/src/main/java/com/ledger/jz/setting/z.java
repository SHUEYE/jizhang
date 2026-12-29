package com.ledger.jz.setting;

import androidx.recyclerview.widget.RecyclerView;
import com.ledger.jz.entity.ConfigEntity;

/* JADX INFO: loaded from: classes3.dex */
public final class z implements com.yanzhenjie.recyclerview.touch.d {
    public final void b(RecyclerView.ViewHolder viewHolder, int i10) {
        if (i10 == 0) {
            com.ledger.jz.core.db.h.n(ConfigEntity.class).j(com.ledger.jz.core.state.d.s());
        }
    }
}
