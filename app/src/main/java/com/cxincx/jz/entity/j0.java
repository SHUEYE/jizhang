package com.cxincx.jz.entity;

import android.content.Context;
import android.content.Intent;
import android.database.Cursor;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.IBinder;
import android.os.Parcel;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import com.bumptech.glide.load.EncodeStrategy;
import com.bumptech.glide.load.resource.gif.GifDrawable;
import com.google.android.material.tabs.TabLayout;
import com.tencent.cloud.qcloudasrsdk.onesentence.common.QCloudSourceType;
import io.objectbox.BoxStore;
import io.objectbox.Transaction;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.concurrent.ConcurrentHashMap;
import java.util.logging.Level;

/* JADX INFO: loaded from: classes3.dex */
public class j0 implements l8.a, com.yanzhenjie.recyclerview.g, da.h {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static j0 f1959b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1960a;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [c0.b.a():c0.a, com.bumptech.glide.b.<init>(android.content.Context, com.bumptech.glide.load.engine.s, x1.c, com.bumptech.glide.load.engine.bitmap_recycle.b, com.bumptech.glide.load.engine.bitmap_recycle.g, com.bumptech.glide.manager.k, i1.a, int, c8.d, androidx.collection.ArrayMap, java.util.List, java.util.List, t0.a, a2.a):void, com.cxincx.jz.entity.ItemTypeAccountMapEntity_.<clinit>():void, com.cxincx.jz.entity.ItemTypeMemberMapEntity_.<clinit>():void, com.cxincx.jz.entity.ShopEntity_.<clinit>():void, com.cxincx.jz.entity.TagGroupEntity_.<clinit>():void, com.cxincx.jz.entity.TypeEntity_.<clinit>():void, com.google.android.material.tabs.TabLayout.setTabIndicatorAnimationMode(int):void, com.yanzhenjie.recyclerview.SwipeRecyclerView.setOnItemMenuClickListener(com.yanzhenjie.recyclerview.g):void, f1.c.<init>(android.content.Context):void, io.objectbox.flatbuffers.b.<init>():void, kotlin.reflect.w.F(boolean, boolean):void, org.greenrobot.eventbus.android.AndroidComponentsImpl.<init>():void, s5.a.f(com.bumptech.glide.b, java.util.List, t0.a):com.bumptech.glide.h] */
    public /* synthetic */ j0(int i10) {
        this.f1960a = i10;
    }

    public static RectF e(TabLayout tabLayout, View view) {
        if (view == null) {
            return new RectF();
        }
        return new RectF(view.getLeft(), view.getTop(), view.getRight(), view.getBottom());
    }

    public static boolean f(String str) {
        return str == null || str.length() <= 0;
    }

    public static int k(Level level) {
        int iIntValue = level.intValue();
        if (iIntValue < 800) {
            return iIntValue < 500 ? 2 : 3;
        }
        if (iIntValue < 900) {
            return 4;
        }
        return iIntValue < 1000 ? 5 : 6;
    }

    public static void p(c8.a aVar) {
        byte[] bArr;
        QCloudSourceType qCloudSourceType;
        if (aVar == null) {
            throw new RuntimeException("InvalidParams:params is null");
        }
        if (f(aVar.f340a)) {
            throw new RuntimeException("InvalidParams:action paramter is not set");
        }
        if (f(aVar.g)) {
            throw new RuntimeException("InvalidParams:version paramter is not set");
        }
        if (f(aVar.f341b)) {
            throw new RuntimeException("InvalidParams:region paramter is not set");
        }
        if (aVar.c <= 0) {
            throw new RuntimeException("InvalidParams:timestamp paramter is not set");
        }
        if (aVar.d <= 0) {
            throw new RuntimeException("InvalidParams:nonce paramter is not set");
        }
        if (aVar.f347k.intValue() != 2) {
            throw new RuntimeException("InvalidParams:subServiceType paramter is not set");
        }
        if (TextUtils.isEmpty(aVar.f348l)) {
            throw new RuntimeException("InvalidParams:EngSerViceType paramter is null!!");
        }
        QCloudSourceType qCloudSourceType2 = aVar.f349m;
        QCloudSourceType qCloudSourceType3 = QCloudSourceType.QCloudSourceTypeData;
        if (qCloudSourceType2 != qCloudSourceType3 && qCloudSourceType2 != (qCloudSourceType = QCloudSourceType.QCloudSourceTypeUrl)) {
            throw new RuntimeException("InvalidParams:sourceType paramter is not in [" + qCloudSourceType3.getSource() + "," + qCloudSourceType.getSource() + "]");
        }
        if (qCloudSourceType2 == QCloudSourceType.QCloudSourceTypeUrl) {
            throw new RuntimeException("InvalidParams:url paramter is not set");
        }
        if (qCloudSourceType2 == qCloudSourceType3 && ((bArr = aVar.f354r) == null || bArr.length <= 0)) {
            throw new RuntimeException("InvalidParams:data paramter is not set");
        }
        if (f(aVar.f351o)) {
            throw new RuntimeException("InvalidParams:usrAudioKey paramter is not set");
        }
    }
    public String a(Context context) {
        return null;
    }
    public void b(Level level, String str) {
        if (level != Level.OFF) {
            Log.println(k(level), "EventBus", str);
        }
    }
    public io.objectbox.Cursor i(Transaction transaction, long j3, BoxStore boxStore) {
        switch (this.f1960a) {
            case 0:
                return new ItemTypeAccountMapEntityCursor(transaction, j3, boxStore);
            case 1:
                return new ItemTypeMemberMapEntityCursor(transaction, j3, boxStore);
            case 2:
                return new LocationEntityCursor(transaction, j3, boxStore);
            case 3:
                return new PraiseEntityCursor(transaction, j3, boxStore);
            case 4:
                return new ShopEntityCursor(transaction, j3, boxStore);
            case 5:
                return new SmsEntityCursor(transaction, j3, boxStore);
            case 6:
                return new TagGroupEntityCursor(transaction, j3, boxStore);
            default:
                return new TypeEntityCursor(transaction, j3, boxStore);
        }
    }

    public void j(int i10, String str, String str2) {
        str2.getClass();
        if (str == null) {
            str = "NO_TAG";
        }
        Log.println(i10, str, str2);
    }

    public void l(TabLayout tabLayout, View view, View view2, float f3, Drawable drawable) {
        RectF rectFE = e(tabLayout, view);
        RectF rectFE2 = e(tabLayout, view2);
        drawable.setBounds(b6.a.c(f3, (int) rectFE.left, (int) rectFE2.left), drawable.getBounds().top, b6.a.c(f3, (int) rectFE.right, (int) rectFE2.right), drawable.getBounds().bottom);
    }
    public Object m() {
        switch (this.f1960a) {
            case 12:
                return new LinkedHashSet();
            case 13:
                return new ArrayList();
            case 14:
                return new ConcurrentHashMap();
            default:
                return new LinkedHashMap();
        }
    }
    public void o(Level level, String str, Throwable th) {
        if (level != Level.OFF) {
            int iK = k(level);
            StringBuilder sbW = androidx.appcompat.app.f.w(str, "\n");
            sbW.append(Log.getStackTraceString(th));
            Log.println(iK, "EventBus", sbW.toString());
        }
    }
}
