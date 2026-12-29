package com.cxincx.jz.setting;

import androidx.recyclerview.widget.RecyclerView;
import com.cxincx.jz.entity.ConfigEntity;

/* JADX INFO: loaded from: classes3.dex */
public final class z implements com.yanzhenjie.recyclerview.touch.d {
    public final void b(RecyclerView.ViewHolder viewHolder, int i10) {
        if (i10 == 0) {
            com.cxincx.jz.core.db.h.n(ConfigEntity.class).j(com.cxincx.jz.core.state.d.s());
        }
    }
}
