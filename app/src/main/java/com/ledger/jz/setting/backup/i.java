package com.ledger.jz.setting.backup;

import android.R;
import android.content.Intent;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.ledger.base.activity.BaseApplication;
import com.ledger.jz.base.XXBaseActivity;
import com.ledger.jz.main.MainActivity;
import com.ledger.jz.setting.h0;
import com.ledger.jz.startup.StartupActivity;
import com.hjq.toast.Toaster;
import com.thegrizzlylabs.sardineandroid.impl.SardineException;
import kotlin.reflect.w;

/* JADX INFO: loaded from: classes3.dex */
public final class i extends com.ledger.jz.core.util.f {
    public final /* synthetic */ int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f2116e;

    public /* synthetic */ i(int i10, Object obj) {
        this.d = i10;
        this.f2116e = obj;
    }

    /* JADX DEBUG: Class process forced to load method for inline: com.ledger.jz.startup.StartupActivity.h(com.ledger.jz.startup.StartupActivity):void */
    public final Object d(Object[] objArr) {
        try {
        boolean z4 = false;
        switch (this.d) {
            case 0:
                i4.e eVar = ((WebDavSettingActivity) this.f2116e).mSyncManager;
                eVar.getClass();
                try {
                    eVar.c().n(eVar.f6496a.d() + "wd_verify/");
                    i4.e eVar2 = new i4.e(BaseApplication.f1092a);
                    if (!o1.a.o() && t0.c.o()) {
                        w.t("BackupManager", "loadSecretAndActive");
                        String strB = eVar2.b("我的密钥");
                        if (!TextUtils.isEmpty(strB)) {
                            w.t("BackupManager", "loadSecretAndActive start");
                            int iN = o1.a.n(strB, true, true);
                            if (iN == 0) {
                                o1.a.s(strB);
                            } else if (iN == 7) {
                                d3.b.a("secret_time_out");
                                com.ledger.jz.core.util.i.t(new h0(5, z4));
                            }
                        }
                    }
                    return Boolean.TRUE;
                } catch (Exception e2) {
                    if ((e2 instanceof SardineException) && ((SardineException) e2).getStatusCode() == 401) {
                        Toaster.show(com.ledger.jz.R.string.setting_backup_web_login_failure1);
                    } else {
                        String localizedMessage = e2.getLocalizedMessage();
                        if (localizedMessage != null) {
                            Toaster.show((CharSequence) BaseApplication.f1092a.getString(com.ledger.jz.R.string.setting_backup_web_login_failure2, localizedMessage.replace("/wd_verify/", "")));
                        } else {
                            Toaster.show(com.ledger.jz.R.string.setting_backup_web_login_failure);
                        }
                    }
                    return Boolean.FALSE;
                }
            case 1:
                o1.a.t();
                ((StartupActivity) this.f2116e).initConfigAsync();
                o1.a.c = false;
                return null;
            default:
                return Integer.valueOf(o1.a.n(com.ledger.jz.core.state.d.q("secret", ""), true, true));
        }
        } catch (Throwable _t) { _t.printStackTrace(); return null; }
    }
    public final void m(Object obj) {
        int i10;
        switch (this.d) {
            case 0:
                Boolean bool = (Boolean) obj;
                WebDavSettingActivity webDavSettingActivity = (WebDavSettingActivity) this.f2116e;
                webDavSettingActivity.dismissLoadingDialog();
                d3.b.b("web_login", "value", bool.toString());
                if (!bool.booleanValue()) {
                    i4.d dVar = webDavSettingActivity.mSyncManager.f6496a;
                    String str = webDavSettingActivity.mInitUrl;
                    SharedPreferences.Editor editorEdit = dVar.f6494a.edit();
                    editorEdit.putString("url", str);
                    editorEdit.apply();
                    dVar.j(webDavSettingActivity.mInitAccount);
                    dVar.i(webDavSettingActivity.mInitPwd);
                } else {
                    com.ledger.jz.core.state.d.A(Boolean.TRUE, "backup_tip_need_show_web");
                    da.e.b().e(new f4.c("webdav", null, true));
                    webDavSettingActivity.setResult(-1);
                    webDavSettingActivity.finish();
                }
                break;
            case 1:
                StartupActivity startupActivity = (StartupActivity) this.f2116e;
                startupActivity.startActivity(new Intent(startupActivity.getActivity(), (Class<?>) MainActivity.class));
                startupActivity.finish();
                startupActivity.overridePendingTransition(R.anim.fade_in, R.anim.fade_out);
                break;
            default:
                Integer num = (Integer) obj;
                if (num.intValue() != 0) {
                    if (num.intValue() == 5) {
                        i10 = com.ledger.jz.R.string.vip_verify_failure_net;
                    } else if (num.intValue() == 13) {
                        i10 = com.ledger.jz.R.string.vip_active_order_query_error;
                    } else if (num.intValue() == 4) {
                        o1.a.forceVip();
                        o1.a.q(num.intValue());
                        da.e.b().e(new o5.b());
                        i10 = com.ledger.jz.R.string.vip_verify_failure_order;
                    } else if (num.intValue() == 7) {
                        o1.a.forceVip();
                        o1.a.q(num.intValue());
                        da.e.b().e(new o5.b());
                        i10 = com.ledger.jz.R.string.vip_verify_failure_time;
                    } else {
                        i10 = com.ledger.jz.R.string.vip_verify_failure;
                    }
                    c4.b bVar = (c4.b) this.f2116e;
                    ((XXBaseActivity) bVar.f333b).dismissLoadingDialog();
                    Toaster.show(i10);
                    Runnable runnable = (Runnable) bVar.d;
                    if (runnable != null) {
                        runnable.run();
                    }
                } else {
                    o1.a.g = true;
                    o1.a.f7874h = System.currentTimeMillis();
                    c4.b bVar2 = (c4.b) this.f2116e;
                    ((XXBaseActivity) bVar2.f333b).dismissLoadingDialog();
                    ((Runnable) bVar2.c).run();
                }
                break;
        }
    }
}
