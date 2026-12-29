package com.cxincx.jz.account.vm;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Environment;
import android.util.Base64;
import com.cxincx.base.activity.BaseApplication;
import com.cxincx.jz.account.p;
import com.cxincx.jz.base.XXBaseActivity;
import com.cxincx.jz.detail.DetailCreateActivity;
import com.cxincx.jz.detail.DetailCreateStarter;
import com.cxincx.jz.detail.DetailSplitActivity;
import com.cxincx.jz.detail.widget.r;
import com.cxincx.jz.detail.widget.s;
import com.cxincx.jz.entity.AccountBalanceNotifyEntity;
import com.cxincx.jz.entity.AccountEntity;
import com.cxincx.jz.entity.AppConfigEntity;
import com.cxincx.jz.entity.CycleEntity;
import com.cxincx.jz.entity.DetailEntity;
import com.cxincx.jz.entity.DetailLinkEntity;
import com.cxincx.jz.setting.cycle.InstallmentCreateActivity;
import com.cxincx.jz.setting.cycle.InstallmentDetailActivity;
import com.cxincx.jz.setting.export.importer.base.XlsxReader$Cell;
import com.cxincx.jz.setting.export.importer.base.XlsxReader$CellXfs;
import com.cxincx.jz.setting.export.importer.base.XlsxReader$NumFmt;
import com.cxincx.jz.setting.export.importer.base.XlsxReader$NumFmts;
import com.cxincx.jz.setting.export.importer.base.XlsxReader$SharedStrings;
import com.cxincx.jz.setting.export.importer.base.XlsxReader$StringItem;
import com.cxincx.jz.setting.export.importer.base.XlsxReader$Styles;
import com.google.android.material.dialog.MaterialAlertDialogBuilder;
import com.hjq.toast.Toaster;
import com.umeng.analytics.pro.bv;
import com.umeng.commonsdk.statistics.SdkVersion;
import io.objectbox.relation.ToOne;
import java.io.BufferedInputStream;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.security.MessageDigest;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.zip.GZIPInputStream;
import java.util.zip.GZIPOutputStream;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import kotlin.reflect.w;
import org.simpleframework.xml.core.Persister;

