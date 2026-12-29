package com.cxincx.jz.base;

import android.content.Context;
import android.content.IntentFilter;
import android.content.res.Configuration;
import android.text.TextUtils;
import androidx.appcompat.app.AppCompatDelegate;
import androidx.localbroadcastmanager.content.LocalBroadcastManager;
import com.cxincx.jz.core.db.h;

import com.cxincx.base.activity.BaseApplication;
import com.cxincx.jz.entity.HookEntity;
import com.cxincx.jz.widget.AmountTextView;
import com.hjq.toast.Toaster;
import da.e;
import da.f;
import io.objectbox.Cursor;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.k;
import kotlin.reflect.w;
import org.greenrobot.eventbus.EventBusException;
import com.cxincx.jz.core.state.l;

/* JADX INFO: loaded from: classes3.dex */
public class XxApplication extends BaseApplication {
    public final void a() {
        CrashLogHelper.install(this);
        float f3;
        l.u(66);
        boolean zB = com.cxincx.jz.core.state.d.b("write_log", false);
        w.F(zB, zB);
        j7.c.a("application init, version: " + com.bumptech.glide.c.c(this));
        e eVar = e.f6164r;
        f fVar = new f();
        y2.a aVar = new y2.a();
        if (fVar.f6182b == null) {
            fVar.f6182b = new ArrayList();
        }
        fVar.f6182b.add(aVar);
        synchronized (e.class) {
            if (e.f6164r != null) {
                throw new EventBusException("Default instance already exists. It may be only set once before it's used the first time to ensure consistent behavior.");
            }
            e.f6164r = new e(fVar);
        }
        AmountTextView.initFont(this);
        Toaster.init(this, new com.cxincx.jz.widget.f());
        h.x(this);
        com.cxincx.jz.core.state.d.t();
        int iL = com.cxincx.jz.core.state.d.l("dark_mode", 0);
        com.cxincx.jz.core.state.d.f9457m = iL;
        if (iL == 0) {
            AppCompatDelegate.setDefaultNightMode(-1);
        } else if (iL == 1) {
            AppCompatDelegate.setDefaultNightMode(1);
        } else {
            AppCompatDelegate.setDefaultNightMode(2);
        }
        try {
            d3.b.d(this);
        } catch (Throwable t) {
            t.printStackTrace();
        }
        o1.a.g = false;
        o1.a.f7873f = 0L;
        String strQ = com.cxincx.jz.core.state.d.q("secret", "");
        if (TextUtils.isEmpty(strQ)) {
            w.E("verify secret: none");
            o1.a.forceVip();
        } else {
            int iN = 0;
            try {
                iN = o1.a.n(strQ, false, false);
            } catch (Throwable t) {
                t.printStackTrace();
            }
            w.E("verify secret:" + iN);
            o1.a.forceVip();
            if (!o1.a.f7875i && iN != 12) {
                o1.a.q(iN);
            }
        }
        if (o1.a.f7875i && com.cxincx.jz.main.blacklist.a.a()) {
            HookEntity hookEntity = new HookEntity();
            j8.a aVarN = h.n(HookEntity.class);
            long j3 = hookEntity.id;
            if (aVarN.d(j3) == null) {
                h.n(HookEntity.class).j(hookEntity);
            }
        }
        if (o1.a.f7875i) {
            com.cxincx.jz.core.state.d.f9456l = com.cxincx.jz.core.state.d.b("dynamic_theme", false);
        } else {
            com.cxincx.jz.core.state.d.f9456l = false;
            if (com.cxincx.jz.core.state.d.b("dynamic_theme", false)) {
                com.cxincx.jz.core.state.d.A(Boolean.FALSE, "dynamic_theme");
            }
        }
        if (!BaseApplication.f1092a.getSharedPreferences("jz_config", 0).contains("font_scale") && !BaseApplication.f1092a.getSharedPreferences("jz_config", 0).contains("font_scale_need_tip")) {
            try {
                f3 = BaseApplication.f1092a.getResources().getConfiguration().fontScale;
            } catch (Exception unused2) {
                f3 = 1.0f;
            }
            j7.c.a("getSystemFontScale " + f3);
            if (Math.abs(f3 - 1.0f) > 0.01f) {
                com.cxincx.jz.core.state.d.A(Boolean.TRUE, "font_scale_need_tip");
            }
        }
        float fFloatValue = ((Float) h1.a.q(BaseApplication.f1092a, "jz_config", "font_scale", Float.valueOf(1.0f))).floatValue();
        com.cxincx.jz.core.state.d.f9458n = fFloatValue;
        if (fFloatValue < 0.9f) {
            com.cxincx.jz.core.state.d.f9458n = 0.9f;
            if (o1.a.f7875i && com.cxincx.jz.utils.b.u()) {
                com.cxincx.jz.utils.a.f2408b = true;
            }
        } else if (fFloatValue > 1.3f) {
            com.cxincx.jz.core.state.d.f9458n = 1.3f;
            if (o1.a.f7875i && com.cxincx.jz.utils.b.u()) {
                com.cxincx.jz.utils.a.f2408b = true;
            }
        } else if (o1.a.f7875i && com.cxincx.jz.utils.b.u()) {
            com.cxincx.jz.utils.a.f2408b = true;
        }
        u2.b.e(this, com.cxincx.jz.core.state.d.f9458n);
    }
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        j7.c.a("setFontScale onConfigurationChanged application");
        u2.b.e(this, com.cxincx.jz.core.state.d.f9458n);
    }
    public final void onTerminate(){super.onTerminate();}
}
