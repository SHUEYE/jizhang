package com.ledger.jz.detail.selector;

import com.ledger.jz.entity.MemberEntity;
import com.ledger.jz.widget.keyboard.KeyboardDialog;

/* JADX INFO: loaded from: classes3.dex */
public final class m implements Runnable {
    public MemberSelectDialog _outer() { return this.c._outer(); }

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ MemberSelectDialog.ViewHolder f1500a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ MemberEntity f1501b;
    public final /* synthetic */ MemberSelectDialog.ItemAdapter c;

    public m(MemberSelectDialog.ItemAdapter itemAdapter, MemberSelectDialog.ViewHolder viewHolder, MemberEntity memberEntity) {
        this.c = itemAdapter;
        this.f1500a = viewHolder;
        this.f1501b = memberEntity;
    }
    public final void run() {
        KeyboardDialog keyboardDialog = new KeyboardDialog(this.c._outer().getRealContext());
        keyboardDialog.setInitValue(this.f1500a.binding.tvAmount.getText().toString());
        keyboardDialog.setSupportNegative(false);
        keyboardDialog.setKbOnTextChangeListener(new k(this));
        keyboardDialog.setKbOnConfirmListener(new l(this));
        keyboardDialog.show();
    }
}
