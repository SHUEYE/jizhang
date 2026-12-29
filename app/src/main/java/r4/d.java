package r4;

import android.text.TextUtils;
import com.cxincx.jz.core.db.q;
import com.cxincx.jz.entity.DetailEntity;
import com.cxincx.jz.entity.ItemTypeEntity;

/* JADX INFO: loaded from: classes3.dex */
public final class d extends s4.a {
    public int A;
    public int B;
    public int C;
    public int D;
    public int E;
    public int F;
    public int G;
    public int H;
    public int I;
    public int J;
    public int K;
    public int L;
    public int M;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f8881h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f8882i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f8883j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f8884k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f8885l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f8886m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f8887n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f8888o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f8889p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f8890q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f8891r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f8892s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f8893t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f8894u;
    public int v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public int f8895w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public int f8896x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public int f8897y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public int f8898z;

    public static int s(String str) {
        if ("支出".equals(str)) {
            return 0;
        }
        if ("收入".equals(str)) {
            return 1;
        }
        if ("转账".equals(str)) {
            return 2;
        }
        return ("借入借出".equals(str) || "收款还款".equals(str)) ? 3 : -1;
    }
    public final int g() {
        return 6;
    }
    public final boolean i(String[] strArr) {
        return strArr.length >= 6;
    }
    public final t4.b j(int i10, String[] strArr) {
        t4.b bVar = new t4.b();
        if (i10 == 0) {
            bVar.c = strArr[this.f8884k];
            return bVar;
        }
        if (i10 == 1) {
            bVar.c = strArr[this.f8892s];
            return bVar;
        }
        if (i10 == 2) {
            bVar.c = strArr[this.f8898z];
            bVar.d = strArr[this.A];
            return bVar;
        }
        if (i10 == 3) {
            if ("借入借出".equals(strArr[0])) {
                if ("借入".equals(strArr[this.G])) {
                    bVar.c = strArr[this.E];
                    bVar.d = strArr[this.F];
                    bVar.f9034a = true;
                    return bVar;
                }
                if ("借出".equals(strArr[this.G])) {
                    bVar.d = strArr[this.E];
                    bVar.c = strArr[this.F];
                    bVar.f9035b = true;
                    return bVar;
                }
            } else {
                if ("收款".equals(strArr[this.M])) {
                    bVar.c = strArr[this.K];
                    bVar.d = strArr[this.L];
                    bVar.f9034a = true;
                    return bVar;
                }
                if ("还款".equals(strArr[this.M])) {
                    bVar.d = strArr[this.K];
                    bVar.c = strArr[this.L];
                    bVar.f9035b = true;
                }
            }
        }
        return bVar;
    }
    public final DetailEntity k(int i10, String[] strArr, DetailEntity detailEntity) {
        if (i10 == 0) {
            detailEntity.time = s4.a.o(strArr[this.f8881h]);
            detailEntity.remark = strArr[this.f8883j];
            s4.a.r(detailEntity, strArr[this.f8882i]);
            if (!TextUtils.isEmpty(strArr[this.f8887n])) {
                s4.a.a(detailEntity, strArr[this.f8887n], "，");
            }
            if (!TextUtils.isEmpty(strArr[this.f8888o])) {
                s4.a.b(detailEntity, strArr[this.f8888o]);
                return detailEntity;
            }
        } else {
            if (i10 == 1) {
                detailEntity.time = s4.a.o(strArr[this.f8889p]);
                detailEntity.remark = strArr[this.f8891r];
                s4.a.r(detailEntity, strArr[this.f8890q]);
                if (!TextUtils.isEmpty(strArr[this.f8894u])) {
                    String[] strArrSplit = strArr[this.f8894u].split("，");
                    int length = strArrSplit.length;
                    for (int i11 = 0; i11 < length; i11++) {
                        String str = strArrSplit[i11];
                        strArrSplit[i11] = str.substring(0, str.indexOf("："));
                    }
                    if (strArrSplit.length > 0) {
                        for (String str2 : strArrSplit) {
                            detailEntity.members.add(q.y(s4.a.f8964e, str2));
                        }
                    }
                }
                if (!TextUtils.isEmpty(strArr[this.v])) {
                    s4.a.b(detailEntity, strArr[this.v]);
                    return detailEntity;
                }
            } else {
                if (i10 == 2) {
                    detailEntity.time = s4.a.o(strArr[this.f8895w]);
                    detailEntity.remark = strArr[this.f8897y];
                    s4.a.r(detailEntity, strArr[this.f8896x]);
                    return detailEntity;
                }
                if (i10 == 3) {
                    if ("借入借出".equals(strArr[0])) {
                        detailEntity.time = s4.a.o(strArr[this.B]);
                        detailEntity.remark = strArr[this.D];
                        s4.a.r(detailEntity, strArr[this.C]);
                        return detailEntity;
                    }
                    detailEntity.time = s4.a.o(strArr[this.H]);
                    detailEntity.remark = strArr[this.J];
                    s4.a.r(detailEntity, strArr[this.I]);
                }
            }
        }
        return detailEntity;
    }
    public final int m(String[] strArr) {
        return s(strArr[0]);
    }
    public final o0.a n(int i10, String[] strArr) {
        if (i10 == 0) {
            String str = strArr[this.f8886m];
            return new o0.a(20, str, e(i10, strArr[this.f8885l], str));
        }
        if (i10 == 1) {
            String str2 = strArr[this.f8893t];
            return new o0.a(20, str2, e(i10, strArr[0], str2));
        }
        if (i10 == 2) {
            ItemTypeEntity itemTypeEntityE = e(i10, strArr[0], "账户互转");
            return new o0.a(20, "账户互转", itemTypeEntityE);
        }
        if (i10 != 3) {
            return null;
        }
        if ("借入借出".equals(strArr[0])) {
            String str3 = strArr[this.G];
            return new o0.a(20, str3, e(i10, "借贷", str3));
        }
        String str4 = strArr[this.M];
        return new o0.a(20, str4, e(i10, "借贷", str4));
    }
    public final boolean p(String[] strArr) {
        if ("支出".equals(strArr[0])) {
            if (s4.a.h("消费日期", strArr)) {
                this.f8881h = 1;
                this.f8882i = s4.a.f("消费金额", 4, strArr);
                this.f8883j = s4.a.f("备注", 11, strArr);
                this.f8884k = s4.a.f("账户", 6, strArr);
                this.f8885l = s4.a.f("支出大类", 2, strArr);
                this.f8886m = s4.a.f("支出小类", 3, strArr);
                this.f8887n = s4.a.f("成员金额", 10, strArr);
                this.f8888o = s4.a.f("商家", 8, strArr);
                return true;
            }
        } else if ("收入".equals(strArr[0])) {
            if (s4.a.h("收入日期", strArr)) {
                this.f8889p = 1;
                this.f8890q = s4.a.f("收入金额", 3, strArr);
                this.f8891r = s4.a.f("备注", 9, strArr);
                this.f8892s = s4.a.f("账户", 5, strArr);
                this.f8893t = s4.a.f("收入大类", 2, strArr);
                this.f8894u = s4.a.f("成员金额", 8, strArr);
                this.v = s4.a.f("付款方", 7, strArr);
                return true;
            }
        } else {
            if (!"转账".equals(strArr[0])) {
                if ("借入借出".equals(strArr[0])) {
                    if (!s4.a.h("借贷时间", strArr)) {
                        return false;
                    }
                    this.B = 1;
                    this.C = s4.a.f("金额", 3, strArr);
                    this.D = s4.a.f("备注", 6, strArr);
                    this.E = s4.a.f("借贷账户", 4, strArr);
                    this.F = s4.a.f("账户", 5, strArr);
                    this.G = s4.a.f("借贷类型", 2, strArr);
                    return true;
                }
                if (!"收款还款".equals(strArr[0]) || !s4.a.h("借贷时间", strArr)) {
                    return false;
                }
                this.H = 1;
                this.I = s4.a.f("金额", 5, strArr);
                this.J = s4.a.f("备注", 7, strArr);
                this.K = s4.a.f("借贷账户", 3, strArr);
                this.L = s4.a.f("账户", 4, strArr);
                this.M = s4.a.f("借贷类型", 2, strArr);
                return true;
            }
            if (s4.a.h("转账时间", strArr)) {
                this.f8895w = 1;
                this.f8896x = s4.a.f("转出金额", 3, strArr);
                this.f8897y = s4.a.f("备注", 8, strArr);
                this.f8898z = s4.a.f("转出账户", 2, strArr);
                this.A = s4.a.f("转入账户", 5, strArr);
                return true;
            }
        }
        return false;
    }
}
