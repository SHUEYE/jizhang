package i1;

import a2.c;
import android.content.Context;
import android.graphics.Bitmap;
import android.media.MediaExtractor;
import android.media.MediaMetadataRetriever;
import android.os.Bundle;
import android.os.HandlerThread;
import android.os.Message;
import android.os.ParcelFileDescriptor;
import android.os.SystemClock;
import android.view.View;
import androidx.core.os.EnvironmentCompat;
import androidx.core.view.WindowInsetsCompat;
import com.cxincx.jz.entity.AccountBalanceNotifyEntityCursor;
import com.cxincx.jz.entity.AccountEntityCursor;
import com.cxincx.jz.entity.AppConfigEntityCursor;
import com.cxincx.jz.entity.AutoBookMapEntityCursor;
import com.cxincx.jz.entity.AutoMemberMapEntityCursor;
import com.cxincx.jz.entity.AutoShopMapEntityCursor;
import com.cxincx.jz.entity.AutoTypeMapEntityCursor;
import com.cxincx.jz.entity.BudgetGroupEntityCursor;
import com.cxincx.jz.entity.ChartSummaryEntityCursor;
import com.cxincx.jz.entity.CommonRemarkEntityCursor;
import com.cxincx.jz.entity.CreditManageFeeEntityCursor;
import com.cxincx.jz.entity.CycleEntityCursor;
import com.cxincx.jz.entity.DetailEntity;
import com.cxincx.jz.entity.DetailEntityCursor;
import com.cxincx.jz.entity.DetailRestartConfigCursor;
import com.cxincx.jz.entity.ImportBillEntityCursor;
import com.umeng.commonsdk.statistics.SdkVersion;
import io.objectbox.BoxStore;
import io.objectbox.Cursor;
import io.objectbox.Transaction;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import kotlin.jvm.internal.k;
import okhttp3.internal.publicsuffix.PublicSuffixDatabase;