/* JADX INFO: loaded from: classes3.dex */
public abstract class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static volatile ExecutorService f1206a;

    public static String a(String str, Map map) {
        String str2;
        return (map == null || (str2 = (String) map.get(str)) == null) ? "" : str2;
    }

    public static boolean b() {
        String externalStorageState = Environment.getExternalStorageState();
        if (externalStorageState == null || externalStorageState.length() <= 0) {
            return false;
        }
        return (externalStorageState.equals("mounted") || externalStorageState.equals("mounted_ro")) && Environment.getExternalStorageDirectory() != null;
    }

    public static boolean c(String str) {
        int length;
        if (str != null && (length = str.length()) != 0) {
            for (int i10 = 0; i10 < length; i10++) {
                if (!Character.isWhitespace(str.charAt(i10))) {
                    return false;
                }
            }
        }
        return true;
    }

    public static boolean d(String str, String str2) {
        if (str == null) {
            return str2 == null;
        }
        return str.equals(str2);
    }

    public static byte[] e(byte[] bArr) throws Throwable {
        Throwable th;
        ByteArrayOutputStream byteArrayOutputStream;
        GZIPOutputStream gZIPOutputStream;
        ByteArrayInputStream byteArrayInputStream = null;
        try {
            ByteArrayInputStream byteArrayInputStream2 = new ByteArrayInputStream(bArr);
            try {
                byteArrayOutputStream = new ByteArrayOutputStream();
                try {
                    gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream);
                    try {
                        byte[] bArr2 = new byte[4096];
                        while (true) {
                            int i10 = byteArrayInputStream2.read(bArr2);
                            if (i10 == -1) {
                                break;
                            }
                            gZIPOutputStream.write(bArr2, 0, i10);
                        }
                        gZIPOutputStream.flush();
                        gZIPOutputStream.finish();
                        byte[] byteArray = byteArrayOutputStream.toByteArray();
                        try {
                            byteArrayInputStream2.close();
                        } catch (Exception unused) {
                        }
                        try {
                            byteArrayOutputStream.close();
                        } catch (Exception unused2) {
                        }
                        try {
                            gZIPOutputStream.close();
                        } catch (Exception unused3) {
                        }
                        return byteArray;
                    } catch (Throwable th2) {
                        th = th2;
                        byteArrayInputStream = byteArrayInputStream2;
                        if (byteArrayInputStream != null) {
                            try {
                                byteArrayInputStream.close();
                            } catch (Exception unused4) {
                            }
                        }
                        if (byteArrayOutputStream != null) {
                            try {
                                byteArrayOutputStream.close();
                            } catch (Exception unused5) {
                            }
                        }
                        if (gZIPOutputStream == null) {
                            throw th;
                        }
                        try {
                            gZIPOutputStream.close();
                            throw th;
                        } catch (Exception unused6) {
                            throw th;
                        }
                    }
                } catch (Throwable th3) {
                    gZIPOutputStream = null;
                    byteArrayInputStream = byteArrayInputStream2;
                    th = th3;
                }
            } catch (Throwable th4) {
                gZIPOutputStream = null;
                byteArrayInputStream = byteArrayInputStream2;
                th = th4;
                byteArrayOutputStream = null;
            }
        } catch (Throwable th5) {
            th = th5;
            byteArrayOutputStream = null;
            gZIPOutputStream = null;
        }
        return null;
    }

    public static void f(String str) {
        File file = new File(str);
        if (file.exists() && file.isDirectory()) {
            File[] fileArrListFiles = file.listFiles();
            if (fileArrListFiles != null) {
                for (File file2 : fileArrListFiles) {
                    if (file2.isDirectory()) {
                        f(file2.getAbsolutePath());
                    } else {
                        file2.delete();
                    }
                }
            }
            file.delete();
        }
    }

    public static boolean g(String str) {
        return !c(str);
    }

    public static byte[] h(byte[] bArr) throws Throwable {
        Throwable th;
        GZIPInputStream gZIPInputStream;
        ByteArrayInputStream byteArrayInputStream;
        ByteArrayOutputStream byteArrayOutputStream = null;
        try {
            byteArrayInputStream = new ByteArrayInputStream(bArr);
            try {
                gZIPInputStream = new GZIPInputStream(byteArrayInputStream);
                try {
                    byte[] bArr2 = new byte[4096];
                    ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
                    while (true) {
                        try {
                            int i10 = gZIPInputStream.read(bArr2, 0, 4096);
                            if (i10 == -1) {
                                break;
                            }
                            byteArrayOutputStream2.write(bArr2, 0, i10);
                        } catch (Throwable th2) {
                            th = th2;
                            byteArrayOutputStream = byteArrayOutputStream2;
                            try {
                                byteArrayOutputStream.close();
                            } catch (Exception unused) {
                            }
                            try {
                                gZIPInputStream.close();
                            } catch (Exception unused2) {
                            }
                            try {
                                byteArrayInputStream.close();
                                throw th;
                            } catch (Exception unused3) {
                                throw th;
                            }
                        }
                    }
                    byteArrayOutputStream2.flush();
                    byte[] byteArray = byteArrayOutputStream2.toByteArray();
                    try {
                        byteArrayOutputStream2.close();
                    } catch (Exception unused4) {
                    }
                    try {
                        gZIPInputStream.close();
                    } catch (Exception unused5) {
                    }
                    try {
                        byteArrayInputStream.close();
                    } catch (Exception unused6) {
                    }
                    return byteArray;
                } catch (Throwable th3) {
                    th = th3;
                }
            } catch (Throwable th4) {
                th = th4;
                gZIPInputStream = null;
            }
        } catch (Throwable th5) {
            th = th5;
            gZIPInputStream = null;
            byteArrayInputStream = null;
        }
        return null;
    }

    public static void i(String str) {
        try {
            ((ClipboardManager) BaseApplication.f1092a.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("", str));
            Toaster.show(n2.f.base_copy_text_success);
        } catch (Exception e2) {
            e2.printStackTrace();
            Toaster.show(n2.f.base_copy_text_failure);
        }
    }

    public static void j(String str) {
        try {
            ((ClipboardManager) BaseApplication.f1092a.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("", str));
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public static String k(String str) {
        try {
            if (c(str)) {
                return null;
            }
            MessageDigest messageDigest = MessageDigest.getInstance("SHA-1");
            messageDigest.update(str.getBytes("UTF-8"));
            byte[] bArrDigest = messageDigest.digest();
            StringBuilder sb = new StringBuilder();
            for (byte b10 : bArrDigest) {
                sb.append(String.format("%02x", Byte.valueOf(b10)));
            }
            return sb.toString();
        } catch (Exception unused) {
            return null;
        }
    }

    public static String l(String str) {
        try {
            byte[] bArrArray = ByteBuffer.allocate(4).order(ByteOrder.LITTLE_ENDIAN).putInt(str.length()).array();
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(str.length());
            GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream);
            gZIPOutputStream.write(str.getBytes("UTF-8"));
            gZIPOutputStream.close();
            byteArrayOutputStream.close();
            byte[] bArr = new byte[byteArrayOutputStream.toByteArray().length + 4];
            System.arraycopy(bArrArray, 0, bArr, 0, 4);
            System.arraycopy(byteArrayOutputStream.toByteArray(), 0, bArr, 4, byteArrayOutputStream.toByteArray().length);
            return Base64.encodeToString(bArr, 8);
        } catch (Exception unused) {
            return "";
        }
    }

    public static void m(XXBaseActivity xXBaseActivity, String str, DetailEntity detailEntity, s sVar) {
        CycleEntity cycleEntity;
        int i10 = 1;
        if (xXBaseActivity.getString(com.cxincx.jz.R.string.batch).equals(str)) {
            sVar.j();
            return;
        }
        if (xXBaseActivity.getString(com.cxincx.jz.R.string.action_copy).equals(str)) {
            DetailCreateStarter.startToCreateNewByCopy(xXBaseActivity, detailEntity.id);
            return;
        }
        if (xXBaseActivity.getString(com.cxincx.jz.R.string.detail_refund).equals(str)) {
            c0.b.o(xXBaseActivity, detailEntity, null);
            return;
        }
        if (xXBaseActivity.getString(com.cxincx.jz.R.string.cycle_installment).equals(str)) {
            if (detailEntity.from != 3 || detailEntity.installment <= 0) {
                InstallmentCreateActivity.start(xXBaseActivity, detailEntity.id, false);
                return;
            } else if (com.cxincx.jz.core.db.h.n(CycleEntity.class).d(detailEntity.cycleId) != null) {
                InstallmentDetailActivity.start(xXBaseActivity, detailEntity.cycleId);
                return;
            } else {
                detailEntity.installment = 0;
                InstallmentCreateActivity.start(xXBaseActivity, detailEntity.id, false);
                return;
            }
        }
        if (xXBaseActivity.getString(com.cxincx.jz.R.string.action_delete).equals(str)) {
            com.cxincx.jz.widget.dialog.d.e(xXBaseActivity, xXBaseActivity.getString(detailEntity.isPre ? com.cxincx.jz.R.string.home_delete_msg_pre : com.cxincx.jz.R.string.home_delete_msg, detailEntity.toString()), new com.cxincx.jz.book.f(i10, sVar));
            return;
        }
        if (xXBaseActivity.getString(com.cxincx.jz.R.string.action_change_date).equals(str)) {
            k0.a.G(xXBaseActivity, detailEntity.time, false, new a2.a(21, detailEntity));
            return;
        }
        if (xXBaseActivity.getString(com.cxincx.jz.R.string.action_change_type).equals(str)) {
            Intent intent = new Intent(xXBaseActivity, (Class<?>) DetailCreateActivity.class);
            intent.putExtra("init", detailEntity.id);
            xXBaseActivity.startActivity(intent);
            return;
        }
        if (xXBaseActivity.getString(com.cxincx.jz.R.string.detail_split).equals(str)) {
            DetailSplitActivity.start(xXBaseActivity, detailEntity.id);
            return;
        }
        if (xXBaseActivity.getString(com.cxincx.jz.R.string.detail_cancel_link).equals(str)) {
            com.cxincx.jz.widget.dialog.d.g(xXBaseActivity, com.cxincx.jz.R.string.detail_cancel_link, com.cxincx.jz.R.string.detail_cancel_link_tip, com.cxincx.jz.R.string.action_confirm, new com.cxincx.jz.book.f(2, detailEntity));
            return;
        }
        if (xXBaseActivity.getString(com.cxincx.jz.R.string.detail_option_more).equals(str)) {
            boolean z4 = detailEntity.isPre;
            ArrayList arrayList = new ArrayList();
            int i11 = detailEntity.detailType;
            if (i11 == 0 && !z4) {
                arrayList.add(xXBaseActivity.getString(com.cxincx.jz.R.string.detail_option_create_refund_speeding));
                arrayList.add(xXBaseActivity.getString(com.cxincx.jz.R.string.detail_option_create_pre_speeding));
            } else if (i11 == 1 && !z4) {
                arrayList.add(xXBaseActivity.getString(com.cxincx.jz.R.string.detail_option_create_refund_income));
                arrayList.add(xXBaseActivity.getString(com.cxincx.jz.R.string.detail_option_create_bx));
                arrayList.add(xXBaseActivity.getString(com.cxincx.jz.R.string.detail_option_create_pre_income));
            }
            arrayList.add(xXBaseActivity.getString(com.cxincx.jz.R.string.detail_option_create_template));
            arrayList.add(xXBaseActivity.getString(com.cxincx.jz.R.string.detail_option_create_cycle));
            if (detailEntity.from == 3 && detailEntity.cycleId > 0 && detailEntity.installment == 0 && (cycleEntity = (CycleEntity) com.cxincx.jz.core.db.h.n(CycleEntity.class).d(detailEntity.cycleId)) != null && !cycleEntity.f()) {
                arrayList.add(xXBaseActivity.getString(com.cxincx.jz.R.string.detail_option_enter_cycle));
            }
            String[] strArrL = k0.a.L(arrayList);
            com.cxincx.jz.widget.dialog.d.l(xXBaseActivity, strArrL, new p(xXBaseActivity, detailEntity, strArrL, 5, false));
        }
    }

    public static void n(boolean z4, AccountEntity accountEntity) {
        AccountBalanceNotifyEntity accountBalanceNotifyEntity;
        if (accountEntity == null || accountEntity.type == 7 || accountEntity.isDelete) {
            return;
        }
        long j3 = accountEntity.id;
        if (j3 > 0 && (accountBalanceNotifyEntity = (AccountBalanceNotifyEntity) com.cxincx.jz.core.db.h.n(AccountBalanceNotifyEntity.class).d(j3)) != null) {
            if (f1206a == null) {
                synchronized (b.class) {
                    try {
                        if (f1206a == null) {
                            f1206a = Executors.newSingleThreadExecutor();
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            f1206a.execute(new a(z4, j3, accountBalanceNotifyEntity));
        }
    }

    public static String o(XlsxReader$Cell xlsxReader$Cell, List list, int i10, s4.e eVar) {
        if (xlsxReader$Cell.value == null) {
            return "";
        }
        if (bv.az.equals(xlsxReader$Cell.type)) {
            try {
                int i11 = Integer.parseInt(xlsxReader$Cell.value);
                return (i11 < 0 || i11 >= list.size()) ? "" : (String) list.get(i11);
            } catch (NumberFormatException unused) {
                return "";
            }
        }
        if ("inlineStr".equals(xlsxReader$Cell.type)) {
            return xlsxReader$Cell.value;
        }
        if ("b".equals(xlsxReader$Cell.type)) {
            return SdkVersion.MINI_VERSION.equals(xlsxReader$Cell.value) ? "TRUE" : "FALSE";
        }
        if ("d".equals(xlsxReader$Cell.type)) {
            return p(xlsxReader$Cell.value);
        }
        if (i10 >= 0) {
            try {
                Integer num = (Integer) eVar.f8972a.get(Integer.valueOf(i10));
                if (num != null && eVar.a(num.intValue())) {
                    return p(xlsxReader$Cell.value);
                }
            } catch (NumberFormatException unused2) {
                return xlsxReader$Cell.value;
            }
        }
        return xlsxReader$Cell.value;
    }

    public static String p(String str) {
        try {
            double d = Double.parseDouble(str);
            long j3 = (long) d;
            if (j3 > 59) {
                j3--;
            }
            return new SimpleDateFormat("yyyy/MM/dd HH:mm:ss", Locale.getDefault()).format(new Date(((j3 * 86400000) - 2209161600000L) + ((long) ((d - Math.floor(d)) * 24.0d * 60.0d * 60.0d * 1000.0d)) + 57600000));
        } catch (Exception unused) {
            return str;
        }
    }

    public static List q(ZipFile zipFile) {
        XlsxReader$SharedStrings xlsxReader$SharedStrings = (XlsxReader$SharedStrings) s(zipFile, "xl/sharedStrings.xml", XlsxReader$SharedStrings.class);
        if (xlsxReader$SharedStrings == null || xlsxReader$SharedStrings.items == null) {
            w.K("No shared strings found, using empty list");
            return Collections.EMPTY_LIST;
        }
        ArrayList arrayList = new ArrayList();
        Iterator<XlsxReader$StringItem> it = xlsxReader$SharedStrings.items.iterator();
        while (it.hasNext()) {
            String str = it.next().value;
            if (str == null) {
                str = "";
            }
            arrayList.add(str);
        }
        return arrayList;
    }

    public static s4.e r(ZipFile zipFile) {
        List<XlsxReader$NumFmt> list;
        s4.e eVar = new s4.e();
        XlsxReader$Styles xlsxReader$Styles = (XlsxReader$Styles) s(zipFile, "xl/styles.xml", XlsxReader$Styles.class);
        if (xlsxReader$Styles == null) {
            w.K("No styles.xml found, using default context");
            return eVar;
        }
        XlsxReader$NumFmts xlsxReader$NumFmts = xlsxReader$Styles.numFmts;
        if (xlsxReader$NumFmts != null && (list = xlsxReader$NumFmts.numFmtList) != null) {
            for (XlsxReader$NumFmt xlsxReader$NumFmt : list) {
                eVar.f8973b.put(Integer.valueOf(xlsxReader$NumFmt.numFmtId), xlsxReader$NumFmt.formatCode);
            }
        }
        XlsxReader$CellXfs xlsxReader$CellXfs = xlsxReader$Styles.cellXfs;
        if (xlsxReader$CellXfs != null && xlsxReader$CellXfs.xfList != null) {
            for (int i10 = 0; i10 < xlsxReader$Styles.cellXfs.xfList.size(); i10++) {
                eVar.f8972a.put(Integer.valueOf(i10), Integer.valueOf(xlsxReader$Styles.cellXfs.xfList.get(i10).numFmtId));
            }
        }
        return eVar;
    }

    public static Object s(ZipFile zipFile, String str, Class cls) {
        try {
            ZipEntry entry = zipFile.getEntry(str);
            if (entry == null) {
                return null;
            }
            BufferedInputStream bufferedInputStream = new BufferedInputStream(zipFile.getInputStream(entry));
            try {
                Object obj = new Persister().read((Class<? extends Object>) cls, (InputStream) bufferedInputStream, false);
                bufferedInputStream.close();
                return obj;
            } catch (Throwable th) {
                try {
                    bufferedInputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (Exception e2) {
            w.H(e2);
            return null;
        }
    }

    public static String t() {
        try {
            ClipData primaryClip = ((ClipboardManager) BaseApplication.f1092a.getSystemService("clipboard")).getPrimaryClip();
            if (primaryClip == null || primaryClip.getItemCount() <= 0) {
                return null;
            }
            return primaryClip.getItemAt(0).getText().toString();
        } catch (Exception e2) {
            e2.printStackTrace();
            return null;
        }
    }

    public static void u(XXBaseActivity xXBaseActivity, DetailEntity detailEntity, boolean z4, s sVar) {
        ArrayList arrayList = new ArrayList();
        if (z4) {
            arrayList.add(xXBaseActivity.getString(com.cxincx.jz.R.string.batch));
        }
        if (detailEntity.detailType != 4) {
            arrayList.add(xXBaseActivity.getString(com.cxincx.jz.R.string.action_copy));
        } else if (detailEntity.itemType.getTarget() != null && ("余额变更".equals(detailEntity.itemType.getTarget().name) || "账单分期".equals(detailEntity.itemType.getTarget().name))) {
            arrayList.add(xXBaseActivity.getString(com.cxincx.jz.R.string.action_change_date));
            if ("余额变更".equals(detailEntity.itemType.getTarget().name)) {
                arrayList.add(xXBaseActivity.getString(com.cxincx.jz.R.string.action_change_type));
            }
        }
        if (detailEntity.x()) {
            arrayList.add(xXBaseActivity.getString(com.cxincx.jz.R.string.detail_split));
        }
        if (detailEntity.x() && !detailEntity.isPre && detailEntity.h() > 0.0d) {
            arrayList.add(xXBaseActivity.getString(com.cxincx.jz.R.string.detail_refund));
        }
        if (detailEntity.detailType == 0 && !detailEntity.isPre && detailEntity.account.getTarget().type == 2) {
            arrayList.add(xXBaseActivity.getString(com.cxincx.jz.R.string.cycle_installment));
        }
        ToOne<DetailLinkEntity> toOne = detailEntity.link;
        if (toOne != null && toOne.getTarget() != null && detailEntity.link.getTarget().c()) {
            arrayList.add(xXBaseActivity.getString(com.cxincx.jz.R.string.detail_cancel_link));
        }
        if (detailEntity.detailType != 4 && detailEntity.bx != 2) {
            arrayList.add(xXBaseActivity.getString(com.cxincx.jz.R.string.detail_option_more));
        }
        arrayList.add(xXBaseActivity.getString(com.cxincx.jz.R.string.action_delete));
        if (arrayList.size() == 1) {
            m(xXBaseActivity, (String) arrayList.get(0), detailEntity, sVar);
        } else {
            String[] strArrL = k0.a.L(arrayList);
            com.cxincx.jz.widget.dialog.d.l(xXBaseActivity, strArrL, new r(xXBaseActivity, strArrL, detailEntity, sVar));
        }
    }

    public static void v(Context context, String str, Runnable runnable) {
        if (AppConfigEntity.a("not_show_relink_dialog", false)) {
            runnable.run();
            return;
        }
        MaterialAlertDialogBuilder materialAlertDialogBuilderA = com.cxincx.jz.widget.dialog.d.a(context);
        materialAlertDialogBuilderA.setTitle(com.cxincx.jz.R.string.detail_relink);
        materialAlertDialogBuilderA.setMessage((CharSequence) str);
        materialAlertDialogBuilderA.setPositiveButton(com.cxincx.jz.R.string.action_confirm, (DialogInterface.OnClickListener) new com.cxincx.jz.detail.selector.base.d(runnable, 1));
        materialAlertDialogBuilderA.setNegativeButton(com.cxincx.jz.R.string.action_cancel, (DialogInterface.OnClickListener) null);
        materialAlertDialogBuilderA.setNeutralButton(com.cxincx.jz.R.string.not_tip, (DialogInterface.OnClickListener) new com.cxincx.jz.detail.selector.base.d(runnable, 2));
        materialAlertDialogBuilderA.show();
    }
}
