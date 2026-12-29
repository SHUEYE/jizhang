package i4;

import android.content.ContextWrapper;
import android.text.TextUtils;
import androidx.appcompat.app.f;
import com.hjq.toast.Toaster;
import com.thegrizzlylabs.sardineandroid.impl.SardineException;
import com.thegrizzlylabs.sardineandroid.model.Allprop;
import com.thegrizzlylabs.sardineandroid.model.Propfind;
import java.io.BufferedReader;
import java.io.Closeable;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.nio.charset.StandardCharsets;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.List;
import javax.crypto.NoSuchPaddingException;
import kotlin.collections.z;
import kotlin.reflect.w;
import com.cxincx.jz.core.state.l;

/* loaded from: classes3.dex */
public final class e {

    /* renamed from: a, reason: collision with root package name */
    public final d f6496a;

    public e(ContextWrapper contextWrapper) {
        this.f6496a = new d(contextWrapper);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r5v5, types: [java.io.Closeable, java.io.InputStream] */
    public final String a(String str, String str2, String str3) {
        com.cxincx.jz.account.vm.e.g("webdav downloadFile ", str);
        InputStream in = null;
        FileOutputStream fileOutputStream = null;
        try {
            in = c().o(this.f6496a.d() + str2 + "/" + str);
            byte[] bArr = new byte[4096];
            fileOutputStream = new FileOutputStream(str3);
            int len;
            while ((len = in.read(bArr)) != -1) {
                fileOutputStream.write(bArr, 0, len);
                fileOutputStream.flush();
            }
            return str3;
        } catch (Exception e5) {
            w.H(e5);
            l.e(str3);
            return null;
        } finally {
            com.cxincx.jz.core.db.a.b(in);
            com.cxincx.jz.core.db.a.b(fileOutputStream);
        }
    }
    public final String b(String str) {
        BufferedReader bufferedReader = null;
        InputStream inputStreamO = null;
        try {
            inputStreamO = c().o(this.f6496a.d() + "记账备份/" + str);
            bufferedReader = new BufferedReader(new InputStreamReader(inputStreamO, StandardCharsets.UTF_8));
            StringBuilder sb = new StringBuilder();
            while (true) {
                String line = bufferedReader.readLine();
                if (line == null) {
                    return sb.toString();
                }
                sb.append(line);
            }
        } catch (Exception e2) {
            w.H(e2);
            return null;
        } finally {
            com.cxincx.jz.core.db.a.b(bufferedReader);
            com.cxincx.jz.core.db.a.b(inputStreamO);
        }
    }

    public final o0.a c() throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
        o0.a aVar;
        String strG = this.f6496a.g();
        d dVar = this.f6496a;
        String string = dVar.f6494a.getString("password", "");
        dVar.f6495b.getClass();
        String strE = c0.b.e(string, l.m());
        synchronized (z.class) {
            try {
                if (z.f7231a == null || !TextUtils.equals(strG, z.f7232b) || !TextUtils.equals(strE, z.c)) {
                    okhttp3.OkHttpClient rVar = new okhttp3.OkHttpClient();
                    o0.a aVar2 = new o0.a(17, false);
                    aVar2.f7869b = rVar;
                    z.f7231a = aVar2;
                    aVar2.D(strG, strE);
                    z.f7232b = strG;
                    z.c = strE;
                    j7.c.a("create webdav client, account:" + strG);
                }
                aVar = z.f7231a;
            } catch (Throwable th) {
                throw th;
            }
        }
        return aVar;
    }

    public final ArrayList d(String str) {
        List listX;
        d dVar = this.f6496a;
        if (!dVar.a()) {
            return null;
        }
        try {
            o0.a aVarC = c();
            String str2 = dVar.d() + str + "/";
            if (dVar.h()) {
                Propfind propfind = new Propfind();
                propfind.setAllprop(new Allprop());
                listX = aVarC.x(str2, propfind);
            } else {
                aVarC.getClass();
                Propfind propfind = new Propfind();
                propfind.setAllprop(new Allprop());
                listX = aVarC.x(str2, propfind);
            }
            if (!k0.a.C(listX)) {
                return null;
            }
            ArrayList arrayList = new ArrayList();
            for (int size = listX.size() - 1; size >= 0; size--) {
                Object item = listX.get(size);
                if (item instanceof com.thegrizzlylabs.sardineandroid.DavResource) {
                    com.thegrizzlylabs.sardineandroid.DavResource res = (com.thegrizzlylabs.sardineandroid.DavResource) item;
                    if (!res.isDirectory() && !"config".equals(res.getName())) {
                        arrayList.add(new a(res));
                    }
                } else if (item instanceof f8.a) {
                    f8.a aVar = (f8.a) item;
                    if (!"httpd/unix-directory".equals((String) aVar.f6281b.c) && !"config".equals(aVar.a())) {
                        arrayList.add(new a(aVar));
                    }
                }
            }
            j7.c.a("listAllFile url:" + str2 + " size:" + arrayList.size());
            return arrayList;
        } catch (Exception e2) {
            w.H(e2);
            return null;
        }
    }

    public final boolean e(String str, String str2, File file, boolean z4, boolean z7, boolean z10) throws UnsupportedEncodingException {
        com.cxincx.jz.account.vm.e.g("webdav uploadFile ", str);
        try {
            o0.a aVarC = c();
            String str3 = this.f6496a.d() + str2 + "/";
            if (!z7 && !aVarC.n(str3)) {
                aVarC.g(str3);
            }
            aVarC.putFile(str3 + str, file);
            if (!z4) {
                return true;
            }
            l.f(file);
            return true;
        } catch (Exception e2) {
            w.H(e2);
            if (!z10) {
                return false;
            }
            String message = e2.getMessage();
            if (message == null) {
                message = "Unknow Error";
            } else {
                try {
                    message = URLDecoder.decode(message, StandardCharsets.UTF_8.name());
                } catch (Exception unused) {
                }
            }
            if (e2 instanceof SardineException) {
                SardineException sardineException = (SardineException) e2;
                if (sardineException.getStatusCode() == 404 || sardineException.getStatusCode() == 409) {
                    message = f.m(message, "\nURL路径不存在！请检查服务器地址配置");
                }
            }
            Toaster.showLong((CharSequence) ("WebDAV请求异常：" + message));
            return false;
        }
    }

    public final void f(String str, String str2) {
        d dVar = this.f6496a;
        j7.c.a("webdav uploadString ".concat(str));
        try {
            o0.a aVarC = c();
            if (!aVarC.n(dVar.d() + "记账备份/")) {
                aVarC.g(dVar.d() + "记账备份/");
            }
            aVarC.putBytes(dVar.d() + "记账备份/" + str, str2.getBytes());
        } catch (Exception e2) {
            w.H(e2);
        }
    }
}
