package r4;

import android.text.TextUtils;
import com.ledger.jz.entity.CurrencyEntity;
import com.ledger.jz.entity.DetailEntity;
import com.ledger.jz.setting.cycle.m;
import java.util.Date;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final class b extends s4.a {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f8861h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f8862i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f8863j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f8864k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f8865l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f8866m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f8867n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f8868o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f8869p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f8870q;
    public final int g() {
        return 16;
    }
    public final boolean i(String[] strArr) {
        return strArr.length >= 16 && strArr[0].contains("类型");
    }
    public final t4.b j(int i10, String[] strArr) {
        t4.b bVar = new t4.b();
        if (i10 == 0 || i10 == 1) {
            bVar.c = strArr[this.f8866m];
        } else if (i10 == 2) {
            bVar.c = strArr[this.f8867n];
            bVar.d = strArr[this.f8868o];
        } else if (i10 == 3) {
            if ("借入".equals(strArr[this.f8869p])) {
                bVar.c = strArr[this.f8867n];
                bVar.d = strArr[this.f8868o];
                bVar.f9034a = true;
            } else if ("借出".equals(strArr[this.f8869p])) {
                bVar.c = strArr[this.f8867n];
                bVar.d = strArr[this.f8868o];
                bVar.f9035b = true;
            } else if ("收款".equals(strArr[this.f8869p])) {
                bVar.c = strArr[this.f8867n];
                bVar.d = strArr[this.f8868o];
                bVar.f9034a = true;
            } else if ("还款".equals(strArr[this.f8869p])) {
                bVar.c = strArr[this.f8867n];
                bVar.d = strArr[this.f8868o];
                bVar.f9035b = true;
            }
        }
        bVar.a(i10);
        return bVar;
    }
    public final DetailEntity k(int i10, String[] strArr, DetailEntity detailEntity) {
        String str;
        detailEntity.time = new Date(m.l(0L, strArr[this.f8861h]));
        detailEntity.remark = strArr[this.f8862i];
        if (!TextUtils.isEmpty(strArr[this.f8863j])) {
            s4.a.b(detailEntity, strArr[this.f8863j]);
        }
        double dC = com.ledger.jz.core.util.d.C(com.ledger.jz.core.util.d.i(strArr[this.f8864k]));
        if (detailEntity.detailType == 0 && (str = strArr[this.f8864k]) != null && !str.contains("-")) {
            detailEntity.detailType = 1;
        }
        if (!TextUtils.isEmpty(strArr[this.f8865l]) && !"CNY".equals(strArr[this.f8865l])) {
            for (Map.Entry entry : ((Map<?, ?>) com.ledger.jz.setting.currency.c.f()).entrySet()) {
                if (((CurrencyEntity) entry.getValue()).code.equals(strArr[this.f8865l])) {
                    detailEntity.C(dC, ((Integer) entry.getKey()).intValue());
                    return detailEntity;
                }
            }
        }
        detailEntity.C(Math.abs(dC), 0);
        return detailEntity;
    }
    public final int m(String[] strArr) {
        if ("支出".equals(strArr[0])) {
            return 0;
        }
        if ("收入".equals(strArr[0])) {
            return 1;
        }
        if ("转账".equals(strArr[0])) {
            return ("借入".equals(strArr[this.f8869p]) || "借出".equals(strArr[this.f8869p]) || "收款".equals(strArr[this.f8869p]) || "还款".equals(strArr[this.f8869p])) ? 3 : 2;
        }
        return -1;
    }
    public final o0.a n(int i10, String[] strArr) {
        if (i10 == 0 && com.ledger.jz.core.util.d.C(strArr[this.f8864k]) > 0.0d) {
            return new o0.a(20, "其它", e(1, "收入", "其它"));
        }
        if (i10 == 0 || i10 == 1) {
            String str = TextUtils.isEmpty(strArr[this.f8870q]) ? strArr[this.f8869p] : strArr[this.f8870q];
            String str2 = strArr[this.f8869p];
            return new o0.a(20, str2, e(i10, str, str2));
        }
        if (i10 == 2) {
            String str3 = "信用卡还款".equals(strArr[this.f8869p]) ? "信用还款" : "账户互转";
            return new o0.a(20, str3, e(i10, "转账", str3));
        }
        if (i10 != 3) {
            return null;
        }
        String str4 = strArr[this.f8869p];
        return new o0.a(20, str4, e(i10, "借贷", str4));
    }
    public final boolean p(String[] strArr) {
        if (!strArr[0].contains("类型")) {
            return false;
        }
        this.f8861h = s4.a.f("日期", 12, strArr);
        this.f8862i = s4.a.f("备注", 15, strArr);
        this.f8863j = s4.a.f("商家", 10, strArr);
        this.f8864k = s4.a.f("金额", 2, strArr);
        this.f8865l = s4.a.f("货币", 1, strArr);
        this.f8866m = s4.a.f("账户", 7, strArr);
        this.f8867n = s4.a.f("付款", 8, strArr);
        this.f8868o = s4.a.f("收款", 9, strArr);
        this.f8869p = s4.a.f("分类", 5, strArr);
        this.f8870q = s4.a.f("父类", 6, strArr);
        return true;
    }
}
