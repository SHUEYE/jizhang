// Modified for the free edition: billing flows removed; bookkeeping and backup retained.
package c1;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import androidx.appcompat.app.f;
import com.ledger.jz.core.db.m;

import com.ledger.base.activity.BaseApplication;
import com.ledger.jz.base.XXBaseActivity;
import com.ledger.jz.detail.vm.DetailSplitViewModel;
import com.ledger.jz.entity.DetailEntity;
import com.ledger.jz.entity.DetailLinkEntity;
import com.ledger.jz.setting.auto.s;

import com.hjq.toast.Toaster;
import com.umeng.analytics.pro.cl;
import com.ledger.jz.setting.backup.backend.h;
import com.ledger.jz.setting.backup.backend.j;
import i4.e;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import kotlin.collections.z;
import kotlin.reflect.w;
import o1.g;
import org.json.JSONObject;
import com.ledger.jz.core.util.i;
import w0.d;

/* JADX INFO: loaded from: classes3.dex */
public final class a implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f289a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f290b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public a(Context context, String str, String str2) {
        this.f289a = 4;
        this.f290b = context;
        this.c = str;
        this.d = str2;
    }

    public /* synthetic */ a(Object obj, Object obj2, Object obj3, int i10) {
        this.f289a = i10;
        this.d = obj;
        this.f290b = obj2;
        this.c = obj3;
    }

    
    /* JADX DEBUG: Class process forced to load method for inline: com.ledger.jz.detail.vm.DetailSplitViewModel.a(com.ledger.jz.detail.vm.DetailSplitViewModel):com.ledger.jz.entity.DetailEntity */
    /* JADX WARN: Code duplicated, block: B:148:0x0407 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:177:? A[Catch: all -> 0x03d2, SYNTHETIC, TryCatch #1 {all -> 0x03d2, blocks: (B:99:0x03aa, B:101:0x03c0, B:103:0x03ce, B:106:0x03d4, B:117:0x03f5, B:131:0x040f, B:130:0x040c, B:132:0x0410, B:133:0x0425, B:107:0x03d8, B:116:0x03f2, B:125:0x0404, B:124:0x0401, B:127:0x0407), top: B:138:0x03aa, inners: #5, #8 }] */
    public final void run() {
        long jM;
        String str = null;
        int i10 = 0;
        switch (this.f289a) {
            
            case 1:
                for (Object _o : (ArrayList) this.f290b) {
                    DetailEntity detailEntity = (DetailEntity) _o;
                    detailEntity.link.setTarget((DetailLinkEntity) this.c);
                    m.j(detailEntity, 0.0d, false, 0.0d, false);
                }
                m.g(((DetailSplitViewModel) this.d).mDetailEntity, false);
                return;
            case 2:
                s sVar = new s(25, this);
                AlertDialog.Builder builder = new AlertDialog.Builder((android.app.Activity) this.f290b);
                TextUtils.isEmpty(null);
                if (!TextUtils.isEmpty("确定")) {
                    builder.setNegativeButton("确定", sVar);
                }
                builder.setTitle("安全警告");
                builder.setMessage("安全连接证书校验无效，将无法保证访问数据的安全性，请安装支付宝后重试。");
                AlertDialog alertDialogCreate = builder.create();
                alertDialogCreate.setCanceledOnTouchOutside(false);
                alertDialogCreate.setOnKeyListener(new d0.d());
                try {
                    alertDialogCreate.show();
                    return;
                } catch (Throwable th6) {
                    f1.b.c("mspl", "showDialog ");
                    StringWriter stringWriter = new StringWriter();
                    th6.printStackTrace(new PrintWriter(stringWriter));
                    stringWriter.toString();
                    return;
                }
            case 3:
                j jVar = (j) this.d;
                e eVar = jVar.f6307a;
                i4.a aVar = (i4.a) this.f290b;
                String str4 = aVar.f6492f;
                eVar.getClass();
                String strA = eVar.a(str4, "记账备份", BaseApplication.f1092a.getFilesDir().getAbsolutePath() + "/" + str4);
                Long l7 = aVar.g;
                XXBaseActivity xXBaseActivity = (XXBaseActivity) this.c;
                i.t(new h(xXBaseActivity, i10));
                new com.ledger.jz.setting.backup.backend.i(jVar, strA, xXBaseActivity, l7).f(new Void[0]);
                return;
            case 4:
                int i12 = com.ledger.jz.R.string.setting_backup_version_no_support_title;
                Context context = (Context) this.f290b;
                com.ledger.jz.widget.dialog.d.f(context, context.getString(i12), context.getString(com.ledger.jz.R.string.setting_backup_version_no_support, (String) this.c, (String) this.d), context.getString(com.ledger.jz.R.string.setting_update_btn_update), new s(26, this));
                return;
            case 5:
                try {
                    n3.a.g((n3.a) this.d, (String[]) this.f290b, (String) this.c);
                    return;
                } catch (Exception unused) {
                    Toaster.show(com.ledger.jz.R.string.scheme_error);
                    return;
                }
            case 6:
                try {
                    g gVar = (g) this.d;
                    Activity activity = gVar.f7882a;
                    if (activity != null) {
                        activity.startActivity((Intent) this.f290b);
                    } else {
                        
                        Context context2 = null;
                        if (context2 != null) {
                            context2.startActivity((Intent) this.f290b);
                        }
                    }
                    return;
                } catch (Throwable th7) {
                    
                    g gVar2 = (g) this.d;
                    
                    synchronized (this.c) {
                        try {
                            
                            this.c.notify();
                            break;
                        } catch (Throwable th8) {
                            
                        }
                        return;
                    }
                }
            
            default:
                return;
        }
    }
}
