package com.cxincx.jz.entity;

import android.content.Context;
import android.content.Intent;
import android.database.Cursor;
import android.graphics.RectF;
import android.net.Uri;
import com.cxincx.jz.setting.auto.parser.AutoParserConfig;
import com.cxincx.jz.widget.appwidget.AppWidget;
import com.google.gson.internal.LinkedTreeMap;
import com.thegrizzlylabs.sardineandroid.impl.SardineException;
import com.thegrizzlylabs.sardineandroid.model.Multistatus;
import com.thegrizzlylabs.sardineandroid.model.Response;
import com.umeng.cconfig.UMRemoteConfig;
import com.umeng.cconfig.listener.OnConfigStatusChangedListener;
import io.objectbox.BoxStore;
import io.objectbox.Transaction;
import java.io.IOException;
import java.lang.reflect.Method;
import java.net.URISyntaxException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.TreeMap;
import java.util.TreeSet;
import java.util.concurrent.ConcurrentSkipListMap;
import java.util.logging.Level;
import org.xml.sax.SAXException;

/* JADX INFO: loaded from: classes3.dex */
public final class h0 implements l8.a, v2.a, OnConfigStatusChangedListener, da.h, h8.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1958a;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [c0.b.a():c0.a, com.bumptech.glide.manager.t.e(a7.a):com.google.gson.internal.l, com.cxincx.jz.chart.g.run():void, com.cxincx.jz.entity.ImportTypeMapEntity_.<clinit>():void, com.cxincx.jz.entity.ItemTypeEntity_.<clinit>():void, com.cxincx.jz.entity.ItemTypeShopMapEntity_.<clinit>():void, com.cxincx.jz.entity.MemberEntity_.<clinit>():void, com.cxincx.jz.entity.SearchHistoryEntity_.<clinit>():void, com.cxincx.jz.entity.ShopGroupEntity_.<clinit>():void, com.cxincx.jz.entity.TagEntity_.<clinit>():void, com.cxincx.jz.entity.TemplateEntity_.<clinit>():void, d3.b.d(android.app.Application):void, da.e.<init>(da.f):void, i4.d.<init>(android.content.ContextWrapper):void, j.d.<init>(java.util.List):void, j7.d.onGranted(java.util.List, boolean):void, o0.a.x(java.lang.String, com.thegrizzlylabs.sardineandroid.model.Propfind):java.util.List, org.greenrobot.eventbus.android.AndroidComponentsImpl.<init>():void] */
    public /* synthetic */ h0(int i10) {
        this.f1958a = i10;
    }

    public static ArrayList p(okhttp3.Response wVar) throws IOException {
        okhttp3.ResponseBody yVar = wVar.body();
        if (yVar == null) {
            throw new SardineException("No entity found in response", wVar.code(), wVar.message());
        }
        return new ArrayList();
    }

    public String a(Context context) {
        return null;
    }
    public void b(Level level, String str) {
        System.out.println("[" + level + "] " + str);
    }
    public float c() {
        return 1.0f;
    }
    public boolean e(float f3) {
        throw new IllegalStateException("not implemented");
    }
    public float f() {
        return 0.0f;
    }
    public io.objectbox.Cursor i(Transaction transaction, long j3, BoxStore boxStore) {
        switch (this.f1958a) {
            case 0:
                return new ImportTypeMapEntityCursor(transaction, j3, boxStore);
            case 1:
                return new ItemTypeEntityCursor(transaction, j3, boxStore);
            case 2:
                return new ItemTypeShopMapEntityCursor(transaction, j3, boxStore);
            case 3:
                return new MemberEntityCursor(transaction, j3, boxStore);
            case 4:
                return new SearchHistoryEntityCursor(transaction, j3, boxStore);
            case 5:
                return new ShopGroupEntityCursor(transaction, j3, boxStore);
            case 6:
                return new TagEntityCursor(transaction, j3, boxStore);
            default:
                return new TemplateEntityCursor(transaction, j3, boxStore);
        }
    }
    public boolean isEmpty() {
        return true;
    }
    public /* bridge */ /* synthetic */ Object j(okhttp3.Response wVar) {
        try { return p(wVar); } catch (IOException e) { throw new RuntimeException(e); }
    }
    public boolean k(float f3) {
        return false;
    }
    public void l(int i10, Object obj) {
        ConfigEntity configEntityS = com.cxincx.jz.core.state.d.s();
        int iIntValue = ((Integer) obj).intValue();
        if (configEntityS.monthStart != iIntValue) {
            configEntityS.monthStart = iIntValue;
            com.cxincx.jz.core.db.h.n(ConfigEntity.class).j(configEntityS);
            da.e.b().e(new com.cxincx.jz.core.event.u());
            AppWidget.c(false, true);
            com.cxincx.jz.core.util.g.a(new com.cxincx.jz.core.db.e(18));
        }
    }
    public Object m() {
        switch (this.f1958a) {
            case 12:
                return new TreeSet();
            case 13:
                return new ArrayDeque();
            case 14:
                return new ConcurrentSkipListMap();
            case 15:
                return new TreeMap();
            default:
                return new LinkedTreeMap();
        }
    }
    public void o(Level level, String str, Throwable th) {
        System.out.println("[" + level + "] " + str);
        th.printStackTrace(System.out);
    }
    public void onActiveComplete() {
        AutoParserConfig autoParserConfig;
        j7.c.a("UMRemoteConfig onActiveComplete");
        da.e.b().e(new d3.a());
        com.cxincx.jz.core.util.g.a(new com.cxincx.jz.core.db.e(12));
        if (com.cxincx.jz.setting.auto.billparser.e.f37b == null || (autoParserConfig = (AutoParserConfig) com.cxincx.jz.utils.a.b(AutoParserConfig.class, d3.b.c("auto_parser"))) == null) {
            return;
        }
        com.cxincx.jz.setting.auto.billparser.e.f37b = autoParserConfig;
    }
    public void onFetchComplete() {
        j7.c.a("UMRemoteConfig onFetchComplete");
    }
}
