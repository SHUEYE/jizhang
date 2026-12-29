package r4;

import android.text.TextUtils;
import com.cxincx.jz.entity.DetailEntity;

/* JADX INFO: loaded from: classes3.dex */
public final class c extends s4.a {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f8871h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f8872i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f8873j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f8874k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f8875l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f8876m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f8877n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f8878o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f8879p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f8880q;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [s4.d.a():s4.a] */
    public /* synthetic */ c(int i10) {
        this.f8871h = i10;
    }
    public final int g() {
        switch (this.f8871h) {
            case 0:
                return 13;
            default:
                return 8;
        }
    }
    public final boolean i(String[] strArr) {
        switch (this.f8871h) {
            case 0:
                return strArr.length >= 13 && "时间".equals(strArr[1]);
            default:
                return strArr.length >= 8 && "日期时间".equals(strArr[1]);
        }
    }
    public final t4.b j(int i10, String[] strArr) {
        switch (this.f8871h) {
            case 0:
                t4.b bVar = new t4.b();
                if (i10 == 0 || i10 == 1) {
                    bVar.c = strArr[this.f8875l];
                } else if (i10 == 2) {
                    bVar.c = strArr[this.f8875l];
                    bVar.d = strArr[this.f8876m];
                }
                bVar.a(i10);
                return bVar;
            default:
                t4.b bVar2 = new t4.b();
                if (i10 == 0 || i10 == 1) {
                    bVar2.c = strArr[this.f8876m];
                } else if (i10 == 2) {
                    if (strArr[this.f8876m].contains("，") && strArr[this.f8876m].contains("：")) {
                        String[] strArrSplit = strArr[this.f8876m].split("，");
                        if (strArrSplit.length == 2) {
                            bVar2.c = strArrSplit[0].split("：")[0];
                            bVar2.d = strArrSplit[1].split("：")[0];
                        }
                    }
                } else if (i10 == 3 && strArr[this.f8877n].contains("，") && strArr[this.f8877n].contains("：")) {
                    String[] strArrSplit2 = strArr[this.f8877n].split("，");
                    if (strArrSplit2.length == 2) {
                        if ("借入".equals(strArr[this.f8878o]) || "收款".equals(strArr[this.f8878o])) {
                            bVar2.c = strArrSplit2[1].split("：")[0];
                            bVar2.d = strArr[this.f8876m];
                            bVar2.f9034a = true;
                        } else {
                            bVar2.c = strArr[this.f8876m];
                            bVar2.d = strArrSplit2[1].split("：")[0];
                            bVar2.f9035b = true;
                        }
                    }
                }
                return bVar2;
        }
    }
    public final DetailEntity k(int i10, String[] strArr, DetailEntity detailEntity) {
        switch (this.f8871h) {
            case 0:
                detailEntity.time = s4.a.o(strArr[this.f8872i]);
                detailEntity.remark = strArr[this.f8874k];
                s4.a.r(detailEntity, strArr[this.f8873j]);
                if ("报销".equals(strArr[this.f8878o])) {
                    if ("是".equals(strArr[this.f8879p])) {
                        detailEntity.bx = 2;
                    } else {
                        detailEntity.bx = 1;
                    }
                } else if ("报销记录".equals(strArr[this.f8878o])) {
                    detailEntity.bx = 2;
                }
                if (detailEntity.detailType == 0 && !TextUtils.isEmpty(strArr[this.f8880q])) {
                    detailEntity.preferentialAmount = com.cxincx.jz.core.util.d.B(strArr[this.f8880q]);
                }
                break;
            default:
                int i11 = this.f8873j;
                detailEntity.time = s4.a.o(strArr.length > i11 ? strArr[i11] : "");
                int i12 = this.f8875l;
                detailEntity.remark = strArr.length > i12 ? strArr[i12] : "";
                s4.a.r(detailEntity, strArr[this.f8874k]);
                int i13 = this.f8879p;
                if (!TextUtils.isEmpty(strArr.length > i13 ? strArr[i13] : "")) {
                    int i14 = this.f8879p;
                    s4.a.a(detailEntity, strArr.length > i14 ? strArr[i14] : "", "，");
                }
                int i15 = this.f8880q;
                if (!TextUtils.isEmpty(strArr.length > i15 ? strArr[i15] : "")) {
                    int i16 = this.f8880q;
                    s4.a.b(detailEntity, strArr.length > i16 ? strArr[i16] : "");
                }
                break;
        }
        return detailEntity;
    }
    public final int m(String[] strArr) {
        switch (this.f8871h) {
            case 0:
                if ("支出".equals(strArr[this.f8878o]) || "报销".equals(strArr[this.f8878o])) {
                    return 0;
                }
                if ("收入".equals(strArr[this.f8878o]) || "报销记录".equals(strArr[this.f8878o]) || "退款".equals(strArr[this.f8878o])) {
                    return 1;
                }
                return ("转账".equals(strArr[this.f8878o]) || "还款".equals(strArr[this.f8878o])) ? 2 : -1;
            default:
                if ("支出".equals(strArr[this.f8872i])) {
                    return 0;
                }
                if ("收入".equals(strArr[this.f8872i])) {
                    return 1;
                }
                if ("转账".equals(strArr[this.f8872i])) {
                    return 2;
                }
                return "借贷".equals(strArr[this.f8872i]) ? 3 : -1;
        }
    }
    public final o0.a n(int i10, String[] strArr) {
        o0.a aVar;
        o0.a aVar2;
        switch (this.f8871h) {
            case 0:
                if (i10 == 0) {
                    String str = strArr[this.f8877n];
                    return new o0.a(20, str, e(i10, "导入", str));
                }
                if (i10 != 1) {
                    if (i10 != 2) {
                        return null;
                    }
                    if ("还款".equals(strArr[this.f8878o])) {
                        aVar = new o0.a(20, "信用还款", e(i10, "转账", "信用还款"));
                    } else {
                        aVar = new o0.a(20, "账户互转", e(i10, "转账", "账户互转"));
                    }
                    return aVar;
                }
                if ("报销记录".equals(strArr[this.f8878o])) {
                    return new o0.a(20, "报销款", e(i10, "收入", "报销款"));
                }
                if ("退款".equals(strArr[this.f8878o])) {
                    return new o0.a(20, "退款返款", e(i10, "收入", "退款返款"));
                }
                String str2 = strArr[this.f8877n];
                return new o0.a(20, str2, e(i10, "收入", str2));
            default:
                if (i10 == 0) {
                    if (strArr[this.f8878o].contains("/")) {
                        String[] strArrSplit = strArr[this.f8878o].split("/");
                        if (strArrSplit.length == 2) {
                            String str3 = strArrSplit[1];
                            return new o0.a(20, str3, e(i10, strArrSplit[0], str3));
                        }
                    }
                    String str4 = strArr[this.f8878o];
                    aVar2 = new o0.a(20, str4, e(i10, "支出", str4));
                } else if (i10 == 1) {
                    String str5 = strArr[this.f8878o];
                    aVar2 = new o0.a(20, str5, e(i10, "收入", str5));
                } else {
                    if (i10 == 2) {
                        return new o0.a(20, "账户互转", e(i10, "转账", "账户互转"));
                    }
                    if (i10 != 3) {
                        return null;
                    }
                    String str6 = strArr[this.f8878o];
                    aVar2 = new o0.a(20, str6, e(i10, "借贷", str6));
                }
                return aVar2;
        }
    }
    public final boolean p(String[] strArr) {
        switch (this.f8871h) {
            case 0:
                if (!"时间".equals(strArr[1])) {
                    return false;
                }
                this.f8872i = 1;
                this.f8878o = s4.a.f("类型", 4, strArr);
                this.f8873j = s4.a.f("金额", 5, strArr);
                this.f8874k = s4.a.f("备注", 9, strArr);
                this.f8875l = s4.a.f("账户1", 7, strArr);
                this.f8876m = s4.a.f("账户2", 8, strArr);
                this.f8877n = s4.a.f("分类", 2, strArr);
                this.f8879p = s4.a.f("已报销", 10, strArr);
                this.f8880q = s4.a.f("优惠券", 12, strArr);
                return true;
            default:
                if (!"日期时间".equals(strArr[1])) {
                    return false;
                }
                this.f8873j = 1;
                this.f8872i = s4.a.f("类型", 2, strArr);
                this.f8874k = s4.a.f("金额", 4, strArr);
                this.f8875l = s4.a.f("备注", 12, strArr);
                this.f8876m = s4.a.f("收付账户", 7, strArr);
                this.f8878o = s4.a.f("类别", 3, strArr);
                this.f8879p = s4.a.f("参与人", 8, strArr);
                this.f8880q = s4.a.f("商家", 10, strArr);
                this.f8877n = s4.a.f("收付款人", 6, strArr);
                s4.a.f("标签", 9, strArr);
                return true;
        }
    }
}
