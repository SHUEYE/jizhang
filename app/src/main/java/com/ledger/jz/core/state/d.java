package com.ledger.jz.core.state;

import android.content.ContentUris;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.DialogInterface;
import android.content.res.Resources;
import android.database.Cursor;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Environment;
import android.provider.DocumentsContract;
import android.provider.MediaStore;
import android.text.TextUtils;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.appcompat.view.ContextThemeWrapper;
import androidx.core.content.ContextCompat;
import androidx.core.content.res.ResourcesCompat;
import androidx.core.internal.view.SupportMenu;
import androidx.core.view.MotionEventCompat;
import com.ledger.base.activity.BaseActivity;
import com.ledger.base.activity.BaseApplication;
import com.ledger.jz.entity.AppConfigEntity;
import com.ledger.jz.entity.ConfigEntity;
import com.ledger.jz.entity.DbFixEntity;
import com.ledger.jz.setting.auto.AutoWidget;
import com.ledger.jz.setting.auto.s;
import com.ledger.jz.setting.update.VersionModel;
import com.google.android.material.dialog.MaterialAlertDialogBuilder;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import kotlin.reflect.w;

/* JADX INFO: loaded from: classes4.dex */
public abstract class d {
    public static boolean A = false;
    public static boolean B = false;
    public static boolean C = false;
    public static boolean D = false;
    public static String E = null;
    public static boolean F = false;
    public static boolean G = true;
    public static boolean H = true;
    public static boolean I = false;
    public static boolean J = false;
    public static boolean K = false;
    public static boolean L = false;
    public static boolean M = false;
    public static boolean N = false;
    public static boolean O = false;
    public static boolean P = false;
    public static boolean Q = false;
    public static int R = -1;
    public static int S = 0;
    public static int T = 0;
    public static int U = 0;
    public static int V = 0;
    public static int W = 0;
    public static boolean X = true;
    public static boolean Y = false;
    public static boolean Z = false;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static int f9441a = 8;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public static boolean f9442a0 = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static int f9443b = 0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public static boolean f9444b0 = true;
    public static boolean c = false;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public static boolean f9445c0 = false;
    public static boolean d = false;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public static boolean f9446d0 = true;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static boolean f9447e = true;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public static boolean f9448e0 = true;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static boolean f9449f = true;
    public static boolean f0 = true;
    public static volatile boolean g = false;
    public static boolean g0 = true;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static long f9450h = 0;
    public static volatile boolean h0 = true;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static int f9451i = 0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public static int f9452i0 = 0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static int f9453j = -1;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public static int f9454j0 = 0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static long f9455k = -1;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static boolean f9456l = false;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static int f9457m = 0;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static float f9458n = 1.0f;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static boolean f9459o = true;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static boolean f9460p = false;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static boolean f9461q = true;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static boolean f9462r = false;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static boolean f9463s = true;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static boolean f9464t = false;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static boolean f9465u = true;
    public static boolean v = true;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static boolean f9466w = true;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static boolean f9467x = true;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static boolean f9468y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static boolean f9469z;

    public static void A(Object obj, String str) {
        h1.a.x(BaseApplication.f1092a, "jz_config", str, obj);
    }

    public static void B(i5.b bVar) {
        VersionModel versionModel;
        String strC = d3.b.c("update");
        if (TextUtils.isEmpty(strC) || (versionModel = (VersionModel) com.ledger.jz.utils.a.b(VersionModel.class, strC)) == null || versionModel.getVersionCode() <= com.bumptech.glide.c.c(BaseApplication.f1092a)) {
            bVar.e(false, null);
        } else {
            bVar.e(true, versionModel);
        }
    }

    /* JADX WARN: Code duplicated, block: B:38:0x0057 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:39:0x0059 A[Catch: IOException -> 0x0055, TRY_LEAVE, TryCatch #2 {IOException -> 0x0055, blocks: (B:35:0x0051, B:39:0x0059), top: B:43:0x0051 }] */
    /* JADX WARN: Code duplicated, block: B:43:0x0051 A[EXC_TOP_SPLITTER, SYNTHETIC] */

