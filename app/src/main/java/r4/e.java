package r4;

import android.text.TextUtils;
import com.ledger.jz.entity.DetailEntity;

/* JADX INFO: loaded from: classes3.dex */
public final class e extends s4.a {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f8899h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f8900i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f8901j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f8902k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f8903l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f8904m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f8905n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f8906o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f8907p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f8908q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f8909r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f8910s;
    public final int g() {
        return 10;
    }
    public final boolean i(String[] strArr) {
        return strArr.length >= 10 && "日期".equals(strArr[1]);
    }
    public final t4.b j(int i10, String[] strArr) {
        t4.b bVar = new t4.b();
        if (i10 == 0 || i10 == 1) {
            bVar.c = strArr[this.f8902k];
        } else if (i10 == 2) {
            if ("借入".equals(strArr[2]) || "收款".equals(strArr[2])) {
                bVar.c = strArr[this.f8910s];
                bVar.d = strArr[this.f8909r];
            } else {
                bVar.c = strArr[this.f8909r];
                bVar.d = strArr[this.f8910s];
            }
        }
        bVar.a(i10);
        return bVar;
    }
    public final DetailEntity k(int i10, String[] strArr, DetailEntity detailEntity) {
        if (i10 != 0 && i10 != 1) {
            detailEntity.time = s4.a.o(strArr[this.f8906o]);
            detailEntity.remark = strArr[this.f8908q];
            s4.a.r(detailEntity, strArr[this.f8907p]);
            return detailEntity;
        }
        detailEntity.time = s4.a.o(strArr[this.f8899h]);
        detailEntity.remark = strArr[this.f8901j];
        s4.a.r(detailEntity, strArr[this.f8900i]);
        if (!TextUtils.isEmpty(strArr[this.f8905n])) {
            s4.a.c(strArr[this.f8905n].split(", "), detailEntity);
        }
        return detailEntity;
    }
    public final int m(String[] strArr) {
        if ("支出".equals(strArr[2])) {
            return 0;
        }
        return "收入".equals(strArr[2]) ? 1 : 2;
    }
    public final o0.a n(int i10, String[] strArr) {
        if (i10 == 0 || i10 == 1) {
            String str = TextUtils.isEmpty(strArr[this.f8904m]) ? strArr[this.f8903l] : strArr[this.f8904m];
            return new o0.a(20, str, e(i10, strArr[4], str));
        }
        if (i10 == 2) {
            return new o0.a(20, "账户互转", e(i10, "转账", "账户互转"));
        }
        return null;
    }
    public final boolean p(String[] strArr) {
        if ("收支类型".equals(strArr[2])) {
            if (s4.a.h("日期", strArr)) {
                this.f8899h = 1;
                this.f8900i = s4.a.f("金额", 3, strArr);
                this.f8901j = s4.a.f("备注", 11, strArr);
                this.f8902k = s4.a.f("账户", 6, strArr);
                this.f8903l = s4.a.f("类别", 4, strArr);
                this.f8904m = s4.a.f("子类", 5, strArr);
                this.f8905n = s4.a.f("标签", 12, strArr);
                return true;
            }
        } else if ("转账".equals(strArr[0]) && s4.a.h("日期", strArr)) {
            this.f8906o = 1;
            this.f8907p = s4.a.f("金额", 5, strArr);
            this.f8908q = s4.a.f("备注", 7, strArr);
            this.f8909r = s4.a.f("转出账户", 3, strArr);
            this.f8910s = s4.a.f("转入账户", 4, strArr);
            return true;
        }
        return false;
    }
}
