package s4;

import com.ledger.base.activity.BaseApplication;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes3.dex */
public abstract class d {
    public static a a() {
        int i10 = a.d;
        if (i10 == 1) {
            return new r4.a(3);
        }
        if (i10 == 2) {
            return new r4.a(0);
        }
        if (i10 == 3) {
            return new r4.c(0);
        }
        if (i10 == 4) {
            return new r4.b();
        }
        switch (i10) {
            case 80:
                ArrayList arrayList = a.f8965f;
                return (arrayList == null || arrayList.isEmpty() || arrayList.get(0) == null || ((String[]) arrayList.get(0)).length <= 0 || !("Sheet0".equalsIgnoreCase(((String[]) arrayList.get(0))[0]) || r4.d.s(((String[]) arrayList.get(0))[0]) == -1)) ? new r4.d() : new r4.c(1);
            case 81:
                return new r4.e();
            case 82:
                return new r4.a(2);
            case 83:
                return new r4.a(4);
            default:
                return new r4.a(1);
        }
    }

    public static String b(int i10) {
        if (i10 == 1) {
            return BaseApplication.f1092a.getString(com.ledger.jz.R.string.import_wx);
        }
        if (i10 == 2) {
            return BaseApplication.f1092a.getString(com.ledger.jz.R.string.import_alipay);
        }
        if (i10 == 3) {
            return BaseApplication.f1092a.getResources().getStringArray(com.ledger.jz.R.array.import_other)[2];
        }
        if (i10 == 4) {
            return BaseApplication.f1092a.getResources().getStringArray(com.ledger.jz.R.array.import_other)[3];
        }
        switch (i10) {
            case 80:
                return BaseApplication.f1092a.getResources().getStringArray(com.ledger.jz.R.array.import_other)[0];
            case 81:
                return BaseApplication.f1092a.getResources().getStringArray(com.ledger.jz.R.array.import_other)[1];
            case 82:
                return BaseApplication.f1092a.getResources().getStringArray(com.ledger.jz.R.array.import_other)[4];
            case 83:
                return BaseApplication.f1092a.getString(com.ledger.jz.R.string.import_jz);
            default:
                return BaseApplication.f1092a.getString(com.ledger.jz.R.string.import_custom);
        }
    }

    public static boolean c(String str) {
        if (str != null) {
            return str.endsWith(".csv") || str.endsWith(".xlsx") || str.endsWith(".xls");
        }
        return false;
    }
}
