package com.ledger.jz.core.util;

import com.ledger.jz.entity.j0;
import com.ledger.jz.setting.export.p;
import java.util.Date;

/* JADX INFO: loaded from: classes3.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8648a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f8649b;

    public /* synthetic */ e(int i10, Object obj) {
        this.f8648a = i10;
        this.f8649b = obj;
    }

    public final void a(int i10, String str, String str2) {
        int i11;
        String str3;
        String strReplaceAll = str2;
        switch (this.f8648a) {
            case 0:
                j7.e eVar = (j7.e) this.f8649b;
                eVar.getClass();
                strReplaceAll.getClass();
                boolean z4 = true;
                boolean z7 = str == null || str.length() == 0;
                String strN = eVar.d;
                if (!z7 && !com.ledger.jz.core.db.a.e(strN, str)) {
                    strN = androidx.appcompat.app.f.n(strN, "-", str);
                }
                j0 j0Var = eVar.c;
                j0Var.j(i10, strN, "┌────────────────────────────────────────────────────────────────────────────────────────────────────────────────");
                StackTraceElement[] stackTrace = Thread.currentThread().getStackTrace();
                if (eVar.f6681b) {
                    String str4 = "│ Thread: " + Thread.currentThread().getName();
                    str4.getClass();
                    j0Var.j(i10, strN, str4);
                    j0Var.j(i10, strN, "├┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄");
                }
                stackTrace.getClass();
                int i12 = 5;
                while (true) {
                    i11 = -1;
                    if (i12 < stackTrace.length) {
                        String className = stackTrace[i12].getClassName();
                        if (className.equals(j7.d.class.getName()) || className.equals(j7.c.class.getName())) {
                            i12++;
                        } else {
                            i11 = (-1) + i12;
                            break;
                        }
                    } else {
                        break;
                    }
                }
                int i13 = eVar.f6680a;
                int length = i13 + i11 > stackTrace.length ? (stackTrace.length - i11) - 1 : i13;
                String str5 = "";
                while (length > 0) {
                    int i14 = length + i11;
                    if (i14 < stackTrace.length) {
                        StringBuilder sb = new StringBuilder("│ ");
                        sb.append(str5);
                        String className2 = stackTrace[i14].getClassName();
                        className2.getClass();
                        sb.append(className2.substring(className2.lastIndexOf(".") + 1));
                        sb.append(".");
                        sb.append(stackTrace[i14].getMethodName());
                        sb.append("  (");
                        sb.append(stackTrace[i14].getFileName());
                        sb.append(":");
                        sb.append(stackTrace[i14].getLineNumber());
                        sb.append(")");
                        String string = sb.toString();
                        string.getClass();
                        j0Var.j(i10, strN, string);
                        str5 = str5 + "   ";
                    }
                    length--;
                    z4 = z4;
                }
                byte[] bytes = strReplaceAll.getBytes();
                int length2 = bytes.length;
                if (length2 <= 4000) {
                    if (i13 > 0) {
                        j0Var.j(i10, strN, "├┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄");
                    }
                    eVar.a(i10, strN, strReplaceAll);
                    j0Var.j(i10, strN, "└────────────────────────────────────────────────────────────────────────────────────────────────────────────────");
                } else {
                    if (i13 > 0) {
                        j0Var.j(i10, strN, "├┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄");
                    }
                    for (int i15 = 0; i15 < length2; i15 += 4000) {
                        eVar.a(i10, strN, new String(bytes, i15, Math.min(length2 - i15, 4000)));
                    }
                    j0Var.j(i10, strN, "└────────────────────────────────────────────────────────────────────────────────────────────────────────────────");
                }
                break;
            default:
                j7.a aVar = (j7.a) this.f8649b;
                aVar.getClass();
                strReplaceAll.getClass();
                boolean z10 = str == null || str.length() == 0;
                String strN2 = aVar.d;
                if (!z10 && !com.ledger.jz.core.db.a.e(strN2, str)) {
                    strN2 = androidx.appcompat.app.f.n(strN2, "-", str);
                }
                long jCurrentTimeMillis = System.currentTimeMillis();
                Date date = aVar.f6673a;
                date.setTime(jCurrentTimeMillis);
                StringBuilder sb2 = new StringBuilder();
                sb2.append(Long.toString(date.getTime()));
                sb2.append(",");
                sb2.append(aVar.f6674b.format(date));
                sb2.append(",");
                switch (i10) {
                    case 2:
                        str3 = "VERBOSE";
                        break;
                    case 3:
                        str3 = "DEBUG";
                        break;
                    case 4:
                        str3 = "INFO";
                        break;
                    case 5:
                        str3 = "WARN";
                        break;
                    case 6:
                        str3 = "ERROR";
                        break;
                    case 7:
                        str3 = "ASSERT";
                        break;
                    default:
                        str3 = "UNKNOWN";
                        break;
                }
                sb2.append(str3);
                sb2.append(",");
                sb2.append(strN2);
                String str6 = j7.a.f6672e;
                if (strReplaceAll.contains(str6)) {
                    strReplaceAll = strReplaceAll.replaceAll(str6, " <br> ");
                }
                sb2.append(",");
                sb2.append(strReplaceAll);
                sb2.append(str6);
                p pVar = aVar.c;
                String string2 = sb2.toString();
                pVar.getClass();
                string2.getClass();
                j7.b bVar = (j7.b) pVar.f2265b;
                bVar.sendMessage(bVar.obtainMessage(i10, string2));
                break;
        }
    }
}
