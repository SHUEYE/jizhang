package c4;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.ParcelFileDescriptor;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.Toast;
import androidx.core.provider.FontsContractCompat;
import com.alicloud.databox.opensdk.AliyunpanException;
import com.alicloud.databox.opensdk.h;
import com.bumptech.glide.load.resource.gif.GifDrawable;
import com.cxincx.base.activity.BaseApplication;
import com.cxincx.jz.base.XXBaseActivity;
import com.cxincx.jz.databinding.AutoWidgetLayoutBinding;
import com.cxincx.jz.setting.auto.AutoWidget;
import com.cxincx.jz.setting.auto.parser.ParserModel;
import com.cxincx.jz.setting.backup.BackupLoginActivity;
import com.cxincx.jz.setting.backup.aliyun.AliyunpanUploadInfo;
import com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton;
import com.thegrizzlylabs.sardineandroid.model.Propstat;
import com.thegrizzlylabs.sardineandroid.model.Resourcetype;
import com.thegrizzlylabs.sardineandroid.model.Response;
import java.io.BufferedOutputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.RandomAccessFile;
import java.io.Serializable;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Stack;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CountDownLatch;
import javax.xml.namespace.QName;
import kotlin.Pair;
import kotlin.collections.z;
import m2.f;
import net.lingala.zip4j.exception.ZipException;
import net.lingala.zip4j.headers.HeaderSignature;
import net.lingala.zip4j.model.enums.AesKeyStrength;
import net.lingala.zip4j.model.enums.AesVersion;
import net.lingala.zip4j.model.enums.CompressionMethod;
import net.lingala.zip4j.model.enums.EncryptionMethod;
import o9.d;
import o9.i;
import org.json.JSONObject;
import org.w3c.dom.Element;
import com.cxincx.jz.core.util.j;
import com.cxincx.jz.core.state.l;

/* JADX INFO: loaded from: classes3.dex */
public final class b implements v2.b, h {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ int f330e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static b f331f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f332a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f333b;
    public Object c;
    public Object d;

    public b(int i10) {
        this.f332a = i10;
        switch (i10) {
            case 19:
                this.f333b = new b(24);
                this.c = new byte[8];
                this.d = new byte[4];
                break;
            case 24:
                this.f333b = new byte[2];
                this.c = new byte[4];
                this.d = new byte[8];
                break;
            default:
                this.c = new b(24);
                this.d = new byte[4];
                break;
        }
    }

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [c4.b.f(java.lang.String):double, c4.b.u():c4.b, com.bumptech.glide.load.engine.k.<init>(com.bumptech.glide.load.engine.r, androidx.core.util.Pools$Pool):void, com.rd.PageIndicatorView.initIndicatorManager(android.util.AttributeSet):void, e0.b.a(android.content.Context):java.lang.String, x3.d.g(boolean):void] */
    public /* synthetic */ b(int i10, boolean z4) {
        this.f332a = i10;
    }