/* JADX INFO: loaded from: classes3.dex */
public class a implements io.objectbox.query.QueryFilter, l8.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static Context f6460b;
    public static boolean c;
    public static b d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Object f6461e = new Object();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static HandlerThread f6462f;
    public static a8.b g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static String f6463h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static String f6464i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static volatile a f6465j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static volatile c f6466k;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6467a;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [com.cxincx.jz.core.db.h.m():void, com.bumptech.glide.b.c(android.content.Context, com.bumptech.glide.GeneratedAppGlideModule):void, com.bumptech.glide.load.engine.s.<init>(x1.c, l5.a, y1.d, y1.d, y1.d, y1.d):void, com.bumptech.glide.load.resource.bitmap.c.<init>():void, com.bumptech.glide.load.resource.bitmap.o.<clinit>():void, com.bumptech.glide.util.pool.f.<clinit>():void, com.cxincx.jz.entity.AccountEntity_.<clinit>():void, com.cxincx.jz.entity.AppConfigEntity_.<clinit>():void, com.cxincx.jz.entity.AutoBookMapEntity_.<clinit>():void, com.cxincx.jz.entity.AutoMemberMapEntity_.<clinit>():void, com.cxincx.jz.entity.AutoShopMapEntity_.<clinit>():void, com.cxincx.jz.entity.AutoTypeMapEntity_.<clinit>():void, com.cxincx.jz.entity.CreditManageFeeEntity_.<clinit>():void, com.cxincx.jz.entity.CycleEntity_.<clinit>():void, com.cxincx.jz.entity.DetailEntity_.<clinit>():void, i1.a.n(android.content.Context):i1.a, s5.a.f(com.bumptech.glide.b, java.util.List, t0.a):com.bumptech.glide.h] */
    public /* synthetic */ a(int i10) {
        this.f6467a = i10;
    }

    public static a n(Context context) {
        if (f6465j == null) {
            synchronized (a.class) {
                f6460b = context.getApplicationContext();
                f6465j = new a(0);
            }
        }
        if (f6466k == null) {
            synchronized (a.class) {
                f6460b = context.getApplicationContext();
                HandlerThread handlerThread = new HandlerThread("SqlWorkThread");
                f6462f = handlerThread;
                handlerThread.start();
                g = new a8.b(f6462f.getLooper(), 1);
                Context context2 = f6460b;
                c cVar = new c(3);
                cVar.f13b = context2;
                f6466k = cVar;
                r();
            }
        }
        return f6465j;
    }

    public static void o(int i10) {
        Object obj = f6461e;
        synchronized (obj) {
            Message messageObtainMessage = g.obtainMessage();
            messageObtainMessage.what = 11;
            Bundle bundle = new Bundle();
            bundle.putInt("type", i10);
            if (i10 == 1 || i10 == 2) {
                bundle.putString("appid", null);
            }
            messageObtainMessage.setData(bundle);
            g.sendMessage(messageObtainMessage);
            long jUptimeMillis = SystemClock.uptimeMillis();
            try {
                obj.wait(2000L);
            } catch (InterruptedException e2) {
                e2.printStackTrace();
            }
            if (SystemClock.uptimeMillis() - jUptimeMillis < 2000) {
                if (i10 == 0) {
                    f6464i = f6463h;
                    f6463h = null;
                } else if (i10 != 1) {
                    if (i10 != 2) {
                        if (i10 != 4) {
                        }
                    } else if (f6463h != null) {
                        f6463h = null;
                    }
                    f6463h = null;
                } else if (f6463h != null) {
                    f6463h = null;
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:29:0x005c  */

    public static void r() {
        String str;
        try {
            try {
                Class<?> cls = Class.forName("android.os.SystemProperties");
                str = (String) cls.getMethod("get", String.class, String.class).invoke(cls, "persist.sys.identifierid.supported", EnvironmentCompat.MEDIA_UNKNOWN);
            } catch (Exception e2) {
                e2.printStackTrace();
                str = "0";
                c = SdkVersion.MINI_VERSION.equals(str);
            }
        } catch (Throwable unused) {
            str = "0";
        }
        c = SdkVersion.MINI_VERSION.equals(str);
    }
    public void a(Object obj) {
    }
    @Override
    public boolean keep(Object obj) {
        return b(obj);
    }
    public boolean b(Object obj) {
        DetailEntity detailEntity = (DetailEntity) obj;
        return detailEntity.itemType.getTarget().bookId > 0 && detailEntity.itemType.getTarget().bookId != detailEntity.f().id;
    }
    public Bitmap e(int i10, int i11, Bitmap.Config config) {
        return Bitmap.createBitmap(i10, i11, config);
    }
    public Bitmap f(int i10, int i11, Bitmap.Config config) {
        return Bitmap.createBitmap(i10, i11, config);
    }

    public void g(Bitmap bitmap) {
        bitmap.recycle();
    }
    public void h(int i10) {
    }
    public Cursor i(Transaction transaction, long j3, BoxStore boxStore) {
        switch (this.f6467a) {
            case 15:
                return new AccountBalanceNotifyEntityCursor(transaction, j3, boxStore);
            case 16:
                return new AccountEntityCursor(transaction, j3, boxStore);
            case 17:
                return new AppConfigEntityCursor(transaction, j3, boxStore);
            case 18:
                return new AutoBookMapEntityCursor(transaction, j3, boxStore);
            case 19:
                return new AutoMemberMapEntityCursor(transaction, j3, boxStore);
            case 20:
                return new AutoShopMapEntityCursor(transaction, j3, boxStore);
            case 21:
                return new AutoTypeMapEntityCursor(transaction, j3, boxStore);
            case 22:
                return new BudgetGroupEntityCursor(transaction, j3, boxStore);
            case 23:
                return new ChartSummaryEntityCursor(transaction, j3, boxStore);
            case 24:
                return new CommonRemarkEntityCursor(transaction, j3, boxStore);
            case 25:
                return new CreditManageFeeEntityCursor(transaction, j3, boxStore);
            case 26:
                return new CycleEntityCursor(transaction, j3, boxStore);
            case 27:
                return new DetailEntityCursor(transaction, j3, boxStore);
            case 28:
                return new DetailRestartConfigCursor(transaction, j3, boxStore);
            default:
                return new ImportBillEntityCursor(transaction, j3, boxStore);
        }
    }
    public void j(MediaMetadataRetriever mediaMetadataRetriever, Object obj) {
        if (obj instanceof ParcelFileDescriptor) {
            mediaMetadataRetriever.setDataSource(((ParcelFileDescriptor) obj).getFileDescriptor());
        }
    }
    public void k() {
    }
    public void l(MediaExtractor mediaExtractor, Object obj) throws IOException {
        if (obj instanceof ParcelFileDescriptor) {
            mediaExtractor.setDataSource(((ParcelFileDescriptor) obj).getFileDescriptor());
        }
    }
    public void m() {
    }
}