    /* JADX WARN: Code duplicated, block: B:4:0x0007 A[PHI: r0
  0x0007: PHI (r0v6 float) = (r0v0 float), (r0v1 float) binds: [B:3:0x0005, B:6:0x000e] A[DONT_GENERATE, DONT_INLINE]] */
    public static void D(float f3) {
        float f7 = 0.9f;
        if (f3 < 0.9f) {
            f3 = f7;
        } else {
            f7 = 1.3f;
            if (f3 > 1.3f) {
                f3 = f7;
            }
        }
        if (f9458n != f3) {
            f9458n = f3;
            A(Float.valueOf(f3), "font_scale");
            da.e.b().e(new com.ledger.jz.core.event.k());
        }
    }

    public static void E(boolean z4) {
        g = z4;
        A(Boolean.valueOf(z4), AutoWidget.INIT_AUTO);
    }

    public static void F(boolean z4) {
        Q = z4;
        com.ledger.jz.account.vm.e.b("income_type", z4).e(new com.ledger.jz.core.event.l());
        da.e.b().e(new com.ledger.jz.core.event.h(2));
    }

    public static AlertDialog G(BaseActivity baseActivity, VersionModel versionModel, boolean z4) {
        if (baseActivity != null && !baseActivity.isFinishingOrDestroyed()) {
            try {
                MaterialAlertDialogBuilder materialAlertDialogBuilder = new MaterialAlertDialogBuilder(baseActivity);
                materialAlertDialogBuilder.setTitle((CharSequence) baseActivity.getString(com.ledger.jz.R.string.setting_update_title, versionModel.getVersionName()));
                materialAlertDialogBuilder.setMessage((CharSequence) versionModel.getDetail());
                if (TextUtils.isEmpty(versionModel.getUrl())) {
                    materialAlertDialogBuilder.setPositiveButton(com.ledger.jz.R.string.setting_update_btn_update, (DialogInterface.OnClickListener) null);
                } else {
                    materialAlertDialogBuilder.setPositiveButton(com.ledger.jz.R.string.setting_update_btn_download, (DialogInterface.OnClickListener) null);
                }
                boolean zIsNeedForceUpdate = versionModel.isNeedForceUpdate();
                if (z4) {
                    if (!zIsNeedForceUpdate) {
                        materialAlertDialogBuilder.setNegativeButton(com.ledger.jz.R.string.action_cancel, (DialogInterface.OnClickListener) null);
                    }
                } else if (!zIsNeedForceUpdate) {
                    materialAlertDialogBuilder.setNegativeButton(com.ledger.jz.R.string.setting_update_btn_ignore, (DialogInterface.OnClickListener) new s(27, versionModel));
                }
                AlertDialog alertDialogCreate = materialAlertDialogBuilder.create();
                boolean z7 = true ^ zIsNeedForceUpdate;
                alertDialogCreate.setCancelable(z7);
                alertDialogCreate.setCanceledOnTouchOutside(z7);
                alertDialogCreate.show();
                alertDialogCreate.getButton(-1).setOnClickListener(new i5.a(versionModel, baseActivity, zIsNeedForceUpdate, alertDialogCreate));
                return alertDialogCreate;
            } catch (Exception e2) {
                d3.b.f(e2);
            }
        }
        return null;
    }

    public static String a() {
        String packageName;
        try {
            packageName = BaseApplication.f1092a.getPackageName();
        } catch (Throwable th) {
            f1.b.d(th);
            packageName = "";
        }
        return (packageName + "0000000000000000000000000000").substring(0, 24);
    }

    public static boolean b(String str, boolean z4) {
        return ((Boolean) h1.a.q(BaseApplication.f1092a, "jz_config", str, Boolean.valueOf(z4))).booleanValue();
    }

