package a8;

import android.database.Cursor;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;

/* JADX INFO: loaded from: classes4.dex */
public final class b extends Handler {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static volatile b f46b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f47a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ b(Looper looper, int i10) {
        super(looper);
        this.f47a = i10;
    }

    public static b a() {
        if (f46b == null) {
            synchronized (b.class) {
                try {
                    if (f46b == null) {
                        f46b = new b(Looper.getMainLooper(), 0);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f46b;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x007b  */
    /* JADX WARN: Code duplicated, block: B:26:0x0081  */
    /* JADX WARN: Code duplicated, block: B:37:0x0093 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public void handleMessage(Message message) {
        Uri uri;
        Uri uri2;
        Cursor cursorQuery;
        Object obj;
        switch (this.f47a) {
            case 1:
                if (message.what == 11) {
                    int i10 = message.getData().getInt("type");
                    String string = message.getData().getString("appid");
                    a2.c cVar = i1.a.f6466k;
                    cVar.getClass();
                    String string2 = null;
                    if (i10 == 0) {
                        uri = Uri.parse("content://com.vivo.vms.IdProvider/IdentifierId/OAID");
                    } else if (i10 == 1) {
                        uri = Uri.parse("content://com.vivo.vms.IdProvider/IdentifierId/VAID_" + string);
                    } else {
                        if (i10 != 2) {
                            if (i10 != 4) {
                                uri2 = null;
                            } else {
                                uri2 = Uri.parse("content://com.vivo.vms.IdProvider/IdentifierId/OAIDSTATUS");
                            }
                            cursorQuery = cVar.f13b.getContentResolver().query(uri2, null, null, null, null);
                            if (cursorQuery != null) {
                                string2 = cursorQuery.moveToNext() ? cursorQuery.getString(cursorQuery.getColumnIndex("value")) : null;
                                cursorQuery.close();
                            }
                            i1.a.f6463h = string2;
                            obj = i1.a.f6461e;
                            synchronized (obj) {
                                obj.notify();
                            }
                            return;
                        }
                        uri = Uri.parse("content://com.vivo.vms.IdProvider/IdentifierId/AAID_" + string);
                    }
                    uri2 = uri;
                    cursorQuery = cVar.f13b.getContentResolver().query(uri2, null, null, null, null);
                    if (cursorQuery != null) {
                        if (cursorQuery.moveToNext()) {
                        }
                        cursorQuery.close();
                    }
                    i1.a.f6463h = string2;
                    obj = i1.a.f6461e;
                    synchronized (obj) {
                        obj.notify();
                        return;
                    }
                }
                return;
            default:
                super.handleMessage(message);
                return;
        }
    }
}
