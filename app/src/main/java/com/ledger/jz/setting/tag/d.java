package com.ledger.jz.setting.tag;

import android.content.DialogInterface;
import android.view.View;
import androidx.appcompat.app.AlertDialog;
import com.ledger.jz.entity.TagEntity;
import com.ledger.jz.setting.tag.vm.TagEditViewModel;
import com.flask.colorpicker.ColorPickerView;

/* JADX INFO: loaded from: classes3.dex */
public final class d implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ TagEditActivity.ListAdapter f2354a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ TagEditActivity f2355b;

    public d(TagEditActivity tagEditActivity, TagEditActivity.ListAdapter listAdapter) {
        this.f2355b = tagEditActivity;
        this.f2354a = listAdapter;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r1v1, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    public final void onClick(View view) {
        TagEditActivity tagEditActivity = this.f2355b;
        w5.b bVarB = w5.b.b(tagEditActivity.getActivity());
        int i10 = com.ledger.jz.R.string.detail_tag_color_custom_title;
        AlertDialog.Builder builder = bVarB.f9230a;
        builder.setTitle(i10);
        bVarB.f9237k[0] = Integer.valueOf(TagEntity.g(tagEditActivity.getActivity(), ((TagEditViewModel) tagEditActivity.getViewModel()).getEntity().color));
        bVarB.c.setRenderer(w5.d.a(ColorPickerView.WHEEL_TYPE.FLOWER));
        bVarB.f9234h = false;
        bVarB.f9236j = true;
        int iJ = com.ledger.jz.core.util.c.j(tagEditActivity.getActivity());
        ColorPickerView colorPickerView = bVarB.c;
        colorPickerView.setColorEditTextColor(iJ);
        colorPickerView.setDensity(12);
        bVarB.f9230a.setPositiveButton(tagEditActivity.getString(com.ledger.jz.R.string.action_confirm), new com.ledger.jz.setting.auto.accessibility.f(27, bVarB, new c(this), false));
        builder.setNegativeButton(tagEditActivity.getString(com.ledger.jz.R.string.action_cancel), (DialogInterface.OnClickListener) null);
        bVarB.a().show();
    }
}
