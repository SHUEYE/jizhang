package com.cxincx.jz.detail;

import android.content.Context;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.cxincx.base.activity.BaseApplication;
import com.cxincx.jz.entity.ItemTypeEntity;
import com.cxincx.jz.widget.AmountTextView;

/* JADX INFO: loaded from: classes3.dex */
public final class x implements View.OnLongClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1674a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f1675b;

    public /* synthetic */ x(int i10, Object obj) {
        this.f1674a = i10;
        this.f1675b = obj;
    }
    public final boolean onLongClick(View view) {
        Object obj = this.f1675b;
        int i10 = 0;
        switch (this.f1674a) {
            case 0:
                AmountTextView amountTextView = ((DetailCreateFragment) obj).mBinding.tvAmount;
                kotlin.reflect.w.J(amountTextView, amountTextView.getText().toString(), new i(22, this));
                return true;
            default:
                Integer num = (Integer) view.getTag(com.cxincx.jz.R.id.grid_item_type);
                if (num == null) {
                    return false;
                }
                b0 b0Var = (b0) obj;
                ItemTypeEntity itemTypeEntity = (ItemTypeEntity) b0Var.getItem(num.intValue());
                FragmentActivity activity = b0Var.d.getActivity();
                int i11 = com.cxincx.jz.R.string.action_remove;
                Context context = b0Var.f1095a;
                if (context == null) {
                    context = BaseApplication.f1092a;
                }
                String string = context.getString(i11);
                int i12 = com.cxincx.jz.R.string.detail_remove_type;
                Object[] objArr = {itemTypeEntity.name};
                Context context2 = b0Var.f1095a;
                if (context2 == null) {
                    context2 = BaseApplication.f1092a;
                }
                String string2 = context2.getString(i12, objArr);
                int i13 = com.cxincx.jz.R.string.action_confirm;
                Context context3 = b0Var.f1095a;
                if (context3 == null) {
                    context3 = BaseApplication.f1092a;
                }
                com.cxincx.jz.widget.dialog.d.f(activity, string, string2, context3.getString(i13), new z(i10, this, itemTypeEntity));
                return true;
        }
    }
}