    public static long c() {
        return s().a().id;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0045  */
    /* JADX WARN: Code duplicated, block: B:33:? A[SYNTHETIC] */
    public static String d(ContextWrapper contextWrapper, Uri uri, String str, String[] strArr) throws Throwable {
        Throwable th;
        Exception exc;
        Cursor cursorQuery;
        Cursor cursor = null;
        try {
            cursorQuery = contextWrapper.getContentResolver().query(uri, new String[]{"_data"}, str, strArr, null);
            if (cursorQuery != null) {
                try {
                    try {
                        if (cursorQuery.moveToFirst()) {
                            String string = cursorQuery.getString(cursorQuery.getColumnIndexOrThrow("_data"));
                            cursorQuery.close();
                            return string;
                        }
                    } catch (Exception e2) {
                        exc = e2;
                        exc.printStackTrace();
                        if (cursorQuery != null) {
                            cursorQuery.close();
                        }
                    }
                } catch (Throwable th2) {
                    th = th2;
                    cursor = cursorQuery;
                    if (cursor != null) {
                        throw th;
                    }
                    cursor.close();
                    throw th;
                }
            }
            if (cursorQuery != null) {
                cursorQuery.close();
                return null;
            }
        } catch (Exception e5) {
            exc = e5;
            cursorQuery = null;
        } catch (Throwable th3) {
            th = th3;
            if (cursor != null) {
                throw th;
            }
            cursor.close();
            throw th;
        }
        return null;
    }

    public static Drawable e(Context context, Context context2, int i10, Resources.Theme theme) {
        try {
            if (h0) {
                return z(context2, i10, theme);
            }
        } catch (Resources.NotFoundException unused) {
        } catch (IllegalStateException e2) {
            if (context.getPackageName().equals(context2.getPackageName())) {
                throw e2;
            }
            return ContextCompat.getDrawable(context2, i10);
        } catch (NoClassDefFoundError unused2) {
            h0 = false;
        }
        if (theme == null) {
            theme = context2.getTheme();
        }
        return ResourcesCompat.getDrawable(context2.getResources(), i10, theme);
    }

    public static String f(ContextWrapper contextWrapper, Uri uri) throws Throwable {
        if (contextWrapper.getContentResolver().getType(uri) == null) {
            String strP = p(contextWrapper, uri);
            if (strP != null) {
                return new File(strP).getName();
            }
            String string = uri.toString();
            if (string == null) {
                return null;
            }
            return string.substring(string.lastIndexOf(47) + 1);
        }
        Cursor cursorQuery = contextWrapper.getContentResolver().query(uri, null, null, null, null);
        if (cursorQuery == null) {
            return null;
        }
        int columnIndex = cursorQuery.getColumnIndex("_display_name");
        cursorQuery.moveToFirst();
        String string2 = cursorQuery.getString(columnIndex);
        cursorQuery.close();
        return string2;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x001e  */
    public static String g(ContextWrapper contextWrapper, Uri uri) throws Throwable {
        File file;
        try {
            String strF = f(contextWrapper, uri);
            File file2 = new File(contextWrapper.getCacheDir(), "documents");
            if (!file2.exists()) {
                file2.mkdirs();
            }
            contextWrapper.getCacheDir();
            if (strF == null) {
                file = null;
            } else {
                file = new File(file2, strF);
                if (file.exists()) {
                    file.delete();
                }
                try {
                    if (!file.createNewFile()) {
                        file = null;
                    }
                } catch (IOException unused) {
                }
            }
            if (file == null) {
                return null;
            }
            String absolutePath = file.getAbsolutePath();
            C(contextWrapper, uri, absolutePath);
            return absolutePath;
        } catch (Exception e2) {
            e2.printStackTrace();
            return null;
        }
    }

    public static void C(android.content.ContextWrapper ctx, android.net.Uri uri, String path) {
        try (java.io.InputStream in = ctx.getContentResolver().openInputStream(uri);
             java.io.FileOutputStream out = new java.io.FileOutputStream(path)) {
            if (in == null) return;
            byte[] buf = new byte[8192];
            int n;
            while ((n = in.read(buf)) != -1) {
                out.write(buf, 0, n);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void h(int i10, int i11, byte[] bArr) {
        byte[] bArr2 = new byte[4];
        int i12 = 65535 & i10;
        int i13 = (i10 & SupportMenu.CATEGORY_MASK) >> 16;
        r(i12, 0, bArr2);
        r(i13, 2, bArr2);
        bArr[i11] = bArr2[0];
        bArr[i11 + 1] = bArr2[1];
        bArr[i11 + 2] = bArr2[2];
        bArr[i11 + 3] = bArr2[3];
    }

    public static String i(ContextWrapper contextWrapper, Uri uri) {
        Cursor cursorQuery = contextWrapper.getContentResolver().query(uri, null, null, null, null);
        int columnIndex = cursorQuery.getColumnIndex("_display_name");
        int columnIndex2 = cursorQuery.getColumnIndex("_size");
        cursorQuery.moveToFirst();
        String string = cursorQuery.getString(columnIndex);
        Long.toString(cursorQuery.getLong(columnIndex2));
        File file = new File(contextWrapper.getCacheDir(), string);
        try {
            InputStream inputStreamOpenInputStream = contextWrapper.getContentResolver().openInputStream(uri);
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            byte[] bArr = new byte[Math.min(inputStreamOpenInputStream.available(), 1048576)];
            while (true) {
                int i10 = inputStreamOpenInputStream.read(bArr);
                if (i10 == -1) {
                    break;
                }
                fileOutputStream.write(bArr, 0, i10);
            }
            inputStreamOpenInputStream.close();
            fileOutputStream.close();
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        return file.getPath();
    }

    public static int j(byte b10, byte b11) {
        return (b10 & 255) | ((b11 & 255) << 8);
    }

    public static int k(byte b10, byte b11, byte b12, byte b13) {
        return j(b10, b11) | (j(b12, b13) << 16);
    }

    public static int l(String str, int i10) {
        return ((Integer) h1.a.q(BaseApplication.f1092a, "jz_config", str, Integer.valueOf(i10))).intValue();
    }

    public static String m(ContextWrapper contextWrapper, Uri uri) throws Throwable {
        Uri contentUri;
        if (DocumentsContract.isDocumentUri(contextWrapper, uri)) {
            if ("YOUR_AUTHORITY.provider".equals(uri.getAuthority())) {
                return DocumentsContract.getDocumentId(uri);
            }
            if (!"com.android.externalstorage.documents".equals(uri.getAuthority())) {
                if (!"com.android.providers.downloads.documents".equals(uri.getAuthority())) {
                    if (!"com.android.providers.media.documents".equals(uri.getAuthority())) {
                        if ("com.google.android.apps.docs.storage.legacy".equals(uri.getAuthority()) || "com.google.android.apps.docs.storage".equals(uri.getAuthority())) {
                            return i(contextWrapper, uri);
                        }
                        return null;
                    }
                    String[] strArrSplit = DocumentsContract.getDocumentId(uri).split(":");
                    String str = strArrSplit[0];
                    if ("image".equals(str)) {
                        contentUri = MediaStore.Images.Media.EXTERNAL_CONTENT_URI;
                    } else if ("video".equals(str)) {
                        contentUri = MediaStore.Video.Media.EXTERNAL_CONTENT_URI;
                    } else {
                        contentUri = "audio".equals(str) ? MediaStore.Audio.Media.EXTERNAL_CONTENT_URI : MediaStore.Files.getContentUri("external");
                    }
                    return d(contextWrapper, contentUri, "_id=?", new String[]{strArrSplit[1]});
                }
                String documentId = DocumentsContract.getDocumentId(uri);
                if (documentId != null && documentId.startsWith("raw:")) {
                    return documentId.substring(4);
                }
                String[] strArr = {"content://downloads/public_downloads", "content://downloads/my_downloads"};
                if (documentId != null && documentId.contains(":")) {
                    String[] strArrSplit2 = documentId.split(":");
                    if (strArrSplit2.length > 1) {
                        documentId = strArrSplit2[1];
                    }
                }
                for (int i10 = 0; i10 < 2; i10++) {
                    Uri uri2 = Uri.parse(strArr[i10]);
                    long j3 = 0;
                    if (!TextUtils.isEmpty(documentId)) {
                        try {
                            j3 = Long.parseLong(documentId);
                        } catch (Exception unused) {
                        }
                    }
                    try {
                        String strD = d(contextWrapper, ContentUris.withAppendedId(uri2, j3), null, null);
                        if (strD != null) {
                            return strD;
                        }
                    } catch (Exception e2) {
                        e2.printStackTrace();
                    }
                }
                return g(contextWrapper, uri);
            }
            String[] strArrSplit3 = DocumentsContract.getDocumentId(uri).split(":");
            String str2 = strArrSplit3[0];
            if ("primary".equalsIgnoreCase(str2)) {
                return Environment.getExternalStorageDirectory() + "/" + strArrSplit3[1];
            }
            if ("home".equalsIgnoreCase(str2)) {
                return Environment.getExternalStorageDirectory() + "/documents/" + strArrSplit3[1];
            }
        } else {
            if ("content".equalsIgnoreCase(uri.getScheme())) {
                String authority = uri.getAuthority();
                if ("com.huawei.hidisk.fileprovider".equals(authority) || "com.huawei.filemanager.share.fileprovider".equals(authority) || "com.coloros.filemanager".equals(authority)) {
                    String path = uri.getPath();
                    if (path != null && path.startsWith("/root")) {
                        return path.replaceFirst("/root", "");
                    }
                } else if ("com.tencent.mtt.fileprovider".equals(uri.getAuthority())) {
                    String path2 = uri.getPath();
                    if (path2 != null && path2.startsWith("/QQBrowser")) {
                        return Environment.getExternalStorageDirectory() + path2.replaceFirst("/QQBrowser", "");
                    }
                } else if ("cn.wps.moffice_eng.fileprovider".equals(uri.getAuthority())) {
                    String path3 = uri.getPath();
                    if (path3 != null && path3.startsWith("/external_storage_root")) {
                        return Environment.getExternalStorageDirectory() + path3.replaceFirst("/external_storage_root", "");
                    }
                } else {
                    if ("com.google.android.apps.photos.content".equals(uri.getAuthority())) {
                        return uri.getLastPathSegment();
                    }
                    if ("com.google.android.apps.docs.storage.legacy".equals(uri.getAuthority()) || "com.google.android.apps.docs.storage".equals(uri.getAuthority())) {
                        return i(contextWrapper, uri);
                    }
                    if ((contextWrapper.getPackageName() + ".fileprovider").equals(uri.getAuthority())) {
                        String path4 = uri.getPath();
                        String str3 = contextWrapper.getCacheDir().getAbsolutePath() + path4;
                        if (l.s(str3)) {
                            return str3;
                        }
                        String str4 = contextWrapper.getFilesDir().getAbsolutePath() + path4;
                        if (l.s(str4)) {
                            return str4;
                        }
                    } else {
                        String path5 = uri.getPath();
                        File externalStorageDirectory = Environment.getExternalStorageDirectory();
                        if (path5 != null && externalStorageDirectory != null && path5.contains(externalStorageDirectory.getPath())) {
                            return path5.substring(path5.indexOf(externalStorageDirectory.getPath()));
                        }
                    }
                }
                return d(contextWrapper, uri, null, null);
            }
            if ("file".equalsIgnoreCase(uri.getScheme())) {
                return uri.getPath();
            }
        }
        return null;
    }

    public static String n() {
        if (o1.a.f7875i) {
            return E;
        }
        return null;
    }

    public static long o(String str, long j3) {
        return ((Long) h1.a.q(BaseApplication.f1092a, "jz_config", str, Long.valueOf(j3))).longValue();
    }

    public static String p(ContextWrapper contextWrapper, Uri uri) throws Throwable {
        String strM;
        try {
            strM = m(contextWrapper, uri);
        } catch (Exception e2) {
            w.H(e2);
            strM = null;
        }
        j7.c.a(strM);
        return strM;
    }

    public static String q(String str, String str2) {
        return (String) h1.a.q(BaseApplication.f1092a, "jz_config", str, str2);
    }

    public static void r(int i10, int i11, byte[] bArr) {
        bArr[i11] = (byte) (i10 & 255);
        bArr[i11 + 1] = (byte) ((i10 & MotionEventCompat.ACTION_POINTER_INDEX_MASK) >> 8);
    }

    public static ConfigEntity s() {
        if (com.ledger.jz.core.db.h.f311e == null) {
            ConfigEntity configEntity = (ConfigEntity) com.ledger.jz.core.db.h.n(ConfigEntity.class).d(1L);
            com.ledger.jz.core.db.h.f311e = configEntity;
            if (configEntity == null) {
                w.K("sUserModel is null, return temp value");
                return new ConfigEntity();
            }
            com.ledger.jz.core.db.a.g(configEntity);
        }
        return com.ledger.jz.core.db.h.f311e;
    }

    public static void t() {
        j7.c.a("Config init");
        if (!DbFixEntity.a("fixConfig3230")) {
            j7.c.a("fixConfig3230");
            com.ledger.jz.core.db.h.I(new com.ledger.jz.core.db.e(5));
        }
        if (!DbFixEntity.a("fixConfig3240")) {
            j7.c.a("fixConfig3240");
            com.ledger.jz.core.db.h.I(new com.ledger.jz.core.db.e(6));
        }
        c = b("amount_system_font", false);
        g = b(AutoWidget.INIT_AUTO, false);
        E = q("lock", "");
        F = b("lock_finger", false);
        G = b("lock_can_create", true);
        f9445c0 = b("quick_sync", false) && !"ali".equals(new i4.d().f());
        com.ledger.jz.core.db.h.H(new com.ledger.jz.core.db.e(4));
    }

    public static void u() {
        ConfigEntity configEntity = (ConfigEntity) com.ledger.jz.core.db.h.n(ConfigEntity.class).d(1L);
        com.ledger.jz.core.db.h.f311e = configEntity;
        if (configEntity != null) {
            com.ledger.jz.core.db.a.g(configEntity);
            return;
        }
        j7.c.a("init sConfigEntity");
        try {
            com.ledger.jz.core.db.h.f311e = new ConfigEntity(com.ledger.jz.setting.cycle.m.m());
        } catch (Throwable _t) {
            throw new RuntimeException(_t);
        }
        com.ledger.jz.core.db.h.n(ConfigEntity.class).j(com.ledger.jz.core.db.h.f311e);
    }

    public static boolean v() {
        return AppConfigEntity.a("hide_budget", false);
    }

    public static boolean w() {
        return g;
    }

    public static boolean x() {
        if ("ali".equals(new i4.d().f())) return false;
        if (o1.a.f7875i) {
            return f9445c0;
        }
        return false;
    }

    public static boolean y() {
        if ("ali".equals(new i4.d().f())) return false;
        if (o1.a.f7875i) {
            return b("auto_backup_web", false);
        }
        return false;
    }

    public static Drawable z(Context context, int i10, Resources.Theme theme) {
        if (theme != null) {
            ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(context, theme);
            contextThemeWrapper.applyOverrideConfiguration(theme.getResources().getConfiguration());
            context = contextThemeWrapper;
        }
        return AppCompatResources.getDrawable(context, i10);
    }
}