    public b(AutoWidget autoWidget, AutoWidgetLayoutBinding autoWidgetLayoutBinding, ParserModel parserModel, String str, int i10) {
        this.f332a = 0;
        this.f333b = autoWidget;
        this.c = parserModel.entity;
        this.d = parserModel;
        if (i10 != 0) {
            autoWidgetLayoutBinding.btnDraft.setVisibility(8);
            j.i(f1.b.j(BaseApplication.f1092a, 16.0f), autoWidgetLayoutBinding.btnSave);
        } else {
            autoWidgetLayoutBinding.btnDraft.setVisibility(0);
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) autoWidgetLayoutBinding.btnSave.getLayoutParams();
            layoutParams.weight = 2.0f;
            autoWidgetLayoutBinding.btnSave.setLayoutParams(layoutParams);
            autoWidgetLayoutBinding.btnDraft.setOnClickListener(new a(0, this, str));
        }
    }

    public b(f8.a aVar, Response response) {
        String creationdate;
        String getlastmodified;
        Resourcetype resourcetype;
        String getcontentlength;
        this.f332a = 12;
        aVar.getClass();
        List<Propstat> propstat = response.getPropstat();
        String getcontenttype = null;
        if (propstat.isEmpty()) {
            creationdate = null;
        } else {
            Iterator<Propstat> it = propstat.iterator();
            while (true) {
                if (!it.hasNext()) {
                    creationdate = null;
                    break;
                }
                Propstat next = it.next();
                if (next.getProp() != null) {
                    creationdate = next.getProp().getCreationdate();
                    break;
                }
            }
        }
        List<Propstat> propstat2 = response.getPropstat();
        if (propstat2.isEmpty()) {
            getlastmodified = null;
        } else {
            Iterator<Propstat> it2 = propstat2.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    getlastmodified = null;
                    break;
                }
                Propstat next2 = it2.next();
                if (next2.getProp() != null) {
                    getlastmodified = next2.getProp().getGetlastmodified();
                    break;
                }
            }
        }
        this.f333b = null;
        List<Propstat> propstat3 = response.getPropstat();
        if (!propstat3.isEmpty()) {
            Iterator<Propstat> it3 = propstat3.iterator();
            while (true) {
                if (!it3.hasNext()) {
                    getcontenttype = "application/octet-stream";
                    break;
                }
                Propstat next3 = it3.next();
                if (next3.getProp() != null) {
                    Resourcetype resourcetype2 = next3.getProp().getResourcetype();
                    if (resourcetype2 != null && resourcetype2.getCollection() != null) {
                        getcontenttype = "httpd/unix-directory";
                        break;
                    } else if (next3.getProp().getGetcontenttype() != null) {
                        getcontenttype = next3.getProp().getGetcontenttype();
                        break;
                    }
                }
            }
        }
        this.c = getcontenttype;
        List<Propstat> propstat4 = response.getPropstat();
        long j3 = -1;
        if (!propstat4.isEmpty()) {
            for (Propstat propstat5 : propstat4) {
                if (propstat5.getProp() != null && (getcontentlength = propstat5.getProp().getGetcontentlength()) != null) {
                    try {
                        j3 = Long.parseLong(getcontentlength);
                        break;
                    } catch (NumberFormatException unused) {
                        f8.a.c.warning("Failed to parse content length ".concat(getcontentlength));
                    }
                }
            }
        }
        this.d = Long.valueOf(j3);
        List<Propstat> propstat6 = response.getPropstat();
        if (!propstat6.isEmpty()) {
            for (Propstat propstat7 : propstat6) {
                if (propstat7.getProp() != null) {
                    propstat7.getProp().getGetetag();
                    break;
                }
            }
        }
        List<Propstat> propstat8 = response.getPropstat();
        if (!propstat8.isEmpty()) {
            for (Propstat propstat9 : propstat8) {
                if (propstat9.getProp() != null) {
                    propstat9.getProp().getDisplayname();
                    break;
                }
            }
        }
        List<Propstat> propstat10 = response.getPropstat();
        if (propstat10.isEmpty()) {
            List list = Collections.EMPTY_LIST;
        } else {
            ArrayList arrayList = new ArrayList();
            for (Propstat propstat11 : propstat10) {
                if (propstat11.getProp() != null && (resourcetype = propstat11.getProp().getResourcetype()) != null) {
                    if (resourcetype.getCollection() != null) {
                        arrayList.add(new QName("DAV:", "collection", "D"));
                    }
                    if (resourcetype.getPrincipal() != null) {
                        arrayList.add(new QName("DAV:", "principal", "D"));
                    }
                    Iterator<Element> it4 = resourcetype.getAny().iterator();
                    while (it4.hasNext()) {
                        Element el = it4.next();
                        arrayList.add(new QName(el.getNamespaceURI(), el.getLocalName() != null ? el.getLocalName() : el.getNodeName()));
                    }
                }
            }
        }
        List<Propstat> propstat12 = response.getPropstat();
        if (!propstat12.isEmpty()) {
            for (Propstat propstat13 : propstat12) {
                if (propstat13.getProp() != null) {
                    Resourcetype resourcetype3 = propstat13.getProp().getResourcetype();
                    if (resourcetype3 != null && resourcetype3.getCollection() != null) {
                        break;
                    }
                    propstat13.getProp().getGetcontentlanguage();
                    break;
                }
            }
        }
        List<Propstat> propstat14 = response.getPropstat();
        if (!propstat14.isEmpty()) {
            HashMap map = new HashMap();
            for (Propstat propstat15 : propstat14) {
                if (propstat15.getProp() != null) {
                    for (Element element : propstat15.getProp().getAny()) {
                        map.put(new QName(element.getNamespaceURI(), element.getLocalName() != null ? element.getLocalName() : element.getNodeName()), element.getTextContent());
                    }
                }
            }
        }
        List<Propstat> propstat16 = response.getPropstat();
        if (!propstat16.isEmpty()) {
            for (Propstat propstat17 : propstat16) {
                if (propstat17.getProp() != null) {
                    propstat17.getProp().getLockdiscovery();
                    break;
                }
            }
        }
        List<Propstat> propstat18 = response.getPropstat();
        if (propstat18.isEmpty()) {
            return;
        }
        for (Propstat propstat19 : propstat18) {
            if (propstat19.getProp() != null) {
                propstat19.getProp().getSupportedlock();
                return;
            }
        }
    }

    public b(File file) throws AliyunpanException {
        this.f332a = 1;
        try {
            RandomAccessFile randomAccessFile = new RandomAccessFile(file, "rw");
            this.d = randomAccessFile;
            this.c = randomAccessFile.getFD();
            this.f333b = new BufferedOutputStream(new FileOutputStream(randomAccessFile.getFD()));
        } catch (IOException e2) {
            com.alicloud.databox.opensdk.g gVar = AliyunpanException.Companion;
            String message = e2.getMessage();
            throw new AliyunpanException(AliyunpanException.CODE_DOWNLOAD_ERROR, message == null ? "BufferRandomAccessFile init" : message);
        }
    }

    public /* synthetic */ b(Object obj, Object obj2, Object obj3, int i10) {
        this.f332a = i10;
        this.f333b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    public /* synthetic */ b(Object obj, Object obj2, Object obj3, int i10, boolean z4) {
        this.f332a = i10;
        this.d = obj;
        this.f333b = obj2;
        this.c = obj3;
    }

    public /* synthetic */ b(String str, Object obj, Serializable serializable, int i10) {
        this.f332a = i10;
        this.f333b = str;
        this.c = serializable;
        this.d = obj;
    }

    public b(String driveId, String fileId, Integer num) {
        this.f332a = 26;
        kotlin.jvm.internal.k.e(driveId, "driveId");
        kotlin.jvm.internal.k.e(fileId, "fileId");
        this.f333b = driveId;
        this.c = fileId;
        this.d = num;
    }

    public b(List list) {
        this.f332a = 16;
        this.d = list;
        this.f333b = new ArrayList(list.size());
        this.c = new ArrayList(list.size());
    }

    /* JADX DEBUG: Multi-variable search result rejected for r4v0, resolved type: java.io.OutputStream */
    /* JADX WARN: Multi-variable type inference failed */



    public static int G(byte[] bArr, int i10) {
        return ((((bArr[i10 + 3] & 255) << 8) | (bArr[i10 + 2] & 255)) << 16) | (bArr[i10] & 255) | ((bArr[i10 + 1] & 255) << 8);
    }

    public static int I(byte[] bArr, int i10) {
        return ((bArr[i10 + 1] & 255) << 8) | (bArr[i10] & 255);
    }


    public static void K(RandomAccessFile randomAccessFile, long j3) throws IOException {
        if (randomAccessFile instanceof m9.g) {
            ((m9.g) randomAccessFile).c.seek(j3);
        } else {
            randomAccessFile.seek(j3);
        }
    }

    private final void L() {
    }

    private final void M() {
    }


    public static void T(byte[] bArr, int i10) {
        bArr[3] = (byte) (i10 >>> 24);
        bArr[2] = (byte) (i10 >>> 16);
        bArr[1] = (byte) (i10 >>> 8);
        bArr[0] = (byte) (i10 & 255);
    }

    public static void V(byte[] bArr, long j3) {
        bArr[7] = (byte) (j3 >>> 56);
        bArr[6] = (byte) (j3 >>> 48);
        bArr[5] = (byte) (j3 >>> 40);
        bArr[4] = (byte) (j3 >>> 32);
        bArr[3] = (byte) (j3 >>> 24);
        bArr[2] = (byte) (j3 >>> 16);
        bArr[1] = (byte) (j3 >>> 8);
        bArr[0] = (byte) (j3 & 255);
    }



    public static double f(String str) {
        String str2;
        Stack stack;
        String strValueOf;
        String strReplace = str.replace("÷", "/").replace("×", "*");
        b bVar = new b(17, false);
        bVar.f333b = new Stack();
        bVar.c = new Stack();
        bVar.d = new int[]{0, 3, 2, 1, -1, 1, 0, 2};
        char[] charArray = strReplace.toCharArray();
        for (int i10 = 0; i10 < charArray.length; i10++) {
            if (charArray[i10] == '-') {
                if (i10 == 0) {
                    charArray[i10] = '~';
                } else {
                    char c = charArray[i10 - 1];
                    if (c == '+' || c == '-' || c == '*' || c == '/' || c == '(' || c == 'E' || c == 'e') {
                        charArray[i10] = '~';
                    }
                }
            }
        }
        if (charArray.length > 1) {
            if (charArray[0] == '~' || charArray[1] == '(') {
                charArray[0] = '-';
                str2 = "0".concat(new String(charArray));
            } else {
                str2 = new String(charArray);
            }
        } else if (charArray[0] == '~') {
            charArray[0] = '-';
            str2 = "0".concat(new String(charArray));
        } else {
            str2 = new String(charArray);
        }
        Stack stack2 = new Stack();
        Stack stack3 = (Stack) bVar.c;
        stack3.push(',');
        char[] charArray2 = str2.toCharArray();
        int i11 = 0;
        int i12 = 0;
        int i13 = 0;
        while (true) {
            int length = charArray2.length;
            stack = (Stack) bVar.f333b;
            if (i11 >= length) {
                break;
            }
            char c10 = charArray2[i11];
            if (w(c10)) {
                if (i12 > 0) {
                    stack.push(new String(charArray2, i13, i12));
                }
                if (c10 == ')') {
                    while (((Character) stack3.peek()).charValue() != '(') {
                        stack.push(String.valueOf(stack3.pop()));
                    }
                    stack3.pop();
                } else {
                    for (char cCharValue = ((Character) stack3.peek()).charValue(); c10 != '(' && cCharValue != ','; cCharValue = ((Character) stack3.peek()).charValue()) {
                        int[] iArr = (int[]) bVar.d;
                        if (iArr[cCharValue - '('] < iArr[c10 - '(']) {
                            break;
                        }
                        stack.push(String.valueOf(stack3.pop()));
                    }
                    stack3.push(Character.valueOf(c10));
                }
                i13 = i11 + 1;
                i12 = 0;
            } else {
                i12++;
            }
            i11++;
        }
        if (i12 > 1 || (i12 == 1 && !w(charArray2[i13]))) {
            stack.push(new String(charArray2, i13, i12));
        }
        while (((Character) stack3.peek()).charValue() != ',') {
            stack.push(String.valueOf(stack3.pop()));
        }
        Collections.reverse(stack);
        while (!stack.isEmpty()) {
            String str3 = (String) stack.pop();
            if (w(str3.charAt(0))) {
                String str4 = (String) stack2.pop();
                String strReplace2 = ((String) stack2.pop()).replace("~", "-");
                String strReplace3 = str4.replace("~", "-");
                char cCharAt = str3.charAt(0);
                if (cCharAt == '*') {
                    strValueOf = String.valueOf(new BigDecimal(strReplace2).multiply(new BigDecimal(strReplace3)).doubleValue());
                } else if (cCharAt == '+') {
                    strValueOf = String.valueOf(new BigDecimal(strReplace2).add(new BigDecimal(strReplace3)).doubleValue());
                } else if (cCharAt != '-') {
                    strValueOf = cCharAt != '/' ? "" : String.valueOf(new BigDecimal(strReplace2).divide(new BigDecimal(strReplace3), 16, 4).doubleValue());
                } else {
                    strValueOf = String.valueOf(new BigDecimal(strReplace2).subtract(new BigDecimal(strReplace3)).doubleValue());
                }
                stack2.push(strValueOf);
            } else {
                stack2.push(str3.replace("~", "-"));
            }
        }
        return new BigDecimal(com.cxincx.jz.core.util.d.C((String) stack2.pop())).setScale(2, RoundingMode.HALF_UP).doubleValue();
    }

    public static long g(ArrayList arrayList, int i10) throws ZipException {
        if (arrayList == null) {
            throw new ZipException("file headers are null, cannot calculate number of entries on this disk");
        }
        Iterator it = arrayList.iterator();
        int i11 = 0;
        while (it.hasNext()) {
            if (((o9.e) it.next()).v == i10) {
                i11++;
            }
        }
        return i11;
    }

    public static String o(String str) {
        kotlin.reflect.w.t("AliyunpanHelper", "downloadString");
        String[] strArr = new String[1];
        CountDownLatch countDownLatch = new CountDownLatch(1);
        u().n(str, new o0.a(16, strArr, countDownLatch));
        try {
            countDownLatch.await();
        } catch (InterruptedException e2) {
            e2.printStackTrace();
        }
        if (TextUtils.isEmpty(strArr[0])) {
            return null;
        }
        try {
            File file = new File(strArr[0]);
            if (!file.exists()) {
                return null;
            }
            String strP = com.cxincx.jz.core.db.a.p(new FileInputStream(file));
            file.delete();
            return strP;
        } catch (Exception e5) {
            e5.printStackTrace();
            return null;
        }
    }

    public static String q() {
        return BaseApplication.f1092a.getSharedPreferences("jz_webdav", 0).getString("aliyunpan_drive_id", "");
    }

    public static b u() {
        if (f331f == null) {
            f331f = new b(11, false);
        }
        return f331f;
    }

    public static boolean w(char c) {
        return c == '+' || c == '-' || c == 215 || c == 247 || c == '*' || c == '/' || c == '(' || c == ')';
    }


    public o9.c D(RandomAccessFile randomAccessFile, b bVar, o9.g gVar) throws IOException {
        long length = randomAccessFile.length();
        if (length < 22) {
            throw new ZipException("Zip file size less than size of zip headers. Probably not a zip file.");
        }
        long length2 = length - 22;
        K(randomAccessFile, length2);
        byte[] bArr = (byte[]) ((b) this.c).c;
        randomAccessFile.readFully(bArr);
        if (G(bArr, 0) != HeaderSignature.END_OF_CENTRAL_DIRECTORY.getValue()) {
            length2 = randomAccessFile.length() - 22;
            long length3 = randomAccessFile.length() < 65536 ? randomAccessFile.length() : 65536L;
            while (true) {
                if (length3 <= 0 || length2 <= 0) {
                    throw new ZipException("Zip headers not found. Probably not a zip file");
                }
                length2--;
                K(randomAccessFile, length2);
                randomAccessFile.readFully(bArr);
                if (G(bArr, 0) == HeaderSignature.END_OF_CENTRAL_DIRECTORY.getValue()) {
                    break;
                }
                length3--;
            }
        }
        K(randomAccessFile, 4 + length2);
        o9.c cVar = new o9.c();
        byte[] bArr2 = (byte[]) bVar.f333b;
        randomAccessFile.readFully(bArr2);
        cVar.c = I(bArr2, 0);
        randomAccessFile.readFully(bArr2);
        cVar.d = I(bArr2, 0);
        randomAccessFile.readFully(bArr2);
        cVar.f7984e = I(bArr2, 0);
        randomAccessFile.readFully(bArr2);
        cVar.f7985f = I(bArr2, 0);
        byte[] bArr3 = (byte[]) bVar.c;
        randomAccessFile.readFully(bArr3);
        G(bArr3, 0);
        cVar.f7986h = length2;
        byte[] bArr4 = (byte[]) this.d;
        randomAccessFile.readFully(bArr4);
        cVar.g = bVar.H(bArr4, 0);
        randomAccessFile.readFully(bArr2);
        int I = I(bArr2, 0);
        String strC = null;
        if (I > 0) {
            try {
                byte[] bArr5 = new byte[I];
                randomAccessFile.readFully(bArr5);
                strC = new String(bArr5, java.nio.charset.StandardCharsets.UTF_8);
            } catch (IOException unused) {
            }
        }
        if (strC != null) {
            cVar.f7987i = strC;
        }
        ((o9.k) this.f333b).f8008f = cVar.c > 0;
        return cVar;
    }

    public int F(InputStream inputStream) throws ZipException {
        byte[] bArr = (byte[]) this.c;
        try {
            int read = 0;
            while (read < 4) {
                int r = inputStream.read(bArr, read, 4 - read);
                if (r < 0) break;
                read += r;
            }
        } catch (IOException e2) {
            throw new ZipException(e2);
        }
        return G(bArr, 0);
    }

    public long H(byte[] bArr, int i10) {
        int length = bArr.length - i10;
        byte[] bArr2 = (byte[]) this.d;
        if (length < 8) {
            Arrays.fill(bArr2, (byte) 0);
        }
        System.arraycopy(bArr, i10, bArr2, 0, Math.min(bArr.length - i10, 8));
        return (((((((((((((((long) (bArr2[7] & 255)) << 8) | ((long) (bArr2[6] & 255))) << 8) | ((long) (bArr2[5] & 255))) << 8) | ((long) (bArr2[4] & 255))) << 8) | ((long) (bArr2[3] & 255))) << 8) | ((long) (bArr2[2] & 255))) << 8) | ((long) (bArr2[1] & 255))) << 8) | ((long) (bArr2[0] & 255));
    }



    public String j(final String str, final String str2) {
        kotlin.reflect.w.t("AliyunpanHelper", "createDir ".concat(str2));
        final String driveId = q();
        com.alicloud.databox.opensdk.j jVar = ((com.alicloud.databox.opensdk.e) this.f333b).d(new com.alicloud.databox.opensdk.h() {
            @Override
            public Map a() {
                java.util.HashMap m = new java.util.HashMap();
                m.put("drive_id", driveId);
                m.put("parent_file_id", str);
                m.put("name", str2);
                m.put("type", "folder");
                m.put("check_name_mode", "refuse");
                return m;
            }
            @Override
            public String d() {
                return "adrive/v1.0/openFile/create";
            }
        }).f548b;
        kotlin.reflect.w.I("AliyunpanHelper", jVar.c());
        return jVar.b().optString("file_id");
    }

    public void N(com.cxincx.jz.setting.backup.aliyun.AliyunpanUploadInfo aliyunpanUploadInfo, File file, boolean z4) throws IOException {
        if (aliyunpanUploadInfo == null || k0.a.B(aliyunpanUploadInfo.part_info_list)) {
            kotlin.reflect.w.x("get upload info failure");
            return;
        }
        String strQ = q();
        int length = (int) file.length();
        byte[] bArr = new byte[length];
        java.io.RandomAccessFile randomAccessFile = new java.io.RandomAccessFile(file, "r");
        try {
            randomAccessFile.readFully(bArr, 0, length);
        } finally {
            randomAccessFile.close();
        }
        okhttp3.Request req = new okhttp3.Request.Builder()
                .url(aliyunpanUploadInfo.part_info_list.get(0).upload_url)
                .header("Content-Length", String.valueOf(length))
                .put(okhttp3.RequestBody.create(bArr, null))
                .build();
        okhttp3.Response resp = new okhttp3.OkHttpClient().newCall(req).execute();
        boolean ok = resp.isSuccessful();
        resp.close();
        if (!ok) {
            kotlin.reflect.w.L("AliyunpanHelper", "upload failure");
            return;
        }
        kotlin.reflect.w.I("AliyunpanHelper", ((com.alicloud.databox.opensdk.e) this.f333b).d(new w0.d(strQ, aliyunpanUploadInfo.file_id, aliyunpanUploadInfo.upload_id, 4)).f548b.c());
        if (z4) {
            kotlin.reflect.w.t("AliyunpanHelper", "delete file:" + file.getPath());
            com.cxincx.jz.core.state.l.f(file);
        }
    }

    public void P(String str, String str2) {
        kotlin.reflect.w.t("AliyunpanHelper", "uploadString");
        try {
            O(k(j("root", "记账备份"), str, "记账备份/".concat(str)), str2);
            kotlin.reflect.w.t("AliyunpanHelper", "upload success");
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }


    public void S(OutputStream outputStream, int i10) throws IOException {
        byte[] bArr = (byte[]) this.c;
        T(bArr, i10);
        outputStream.write(bArr);
    }

    public void U(OutputStream outputStream, long j3) throws IOException {
        byte[] bArr = (byte[]) this.d;
        V(bArr, j3);
        outputStream.write(bArr);
    }

    public void W(o9.e eVar, ByteArrayOutputStream byteArrayOutputStream) throws IOException {
        byte[] bArr;
        List list = eVar.f7982s;
        if (list == null || list.size() == 0) {
            return;
        }
        for (Object _o : eVar.f7982s) {
            d dVar = (d) _o;
            if (dVar.c != HeaderSignature.AES_EXTRA_DATA_RECORD.getValue() && dVar.c != HeaderSignature.ZIP64_EXTRA_FIELD_SIGNATURE.getValue()) {
                int i10 = (int) dVar.c;
                b bVar = (b) this.f333b;
                bVar.X(byteArrayOutputStream, i10);
                bVar.X(byteArrayOutputStream, dVar.d);
                if (dVar.d > 0 && (bArr = dVar.f7988e) != null) {
                    byteArrayOutputStream.write(bArr);
                }
            }
        }
    }

    public void X(ByteArrayOutputStream byteArrayOutputStream, int i10) throws IOException {
        byte[] bArr = (byte[]) this.f333b;
        bArr[1] = (byte) (i10 >>> 8);
        bArr[0] = (byte) (i10 & 255);
        byteArrayOutputStream.write(bArr);
    }

    public Map a() {
        return z.k(new Pair("drive_id", (String) this.f333b), new Pair(FontsContractCompat.Columns.FILE_ID, (String) this.c), new Pair("expire_sec", (Integer) this.d));
    }
    public String d() {
        return "adrive/v1.0/openFile/getDownloadUrl";
    }

    public boolean e(XXBaseActivity xXBaseActivity) {
        com.alicloud.databox.opensdk.auth.b bVar;
        i4.d dVar = new i4.d();
        if (!dVar.a() || !"ali".equals(dVar.f()) || ((bVar = ((com.alicloud.databox.opensdk.auth.a) this.c).c) != null && bVar.f501a.length() > 0 && System.currentTimeMillis() < bVar.c)) {
            return true;
        }
        com.cxincx.jz.core.state.d.A(Boolean.TRUE, "backup_tip_ali_invalid");
        dVar.b();
        try {
            Toast.makeText(BaseApplication.f1092a, com.cxincx.jz.R.string.backup_aliyunpan_reset, 1).show();
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        BackupLoginActivity.startForAliyunpanToken(xXBaseActivity);
        return false;
    }
    public int getPaddingEnd() {
        return ((ExtendedFloatingActionButton) this.d).getPaddingEnd();
    }
    public int getPaddingStart() {
        return ((ExtendedFloatingActionButton) this.d).getPaddingStart();
    }
    public ViewGroup.LayoutParams h() {
        return new ViewGroup.LayoutParams(-2, -2);
    }
    public void i(Object obj) {
        Long l7 = ((i4.a) this.c).g;
        com.cxincx.jz.setting.backup.backend.a aVar = (com.cxincx.jz.setting.backup.backend.a) this.d;
        aVar.getClass();
        XXBaseActivity xXBaseActivity = (XXBaseActivity) this.f333b;
        com.cxincx.jz.core.util.i.t(new com.cxincx.jz.setting.backup.backend.h(xXBaseActivity, 0));
        new com.cxincx.jz.setting.backup.backend.i(aVar, (String) obj, xXBaseActivity, l7).f(new Void[0]);
    }




    public void m(final String str) {
        kotlin.reflect.w.t("AliyunpanHelper", "deleteFile " + str);
        try {
            final String driveId = q();
            ((com.alicloud.databox.opensdk.e) this.f333b).d(new com.alicloud.databox.opensdk.h() {
                @Override
                public Map a() {
                    java.util.HashMap m = new java.util.HashMap();
                    m.put("drive_id", driveId);
                    m.put("file_id", str);
                    return m;
                }
                @Override
                public String d() {
                    return "adrive/v1.0/openFile/delete";
                }
            });
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public void n(final String fileId, v2.b bVar) {
        kotlin.reflect.w.t("AliyunpanHelper", "downloadFile");
        com.alicloud.databox.opensdk.e eVar = (com.alicloud.databox.opensdk.e) this.f333b;
        final String driveId = q();
        final e4.e eVar2 = new e4.e(bVar, 0);
        e4.e eVar3 = new e4.e(bVar, 1);
        eVar.getClass();
        kotlin.jvm.internal.k.e(driveId, "driveId");
        kotlin.jvm.internal.k.e(fileId, "fileId");
        final com.alicloud.databox.opensdk.io.e eVar4 = (com.alicloud.databox.opensdk.io.e) eVar.c.getValue();
        if (eVar4 == null) {
            eVar3.accept(new AliyunpanException(AliyunpanException.CODE_DOWNLOAD_ERROR, "downloader is null, must be config download folder"));
            return;
        }
        final com.alicloud.databox.opensdk.d dVar = new com.alicloud.databox.opensdk.d(1, eVar4, eVar3);
        if (driveId.length() == 0 || fileId.length() == 0) {
            dVar.accept(new AliyunpanException(AliyunpanException.CODE_DOWNLOAD_ERROR, "driveId or fileId is empty"));
            return;
        }
        Enumeration enumerationKeys = ((ConcurrentHashMap) eVar4.c).keys();
        kotlin.jvm.internal.k.d(enumerationKeys, "runningTaskMap.keys()");
        while (enumerationKeys.hasMoreElements()) {
            com.alicloud.databox.opensdk.io.d dVar2 = (com.alicloud.databox.opensdk.io.d) enumerationKeys.nextElement();
            if (driveId.equals(dVar2.d) && fileId.equals(dVar2.f526e)) {
                final com.alicloud.databox.opensdk.io.d taskRef = dVar2;
                ((Handler) eVar4.f45b).post(new Runnable() {
                    @Override
                    public void run() {
                        eVar2.accept(taskRef);
                    }
                });
                return;
            }
        }
        ((com.alicloud.databox.opensdk.e) eVar4.f44a).c(new g1.a(1, driveId, fileId), new com.alicloud.databox.opensdk.i() { // from class: com.alicloud.databox.opensdk.io.a
            public final void accept(Object obj) {
                com.alicloud.databox.opensdk.d dVar3 = dVar;
                com.alicloud.databox.opensdk.io.e eVar5 = eVar4;
                String str = driveId;
                String fileId2 = fileId;
                kotlin.jvm.internal.k.e(fileId2, "$fileId");
                final e4.e eVar6 = eVar2;
                JSONObject jSONObjectB = ((com.alicloud.databox.opensdk.k) obj).f548b.b();
                String fileParentFileId = jSONObjectB.optString("parent_file_id");
                long jOptLong = jSONObjectB.optLong("size");
                String fileName = jSONObjectB.optString("name");
                String strOptString = jSONObjectB.optString("type");
                String fileContentHash = jSONObjectB.optString("content_hash");
                if (!"file".equals(strOptString)) {
                    dVar3.accept(new AliyunpanException(AliyunpanException.CODE_DOWNLOAD_ERROR, "no support download type"));
                    return;
                }
                if (jOptLong <= 0) {
                    dVar3.accept(new AliyunpanException(AliyunpanException.CODE_DOWNLOAD_ERROR, "file size is 0"));
                    return;
                }
                kotlin.jvm.internal.k.d(fileName, "fileName");
                if (fileName.length() == 0) {
                    dVar3.accept(new AliyunpanException(AliyunpanException.CODE_DOWNLOAD_ERROR, "file name is empty"));
                    return;
                }
                int downloadUrlExpireSec = eVar5.f533e.getDownloadUrlExpireSec();
                kotlin.jvm.internal.k.d(fileParentFileId, "fileParentFileId");
                kotlin.jvm.internal.k.d(fileContentHash, "fileContentHash");
                final com.alicloud.databox.opensdk.io.d newTask = new com.alicloud.databox.opensdk.io.d(eVar5, str, fileId2, fileParentFileId, downloadUrlExpireSec, fileContentHash, fileName, jOptLong);
                ((Handler) eVar5.f45b).post(new Runnable() {
                    @Override
                    public void run() {
                        eVar6.accept(newTask);
                    }
                });
            }
        }, dVar);
    }

    public String r(final String str) {
        final String driveId = q();
        final String filePath = "/" + str;
        com.alicloud.databox.opensdk.j jVar = ((com.alicloud.databox.opensdk.e) this.f333b).d(new com.alicloud.databox.opensdk.h() {
            @Override
            public Map a() {
                java.util.HashMap m = new java.util.HashMap();
                m.put("drive_id", driveId);
                m.put("file_path", filePath);
                return m;
            }
            @Override
            public String d() {
                return "adrive/v1.0/openFile/get_by_path";
            }
        }).f548b;
        kotlin.reflect.w.I("AliyunpanHelper", jVar.c());
        return jVar.b().optString("file_id");
    }

    public ArrayList s(String str) {
        ArrayList arrayList = new ArrayList();
        String strQ = q();
        String[] strArr = {null};
        while (true) {
            String str2 = str;
            com.bumptech.glide.c.i(new com.cxincx.jz.core.db.l(this, strQ, strArr, str2, arrayList), 260);
            if (TextUtils.isEmpty(strArr[0])) {
                kotlin.reflect.w.t("AliyunpanHelper", "getFileListAll:" + arrayList.size());
                return arrayList;
            }
            str = str2;
        }
    }


    public String toString() {
        switch (this.f332a) {
            case 10:
                return String.format("<UrlConnectionConfigure url=%s headers=%s>", (String) this.f333b, (Map) this.d);
            default:
                return super.toString();
        }
    }

    public r7.a v() {
        if (((r7.a) this.f333b) == null) {
            this.f333b = new r7.a();
        }
        return (r7.a) this.f333b;
    }

    public ArrayList z(byte[] bArr, int i10) {
        ArrayList arrayList = new ArrayList();
        int i11 = 0;
        while (i11 < i10) {
            d dVar = new d();
            dVar.c = I(bArr, i11);
            int I = I(bArr, i11 + 2);
            dVar.d = I;
            int i12 = i11 + 4;
            if (I > 0) {
                byte[] bArr2 = new byte[I];
                System.arraycopy(bArr, i12, bArr2, 0, I);
                dVar.f7988e = bArr2;
            }
            i11 = i12 + I;
            arrayList.add(dVar);
        }
        if (arrayList.size() > 0) {
            return arrayList;
        }
        return null;
    }

    public com.cxincx.jz.setting.backup.aliyun.AliyunpanUploadInfo k(final String str, final String str2, String str3) {
        if (str3 != null) {
            try {
                String strR = u().r(str3);
                if (!TextUtils.isEmpty(strR)) {
                    u().m(strR);
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
        final String driveId = q();
        com.alicloud.databox.opensdk.j jVar = ((com.alicloud.databox.opensdk.e) this.f333b).d(new com.alicloud.databox.opensdk.h() {
            @Override
            public Map a() {
                java.util.HashMap m = new java.util.HashMap();
                m.put("drive_id", driveId);
                m.put("parent_file_id", str);
                m.put("name", str2);
                m.put("type", "file");
                m.put("check_name_mode", "refuse");
                return m;
            }
            @Override
            public String d() {
                return "adrive/v1.0/openFile/create";
            }
        }).f548b;
        kotlin.reflect.w.I("AliyunpanHelper", jVar.c());
        return (com.cxincx.jz.setting.backup.aliyun.AliyunpanUploadInfo) com.cxincx.jz.utils.a.b(com.cxincx.jz.setting.backup.aliyun.AliyunpanUploadInfo.class, jVar.c());
    }

    public void O(com.cxincx.jz.setting.backup.aliyun.AliyunpanUploadInfo aliyunpanUploadInfo, String str) throws IOException {
        if (aliyunpanUploadInfo == null || k0.a.B(aliyunpanUploadInfo.part_info_list)) {
            kotlin.reflect.w.x("get upload info failure");
            return;
        }
        String strQ = q();
        byte[] bytes = str.getBytes();
        okhttp3.Request req = new okhttp3.Request.Builder()
                .url(aliyunpanUploadInfo.part_info_list.get(0).upload_url)
                .header("Content-Length", String.valueOf(bytes.length))
                .put(okhttp3.RequestBody.create(bytes, null))
                .build();
        okhttp3.Response resp = new okhttp3.OkHttpClient().newCall(req).execute();
        boolean ok = resp.isSuccessful();
        resp.close();
        if (ok) {
            kotlin.reflect.w.I("AliyunpanHelper", ((com.alicloud.databox.opensdk.e) this.f333b).d(new w0.d(strQ, aliyunpanUploadInfo.file_id, aliyunpanUploadInfo.upload_id, 4)).f548b.c());
        } else {
            kotlin.reflect.w.L("AliyunpanHelper", "upload failure");
        }
    }
}
