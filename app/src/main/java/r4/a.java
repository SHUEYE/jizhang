package r4;

import android.text.TextUtils;
import androidx.appcompat.app.f;
import com.cxincx.jz.core.db.q;
import com.cxincx.jz.detail.vm.DetailPhotoModel;
import com.cxincx.jz.detail.vm.DetailRefundModel;
import com.cxincx.jz.entity.CurrencyEntity;
import com.cxincx.jz.entity.DetailEntity;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.Map;
import kotlin.reflect.w;
import o1.h;

/* JADX INFO: loaded from: classes3.dex */
public final class a extends s4.a {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f8860h;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [s4.d.a():s4.a] */
    public /* synthetic */ a(int i10) {
        this.f8860h = i10;
    }

    public static void s(DetailEntity detailEntity, String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        for (Map.Entry entry : ((Map<?, ?>) com.cxincx.jz.setting.currency.c.f()).entrySet()) {
            if (((CurrencyEntity) entry.getValue()).name.equals(str)) {
                detailEntity.C(detailEntity.h(), ((Integer) entry.getKey()).intValue());
                if (detailEntity.m() > 0.0d) {
                    detailEntity.D(detailEntity.m(), ((Integer) entry.getKey()).intValue());
                    return;
                }
                return;
            }
        }
    }

    public static void t(DetailEntity detailEntity, String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        String[] strArrSplit = str.split(" ");
        ArrayList<String> arrayList = new ArrayList<>();
        for (String str2 : strArrSplit) {
            if (str2.startsWith("http")) {
                arrayList.add(str2);
                if (arrayList.size() == 4) {
                    break;
                }
            }
        }
        if (arrayList.size() > 0) {
            DetailPhotoModel detailPhotoModel = new DetailPhotoModel();
            detailEntity.photo = detailPhotoModel;
            detailPhotoModel.f1543s = arrayList;
            detailEntity.img = DetailPhotoModel.b(arrayList);
        }
    }

