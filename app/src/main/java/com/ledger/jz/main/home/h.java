// Modified for the free edition: billing flows removed; bookkeeping and backup retained.
package com.ledger.jz.main.home;

import android.content.pm.PackageInfo;
import android.content.pm.Signature;
import android.text.TextUtils;
import com.ledger.jz.detail.DetailListActivity;
import com.ledger.jz.detail.widget.s;
import com.ledger.jz.entity.DetailEntity;
import com.ledger.jz.setting.export.n;
import java.io.ByteArrayOutputStream;
import java.nio.file.Path;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Iterator;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import kotlin.jvm.internal.k;
import kotlin.reflect.w;
import okhttp3.Protocol;

/* JADX INFO: loaded from: classes3.dex */
public final class h implements s, v2.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2003a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f2004b;
    public int c;
    public Object d;

    public h(int i10) {
        this.f2003a = i10;
        switch (i10) {
            case 3:
                return;
            case 4:
                this.f2004b = new ArrayList();
                return;
            default:
                this.d = new ByteArrayOutputStream(4096);
                try {
                    Mac mac = Mac.getInstance("HmacSHA1");
                    this.f2004b = mac;
                    this.c = mac.getMacLength();
                    return;
                } catch (NoSuchAlgorithmException e2) {
                    throw new RuntimeException(e2);
                }
        }
    }

    public h(PackageInfo packageInfo, int i10, String str) {
        this.f2003a = 5;
        this.f2004b = packageInfo;
        this.c = i10;
        this.d = str;
    }

    public /* synthetic */ h(Object obj, DetailEntity detailEntity, int i10, int i11) {
        this.f2003a = i11;
        this.d = obj;
        this.f2004b = detailEntity;
        this.c = i10;
    }

    public h(Protocol protocol, int i10, String str) {
        this.f2003a = 6;
        k.e(protocol, "protocol");
        this.f2004b = protocol;
        this.c = i10;
        this.d = str;
    }


    

    public void b(Exception exc) {
        this.c++;
        ArrayList arrayList = (ArrayList) this.f2004b;
        if (arrayList.size() < 64) {
            if (((Path) this.d) != null) {
                Throwable thInitCause = new java.nio.file.FileSystemException(String.valueOf((Path) this.d)).initCause(exc);
                k.c(thInitCause, "null cannot be cast to non-null type java.nio.file.FileSystemException");
                exc = (java.nio.file.FileSystemException) thInitCause;
            }
            arrayList.add(exc);
        }
    }

    public void d(int i10) {
        ByteArrayOutputStream byteArrayOutputStream = (ByteArrayOutputStream) this.d;
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        int length = byteArray.length - i10;
        int i11 = 0;
        while (i11 < length) {
            int i12 = i11 + 16;
            ((Mac) this.f2004b).update(byteArray, i11, i12 <= length ? 16 : length - i11);
            i11 = i12;
        }
        byteArrayOutputStream.reset();
    }

    public void e(byte[] bArr) {
        try {
            ((Mac) this.f2004b).init(new SecretKeySpec(bArr, "HmacSHA1"));
        } catch (InvalidKeyException e2) {
            throw new RuntimeException(e2);
        }
    }

    public void f(int i10, int i11, byte[] bArr) {
        ByteArrayOutputStream byteArrayOutputStream = (ByteArrayOutputStream) this.d;
        try {
            if (byteArrayOutputStream.size() + i11 > 4096) {
                d(0);
            }
            byteArrayOutputStream.write(bArr, i10, i11);
        } catch (IllegalStateException e2) {
            throw new RuntimeException(e2);
        }
    }

    public void j() {
        DetailListActivity.startForBatch(((HomeFragment) this.d).getActivity(), ((DetailEntity) this.f2004b).id);
    }
    public void l(int i10, Object obj) {
        n nVar = (n) this.d;
        if (i10 == 1) {
            nVar.f2261b.updateType((DetailEntity) this.f2004b);
        } else {
            nVar.f2261b.mAdapter.notifyItemChanged(this.c);
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v2, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    public void onDelete() {
        ((HomeViewModel) ((HomeFragment) this.d).getViewModel()).deleteEntity(this.c);
    }

    public String toString() {
        switch (this.f2003a) {
            case 6:
                StringBuilder sb = new StringBuilder();
                if (((Protocol) this.f2004b) == Protocol.HTTP_1_0) {
                    sb.append("HTTP/1.0");
                } else {
                    sb.append("HTTP/1.1");
                }
                sb.append(' ');
                sb.append(this.c);
                sb.append(' ');
                sb.append((String) this.d);
                String string = sb.toString();
                k.d(string, "StringBuilder().apply(builderAction).toString()");
                return string;
            default:
                return super.toString();
        }
    }
}
