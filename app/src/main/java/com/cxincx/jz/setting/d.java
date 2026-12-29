package com.cxincx.jz.setting;

import android.content.Context;
import android.content.DialogInterface;
import android.content.pm.PackageManager;
import android.view.View;
import com.cxincx.jz.detail.DetailCreateStarter;
import com.cxincx.jz.setting.auto.AutoWidget;
import com.cxincx.jz.setting.auto.service.AutoConfig;
import com.cxincx.jz.widget.keyboard.KeyboardWidget;
import com.google.android.material.dialog.MaterialAlertDialogBuilder;

/* JADX INFO: loaded from: classes3.dex */
public final class d implements View.OnLongClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2228a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f2229b;

    public /* synthetic */ d(int i10, Object obj) {
        this.f2228a = i10;
        this.f2229b = obj;
    }
    public final boolean onLongClick(View view) {
        String str;
        switch (this.f2228a) {
            case 0:
                com.cxincx.jz.account.vm.b.i((String) this.f2229b);
                break;
            case 1:
                StringBuilder sb = new StringBuilder();
                AutoWidget autoWidget = (AutoWidget) this.f2229b;
                Context context = autoWidget.mContext;
                try {
                    str = (String) context.getPackageManager().getApplicationLabel(context.getPackageManager().getApplicationInfo(context.getPackageName(), 0));
                } catch (PackageManager.NameNotFoundException unused) {
                    str = "";
                }
                sb.append(str);
                sb.append(" ");
                sb.append(com.bumptech.glide.c.c(autoWidget.mContext));
                sb.append(" ");
                sb.append(AutoConfig.getAppName(autoWidget.vm.d));
                sb.append("\n");
                sb.append(autoWidget.vm.f6128e);
                com.cxincx.jz.account.vm.b.j(sb.toString());
                autoWidget.showError("已复制到剪切板");
                break;
            case 2:
                if (com.cxincx.jz.core.state.d.f9449f) {
                    com.cxincx.jz.core.util.j.b(view);
                }
                KeyboardWidget keyboardWidget = (KeyboardWidget) this.f2229b;
                if (!keyboardWidget.f2504i) {
                    keyboardWidget.j("0");
                } else {
                    keyboardWidget.i("");
                }
                break;
            default:
                int i10 = com.cxincx.jz.core.state.d.R;
                x3.d dVar = (x3.d) this.f2229b;
                if (i10 == -1) {
                    dVar.getClass();
                    MaterialAlertDialogBuilder materialAlertDialogBuilder = new MaterialAlertDialogBuilder(dVar.d);
                    materialAlertDialogBuilder.setTitle(com.cxincx.jz.R.string.template_long_click_title);
                    materialAlertDialogBuilder.setMessage(com.cxincx.jz.R.string.template_long_click_msg);
                    materialAlertDialogBuilder.setNegativeButton(com.cxincx.jz.R.string.home_voice, (DialogInterface.OnClickListener) new x3.c(dVar, 0));
                    materialAlertDialogBuilder.setPositiveButton(com.cxincx.jz.R.string.template_label, (DialogInterface.OnClickListener) new x3.c(dVar, 1));
                    materialAlertDialogBuilder.setCancelable(true);
                    materialAlertDialogBuilder.show();
                } else if (i10 != 0) {
                    DetailCreateStarter.startToCreateNew((Context) dVar.d, dVar.f9426a, true);
                } else {
                    dVar.b(false);
                }
                break;
        }
        return true;
    }
}