    public static String u(String str) {
        return (!TextUtils.isEmpty(str) && str.contains("(") && str.contains(")")) ? str.substring(str.indexOf("("), str.indexOf(")")) : str;
    }
    public final int g() {
        switch (this.f8860h) {
            case 0:
                return 10;
            case 1:
                return 9;
            case 2:
                return 16;
            case 3:
                return 8;
            default:
                return 11;
        }
    }
    public final boolean i(String[] strArr) {
        switch (this.f8860h) {
            case 0:
                return strArr.length >= 12 && "交易时间".equals(strArr[0]);
            case 1:
                return strArr.length >= 9 && "类型".equals(strArr[0]);
            case 2:
                return strArr.length >= 16 && strArr[1].contains("账单日期");
            case 3:
                return strArr.length >= 11 && "交易时间".equals(strArr[0]);
            default:
                if (strArr.length < 11 || !"账本".equals(strArr[1])) {
                    return false;
                }
                int iM = m(strArr);
                if (iM == 0) {
                    if (strArr.length <= 18 || !strArr[18].startsWith("图片")) {
                        return false;
                    }
                } else {
                    if (iM != 1) {
                        if (iM == 2 || iM == 3) {
                            return strArr[10].startsWith("图片");
                        }
                        return false;
                    }
                    if (strArr.length <= 17 || !strArr[17].startsWith("图片")) {
                        return false;
                    }
                }
                return true;
        }
    }
    public final t4.b j(int i10, String[] strArr) {
        int iIndexOf;
        switch (this.f8860h) {
            case 0:
                t4.b bVar = new t4.b();
                if (!TextUtils.isEmpty(strArr[8]) && !"已关闭".equals(strArr[8]) && !strArr[7].startsWith("花呗金") && !strArr[7].startsWith("他人代付") && !strArr[7].equals("积分抵") && !strArr[7].startsWith("现金抵价券") && !strArr[7].startsWith("红包")) {
                    if (DetailEntity.w(i10)) {
                        String str = strArr[7];
                        bVar.c = str;
                        if (TextUtils.isEmpty(str)) {
                            bVar.c = "支付宝";
                        } else if (bVar.c.startsWith("花呗")) {
                            bVar.c = "花呗";
                        }
                    } else if (!s4.a.g) {
                        if ("备用金取出至余额".equals(strArr[4])) {
                            bVar.c = "备用金";
                            bVar.f9034a = true;
                            bVar.d = "支付宝";
                        } else if ("备用金归还".equals(strArr[4])) {
                            bVar.d = "备用金";
                            bVar.f9035b = true;
                            bVar.c = strArr[7];
                        } else if (strArr[4].contains("还款")) {
                            bVar.c = strArr[7];
                            String str2 = strArr[2];
                            bVar.d = str2;
                            if (str2 != null && str2.endsWith("银行")) {
                                bVar.d = f.q(new StringBuilder(), bVar.d, "信用卡");
                            }
                        } else if (strArr[4].contains("提现")) {
                            bVar.c = strArr[7];
                            String str3 = strArr[2];
                            bVar.d = str3;
                            if (str3 != null && str3.endsWith("银行")) {
                                bVar.d = f.q(new StringBuilder(), bVar.d, "储蓄卡");
                            }
                        } else if (strArr[4].startsWith("余利宝转出到支付宝")) {
                            bVar.c = "余利宝";
                            bVar.d = "支付宝";
                        } else if (strArr[4].startsWith("支付宝转入到余利宝")) {
                            bVar.d = "余利宝";
                            bVar.c = "支付宝";
                        } else if (strArr[4].contains("转出") || strArr[4].contains("放款")) {
                            String str4 = strArr[7];
                            bVar.d = str4;
                            if (TextUtils.isEmpty(str4)) {
                                bVar.d = strArr[2];
                            }
                            String str5 = bVar.d;
                            if (str5 != null && str5.endsWith("银行")) {
                                bVar.d = f.q(new StringBuilder(), bVar.d, "储蓄卡");
                            }
                            if ("借呗".equals(strArr[2])) {
                                bVar.c = strArr[2];
                            } else {
                                int iIndexOf2 = strArr[4].indexOf("-");
                                if (iIndexOf2 != -1) {
                                    bVar.c = strArr[4].substring(0, iIndexOf2);
                                }
                            }
                        } else if (strArr[4].contains("转入")) {
                            String str6 = strArr[7];
                            bVar.c = str6;
                            if (str6.endsWith("银行")) {
                                bVar.c = f.q(new StringBuilder(), bVar.c, "储蓄卡");
                            }
                            int iIndexOf3 = strArr[4].indexOf("-");
                            if (iIndexOf3 != -1) {
                                bVar.d = strArr[4].substring(0, iIndexOf3);
                            }
                        } else if (strArr[4].contains("蚂蚁星愿")) {
                            bVar.c = strArr[7];
                            bVar.d = "蚂蚁星愿";
                        } else if ("转账收款到余额宝".equals(strArr[4])) {
                            bVar.c = "支付宝";
                            bVar.d = "余额宝";
                        } else if (strArr[4].contains("-卖出至")) {
                            String str7 = strArr[4];
                            bVar.c = str7.substring(0, str7.indexOf("-卖出至"));
                            bVar.d = strArr[7];
                        } else if (strArr[4].contains("-买入")) {
                            bVar.c = strArr[7];
                            bVar.d = strArr[4].replace("-买入", "");
                        } else if (strArr[4].contains("买入-")) {
                            bVar.c = strArr[7];
                            String str8 = strArr[4];
                            bVar.d = str8.substring(str8.indexOf("买入-") + 3);
                        } else if (strArr[4].contains("理财赎回-")) {
                            bVar.c = strArr[4].replace("理财赎回-", "");
                            bVar.d = strArr[7];
                        } else {
                            w.K("账户未适配");
                            String string = Arrays.toString(strArr);
                            w.x(string);
                            s4.a.q(string);
                        }
                    }
                    String str9 = bVar.c;
                    if (str9 != null && str9.contains("&")) {
                        bVar.c = bVar.c.split("&")[0];
                    }
                    String str10 = bVar.d;
                    if (str10 != null && str10.contains("&")) {
                        bVar.d = bVar.d.split("&")[0];
                    }
                    if ("余额".equals(bVar.c) || "/".equals(bVar.c) || "红包".equals(bVar.c)) {
                        bVar.c = "支付宝";
                    }
                    if ("余额".equals(bVar.d) || "/".equals(bVar.d) || "红包".equals(bVar.d)) {
                        bVar.d = "支付宝";
                    }
                    String str11 = bVar.c;
                    if (str11 != null && (str11.contains("邮储银行信用购") || bVar.c.contains("花呗|信用购"))) {
                        bVar.c = "花呗";
                    }
                    String str12 = bVar.d;
                    if (str12 != null && (str12.contains("邮储银行信用购") || bVar.d.contains("花呗|信用购"))) {
                        bVar.d = "花呗";
                    }
                }
                return bVar;
            case 1:
                t4.b bVar2 = new t4.b();
                if (i10 != -1) {
                    bVar2.c = strArr[5];
                    if (i10 == 3) {
                        bVar2.d = strArr[6];
                        if ("借入".equals(strArr[3]) || "收款".equals(strArr[3])) {
                            bVar2.f9034a = true;
                        } else {
                            bVar2.f9035b = true;
                        }
                    } else if (i10 == 2) {
                        bVar2.d = strArr[6];
                    }
                }
                return bVar2;
            case 2:
                t4.b bVar3 = new t4.b();
                if (i10 == 0 || i10 == 1) {
                    bVar3.c = strArr[14];
                }
                bVar3.a(i10);
                return bVar3;
            case 3:
                t4.b bVar4 = new t4.b();
                if (!"支出".equals(strArr[4]) && !"收入".equals(strArr[4])) {
                    if (!s4.a.g) {
                        String str13 = strArr[1];
                        if ("零钱充值".equals(str13)) {
                            bVar4.c = strArr[2];
                            bVar4.d = "微信钱包";
                        } else if ("零钱提现".equals(str13)) {
                            bVar4.c = "微信钱包";
                            bVar4.d = strArr[2];
                        } else if ("信用卡还款".equals(str13)) {
                            bVar4.c = strArr[6];
                            bVar4.d = strArr[2].replace("还款", "");
                        } else if ("购买理财通".equals(str13)) {
                            bVar4.c = strArr[6];
                            bVar4.d = strArr[2];
                        } else if ((str13.contains("转入") || str13.contains("转出")) && (iIndexOf = str13.indexOf("-")) != -1) {
                            try {
                                if (str13.startsWith("转入")) {
                                    bVar4.d = str13.substring(2, iIndexOf);
                                    String strSubstring = str13.substring(iIndexOf + 3);
                                    bVar4.c = strSubstring;
                                    if (strSubstring.endsWith("银行")) {
                                        bVar4.c += "储蓄卡";
                                    }
                                } else if (str13.contains("转出")) {
                                    bVar4.c = str13.substring(0, str13.indexOf("转出"));
                                    String strSubstring2 = str13.substring(iIndexOf + 2);
                                    bVar4.d = strSubstring2;
                                    if (strSubstring2.endsWith("银行")) {
                                        bVar4.d += "储蓄卡";
                                    }
                                } else if (str13.contains("还款")) {
                                    String[] strArrSplit = str13.split("还款");
                                    if (strArrSplit.length >= 2) {
                                        bVar4.c = strArr[2];
                                        bVar4.d = strArrSplit[1].substring(1);
                                    }
                                }
                            } catch (Exception e2) {
                                e2.printStackTrace();
                            }
                        }
                    }
                    break;
                } else {
                    bVar4.c = strArr[6];
                }
                if ("零钱".equals(bVar4.c) || "/".equals(bVar4.c)) {
                    bVar4.c = "微信钱包";
                }
                if ("零钱".equals(bVar4.d) || "/".equals(bVar4.d)) {
                    bVar4.d = "微信钱包";
                }
                return bVar4;
            default:
                t4.b bVar5 = new t4.b();
                if (i10 != -1) {
                    if (i10 == 0) {
                        bVar5.c = strArr[6];
                    } else if (i10 == 1) {
                        bVar5.c = strArr[7];
                    } else if (i10 == 3) {
                        if ("借入".equals(strArr[3]) || "收款".equals(strArr[3])) {
                            bVar5.f9034a = true;
                            bVar5.c = strArr[6];
                            bVar5.d = strArr[7];
                        } else {
                            bVar5.f9035b = true;
                            bVar5.c = strArr[7];
                            bVar5.d = strArr[6];
                        }
                    } else if (i10 == 2) {
                        bVar5.c = strArr[6];
                        bVar5.d = strArr[7];
                    }
                }
                return bVar5;
        }
        return null;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r15v0, resolved type: boolean */
    /* JADX WARN: Code duplicated, block: B:135:0x0389  */
    /* JADX WARN: Multi-variable type inference failed */
    public final DetailEntity k(int i10, String[] strArr, DetailEntity detailEntity) {
        int i11;
        char c;
        char c10;
        switch (this.f8860h) {
            case 0:
                detailEntity.time = s4.a.o(strArr[0]);
                s4.a.r(detailEntity, strArr[6]);
                if (!TextUtils.isEmpty(strArr[2])) {
                    detailEntity.remark = strArr[2];
                }
                if (!TextUtils.isEmpty(strArr[4])) {
                    if (TextUtils.isEmpty(detailEntity.remark)) {
                        detailEntity.remark = strArr[4];
                    } else {
                        detailEntity.remark += "-" + strArr[4];
                    }
                }
                break;
            case 1:
                detailEntity.time = s4.a.o(strArr[1]);
                s4.a.r(detailEntity, strArr[4]);
                String str = strArr[8];
                detailEntity.remark = str;
                if ("/".equals(str)) {
                    detailEntity.remark = "";
                }
                if ("待报销".equals(strArr[7])) {
                    detailEntity.bx = 1;
                } else if ("已报销".equals(strArr[7])) {
                    detailEntity.bx = 2;
                }
                if (strArr.length > 9 && !TextUtils.isEmpty(strArr[9])) {
                    String[] strArrSplit = strArr[9].split(" ");
                    ArrayList<String> arrayList = new ArrayList<>();
                    for (String str2 : strArrSplit) {
                        if (str2.startsWith("http")) {
                            arrayList.add(str2);
                            if (arrayList.size() == 4) {
                                if (arrayList.size() > 0) {
                                    DetailPhotoModel detailPhotoModel = new DetailPhotoModel();
                                    detailEntity.photo = detailPhotoModel;
                                    detailPhotoModel.f1543s = arrayList;
                                    detailEntity.img = DetailPhotoModel.b(arrayList);
                                }
                            }
                        }
                    }
                    if (arrayList.size() > 0) {
                        DetailPhotoModel detailPhotoModel2 = new DetailPhotoModel();
                        detailEntity.photo = detailPhotoModel2;
                        detailPhotoModel2.f1543s = arrayList;
                        detailEntity.img = DetailPhotoModel.b(arrayList);
                    }
                }
                if (strArr.length > 10) {
                    s4.a.a(detailEntity, strArr[10], " ");
                }
                if (strArr.length > 11 && !TextUtils.isEmpty(strArr[11])) {
                    s4.a.c(strArr[11].split(" "), detailEntity);
                }
                if (strArr.length > 12 && !TextUtils.isEmpty(strArr[12])) {
                    for (Map.Entry entry : ((Map<?, ?>) com.cxincx.jz.setting.currency.c.f()).entrySet()) {
                        if (((CurrencyEntity) entry.getValue()).name.equals(strArr[12])) {
                            detailEntity.C(detailEntity.h(), ((Integer) entry.getKey()).intValue());
                        }
                    }
                }
                if (strArr.length > 13 && !TextUtils.isEmpty(strArr[13])) {
                    s4.a.b(detailEntity, strArr[13]);
                }
                if (DetailEntity.y(detailEntity.detailType) && ("应付款".equals(strArr[0]) || "应收款".equals(strArr[0]))) {
                    detailEntity.isPre = true;
                }
                break;
            case 2:
                detailEntity.time = s4.a.o(strArr[1]);
                if (TextUtils.isEmpty(strArr[12])) {
                    detailEntity.remark = strArr[13];
                } else if (TextUtils.isEmpty(strArr[13])) {
                    detailEntity.remark = strArr[12];
                } else {
                    detailEntity.remark = strArr[12] + " " + strArr[13];
                }
                s4.a.r(detailEntity, strArr[6]);
                if (!TextUtils.isEmpty(strArr[15])) {
                    detailEntity.members.add(q.y(s4.a.f8964e, new String[]{strArr[15]}[0]));
                }
                break;
            case 3:
                detailEntity.time = s4.a.o(strArr[0]);
                s4.a.r(detailEntity, strArr[5]);
                String strReplace = strArr[3].replace("/", "").replace("\"", "");
                String strReplace2 = strArr[2].replace("/", "");
                if (!TextUtils.isEmpty(strReplace2)) {
                    detailEntity.remark = strReplace2;
                }
                if (!TextUtils.isEmpty(strReplace)) {
                    if (TextUtils.isEmpty(detailEntity.remark)) {
                        detailEntity.remark = strReplace;
                    } else {
                        detailEntity.remark += "-" + strReplace;
                    }
                }
                break;
            default:
                int i12 = 2;
                detailEntity.time = s4.a.o(strArr[2]);
                if (DetailEntity.y(i10)) {
                    String str3 = strArr[5];
                    String str4 = strArr[8];
                    String str5 = strArr[9];
                    s4.a.r(detailEntity, u(str3));
                    int i13 = 1;
                    int i14 = 0;
                    if (TextUtils.isEmpty(str4) || TextUtils.isEmpty(str5)) {
                        i11 = 1;
                        c = 0;
                        c10 = '\n';
                    } else if (str4.contains("(")) {
                        detailEntity.D(Math.abs(com.cxincx.jz.core.util.d.B(com.cxincx.jz.core.util.d.i(u(str4)))), 0);
                        detailEntity.refundList = new ArrayList();
                        DetailRefundModel detailRefundModel = new DetailRefundModel();
                        detailRefundModel.g = str5.split(":")[0];
                        detailRefundModel.f1567b = detailEntity.m();
                        detailEntity.refundList.add(detailRefundModel);
                        i11 = 1;
                        c = 0;
                        c10 = '\n';
                    } else {
                        String[] strArrSplit2 = str5.contains(";") ? str5.split(";") : str5.split(" ");
                        detailEntity.refundList = new ArrayList();
                        int length = strArrSplit2.length;
                        int i15 = 0;
                        while (true) {
                            if (i15 < length) {
                                String str6 = strArrSplit2[i15];
                                long time = 0;
                                if (str6.contains("(")) {
                                    int iIndexOf = str6.indexOf("(");
                                    String strSubstring = str6.substring(i14, iIndexOf);
                                    c10 = '\n';
                                    Date dateL = h.l(str6.substring(iIndexOf + i13, str6.length() - 1), "yyyy-MM-dd HH:mm:ss");
                                    time = dateL != null ? dateL.getTime() : 0L;
                                    str6 = strSubstring;
                                } else {
                                    c10 = '\n';
                                }
                                int i16 = i13;
                                long j3 = time;
                                if (str6.contains(":")) {
                                    String[] strArrSplit3 = str6.split(":");
                                    i11 = i16;
                                    if (strArrSplit3.length == i12) {
                                        DetailRefundModel detailRefundModel2 = new DetailRefundModel();
                                        detailRefundModel2.g = strArrSplit3[i14];
                                        detailRefundModel2.f1567b = Math.abs(com.cxincx.jz.core.util.d.B(strArrSplit3[i11]));
                                        detailRefundModel2.c = j3;
                                        detailEntity.refundList.add(detailRefundModel2);
                                    } else {
                                        detailEntity.refundList = null;
                                        c = 0;
                                    }
                                } else {
                                    i11 = i16;
                                }
                                i15++;
                                length = length;
                                i13 = i11;
                                i12 = 2;
                                i14 = 0;
                            } else {
                                i11 = i13;
                                c10 = '\n';
                                c = 0;
                                detailEntity.D(Math.abs(com.cxincx.jz.core.util.d.B(com.cxincx.jz.core.util.d.i(str4))), 0);
                            }
                        }
                    }
                    if ("应付款".equals(strArr[c]) || "应收款".equals(strArr[c])) {
                        detailEntity.isPre = i11 != 0;
                    }
                    if (i10 == 0) {
                        detailEntity.remark = strArr[17];
                        if ("待报销".equals(strArr[13])) {
                            detailEntity.bx = 1;
                        } else if ("已报销".equals(strArr[13])) {
                            detailEntity.bx = 2;
                        }
                        t(detailEntity, strArr[18]);
                        if (!TextUtils.isEmpty(strArr[12])) {
                            s4.a.a(detailEntity, strArr[12], "，");
                        }
                        if (!TextUtils.isEmpty(strArr[16])) {
                            s4.a.c(strArr[16].split("，"), detailEntity);
                        }
                        s(detailEntity, strArr[c10]);
                        if (!TextUtils.isEmpty(strArr[11])) {
                            s4.a.b(detailEntity, strArr[11]);
                        }
                        if (!TextUtils.isEmpty(strArr[7])) {
                            detailEntity.preferentialAmount = com.cxincx.jz.core.util.d.B(strArr[7]);
                        }
                        String str7 = strArr[14];
                        String str8 = strArr[15];
                        if ("不计入收支".equals(str7)) {
                            detailEntity.isNotInclude = true;
                        }
                        if ("不计入预算".equals(str8)) {
                            detailEntity.isReimbursement = true;
                        }
                    } else {
                        detailEntity.remark = strArr[16];
                        t(detailEntity, strArr[17]);
                        if (!TextUtils.isEmpty(strArr[11])) {
                            s4.a.a(detailEntity, strArr[11], "，");
                        }
                        if (!TextUtils.isEmpty(strArr[15])) {
                            s4.a.c(strArr[15].split("，"), detailEntity);
                        }
                        s(detailEntity, strArr[6]);
                        if (!TextUtils.isEmpty(strArr[c10])) {
                            s4.a.b(detailEntity, strArr[c10]);
                        }
                        String str9 = strArr[13];
                        String str10 = strArr[14];
                        if ("不计入收支".equals(str9)) {
                            detailEntity.isNotInclude = true;
                        }
                        if ("不计入预算".equals(str10)) {
                            detailEntity.isReimbursement = true;
                        }
                    }
                } else {
                    s4.a.r(detailEntity, strArr[4]);
                    detailEntity.remark = strArr[9];
                    t(detailEntity, strArr[10]);
                    if (!TextUtils.isEmpty(strArr[8])) {
                        s4.a.c(strArr[8].split("，"), detailEntity);
                    }
                    s(detailEntity, strArr[5]);
                }
                if ("/".equals(detailEntity.remark)) {
                    detailEntity.remark = "";
                }
                break;
        }
        return detailEntity;
    }

    /* JADX WARN: Code duplicated, block: B:104:0x0191 A[RETURN, SYNTHETIC] */
    public final int m(String[] strArr) {
        switch (this.f8860h) {
            case 0:
                if ("支出".equals(strArr[5])) {
                    if ("其他".equals(strArr[1]) && strArr[4].contains("买入")) {
                        return 2;
                    }
                    return 0;
                }
                if ("收入".equals(strArr[5])) {
                    return "交易关闭".equals(strArr[8]) ? -1 : 1;
                }
                if ("投资理财".equals(strArr[1])) {
                    if (strArr[4].contains("发放") || strArr[4].contains("分红")) {
                        return 1;
                    }
                } else {
                    if ("退款".equals(strArr[1]) || "退款成功".equals(strArr[8]) || strArr[4].startsWith("充值")) {
                        return 1;
                    }
                    if ("备用金取出至余额".equals(strArr[4]) || "备用金归还".equals(strArr[4])) {
                        return 3;
                    }
                    if (strArr[7].contains("合花") || strArr[7].contains("小荷包") || strArr[4].contains("预充值")) {
                        return 0;
                    }
                }
                return 2;
            case 1:
                if ("支出".equals(strArr[0]) || "应付款".equals(strArr[0])) {
                    return 0;
                }
                if ("收入".equals(strArr[0]) || "应收款".equals(strArr[0])) {
                    return 1;
                }
                if ("转账".equals(strArr[0])) {
                    return 2;
                }
                return ("借贷".equals(strArr[0]) || "债务".equals(strArr[0])) ? 3 : -1;
            case 2:
                if ("支出".equals(strArr[4])) {
                    return 0;
                }
                return "收入".equals(strArr[4]) ? 1 : -1;
            case 3:
                if ("支出".equals(strArr[4])) {
                    return 0;
                }
                return "收入".equals(strArr[4]) ? 1 : 2;
            default:
                if ("支出".equals(strArr[0]) || "应付款".equals(strArr[0])) {
                    return 0;
                }
                if ("收入".equals(strArr[0]) || "应收款".equals(strArr[0])) {
                    return 1;
                }
                if ("转账".equals(strArr[0])) {
                    return 2;
                }
                return ("借贷".equals(strArr[0]) || "债务".equals(strArr[0])) ? 3 : -1;
        }
    }
    public final o0.a n(int i10, String[] strArr) {
        String str;
        String str2;
        String str3;
        String str4;
        switch (this.f8860h) {
            case 0:
                if (TextUtils.isEmpty(strArr[1])) {
                    return null;
                }
                if ("备用金取出至余额".equals(strArr[4])) {
                    str = "借入";
                } else {
                    str = "备用金归还".equals(strArr[4]) ? "还款" : strArr[1];
                }
                return new o0.a(20, strArr[1], e(i10, "支付宝", str));
            case 1:
                if (i10 == -1 || TextUtils.isEmpty(strArr[3]) || (i10 == 0 && TextUtils.isEmpty(strArr[2]))) {
                    return null;
                }
                if (i10 == 1) {
                    str2 = TextUtils.isEmpty(strArr[2]) ? "收入" : strArr[2];
                } else if (i10 == 2) {
                    str2 = "转账";
                } else {
                    str2 = i10 == 3 ? "借贷" : strArr[2];
                }
                return new o0.a(20, strArr[3], e(i10, str2, "信用卡还款".equals(strArr[3]) ? "信用还款" : strArr[3]));
            case 2:
                if (i10 != 0 && i10 != 1) {
                    return null;
                }
                String str5 = strArr[5];
                return new o0.a(20, str5, e(i10, "导入", str5));
            case 3:
                String str6 = strArr[1];
                if (TextUtils.isEmpty(str6)) {
                    str6 = "其他";
                }
                return new o0.a(20, str6, e(i10, "微信", str6));
            default:
                if (i10 == -1 || (i10 == 0 || i10 == 1 ? TextUtils.isEmpty(strArr[3]) || TextUtils.isEmpty(strArr[4]) : TextUtils.isEmpty(strArr[3]))) {
                    return null;
                }
                if (i10 == 2) {
                    str3 = "信用卡还款".equals(strArr[3]) ? "信用还款" : strArr[3];
                    str4 = "转账";
                } else if (i10 == 3) {
                    str3 = strArr[3];
                    str4 = "借贷";
                } else {
                    String str7 = strArr[3];
                    str3 = strArr[4];
                    str4 = str7;
                }
                return new o0.a(20, str3, e(i10, str4, str3));
        }
    }
    public final boolean p(String[] strArr) {
        switch (this.f8860h) {
            case 0:
                return false;
            case 1:
                return false;
            case 2:
                return false;
            case 3:
                return false;
            default:
                String str = strArr[2];
                return str != null && str.endsWith("日期");
        }
    }
}
