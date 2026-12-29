package com.ledger.jz.setting.auto.billparser;

import android.text.TextUtils;
import com.ledger.jz.entity.DetailEntity;
import com.ledger.jz.setting.auto.parser.ParserModel;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.reflect.w;

/* JADX INFO: loaded from: classes3.dex */
public final class f extends e {
    public static String d;
    public final /* synthetic */ int c;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [com.ledger.jz.setting.auto.accessibility.c.run():void] */
    public /* synthetic */ f(int i10) {
        this.c = i10;
    }

    public static boolean A(String str, ArrayList arrayList) {
        if (!"com.xunmeng.pinduoduo".equals(str) || arrayList == null) {
            return false;
        }
        return k0.a.w("账单详情", arrayList) || k0.a.w("充值成功", arrayList) || k0.a.w("提现发起成功", arrayList);
    }

    public static boolean B(String str, ArrayList arrayList) {
        return "cn.gov.pbc.dcep".equals(str) && k0.a.w("交易详情", arrayList);
    }

    public static boolean C(String str, ArrayList arrayList) {
        if (!"com.unionpay".equals(str)) {
            return false;
        }
        if (k0.a.w("订单详情", arrayList) || k0.a.w("交易详情", arrayList) || k0.a.w("账单详情", arrayList) || k0.a.w("云闪付交易详情", arrayList) || k0.a.w("银联交易详情", arrayList)) {
            return true;
        }
        if (k0.a.w("当前状态", arrayList) && k0.a.q("金额", arrayList) && k0.a.q("时间", arrayList)) {
            return true;
        }
        if (k0.a.w("卡号", arrayList) && k0.a.q("交易时间", arrayList) && k0.a.q("交易类别", arrayList)) {
            return true;
        }
        if (k0.a.w("商户名称", arrayList) && k0.a.w("卡号", arrayList) && k0.a.w("时间", arrayList)) {
            return true;
        }
        return k0.a.w("转出成功", arrayList) && k0.a.w("创建时间", arrayList);
    }

    public static boolean D(String str) {
        return "com.sankuai.meituan.takeoutnew".equals(str) || "com.sankuai.meituan".equals(str) || "com.dianping.v1".equals(str) || "com.sankuai.youxuan".equals(str);
    }

    public static boolean E(String str) {
        return "com.ss.android.ugc.aweme".equals(str) || "com.ss.android.ugc.aweme.lite".equals(str) || "com.ss.android.ugc.live".equals(str) || "com.ss.android.ugc.lifeservices".equals(str) || "com.ss.android.ugc.livelite".equals(str);
    }

    public static boolean F(String str, String str2, ArrayList arrayList) {
        if (("com.jingdong.app.mall".equals(str) || "com.jd.waimai".equals(str)) && arrayList != null && arrayList.size() >= 3 && k0.a.w("查看订单", arrayList) && k0.a.D("订单编号", arrayList)) {
            return "com.jd.lib.cashier.complete.view.CashierCompleteActivity".equals(str2) || "com.jingdong.app.mall.bundle.cashierfinish.view.CashierUserContentCompleteActivity".equals(str2) || k0.a.q("付款成功", arrayList) || k0.a.q("支付成功", arrayList) || k0.a.q("下单成功", arrayList);
        }
        return false;
    }

    public static boolean G(String str, ArrayList arrayList) {
        if (str == null || !str.startsWith("com.ss.android.ugc") || arrayList == null || arrayList.size() < 3 || !k0.a.q("¥", arrayList)) {
            return false;
        }
        if (k0.a.w("支付成功", arrayList) || k0.a.w("购买成功", arrayList)) {
            return k0.a.w("完成", arrayList) || k0.a.w("返回商户", arrayList) || k0.a.w("返回", arrayList);
        }
        return false;
    }

    public static boolean H(String str, String str2, ArrayList arrayList) {
        if (!"com.unionpay".equals(str)) {
            return false;
        }
        if ("com.unionpay.activity.payment.UPActivityScan".equals(str2) || "com.unionpay.activity.payment.UPActivityPaymentQrCodeOut".equals(str2)) {
            return true;
        }
        if (k0.a.w("支付成功", arrayList) && k0.a.w("付款方式", arrayList)) {
            return true;
        }
        return k0.a.w("订单信息", arrayList) && k0.a.w("付款方式", arrayList) && k0.a.q("¥", arrayList);
    }

    public static boolean I(String str, ArrayList arrayList) {
        if (!"cn.gov.pbc.dcep".equals(str) || arrayList == null || arrayList.size() < 3 || !k0.a.D("对此订单有疑问", arrayList)) {
            return false;
        }
        return k0.a.w("转钱成功", arrayList) || k0.a.w("存银行成功", arrayList) || k0.a.w("充钱包成功", arrayList);
    }

    public static boolean J(String str, ArrayList arrayList) {
        return ("com.taobao.taobao".equals(str) || "com.tmall.wireless".equals(str)) && arrayList != null && arrayList.size() >= 1 && ((k0.a.w("支付成功", arrayList) && (k0.a.w("查看订单", arrayList) || k0.a.w("返回首页", arrayList))) || k0.a.q("正在校验", arrayList) || k0.a.w("人脸检测中", arrayList) || k0.a.w("请输入支付密码", arrayList) || ((k0.a.w("正在加载中", arrayList) && k0.a.w("请稍后...", arrayList) && arrayList.size() <= 8) || ((((String) arrayList.get(0)).contains(".") || ((String) arrayList.get(0)).equals("¥")) && ((k0.a.w("支付宝账号", arrayList) || k0.a.w("云闪付", arrayList)) && (k0.a.w("付款成功", arrayList) || k0.a.w("正在付款...", arrayList))))));
    }

    public static boolean K(String str, ArrayList arrayList) {
        int iX;
        if (("com.taobao.taobao".equals(str) || "com.tmall.wireless".equals(str)) && arrayList != null && arrayList.size() >= 3) {
            if (k0.a.w("合计:", arrayList)) {
                int iX2 = k0.a.x("合计:", arrayList) + 1;
                if (iX2 < arrayList.size()) {
                    T((String) arrayList.get(iX2));
                }
            } else if (k0.a.w("需付款", arrayList) && (iX = k0.a.x("需付款", arrayList) + 1) < arrayList.size()) {
                T((String) arrayList.get(iX));
            }
            if (((k0.a.w("账号", arrayList) && (k0.a.w("交易方式", arrayList) || k0.a.w("付款方式", arrayList))) || ((((String) arrayList.get(0)).contains(".") || ((String) arrayList.get(0)).equals("¥")) && (k0.a.w("支付宝账号", arrayList) || k0.a.w("云闪付", arrayList)))) && (k0.a.w("确认交易", arrayList) || k0.a.w("确认付款", arrayList))) {
                return true;
            }
        }
        return false;
    }

    public static boolean L(ArrayList arrayList) {
        if (k0.a.w("还款详情", arrayList) && k0.a.w("抖音月付", arrayList)) {
            return true;
        }
        if (k0.a.w("商品详情", arrayList) && k0.a.w("处理进度", arrayList)) {
            return true;
        }
        return k0.a.w("退款详情", arrayList) && k0.a.w("退款时间", arrayList);
    }

    /* JADX WARN: Code duplicated, block: B:268:0x0663  */
    /* JADX WARN: Code duplicated, block: B:270:0x066b  */
    /* JADX WARN: Code duplicated, block: B:287:0x06a8 A[PHI: r26
  0x06a8: PHI (r26v5 java.lang.String) = (r26v3 java.lang.String), (r26v8 java.lang.String) binds: [B:289:0x06b0, B:285:0x06a5] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:288:0x06ae  */
    /* JADX WARN: Code duplicated, block: B:289:0x06b0 A[DONT_INVERT, PHI: r26
  0x06b0: PHI (r26v3 java.lang.String) = 
  (r26v2 java.lang.String)
  (r26v7 java.lang.String)
  (r26v8 java.lang.String)
  (r26v8 java.lang.String)
  (r26v8 java.lang.String)
  (r26v8 java.lang.String)
  (r26v8 java.lang.String)
  (r26v8 java.lang.String)
  (r26v8 java.lang.String)
  (r26v8 java.lang.String)
 binds: [B:267:0x0661, B:288:0x06ae, B:271:0x0673, B:273:0x067b, B:275:0x0683, B:277:0x0689, B:279:0x068f, B:281:0x0695, B:283:0x069d, B:285:0x06a5] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:290:0x06b2  */
    /* JADX WARN: Code duplicated, block: B:292:0x06c2  */
    /* JADX WARN: Code duplicated, block: B:294:0x06d2  */
    /* JADX WARN: Code duplicated, block: B:296:0x06de  */
    /* JADX WARN: Code duplicated, block: B:298:0x06e6  */
    /* JADX WARN: Code duplicated, block: B:299:0x06ed  */
    /* JADX WARN: Code duplicated, block: B:300:0x06f2  */
    /* JADX WARN: Code duplicated, block: B:302:0x06fc  */
    /* JADX WARN: Code duplicated, block: B:304:0x0705  */
    /* JADX WARN: Code duplicated, block: B:307:0x0712  */
    /* JADX WARN: Code duplicated, block: B:313:0x073e  */
    /* JADX WARN: Code duplicated, block: B:316:0x0747 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:317:0x0749  */
    /* JADX WARN: Code duplicated, block: B:318:0x074c  */
    /* JADX WARN: Code duplicated, block: B:321:0x0754  */
    /* JADX WARN: Code duplicated, block: B:323:0x075f  */
    /* JADX WARN: Code duplicated, block: B:324:0x0766  */
    /* JADX WARN: Code duplicated, block: B:326:0x076c  */
    /* JADX WARN: Code duplicated, block: B:331:0x0785  */
    /* JADX WARN: Code duplicated, block: B:351:0x07ef  */
    /* JADX WARN: Code duplicated, block: B:358:0x080c  */
    /* JADX WARN: Code duplicated, block: B:360:0x0814  */
    /* JADX WARN: Code duplicated, block: B:362:0x081c  */
    /* JADX WARN: Code duplicated, block: B:367:0x0850  */
    /* JADX WARN: Code duplicated, block: B:369:0x0858  */
    /* JADX WARN: Code duplicated, block: B:372:0x0868  */
    /* JADX WARN: Code duplicated, block: B:373:0x0870  */
    /* JADX WARN: Code duplicated, block: B:375:0x087b A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:379:0x0890 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:381:0x08a0  */
    /* JADX WARN: Code duplicated, block: B:383:0x08ab A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:387:0x08c5  */
    /* JADX WARN: Code duplicated, block: B:389:0x08cd A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:392:0x08e3  */
    private final ParserModel N(ArrayList arrayList, int i10) {
        String str;
        String str2 = null;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        String str8;
        String str9;
        int i11;
        int i12;
        int i13;
        String str10;
        String string;
        String strV;
        int i14;
        String str11;
        int i15 = 0;
        int i16;
        int i17 = 0;
        double dB;
        int i18;
        String str12;
        int i19;
        boolean z4 = false;
        String str13 = null;
        String str14 = null;
        String str15 = null;
        int i20;
        String str16 = null;
        int i21;
        int i22;
        String[] strArr;
        Iterator it;
        if (arrayList.isEmpty()) {
            return null;
        }
        int i23 = 1;
        if (i10 == 1) {
            for (int i24 = 0; i24 < arrayList.size(); i24++) {
                if (((String) arrayList.get(i24)).contains("\u200b")) {
                    arrayList.set(i24, ((String) arrayList.get(i24)).replace("\u200b", ""));
                }
            }
            w.E("[auto] DouyingDetailParser parsePay " + arrayList.toString());
            ParserModel parserModel = new ParserModel("com.ss.android.ugc.aweme");
            DetailEntity detailEntityB = b();
            int i25 = 0;
            while (i25 < arrayList.size()) {
                String str17 = (String) arrayList.get(i25);
                boolean z7 = i25 < arrayList.size() - 1;
                if (!this.f38a && str17.startsWith("¥") && str17.length() > 2) {
                    String strI = com.ledger.jz.core.util.d.i(str17);
                    if (e.t(strI)) {
                        m(detailEntityB, strI);
                    }
                } else if (!this.f38a && str17.startsWith("抖音月付，确认收货后付款¥")) {
                    String strI2 = com.ledger.jz.core.util.d.i(str17);
                    if (e.t(strI2)) {
                        m(detailEntityB, strI2);
                        parserModel.account = "抖音月付";
                    }
                } else if ("支付方式".equals(str17) && z7) {
                    String str18 = (String) arrayList.get(i25 + 1);
                    if (!"支付方式".equals(str18)) {
                        parserModel.account = str18;
                    }
                } else if ("收款方".equals(str17) && z7) {
                    String str19 = (String) arrayList.get(i25 + 1);
                    if (!"收款方".equals(str19)) {
                        detailEntityB.remark = str19;
                    }
                } else if ("支付时间".equals(str17) && z7) {
                    String str20 = (String) arrayList.get(i25 + 1);
                    if (!"支付时间".equals(str20)) {
                        detailEntityB.time = e.f(str20, "yyyy-MM-dd hh:mm");
                    }
                }
                i25++;
            }
            if (!this.f38a) {
                return null;
            }
            if (e.j(detailEntityB.amount)) {
                parserModel.isSamePay = true;
            }
            if (detailEntityB.remark == null) {
                detailEntityB.remark = "抖音订单";
            }
            if ("零钱".equals(parserModel.account)) {
                parserModel.account = "抖音零钱";
            }
            if ("零钱".equals(parserModel.account2)) {
                parserModel.account2 = "抖音零钱";
            }
            parserModel.shop = detailEntityB.remark;
            parserModel.entity = detailEntityB;
            return parserModel;
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it2 = arrayList.iterator();
        while (true) {
            str = " ";
            if (!it2.hasNext()) {
                break;
            }
            String str21 = (String) it2.next();
            if (str21.contains(" ")) {
                arrayList2.addAll(Arrays.asList(str21.split(" ")));
            } else {
                arrayList2.add(str21);
            }
        }
        String[] strArr2 = {"支付方式", "付款方式", "到账方式", "入账账户", "到账账户", "退款方式", "充值方式", "还款方式", "赔付方式", "赔付途径", "还款到", "手续费", "优惠金额", "商品说明", "商品订单"};
        ArrayList arrayList3 = new ArrayList();
        Iterator it3 = arrayList2.iterator();
        while (it3.hasNext()) {
            int i26 = i23;
            String str22 = (String) it3.next();
            if (str22 == null || str22.isEmpty()) {
                strArr = strArr2;
                it = it3;
                arrayList3.add(str22);
            } else {
                strArr = strArr2;
                int i27 = 0;
                while (true) {
                    if (i27 >= 15) {
                        it = it3;
                        arrayList3.add(str22);
                        break;
                    }
                    String str23 = strArr[i27];
                    if (str23 != null && !str23.isEmpty() && str22.startsWith(str23)) {
                        it = it3;
                        if (str22.length() > str23.length()) {
                            arrayList3.add(str23);
                            String strTrim = str22.substring(str23.length()).trim();
                            if (!strTrim.isEmpty()) {
                                arrayList3.add(strTrim);
                                break;
                            }
                            break;
                        }
                    } else {
                        it = it3;
                    }
                    i27++;
                    it3 = it;
                }
            }
            strArr2 = strArr;
            i23 = i26;
            it3 = it;
        }
        int i28 = i23;
        w.E("[auto] DouyingDetailParser parse type " + i10 + " " + arrayList3);
        String str24 = "时间";
        String str25 = "付款方式";
        String str26 = "商品订单";
        String str27 = ",";
        String str28 = "-";
        String str29 = "¥";
        String str30 = ".";
        String str31 = "支付方式";
        String str32 = "支付时间";
        if (L(arrayList3)) {
            w.E("[auto] DouyingDetailParser isYueFuBill");
            String str33 = "退款";
            ParserModel parserModel2 = new ParserModel("com.ss.android.ugc.aweme");
            DetailEntity detailEntityB2 = b();
            String str34 = "商品说明";
            boolean zW = k0.a.w("还款详情", arrayList3);
            String str35 = "yyyy-MM-dd HH:mm:ss";
            int i29 = 0;
            while (i29 < arrayList3.size()) {
                String str36 = (String) arrayList3.get(i29);
                String str37 = str;
                int i30 = i29 < arrayList3.size() + (-1) ? i28 : 0;
                int i31 = i29;
                if (this.f38a || !str36.contains(".")) {
                    if (!str26.equals(str36) || (i22 = i31 + 3) >= arrayList3.size()) {
                        if (zW && str25.equals(str36) && i30 != 0) {
                            int i32 = i31 + 1;
                            parserModel2.account = (String) arrayList3.get(i32);
                            i31 = i32;
                            str13 = str35;
                            str = str37;
                            str14 = str26;
                            str15 = str25;
                            str16 = str33;
                        } else {
                            if (detailEntityB2.time == null && str36.length() == 4 && str36.endsWith("时间") && (i21 = i31 + 2) < arrayList3.size()) {
                                StringBuilder sb = new StringBuilder();
                                sb.append((String) arrayList3.get(i31 + 1));
                                str = str37;
                                sb.append(str);
                                sb.append((String) arrayList3.get(i21));
                                String string2 = sb.toString();
                                String str38 = str35;
                                detailEntityB2.time = e.f(string2, str38);
                                str14 = str26;
                                str15 = str25;
                                str13 = str38;
                            } else {
                                str13 = str35;
                                str = str37;
                                str14 = str26;
                                if (detailEntityB2.time == null && str36.endsWith("下单成功")) {
                                    int i33 = i31 + 2;
                                    str15 = str25;
                                    if (i33 < arrayList3.size()) {
                                        detailEntityB2.time = e.f(((String) arrayList3.get(i31 + 1)) + str + ((String) arrayList3.get(i33)), str13);
                                    }
                                } else {
                                    str15 = str25;
                                }
                                if ("退款成功".equals(str36)) {
                                    detailEntityB2.detailType = i28;
                                } else {
                                    String str39 = str34;
                                    if (str39.equals(str36) && i30 != 0) {
                                        detailEntityB2.remark = (String) arrayList3.get(i31 + 1);
                                    } else if ("退款时间".equals(str36) && (i20 = i31 + 2) < arrayList3.size()) {
                                        StringBuilder sb2 = new StringBuilder();
                                        str34 = str39;
                                        sb2.append((String) arrayList3.get(i31 + 1));
                                        sb2.append(str);
                                        sb2.append((String) arrayList3.get(i20));
                                        detailEntityB2.time = e.f(sb2.toString(), str13);
                                        str16 = str33;
                                        parserModel2.shop = str16;
                                    }
                                    str34 = str39;
                                }
                            }
                            str16 = str33;
                        }
                    } else if (!i((String) arrayList3.get(i22))) {
                        detailEntityB2.remark = (String) arrayList3.get(i22);
                    }
                    str33 = str16;
                    str26 = str14;
                    i28 = 1;
                    str35 = str13;
                    i29 = i31 + 1;
                    str25 = str15;
                } else {
                    String strReplace = str36.replace("-", "").replace("+", "").replace(",", "");
                    if (e.t(strReplace)) {
                        m(detailEntityB2, strReplace);
                        if (zW) {
                            parserModel2.account2 = "抖音月付";
                            parserModel2.shop = "信用还款";
                            detailEntityB2.detailType = 2;
                        } else {
                            parserModel2.account = "抖音月付";
                            parserModel2.shop = (String) arrayList3.get(i31 - 1);
                        }
                    }
                }
                str13 = str35;
                str = str37;
                str14 = str26;
                str15 = str25;
                str16 = str33;
                str33 = str16;
                str26 = str14;
                i28 = 1;
                str35 = str13;
                i29 = i31 + 1;
                str25 = str15;
            }
            if (!this.f38a) {
                return null;
            }
            parserModel2.entity = detailEntityB2;
            return parserModel2;
        }
        String str40 = "商品订单";
        String str41 = "退款";
        String str42 = "商品说明";
        String str43 = "付款方式";
        String str44 = "yyyy-MM-dd HH:mm:ss";
        ParserModel parserModel3 = new ParserModel("com.ss.android.ugc.aweme");
        DetailEntity detailEntityB3 = b();
        boolean z10 = false;
        int i34 = 0;
        while (i34 < arrayList3.size()) {
            String str45 = (String) arrayList3.get(i34);
            String str46 = str24;
            boolean z11 = i34 < arrayList3.size() + (-1);
            if (this.f38a || !str45.contains(str30)) {
                str3 = str27;
                str4 = str30;
                String str47 = str32;
                if (!str45.startsWith(str47)) {
                    str5 = str41;
                    if (detailEntityB3.time == null && str45.length() == 4) {
                        if (str45.endsWith(str46)) {
                            int i35 = i34 + 2;
                            str46 = str46;
                            if (i35 < arrayList3.size()) {
                                detailEntityB3.time = e.f(((String) arrayList3.get(i34 + 1)) + " " + ((String) arrayList3.get(i35)), str44);
                            }
                        } else {
                            str46 = str46;
                        }
                        if (detailEntityB3.time == null) {
                        }
                        str6 = str31;
                        str7 = str44;
                        str8 = str47;
                        str9 = str28;
                        if (str6.equals(str45)) {
                            if (z11) {
                                i11 = i34 + 1;
                                i12 = i34;
                                if ("是什么".equals(arrayList3.get(i11))) {
                                    i14 = i11;
                                    str29 = str29;
                                    str42 = str42;
                                    str11 = str40;
                                } else {
                                    if (i((String) arrayList3.get(i11))) {
                                        i13 = i12 + 2;
                                        if (i13 < arrayList3.size()) {
                                            str10 = (String) arrayList3.get(i13);
                                        } else {
                                            str10 = null;
                                            i13 = i12;
                                        }
                                    } else {
                                        i13 = i11;
                                        str10 = (String) arrayList3.get(i11);
                                    }
                                    if (str10 != null) {
                                        string = str10;
                                        if (str10.length() == 1) {
                                            int i36 = i13;
                                            i16 = i36;
                                            while (i15 < arrayList3.size()) {
                                                StringBuilder sbV = androidx.appcompat.app.f.v(string);
                                                sbV.append((String) arrayList3.get(i15));
                                                string = sbV.toString();
                                                i16 = i15;
                                            }
                                            i13 = i16;
                                        }
                                    } else {
                                        string = str10;
                                    }
                                    strV = v(string);
                                    if (strV != null) {
                                        if (z10) {
                                            parserModel3.account2 = strV;
                                        } else {
                                            parserModel3.account = strV;
                                        }
                                    }
                                    if ("还款方式".equals(str45)) {
                                        detailEntityB3.detailType = 2;
                                        if ("抖音月付还款".equals(parserModel3.shop)) {
                                            parserModel3.account2 = "抖音月付";
                                            detailEntityB3.remark = parserModel3.shop;
                                        }
                                    } else if ("退款方式".equals(str45)) {
                                        detailEntityB3.detailType = 1;
                                    }
                                    i14 = i13;
                                    str11 = str40;
                                }
                            } else {
                                i14 = i34;
                                str11 = str40;
                                if (str11.equals(str45)) {
                                }
                                if (str45.length() <= 4) {
                                    if ("提现申请".equals(str45)) {
                                        detailEntityB3.time = e.f(((String) arrayList3.get(i14 + 1)) + ((String) arrayList3.get(i17)), "yyyy-MM-dd HH:mm");
                                        str29 = str29;
                                        str42 = str42;
                                    } else {
                                        detailEntityB3.time = e.f(((String) arrayList3.get(i14 + 1)) + ((String) arrayList3.get(i17)), "yyyy-MM-dd HH:mm");
                                        str29 = str29;
                                        str42 = str42;
                                    }
                                    if (str45.startsWith("充值方式")) {
                                        str29 = str29;
                                        if (str45.contains(str29)) {
                                            parserModel3.account = str45.substring(4, str45.indexOf(str29));
                                        } else {
                                            parserModel3.account = str45.replace("充值方式", "");
                                        }
                                        str42 = str42;
                                    } else {
                                        str29 = str29;
                                        str42 = str42;
                                        if (!str42.equals(str45)) {
                                        }
                                        if (!"还款到".equals(str45)) {
                                            if (!"优惠金额".equals(str45)) {
                                                if ("手续费".equals(str45)) {
                                                    dB = com.ledger.jz.core.util.d.B(com.ledger.jz.core.util.d.i((String) arrayList3.get(i14 + 1)));
                                                    if (dB > 0.0d) {
                                                        parserModel3.handlingFee = dB;
                                                    }
                                                }
                                            } else if ("手续费".equals(str45)) {
                                                dB = com.ledger.jz.core.util.d.B(com.ledger.jz.core.util.d.i((String) arrayList3.get(i14 + 1)));
                                                if (dB > 0.0d) {
                                                    parserModel3.handlingFee = dB;
                                                }
                                            }
                                        } else if (!"优惠金额".equals(str45)) {
                                            if ("手续费".equals(str45)) {
                                                dB = com.ledger.jz.core.util.d.B(com.ledger.jz.core.util.d.i((String) arrayList3.get(i14 + 1)));
                                                if (dB > 0.0d) {
                                                    parserModel3.handlingFee = dB;
                                                }
                                            }
                                        } else if ("手续费".equals(str45)) {
                                            dB = com.ledger.jz.core.util.d.B(com.ledger.jz.core.util.d.i((String) arrayList3.get(i14 + 1)));
                                            if (dB > 0.0d) {
                                                parserModel3.handlingFee = dB;
                                            }
                                        }
                                    }
                                } else {
                                    if ("提现申请".equals(str45)) {
                                        detailEntityB3.time = e.f(((String) arrayList3.get(i14 + 1)) + ((String) arrayList3.get(i17)), "yyyy-MM-dd HH:mm");
                                        str29 = str29;
                                        str42 = str42;
                                    } else {
                                        detailEntityB3.time = e.f(((String) arrayList3.get(i14 + 1)) + ((String) arrayList3.get(i17)), "yyyy-MM-dd HH:mm");
                                        str29 = str29;
                                        str42 = str42;
                                    }
                                    if (str45.startsWith("充值方式")) {
                                        str29 = str29;
                                        if (str45.contains(str29)) {
                                            parserModel3.account = str45.substring(4, str45.indexOf(str29));
                                        } else {
                                            parserModel3.account = str45.replace("充值方式", "");
                                        }
                                        str42 = str42;
                                    } else {
                                        str29 = str29;
                                        str42 = str42;
                                        if (!str42.equals(str45)) {
                                        }
                                        if (!"还款到".equals(str45)) {
                                            if (!"优惠金额".equals(str45)) {
                                                if ("手续费".equals(str45)) {
                                                    dB = com.ledger.jz.core.util.d.B(com.ledger.jz.core.util.d.i((String) arrayList3.get(i14 + 1)));
                                                    if (dB > 0.0d) {
                                                        parserModel3.handlingFee = dB;
                                                    }
                                                }
                                            } else if ("手续费".equals(str45)) {
                                                dB = com.ledger.jz.core.util.d.B(com.ledger.jz.core.util.d.i((String) arrayList3.get(i14 + 1)));
                                                if (dB > 0.0d) {
                                                    parserModel3.handlingFee = dB;
                                                }
                                            }
                                        } else if (!"优惠金额".equals(str45)) {
                                            if ("手续费".equals(str45)) {
                                                dB = com.ledger.jz.core.util.d.B(com.ledger.jz.core.util.d.i((String) arrayList3.get(i14 + 1)));
                                                if (dB > 0.0d) {
                                                    parserModel3.handlingFee = dB;
                                                }
                                            }
                                        } else if ("手续费".equals(str45)) {
                                            dB = com.ledger.jz.core.util.d.B(com.ledger.jz.core.util.d.i((String) arrayList3.get(i14 + 1)));
                                            if (dB > 0.0d) {
                                                parserModel3.handlingFee = dB;
                                            }
                                        }
                                    }
                                }
                            }
                            z10 = z10;
                        } else {
                            str12 = str43;
                            if (str12.equals(str45)) {
                                str43 = str12;
                            } else {
                                str43 = str12;
                                if ("到账方式".equals(str45)) {
                                }
                            }
                            if (z11) {
                                i11 = i34 + 1;
                                i12 = i34;
                                if ("是什么".equals(arrayList3.get(i11))) {
                                    i14 = i11;
                                    str29 = str29;
                                    str42 = str42;
                                    str11 = str40;
                                } else {
                                    if (i((String) arrayList3.get(i11))) {
                                        i13 = i12 + 2;
                                        if (i13 < arrayList3.size()) {
                                            str10 = (String) arrayList3.get(i13);
                                        } else {
                                            str10 = null;
                                            i13 = i12;
                                        }
                                    } else {
                                        i13 = i11;
                                        str10 = (String) arrayList3.get(i11);
                                    }
                                    if (str10 != null) {
                                        string = str10;
                                        if (str10.length() == 1) {
                                            int i37 = i13;
                                            i16 = i37;
                                            while (i15 < arrayList3.size()) {
                                                StringBuilder sbV2 = androidx.appcompat.app.f.v(string);
                                                sbV2.append((String) arrayList3.get(i15));
                                                string = sbV2.toString();
                                                i16 = i15;
                                            }
                                            i13 = i16;
                                        }
                                    } else {
                                        string = str10;
                                    }
                                    strV = v(string);
                                    if (strV != null) {
                                        if (z10) {
                                            parserModel3.account2 = strV;
                                        } else {
                                            parserModel3.account = strV;
                                        }
                                    }
                                    if ("还款方式".equals(str45)) {
                                        detailEntityB3.detailType = 2;
                                        if ("抖音月付还款".equals(parserModel3.shop)) {
                                            parserModel3.account2 = "抖音月付";
                                            detailEntityB3.remark = parserModel3.shop;
                                        }
                                    } else if ("退款方式".equals(str45)) {
                                        detailEntityB3.detailType = 1;
                                    }
                                    i14 = i13;
                                    str11 = str40;
                                }
                            } else {
                                i14 = i34;
                                str11 = str40;
                                if (str11.equals(str45)) {
                                }
                                if (str45.length() <= 4) {
                                    if ("提现申请".equals(str45)) {
                                        detailEntityB3.time = e.f(((String) arrayList3.get(i14 + 1)) + ((String) arrayList3.get(i17)), "yyyy-MM-dd HH:mm");
                                        str29 = str29;
                                        str42 = str42;
                                    } else {
                                        detailEntityB3.time = e.f(((String) arrayList3.get(i14 + 1)) + ((String) arrayList3.get(i17)), "yyyy-MM-dd HH:mm");
                                        str29 = str29;
                                        str42 = str42;
                                    }
                                    if (str45.startsWith("充值方式")) {
                                        str29 = str29;
                                        if (str45.contains(str29)) {
                                            parserModel3.account = str45.substring(4, str45.indexOf(str29));
                                        } else {
                                            parserModel3.account = str45.replace("充值方式", "");
                                        }
                                        str42 = str42;
                                    } else {
                                        str29 = str29;
                                        str42 = str42;
                                        if (!str42.equals(str45)) {
                                        }
                                        if (!"还款到".equals(str45)) {
                                            if (!"优惠金额".equals(str45)) {
                                                if ("手续费".equals(str45)) {
                                                    dB = com.ledger.jz.core.util.d.B(com.ledger.jz.core.util.d.i((String) arrayList3.get(i14 + 1)));
                                                    if (dB > 0.0d) {
                                                        parserModel3.handlingFee = dB;
                                                    }
                                                }
                                            } else if ("手续费".equals(str45)) {
                                                dB = com.ledger.jz.core.util.d.B(com.ledger.jz.core.util.d.i((String) arrayList3.get(i14 + 1)));
                                                if (dB > 0.0d) {
                                                    parserModel3.handlingFee = dB;
                                                }
                                            }
                                        } else if (!"优惠金额".equals(str45)) {
                                            if ("手续费".equals(str45)) {
                                                dB = com.ledger.jz.core.util.d.B(com.ledger.jz.core.util.d.i((String) arrayList3.get(i14 + 1)));
                                                if (dB > 0.0d) {
                                                    parserModel3.handlingFee = dB;
                                                }
                                            }
                                        } else if ("手续费".equals(str45)) {
                                            dB = com.ledger.jz.core.util.d.B(com.ledger.jz.core.util.d.i((String) arrayList3.get(i14 + 1)));
                                            if (dB > 0.0d) {
                                                parserModel3.handlingFee = dB;
                                            }
                                        }
                                    }
                                } else {
                                    if ("提现申请".equals(str45)) {
                                        detailEntityB3.time = e.f(((String) arrayList3.get(i14 + 1)) + ((String) arrayList3.get(i17)), "yyyy-MM-dd HH:mm");
                                        str29 = str29;
                                        str42 = str42;
                                    } else {
                                        detailEntityB3.time = e.f(((String) arrayList3.get(i14 + 1)) + ((String) arrayList3.get(i17)), "yyyy-MM-dd HH:mm");
                                        str29 = str29;
                                        str42 = str42;
                                    }
                                    if (str45.startsWith("充值方式")) {
                                        str29 = str29;
                                        if (str45.contains(str29)) {
                                            parserModel3.account = str45.substring(4, str45.indexOf(str29));
                                        } else {
                                            parserModel3.account = str45.replace("充值方式", "");
                                        }
                                        str42 = str42;
                                    } else {
                                        str29 = str29;
                                        str42 = str42;
                                        if (!str42.equals(str45)) {
                                        }
                                        if (!"还款到".equals(str45)) {
                                            if (!"优惠金额".equals(str45)) {
                                                if ("手续费".equals(str45)) {
                                                    dB = com.ledger.jz.core.util.d.B(com.ledger.jz.core.util.d.i((String) arrayList3.get(i14 + 1)));
                                                    if (dB > 0.0d) {
                                                        parserModel3.handlingFee = dB;
                                                    }
                                                }
                                            } else if ("手续费".equals(str45)) {
                                                dB = com.ledger.jz.core.util.d.B(com.ledger.jz.core.util.d.i((String) arrayList3.get(i14 + 1)));
                                                if (dB > 0.0d) {
                                                    parserModel3.handlingFee = dB;
                                                }
                                            }
                                        } else if (!"优惠金额".equals(str45)) {
                                            if ("手续费".equals(str45)) {
                                                dB = com.ledger.jz.core.util.d.B(com.ledger.jz.core.util.d.i((String) arrayList3.get(i14 + 1)));
                                                if (dB > 0.0d) {
                                                    parserModel3.handlingFee = dB;
                                                }
                                            }
                                        } else if ("手续费".equals(str45)) {
                                            dB = com.ledger.jz.core.util.d.B(com.ledger.jz.core.util.d.i((String) arrayList3.get(i14 + 1)));
                                            if (dB > 0.0d) {
                                                parserModel3.handlingFee = dB;
                                            }
                                        }
                                    }
                                }
                            }
                            z10 = z10;
                        }
                    } else if (detailEntityB3.time == null || (i19 = i34 + 2) >= arrayList3.size() || !("发起话费充值".equals(str45) || str45.endsWith("退款处理中") || "提交银行处理".equals(str45))) {
                        str6 = str31;
                        str7 = str44;
                        str8 = str47;
                        str9 = str28;
                        if (str6.equals(str45)) {
                            str12 = str43;
                            if (str12.equals(str45)) {
                                str43 = str12;
                                if ("到账方式".equals(str45) && !"入账账户".equals(str45) && !"到账账户".equals(str45) && !"退款方式".equals(str45) && !"充值方式".equals(str45) && !"还款方式".equals(str45) && !"赔付方式".equals(str45) && !"赔付途径".equals(str45)) {
                                    i14 = i34;
                                    str11 = str40;
                                    if (str11.equals(str45) || i14 + 2 >= arrayList3.size()) {
                                        if (str45.length() <= 4 && str45.startsWith(str6)) {
                                            String strV2 = v(str45.replace(str6, ""));
                                            if (z10) {
                                                parserModel3.account2 = strV2;
                                            } else {
                                                parserModel3.account = strV2;
                                            }
                                        } else if (("提现申请".equals(str45) || "申请手机充值".equals(str45)) && (i17 = i14 + 2) < arrayList3.size()) {
                                            detailEntityB3.time = e.f(((String) arrayList3.get(i14 + 1)) + ((String) arrayList3.get(i17)), "yyyy-MM-dd HH:mm");
                                        } else if (str45.startsWith("充值方式")) {
                                            str29 = str29;
                                            if (str45.contains(str29)) {
                                                parserModel3.account = str45.substring(4, str45.indexOf(str29));
                                            } else {
                                                parserModel3.account = str45.replace("充值方式", "");
                                            }
                                            str42 = str42;
                                        } else {
                                            str29 = str29;
                                            str42 = str42;
                                            if (!str42.equals(str45) && z11) {
                                                detailEntityB3.remark = (String) arrayList3.get(i14 + 1);
                                            } else if (!"还款到".equals(str45) && z11) {
                                                detailEntityB3.detailType = 2;
                                                parserModel3.account2 = (String) arrayList3.get(i14 + 1);
                                            } else if (!"优惠金额".equals(str45) && z11) {
                                                double dB2 = com.ledger.jz.core.util.d.B(com.ledger.jz.core.util.d.i((String) arrayList3.get(i14 + 1)));
                                                if (dB2 > 0.0d) {
                                                    parserModel3.handlingFee = -dB2;
                                                }
                                            } else if ("手续费".equals(str45) && z11) {
                                                dB = com.ledger.jz.core.util.d.B(com.ledger.jz.core.util.d.i((String) arrayList3.get(i14 + 1)));
                                                if (dB > 0.0d) {
                                                    parserModel3.handlingFee = dB;
                                                }
                                            }
                                        }
                                        str29 = str29;
                                        str42 = str42;
                                    } else {
                                        int i38 = i14 + 1;
                                        if (!((String) arrayList3.get(i38)).startsWith("共") || !((String) arrayList3.get(i38)).endsWith("件")) {
                                            i38 = i14;
                                        }
                                        int i39 = i38 + 1;
                                        if (!i((String) arrayList3.get(i39)) || (i18 = i38 + 2) >= arrayList3.size()) {
                                            detailEntityB3.remark = (String) arrayList3.get(i39);
                                        } else {
                                            detailEntityB3.remark = (String) arrayList3.get(i18);
                                        }
                                        if (i(detailEntityB3.remark)) {
                                            detailEntityB3.remark = parserModel3.shop;
                                        }
                                        i14 = i38;
                                        z10 = z10;
                                    }
                                }
                            } else {
                                str43 = str12;
                            }
                            if (z11) {
                                i11 = i34 + 1;
                                i12 = i34;
                                if ("是什么".equals(arrayList3.get(i11))) {
                                    i14 = i11;
                                    str29 = str29;
                                    str42 = str42;
                                    str11 = str40;
                                } else {
                                    if (i((String) arrayList3.get(i11))) {
                                        i13 = i12 + 2;
                                        if (i13 < arrayList3.size()) {
                                            str10 = (String) arrayList3.get(i13);
                                        } else {
                                            str10 = null;
                                            i13 = i12;
                                        }
                                    } else {
                                        i13 = i11;
                                        str10 = (String) arrayList3.get(i11);
                                    }
                                    if (str10 != null) {
                                        string = str10;
                                        if (str10.length() == 1) {
                                            int i310 = i13;
                                            i16 = i310;
                                            for (i15 = i13 + 1; i15 < arrayList3.size() && ((String) arrayList3.get(i15)).length() == 1; i15++) {
                                                StringBuilder sbV3 = androidx.appcompat.app.f.v(string);
                                                sbV3.append((String) arrayList3.get(i15));
                                                string = sbV3.toString();
                                                i16 = i15;
                                            }
                                            i13 = i16;
                                        }
                                    } else {
                                        string = str10;
                                    }
                                    strV = v(string);
                                    if (strV != null) {
                                        if (z10) {
                                            parserModel3.account2 = strV;
                                        } else {
                                            parserModel3.account = strV;
                                        }
                                    }
                                    if ("还款方式".equals(str45)) {
                                        detailEntityB3.detailType = 2;
                                        if ("抖音月付还款".equals(parserModel3.shop)) {
                                            parserModel3.account2 = "抖音月付";
                                            detailEntityB3.remark = parserModel3.shop;
                                        }
                                    } else if ("退款方式".equals(str45)) {
                                        detailEntityB3.detailType = 1;
                                    }
                                    i14 = i13;
                                    str11 = str40;
                                }
                            } else {
                                i14 = i34;
                                str11 = str40;
                                if (str11.equals(str45)) {
                                }
                                if (str45.length() <= 4) {
                                    if ("提现申请".equals(str45)) {
                                        detailEntityB3.time = e.f(((String) arrayList3.get(i14 + 1)) + ((String) arrayList3.get(i17)), "yyyy-MM-dd HH:mm");
                                        str29 = str29;
                                        str42 = str42;
                                    } else {
                                        detailEntityB3.time = e.f(((String) arrayList3.get(i14 + 1)) + ((String) arrayList3.get(i17)), "yyyy-MM-dd HH:mm");
                                        str29 = str29;
                                        str42 = str42;
                                    }
                                    if (str45.startsWith("充值方式")) {
                                        str29 = str29;
                                        if (str45.contains(str29)) {
                                            parserModel3.account = str45.substring(4, str45.indexOf(str29));
                                        } else {
                                            parserModel3.account = str45.replace("充值方式", "");
                                        }
                                        str42 = str42;
                                    } else {
                                        str29 = str29;
                                        str42 = str42;
                                        if (!str42.equals(str45)) {
                                        }
                                        if (!"还款到".equals(str45)) {
                                            if (!"优惠金额".equals(str45)) {
                                                if ("手续费".equals(str45)) {
                                                    dB = com.ledger.jz.core.util.d.B(com.ledger.jz.core.util.d.i((String) arrayList3.get(i14 + 1)));
                                                    if (dB > 0.0d) {
                                                        parserModel3.handlingFee = dB;
                                                    }
                                                }
                                            } else if ("手续费".equals(str45)) {
                                                dB = com.ledger.jz.core.util.d.B(com.ledger.jz.core.util.d.i((String) arrayList3.get(i14 + 1)));
                                                if (dB > 0.0d) {
                                                    parserModel3.handlingFee = dB;
                                                }
                                            }
                                        } else if (!"优惠金额".equals(str45)) {
                                            if ("手续费".equals(str45)) {
                                                dB = com.ledger.jz.core.util.d.B(com.ledger.jz.core.util.d.i((String) arrayList3.get(i14 + 1)));
                                                if (dB > 0.0d) {
                                                    parserModel3.handlingFee = dB;
                                                }
                                            }
                                        } else if ("手续费".equals(str45)) {
                                            dB = com.ledger.jz.core.util.d.B(com.ledger.jz.core.util.d.i((String) arrayList3.get(i14 + 1)));
                                            if (dB > 0.0d) {
                                                parserModel3.handlingFee = dB;
                                            }
                                        }
                                    }
                                } else {
                                    if ("提现申请".equals(str45)) {
                                        detailEntityB3.time = e.f(((String) arrayList3.get(i14 + 1)) + ((String) arrayList3.get(i17)), "yyyy-MM-dd HH:mm");
                                        str29 = str29;
                                        str42 = str42;
                                    } else {
                                        detailEntityB3.time = e.f(((String) arrayList3.get(i14 + 1)) + ((String) arrayList3.get(i17)), "yyyy-MM-dd HH:mm");
                                        str29 = str29;
                                        str42 = str42;
                                    }
                                    if (str45.startsWith("充值方式")) {
                                        str29 = str29;
                                        if (str45.contains(str29)) {
                                            parserModel3.account = str45.substring(4, str45.indexOf(str29));
                                        } else {
                                            parserModel3.account = str45.replace("充值方式", "");
                                        }
                                        str42 = str42;
                                    } else {
                                        str29 = str29;
                                        str42 = str42;
                                        if (!str42.equals(str45)) {
                                        }
                                        if (!"还款到".equals(str45)) {
                                            if (!"优惠金额".equals(str45)) {
                                                if ("手续费".equals(str45)) {
                                                    dB = com.ledger.jz.core.util.d.B(com.ledger.jz.core.util.d.i((String) arrayList3.get(i14 + 1)));
                                                    if (dB > 0.0d) {
                                                        parserModel3.handlingFee = dB;
                                                    }
                                                }
                                            } else if ("手续费".equals(str45)) {
                                                dB = com.ledger.jz.core.util.d.B(com.ledger.jz.core.util.d.i((String) arrayList3.get(i14 + 1)));
                                                if (dB > 0.0d) {
                                                    parserModel3.handlingFee = dB;
                                                }
                                            }
                                        } else if (!"优惠金额".equals(str45)) {
                                            if ("手续费".equals(str45)) {
                                                dB = com.ledger.jz.core.util.d.B(com.ledger.jz.core.util.d.i((String) arrayList3.get(i14 + 1)));
                                                if (dB > 0.0d) {
                                                    parserModel3.handlingFee = dB;
                                                }
                                            }
                                        } else if ("手续费".equals(str45)) {
                                            dB = com.ledger.jz.core.util.d.B(com.ledger.jz.core.util.d.i((String) arrayList3.get(i14 + 1)));
                                            if (dB > 0.0d) {
                                                parserModel3.handlingFee = dB;
                                            }
                                        }
                                    }
                                }
                            }
                            z10 = z10;
                        } else {
                            if (z11) {
                                i11 = i34 + 1;
                                i12 = i34;
                                if ("是什么".equals(arrayList3.get(i11))) {
                                    i14 = i11;
                                    str29 = str29;
                                    str42 = str42;
                                    str11 = str40;
                                } else {
                                    if (i((String) arrayList3.get(i11))) {
                                        i13 = i12 + 2;
                                        if (i13 < arrayList3.size()) {
                                            str10 = (String) arrayList3.get(i13);
                                        } else {
                                            str10 = null;
                                            i13 = i12;
                                        }
                                    } else {
                                        i13 = i11;
                                        str10 = (String) arrayList3.get(i11);
                                    }
                                    if (str10 != null) {
                                        string = str10;
                                        if (str10.length() == 1) {
                                            int i311 = i13;
                                            i16 = i311;
                                            while (i15 < arrayList3.size()) {
                                                StringBuilder sbV4 = androidx.appcompat.app.f.v(string);
                                                sbV4.append((String) arrayList3.get(i15));
                                                string = sbV4.toString();
                                                i16 = i15;
                                            }
                                            i13 = i16;
                                        }
                                    } else {
                                        string = str10;
                                    }
                                    strV = v(string);
                                    if (strV != null) {
                                        if (z10) {
                                            parserModel3.account2 = strV;
                                        } else {
                                            parserModel3.account = strV;
                                        }
                                    }
                                    if ("还款方式".equals(str45)) {
                                        detailEntityB3.detailType = 2;
                                        if ("抖音月付还款".equals(parserModel3.shop)) {
                                            parserModel3.account2 = "抖音月付";
                                            detailEntityB3.remark = parserModel3.shop;
                                        }
                                    } else if ("退款方式".equals(str45)) {
                                        detailEntityB3.detailType = 1;
                                    }
                                    i14 = i13;
                                    str11 = str40;
                                }
                            } else {
                                i14 = i34;
                                str11 = str40;
                                if (str11.equals(str45)) {
                                }
                                if (str45.length() <= 4) {
                                    if ("提现申请".equals(str45)) {
                                        detailEntityB3.time = e.f(((String) arrayList3.get(i14 + 1)) + ((String) arrayList3.get(i17)), "yyyy-MM-dd HH:mm");
                                        str29 = str29;
                                        str42 = str42;
                                    } else {
                                        detailEntityB3.time = e.f(((String) arrayList3.get(i14 + 1)) + ((String) arrayList3.get(i17)), "yyyy-MM-dd HH:mm");
                                        str29 = str29;
                                        str42 = str42;
                                    }
                                    if (str45.startsWith("充值方式")) {
                                        str29 = str29;
                                        if (str45.contains(str29)) {
                                            parserModel3.account = str45.substring(4, str45.indexOf(str29));
                                        } else {
                                            parserModel3.account = str45.replace("充值方式", "");
                                        }
                                        str42 = str42;
                                    } else {
                                        str29 = str29;
                                        str42 = str42;
                                        if (!str42.equals(str45)) {
                                        }
                                        if (!"还款到".equals(str45)) {
                                            if (!"优惠金额".equals(str45)) {
                                                if ("手续费".equals(str45)) {
                                                    dB = com.ledger.jz.core.util.d.B(com.ledger.jz.core.util.d.i((String) arrayList3.get(i14 + 1)));
                                                    if (dB > 0.0d) {
                                                        parserModel3.handlingFee = dB;
                                                    }
                                                }
                                            } else if ("手续费".equals(str45)) {
                                                dB = com.ledger.jz.core.util.d.B(com.ledger.jz.core.util.d.i((String) arrayList3.get(i14 + 1)));
                                                if (dB > 0.0d) {
                                                    parserModel3.handlingFee = dB;
                                                }
                                            }
                                        } else if (!"优惠金额".equals(str45)) {
                                            if ("手续费".equals(str45)) {
                                                dB = com.ledger.jz.core.util.d.B(com.ledger.jz.core.util.d.i((String) arrayList3.get(i14 + 1)));
                                                if (dB > 0.0d) {
                                                    parserModel3.handlingFee = dB;
                                                }
                                            }
                                        } else if ("手续费".equals(str45)) {
                                            dB = com.ledger.jz.core.util.d.B(com.ledger.jz.core.util.d.i((String) arrayList3.get(i14 + 1)));
                                            if (dB > 0.0d) {
                                                parserModel3.handlingFee = dB;
                                            }
                                        }
                                    }
                                } else {
                                    if ("提现申请".equals(str45)) {
                                        detailEntityB3.time = e.f(((String) arrayList3.get(i14 + 1)) + ((String) arrayList3.get(i17)), "yyyy-MM-dd HH:mm");
                                        str29 = str29;
                                        str42 = str42;
                                    } else {
                                        detailEntityB3.time = e.f(((String) arrayList3.get(i14 + 1)) + ((String) arrayList3.get(i17)), "yyyy-MM-dd HH:mm");
                                        str29 = str29;
                                        str42 = str42;
                                    }
                                    if (str45.startsWith("充值方式")) {
                                        str29 = str29;
                                        if (str45.contains(str29)) {
                                            parserModel3.account = str45.substring(4, str45.indexOf(str29));
                                        } else {
                                            parserModel3.account = str45.replace("充值方式", "");
                                        }
                                        str42 = str42;
                                    } else {
                                        str29 = str29;
                                        str42 = str42;
                                        if (!str42.equals(str45)) {
                                        }
                                        if (!"还款到".equals(str45)) {
                                            if (!"优惠金额".equals(str45)) {
                                                if ("手续费".equals(str45)) {
                                                    dB = com.ledger.jz.core.util.d.B(com.ledger.jz.core.util.d.i((String) arrayList3.get(i14 + 1)));
                                                    if (dB > 0.0d) {
                                                        parserModel3.handlingFee = dB;
                                                    }
                                                }
                                            } else if ("手续费".equals(str45)) {
                                                dB = com.ledger.jz.core.util.d.B(com.ledger.jz.core.util.d.i((String) arrayList3.get(i14 + 1)));
                                                if (dB > 0.0d) {
                                                    parserModel3.handlingFee = dB;
                                                }
                                            }
                                        } else if (!"优惠金额".equals(str45)) {
                                            if ("手续费".equals(str45)) {
                                                dB = com.ledger.jz.core.util.d.B(com.ledger.jz.core.util.d.i((String) arrayList3.get(i14 + 1)));
                                                if (dB > 0.0d) {
                                                    parserModel3.handlingFee = dB;
                                                }
                                            }
                                        } else if ("手续费".equals(str45)) {
                                            dB = com.ledger.jz.core.util.d.B(com.ledger.jz.core.util.d.i((String) arrayList3.get(i14 + 1)));
                                            if (dB > 0.0d) {
                                                parserModel3.handlingFee = dB;
                                            }
                                        }
                                    }
                                }
                            }
                            z10 = z10;
                        }
                    } else {
                        detailEntityB3.time = e.f(((String) arrayList3.get(i34 + 1)) + " " + ((String) arrayList3.get(i19)), str44);
                    }
                } else if (str45.equals(str47)) {
                    int i40 = i34 + 2;
                    if (i40 < arrayList3.size()) {
                        detailEntityB3.time = e.f(((String) arrayList3.get(i34 + 1)) + " " + ((String) arrayList3.get(i40)), str44);
                    }
                    str5 = str41;
                } else {
                    String strReplace2 = str45.replace(str47, "");
                    if (strReplace2.contains(":")) {
                        str5 = str41;
                    } else {
                        int i41 = i34 + 1;
                        str5 = str41;
                        if (i41 < arrayList3.size() && ((String) arrayList3.get(i41)).contains(":")) {
                            StringBuilder sbW = androidx.appcompat.app.f.w(strReplace2, " ");
                            sbW.append((String) arrayList3.get(i41));
                            strReplace2 = sbW.toString();
                        }
                    }
                    detailEntityB3.time = e.f(strReplace2, str44);
                }
                str8 = str47;
                str9 = str28;
                i14 = i34;
                str29 = str29;
                str6 = str31;
                str42 = str42;
                str7 = str44;
                str11 = str40;
            } else {
                str4 = str30;
                String strReplace3 = str45.replace(str28, "").replace("+", "").replace(str27, "");
                if (e.t(strReplace3)) {
                    m(detailEntityB3, strReplace3);
                    String str48 = (String) arrayList3.get(i34 - 1);
                    if (i(str48)) {
                        str3 = str27;
                        int i42 = i34 - 2;
                        if (i42 >= 0) {
                            str48 = (String) arrayList3.get(i42);
                        }
                    } else {
                        str3 = str27;
                    }
                    parserModel3.shop = str48;
                    detailEntityB3.remark = str48;
                    if (str45.contains("+")) {
                        detailEntityB3.detailType = 1;
                    }
                    String str49 = parserModel3.shop;
                    if (str49 != null) {
                        if (str49.startsWith("抖音零钱充值") || "充值-抖音零钱".equals(parserModel3.shop)) {
                            detailEntityB3.detailType = 2;
                            parserModel3.account2 = "抖音";
                        } else if (parserModel3.shop.startsWith("抖音零钱提现到") || parserModel3.shop.startsWith("活动红包提现到")) {
                            detailEntityB3.detailType = 2;
                            parserModel3.account = "抖音";
                            z4 = true;
                        } else if (parserModel3.shop.startsWith(str41)) {
                            parserModel3.shop = "抖音订单退款";
                        } else if ("抖音月付还款".equals(parserModel3.shop)) {
                            detailEntityB3.detailType = 2;
                            parserModel3.account2 = "抖音月付";
                        } else if (parserModel3.shop.startsWith("信用卡还款-")) {
                            detailEntityB3.detailType = 2;
                        }
                    }
                    str9 = str28;
                    i14 = i34;
                    str8 = str32;
                    str42 = str42;
                    str5 = str41;
                    z10 = z4;
                    str29 = str29;
                    str6 = str31;
                    str7 = str44;
                    str11 = str40;
                } else {
                    str3 = str27;
                }
                z4 = z10;
                str9 = str28;
                i14 = i34;
                str8 = str32;
                str42 = str42;
                str5 = str41;
                z10 = z4;
                str29 = str29;
                str6 = str31;
                str7 = str44;
                str11 = str40;
            }
            str40 = str11;
            str29 = str29;
            str42 = str42;
            z10 = z10;
            i34 = i14 + 1;
            str44 = str7;
            str24 = str46;
            str30 = str4;
            str27 = str3;
            str28 = str9;
            str31 = str6;
            str41 = str5;
            str32 = str8;
        }
        if (!this.f38a) {
            return null;
        }
        if (parserModel3.shop == null) {
            parserModel3.shop = detailEntityB3.remark;
        }
        if ("零钱".equals(parserModel3.account)) {
            str2 = "抖音零钱";
            parserModel3.account = str2;
        } else {
            str2 = "抖音零钱";
        }
        if ("零钱".equals(parserModel3.account2)) {
            parserModel3.account2 = str2;
        }
        parserModel3.entity = detailEntityB3;
        return parserModel3;
    }

    /* JADX DEBUG: Move duplicate insns, count: 1 to block B:184:0x033e */
    /* JADX WARN: Code duplicated, block: B:34:0x00ad  */
    private final ParserModel O(ArrayList arrayList, int i10) {
        int i11;
        String str = null;
        int i12 = 0;
        String str2 = null;
        int i13;
        int i14 = 0;
        int i15;
        String str3;
        String str4;
        char c;
        ArrayList<String> arrayList2 = arrayList;
        if (arrayList2.size() == 0) {
            return null;
        }
        int i16 = 1;
        int i17 = 0;
        if (i10 == 1) {
            w.E("[auto] JdDetailParser parsePay " + arrayList2.toString());
            ParserModel parserModel = new ParserModel("com.jingdong.app.mall");
            DetailEntity detailEntityB = b();
            int iIndexOf = arrayList2.indexOf("查看订单");
            for (int i18 = 0; i18 < arrayList2.size(); i18++) {
                String strSubstring = (String) arrayList2.get(i18);
                if (this.f38a || !(strSubstring.endsWith("元") || strSubstring.contains("￥") || strSubstring.contains("¥"))) {
                    if (strSubstring.contains("白条付款") || strSubstring.contains("白条支付")) {
                        parserModel.account = "京东白条";
                    } else if (strSubstring.contains("云闪付")) {
                        parserModel.account = "云闪付";
                    } else if (strSubstring.contains("充值面值")) {
                        detailEntityB.remark = strSubstring;
                    } else if (strSubstring.contains("京东小金库")) {
                        parserModel.account = "京东小金库";
                    } else if (strSubstring.contains("数字人民币")) {
                        parserModel.account = "数字人民币";
                    } else if (strSubstring.contains("微信支付")) {
                        parserModel.account = "微信支付";
                    }
                } else if (iIndexOf <= 0 || i18 <= iIndexOf) {
                    if (strSubstring.contains("白条")) {
                        parserModel.account = "京东白条";
                    } else if (strSubstring.contains("云闪付")) {
                        parserModel.account = "云闪付";
                    }
                    if (strSubstring.contains("，共优惠¥")) {
                        String strI = com.ledger.jz.core.util.d.i(strSubstring.substring(strSubstring.indexOf("，共优惠¥")));
                        if (e.t(strI)) {
                            c = 2;
                            detailEntityB.preferentialAmount = com.ledger.jz.core.util.d.B(strI);
                        } else {
                            c = 2;
                        }
                    } else {
                        c = 2;
                    }
                    if (strSubstring.contains("充值¥")) {
                        int iIndexOf2 = strSubstring.indexOf("充值¥");
                        detailEntityB.remark = strSubstring.substring(0, iIndexOf2) + "充值";
                        parserModel.shop = "话费";
                        strSubstring = strSubstring.substring(iIndexOf2);
                    }
                    if (strSubstring.contains("天后") && strSubstring.contains("扣款")) {
                        if (strSubstring.contains("天后从")) {
                            if (strSubstring.contains("自动扣款")) {
                                parserModel.account = strSubstring.substring(strSubstring.indexOf("天后从") + 3, strSubstring.indexOf("自动扣款"));
                            } else {
                                parserModel.account = strSubstring.substring(strSubstring.indexOf("天后从") + 3, strSubstring.indexOf("扣款"));
                            }
                        }
                        strSubstring = strSubstring.substring(strSubstring.indexOf("扣款") + 2);
                    }
                    String strI2 = com.ledger.jz.core.util.d.i(strSubstring);
                    if (e.t(strI2)) {
                        m(detailEntityB, strI2);
                    }
                }
            }
            if (!this.f38a) {
                return null;
            }
            if (e.j(detailEntityB.amount)) {
                parserModel.isSamePay = true;
            }
            if (parserModel.account == null) {
                parserModel.account = "京东支付";
            }
            if (detailEntityB.remark == null) {
                detailEntityB.remark = "京东订单";
            }
            if (parserModel.shop == null) {
                parserModel.shop = detailEntityB.remark;
            }
            parserModel.entity = detailEntityB;
            return parserModel;
        }
        int i19 = 2;
        String str5 = "账单详情";
        if (!k0.a.w("账单详情", arrayList2) && !k0.a.q("时间", arrayList2) && !k0.a.q("对此账单有疑问", arrayList2) && !k0.a.q("对此订单有疑问", arrayList2)) {
            w.K("[auto]数据不完整");
            return null;
        }
        String str6 = " ";
        if ((!k0.a.w("服务详情", arrayList2) && k0.a.q("服务详情", arrayList2)) || (!k0.a.w("退款说明", arrayList2) && k0.a.q("退款说明", arrayList2))) {
            w.K("[auto] fix jd data");
            ArrayList arrayList3 = new ArrayList();
            for (String str7 : arrayList2) {
                if (str7.contains(" ")) {
                    boolean z4 = str7.contains("服务详情") && (str7.endsWith("笔订单") || str7.endsWith("dancing"));
                    arrayList3.addAll(Arrays.asList(str7.split(" ")));
                    if (z4) {
                        arrayList3.add(" ");
                    }
                } else {
                    arrayList3.add(str7);
                }
            }
            arrayList2 = arrayList3;
        }
        w.E("[auto] JdDetailParser parse type " + i10 + " " + arrayList2);
        ParserModel parserModel2 = new ParserModel("com.jingdong.app.mall");
        DetailEntity detailEntityB2 = b();
        int i20 = 0;
        while (i20 < arrayList2.size()) {
            String strTrim = ((String) arrayList2.get(i20)).trim();
            int i21 = i20 < arrayList2.size() - i16 ? i16 : i17;
            int i22 = i20 > 0 ? i16 : i17;
            if (this.f38a || (!("交易成功".equals(strTrim) || "支付成功".equals(strTrim) || "支付成功，处理中".equals(strTrim) || "自动扣款成功".equals(strTrim) || "买入成功".equals(strTrim) || "银行处理中".equals(strTrim) || "赎回成功".equals(strTrim) || "充值成功".equals(strTrim) || "退款成功".equals(strTrim) || "还款成功".equals(strTrim) || "交易完成".equals(strTrim) || "投保成功".equals(strTrim) || "查看订单状态".equals(strTrim) || "运输中".equals(strTrim) || "派送中".equals(strTrim) || "预授权支付成功".equals(strTrim) || "预授权冻结成功".equals(strTrim) || "预授权解冻成功".equals(strTrim) || strTrim.startsWith("已退款") || strTrim.startsWith("已全额退款") || "转出到账".equals(strTrim)) || i22 == 0)) {
                if (!("创建时间".equals(strTrim) || "交易时间：".equals(strTrim)) || (i11 = i20 + 1) >= arrayList2.size()) {
                    str = str5;
                    if (("支付方式".equals(strTrim) || "付款方式".equals(strTrim) || "退款至".equals(strTrim) || "收益转入".equals(strTrim) || "支付方式：".equals(strTrim) || "冻结方式".equals(strTrim) || "解冻方式".equals(strTrim)) && i21 != 0) {
                        i12 = i20;
                        String strReplace = ((String) arrayList2.get(i20 + 1)).replace("微信-", "");
                        parserModel2.account = strReplace;
                        str2 = str6;
                        if ("京东理财黑卡".equals(strReplace) && (i13 = i12 + 2) < arrayList2.size()) {
                            parserModel2.account = ((String) arrayList2.get(i13)).replace("微信-", "");
                        }
                        if ("退款至".equals(strTrim) || "解冻方式".equals(strTrim)) {
                            parserModel2.shop = "退款";
                            detailEntityB2.detailType = 1;
                            if (parserModel2.account.contains("先享后付")) {
                                String strI3 = com.ledger.jz.core.util.d.i(parserModel2.account);
                                if (e.t(strI3)) {
                                    m(detailEntityB2, strI3);
                                }
                                parserModel2.account = "先享后付";
                            }
                        }
                    } else {
                        i12 = i20;
                        str2 = str6;
                        if ((strTrim.endsWith("说明") || "产品名称：".equals(strTrim)) && i21 != 0) {
                            String str8 = (String) arrayList2.get(i12 + 1);
                            if (!i(str8)) {
                                detailEntityB2.remark = str8;
                                if ("京东钱包余额充值".equals(str8)) {
                                    i14 = i19;
                                    detailEntityB2.detailType = i14;
                                    parserModel2.account2 = "京东钱包";
                                } else {
                                    i14 = i19;
                                    if ("京东钱包余额提现".equals(detailEntityB2.remark)) {
                                        detailEntityB2.detailType = i14;
                                        parserModel2.account = "京东钱包";
                                    } else if ("京东小金库-转入".equals(detailEntityB2.remark)) {
                                        detailEntityB2.detailType = i14;
                                        parserModel2.account2 = "京东小金库";
                                    } else if (detailEntityB2.remark.contains("京东小金库") && detailEntityB2.remark.contains("转出")) {
                                        detailEntityB2.detailType = i14;
                                        parserModel2.account = "京东小金库";
                                    } else if (detailEntityB2.remark.startsWith("买入-")) {
                                        detailEntityB2.detailType = i14;
                                        parserModel2.account2 = "京东金融";
                                    } else if (detailEntityB2.remark.startsWith("赎回-")) {
                                        detailEntityB2.detailType = i14;
                                        parserModel2.account = "京东金融";
                                    }
                                }
                            }
                        } else {
                            int i23 = i19;
                            if ("还款详情".equals(strTrim)) {
                                detailEntityB2.detailType = i23;
                                if (!TextUtils.isEmpty(detailEntityB2.remark) && detailEntityB2.remark.contains("白条")) {
                                    parserModel2.account2 = "京东白条";
                                }
                            } else if ("商品".equals(strTrim) && i21 != 0) {
                                String str9 = (String) arrayList2.get(i12 + 1);
                                if (!i(str9)) {
                                    if (detailEntityB2.remark == null) {
                                        detailEntityB2.remark = str9;
                                    } else {
                                        detailEntityB2.remark += "-" + str9;
                                    }
                                }
                            } else if (("提现至".equals(strTrim) || "转出至".equals(strTrim) || "赎回账户：".equals(strTrim)) && i21 != 0) {
                                detailEntityB2.detailType = 2;
                                parserModel2.account2 = (String) arrayList2.get(i12 + 1);
                            } else if ("赎回至".equals(strTrim) && i21 != 0) {
                                detailEntityB2.detailType = 2;
                                parserModel2.account2 = (String) arrayList2.get(i12 + 1);
                                parserModel2.account = "京东金融";
                            } else if (!("买入类型".equals(strTrim) || "买入类型：".equals(strTrim)) || i21 == 0) {
                                i14 = 2;
                                if (!this.f38a && "确认金额：".equals(strTrim) && i21 != 0) {
                                    String strReplace2 = ((String) arrayList2.get(i12 + 1)).replace("元", "");
                                    if (e.t(strReplace2)) {
                                        m(detailEntityB2, strReplace2);
                                    }
                                } else if ("服务详情".equals(strTrim) && (i15 = i12 + 4) < arrayList2.size()) {
                                    int i24 = i12 + 2;
                                    if (i((String) arrayList2.get(i24)) || "其他服务".equals(arrayList2.get(i24))) {
                                        str3 = str2;
                                        i24 = i12 + 3;
                                        if (i((String) arrayList2.get(i24)) || "其他服务".equals(arrayList2.get(i24))) {
                                            if (i((String) arrayList2.get(i15)) || "其他服务".equals(arrayList2.get(i15)) || str3.equals(arrayList2.get(i15))) {
                                            }
                                        } else if (!str3.equals(arrayList2.get(i24))) {
                                            i15 = i24;
                                        }
                                        i15 = -1;
                                    } else if (str2.equals(arrayList2.get(i24))) {
                                        str3 = str2;
                                        i15 = -1;
                                    } else {
                                        str3 = str2;
                                        i15 = i24;
                                    }
                                    if (i15 != -1) {
                                        detailEntityB2.remark = (String) arrayList2.get(i15);
                                        int i25 = i15 + 1;
                                        if (k0.a.r(new String[]{"共", "件"}, arrayList2, i25)) {
                                            while (i25 < arrayList2.size() && (!((String) arrayList2.get(i25)).contains("共") || !((String) arrayList2.get(i25)).contains("件"))) {
                                                detailEntityB2.remark += str3 + ((String) arrayList2.get(i25));
                                                i25++;
                                            }
                                        }
                                    }
                                    str2 = str3;
                                } else if ("先享后付专享".equals(strTrim) && i21 != 0) {
                                    String strI4 = com.ledger.jz.core.util.d.i((String) arrayList2.get(i12 + 1));
                                    if (e.t(strI4)) {
                                        m(detailEntityB2, strI4);
                                    }
                                } else if ("支付立减".equals(strTrim) && i21 != 0) {
                                    String strReplace3 = ((String) arrayList2.get(i12 + 1)).replace("-", "");
                                    if (e.t(strReplace3)) {
                                        detailEntityB2.preferentialAmount = com.ledger.jz.core.util.d.B(strReplace3);
                                    }
                                }
                            } else if ("红包".equals(arrayList2.get(i12 + 1))) {
                                detailEntityB2.detailType = 1;
                                parserModel2.shop = "理财红包";
                            } else {
                                i14 = 2;
                                detailEntityB2.detailType = 2;
                                parserModel2.account2 = "京东金融";
                            }
                            i14 = 2;
                        }
                    }
                    i14 = i19;
                } else if (((String) arrayList2.get(i11)).contains(str6)) {
                    detailEntityB2.time = e.f((String) arrayList2.get(i11), "yyyy-MM-dd HH:mm:ss");
                } else {
                    int i26 = i20 + 2;
                    if (i26 < arrayList2.size()) {
                        detailEntityB2.time = e.f(((String) arrayList2.get(i11)) + str6 + ((String) arrayList2.get(i26)), "yyyy-MM-dd HH:mm:ss");
                    }
                }
                i20 = i12 + 1;
                i19 = i14;
                str5 = str;
                str6 = str2;
                i16 = 1;
                i17 = 0;
            } else {
                int i27 = i20 - 1;
                Object obj = arrayList2.get(i27);
                while (true) {
                    str4 = (String) obj;
                    if ((!TextUtils.isEmpty(str4.trim()) && str4.contains(".")) || i27 - 1 < 0) {
                        break;
                    }
                    i27--;
                    obj = arrayList2.get(i27);
                }
                String strI5 = com.ledger.jz.core.util.d.i(str4);
                if (e.t(strI5)) {
                    m(detailEntityB2, strI5);
                    int i28 = i27 - 1;
                    if (i28 >= 0) {
                        if (detailEntityB2.remark == null) {
                            detailEntityB2.remark = ((String) arrayList2.get(i28)).replace("订单详情", "");
                        }
                        if (str5.equals(detailEntityB2.remark)) {
                            w.K("[auto]非京东账单");
                            return null;
                        }
                        if (parserModel2.shop == null) {
                            parserModel2.shop = detailEntityB2.remark;
                        }
                    }
                    if (str4.contains("+")) {
                        detailEntityB2.detailType = 1;
                    }
                }
            }
            str = str5;
            i12 = i20;
            str2 = str6;
            i14 = i19;
            i20 = i12 + 1;
            i19 = i14;
            str5 = str;
            str6 = str2;
            i16 = 1;
            i17 = 0;
        }
        if (!this.f38a) {
            return null;
        }
        String str10 = parserModel2.account;
        if (str10 != null && str10.contains("白条")) {
            parserModel2.account = "京东白条";
        }
        String str11 = parserModel2.account2;
        if (str11 != null && str11.contains("白条")) {
            parserModel2.account2 = "京东白条";
        }
        if (parserModel2.shop == null) {
            parserModel2.shop = detailEntityB2.remark;
        }
        parserModel2.entity = detailEntityB2;
        return parserModel2;
    }

    /* JADX WARN: Code duplicated, block: B:168:0x0358 A[PHI: r21 r22
  0x0358: PHI (r21v7 java.lang.String) = (r21v2 java.lang.String), (r21v10 java.lang.String) binds: [B:150:0x02ed, B:146:0x02e5] A[DONT_GENERATE, DONT_INLINE]
  0x0358: PHI (r22v8 java.lang.String) = (r22v3 java.lang.String), (r22v9 java.lang.String) binds: [B:150:0x02ed, B:146:0x02e5] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:170:0x0368  */
    /* JADX WARN: Code duplicated, block: B:174:0x0385  */
    /* JADX WARN: Code duplicated, block: B:183:0x03b2  */
    /* JADX WARN: Code duplicated, block: B:185:0x03b8 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:209:0x0477  */
    /* JADX WARN: Code duplicated, block: B:211:0x047f A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:213:0x04b2  */
    /* JADX WARN: Code duplicated, block: B:215:0x04bc A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:227:0x052c  */
    /* JADX WARN: Code duplicated, block: B:229:0x0534 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:233:0x0550  */
    /* JADX WARN: Code duplicated, block: B:235:0x0558 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:241:0x0579  */
    /* JADX WARN: Code duplicated, block: B:254:0x05b7  */
    /* JADX WARN: Code duplicated, block: B:255:0x05bb  */
    /* JADX WARN: Code duplicated, block: B:257:0x05c4 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:259:0x05d1  */
    /* JADX WARN: Code duplicated, block: B:261:0x05d7 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:271:0x0600  */
    /* JADX WARN: Code duplicated, block: B:273:0x0606  */
    private final ParserModel P(ArrayList arrayList, int i10) {
        String str;
        int i11 = 0;
        String str2 = null;
        String str3;
        int i12;
        int i13;
        Date dateL;
        int i14;
        String str4;
        String str5;
        int i15;
        int i16;
        String str6;
        int i17;
        int i18;
        int i19;
        if (arrayList.size() == 0) {
            return null;
        }
        String str7 = "美团订单";
        String str8 = "交易成功";
        String str9 = "支付成功";
        String str10 = "美团月付";
        if (k0.a.D("账单详情", arrayList) && k0.a.D("单号", arrayList) && k0.a.D("交易详情", arrayList)) {
            String str11 = "还款成功";
            if (k0.a.q("支付成功", arrayList) || k0.a.q("交易成功", arrayList) || arrayList.contains("还款成功")) {
                w.E("[auto] MeituanDetailParser parsePay " + arrayList.toString());
                ParserModel parserModel = new ParserModel("com.sankuai.meituan");
                DetailEntity detailEntityB = b();
                int i20 = 0;
                while (i20 < arrayList.size()) {
                    String strTrim = ((String) arrayList.get(i20)).trim();
                    boolean z4 = i20 < arrayList.size() + (-1);
                    if ((str9.equals(strTrim) || str8.equals(strTrim)) && z4) {
                        i14 = i20;
                        int i21 = i14 + 1;
                        str4 = str8;
                        str5 = str9;
                        if (((String) arrayList.get(i21)).contains(".")) {
                            String strI = com.ledger.jz.core.util.d.i((String) arrayList.get(i21));
                            if (e.t(strI)) {
                                m(detailEntityB, strI);
                                int i22 = i14 + 2;
                                if (i22 < arrayList.size()) {
                                    String str12 = (String) arrayList.get(i22);
                                    parserModel.account = str12;
                                    if (str12.contains("已优惠") && (i15 = i14 + 3) < arrayList.size()) {
                                        String str13 = (String) arrayList.get(i15);
                                        parserModel.account = str13;
                                        if (str13.length() < 3 && (i16 = i14 + 4) < arrayList.size()) {
                                            parserModel.account = (String) arrayList.get(i16);
                                        }
                                    }
                                }
                                String str14 = parserModel.account;
                                if (str14 != null && str14.contains("美团月付")) {
                                    parserModel.account = "美团月付";
                                }
                            }
                        }
                        str6 = str11;
                        i20 = i14 + 1;
                        str9 = str5;
                        str8 = str4;
                        str11 = str6;
                    } else {
                        i14 = i20;
                        str4 = str8;
                        str5 = str9;
                    }
                    if (str11.equals(strTrim) && z4) {
                        String strI2 = com.ledger.jz.core.util.d.i((String) arrayList.get(i14 + 1));
                        if (e.t(strI2)) {
                            m(detailEntityB, strI2);
                            detailEntityB.detailType = 2;
                            parserModel.account = "";
                            parserModel.account2 = "美团月付";
                            detailEntityB.remark = "美团月付还款";
                        }
                        str6 = str11;
                    } else {
                        str6 = str11;
                        if ((strTrim.startsWith("支付成功 ¥") || strTrim.startsWith("交易成功 ¥")) && z4) {
                            String strReplace = strTrim.replace("支付成功 ¥", "").replace("交易成功 ¥", "");
                            if (e.t(strReplace)) {
                                m(detailEntityB, strReplace);
                                String str15 = (String) arrayList.get(i14 + 1);
                                if (!"支付方式".equals(str15) && !"支付优惠".equals(str15) && !"支付渠道".equals(str15)) {
                                    parserModel.account = str15;
                                    if (str15.contains("已优惠") && (i17 = i14 + 2) < arrayList.size()) {
                                        String str16 = (String) arrayList.get(i17);
                                        parserModel.account = str16;
                                        if (str16.length() < 2 && (i18 = i14 + 3) < arrayList.size()) {
                                            parserModel.account = (String) arrayList.get(i18);
                                        }
                                    }
                                    String str17 = parserModel.account;
                                    if (str17 != null && str17.contains("美团月付")) {
                                        parserModel.account = "美团月付";
                                    }
                                }
                            }
                        } else if (("支付方式".equals(strTrim) || "支付渠道".equals(strTrim)) && z4) {
                            String str18 = (String) arrayList.get(i14 + 1);
                            if (i(str18) && (i19 = i14 + 2) < arrayList.size()) {
                                str18 = (String) arrayList.get(i19);
                            }
                            parserModel.account = str18;
                        } else if ("支付优惠".equals(strTrim) && z4 && detailEntityB.detailType == 0) {
                            String strReplace2 = ((String) arrayList.get(i14 + 1)).replace("¥", "").replace("-", "");
                            if (e.t(strReplace2)) {
                                detailEntityB.preferentialAmount = com.ledger.jz.core.util.d.B(strReplace2);
                            }
                        }
                    }
                    i20 = i14 + 1;
                    str9 = str5;
                    str8 = str4;
                    str11 = str6;
                }
                if (!this.f38a) {
                    return null;
                }
                if (e.j(detailEntityB.amount)) {
                    parserModel.isSamePay = true;
                }
                if (detailEntityB.remark == null) {
                    detailEntityB.remark = "美团订单";
                }
                parserModel.shop = detailEntityB.remark;
                parserModel.entity = detailEntityB;
                return parserModel;
            }
        }
        String str19 = "交易成功";
        String str20 = "支付成功";
        w.E("[auto] MeituanDetailParser parse type 0 " + arrayList.toString());
        ParserModel parserModel2 = new ParserModel("com.sankuai.meituan");
        DetailEntity detailEntityB2 = b();
        int i23 = 0;
        while (i23 < arrayList.size()) {
            String strTrim2 = ((String) arrayList.get(i23)).trim();
            String str21 = str20;
            boolean z7 = i23 < arrayList.size() + (-1);
            boolean z10 = i23 > 0;
            str20 = str21;
            if (str21.equals(strTrim2)) {
                str = str7;
            } else {
                str = str7;
                if (!"先用后付自动扣款成功".equals(strTrim2) && !"退款成功".equals(strTrim2) && !"全部退款".equals(strTrim2) && !"已全额退款".equals(strTrim2)) {
                    String str22 = str19;
                    if (str22.equals(strTrim2)) {
                        str19 = str22;
                    } else {
                        str19 = str22;
                        if (!"亲友支付成功".equals(strTrim2) && !"退款".equals(strTrim2) && !strTrim2.startsWith("已退款")) {
                            i11 = i23;
                            if ("支付时间".equals(strTrim2)) {
                                dateL = o1.h.l(strTrim2.replace("交易时间", ""), "yyyy-MM-dd HH:mm:ss");
                                detailEntityB2.time = dateL;
                                if (dateL == null && z7) {
                                    detailEntityB2.time = e.f((String) arrayList.get(i11 + 1), "yyyy-MM-dd HH:mm:ss");
                                }
                            } else {
                                str3 = str10;
                                if (detailEntityB2.time != null && strTrim2.endsWith("时间")) {
                                    Date dateL2 = o1.h.l(strTrim2.replace("交易时间", ""), "yyyy-MM-dd HH:mm:ss");
                                    detailEntityB2.time = dateL2;
                                    if (dateL2 == null && z7) {
                                        detailEntityB2.time = e.f((String) arrayList.get(i11 + 1), "yyyy-MM-dd HH:mm:ss");
                                    }
                                } else if (!"支付方式".equals(strTrim2) && z7) {
                                    int i24 = i11 + 1;
                                    parserModel2.account = (String) arrayList.get(i24);
                                    int i25 = i11 + 2;
                                    if (i25 < arrayList.size()) {
                                        String str23 = (String) arrayList.get(i24);
                                        if ((str23 == null || str23.trim().isEmpty()) ? false : Pattern.compile("\\d+(?:\\.\\d{1,2})?$").matcher(str23.trim()).find()) {
                                            String str24 = (String) arrayList.get(i25);
                                            if ((str24 == null || str24.trim().isEmpty()) ? false : Pattern.compile("\\d+(?:\\.\\d{1,2})?$").matcher(str24.trim()).find()) {
                                                String strU = u((String) arrayList.get(i24));
                                                String strU2 = u((String) arrayList.get(i25));
                                                if (e.t(strU) && e.t(strU2)) {
                                                    ArrayList arrayList2 = new ArrayList(2);
                                                    parserModel2.multiAccount = arrayList2;
                                                    arrayList2.add(new g(((String) arrayList.get(i24)).replace(strU, ""), com.ledger.jz.core.util.d.B(strU)));
                                                    parserModel2.multiAccount.add(new g(((String) arrayList.get(i25)).replace(strU2, ""), com.ledger.jz.core.util.d.B(strU2)));
                                                    parserModel2.account = null;
                                                }
                                            }
                                        }
                                    }
                                } else if (!"还款详情".equals(strTrim2) && z7) {
                                    detailEntityB2.detailType = 2;
                                    parserModel2.account2 = detailEntityB2.remark;
                                    parserModel2.shop = androidx.appcompat.app.f.q(new StringBuilder(), detailEntityB2.remark, "还款");
                                    detailEntityB2.remark += ((String) arrayList.get(i11 + 1));
                                } else if (!"备注".equals(strTrim2) && z7) {
                                    String str25 = (String) arrayList.get(i11 + 1);
                                    detailEntityB2.remark = str25;
                                    if ("充值".equals(str25)) {
                                        detailEntityB2.detailType = 2;
                                        parserModel2.account2 = "美团零钱";
                                        detailEntityB2.remark = parserModel2.account2 + detailEntityB2.remark;
                                    } else if ("提现".equals(detailEntityB2.remark) || detailEntityB2.remark.startsWith("提现至")) {
                                        detailEntityB2.detailType = 2;
                                        parserModel2.account = "美团零钱";
                                        if (detailEntityB2.remark.startsWith("提现至")) {
                                            parserModel2.account2 = detailEntityB2.remark.replace("提现至", "");
                                        }
                                        detailEntityB2.remark = parserModel2.account + detailEntityB2.remark;
                                    }
                                } else if (!"入账金额".equals(strTrim2) && z7) {
                                    String strReplace3 = ((String) arrayList.get(i11 + 1)).replace("+", "");
                                    if (e.t(strReplace3)) {
                                        m(detailEntityB2, strReplace3);
                                        detailEntityB2.detailType = 1;
                                    }
                                } else if ("出账金额".equals(strTrim2) || !z7) {
                                    if (!"交易类型".equals(strTrim2) && (i13 = i11 - 2) >= 0) {
                                        String strReplace4 = ((String) arrayList.get(i13)).replace("-", "").replace("+", "").replace(",", "");
                                        if (e.t(strReplace4)) {
                                            m(detailEntityB2, strReplace4);
                                            if (((String) arrayList.get(i13)).contains("+")) {
                                                detailEntityB2.detailType = 1;
                                                if (parserModel2.account2 == null) {
                                                    parserModel2.account2 = "美团零钱";
                                                }
                                            } else if (parserModel2.account == null) {
                                                parserModel2.account = "美团零钱";
                                            }
                                        }
                                    } else if (!"退款至".equals(strTrim2) && z7) {
                                        parserModel2.account2 = (String) arrayList.get(i11 + 1);
                                    } else if (!"支付优惠".equals(strTrim2) && z7 && this.f38a && detailEntityB2.detailType == 0) {
                                        String strI3 = com.ledger.jz.core.util.d.i((String) arrayList.get(i11 + 1));
                                        if (strI3 != null) {
                                            String strReplace5 = strI3.replace("-", "");
                                            if (e.t(strReplace5)) {
                                                detailEntityB2.preferentialAmount = com.ledger.jz.core.util.d.B(strReplace5);
                                            }
                                        }
                                    } else if ("订单详情".equals(strTrim2) && (i12 = i11 + 2) < arrayList.size()) {
                                        String strReplace6 = ((String) arrayList.get(i12)).replace("订单详情", "");
                                        detailEntityB2.remark = strReplace6;
                                        str2 = str3;
                                        if (strReplace6.contains(str2) && detailEntityB2.remark.contains("还款")) {
                                            detailEntityB2.detailType = 2;
                                            parserModel2.account2 = str2;
                                            parserModel2.shop = "还款";
                                        }
                                    }
                                    str2 = str3;
                                } else {
                                    String strReplace7 = ((String) arrayList.get(i11 + 1)).replace("-", "");
                                    if (e.t(strReplace7)) {
                                        m(detailEntityB2, strReplace7);
                                    }
                                }
                                str2 = str3;
                            }
                        }
                        str10 = str2;
                        i23 = i11 + 1;
                        str7 = str;
                    }
                }
                str2 = str10;
                str10 = str2;
                i23 = i11 + 1;
                str7 = str;
            }
            if (z10) {
                String str26 = (String) arrayList.get(i23 - 1);
                String strReplace8 = str26.replace("+", "").replace("-", "").replace(",", "");
                if (e.t(strReplace8)) {
                    m(detailEntityB2, strReplace8);
                    if (i23 >= 2) {
                        String strReplace9 = ((String) arrayList.get(i23 - 2)).replace("订单详情", "");
                        detailEntityB2.remark = strReplace9;
                        parserModel2.shop = strReplace9;
                        if (str10.equals(strReplace9)) {
                            detailEntityB2.detailType = 2;
                            parserModel2.account2 = detailEntityB2.remark;
                            String strQ = androidx.appcompat.app.f.q(new StringBuilder(), detailEntityB2.remark, "还款");
                            parserModel2.shop = strQ;
                            detailEntityB2.remark = strQ;
                        } else if ("信用卡还款".equals(detailEntityB2.remark)) {
                            detailEntityB2.detailType = 2;
                        }
                    }
                    if (str26.contains("+")) {
                        detailEntityB2.detailType = 1;
                    }
                }
                i11 = i23;
            } else {
                i11 = i23;
                if ("支付时间".equals(strTrim2)) {
                    dateL = o1.h.l(strTrim2.replace("交易时间", ""), "yyyy-MM-dd HH:mm:ss");
                    detailEntityB2.time = dateL;
                    if (dateL == null) {
                        detailEntityB2.time = e.f((String) arrayList.get(i11 + 1), "yyyy-MM-dd HH:mm:ss");
                    }
                } else {
                    str3 = str10;
                    if (detailEntityB2.time != null) {
                        if (!"支付方式".equals(strTrim2)) {
                            if (!"还款详情".equals(strTrim2)) {
                                if (!"备注".equals(strTrim2)) {
                                    if (!"入账金额".equals(strTrim2)) {
                                        if ("出账金额".equals(strTrim2)) {
                                        }
                                        if (!"交易类型".equals(strTrim2)) {
                                            if (!"退款至".equals(strTrim2)) {
                                                if (!"支付优惠".equals(strTrim2)) {
                                                    if ("订单详情".equals(strTrim2)) {
                                                        str2 = str3;
                                                    } else {
                                                        str2 = str3;
                                                    }
                                                } else if ("订单详情".equals(strTrim2)) {
                                                    str2 = str3;
                                                } else {
                                                    str2 = str3;
                                                }
                                            } else if (!"支付优惠".equals(strTrim2)) {
                                                if ("订单详情".equals(strTrim2)) {
                                                    str2 = str3;
                                                } else {
                                                    str2 = str3;
                                                }
                                            } else if ("订单详情".equals(strTrim2)) {
                                                str2 = str3;
                                            } else {
                                                str2 = str3;
                                            }
                                        } else if (!"退款至".equals(strTrim2)) {
                                            if (!"支付优惠".equals(strTrim2)) {
                                                if ("订单详情".equals(strTrim2)) {
                                                    str2 = str3;
                                                } else {
                                                    str2 = str3;
                                                }
                                            } else if ("订单详情".equals(strTrim2)) {
                                                str2 = str3;
                                            } else {
                                                str2 = str3;
                                            }
                                        } else if (!"支付优惠".equals(strTrim2)) {
                                            if ("订单详情".equals(strTrim2)) {
                                                str2 = str3;
                                            } else {
                                                str2 = str3;
                                            }
                                        } else if ("订单详情".equals(strTrim2)) {
                                            str2 = str3;
                                        } else {
                                            str2 = str3;
                                        }
                                    } else {
                                        if ("出账金额".equals(strTrim2)) {
                                        }
                                        if (!"交易类型".equals(strTrim2)) {
                                            if (!"退款至".equals(strTrim2)) {
                                                if (!"支付优惠".equals(strTrim2)) {
                                                    if ("订单详情".equals(strTrim2)) {
                                                        str2 = str3;
                                                    } else {
                                                        str2 = str3;
                                                    }
                                                } else if ("订单详情".equals(strTrim2)) {
                                                    str2 = str3;
                                                } else {
                                                    str2 = str3;
                                                }
                                            } else if (!"支付优惠".equals(strTrim2)) {
                                                if ("订单详情".equals(strTrim2)) {
                                                    str2 = str3;
                                                } else {
                                                    str2 = str3;
                                                }
                                            } else if ("订单详情".equals(strTrim2)) {
                                                str2 = str3;
                                            } else {
                                                str2 = str3;
                                            }
                                        } else if (!"退款至".equals(strTrim2)) {
                                            if (!"支付优惠".equals(strTrim2)) {
                                                if ("订单详情".equals(strTrim2)) {
                                                    str2 = str3;
                                                } else {
                                                    str2 = str3;
                                                }
                                            } else if ("订单详情".equals(strTrim2)) {
                                                str2 = str3;
                                            } else {
                                                str2 = str3;
                                            }
                                        } else if (!"支付优惠".equals(strTrim2)) {
                                            if ("订单详情".equals(strTrim2)) {
                                                str2 = str3;
                                            } else {
                                                str2 = str3;
                                            }
                                        } else if ("订单详情".equals(strTrim2)) {
                                            str2 = str3;
                                        } else {
                                            str2 = str3;
                                        }
                                    }
                                } else if (!"入账金额".equals(strTrim2)) {
                                    if ("出账金额".equals(strTrim2)) {
                                    }
                                    if (!"交易类型".equals(strTrim2)) {
                                        if (!"退款至".equals(strTrim2)) {
                                            if (!"支付优惠".equals(strTrim2)) {
                                                if ("订单详情".equals(strTrim2)) {
                                                    str2 = str3;
                                                } else {
                                                    str2 = str3;
                                                }
                                            } else if ("订单详情".equals(strTrim2)) {
                                                str2 = str3;
                                            } else {
                                                str2 = str3;
                                            }
                                        } else if (!"支付优惠".equals(strTrim2)) {
                                            if ("订单详情".equals(strTrim2)) {
                                                str2 = str3;
                                            } else {
                                                str2 = str3;
                                            }
                                        } else if ("订单详情".equals(strTrim2)) {
                                            str2 = str3;
                                        } else {
                                            str2 = str3;
                                        }
                                    } else if (!"退款至".equals(strTrim2)) {
                                        if (!"支付优惠".equals(strTrim2)) {
                                            if ("订单详情".equals(strTrim2)) {
                                                str2 = str3;
                                            } else {
                                                str2 = str3;
                                            }
                                        } else if ("订单详情".equals(strTrim2)) {
                                            str2 = str3;
                                        } else {
                                            str2 = str3;
                                        }
                                    } else if (!"支付优惠".equals(strTrim2)) {
                                        if ("订单详情".equals(strTrim2)) {
                                            str2 = str3;
                                        } else {
                                            str2 = str3;
                                        }
                                    } else if ("订单详情".equals(strTrim2)) {
                                        str2 = str3;
                                    } else {
                                        str2 = str3;
                                    }
                                } else {
                                    if ("出账金额".equals(strTrim2)) {
                                    }
                                    if (!"交易类型".equals(strTrim2)) {
                                        if (!"退款至".equals(strTrim2)) {
                                            if (!"支付优惠".equals(strTrim2)) {
                                                if ("订单详情".equals(strTrim2)) {
                                                    str2 = str3;
                                                } else {
                                                    str2 = str3;
                                                }
                                            } else if ("订单详情".equals(strTrim2)) {
                                                str2 = str3;
                                            } else {
                                                str2 = str3;
                                            }
                                        } else if (!"支付优惠".equals(strTrim2)) {
                                            if ("订单详情".equals(strTrim2)) {
                                                str2 = str3;
                                            } else {
                                                str2 = str3;
                                            }
                                        } else if ("订单详情".equals(strTrim2)) {
                                            str2 = str3;
                                        } else {
                                            str2 = str3;
                                        }
                                    } else if (!"退款至".equals(strTrim2)) {
                                        if (!"支付优惠".equals(strTrim2)) {
                                            if ("订单详情".equals(strTrim2)) {
                                                str2 = str3;
                                            } else {
                                                str2 = str3;
                                            }
                                        } else if ("订单详情".equals(strTrim2)) {
                                            str2 = str3;
                                        } else {
                                            str2 = str3;
                                        }
                                    } else if (!"支付优惠".equals(strTrim2)) {
                                        if ("订单详情".equals(strTrim2)) {
                                            str2 = str3;
                                        } else {
                                            str2 = str3;
                                        }
                                    } else if ("订单详情".equals(strTrim2)) {
                                        str2 = str3;
                                    } else {
                                        str2 = str3;
                                    }
                                }
                            } else if (!"备注".equals(strTrim2)) {
                                if (!"入账金额".equals(strTrim2)) {
                                    if ("出账金额".equals(strTrim2)) {
                                    }
                                    if (!"交易类型".equals(strTrim2)) {
                                        if (!"退款至".equals(strTrim2)) {
                                            if (!"支付优惠".equals(strTrim2)) {
                                                if ("订单详情".equals(strTrim2)) {
                                                    str2 = str3;
                                                } else {
                                                    str2 = str3;
                                                }
                                            } else if ("订单详情".equals(strTrim2)) {
                                                str2 = str3;
                                            } else {
                                                str2 = str3;
                                            }
                                        } else if (!"支付优惠".equals(strTrim2)) {
                                            if ("订单详情".equals(strTrim2)) {
                                                str2 = str3;
                                            } else {
                                                str2 = str3;
                                            }
                                        } else if ("订单详情".equals(strTrim2)) {
                                            str2 = str3;
                                        } else {
                                            str2 = str3;
                                        }
                                    } else if (!"退款至".equals(strTrim2)) {
                                        if (!"支付优惠".equals(strTrim2)) {
                                            if ("订单详情".equals(strTrim2)) {
                                                str2 = str3;
                                            } else {
                                                str2 = str3;
                                            }
                                        } else if ("订单详情".equals(strTrim2)) {
                                            str2 = str3;
                                        } else {
                                            str2 = str3;
                                        }
                                    } else if (!"支付优惠".equals(strTrim2)) {
                                        if ("订单详情".equals(strTrim2)) {
                                            str2 = str3;
                                        } else {
                                            str2 = str3;
                                        }
                                    } else if ("订单详情".equals(strTrim2)) {
                                        str2 = str3;
                                    } else {
                                        str2 = str3;
                                    }
                                } else {
                                    if ("出账金额".equals(strTrim2)) {
                                    }
                                    if (!"交易类型".equals(strTrim2)) {
                                        if (!"退款至".equals(strTrim2)) {
                                            if (!"支付优惠".equals(strTrim2)) {
                                                if ("订单详情".equals(strTrim2)) {
                                                    str2 = str3;
                                                } else {
                                                    str2 = str3;
                                                }
                                            } else if ("订单详情".equals(strTrim2)) {
                                                str2 = str3;
                                            } else {
                                                str2 = str3;
                                            }
                                        } else if (!"支付优惠".equals(strTrim2)) {
                                            if ("订单详情".equals(strTrim2)) {
                                                str2 = str3;
                                            } else {
                                                str2 = str3;
                                            }
                                        } else if ("订单详情".equals(strTrim2)) {
                                            str2 = str3;
                                        } else {
                                            str2 = str3;
                                        }
                                    } else if (!"退款至".equals(strTrim2)) {
                                        if (!"支付优惠".equals(strTrim2)) {
                                            if ("订单详情".equals(strTrim2)) {
                                                str2 = str3;
                                            } else {
                                                str2 = str3;
                                            }
                                        } else if ("订单详情".equals(strTrim2)) {
                                            str2 = str3;
                                        } else {
                                            str2 = str3;
                                        }
                                    } else if (!"支付优惠".equals(strTrim2)) {
                                        if ("订单详情".equals(strTrim2)) {
                                            str2 = str3;
                                        } else {
                                            str2 = str3;
                                        }
                                    } else if ("订单详情".equals(strTrim2)) {
                                        str2 = str3;
                                    } else {
                                        str2 = str3;
                                    }
                                }
                            } else if (!"入账金额".equals(strTrim2)) {
                                if ("出账金额".equals(strTrim2)) {
                                }
                                if (!"交易类型".equals(strTrim2)) {
                                    if (!"退款至".equals(strTrim2)) {
                                        if (!"支付优惠".equals(strTrim2)) {
                                            if ("订单详情".equals(strTrim2)) {
                                                str2 = str3;
                                            } else {
                                                str2 = str3;
                                            }
                                        } else if ("订单详情".equals(strTrim2)) {
                                            str2 = str3;
                                        } else {
                                            str2 = str3;
                                        }
                                    } else if (!"支付优惠".equals(strTrim2)) {
                                        if ("订单详情".equals(strTrim2)) {
                                            str2 = str3;
                                        } else {
                                            str2 = str3;
                                        }
                                    } else if ("订单详情".equals(strTrim2)) {
                                        str2 = str3;
                                    } else {
                                        str2 = str3;
                                    }
                                } else if (!"退款至".equals(strTrim2)) {
                                    if (!"支付优惠".equals(strTrim2)) {
                                        if ("订单详情".equals(strTrim2)) {
                                            str2 = str3;
                                        } else {
                                            str2 = str3;
                                        }
                                    } else if ("订单详情".equals(strTrim2)) {
                                        str2 = str3;
                                    } else {
                                        str2 = str3;
                                    }
                                } else if (!"支付优惠".equals(strTrim2)) {
                                    if ("订单详情".equals(strTrim2)) {
                                        str2 = str3;
                                    } else {
                                        str2 = str3;
                                    }
                                } else if ("订单详情".equals(strTrim2)) {
                                    str2 = str3;
                                } else {
                                    str2 = str3;
                                }
                            } else {
                                if ("出账金额".equals(strTrim2)) {
                                }
                                if (!"交易类型".equals(strTrim2)) {
                                    if (!"退款至".equals(strTrim2)) {
                                        if (!"支付优惠".equals(strTrim2)) {
                                            if ("订单详情".equals(strTrim2)) {
                                                str2 = str3;
                                            } else {
                                                str2 = str3;
                                            }
                                        } else if ("订单详情".equals(strTrim2)) {
                                            str2 = str3;
                                        } else {
                                            str2 = str3;
                                        }
                                    } else if (!"支付优惠".equals(strTrim2)) {
                                        if ("订单详情".equals(strTrim2)) {
                                            str2 = str3;
                                        } else {
                                            str2 = str3;
                                        }
                                    } else if ("订单详情".equals(strTrim2)) {
                                        str2 = str3;
                                    } else {
                                        str2 = str3;
                                    }
                                } else if (!"退款至".equals(strTrim2)) {
                                    if (!"支付优惠".equals(strTrim2)) {
                                        if ("订单详情".equals(strTrim2)) {
                                            str2 = str3;
                                        } else {
                                            str2 = str3;
                                        }
                                    } else if ("订单详情".equals(strTrim2)) {
                                        str2 = str3;
                                    } else {
                                        str2 = str3;
                                    }
                                } else if (!"支付优惠".equals(strTrim2)) {
                                    if ("订单详情".equals(strTrim2)) {
                                        str2 = str3;
                                    } else {
                                        str2 = str3;
                                    }
                                } else if ("订单详情".equals(strTrim2)) {
                                    str2 = str3;
                                } else {
                                    str2 = str3;
                                }
                            }
                        } else if (!"还款详情".equals(strTrim2)) {
                            if (!"备注".equals(strTrim2)) {
                                if (!"入账金额".equals(strTrim2)) {
                                    if ("出账金额".equals(strTrim2)) {
                                    }
                                    if (!"交易类型".equals(strTrim2)) {
                                        if (!"退款至".equals(strTrim2)) {
                                            if (!"支付优惠".equals(strTrim2)) {
                                                if ("订单详情".equals(strTrim2)) {
                                                    str2 = str3;
                                                } else {
                                                    str2 = str3;
                                                }
                                            } else if ("订单详情".equals(strTrim2)) {
                                                str2 = str3;
                                            } else {
                                                str2 = str3;
                                            }
                                        } else if (!"支付优惠".equals(strTrim2)) {
                                            if ("订单详情".equals(strTrim2)) {
                                                str2 = str3;
                                            } else {
                                                str2 = str3;
                                            }
                                        } else if ("订单详情".equals(strTrim2)) {
                                            str2 = str3;
                                        } else {
                                            str2 = str3;
                                        }
                                    } else if (!"退款至".equals(strTrim2)) {
                                        if (!"支付优惠".equals(strTrim2)) {
                                            if ("订单详情".equals(strTrim2)) {
                                                str2 = str3;
                                            } else {
                                                str2 = str3;
                                            }
                                        } else if ("订单详情".equals(strTrim2)) {
                                            str2 = str3;
                                        } else {
                                            str2 = str3;
                                        }
                                    } else if (!"支付优惠".equals(strTrim2)) {
                                        if ("订单详情".equals(strTrim2)) {
                                            str2 = str3;
                                        } else {
                                            str2 = str3;
                                        }
                                    } else if ("订单详情".equals(strTrim2)) {
                                        str2 = str3;
                                    } else {
                                        str2 = str3;
                                    }
                                } else {
                                    if ("出账金额".equals(strTrim2)) {
                                    }
                                    if (!"交易类型".equals(strTrim2)) {
                                        if (!"退款至".equals(strTrim2)) {
                                            if (!"支付优惠".equals(strTrim2)) {
                                                if ("订单详情".equals(strTrim2)) {
                                                    str2 = str3;
                                                } else {
                                                    str2 = str3;
                                                }
                                            } else if ("订单详情".equals(strTrim2)) {
                                                str2 = str3;
                                            } else {
                                                str2 = str3;
                                            }
                                        } else if (!"支付优惠".equals(strTrim2)) {
                                            if ("订单详情".equals(strTrim2)) {
                                                str2 = str3;
                                            } else {
                                                str2 = str3;
                                            }
                                        } else if ("订单详情".equals(strTrim2)) {
                                            str2 = str3;
                                        } else {
                                            str2 = str3;
                                        }
                                    } else if (!"退款至".equals(strTrim2)) {
                                        if (!"支付优惠".equals(strTrim2)) {
                                            if ("订单详情".equals(strTrim2)) {
                                                str2 = str3;
                                            } else {
                                                str2 = str3;
                                            }
                                        } else if ("订单详情".equals(strTrim2)) {
                                            str2 = str3;
                                        } else {
                                            str2 = str3;
                                        }
                                    } else if (!"支付优惠".equals(strTrim2)) {
                                        if ("订单详情".equals(strTrim2)) {
                                            str2 = str3;
                                        } else {
                                            str2 = str3;
                                        }
                                    } else if ("订单详情".equals(strTrim2)) {
                                        str2 = str3;
                                    } else {
                                        str2 = str3;
                                    }
                                }
                            } else if (!"入账金额".equals(strTrim2)) {
                                if ("出账金额".equals(strTrim2)) {
                                }
                                if (!"交易类型".equals(strTrim2)) {
                                    if (!"退款至".equals(strTrim2)) {
                                        if (!"支付优惠".equals(strTrim2)) {
                                            if ("订单详情".equals(strTrim2)) {
                                                str2 = str3;
                                            } else {
                                                str2 = str3;
                                            }
                                        } else if ("订单详情".equals(strTrim2)) {
                                            str2 = str3;
                                        } else {
                                            str2 = str3;
                                        }
                                    } else if (!"支付优惠".equals(strTrim2)) {
                                        if ("订单详情".equals(strTrim2)) {
                                            str2 = str3;
                                        } else {
                                            str2 = str3;
                                        }
                                    } else if ("订单详情".equals(strTrim2)) {
                                        str2 = str3;
                                    } else {
                                        str2 = str3;
                                    }
                                } else if (!"退款至".equals(strTrim2)) {
                                    if (!"支付优惠".equals(strTrim2)) {
                                        if ("订单详情".equals(strTrim2)) {
                                            str2 = str3;
                                        } else {
                                            str2 = str3;
                                        }
                                    } else if ("订单详情".equals(strTrim2)) {
                                        str2 = str3;
                                    } else {
                                        str2 = str3;
                                    }
                                } else if (!"支付优惠".equals(strTrim2)) {
                                    if ("订单详情".equals(strTrim2)) {
                                        str2 = str3;
                                    } else {
                                        str2 = str3;
                                    }
                                } else if ("订单详情".equals(strTrim2)) {
                                    str2 = str3;
                                } else {
                                    str2 = str3;
                                }
                            } else {
                                if ("出账金额".equals(strTrim2)) {
                                }
                                if (!"交易类型".equals(strTrim2)) {
                                    if (!"退款至".equals(strTrim2)) {
                                        if (!"支付优惠".equals(strTrim2)) {
                                            if ("订单详情".equals(strTrim2)) {
                                                str2 = str3;
                                            } else {
                                                str2 = str3;
                                            }
                                        } else if ("订单详情".equals(strTrim2)) {
                                            str2 = str3;
                                        } else {
                                            str2 = str3;
                                        }
                                    } else if (!"支付优惠".equals(strTrim2)) {
                                        if ("订单详情".equals(strTrim2)) {
                                            str2 = str3;
                                        } else {
                                            str2 = str3;
                                        }
                                    } else if ("订单详情".equals(strTrim2)) {
                                        str2 = str3;
                                    } else {
                                        str2 = str3;
                                    }
                                } else if (!"退款至".equals(strTrim2)) {
                                    if (!"支付优惠".equals(strTrim2)) {
                                        if ("订单详情".equals(strTrim2)) {
                                            str2 = str3;
                                        } else {
                                            str2 = str3;
                                        }
                                    } else if ("订单详情".equals(strTrim2)) {
                                        str2 = str3;
                                    } else {
                                        str2 = str3;
                                    }
                                } else if (!"支付优惠".equals(strTrim2)) {
                                    if ("订单详情".equals(strTrim2)) {
                                        str2 = str3;
                                    } else {
                                        str2 = str3;
                                    }
                                } else if ("订单详情".equals(strTrim2)) {
                                    str2 = str3;
                                } else {
                                    str2 = str3;
                                }
                            }
                        } else if (!"备注".equals(strTrim2)) {
                            if (!"入账金额".equals(strTrim2)) {
                                if ("出账金额".equals(strTrim2)) {
                                }
                                if (!"交易类型".equals(strTrim2)) {
                                    if (!"退款至".equals(strTrim2)) {
                                        if (!"支付优惠".equals(strTrim2)) {
                                            if ("订单详情".equals(strTrim2)) {
                                                str2 = str3;
                                            } else {
                                                str2 = str3;
                                            }
                                        } else if ("订单详情".equals(strTrim2)) {
                                            str2 = str3;
                                        } else {
                                            str2 = str3;
                                        }
                                    } else if (!"支付优惠".equals(strTrim2)) {
                                        if ("订单详情".equals(strTrim2)) {
                                            str2 = str3;
                                        } else {
                                            str2 = str3;
                                        }
                                    } else if ("订单详情".equals(strTrim2)) {
                                        str2 = str3;
                                    } else {
                                        str2 = str3;
                                    }
                                } else if (!"退款至".equals(strTrim2)) {
                                    if (!"支付优惠".equals(strTrim2)) {
                                        if ("订单详情".equals(strTrim2)) {
                                            str2 = str3;
                                        } else {
                                            str2 = str3;
                                        }
                                    } else if ("订单详情".equals(strTrim2)) {
                                        str2 = str3;
                                    } else {
                                        str2 = str3;
                                    }
                                } else if (!"支付优惠".equals(strTrim2)) {
                                    if ("订单详情".equals(strTrim2)) {
                                        str2 = str3;
                                    } else {
                                        str2 = str3;
                                    }
                                } else if ("订单详情".equals(strTrim2)) {
                                    str2 = str3;
                                } else {
                                    str2 = str3;
                                }
                            } else {
                                if ("出账金额".equals(strTrim2)) {
                                }
                                if (!"交易类型".equals(strTrim2)) {
                                    if (!"退款至".equals(strTrim2)) {
                                        if (!"支付优惠".equals(strTrim2)) {
                                            if ("订单详情".equals(strTrim2)) {
                                                str2 = str3;
                                            } else {
                                                str2 = str3;
                                            }
                                        } else if ("订单详情".equals(strTrim2)) {
                                            str2 = str3;
                                        } else {
                                            str2 = str3;
                                        }
                                    } else if (!"支付优惠".equals(strTrim2)) {
                                        if ("订单详情".equals(strTrim2)) {
                                            str2 = str3;
                                        } else {
                                            str2 = str3;
                                        }
                                    } else if ("订单详情".equals(strTrim2)) {
                                        str2 = str3;
                                    } else {
                                        str2 = str3;
                                    }
                                } else if (!"退款至".equals(strTrim2)) {
                                    if (!"支付优惠".equals(strTrim2)) {
                                        if ("订单详情".equals(strTrim2)) {
                                            str2 = str3;
                                        } else {
                                            str2 = str3;
                                        }
                                    } else if ("订单详情".equals(strTrim2)) {
                                        str2 = str3;
                                    } else {
                                        str2 = str3;
                                    }
                                } else if (!"支付优惠".equals(strTrim2)) {
                                    if ("订单详情".equals(strTrim2)) {
                                        str2 = str3;
                                    } else {
                                        str2 = str3;
                                    }
                                } else if ("订单详情".equals(strTrim2)) {
                                    str2 = str3;
                                } else {
                                    str2 = str3;
                                }
                            }
                        } else if (!"入账金额".equals(strTrim2)) {
                            if ("出账金额".equals(strTrim2)) {
                            }
                            if (!"交易类型".equals(strTrim2)) {
                                if (!"退款至".equals(strTrim2)) {
                                    if (!"支付优惠".equals(strTrim2)) {
                                        if ("订单详情".equals(strTrim2)) {
                                            str2 = str3;
                                        } else {
                                            str2 = str3;
                                        }
                                    } else if ("订单详情".equals(strTrim2)) {
                                        str2 = str3;
                                    } else {
                                        str2 = str3;
                                    }
                                } else if (!"支付优惠".equals(strTrim2)) {
                                    if ("订单详情".equals(strTrim2)) {
                                        str2 = str3;
                                    } else {
                                        str2 = str3;
                                    }
                                } else if ("订单详情".equals(strTrim2)) {
                                    str2 = str3;
                                } else {
                                    str2 = str3;
                                }
                            } else if (!"退款至".equals(strTrim2)) {
                                if (!"支付优惠".equals(strTrim2)) {
                                    if ("订单详情".equals(strTrim2)) {
                                        str2 = str3;
                                    } else {
                                        str2 = str3;
                                    }
                                } else if ("订单详情".equals(strTrim2)) {
                                    str2 = str3;
                                } else {
                                    str2 = str3;
                                }
                            } else if (!"支付优惠".equals(strTrim2)) {
                                if ("订单详情".equals(strTrim2)) {
                                    str2 = str3;
                                } else {
                                    str2 = str3;
                                }
                            } else if ("订单详情".equals(strTrim2)) {
                                str2 = str3;
                            } else {
                                str2 = str3;
                            }
                        } else {
                            if ("出账金额".equals(strTrim2)) {
                            }
                            if (!"交易类型".equals(strTrim2)) {
                                if (!"退款至".equals(strTrim2)) {
                                    if (!"支付优惠".equals(strTrim2)) {
                                        if ("订单详情".equals(strTrim2)) {
                                            str2 = str3;
                                        } else {
                                            str2 = str3;
                                        }
                                    } else if ("订单详情".equals(strTrim2)) {
                                        str2 = str3;
                                    } else {
                                        str2 = str3;
                                    }
                                } else if (!"支付优惠".equals(strTrim2)) {
                                    if ("订单详情".equals(strTrim2)) {
                                        str2 = str3;
                                    } else {
                                        str2 = str3;
                                    }
                                } else if ("订单详情".equals(strTrim2)) {
                                    str2 = str3;
                                } else {
                                    str2 = str3;
                                }
                            } else if (!"退款至".equals(strTrim2)) {
                                if (!"支付优惠".equals(strTrim2)) {
                                    if ("订单详情".equals(strTrim2)) {
                                        str2 = str3;
                                    } else {
                                        str2 = str3;
                                    }
                                } else if ("订单详情".equals(strTrim2)) {
                                    str2 = str3;
                                } else {
                                    str2 = str3;
                                }
                            } else if (!"支付优惠".equals(strTrim2)) {
                                if ("订单详情".equals(strTrim2)) {
                                    str2 = str3;
                                } else {
                                    str2 = str3;
                                }
                            } else if ("订单详情".equals(strTrim2)) {
                                str2 = str3;
                            } else {
                                str2 = str3;
                            }
                        }
                    } else if (!"支付方式".equals(strTrim2)) {
                        if (!"还款详情".equals(strTrim2)) {
                            if (!"备注".equals(strTrim2)) {
                                if (!"入账金额".equals(strTrim2)) {
                                    if ("出账金额".equals(strTrim2)) {
                                    }
                                    if (!"交易类型".equals(strTrim2)) {
                                        if (!"退款至".equals(strTrim2)) {
                                            if (!"支付优惠".equals(strTrim2)) {
                                                if ("订单详情".equals(strTrim2)) {
                                                    str2 = str3;
                                                } else {
                                                    str2 = str3;
                                                }
                                            } else if ("订单详情".equals(strTrim2)) {
                                                str2 = str3;
                                            } else {
                                                str2 = str3;
                                            }
                                        } else if (!"支付优惠".equals(strTrim2)) {
                                            if ("订单详情".equals(strTrim2)) {
                                                str2 = str3;
                                            } else {
                                                str2 = str3;
                                            }
                                        } else if ("订单详情".equals(strTrim2)) {
                                            str2 = str3;
                                        } else {
                                            str2 = str3;
                                        }
                                    } else if (!"退款至".equals(strTrim2)) {
                                        if (!"支付优惠".equals(strTrim2)) {
                                            if ("订单详情".equals(strTrim2)) {
                                                str2 = str3;
                                            } else {
                                                str2 = str3;
                                            }
                                        } else if ("订单详情".equals(strTrim2)) {
                                            str2 = str3;
                                        } else {
                                            str2 = str3;
                                        }
                                    } else if (!"支付优惠".equals(strTrim2)) {
                                        if ("订单详情".equals(strTrim2)) {
                                            str2 = str3;
                                        } else {
                                            str2 = str3;
                                        }
                                    } else if ("订单详情".equals(strTrim2)) {
                                        str2 = str3;
                                    } else {
                                        str2 = str3;
                                    }
                                } else {
                                    if ("出账金额".equals(strTrim2)) {
                                    }
                                    if (!"交易类型".equals(strTrim2)) {
                                        if (!"退款至".equals(strTrim2)) {
                                            if (!"支付优惠".equals(strTrim2)) {
                                                if ("订单详情".equals(strTrim2)) {
                                                    str2 = str3;
                                                } else {
                                                    str2 = str3;
                                                }
                                            } else if ("订单详情".equals(strTrim2)) {
                                                str2 = str3;
                                            } else {
                                                str2 = str3;
                                            }
                                        } else if (!"支付优惠".equals(strTrim2)) {
                                            if ("订单详情".equals(strTrim2)) {
                                                str2 = str3;
                                            } else {
                                                str2 = str3;
                                            }
                                        } else if ("订单详情".equals(strTrim2)) {
                                            str2 = str3;
                                        } else {
                                            str2 = str3;
                                        }
                                    } else if (!"退款至".equals(strTrim2)) {
                                        if (!"支付优惠".equals(strTrim2)) {
                                            if ("订单详情".equals(strTrim2)) {
                                                str2 = str3;
                                            } else {
                                                str2 = str3;
                                            }
                                        } else if ("订单详情".equals(strTrim2)) {
                                            str2 = str3;
                                        } else {
                                            str2 = str3;
                                        }
                                    } else if (!"支付优惠".equals(strTrim2)) {
                                        if ("订单详情".equals(strTrim2)) {
                                            str2 = str3;
                                        } else {
                                            str2 = str3;
                                        }
                                    } else if ("订单详情".equals(strTrim2)) {
                                        str2 = str3;
                                    } else {
                                        str2 = str3;
                                    }
                                }
                            } else if (!"入账金额".equals(strTrim2)) {
                                if ("出账金额".equals(strTrim2)) {
                                }
                                if (!"交易类型".equals(strTrim2)) {
                                    if (!"退款至".equals(strTrim2)) {
                                        if (!"支付优惠".equals(strTrim2)) {
                                            if ("订单详情".equals(strTrim2)) {
                                                str2 = str3;
                                            } else {
                                                str2 = str3;
                                            }
                                        } else if ("订单详情".equals(strTrim2)) {
                                            str2 = str3;
                                        } else {
                                            str2 = str3;
                                        }
                                    } else if (!"支付优惠".equals(strTrim2)) {
                                        if ("订单详情".equals(strTrim2)) {
                                            str2 = str3;
                                        } else {
                                            str2 = str3;
                                        }
                                    } else if ("订单详情".equals(strTrim2)) {
                                        str2 = str3;
                                    } else {
                                        str2 = str3;
                                    }
                                } else if (!"退款至".equals(strTrim2)) {
                                    if (!"支付优惠".equals(strTrim2)) {
                                        if ("订单详情".equals(strTrim2)) {
                                            str2 = str3;
                                        } else {
                                            str2 = str3;
                                        }
                                    } else if ("订单详情".equals(strTrim2)) {
                                        str2 = str3;
                                    } else {
                                        str2 = str3;
                                    }
                                } else if (!"支付优惠".equals(strTrim2)) {
                                    if ("订单详情".equals(strTrim2)) {
                                        str2 = str3;
                                    } else {
                                        str2 = str3;
                                    }
                                } else if ("订单详情".equals(strTrim2)) {
                                    str2 = str3;
                                } else {
                                    str2 = str3;
                                }
                            } else {
                                if ("出账金额".equals(strTrim2)) {
                                }
                                if (!"交易类型".equals(strTrim2)) {
                                    if (!"退款至".equals(strTrim2)) {
                                        if (!"支付优惠".equals(strTrim2)) {
                                            if ("订单详情".equals(strTrim2)) {
                                                str2 = str3;
                                            } else {
                                                str2 = str3;
                                            }
                                        } else if ("订单详情".equals(strTrim2)) {
                                            str2 = str3;
                                        } else {
                                            str2 = str3;
                                        }
                                    } else if (!"支付优惠".equals(strTrim2)) {
                                        if ("订单详情".equals(strTrim2)) {
                                            str2 = str3;
                                        } else {
                                            str2 = str3;
                                        }
                                    } else if ("订单详情".equals(strTrim2)) {
                                        str2 = str3;
                                    } else {
                                        str2 = str3;
                                    }
                                } else if (!"退款至".equals(strTrim2)) {
                                    if (!"支付优惠".equals(strTrim2)) {
                                        if ("订单详情".equals(strTrim2)) {
                                            str2 = str3;
                                        } else {
                                            str2 = str3;
                                        }
                                    } else if ("订单详情".equals(strTrim2)) {
                                        str2 = str3;
                                    } else {
                                        str2 = str3;
                                    }
                                } else if (!"支付优惠".equals(strTrim2)) {
                                    if ("订单详情".equals(strTrim2)) {
                                        str2 = str3;
                                    } else {
                                        str2 = str3;
                                    }
                                } else if ("订单详情".equals(strTrim2)) {
                                    str2 = str3;
                                } else {
                                    str2 = str3;
                                }
                            }
                        } else if (!"备注".equals(strTrim2)) {
                            if (!"入账金额".equals(strTrim2)) {
                                if ("出账金额".equals(strTrim2)) {
                                }
                                if (!"交易类型".equals(strTrim2)) {
                                    if (!"退款至".equals(strTrim2)) {
                                        if (!"支付优惠".equals(strTrim2)) {
                                            if ("订单详情".equals(strTrim2)) {
                                                str2 = str3;
                                            } else {
                                                str2 = str3;
                                            }
                                        } else if ("订单详情".equals(strTrim2)) {
                                            str2 = str3;
                                        } else {
                                            str2 = str3;
                                        }
                                    } else if (!"支付优惠".equals(strTrim2)) {
                                        if ("订单详情".equals(strTrim2)) {
                                            str2 = str3;
                                        } else {
                                            str2 = str3;
                                        }
                                    } else if ("订单详情".equals(strTrim2)) {
                                        str2 = str3;
                                    } else {
                                        str2 = str3;
                                    }
                                } else if (!"退款至".equals(strTrim2)) {
                                    if (!"支付优惠".equals(strTrim2)) {
                                        if ("订单详情".equals(strTrim2)) {
                                            str2 = str3;
                                        } else {
                                            str2 = str3;
                                        }
                                    } else if ("订单详情".equals(strTrim2)) {
                                        str2 = str3;
                                    } else {
                                        str2 = str3;
                                    }
                                } else if (!"支付优惠".equals(strTrim2)) {
                                    if ("订单详情".equals(strTrim2)) {
                                        str2 = str3;
                                    } else {
                                        str2 = str3;
                                    }
                                } else if ("订单详情".equals(strTrim2)) {
                                    str2 = str3;
                                } else {
                                    str2 = str3;
                                }
                            } else {
                                if ("出账金额".equals(strTrim2)) {
                                }
                                if (!"交易类型".equals(strTrim2)) {
                                    if (!"退款至".equals(strTrim2)) {
                                        if (!"支付优惠".equals(strTrim2)) {
                                            if ("订单详情".equals(strTrim2)) {
                                                str2 = str3;
                                            } else {
                                                str2 = str3;
                                            }
                                        } else if ("订单详情".equals(strTrim2)) {
                                            str2 = str3;
                                        } else {
                                            str2 = str3;
                                        }
                                    } else if (!"支付优惠".equals(strTrim2)) {
                                        if ("订单详情".equals(strTrim2)) {
                                            str2 = str3;
                                        } else {
                                            str2 = str3;
                                        }
                                    } else if ("订单详情".equals(strTrim2)) {
                                        str2 = str3;
                                    } else {
                                        str2 = str3;
                                    }
                                } else if (!"退款至".equals(strTrim2)) {
                                    if (!"支付优惠".equals(strTrim2)) {
                                        if ("订单详情".equals(strTrim2)) {
                                            str2 = str3;
                                        } else {
                                            str2 = str3;
                                        }
                                    } else if ("订单详情".equals(strTrim2)) {
                                        str2 = str3;
                                    } else {
                                        str2 = str3;
                                    }
                                } else if (!"支付优惠".equals(strTrim2)) {
                                    if ("订单详情".equals(strTrim2)) {
                                        str2 = str3;
                                    } else {
                                        str2 = str3;
                                    }
                                } else if ("订单详情".equals(strTrim2)) {
                                    str2 = str3;
                                } else {
                                    str2 = str3;
                                }
                            }
                        } else if (!"入账金额".equals(strTrim2)) {
                            if ("出账金额".equals(strTrim2)) {
                            }
                            if (!"交易类型".equals(strTrim2)) {
                                if (!"退款至".equals(strTrim2)) {
                                    if (!"支付优惠".equals(strTrim2)) {
                                        if ("订单详情".equals(strTrim2)) {
                                            str2 = str3;
                                        } else {
                                            str2 = str3;
                                        }
                                    } else if ("订单详情".equals(strTrim2)) {
                                        str2 = str3;
                                    } else {
                                        str2 = str3;
                                    }
                                } else if (!"支付优惠".equals(strTrim2)) {
                                    if ("订单详情".equals(strTrim2)) {
                                        str2 = str3;
                                    } else {
                                        str2 = str3;
                                    }
                                } else if ("订单详情".equals(strTrim2)) {
                                    str2 = str3;
                                } else {
                                    str2 = str3;
                                }
                            } else if (!"退款至".equals(strTrim2)) {
                                if (!"支付优惠".equals(strTrim2)) {
                                    if ("订单详情".equals(strTrim2)) {
                                        str2 = str3;
                                    } else {
                                        str2 = str3;
                                    }
                                } else if ("订单详情".equals(strTrim2)) {
                                    str2 = str3;
                                } else {
                                    str2 = str3;
                                }
                            } else if (!"支付优惠".equals(strTrim2)) {
                                if ("订单详情".equals(strTrim2)) {
                                    str2 = str3;
                                } else {
                                    str2 = str3;
                                }
                            } else if ("订单详情".equals(strTrim2)) {
                                str2 = str3;
                            } else {
                                str2 = str3;
                            }
                        } else {
                            if ("出账金额".equals(strTrim2)) {
                            }
                            if (!"交易类型".equals(strTrim2)) {
                                if (!"退款至".equals(strTrim2)) {
                                    if (!"支付优惠".equals(strTrim2)) {
                                        if ("订单详情".equals(strTrim2)) {
                                            str2 = str3;
                                        } else {
                                            str2 = str3;
                                        }
                                    } else if ("订单详情".equals(strTrim2)) {
                                        str2 = str3;
                                    } else {
                                        str2 = str3;
                                    }
                                } else if (!"支付优惠".equals(strTrim2)) {
                                    if ("订单详情".equals(strTrim2)) {
                                        str2 = str3;
                                    } else {
                                        str2 = str3;
                                    }
                                } else if ("订单详情".equals(strTrim2)) {
                                    str2 = str3;
                                } else {
                                    str2 = str3;
                                }
                            } else if (!"退款至".equals(strTrim2)) {
                                if (!"支付优惠".equals(strTrim2)) {
                                    if ("订单详情".equals(strTrim2)) {
                                        str2 = str3;
                                    } else {
                                        str2 = str3;
                                    }
                                } else if ("订单详情".equals(strTrim2)) {
                                    str2 = str3;
                                } else {
                                    str2 = str3;
                                }
                            } else if (!"支付优惠".equals(strTrim2)) {
                                if ("订单详情".equals(strTrim2)) {
                                    str2 = str3;
                                } else {
                                    str2 = str3;
                                }
                            } else if ("订单详情".equals(strTrim2)) {
                                str2 = str3;
                            } else {
                                str2 = str3;
                            }
                        }
                    } else if (!"还款详情".equals(strTrim2)) {
                        if (!"备注".equals(strTrim2)) {
                            if (!"入账金额".equals(strTrim2)) {
                                if ("出账金额".equals(strTrim2)) {
                                }
                                if (!"交易类型".equals(strTrim2)) {
                                    if (!"退款至".equals(strTrim2)) {
                                        if (!"支付优惠".equals(strTrim2)) {
                                            if ("订单详情".equals(strTrim2)) {
                                                str2 = str3;
                                            } else {
                                                str2 = str3;
                                            }
                                        } else if ("订单详情".equals(strTrim2)) {
                                            str2 = str3;
                                        } else {
                                            str2 = str3;
                                        }
                                    } else if (!"支付优惠".equals(strTrim2)) {
                                        if ("订单详情".equals(strTrim2)) {
                                            str2 = str3;
                                        } else {
                                            str2 = str3;
                                        }
                                    } else if ("订单详情".equals(strTrim2)) {
                                        str2 = str3;
                                    } else {
                                        str2 = str3;
                                    }
                                } else if (!"退款至".equals(strTrim2)) {
                                    if (!"支付优惠".equals(strTrim2)) {
                                        if ("订单详情".equals(strTrim2)) {
                                            str2 = str3;
                                        } else {
                                            str2 = str3;
                                        }
                                    } else if ("订单详情".equals(strTrim2)) {
                                        str2 = str3;
                                    } else {
                                        str2 = str3;
                                    }
                                } else if (!"支付优惠".equals(strTrim2)) {
                                    if ("订单详情".equals(strTrim2)) {
                                        str2 = str3;
                                    } else {
                                        str2 = str3;
                                    }
                                } else if ("订单详情".equals(strTrim2)) {
                                    str2 = str3;
                                } else {
                                    str2 = str3;
                                }
                            } else {
                                if ("出账金额".equals(strTrim2)) {
                                }
                                if (!"交易类型".equals(strTrim2)) {
                                    if (!"退款至".equals(strTrim2)) {
                                        if (!"支付优惠".equals(strTrim2)) {
                                            if ("订单详情".equals(strTrim2)) {
                                                str2 = str3;
                                            } else {
                                                str2 = str3;
                                            }
                                        } else if ("订单详情".equals(strTrim2)) {
                                            str2 = str3;
                                        } else {
                                            str2 = str3;
                                        }
                                    } else if (!"支付优惠".equals(strTrim2)) {
                                        if ("订单详情".equals(strTrim2)) {
                                            str2 = str3;
                                        } else {
                                            str2 = str3;
                                        }
                                    } else if ("订单详情".equals(strTrim2)) {
                                        str2 = str3;
                                    } else {
                                        str2 = str3;
                                    }
                                } else if (!"退款至".equals(strTrim2)) {
                                    if (!"支付优惠".equals(strTrim2)) {
                                        if ("订单详情".equals(strTrim2)) {
                                            str2 = str3;
                                        } else {
                                            str2 = str3;
                                        }
                                    } else if ("订单详情".equals(strTrim2)) {
                                        str2 = str3;
                                    } else {
                                        str2 = str3;
                                    }
                                } else if (!"支付优惠".equals(strTrim2)) {
                                    if ("订单详情".equals(strTrim2)) {
                                        str2 = str3;
                                    } else {
                                        str2 = str3;
                                    }
                                } else if ("订单详情".equals(strTrim2)) {
                                    str2 = str3;
                                } else {
                                    str2 = str3;
                                }
                            }
                        } else if (!"入账金额".equals(strTrim2)) {
                            if ("出账金额".equals(strTrim2)) {
                            }
                            if (!"交易类型".equals(strTrim2)) {
                                if (!"退款至".equals(strTrim2)) {
                                    if (!"支付优惠".equals(strTrim2)) {
                                        if ("订单详情".equals(strTrim2)) {
                                            str2 = str3;
                                        } else {
                                            str2 = str3;
                                        }
                                    } else if ("订单详情".equals(strTrim2)) {
                                        str2 = str3;
                                    } else {
                                        str2 = str3;
                                    }
                                } else if (!"支付优惠".equals(strTrim2)) {
                                    if ("订单详情".equals(strTrim2)) {
                                        str2 = str3;
                                    } else {
                                        str2 = str3;
                                    }
                                } else if ("订单详情".equals(strTrim2)) {
                                    str2 = str3;
                                } else {
                                    str2 = str3;
                                }
                            } else if (!"退款至".equals(strTrim2)) {
                                if (!"支付优惠".equals(strTrim2)) {
                                    if ("订单详情".equals(strTrim2)) {
                                        str2 = str3;
                                    } else {
                                        str2 = str3;
                                    }
                                } else if ("订单详情".equals(strTrim2)) {
                                    str2 = str3;
                                } else {
                                    str2 = str3;
                                }
                            } else if (!"支付优惠".equals(strTrim2)) {
                                if ("订单详情".equals(strTrim2)) {
                                    str2 = str3;
                                } else {
                                    str2 = str3;
                                }
                            } else if ("订单详情".equals(strTrim2)) {
                                str2 = str3;
                            } else {
                                str2 = str3;
                            }
                        } else {
                            if ("出账金额".equals(strTrim2)) {
                            }
                            if (!"交易类型".equals(strTrim2)) {
                                if (!"退款至".equals(strTrim2)) {
                                    if (!"支付优惠".equals(strTrim2)) {
                                        if ("订单详情".equals(strTrim2)) {
                                            str2 = str3;
                                        } else {
                                            str2 = str3;
                                        }
                                    } else if ("订单详情".equals(strTrim2)) {
                                        str2 = str3;
                                    } else {
                                        str2 = str3;
                                    }
                                } else if (!"支付优惠".equals(strTrim2)) {
                                    if ("订单详情".equals(strTrim2)) {
                                        str2 = str3;
                                    } else {
                                        str2 = str3;
                                    }
                                } else if ("订单详情".equals(strTrim2)) {
                                    str2 = str3;
                                } else {
                                    str2 = str3;
                                }
                            } else if (!"退款至".equals(strTrim2)) {
                                if (!"支付优惠".equals(strTrim2)) {
                                    if ("订单详情".equals(strTrim2)) {
                                        str2 = str3;
                                    } else {
                                        str2 = str3;
                                    }
                                } else if ("订单详情".equals(strTrim2)) {
                                    str2 = str3;
                                } else {
                                    str2 = str3;
                                }
                            } else if (!"支付优惠".equals(strTrim2)) {
                                if ("订单详情".equals(strTrim2)) {
                                    str2 = str3;
                                } else {
                                    str2 = str3;
                                }
                            } else if ("订单详情".equals(strTrim2)) {
                                str2 = str3;
                            } else {
                                str2 = str3;
                            }
                        }
                    } else if (!"备注".equals(strTrim2)) {
                        if (!"入账金额".equals(strTrim2)) {
                            if ("出账金额".equals(strTrim2)) {
                            }
                            if (!"交易类型".equals(strTrim2)) {
                                if (!"退款至".equals(strTrim2)) {
                                    if (!"支付优惠".equals(strTrim2)) {
                                        if ("订单详情".equals(strTrim2)) {
                                            str2 = str3;
                                        } else {
                                            str2 = str3;
                                        }
                                    } else if ("订单详情".equals(strTrim2)) {
                                        str2 = str3;
                                    } else {
                                        str2 = str3;
                                    }
                                } else if (!"支付优惠".equals(strTrim2)) {
                                    if ("订单详情".equals(strTrim2)) {
                                        str2 = str3;
                                    } else {
                                        str2 = str3;
                                    }
                                } else if ("订单详情".equals(strTrim2)) {
                                    str2 = str3;
                                } else {
                                    str2 = str3;
                                }
                            } else if (!"退款至".equals(strTrim2)) {
                                if (!"支付优惠".equals(strTrim2)) {
                                    if ("订单详情".equals(strTrim2)) {
                                        str2 = str3;
                                    } else {
                                        str2 = str3;
                                    }
                                } else if ("订单详情".equals(strTrim2)) {
                                    str2 = str3;
                                } else {
                                    str2 = str3;
                                }
                            } else if (!"支付优惠".equals(strTrim2)) {
                                if ("订单详情".equals(strTrim2)) {
                                    str2 = str3;
                                } else {
                                    str2 = str3;
                                }
                            } else if ("订单详情".equals(strTrim2)) {
                                str2 = str3;
                            } else {
                                str2 = str3;
                            }
                        } else {
                            if ("出账金额".equals(strTrim2)) {
                            }
                            if (!"交易类型".equals(strTrim2)) {
                                if (!"退款至".equals(strTrim2)) {
                                    if (!"支付优惠".equals(strTrim2)) {
                                        if ("订单详情".equals(strTrim2)) {
                                            str2 = str3;
                                        } else {
                                            str2 = str3;
                                        }
                                    } else if ("订单详情".equals(strTrim2)) {
                                        str2 = str3;
                                    } else {
                                        str2 = str3;
                                    }
                                } else if (!"支付优惠".equals(strTrim2)) {
                                    if ("订单详情".equals(strTrim2)) {
                                        str2 = str3;
                                    } else {
                                        str2 = str3;
                                    }
                                } else if ("订单详情".equals(strTrim2)) {
                                    str2 = str3;
                                } else {
                                    str2 = str3;
                                }
                            } else if (!"退款至".equals(strTrim2)) {
                                if (!"支付优惠".equals(strTrim2)) {
                                    if ("订单详情".equals(strTrim2)) {
                                        str2 = str3;
                                    } else {
                                        str2 = str3;
                                    }
                                } else if ("订单详情".equals(strTrim2)) {
                                    str2 = str3;
                                } else {
                                    str2 = str3;
                                }
                            } else if (!"支付优惠".equals(strTrim2)) {
                                if ("订单详情".equals(strTrim2)) {
                                    str2 = str3;
                                } else {
                                    str2 = str3;
                                }
                            } else if ("订单详情".equals(strTrim2)) {
                                str2 = str3;
                            } else {
                                str2 = str3;
                            }
                        }
                    } else if (!"入账金额".equals(strTrim2)) {
                        if ("出账金额".equals(strTrim2)) {
                        }
                        if (!"交易类型".equals(strTrim2)) {
                            if (!"退款至".equals(strTrim2)) {
                                if (!"支付优惠".equals(strTrim2)) {
                                    if ("订单详情".equals(strTrim2)) {
                                        str2 = str3;
                                    } else {
                                        str2 = str3;
                                    }
                                } else if ("订单详情".equals(strTrim2)) {
                                    str2 = str3;
                                } else {
                                    str2 = str3;
                                }
                            } else if (!"支付优惠".equals(strTrim2)) {
                                if ("订单详情".equals(strTrim2)) {
                                    str2 = str3;
                                } else {
                                    str2 = str3;
                                }
                            } else if ("订单详情".equals(strTrim2)) {
                                str2 = str3;
                            } else {
                                str2 = str3;
                            }
                        } else if (!"退款至".equals(strTrim2)) {
                            if (!"支付优惠".equals(strTrim2)) {
                                if ("订单详情".equals(strTrim2)) {
                                    str2 = str3;
                                } else {
                                    str2 = str3;
                                }
                            } else if ("订单详情".equals(strTrim2)) {
                                str2 = str3;
                            } else {
                                str2 = str3;
                            }
                        } else if (!"支付优惠".equals(strTrim2)) {
                            if ("订单详情".equals(strTrim2)) {
                                str2 = str3;
                            } else {
                                str2 = str3;
                            }
                        } else if ("订单详情".equals(strTrim2)) {
                            str2 = str3;
                        } else {
                            str2 = str3;
                        }
                    } else {
                        if ("出账金额".equals(strTrim2)) {
                        }
                        if (!"交易类型".equals(strTrim2)) {
                            if (!"退款至".equals(strTrim2)) {
                                if (!"支付优惠".equals(strTrim2)) {
                                    if ("订单详情".equals(strTrim2)) {
                                        str2 = str3;
                                    } else {
                                        str2 = str3;
                                    }
                                } else if ("订单详情".equals(strTrim2)) {
                                    str2 = str3;
                                } else {
                                    str2 = str3;
                                }
                            } else if (!"支付优惠".equals(strTrim2)) {
                                if ("订单详情".equals(strTrim2)) {
                                    str2 = str3;
                                } else {
                                    str2 = str3;
                                }
                            } else if ("订单详情".equals(strTrim2)) {
                                str2 = str3;
                            } else {
                                str2 = str3;
                            }
                        } else if (!"退款至".equals(strTrim2)) {
                            if (!"支付优惠".equals(strTrim2)) {
                                if ("订单详情".equals(strTrim2)) {
                                    str2 = str3;
                                } else {
                                    str2 = str3;
                                }
                            } else if ("订单详情".equals(strTrim2)) {
                                str2 = str3;
                            } else {
                                str2 = str3;
                            }
                        } else if (!"支付优惠".equals(strTrim2)) {
                            if ("订单详情".equals(strTrim2)) {
                                str2 = str3;
                            } else {
                                str2 = str3;
                            }
                        } else if ("订单详情".equals(strTrim2)) {
                            str2 = str3;
                        } else {
                            str2 = str3;
                        }
                    }
                }
                str10 = str2;
                i23 = i11 + 1;
                str7 = str;
            }
            str2 = str10;
            str10 = str2;
            i23 = i11 + 1;
            str7 = str;
        }
        String str27 = str7;
        if (!this.f38a) {
            return null;
        }
        if (parserModel2.shop == null) {
            String str28 = detailEntityB2.remark;
            if (str28 == null) {
                parserModel2.shop = str27;
            } else {
                parserModel2.shop = str28;
            }
        }
        parserModel2.entity = detailEntityB2;
        return parserModel2;
    }

    /* JADX WARN: Code duplicated, block: B:103:0x025d  */
    /* JADX WARN: Code duplicated, block: B:104:0x026a  */
    /* JADX WARN: Code duplicated, block: B:106:0x0272  */
    /* JADX WARN: Code duplicated, block: B:110:0x0289  */
    /* JADX WARN: Code duplicated, block: B:111:0x0296  */
    /* JADX WARN: Code duplicated, block: B:120:0x02cc  */
    /* JADX WARN: Code duplicated, block: B:122:0x02d4  */
    /* JADX WARN: Code duplicated, block: B:131:0x030a  */
    /* JADX WARN: Code duplicated, block: B:133:0x0310 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:135:0x0321  */
    /* JADX WARN: Code duplicated, block: B:138:0x0331  */
    /* JADX WARN: Code duplicated, block: B:141:0x0347  */
    /* JADX WARN: Code duplicated, block: B:143:0x034c  */
    /* JADX WARN: Code duplicated, block: B:145:0x0359  */
    /* JADX WARN: Code duplicated, block: B:147:0x035f  */
    /* JADX WARN: Code duplicated, block: B:148:0x0367  */
    /* JADX WARN: Code duplicated, block: B:149:0x0382  */
    /* JADX WARN: Code duplicated, block: B:151:0x038a  */
    /* JADX WARN: Code duplicated, block: B:160:0x03a9  */
    /* JADX WARN: Code duplicated, block: B:162:0x03b1 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:195:0x03e0 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:85:0x01ec  */
    /* JADX WARN: Code duplicated, block: B:91:0x0214  */
    /* JADX WARN: Code duplicated, block: B:96:0x0231  */
    /* JADX WARN: Code duplicated, block: B:97:0x023e  */
    /* JADX WARN: Code duplicated, block: B:99:0x0246  */
    /* JADX WARN: Instruction removed from duplicated block: B:148:0x0367, please report this as an issue */
    private final ParserModel Q(ArrayList arrayList, int i10) {
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        if (arrayList.size() == 0) {
            return null;
        }
        int i17 = 1;
        if (i10 == 1) {
            w.E("[auto] SzrmbDetailParser parsePay " + arrayList.toString());
            ParserModel parserModel = new ParserModel("cn.gov.pbc.dcep");
            DetailEntity detailEntityB = b();
            for (int i18 = 0; i18 < arrayList.size(); i18++) {
                String str = (String) arrayList.get(i18);
                if (!"转钱成功".equals(str) || (i16 = i18 + 2) >= arrayList.size()) {
                    if (!"存银行成功".equals(str) || (i15 = i18 + 2) >= arrayList.size()) {
                        if (!"充钱包成功".equals(str) || (i14 = i18 + 2) >= arrayList.size()) {
                            if ("充钱到".equals(str) && (i13 = i18 + 1) < arrayList.size()) {
                                parserModel.account2 = (String) arrayList.get(i13);
                                detailEntityB.remark = "充钱到 " + parserModel.account2;
                            }
                        } else if (e.t((String) arrayList.get(i14))) {
                            m(detailEntityB, (String) arrayList.get(i14));
                            detailEntityB.detailType = 2;
                            if (i18 + 3 < arrayList.size()) {
                                parserModel.account2 = "数字人民币";
                            }
                            parserModel.shop = "充钱包";
                        }
                    } else if (e.t((String) arrayList.get(i15))) {
                        m(detailEntityB, (String) arrayList.get(i15));
                        detailEntityB.detailType = 2;
                        int i19 = i18 + 3;
                        if (i19 < arrayList.size()) {
                            String str2 = (String) arrayList.get(i19);
                            detailEntityB.remark = str2;
                            parserModel.account = "数字人民币";
                            parserModel.account2 = str2.replace("存钱到 ", "");
                        }
                        parserModel.shop = "存银行";
                    }
                } else if (e.t((String) arrayList.get(i16))) {
                    m(detailEntityB, (String) arrayList.get(i16));
                    int i20 = i18 + 3;
                    if (i20 < arrayList.size()) {
                        detailEntityB.remark = (String) arrayList.get(i20);
                    }
                    parserModel.account = "数字人民币";
                }
            }
            if (!this.f38a) {
                return null;
            }
            if (parserModel.shop == null) {
                parserModel.shop = detailEntityB.remark;
            }
            parserModel.entity = detailEntityB;
            return parserModel;
        }
        w.E("[auto] SzrmbDetailParser parse type " + i10 + " " + arrayList);
        ParserModel parserModel2 = new ParserModel("cn.gov.pbc.dcep");
        DetailEntity detailEntityB2 = b();
        int i21 = 0;
        while (i21 < arrayList.size()) {
            String str3 = (String) arrayList.get(i21);
            int i22 = i21 < arrayList.size() - i17 ? i17 : 0;
            if (this.f38a) {
                if (str3.startsWith("交易时间")) {
                    if ("交易时间".equals(str3) || i22 == 0) {
                        detailEntityB2.time = e.f(str3.replace("交易时间", ""), "yyyy年MM月dd日 HH:mm:ss");
                    } else {
                        i21++;
                        detailEntityB2.time = e.f((String) arrayList.get(i21), "yyyy-MM-dd HH:mm:ss");
                    }
                } else if (str3.startsWith("付款钱包")) {
                    if ("付款钱包".equals(str3) || i22 == 0) {
                        parserModel2.account = w(str3.replace("付款钱包 ", ""));
                    } else {
                        i21++;
                        parserModel2.account = w((String) arrayList.get(i21));
                    }
                } else if (str3.startsWith("收款钱包")) {
                    if ("收款钱包".equals(str3) || i22 == 0) {
                        parserModel2.account2 = w(str3.replace("收款钱包 ", ""));
                    } else {
                        i21++;
                        parserModel2.account2 = w((String) arrayList.get(i21));
                    }
                } else if (TextUtils.isEmpty(parserModel2.account) || !str3.startsWith("付款方式")) {
                    if (TextUtils.isEmpty(parserModel2.account2) || !str3.startsWith("收款方式")) {
                        if (str3.startsWith("退款去向")) {
                            if ("退款去向".equals(str3) || i22 == 0) {
                                parserModel2.account2 = str3.replace("退款去向 ", "");
                            } else {
                                i21++;
                                parserModel2.account2 = w((String) arrayList.get(i21));
                            }
                            if (!parserModel2.account2.endsWith("元") && parserModel2.account2.contains(" ")) {
                                String str4 = parserModel2.account2;
                                parserModel2.account2 = str4.substring(0, str4.indexOf(" "));
                            }
                            i11 = i17;
                        } else {
                            i11 = i17;
                            if (str3.startsWith("转钱附言")) {
                                if (detailEntityB2.remark == null) {
                                    detailEntityB2.remark = str3.replace("转钱附言 ", "");
                                } else {
                                    detailEntityB2.remark += "-" + str3.replace("转钱附言 ", "-");
                                }
                            } else if (!str3.startsWith("优惠") && str3.endsWith("元") && this.f38a && detailEntityB2.detailType == 0) {
                                String strI = com.ledger.jz.core.util.d.i(str3);
                                if (e.t(strI)) {
                                    detailEntityB2.preferentialAmount = com.ledger.jz.core.util.d.B(strI);
                                }
                            } else if (!"商品".equals(str3) && i22 != 0) {
                                if (detailEntityB2.remark == null) {
                                    i21++;
                                    detailEntityB2.remark = (String) arrayList.get(i21);
                                } else {
                                    StringBuilder sb = new StringBuilder();
                                    sb.append(detailEntityB2.remark);
                                    sb.append("-");
                                    i21++;
                                    sb.append((String) arrayList.get(i21));
                                    detailEntityB2.remark = sb.toString();
                                }
                            }
                        }
                    } else if (!"收款方式".equals(str3) || i22 == 0) {
                        parserModel2.account2 = w(str3.replace("收款方式 ", ""));
                    } else {
                        i21++;
                        parserModel2.account2 = w((String) arrayList.get(i21));
                    }
                } else if (!"付款方式".equals(str3) || i22 == 0) {
                    parserModel2.account = w(str3.replace("付款方式 ", ""));
                } else {
                    i21++;
                    parserModel2.account = w((String) arrayList.get(i21));
                }
                i11 = i17;
            } else {
                if ((str3.startsWith("支出") || str3.startsWith("收入")) && str3.endsWith("元")) {
                    String strI2 = com.ledger.jz.core.util.d.i(str3.replace("点", ".").replace(" ", ""));
                    if (e.t(strI2)) {
                        m(detailEntityB2, strI2);
                        String str5 = (String) arrayList.get(i21 - 1);
                        if (str5.startsWith("未实名") && (i12 = i21 - 2) > 0) {
                            str5 = (String) arrayList.get(i12);
                        }
                        parserModel2.shop = str5;
                        detailEntityB2.remark = str5;
                        if (str3.startsWith("收入")) {
                            detailEntityB2.detailType = i17;
                        }
                        String str6 = parserModel2.shop;
                        if (str6 != null) {
                            if (str6.startsWith("充钱包")) {
                                detailEntityB2.detailType = 2;
                                parserModel2.account = w(parserModel2.shop.replace("充钱包-", ""));
                                parserModel2.account2 = "数字人民币";
                                parserModel2.shop = "充钱包";
                            } else if (parserModel2.shop.startsWith("存银行")) {
                                detailEntityB2.detailType = 2;
                                parserModel2.account = "数字人民币";
                                parserModel2.account2 = w(parserModel2.shop.replace("存银行-", ""));
                                parserModel2.shop = "存银行";
                            }
                        }
                    }
                } else if (str3.startsWith("交易时间")) {
                    if ("交易时间".equals(str3)) {
                        detailEntityB2.time = e.f(str3.replace("交易时间", ""), "yyyy年MM月dd日 HH:mm:ss");
                    } else {
                        detailEntityB2.time = e.f(str3.replace("交易时间", ""), "yyyy年MM月dd日 HH:mm:ss");
                    }
                } else if (str3.startsWith("付款钱包")) {
                    if ("付款钱包".equals(str3)) {
                        parserModel2.account = w(str3.replace("付款钱包 ", ""));
                    } else {
                        parserModel2.account = w(str3.replace("付款钱包 ", ""));
                    }
                } else if (str3.startsWith("收款钱包")) {
                    if ("收款钱包".equals(str3)) {
                        parserModel2.account2 = w(str3.replace("收款钱包 ", ""));
                    } else {
                        parserModel2.account2 = w(str3.replace("收款钱包 ", ""));
                    }
                } else if (TextUtils.isEmpty(parserModel2.account)) {
                    if (TextUtils.isEmpty(parserModel2.account2)) {
                    }
                    if (str3.startsWith("退款去向")) {
                        if ("退款去向".equals(str3)) {
                            parserModel2.account2 = str3.replace("退款去向 ", "");
                        } else {
                            parserModel2.account2 = str3.replace("退款去向 ", "");
                        }
                        if (!parserModel2.account2.endsWith("元")) {
                        }
                        i11 = i17;
                    } else {
                        i11 = i17;
                        if (str3.startsWith("转钱附言")) {
                            if (detailEntityB2.remark == null) {
                                detailEntityB2.remark = str3.replace("转钱附言 ", "");
                            } else {
                                detailEntityB2.remark += "-" + str3.replace("转钱附言 ", "-");
                            }
                        } else if (!str3.startsWith("优惠")) {
                            if (!"商品".equals(str3)) {
                            }
                        } else if (!"商品".equals(str3)) {
                        }
                    }
                } else {
                    if (TextUtils.isEmpty(parserModel2.account2)) {
                    }
                    if (str3.startsWith("退款去向")) {
                        if ("退款去向".equals(str3)) {
                            parserModel2.account2 = str3.replace("退款去向 ", "");
                        } else {
                            parserModel2.account2 = str3.replace("退款去向 ", "");
                        }
                        if (!parserModel2.account2.endsWith("元")) {
                        }
                        i11 = i17;
                    } else {
                        i11 = i17;
                        if (str3.startsWith("转钱附言")) {
                            if (detailEntityB2.remark == null) {
                                detailEntityB2.remark = str3.replace("转钱附言 ", "");
                            } else {
                                detailEntityB2.remark += "-" + str3.replace("转钱附言 ", "-");
                            }
                        } else if (!str3.startsWith("优惠")) {
                            if (!"商品".equals(str3)) {
                            }
                        } else if (!"商品".equals(str3)) {
                        }
                    }
                }
                i11 = i17;
            }
            i21++;
            i17 = i11;
        }
        if (!this.f38a) {
            return null;
        }
        if (parserModel2.shop == null) {
            parserModel2.shop = detailEntityB2.remark;
        }
        parserModel2.entity = detailEntityB2;
        return parserModel2;
    }

    public static void R(ParserModel parserModel, ArrayList arrayList, int i10) {
        String[] strArrSplit;
        String str = (String) arrayList.get(i10 + 1);
        if (str.contains("：")) {
            if (str.contains("\n")) {
                strArrSplit = str.split("\n");
            } else {
                int i11 = i10 + 2;
                strArrSplit = (i11 >= arrayList.size() || !((String) arrayList.get(i11)).contains("：")) ? null : new String[]{str, (String) arrayList.get(i11)};
            }
            if (strArrSplit != null && strArrSplit.length == 2) {
                parserModel.multiAccount = new ArrayList();
                for (String str2 : strArrSplit) {
                    String[] strArrSplit2 = str2.split("：");
                    if (strArrSplit2.length == 2 && strArrSplit2[1].startsWith("¥")) {
                        String strI = com.ledger.jz.core.util.d.i(strArrSplit2[1]);
                        if (e.t(strI)) {
                            if ("多多钱包余额".equals(strArrSplit2[0])) {
                                strArrSplit2[0] = "多多钱包";
                            }
                            parserModel.multiAccount.add(new g(strArrSplit2[0], com.ledger.jz.core.util.d.B(strI)));
                            j7.c.a("[auto] account " + strArrSplit2[0] + " " + strI);
                        }
                    }
                }
                return;
            }
        }
        parserModel.account = str;
    }

    public static void T(String str) {
        if (str == null) {
            w.E("clear tb amount");
            d = null;
            return;
        }
        String strI = com.ledger.jz.core.util.d.i(str);
        if (e.t(strI)) {
            d = strI;
            w.E("tb amount:".concat(str));
        }
    }

    public static String u(String str) {
        if (str == null || str.trim().isEmpty()) {
            return null;
        }
        Matcher matcher = Pattern.compile("\\d+(?:\\.\\d{1,2})?$").matcher(str.trim());
        if (matcher.find()) {
            return matcher.group();
        }
        return null;
    }

    public static String v(String str) {
        if (str == null || str.startsWith("查看")) {
            return null;
        }
        if (str.contains("￥")) {
            str = str.substring(0, str.indexOf("￥")).trim();
        }
        if (str.startsWith("抖音支付 (") && str.endsWith(")")) {
            return androidx.appcompat.app.f.f(1, 6, str);
        }
        if (str.startsWith("抖音支付(") && str.endsWith(")")) {
            return androidx.appcompat.app.f.f(1, 5, str);
        }
        return str.startsWith("抖音支付-") ? str.replace("抖音支付-", "") : str.replace("抖音支付", "");
    }

    public static String w(String str) {
        if (str == null) {
            return "";
        }
        return str.contains("-") ? str.substring(0, str.indexOf("-")).replace(" ", "") : str.replace(" ", "");
    }

    public static boolean x(String str, ArrayList arrayList) {
        if (str == null || !str.startsWith("com.ss.android.ugc")) {
            return false;
        }
        if (k0.a.w("消费详情", arrayList) || k0.a.w("赔付详情", arrayList) || k0.a.w("账单详情", arrayList) || L(arrayList) || k0.a.t("对账单有疑问", arrayList) || k0.a.w("申请电子交易凭证", arrayList)) {
            return true;
        }
        return k0.a.w("充值详情", arrayList) && !k0.a.q("收益兑换", arrayList);
    }

    public static boolean y(String str, ArrayList arrayList) {
        if (!"com.jingdong.app.mall".equals(str) && !"com.jd.jrapp".equals(str) && !"com.jd.waimai".equals(str)) {
            return false;
        }
        if (k0.a.w("账单详情", arrayList)) {
            return true;
        }
        return ((k0.a.w("创建时间", arrayList) && k0.a.w("订单编号", arrayList)) || k0.a.w("对此订单有疑问", arrayList) || k0.a.w("对此账单有疑问", arrayList)) && k0.a.D("订单详情", arrayList) && k0.a.D("实付款：", arrayList) && k0.a.D("实付款", arrayList) && k0.a.D("应付款：", arrayList) && k0.a.D("应付款", arrayList);
    }

    public static boolean z(String str, ArrayList arrayList) {
        if (D(str) && arrayList != null && arrayList.size() >= 3 && !"美团钱包".equals(arrayList.get(0)) && !k0.a.q("钱包小秘书", arrayList)) {
            if (k0.a.w("账单详情", arrayList) || k0.a.w("交易详情", arrayList)) {
                return true;
            }
            if (k0.a.w("交易类型", arrayList) && k0.a.q("单号", arrayList) && k0.a.q("时间", arrayList)) {
                return true;
            }
            if ((k0.a.q("支付成功", arrayList) || k0.a.q("交易成功", arrayList)) && !k0.a.w("订单跟踪", arrayList) && !k0.a.w("消费详情", arrayList) && !k0.a.w("还款详情", arrayList)) {
                return true;
            }
            if ((k0.a.w("支付方式", arrayList) && k0.a.w("交易成功", arrayList) && k0.a.q("单号", arrayList) && k0.a.q("时间", arrayList)) || k0.a.w("还款成功", arrayList)) {
                return true;
            }
        }
        return false;
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:254:0x05f1 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:572:0x0a91 */
    /* JADX WARN: Code duplicated, block: B:121:0x02e7 A[PHI: r20 r25 r26
  0x02e7: PHI (r20v10 ??) = (r20v24 ??), (r20v25 ??), (r20v26 ??) binds: [B:104:0x0292, B:139:0x036a, B:134:0x0337] A[DONT_GENERATE, DONT_INLINE]
  0x02e7: PHI (r25v6 ??) = (r25v11 ??), (r25v12 ??), (r25v13 ??) binds: [B:104:0x0292, B:139:0x036a, B:134:0x0337] A[DONT_GENERATE, DONT_INLINE]
  0x02e7: PHI (r26v2 int) = (r26v1 int), (r26v3 int), (r26v3 int) binds: [B:104:0x0292, B:139:0x036a, B:134:0x0337] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:142:0x0380 A[PHI: r0 r1 r2 r3 r6 r20 r21 r31
  0x0380: PHI (r0v62 com.ledger.jz.setting.auto.billparser.f) = (r0v3 com.ledger.jz.setting.auto.billparser.f), (r0v1 com.ledger.jz.setting.auto.billparser.f) binds: [B:417:0x0a73, B:141:0x0374] A[DONT_GENERATE, DONT_INLINE]
  0x0380: PHI (r1v53 java.lang.String) = (r1v25 java.lang.String), (r1v54 java.lang.String) binds: [B:417:0x0a73, B:141:0x0374] A[DONT_GENERATE, DONT_INLINE]
  0x0380: PHI (r2v129 java.lang.String) = (r2v64 java.lang.String), (r2v130 java.lang.String) binds: [B:417:0x0a73, B:141:0x0374] A[DONT_GENERATE, DONT_INLINE]
  0x0380: PHI (r3v135 java.util.List) = (r3v149 java.util.List), (r3v136 java.util.List) binds: [B:417:0x0a73, B:141:0x0374] A[DONT_GENERATE, DONT_INLINE]
  0x0380: PHI (r6v43 ??) = (r6v47 ??), (r6v44 ??) binds: [B:417:0x0a73, B:141:0x0374] A[DONT_GENERATE, DONT_INLINE]
  0x0380: PHI (r20v19 ??) = (r20v50 ??), (r20v20 ??) binds: [B:417:0x0a73, B:141:0x0374] A[DONT_GENERATE, DONT_INLINE]
  0x0380: PHI (r21v14 ??) = (r21v17 ??), (r21v15 ??) binds: [B:417:0x0a73, B:141:0x0374] A[DONT_GENERATE, DONT_INLINE]
  0x0380: PHI (r31v6 java.lang.String) = (r31v1 java.lang.String), (r31v7 java.lang.String) binds: [B:417:0x0a73, B:141:0x0374] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:186:0x0465 A[PHI: r27
  0x0465: PHI (r27v3 java.lang.String) = (r27v2 java.lang.String), (r27v5 java.lang.String) binds: [B:177:0x043b, B:174:0x0436] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:194:0x04b8  */
    /* JADX WARN: Code duplicated, block: B:196:0x04c2 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:206:0x0518 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:213:0x0547  */
    /* JADX WARN: Code duplicated, block: B:215:0x054f A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:223:0x056e  */
    /* JADX WARN: Code duplicated, block: B:225:0x0576  */
    /* JADX WARN: Code duplicated, block: B:231:0x058c A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:266:0x0649  */
    /* JADX WARN: Code duplicated, block: B:268:0x0655 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:275:0x0671  */
    /* JADX WARN: Code duplicated, block: B:277:0x067b A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:288:0x06bc  */
    /* JADX WARN: Code duplicated, block: B:290:0x06c4 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:297:0x06df  */
    /* JADX WARN: Code duplicated, block: B:299:0x06e9 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:303:0x06fd  */
    /* JADX WARN: Code duplicated, block: B:305:0x0707 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:312:0x0752 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:319:0x077d  */
    /* JADX WARN: Code duplicated, block: B:321:0x0785 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:325:0x0798 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:326:0x079a  */
    /* JADX WARN: Code duplicated, block: B:334:0x07c3  */
    /* JADX WARN: Code duplicated, block: B:398:0x0a09 A[PHI: r0 r1 r21 r35 r36
  0x0a09: PHI (r0v4 com.ledger.jz.setting.auto.billparser.f) = (r0v3 com.ledger.jz.setting.auto.billparser.f), (r0v28 com.ledger.jz.setting.auto.billparser.f) binds: [B:400:0x0a1f, B:397:0x0a07] A[DONT_GENERATE, DONT_INLINE]
  0x0a09: PHI (r1v26 java.lang.String) = (r1v25 java.lang.String), (r1v47 java.lang.String) binds: [B:400:0x0a1f, B:397:0x0a07] A[DONT_GENERATE, DONT_INLINE]
  0x0a09: PHI (r21v7 ??) = (r21v23 ??), (r21v8 ??) binds: [B:400:0x0a1f, B:397:0x0a07] A[DONT_GENERATE, DONT_INLINE]
  0x0a09: PHI (r35v1 java.util.List) = (r35v3 java.util.List), (r35v2 java.util.List) binds: [B:400:0x0a1f, B:397:0x0a07] A[DONT_GENERATE, DONT_INLINE]
  0x0a09: PHI (r36v1 java.lang.String) = (r36v0 java.lang.String), (r36v2 java.lang.String) binds: [B:400:0x0a1f, B:397:0x0a07] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:399:0x0a13  */
    /* JADX WARN: Code duplicated, block: B:401:0x0a21  */
    /* JADX WARN: Code duplicated, block: B:403:0x0a29  */
    /* JADX WARN: Code duplicated, block: B:405:0x0a43  */
    /* JADX WARN: Code duplicated, block: B:407:0x0a4c  */
    /* JADX WARN: Code duplicated, block: B:410:0x0a55  */
    /* JADX WARN: Code duplicated, block: B:413:0x0a5c  */
    /* JADX WARN: Code duplicated, block: B:414:0x0a63  */
    /* JADX WARN: Code duplicated, block: B:418:0x0a75  */
    /* JADX WARN: Code duplicated, block: B:420:0x0a81  */
    /* JADX WARN: Code duplicated, block: B:72:0x018d  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v30 */
    /* JADX WARN: Type inference failed for: r13v4, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r13v7 */
    /* JADX WARN: Type inference failed for: r20v10 */
    /* JADX WARN: Type inference failed for: r20v11 */
    /* JADX WARN: Type inference failed for: r20v13 */
    /* JADX WARN: Type inference failed for: r20v14 */
    /* JADX WARN: Type inference failed for: r20v15 */
    /* JADX WARN: Type inference failed for: r20v16 */
    /* JADX WARN: Type inference failed for: r20v17 */
    /* JADX WARN: Type inference failed for: r20v18 */
    /* JADX WARN: Type inference failed for: r20v19 */
    /* JADX WARN: Type inference failed for: r20v20 */
    /* JADX WARN: Type inference failed for: r20v22 */
    /* JADX WARN: Type inference failed for: r20v23 */
    /* JADX WARN: Type inference failed for: r20v24 */
    /* JADX WARN: Type inference failed for: r20v25 */
    /* JADX WARN: Type inference failed for: r20v26 */
    /* JADX WARN: Type inference failed for: r20v27 */
    /* JADX WARN: Type inference failed for: r20v28 */
    /* JADX WARN: Type inference failed for: r20v29 */
    /* JADX WARN: Type inference failed for: r20v3 */
    /* JADX WARN: Type inference failed for: r20v30 */
    /* JADX WARN: Type inference failed for: r20v31 */
    /* JADX WARN: Type inference failed for: r20v32 */
    /* JADX WARN: Type inference failed for: r20v33 */
    /* JADX WARN: Type inference failed for: r20v34 */
    /* JADX WARN: Type inference failed for: r20v35 */
    /* JADX WARN: Type inference failed for: r20v36 */
    /* JADX WARN: Type inference failed for: r20v37 */
    /* JADX WARN: Type inference failed for: r20v38 */
    /* JADX WARN: Type inference failed for: r20v39 */
    /* JADX WARN: Type inference failed for: r20v40 */
    /* JADX WARN: Type inference failed for: r20v41 */
    /* JADX WARN: Type inference failed for: r20v42 */
    /* JADX WARN: Type inference failed for: r20v43 */
    /* JADX WARN: Type inference failed for: r20v44 */
    /* JADX WARN: Type inference failed for: r20v45 */
    /* JADX WARN: Type inference failed for: r20v46 */
    /* JADX WARN: Type inference failed for: r20v47 */
    /* JADX WARN: Type inference failed for: r20v48 */
    /* JADX WARN: Type inference failed for: r20v49 */
    /* JADX WARN: Type inference failed for: r20v5 */
    /* JADX WARN: Type inference failed for: r20v50 */
    /* JADX WARN: Type inference failed for: r20v51 */
    /* JADX WARN: Type inference failed for: r20v52 */
    /* JADX WARN: Type inference failed for: r20v53 */
    /* JADX WARN: Type inference failed for: r20v54 */
    /* JADX WARN: Type inference failed for: r20v55 */
    /* JADX WARN: Type inference failed for: r20v56 */
    /* JADX WARN: Type inference failed for: r20v57 */
    /* JADX WARN: Type inference failed for: r20v58 */
    /* JADX WARN: Type inference failed for: r20v59 */
    /* JADX WARN: Type inference failed for: r20v6 */
    /* JADX WARN: Type inference failed for: r20v60 */
    /* JADX WARN: Type inference failed for: r20v61 */
    /* JADX WARN: Type inference failed for: r20v62 */
    /* JADX WARN: Type inference failed for: r20v63 */
    /* JADX WARN: Type inference failed for: r20v64 */
    /* JADX WARN: Type inference failed for: r20v65 */
    /* JADX WARN: Type inference failed for: r20v66 */
    /* JADX WARN: Type inference failed for: r20v67 */
    /* JADX WARN: Type inference failed for: r20v68 */
    /* JADX WARN: Type inference failed for: r20v69 */
    /* JADX WARN: Type inference failed for: r20v7 */
    /* JADX WARN: Type inference failed for: r20v8 */
    /* JADX WARN: Type inference failed for: r20v9 */
    /* JADX WARN: Type inference failed for: r21v1 */
    /* JADX WARN: Type inference failed for: r21v10 */
    /* JADX WARN: Type inference failed for: r21v11 */
    /* JADX WARN: Type inference failed for: r21v12 */
    /* JADX WARN: Type inference failed for: r21v13 */
    /* JADX WARN: Type inference failed for: r21v14 */
    /* JADX WARN: Type inference failed for: r21v15 */
    /* JADX WARN: Type inference failed for: r21v16 */
    /* JADX WARN: Type inference failed for: r21v17 */
    /* JADX WARN: Type inference failed for: r21v18 */
    /* JADX WARN: Type inference failed for: r21v19 */
    /* JADX WARN: Type inference failed for: r21v2 */
    /* JADX WARN: Type inference failed for: r21v20 */
    /* JADX WARN: Type inference failed for: r21v21 */
    /* JADX WARN: Type inference failed for: r21v22 */
    /* JADX WARN: Type inference failed for: r21v23 */
    /* JADX WARN: Type inference failed for: r21v3 */
    /* JADX WARN: Type inference failed for: r21v4 */
    /* JADX WARN: Type inference failed for: r21v5 */
    /* JADX WARN: Type inference failed for: r21v6 */
    /* JADX WARN: Type inference failed for: r21v7 */
    /* JADX WARN: Type inference failed for: r21v8 */
    /* JADX WARN: Type inference failed for: r21v9 */
    /* JADX WARN: Type inference failed for: r23v0 */
    /* JADX WARN: Type inference failed for: r23v1 */
    /* JADX WARN: Type inference failed for: r25v0 */
    /* JADX WARN: Type inference failed for: r25v1 */
    /* JADX WARN: Type inference failed for: r25v10 */
    /* JADX WARN: Type inference failed for: r25v11 */
    /* JADX WARN: Type inference failed for: r25v12 */
    /* JADX WARN: Type inference failed for: r25v13 */
    /* JADX WARN: Type inference failed for: r25v14 */
    /* JADX WARN: Type inference failed for: r25v15 */
    /* JADX WARN: Type inference failed for: r25v16 */
    /* JADX WARN: Type inference failed for: r25v17 */
    /* JADX WARN: Type inference failed for: r25v18 */
    /* JADX WARN: Type inference failed for: r25v19 */
    /* JADX WARN: Type inference failed for: r25v2 */
    /* JADX WARN: Type inference failed for: r25v20 */
    /* JADX WARN: Type inference failed for: r25v21 */
    /* JADX WARN: Type inference failed for: r25v22 */
    /* JADX WARN: Type inference failed for: r25v23 */
    /* JADX WARN: Type inference failed for: r25v24 */
    /* JADX WARN: Type inference failed for: r25v25 */
    /* JADX WARN: Type inference failed for: r25v26 */
    /* JADX WARN: Type inference failed for: r25v27 */
    /* JADX WARN: Type inference failed for: r25v28 */
    /* JADX WARN: Type inference failed for: r25v29 */
    /* JADX WARN: Type inference failed for: r25v3 */
    /* JADX WARN: Type inference failed for: r25v30 */
    /* JADX WARN: Type inference failed for: r25v31 */
    /* JADX WARN: Type inference failed for: r25v32 */
    /* JADX WARN: Type inference failed for: r25v33 */
    /* JADX WARN: Type inference failed for: r25v34 */
    /* JADX WARN: Type inference failed for: r25v35 */
    /* JADX WARN: Type inference failed for: r25v36 */
    /* JADX WARN: Type inference failed for: r25v37 */
    /* JADX WARN: Type inference failed for: r25v38 */
    /* JADX WARN: Type inference failed for: r25v39 */
    /* JADX WARN: Type inference failed for: r25v4 */
    /* JADX WARN: Type inference failed for: r25v40 */
    /* JADX WARN: Type inference failed for: r25v5 */
    /* JADX WARN: Type inference failed for: r25v6 */
    /* JADX WARN: Type inference failed for: r25v7 */
    /* JADX WARN: Type inference failed for: r25v8 */
    /* JADX WARN: Type inference failed for: r25v9 */
    /* JADX WARN: Type inference failed for: r2v147 */
    /* JADX WARN: Type inference failed for: r2v32 */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r3v52, types: [java.lang.Object, java.lang.String] */
    /* JADX WARN: Type inference failed for: r6v19 */
    /* JADX WARN: Type inference failed for: r6v26, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r6v27 */
    /* JADX WARN: Type inference failed for: r6v28 */
    /* JADX WARN: Type inference failed for: r6v29 */
    /* JADX WARN: Type inference failed for: r6v3, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r6v37 */
    /* JADX WARN: Type inference failed for: r6v42 */
    /* JADX WARN: Type inference failed for: r6v43 */
    /* JADX WARN: Type inference failed for: r6v44 */
    /* JADX WARN: Type inference failed for: r6v45 */
    /* JADX WARN: Type inference failed for: r6v46 */
    /* JADX WARN: Type inference failed for: r6v47 */
    /* JADX WARN: Type inference failed for: r6v48 */
    /* JADX WARN: Type inference failed for: r6v49 */
    /* JADX WARN: Type inference failed for: r6v5 */
    /* JADX WARN: Type inference failed for: r6v50 */
    /* JADX WARN: Type inference failed for: r6v6 */
    /* JADX WARN: Type inference failed for: r6v9 */
    /* JADX WARN: Type inference failed for: r7v33, types: [java.lang.CharSequence, java.lang.String] */
    /* JADX WARN: Type inference failed for: r8v35, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r8v37 */
    /* JADX WARN: Type inference failed for: r8v93 */
    // Verified restoration copied from java-methods/a4/f.java; raw DEX member names.
    // Restoration source copied from java-methods/a4/f.java; raw DEX member names. See current build validation report.
    public com.ledger.jz.setting.auto.parser.ParserModel M(java.util.ArrayList texts, int parseType) {
    // Low-level restoration: every block and direct API call follows the original DEX.
    // Reference, integral and double slots are separated to retain DEX register reuse.
    Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null, o16 = null, o17 = null, o18 = null, o19 = null, o20 = null, o21 = null, o22 = null, o23 = null, o24 = null, o25 = null, o26 = null, o27 = null, o28 = null, o29 = null, o30 = null, o31 = null, o32 = null, o33 = null, o34 = null, o35 = null, o36 = null, o37 = null, o38 = null, o39 = null;
    int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0, i13 = 0, i14 = 0, i15 = 0, i16 = 0, i17 = 0, i18 = 0, i19 = 0, i20 = 0, i21 = 0, i22 = 0, i23 = 0, i24 = 0, i25 = 0, i26 = 0, i27 = 0, i28 = 0, i29 = 0, i30 = 0, i31 = 0, i32 = 0, i33 = 0, i34 = 0, i35 = 0, i36 = 0, i37 = 0, i38 = 0, i39 = 0;
    double d0 = 0.0d, d1 = 0.0d, d2 = 0.0d, d3 = 0.0d, d4 = 0.0d, d5 = 0.0d, d6 = 0.0d, d7 = 0.0d, d8 = 0.0d, d9 = 0.0d, d10 = 0.0d, d11 = 0.0d, d12 = 0.0d, d13 = 0.0d, d14 = 0.0d, d15 = 0.0d, d16 = 0.0d, d17 = 0.0d, d18 = 0.0d, d19 = 0.0d, d20 = 0.0d, d21 = 0.0d, d22 = 0.0d, d23 = 0.0d, d24 = 0.0d, d25 = 0.0d, d26 = 0.0d, d27 = 0.0d, d28 = 0.0d, d29 = 0.0d, d30 = 0.0d, d31 = 0.0d, d32 = 0.0d, d33 = 0.0d, d34 = 0.0d, d35 = 0.0d, d36 = 0.0d, d37 = 0.0d, d38 = 0.0d, d39 = 0.0d;
    o37 = this; o38 = texts; i39 = parseType;
    int block = 0;
    dispatch: while (true) {
        switch (block) {
            case 0: { // 
                // DEX operation 0: move-object/from16 v0, p0
                o0 = o37;
                // DEX operation 1: move-object/from16 v1, p1
                o1 = o38;
                // DEX operation 2: move/from16 v2, p2
                i2 = i39;
                // DEX operation 3: iget v3, v0, La4/f;->c:I
                i3 = ((com.ledger.jz.setting.auto.billparser.f) o0).c;
                // DEX operation 4: packed-switch v3, :pswitch_data_0
                switch (i3) {
                    case 0: block = 1704; break;
                    case 1: block = 1701; break;
                    case 2: block = 1698; break;
                    case 3: block = 1391; break;
                    case 4: block = 1388; break;
                    default: block = 5; break;
                }
                continue dispatch;
            }
            case 5: { // 
                // DEX operation 5: invoke-interface {v1}, Ljava/util/List;->size()I
                i3 = ((java.util.List) o1).size();
                // DEX operation 7: if-nez v3, :cond_0
                if (i3 != 0) { block = 9; continue dispatch; }
                block = 8; continue dispatch;
            }
            case 8: { // 
                // DEX operation 8: goto/16 :goto_4
                block = 207; continue dispatch;
            }
            case 9: { // :cond_0
                // DEX operation 9: new-instance v3, Ljava/lang/StringBuilder;
                o3 = new java.lang.StringBuilder((java.lang.String) (o5 = "[auto] UnionPayDetailParser parse type "));
                // DEX operation 12: invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;
                ((java.lang.StringBuilder) o3).append(i2);
                // DEX operation 13: const-string v5, " "
                o5 = " ";
                // DEX operation 14: invoke-virtual {v3, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;
                ((java.lang.StringBuilder) o3).append(((java.lang.String) o5));
                // DEX operation 15: invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;
                ((java.lang.StringBuilder) o3).append(((java.lang.Object) o1));
                // DEX operation 16: invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;
                o3 = ((java.lang.StringBuilder) o3).toString();
                // DEX operation 18: invoke-static {v3}, Lkotlin/reflect/w;->E(Ljava/lang/String;)V
                kotlin.reflect.w.E(((java.lang.String) o3));
                // DEX operation 19: const/4 v3, 0x1
                i3 = 1;
                // DEX operation 20: const-wide/16 v6, 0x0
                d6 = 0.0d;
                // DEX operation 21: const-string v8, "\u4ed8\u6b3e\u65b9\u5f0f"
                o8 = "\u4ed8\u6b3e\u65b9\u5f0f";
                // DEX operation 22: const-string v9, "\u00a5"
                o9 = "\u00a5";
                // DEX operation 23: const-string v10, ""
                o10 = "";
                // DEX operation 24: const-string v12, "com.unionpay"
                o12 = "com.unionpay";
                // DEX operation 25: if-ne v2, v3, :cond_a
                if (i2 != i3) { block = 201; continue dispatch; }
                block = 26; continue dispatch;
            }
            case 26: { // 
                // DEX operation 26: new-instance v2, Lcom/ledger/jz/setting/auto/parser/ParserModel;
                o2 = new com.ledger.jz.setting.auto.parser.ParserModel(((java.lang.String) o12));
                // DEX operation 28: invoke-virtual {v0}, La4/e;->b()Lcom/ledger/jz/entity/DetailEntity;
                o5 = ((com.ledger.jz.setting.auto.billparser.e) o0).b();
                // DEX operation 30: const/4 v12, 0x0
                i12 = 0;
                o12 = null;
                block = 31; continue dispatch;
            }
            case 31: { // :goto_0
                // DEX operation 31: invoke-interface {v1}, Ljava/util/List;->size()I
                i13 = ((java.util.List) o1).size();
                // DEX operation 33: if-ge v12, v13, :cond_9
                if (i12 >= i13) { block = 194; continue dispatch; }
                block = 34; continue dispatch;
            }
            case 34: { // 
                // DEX operation 34: invoke-interface {v1, v12}, Ljava/util/List;->get(I)Ljava/lang/Object;
                o13 = ((java.util.List) o1).get(i12);
                // DEX operation 36: check-cast v13, Ljava/lang/String;
                o13 = ((java.lang.String) o13);
                // DEX operation 37: invoke-interface {v1}, Ljava/util/List;->size()I
                i14 = ((java.util.List) o1).size();
                // DEX operation 39: sub-int/2addr v14, v3
                i14 -= i3;
                // DEX operation 40: if-ge v12, v14, :cond_1
                if (i12 >= i14) { block = 43; continue dispatch; }
                block = 41; continue dispatch;
            }
            case 41: { // 
                // DEX operation 41: move v14, v3
                i14 = i3;
                // DEX operation 42: goto :goto_1
                block = 44; continue dispatch;
            }
            case 43: { // :cond_1
                // DEX operation 43: const/4 v14, 0x0
                i14 = 0;
                o14 = null;
                block = 44; continue dispatch;
            }
            case 44: { // :goto_1
                // DEX operation 44: iget-boolean v15, v0, La4/e;->a:Z
                i15 = ((com.ledger.jz.setting.auto.billparser.e) o0).f38a ? 1 : 0;
                // DEX operation 45: if-nez v15, :cond_2
                if (i15 != 0) { block = 68; continue dispatch; }
                block = 46; continue dispatch;
            }
            case 46: { // 
                // DEX operation 46: invoke-virtual {v13, v9}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z
                i15 = ((java.lang.String) o13).contains(((java.lang.CharSequence) o9)) ? 1 : 0;
                // DEX operation 48: if-eqz v15, :cond_2
                if (i15 == 0) { block = 68; continue dispatch; }
                block = 49; continue dispatch;
            }
            case 49: { // 
                // DEX operation 49: invoke-virtual {v13, v9, v10}, Ljava/lang/String;->replace(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;
                o13 = ((java.lang.String) o13).replace(((java.lang.CharSequence) o9), ((java.lang.CharSequence) o10));
                // DEX operation 51: invoke-static {v13}, La4/e;->t(Ljava/lang/String;)Z
                i14 = com.ledger.jz.setting.auto.billparser.e.t(((java.lang.String) o13)) ? 1 : 0;
                // DEX operation 53: if-eqz v14, :cond_8
                if (i14 == 0) { block = 192; continue dispatch; }
                block = 54; continue dispatch;
            }
            case 54: { // 
                // DEX operation 54: invoke-virtual {v0, v5, v13}, La4/e;->m(Lcom/ledger/jz/entity/DetailEntity;Ljava/lang/String;)V
                ((com.ledger.jz.setting.auto.billparser.e) o0).m(((com.ledger.jz.entity.DetailEntity) o5), ((java.lang.String) o13));
                // DEX operation 55: add-int/lit8 v13, v12, -0x1
                i13 = i12 + (-1);
                // DEX operation 56: if-lez v13, :cond_8
                if (i13 <= 0) { block = 192; continue dispatch; }
                block = 57; continue dispatch;
            }
            case 57: { // 
                // DEX operation 57: const-string v14, "\u652f\u4ed8\u6210\u529f"
                o14 = "\u652f\u4ed8\u6210\u529f";
                // DEX operation 58: invoke-interface {v1, v13}, Ljava/util/List;->get(I)Ljava/lang/Object;
                o15 = ((java.util.List) o1).get(i13);
                // DEX operation 60: invoke-virtual {v14, v15}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z
                i14 = ((java.lang.String) o14).equals(((java.lang.Object) o15)) ? 1 : 0;
                // DEX operation 62: if-nez v14, :cond_8
                if (i14 != 0) { block = 192; continue dispatch; }
                block = 63; continue dispatch;
            }
            case 63: { // 
                // DEX operation 63: invoke-interface {v1, v13}, Ljava/util/List;->get(I)Ljava/lang/Object;
                o13 = ((java.util.List) o1).get(i13);
                // DEX operation 65: check-cast v13, Ljava/lang/String;
                o13 = ((java.lang.String) o13);
                // DEX operation 66: iput-object v13, v5, Lcom/ledger/jz/entity/DetailEntity;->remark:Ljava/lang/String;
                ((com.ledger.jz.entity.DetailEntity) o5).remark = ((java.lang.String) o13);
                // DEX operation 67: goto/16 :goto_2
                block = 192; continue dispatch;
            }
            case 68: { // :cond_2
                // DEX operation 68: const-string v15, "\u8ba2\u5355\u4fe1\u606f"
                o15 = "\u8ba2\u5355\u4fe1\u606f";
                // DEX operation 69: invoke-virtual {v15, v13}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z
                i15 = ((java.lang.String) o15).equals(((java.lang.Object) o13)) ? 1 : 0;
                // DEX operation 71: if-eqz v15, :cond_3
                if (i15 == 0) { block = 79; continue dispatch; }
                block = 72; continue dispatch;
            }
            case 72: { // 
                // DEX operation 72: if-eqz v14, :cond_3
                if (i14 == 0) { block = 79; continue dispatch; }
                block = 73; continue dispatch;
            }
            case 73: { // 
                // DEX operation 73: add-int/lit8 v12, v12, 0x1
                i12 = i12 + (1);
                // DEX operation 74: invoke-interface {v1, v12}, Ljava/util/List;->get(I)Ljava/lang/Object;
                o13 = ((java.util.List) o1).get(i12);
                // DEX operation 76: check-cast v13, Ljava/lang/String;
                o13 = ((java.lang.String) o13);
                // DEX operation 77: iput-object v13, v5, Lcom/ledger/jz/entity/DetailEntity;->remark:Ljava/lang/String;
                ((com.ledger.jz.entity.DetailEntity) o5).remark = ((java.lang.String) o13);
                // DEX operation 78: goto/16 :goto_2
                block = 192; continue dispatch;
            }
            case 79: { // :cond_3
                // DEX operation 79: invoke-virtual {v8, v13}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z
                i15 = ((java.lang.String) o8).equals(((java.lang.Object) o13)) ? 1 : 0;
                // DEX operation 81: if-eqz v15, :cond_6
                if (i15 == 0) { block = 139; continue dispatch; }
                block = 82; continue dispatch;
            }
            case 82: { // 
                // DEX operation 82: if-eqz v14, :cond_6
                if (i14 == 0) { block = 139; continue dispatch; }
                block = 83; continue dispatch;
            }
            case 83: { // 
                // DEX operation 83: add-int/lit8 v13, v12, 0x1
                i13 = i12 + (1);
                // DEX operation 84: invoke-interface {v1, v13}, Ljava/util/List;->get(I)Ljava/lang/Object;
                o14 = ((java.util.List) o1).get(i13);
                // DEX operation 86: check-cast v14, Ljava/lang/String;
                o14 = ((java.lang.String) o14);
                // DEX operation 87: iput-object v14, v2, Lcom/ledger/jz/setting/auto/parser/ParserModel;->account:Ljava/lang/String;
                ((com.ledger.jz.setting.auto.parser.ParserModel) o2).account = ((java.lang.String) o14);
                // DEX operation 88: add-int/lit8 v14, v12, 0x2
                i14 = i12 + (2);
                // DEX operation 89: invoke-interface {v1}, Ljava/util/List;->size()I
                i15 = ((java.util.List) o1).size();
                // DEX operation 91: const-string v4, "]"
                o4 = "]";
                // DEX operation 92: if-ge v14, v15, :cond_4
                if (i14 >= i15) { block = 111; continue dispatch; }
                block = 93; continue dispatch;
            }
            case 93: { // 
                // DEX operation 93: invoke-interface {v1, v14}, Ljava/util/List;->get(I)Ljava/lang/Object;
                o15 = ((java.util.List) o1).get(i14);
                // DEX operation 95: check-cast v15, Ljava/lang/String;
                o15 = ((java.lang.String) o15);
                // DEX operation 96: invoke-virtual {v15, v4}, Ljava/lang/String;->endsWith(Ljava/lang/String;)Z
                i15 = ((java.lang.String) o15).endsWith(((java.lang.String) o4)) ? 1 : 0;
                // DEX operation 98: if-eqz v15, :cond_4
                if (i15 == 0) { block = 111; continue dispatch; }
                block = 99; continue dispatch;
            }
            case 99: { // 
                // DEX operation 99: new-instance v3, Ljava/lang/StringBuilder;
                o3 = new java.lang.StringBuilder();
                // DEX operation 101: iget-object v4, v2, Lcom/ledger/jz/setting/auto/parser/ParserModel;->account:Ljava/lang/String;
                o4 = ((com.ledger.jz.setting.auto.parser.ParserModel) o2).account;
                // DEX operation 102: invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;
                ((java.lang.StringBuilder) o3).append(((java.lang.String) o4));
                // DEX operation 103: invoke-interface {v1, v14}, Ljava/util/List;->get(I)Ljava/lang/Object;
                o1 = ((java.util.List) o1).get(i14);
                // DEX operation 105: check-cast v1, Ljava/lang/String;
                o1 = ((java.lang.String) o1);
                // DEX operation 106: invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;
                ((java.lang.StringBuilder) o3).append(((java.lang.String) o1));
                // DEX operation 107: invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;
                o1 = ((java.lang.StringBuilder) o3).toString();
                // DEX operation 109: iput-object v1, v2, Lcom/ledger/jz/setting/auto/parser/ParserModel;->account:Ljava/lang/String;
                ((com.ledger.jz.setting.auto.parser.ParserModel) o2).account = ((java.lang.String) o1);
                // DEX operation 110: goto/16 :goto_3
                block = 194; continue dispatch;
            }
            case 111: { // :cond_4
                // DEX operation 111: add-int/lit8 v12, v12, 0x3
                i12 = i12 + (3);
                // DEX operation 112: invoke-interface {v1}, Ljava/util/List;->size()I
                i15 = ((java.util.List) o1).size();
                // DEX operation 114: if-ge v12, v15, :cond_5
                if (i12 >= i15) { block = 137; continue dispatch; }
                block = 115; continue dispatch;
            }
            case 115: { // 
                // DEX operation 115: invoke-interface {v1, v12}, Ljava/util/List;->get(I)Ljava/lang/Object;
                o15 = ((java.util.List) o1).get(i12);
                // DEX operation 117: check-cast v15, Ljava/lang/String;
                o15 = ((java.lang.String) o15);
                // DEX operation 118: invoke-virtual {v15, v4}, Ljava/lang/String;->endsWith(Ljava/lang/String;)Z
                i4 = ((java.lang.String) o15).endsWith(((java.lang.String) o4)) ? 1 : 0;
                // DEX operation 120: if-eqz v4, :cond_5
                if (i4 == 0) { block = 137; continue dispatch; }
                block = 121; continue dispatch;
            }
            case 121: { // 
                // DEX operation 121: new-instance v3, Ljava/lang/StringBuilder;
                o3 = new java.lang.StringBuilder();
                // DEX operation 123: iget-object v4, v2, Lcom/ledger/jz/setting/auto/parser/ParserModel;->account:Ljava/lang/String;
                o4 = ((com.ledger.jz.setting.auto.parser.ParserModel) o2).account;
                // DEX operation 124: invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;
                ((java.lang.StringBuilder) o3).append(((java.lang.String) o4));
                // DEX operation 125: invoke-interface {v1, v14}, Ljava/util/List;->get(I)Ljava/lang/Object;
                o4 = ((java.util.List) o1).get(i14);
                // DEX operation 127: check-cast v4, Ljava/lang/String;
                o4 = ((java.lang.String) o4);
                // DEX operation 128: invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;
                ((java.lang.StringBuilder) o3).append(((java.lang.String) o4));
                // DEX operation 129: invoke-interface {v1, v12}, Ljava/util/List;->get(I)Ljava/lang/Object;
                o1 = ((java.util.List) o1).get(i12);
                // DEX operation 131: check-cast v1, Ljava/lang/String;
                o1 = ((java.lang.String) o1);
                // DEX operation 132: invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;
                ((java.lang.StringBuilder) o3).append(((java.lang.String) o1));
                // DEX operation 133: invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;
                o1 = ((java.lang.StringBuilder) o3).toString();
                // DEX operation 135: iput-object v1, v2, Lcom/ledger/jz/setting/auto/parser/ParserModel;->account:Ljava/lang/String;
                ((com.ledger.jz.setting.auto.parser.ParserModel) o2).account = ((java.lang.String) o1);
                // DEX operation 136: goto/16 :goto_3
                block = 194; continue dispatch;
            }
            case 137: { // :cond_5
                // DEX operation 137: move v12, v13
                i12 = i13;
                // DEX operation 138: goto :goto_2
                block = 192; continue dispatch;
            }
            case 139: { // :cond_6
                // DEX operation 139: iget-boolean v4, v0, La4/e;->a:Z
                i4 = ((com.ledger.jz.setting.auto.billparser.e) o0).f38a ? 1 : 0;
                // DEX operation 140: if-eqz v4, :cond_7
                if (i4 == 0) { block = 159; continue dispatch; }
                block = 141; continue dispatch;
            }
            case 141: { // 
                // DEX operation 141: const-string v4, "-\u00a5"
                o4 = "-\u00a5";
                // DEX operation 142: invoke-virtual {v13, v4}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z
                i14 = ((java.lang.String) o13).startsWith(((java.lang.String) o4)) ? 1 : 0;
                // DEX operation 144: if-eqz v14, :cond_7
                if (i14 == 0) { block = 159; continue dispatch; }
                block = 145; continue dispatch;
            }
            case 145: { // 
                // DEX operation 145: iget v14, v5, Lcom/ledger/jz/entity/DetailEntity;->detailType:I
                i14 = ((com.ledger.jz.entity.DetailEntity) o5).detailType;
                // DEX operation 146: if-nez v14, :cond_7
                if (i14 != 0) { block = 159; continue dispatch; }
                block = 147; continue dispatch;
            }
            case 147: { // 
                // DEX operation 147: iget-wide v14, v5, Lcom/ledger/jz/entity/DetailEntity;->preferentialAmount:D
                d14 = ((com.ledger.jz.entity.DetailEntity) o5).preferentialAmount;
                // DEX operation 148: cmpl-double v14, v14, v6
                i14 = (Double.isNaN(d14) || Double.isNaN(d6)) ? -1 : (d14 > d6 ? 1 : (d14 == d6 ? 0 : -1));
                // DEX operation 149: if-nez v14, :cond_7
                if (i14 != 0) { block = 159; continue dispatch; }
                block = 150; continue dispatch;
            }
            case 150: { // 
                // DEX operation 150: invoke-virtual {v13, v4, v10}, Ljava/lang/String;->replace(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;
                o4 = ((java.lang.String) o13).replace(((java.lang.CharSequence) o4), ((java.lang.CharSequence) o10));
                // DEX operation 152: invoke-static {v4}, La4/e;->t(Ljava/lang/String;)Z
                i13 = com.ledger.jz.setting.auto.billparser.e.t(((java.lang.String) o4)) ? 1 : 0;
                // DEX operation 154: if-eqz v13, :cond_8
                if (i13 == 0) { block = 192; continue dispatch; }
                block = 155; continue dispatch;
            }
            case 155: { // 
                // DEX operation 155: invoke-static {v4}, Lq2/d;->B(Ljava/lang/String;)D
                d13 = com.ledger.jz.core.util.d.B(((java.lang.String) o4));
                // DEX operation 157: iput-wide v13, v5, Lcom/ledger/jz/entity/DetailEntity;->preferentialAmount:D
                ((com.ledger.jz.entity.DetailEntity) o5).preferentialAmount = d13;
                // DEX operation 158: goto :goto_2
                block = 192; continue dispatch;
            }
            case 159: { // :cond_7
                // DEX operation 159: iget-boolean v4, v0, La4/e;->a:Z
                i4 = ((com.ledger.jz.setting.auto.billparser.e) o0).f38a ? 1 : 0;
                // DEX operation 160: if-eqz v4, :cond_8
                if (i4 == 0) { block = 192; continue dispatch; }
                block = 161; continue dispatch;
            }
            case 161: { // 
                // DEX operation 161: const-string v4, "\u539f\u4ef7"
                o4 = "\u539f\u4ef7";
                // DEX operation 162: invoke-virtual {v4, v13}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z
                i4 = ((java.lang.String) o4).equals(((java.lang.Object) o13)) ? 1 : 0;
                // DEX operation 164: if-eqz v4, :cond_8
                if (i4 == 0) { block = 192; continue dispatch; }
                block = 165; continue dispatch;
            }
            case 165: { // 
                // DEX operation 165: add-int/lit8 v4, v12, 0x1
                i4 = i12 + (1);
                // DEX operation 166: invoke-interface {v1}, Ljava/util/List;->size()I
                i13 = ((java.util.List) o1).size();
                // DEX operation 168: if-ge v4, v13, :cond_8
                if (i4 >= i13) { block = 192; continue dispatch; }
                block = 169; continue dispatch;
            }
            case 169: { // 
                // DEX operation 169: iget-wide v13, v5, Lcom/ledger/jz/entity/DetailEntity;->preferentialAmount:D
                d13 = ((com.ledger.jz.entity.DetailEntity) o5).preferentialAmount;
                // DEX operation 170: cmpl-double v13, v13, v6
                i13 = (Double.isNaN(d13) || Double.isNaN(d6)) ? -1 : (d13 > d6 ? 1 : (d13 == d6 ? 0 : -1));
                // DEX operation 171: if-nez v13, :cond_8
                if (i13 != 0) { block = 192; continue dispatch; }
                block = 172; continue dispatch;
            }
            case 172: { // 
                // DEX operation 172: invoke-interface {v1, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;
                o4 = ((java.util.List) o1).get(i4);
                // DEX operation 174: check-cast v4, Ljava/lang/String;
                o4 = ((java.lang.String) o4);
                // DEX operation 175: invoke-virtual {v4, v9, v10}, Ljava/lang/String;->replace(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;
                o4 = ((java.lang.String) o4).replace(((java.lang.CharSequence) o9), ((java.lang.CharSequence) o10));
                // DEX operation 177: invoke-static {v4}, La4/e;->t(Ljava/lang/String;)Z
                i13 = com.ledger.jz.setting.auto.billparser.e.t(((java.lang.String) o4)) ? 1 : 0;
                // DEX operation 179: if-eqz v13, :cond_8
                if (i13 == 0) { block = 192; continue dispatch; }
                block = 180; continue dispatch;
            }
            case 180: { // 
                // DEX operation 180: invoke-static {v4}, Lq2/d;->B(Ljava/lang/String;)D
                d13 = com.ledger.jz.core.util.d.B(((java.lang.String) o4));
                // DEX operation 182: invoke-virtual {v5}, Lcom/ledger/jz/entity/DetailEntity;->h()D
                d16 = ((com.ledger.jz.entity.DetailEntity) o5).h();
                // DEX operation 184: cmpl-double v4, v13, v16
                i4 = (Double.isNaN(d13) || Double.isNaN(d16)) ? -1 : (d13 > d16 ? 1 : (d13 == d16 ? 0 : -1));
                // DEX operation 185: if-lez v4, :cond_8
                if (i4 <= 0) { block = 192; continue dispatch; }
                block = 186; continue dispatch;
            }
            case 186: { // 
                // DEX operation 186: invoke-virtual {v5}, Lcom/ledger/jz/entity/DetailEntity;->h()D
                d16 = ((com.ledger.jz.entity.DetailEntity) o5).h();
                // DEX operation 188: sub-double v13, v13, v16
                d13 = d13 - d16;
                // DEX operation 189: invoke-static {v13, v14}, Lq2/d;->A(D)D
                d13 = com.ledger.jz.core.util.d.A(d13);
                // DEX operation 191: iput-wide v13, v5, Lcom/ledger/jz/entity/DetailEntity;->preferentialAmount:D
                ((com.ledger.jz.entity.DetailEntity) o5).preferentialAmount = d13;
                block = 192; continue dispatch;
            }
            case 192: { // :cond_8, :goto_2
                // DEX operation 192: add-int/2addr v12, v3
                i12 += i3;
                // DEX operation 193: goto/16 :goto_0
                block = 31; continue dispatch;
            }
            case 194: { // :cond_9, :goto_3
                // DEX operation 194: iget-boolean v1, v0, La4/e;->a:Z
                i1 = ((com.ledger.jz.setting.auto.billparser.e) o0).f38a ? 1 : 0;
                // DEX operation 195: if-eqz v1, :cond_b
                if (i1 == 0) { block = 207; continue dispatch; }
                block = 196; continue dispatch;
            }
            case 196: { // 
                // DEX operation 196: iget-object v1, v5, Lcom/ledger/jz/entity/DetailEntity;->remark:Ljava/lang/String;
                o1 = ((com.ledger.jz.entity.DetailEntity) o5).remark;
                // DEX operation 197: iput-object v1, v2, Lcom/ledger/jz/setting/auto/parser/ParserModel;->shop:Ljava/lang/String;
                ((com.ledger.jz.setting.auto.parser.ParserModel) o2).shop = ((java.lang.String) o1);
                // DEX operation 198: iput-object v5, v2, Lcom/ledger/jz/setting/auto/parser/ParserModel;->entity:Lcom/ledger/jz/entity/DetailEntity;
                ((com.ledger.jz.setting.auto.parser.ParserModel) o2).entity = ((com.ledger.jz.entity.DetailEntity) o5);
                // DEX operation 199: move-object v4, v2
                o4 = o2;
                // DEX operation 200: goto/16 :goto_23
                block = 1387; continue dispatch;
            }
            case 201: { // :cond_a
                // DEX operation 201: const-string v2, "\u65f6\u95f4"
                o2 = "\u65f6\u95f4";
                // DEX operation 202: invoke-static {v2, v1}, Lk0/a;->q(Ljava/lang/String;Ljava/util/List;)Z
                i4 = k0.a.q(((java.lang.String) o2), ((java.util.List) o1)) ? 1 : 0;
                // DEX operation 204: if-nez v4, :cond_c
                if (i4 != 0) { block = 209; continue dispatch; }
                block = 205; continue dispatch;
            }
            case 205: { // 
                // DEX operation 205: const-string v1, "[auto]\u6570\u636e\u4e0d\u5b8c\u6574"
                o1 = "[auto]\u6570\u636e\u4e0d\u5b8c\u6574";
                // DEX operation 206: invoke-static {v1}, Lkotlin/reflect/w;->K(Ljava/lang/String;)V
                kotlin.reflect.w.K(((java.lang.String) o1));
                block = 207; continue dispatch;
            }
            case 207: { // :cond_b, :goto_4
                // DEX operation 207: const/4 v4, 0x0
                i4 = 0;
                o4 = null;
                // DEX operation 208: goto/16 :goto_23
                block = 1387; continue dispatch;
            }
            case 209: { // :cond_c
                // DEX operation 209: new-instance v4, Lcom/ledger/jz/setting/auto/parser/ParserModel;
                o4 = new com.ledger.jz.setting.auto.parser.ParserModel(((java.lang.String) o12));
                // DEX operation 211: invoke-virtual {v0}, La4/e;->b()Lcom/ledger/jz/entity/DetailEntity;
                o12 = ((com.ledger.jz.setting.auto.billparser.e) o0).b();
                // DEX operation 213: const-string v13, "\u4e91\u95ea\u4ed8\u4ea4\u6613\u8be6\u60c5"
                o13 = "\u4e91\u95ea\u4ed8\u4ea4\u6613\u8be6\u60c5";
                // DEX operation 214: invoke-interface {v1, v13}, Ljava/util/List;->indexOf(Ljava/lang/Object;)I
                i14 = ((java.util.List) o1).indexOf(((java.lang.Object) o13));
                // DEX operation 216: const-string v15, "\u4ea4\u6613\u8be6\u60c5"
                o15 = "\u4ea4\u6613\u8be6\u60c5";
                // DEX operation 217: move-wide/from16 v16, v6
                d16 = d6;
                // DEX operation 218: const-string v6, "\u8d26\u5355\u8be6\u60c5"
                o6 = "\u8d26\u5355\u8be6\u60c5";
                // DEX operation 219: const-string v7, "[auto] UnionPayDetailParser bill "
                o7 = "[auto] UnionPayDetailParser bill ";
                // DEX operation 220: if-lez v14, :cond_d
                if (i14 <= 0) { block = 232; continue dispatch; }
                block = 221; continue dispatch;
            }
            case 221: { // 
                // DEX operation 221: invoke-interface {v1}, Ljava/util/List;->size()I
                i11 = ((java.util.List) o1).size();
                // DEX operation 223: invoke-interface {v1, v14, v11}, Ljava/util/List;->subList(II)Ljava/util/List;
                o1 = ((java.util.List) o1).subList(i14, i11);
                // DEX operation 225: new-instance v11, Ljava/lang/StringBuilder;
                o11 = new java.lang.StringBuilder(((java.lang.String) o7));
                // DEX operation 227: invoke-virtual {v11, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;
                ((java.lang.StringBuilder) o11).append(((java.lang.Object) o1));
                // DEX operation 228: invoke-virtual {v11}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;
                o7 = ((java.lang.StringBuilder) o11).toString();
                // DEX operation 230: invoke-static {v7}, Lkotlin/reflect/w;->E(Ljava/lang/String;)V
                kotlin.reflect.w.E(((java.lang.String) o7));
                // DEX operation 231: goto :goto_5
                block = 259; continue dispatch;
            }
            case 232: { // :cond_d
                // DEX operation 232: invoke-interface {v1, v6}, Ljava/util/List;->indexOf(Ljava/lang/Object;)I
                i11 = ((java.util.List) o1).indexOf(((java.lang.Object) o6));
                // DEX operation 234: if-lez v11, :cond_e
                if (i11 <= 0) { block = 246; continue dispatch; }
                block = 235; continue dispatch;
            }
            case 235: { // 
                // DEX operation 235: invoke-interface {v1}, Ljava/util/List;->size()I
                i14 = ((java.util.List) o1).size();
                // DEX operation 237: invoke-interface {v1, v11, v14}, Ljava/util/List;->subList(II)Ljava/util/List;
                o1 = ((java.util.List) o1).subList(i11, i14);
                // DEX operation 239: new-instance v11, Ljava/lang/StringBuilder;
                o11 = new java.lang.StringBuilder(((java.lang.String) o7));
                // DEX operation 241: invoke-virtual {v11, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;
                ((java.lang.StringBuilder) o11).append(((java.lang.Object) o1));
                // DEX operation 242: invoke-virtual {v11}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;
                o7 = ((java.lang.StringBuilder) o11).toString();
                // DEX operation 244: invoke-static {v7}, Lkotlin/reflect/w;->E(Ljava/lang/String;)V
                kotlin.reflect.w.E(((java.lang.String) o7));
                // DEX operation 245: goto :goto_5
                block = 259; continue dispatch;
            }
            case 246: { // :cond_e
                // DEX operation 246: invoke-interface {v1, v15}, Ljava/util/List;->indexOf(Ljava/lang/Object;)I
                i11 = ((java.util.List) o1).indexOf(((java.lang.Object) o15));
                // DEX operation 248: if-lez v11, :cond_f
                if (i11 <= 0) { block = 259; continue dispatch; }
                block = 249; continue dispatch;
            }
            case 249: { // 
                // DEX operation 249: invoke-interface {v1}, Ljava/util/List;->size()I
                i14 = ((java.util.List) o1).size();
                // DEX operation 251: invoke-interface {v1, v11, v14}, Ljava/util/List;->subList(II)Ljava/util/List;
                o1 = ((java.util.List) o1).subList(i11, i14);
                // DEX operation 253: new-instance v11, Ljava/lang/StringBuilder;
                o11 = new java.lang.StringBuilder(((java.lang.String) o7));
                // DEX operation 255: invoke-virtual {v11, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;
                ((java.lang.StringBuilder) o11).append(((java.lang.Object) o1));
                // DEX operation 256: invoke-virtual {v11}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;
                o7 = ((java.lang.StringBuilder) o11).toString();
                // DEX operation 258: invoke-static {v7}, Lkotlin/reflect/w;->E(Ljava/lang/String;)V
                kotlin.reflect.w.E(((java.lang.String) o7));
                block = 259; continue dispatch;
            }
            case 259: { // :cond_f, :goto_5
                // DEX operation 259: move/from16 v19, v3
                i19 = i3;
                // DEX operation 260: const/4 v7, 0x0
                i7 = 0;
                o7 = null;
                // DEX operation 261: const/4 v11, 0x0
                i11 = 0;
                o11 = null;
                // DEX operation 262: const/4 v14, 0x0
                i14 = 0;
                o14 = null;
                block = 263; continue dispatch;
            }
            case 263: { // :goto_6
                // DEX operation 263: invoke-interface {v1}, Ljava/util/List;->size()I
                i3 = ((java.util.List) o1).size();
                // DEX operation 265: move/from16 p1, v14
                i38 = i14;
                // DEX operation 266: if-ge v7, v3, :cond_5e
                if (i7 >= i3) { block = 1372; continue dispatch; }
                block = 267; continue dispatch;
            }
            case 267: { // 
                // DEX operation 267: invoke-interface {v1, v7}, Ljava/util/List;->get(I)Ljava/lang/Object;
                o3 = ((java.util.List) o1).get(i7);
                // DEX operation 269: check-cast v3, Ljava/lang/String;
                o3 = ((java.lang.String) o3);
                // DEX operation 270: invoke-interface {v1}, Ljava/util/List;->size()I
                i20 = ((java.util.List) o1).size();
                // DEX operation 272: const/16 p2, 0x2
                i39 = 2;
                // DEX operation 273: add-int/lit8 v14, v20, -0x1
                i14 = i20 + (-1);
                // DEX operation 274: if-ge v7, v14, :cond_10
                if (i7 >= i14) { block = 277; continue dispatch; }
                block = 275; continue dispatch;
            }
            case 275: { // 
                // DEX operation 275: move/from16 v14, v19
                i14 = i19;
                // DEX operation 276: goto :goto_7
                block = 278; continue dispatch;
            }
            case 277: { // :cond_10
                // DEX operation 277: const/4 v14, 0x0
                i14 = 0;
                o14 = null;
                block = 278; continue dispatch;
            }
            case 278: { // :goto_7
                // DEX operation 278: invoke-virtual {v6, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z
                i20 = ((java.lang.String) o6).equals(((java.lang.Object) o3)) ? 1 : 0;
                // DEX operation 280: move/from16 v21, v14
                i21 = i14;
                // DEX operation 281: const-string v14, ","
                o14 = ",";
                // DEX operation 282: move-object/from16 v22, v15
                o22 = o15;
                // DEX operation 283: const-string v15, "\u4e91\u95ea\u4ed8\u8f6c\u8d26"
                o15 = "\u4e91\u95ea\u4ed8\u8f6c\u8d26";
                // DEX operation 284: move-object/from16 v23, v6
                o23 = o6;
                // DEX operation 285: const-string v6, "+"
                o6 = "+";
                // DEX operation 286: move-object/from16 v24, v5
                o24 = o5;
                // DEX operation 287: const-string v5, "-"
                o5 = "-";
                // DEX operation 288: if-nez v20, :cond_12
                if (i20 != 0) { block = 297; continue dispatch; }
                block = 289; continue dispatch;
            }
            case 289: { // 
                // DEX operation 289: invoke-virtual {v13, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z
                i20 = ((java.lang.String) o13).equals(((java.lang.Object) o3)) ? 1 : 0;
                // DEX operation 291: if-eqz v20, :cond_11
                if (i20 == 0) { block = 293; continue dispatch; }
                block = 292; continue dispatch;
            }
            case 292: { // 
                // DEX operation 292: goto :goto_8
                block = 297; continue dispatch;
            }
            case 293: { // :cond_11
                // DEX operation 293: move-object/from16 v20, v2
                o20 = o2;
                // DEX operation 294: move/from16 v26, v7
                i26 = i7;
                // DEX operation 295: move-object/from16 v25, v13
                o25 = o13;
                // DEX operation 296: goto/16 :goto_f
                block = 384; continue dispatch;
            }
            case 297: { // :cond_12, :goto_8
                // DEX operation 297: invoke-interface {v1}, Ljava/util/List;->size()I
                i20 = ((java.util.List) o1).size();
                // DEX operation 299: move-object/from16 v25, v13
                o25 = o13;
                // DEX operation 300: add-int/lit8 v13, v20, -0x2
                i13 = i20 + (-2);
                // DEX operation 301: if-ge v7, v13, :cond_19
                if (i7 >= i13) { block = 382; continue dispatch; }
                block = 302; continue dispatch;
            }
            case 302: { // 
                // DEX operation 302: add-int/lit8 v13, v7, 0x2
                i13 = i7 + (2);
                // DEX operation 303: invoke-interface {v1, v13}, Ljava/util/List;->get(I)Ljava/lang/Object;
                o20 = ((java.util.List) o1).get(i13);
                // DEX operation 305: move/from16 v26, v7
                i26 = i7;
                // DEX operation 306: move-object/from16 v7, v20
                o7 = o20;
                // DEX operation 307: check-cast v7, Ljava/lang/String;
                o7 = ((java.lang.String) o7);
                // DEX operation 308: move-object/from16 v20, v2
                o20 = o2;
                // DEX operation 309: const-string v2, "."
                o2 = ".";
                // DEX operation 310: invoke-virtual {v7, v2}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z
                i2 = ((java.lang.String) o7).contains(((java.lang.CharSequence) o2)) ? 1 : 0;
                // DEX operation 312: if-eqz v2, :cond_1a
                if (i2 == 0) { block = 384; continue dispatch; }
                block = 313; continue dispatch;
            }
            case 313: { // 
                // DEX operation 313: invoke-interface {v1, v13}, Ljava/util/List;->get(I)Ljava/lang/Object;
                o2 = ((java.util.List) o1).get(i13);
                // DEX operation 315: check-cast v2, Ljava/lang/String;
                o2 = ((java.lang.String) o2);
                // DEX operation 316: invoke-virtual {v2, v9, v10}, Ljava/lang/String;->replace(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;
                o2 = ((java.lang.String) o2).replace(((java.lang.CharSequence) o9), ((java.lang.CharSequence) o10));
                // DEX operation 318: invoke-virtual {v2, v5, v10}, Ljava/lang/String;->replace(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;
                o2 = ((java.lang.String) o2).replace(((java.lang.CharSequence) o5), ((java.lang.CharSequence) o10));
                // DEX operation 320: invoke-virtual {v2, v6, v10}, Ljava/lang/String;->replace(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;
                o2 = ((java.lang.String) o2).replace(((java.lang.CharSequence) o6), ((java.lang.CharSequence) o10));
                // DEX operation 322: invoke-virtual {v2, v14, v10}, Ljava/lang/String;->replace(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;
                o2 = ((java.lang.String) o2).replace(((java.lang.CharSequence) o14), ((java.lang.CharSequence) o10));
                // DEX operation 324: invoke-static {v2}, La4/e;->t(Ljava/lang/String;)Z
                i3 = com.ledger.jz.setting.auto.billparser.e.t(((java.lang.String) o2)) ? 1 : 0;
                // DEX operation 326: if-eqz v3, :cond_17
                if (i3 == 0) { block = 371; continue dispatch; }
                block = 327; continue dispatch;
            }
            case 327: { // 
                // DEX operation 327: invoke-virtual {v0, v12, v2}, La4/e;->m(Lcom/ledger/jz/entity/DetailEntity;Ljava/lang/String;)V
                ((com.ledger.jz.setting.auto.billparser.e) o0).m(((com.ledger.jz.entity.DetailEntity) o12), ((java.lang.String) o2));
                // DEX operation 328: add-int/lit8 v7, v26, 0x1
                i7 = i26 + (1);
                // DEX operation 329: invoke-interface {v1, v7}, Ljava/util/List;->get(I)Ljava/lang/Object;
                o2 = ((java.util.List) o1).get(i7);
                // DEX operation 331: check-cast v2, Ljava/lang/String;
                o2 = ((java.lang.String) o2);
                // DEX operation 332: iput-object v2, v12, Lcom/ledger/jz/entity/DetailEntity;->remark:Ljava/lang/String;
                ((com.ledger.jz.entity.DetailEntity) o12).remark = ((java.lang.String) o2);
                // DEX operation 333: const-string v3, "\u8fd8\u6b3e"
                o3 = "\u8fd8\u6b3e";
                // DEX operation 334: invoke-virtual {v2, v3}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z
                i2 = ((java.lang.String) o2).startsWith(((java.lang.String) o3)) ? 1 : 0;
                // DEX operation 336: if-nez v2, :cond_15
                if (i2 != 0) { block = 367; continue dispatch; }
                block = 337; continue dispatch;
            }
            case 337: { // 
                // DEX operation 337: iget-object v2, v12, Lcom/ledger/jz/entity/DetailEntity;->remark:Ljava/lang/String;
                o2 = ((com.ledger.jz.entity.DetailEntity) o12).remark;
                // DEX operation 338: const-string v3, "\u8f6c\u8d26"
                o3 = "\u8f6c\u8d26";
                // DEX operation 339: invoke-virtual {v2, v3}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z
                i2 = ((java.lang.String) o2).startsWith(((java.lang.String) o3)) ? 1 : 0;
                // DEX operation 341: if-nez v2, :cond_15
                if (i2 != 0) { block = 367; continue dispatch; }
                block = 342; continue dispatch;
            }
            case 342: { // 
                // DEX operation 342: iget-object v2, v12, Lcom/ledger/jz/entity/DetailEntity;->remark:Ljava/lang/String;
                o2 = ((com.ledger.jz.entity.DetailEntity) o12).remark;
                // DEX operation 343: const-string v3, "\u6536\u5230\u8f6c\u8d26"
                o3 = "\u6536\u5230\u8f6c\u8d26";
                // DEX operation 344: invoke-virtual {v2, v3}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z
                i2 = ((java.lang.String) o2).startsWith(((java.lang.String) o3)) ? 1 : 0;
                // DEX operation 346: if-eqz v2, :cond_13
                if (i2 == 0) { block = 349; continue dispatch; }
                block = 347; continue dispatch;
            }
            case 347: { // 
                // DEX operation 347: move/from16 v2, p2
                i2 = i39;
                // DEX operation 348: goto :goto_9
                block = 368; continue dispatch;
            }
            case 349: { // :cond_13
                // DEX operation 349: iget-object v2, v12, Lcom/ledger/jz/entity/DetailEntity;->remark:Ljava/lang/String;
                o2 = ((com.ledger.jz.entity.DetailEntity) o12).remark;
                // DEX operation 350: const-string v3, "\u8f6c\u7ed9\u672c\u4eba"
                o3 = "\u8f6c\u7ed9\u672c\u4eba";
                // DEX operation 351: invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z
                i2 = ((java.lang.String) o2).equals(((java.lang.Object) o3)) ? 1 : 0;
                // DEX operation 353: if-eqz v2, :cond_14
                if (i2 == 0) { block = 358; continue dispatch; }
                block = 354; continue dispatch;
            }
            case 354: { // 
                // DEX operation 354: move/from16 v2, p2
                i2 = i39;
                // DEX operation 355: iput v2, v12, Lcom/ledger/jz/entity/DetailEntity;->detailType:I
                ((com.ledger.jz.entity.DetailEntity) o12).detailType = i2;
                // DEX operation 356: iput-object v15, v12, Lcom/ledger/jz/entity/DetailEntity;->remark:Ljava/lang/String;
                ((com.ledger.jz.entity.DetailEntity) o12).remark = ((java.lang.String) o15);
                // DEX operation 357: goto :goto_a
                block = 369; continue dispatch;
            }
            case 358: { // :cond_14
                // DEX operation 358: invoke-interface {v1, v13}, Ljava/util/List;->get(I)Ljava/lang/Object;
                o2 = ((java.util.List) o1).get(i13);
                // DEX operation 360: check-cast v2, Ljava/lang/String;
                o2 = ((java.lang.String) o2);
                // DEX operation 361: invoke-virtual {v2, v6}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z
                i2 = ((java.lang.String) o2).startsWith(((java.lang.String) o6)) ? 1 : 0;
                // DEX operation 363: if-eqz v2, :cond_16
                if (i2 == 0) { block = 369; continue dispatch; }
                block = 364; continue dispatch;
            }
            case 364: { // 
                // DEX operation 364: move/from16 v2, v19
                i2 = i19;
                // DEX operation 365: iput v2, v12, Lcom/ledger/jz/entity/DetailEntity;->detailType:I
                ((com.ledger.jz.entity.DetailEntity) o12).detailType = i2;
                // DEX operation 366: goto :goto_a
                block = 369; continue dispatch;
            }
            case 367: { // :cond_15
                // DEX operation 367: const/4 v2, 0x2
                i2 = 2;
                block = 368; continue dispatch;
            }
            case 368: { // :goto_9
                // DEX operation 368: iput v2, v12, Lcom/ledger/jz/entity/DetailEntity;->detailType:I
                ((com.ledger.jz.entity.DetailEntity) o12).detailType = i2;
                block = 369; continue dispatch;
            }
            case 369: { // :cond_16, :goto_a
                // DEX operation 369: move v7, v13
                i7 = i13;
                // DEX operation 370: goto :goto_b
                block = 372; continue dispatch;
            }
            case 371: { // :cond_17
                // DEX operation 371: move/from16 v7, v26
                i7 = i26;
                block = 372; continue dispatch;
            }
            case 372: { // :cond_18, :goto_b
                // DEX operation 372: move/from16 v14, p1
                i14 = i38;
                // DEX operation 373: move-object v3, v1
                o3 = o1;
                block = 374; continue dispatch;
            }
            case 374: { // :goto_c
                // DEX operation 374: move-object v2, v9
                o2 = o9;
                // DEX operation 375: move-object/from16 v21, v20
                o21 = o20;
                // DEX operation 376: move-object/from16 v6, v23
                o6 = o23;
                // DEX operation 377: move-object/from16 v1, v24
                o1 = o24;
                block = 378; continue dispatch;
            }
            case 378: { // :goto_d
                // DEX operation 378: const/16 v19, 0x1
                i19 = 1;
                block = 379; continue dispatch;
            }
            case 379: { // :goto_e
                // DEX operation 379: move-object/from16 v20, v8
                o20 = o8;
                // DEX operation 380: move-object/from16 v8, v22
                o8 = o22;
                // DEX operation 381: goto/16 :goto_22
                block = 1363; continue dispatch;
            }
            case 382: { // :cond_19
                // DEX operation 382: move-object/from16 v20, v2
                o20 = o2;
                // DEX operation 383: move/from16 v26, v7
                i26 = i7;
                block = 384; continue dispatch;
            }
            case 384: { // :cond_1a, :goto_f
                // DEX operation 384: const-string v2, "\u4f18\u60e0\u4fe1\u606f"
                o2 = "\u4f18\u60e0\u4fe1\u606f";
                // DEX operation 385: invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z
                i2 = ((java.lang.String) o2).equals(((java.lang.Object) o3)) ? 1 : 0;
                // DEX operation 387: if-eqz v2, :cond_1e
                if (i2 == 0) { block = 452; continue dispatch; }
                block = 388; continue dispatch;
            }
            case 388: { // 
                // DEX operation 388: add-int/lit8 v7, v26, 0x2
                i7 = i26 + (2);
                // DEX operation 389: invoke-interface {v1}, Ljava/util/List;->size()I
                i2 = ((java.util.List) o1).size();
                // DEX operation 391: if-ge v7, v2, :cond_1e
                if (i7 >= i2) { block = 452; continue dispatch; }
                block = 392; continue dispatch;
            }
            case 392: { // 
                // DEX operation 392: invoke-interface {v1, v7}, Ljava/util/List;->get(I)Ljava/lang/Object;
                o2 = ((java.util.List) o1).get(i7);
                // DEX operation 394: check-cast v2, Ljava/lang/String;
                o2 = ((java.lang.String) o2);
                // DEX operation 395: invoke-virtual {v2, v9}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z
                i2 = ((java.lang.String) o2).contains(((java.lang.CharSequence) o9)) ? 1 : 0;
                // DEX operation 397: if-eqz v2, :cond_1b
                if (i2 == 0) { block = 417; continue dispatch; }
                block = 398; continue dispatch;
            }
            case 398: { // 
                // DEX operation 398: invoke-interface {v1, v7}, Ljava/util/List;->get(I)Ljava/lang/Object;
                o2 = ((java.util.List) o1).get(i7);
                // DEX operation 400: check-cast v2, Ljava/lang/String;
                o2 = ((java.lang.String) o2);
                // DEX operation 401: invoke-interface {v1, v7}, Ljava/util/List;->get(I)Ljava/lang/Object;
                o3 = ((java.util.List) o1).get(i7);
                // DEX operation 403: check-cast v3, Ljava/lang/String;
                o3 = ((java.lang.String) o3);
                // DEX operation 404: invoke-virtual {v3, v9}, Ljava/lang/String;->indexOf(Ljava/lang/String;)I
                i3 = ((java.lang.String) o3).indexOf(((java.lang.String) o9));
                // DEX operation 406: const/16 v19, 0x1
                i19 = 1;
                // DEX operation 407: add-int/lit8 v3, v3, 0x1
                i3 = i3 + (1);
                // DEX operation 408: invoke-virtual {v2, v3}, Ljava/lang/String;->substring(I)Ljava/lang/String;
                o2 = ((java.lang.String) o2).substring(i3);
                // DEX operation 410: invoke-static {v2}, La4/e;->t(Ljava/lang/String;)Z
                i3 = com.ledger.jz.setting.auto.billparser.e.t(((java.lang.String) o2)) ? 1 : 0;
                // DEX operation 412: if-eqz v3, :cond_17
                if (i3 == 0) { block = 371; continue dispatch; }
                block = 413; continue dispatch;
            }
            case 413: { // 
                // DEX operation 413: invoke-static {v2}, Lq2/d;->B(Ljava/lang/String;)D
                d2 = com.ledger.jz.core.util.d.B(((java.lang.String) o2));
                // DEX operation 415: iput-wide v2, v12, Lcom/ledger/jz/entity/DetailEntity;->preferentialAmount:D
                ((com.ledger.jz.entity.DetailEntity) o12).preferentialAmount = d2;
                // DEX operation 416: goto :goto_b
                block = 372; continue dispatch;
            }
            case 417: { // :cond_1b
                // DEX operation 417: add-int/lit8 v7, v26, 0x1
                i7 = i26 + (1);
                // DEX operation 418: invoke-interface {v1, v7}, Ljava/util/List;->get(I)Ljava/lang/Object;
                o2 = ((java.util.List) o1).get(i7);
                // DEX operation 420: check-cast v2, Ljava/lang/String;
                o2 = ((java.lang.String) o2);
                // DEX operation 421: invoke-virtual {v2, v9}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z
                i2 = ((java.lang.String) o2).contains(((java.lang.CharSequence) o9)) ? 1 : 0;
                // DEX operation 423: if-eqz v2, :cond_1c
                if (i2 == 0) { block = 443; continue dispatch; }
                block = 424; continue dispatch;
            }
            case 424: { // 
                // DEX operation 424: invoke-interface {v1, v7}, Ljava/util/List;->get(I)Ljava/lang/Object;
                o2 = ((java.util.List) o1).get(i7);
                // DEX operation 426: check-cast v2, Ljava/lang/String;
                o2 = ((java.lang.String) o2);
                // DEX operation 427: invoke-interface {v1, v7}, Ljava/util/List;->get(I)Ljava/lang/Object;
                o3 = ((java.util.List) o1).get(i7);
                // DEX operation 429: check-cast v3, Ljava/lang/String;
                o3 = ((java.lang.String) o3);
                // DEX operation 430: invoke-virtual {v3, v9}, Ljava/lang/String;->indexOf(Ljava/lang/String;)I
                i3 = ((java.lang.String) o3).indexOf(((java.lang.String) o9));
                // DEX operation 432: const/16 v19, 0x1
                i19 = 1;
                // DEX operation 433: add-int/lit8 v3, v3, 0x1
                i3 = i3 + (1);
                // DEX operation 434: invoke-virtual {v2, v3}, Ljava/lang/String;->substring(I)Ljava/lang/String;
                o2 = ((java.lang.String) o2).substring(i3);
                // DEX operation 436: invoke-static {v2}, La4/e;->t(Ljava/lang/String;)Z
                i3 = com.ledger.jz.setting.auto.billparser.e.t(((java.lang.String) o2)) ? 1 : 0;
                // DEX operation 438: if-eqz v3, :cond_17
                if (i3 == 0) { block = 371; continue dispatch; }
                block = 439; continue dispatch;
            }
            case 439: { // 
                // DEX operation 439: invoke-static {v2}, Lq2/d;->B(Ljava/lang/String;)D
                d2 = com.ledger.jz.core.util.d.B(((java.lang.String) o2));
                // DEX operation 441: iput-wide v2, v12, Lcom/ledger/jz/entity/DetailEntity;->preferentialAmount:D
                ((com.ledger.jz.entity.DetailEntity) o12).preferentialAmount = d2;
                // DEX operation 442: goto/16 :goto_b
                block = 372; continue dispatch;
            }
            case 443: { // :cond_1c
                // DEX operation 443: move-object v3, v1
                o3 = o1;
                // DEX operation 444: move-object v2, v9
                o2 = o9;
                // DEX operation 445: move-object/from16 v31, v11
                o31 = o11;
                // DEX operation 446: move-object/from16 v21, v20
                o21 = o20;
                // DEX operation 447: move-object/from16 v6, v23
                o6 = o23;
                // DEX operation 448: move-object/from16 v1, v24
                o1 = o24;
                // DEX operation 449: move-object/from16 v20, v8
                o20 = o8;
                block = 450; continue dispatch;
            }
            case 450: { // :cond_1d
                // DEX operation 450: move-object/from16 v8, v22
                o8 = o22;
                // DEX operation 451: goto/16 :goto_21
                block = 1359; continue dispatch;
            }
            case 452: { // :cond_1e
                // DEX operation 452: const-string v2, "\u652f\u51fa\u91d1\u989d"
                o2 = "\u652f\u51fa\u91d1\u989d";
                // DEX operation 453: invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z
                i2 = ((java.lang.String) o2).equals(((java.lang.Object) o3)) ? 1 : 0;
                // DEX operation 455: const-string v7, "\u8ba2\u5355\u91d1\u989d"
                o7 = "\u8ba2\u5355\u91d1\u989d";
                // DEX operation 456: const-string v13, "\u5143"
                o13 = "\u5143";
                // DEX operation 457: if-nez v2, :cond_1f
                if (i2 != 0) { block = 461; continue dispatch; }
                block = 458; continue dispatch;
            }
            case 458: { // 
                // DEX operation 458: invoke-virtual {v7, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z
                i2 = ((java.lang.String) o7).equals(((java.lang.Object) o3)) ? 1 : 0;
                // DEX operation 460: if-eqz v2, :cond_20
                if (i2 == 0) { block = 475; continue dispatch; }
                block = 461; continue dispatch;
            }
            case 461: { // :cond_1f
                // DEX operation 461: if-eqz v21, :cond_20
                if (i21 == 0) { block = 475; continue dispatch; }
                block = 462; continue dispatch;
            }
            case 462: { // 
                // DEX operation 462: add-int/lit8 v7, v26, 0x1
                i7 = i26 + (1);
                // DEX operation 463: invoke-interface {v1, v7}, Ljava/util/List;->get(I)Ljava/lang/Object;
                o2 = ((java.util.List) o1).get(i7);
                // DEX operation 465: check-cast v2, Ljava/lang/String;
                o2 = ((java.lang.String) o2);
                // DEX operation 466: invoke-virtual {v2, v13, v10}, Ljava/lang/String;->replace(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;
                o2 = ((java.lang.String) o2).replace(((java.lang.CharSequence) o13), ((java.lang.CharSequence) o10));
                // DEX operation 468: iget-boolean v3, v0, La4/e;->a:Z
                i3 = ((com.ledger.jz.setting.auto.billparser.e) o0).f38a ? 1 : 0;
                // DEX operation 469: if-nez v3, :cond_1c
                if (i3 != 0) { block = 443; continue dispatch; }
                block = 470; continue dispatch;
            }
            case 470: { // 
                // DEX operation 470: invoke-static {v2}, La4/e;->t(Ljava/lang/String;)Z
                i3 = com.ledger.jz.setting.auto.billparser.e.t(((java.lang.String) o2)) ? 1 : 0;
                // DEX operation 472: if-eqz v3, :cond_1c
                if (i3 == 0) { block = 443; continue dispatch; }
                block = 473; continue dispatch;
            }
            case 473: { // 
                // DEX operation 473: invoke-virtual {v0, v12, v2}, La4/e;->m(Lcom/ledger/jz/entity/DetailEntity;Ljava/lang/String;)V
                ((com.ledger.jz.setting.auto.billparser.e) o0).m(((com.ledger.jz.entity.DetailEntity) o12), ((java.lang.String) o2));
                // DEX operation 474: goto/16 :goto_b
                block = 372; continue dispatch;
            }
            case 475: { // :cond_20
                // DEX operation 475: const-string v2, "\u5b9e\u4ed8\u91d1\u989d\uff08\u5143\uff09"
                o2 = "\u5b9e\u4ed8\u91d1\u989d\uff08\u5143\uff09";
                // DEX operation 476: invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z
                i2 = ((java.lang.String) o2).equals(((java.lang.Object) o3)) ? 1 : 0;
                // DEX operation 478: if-eqz v2, :cond_21
                if (i2 == 0) { block = 491; continue dispatch; }
                block = 479; continue dispatch;
            }
            case 479: { // 
                // DEX operation 479: if-eqz v21, :cond_21
                if (i21 == 0) { block = 491; continue dispatch; }
                block = 480; continue dispatch;
            }
            case 480: { // 
                // DEX operation 480: add-int/lit8 v7, v26, 0x1
                i7 = i26 + (1);
                // DEX operation 481: invoke-interface {v1, v7}, Ljava/util/List;->get(I)Ljava/lang/Object;
                o2 = ((java.util.List) o1).get(i7);
                // DEX operation 483: check-cast v2, Ljava/lang/String;
                o2 = ((java.lang.String) o2);
                // DEX operation 484: invoke-virtual {v2, v13, v10}, Ljava/lang/String;->replace(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;
                o2 = ((java.lang.String) o2).replace(((java.lang.CharSequence) o13), ((java.lang.CharSequence) o10));
                // DEX operation 486: invoke-static {v2}, La4/e;->t(Ljava/lang/String;)Z
                i3 = com.ledger.jz.setting.auto.billparser.e.t(((java.lang.String) o2)) ? 1 : 0;
                // DEX operation 488: if-eqz v3, :cond_1c
                if (i3 == 0) { block = 443; continue dispatch; }
                block = 489; continue dispatch;
            }
            case 489: { // 
                // DEX operation 489: invoke-virtual {v0, v12, v2}, La4/e;->m(Lcom/ledger/jz/entity/DetailEntity;Ljava/lang/String;)V
                ((com.ledger.jz.setting.auto.billparser.e) o0).m(((com.ledger.jz.entity.DetailEntity) o12), ((java.lang.String) o2));
                // DEX operation 490: goto/16 :goto_b
                block = 372; continue dispatch;
            }
            case 491: { // :cond_21
                // DEX operation 491: const-string v2, "\u6536\u5165\u91d1\u989d"
                o2 = "\u6536\u5165\u91d1\u989d";
                // DEX operation 492: invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z
                i2 = ((java.lang.String) o2).equals(((java.lang.Object) o3)) ? 1 : 0;
                // DEX operation 494: if-nez v2, :cond_22
                if (i2 != 0) { block = 499; continue dispatch; }
                block = 495; continue dispatch;
            }
            case 495: { // 
                // DEX operation 495: const-string v2, "\u5b9e\u6536\u91d1\u989d\uff08\u5143\uff09"
                o2 = "\u5b9e\u6536\u91d1\u989d\uff08\u5143\uff09";
                // DEX operation 496: invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z
                i2 = ((java.lang.String) o2).equals(((java.lang.Object) o3)) ? 1 : 0;
                // DEX operation 498: if-eqz v2, :cond_23
                if (i2 == 0) { block = 520; continue dispatch; }
                block = 499; continue dispatch;
            }
            case 499: { // :cond_22
                // DEX operation 499: if-eqz v21, :cond_23
                if (i21 == 0) { block = 520; continue dispatch; }
                block = 500; continue dispatch;
            }
            case 500: { // 
                // DEX operation 500: add-int/lit8 v7, v26, 0x1
                i7 = i26 + (1);
                // DEX operation 501: invoke-interface {v1, v7}, Ljava/util/List;->get(I)Ljava/lang/Object;
                o2 = ((java.util.List) o1).get(i7);
                // DEX operation 503: check-cast v2, Ljava/lang/String;
                o2 = ((java.lang.String) o2);
                // DEX operation 504: invoke-virtual {v2, v13, v10}, Ljava/lang/String;->replace(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;
                o2 = ((java.lang.String) o2).replace(((java.lang.CharSequence) o13), ((java.lang.CharSequence) o10));
                // DEX operation 506: invoke-static {v2}, La4/e;->t(Ljava/lang/String;)Z
                i3 = com.ledger.jz.setting.auto.billparser.e.t(((java.lang.String) o2)) ? 1 : 0;
                // DEX operation 508: if-eqz v3, :cond_1c
                if (i3 == 0) { block = 443; continue dispatch; }
                block = 509; continue dispatch;
            }
            case 509: { // 
                // DEX operation 509: invoke-virtual {v0, v12, v2}, La4/e;->m(Lcom/ledger/jz/entity/DetailEntity;Ljava/lang/String;)V
                ((com.ledger.jz.setting.auto.billparser.e) o0).m(((com.ledger.jz.entity.DetailEntity) o12), ((java.lang.String) o2));
                // DEX operation 510: const/4 v2, 0x1
                i2 = 1;
                // DEX operation 511: iput v2, v12, Lcom/ledger/jz/entity/DetailEntity;->detailType:I
                ((com.ledger.jz.entity.DetailEntity) o12).detailType = i2;
                // DEX operation 512: move/from16 v14, p1
                i14 = i38;
                // DEX operation 513: move-object v3, v1
                o3 = o1;
                // DEX operation 514: move/from16 v19, v2
                i19 = i2;
                // DEX operation 515: move-object v2, v9
                o2 = o9;
                // DEX operation 516: move-object/from16 v21, v20
                o21 = o20;
                // DEX operation 517: move-object/from16 v6, v23
                o6 = o23;
                // DEX operation 518: move-object/from16 v1, v24
                o1 = o24;
                // DEX operation 519: goto/16 :goto_e
                block = 379; continue dispatch;
            }
            case 520: { // :cond_23
                // DEX operation 520: const-string v2, "\u5546\u6237\u540d\u79f0"
                o2 = "\u5546\u6237\u540d\u79f0";
                // DEX operation 521: invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z
                i13 = ((java.lang.String) o2).equals(((java.lang.Object) o3)) ? 1 : 0;
                // DEX operation 523: if-eqz v13, :cond_24
                if (i13 == 0) { block = 531; continue dispatch; }
                block = 524; continue dispatch;
            }
            case 524: { // 
                // DEX operation 524: if-eqz v21, :cond_24
                if (i21 == 0) { block = 531; continue dispatch; }
                block = 525; continue dispatch;
            }
            case 525: { // 
                // DEX operation 525: add-int/lit8 v7, v26, 0x1
                i7 = i26 + (1);
                // DEX operation 526: invoke-interface {v1, v7}, Ljava/util/List;->get(I)Ljava/lang/Object;
                o2 = ((java.util.List) o1).get(i7);
                // DEX operation 528: check-cast v2, Ljava/lang/String;
                o2 = ((java.lang.String) o2);
                // DEX operation 529: iput-object v2, v12, Lcom/ledger/jz/entity/DetailEntity;->remark:Ljava/lang/String;
                ((com.ledger.jz.entity.DetailEntity) o12).remark = ((java.lang.String) o2);
                // DEX operation 530: goto/16 :goto_b
                block = 372; continue dispatch;
            }
            case 531: { // :cond_24
                // DEX operation 531: const-string v13, "\u4e58\u8f66\u7ebf\u8def"
                o13 = "\u4e58\u8f66\u7ebf\u8def";
                // DEX operation 532: invoke-virtual {v13, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z
                i27 = ((java.lang.String) o13).equals(((java.lang.Object) o3)) ? 1 : 0;
                // DEX operation 534: move-object/from16 v28, v14
                o28 = o14;
                // DEX operation 535: const-string v14, "\u516c\u4ea4"
                o14 = "\u516c\u4ea4";
                // DEX operation 536: if-nez v27, :cond_25
                if (i27 != 0) { block = 543; continue dispatch; }
                block = 537; continue dispatch;
            }
            case 537: { // 
                // DEX operation 537: move-object/from16 v27, v6
                o27 = o6;
                // DEX operation 538: const-string v6, "\u4e58\u8f66\u4fe1\u606f"
                o6 = "\u4e58\u8f66\u4fe1\u606f";
                // DEX operation 539: invoke-virtual {v6, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z
                i6 = ((java.lang.String) o6).equals(((java.lang.Object) o3)) ? 1 : 0;
                // DEX operation 541: if-eqz v6, :cond_28
                if (i6 == 0) { block = 565; continue dispatch; }
                block = 542; continue dispatch;
            }
            case 542: { // 
                // DEX operation 542: goto :goto_10
                block = 544; continue dispatch;
            }
            case 543: { // :cond_25
                // DEX operation 543: move-object/from16 v27, v6
                o27 = o6;
                block = 544; continue dispatch;
            }
            case 544: { // :goto_10
                // DEX operation 544: if-eqz v21, :cond_28
                if (i21 == 0) { block = 565; continue dispatch; }
                block = 545; continue dispatch;
            }
            case 545: { // 
                // DEX operation 545: add-int/lit8 v7, v26, 0x1
                i7 = i26 + (1);
                // DEX operation 546: invoke-interface {v1, v7}, Ljava/util/List;->get(I)Ljava/lang/Object;
                o2 = ((java.util.List) o1).get(i7);
                // DEX operation 548: check-cast v2, Ljava/lang/String;
                o2 = ((java.lang.String) o2);
                // DEX operation 549: iput-object v2, v12, Lcom/ledger/jz/entity/DetailEntity;->remark:Ljava/lang/String;
                ((com.ledger.jz.entity.DetailEntity) o12).remark = ((java.lang.String) o2);
                // DEX operation 550: const-string v2, "\u5730\u94c1"
                o2 = "\u5730\u94c1";
                // DEX operation 551: invoke-static {v2, v1}, Lk0/a;->q(Ljava/lang/String;Ljava/util/List;)Z
                i3 = k0.a.q(((java.lang.String) o2), ((java.util.List) o1)) ? 1 : 0;
                // DEX operation 553: if-nez v3, :cond_26
                if (i3 != 0) { block = 558; continue dispatch; }
                block = 554; continue dispatch;
            }
            case 554: { // 
                // DEX operation 554: const-string v3, "\u8f68\u9053"
                o3 = "\u8f68\u9053";
                // DEX operation 555: invoke-static {v3, v1}, Lk0/a;->q(Ljava/lang/String;Ljava/util/List;)Z
                i3 = k0.a.q(((java.lang.String) o3), ((java.util.List) o1)) ? 1 : 0;
                // DEX operation 557: if-eqz v3, :cond_27
                if (i3 == 0) { block = 563; continue dispatch; }
                block = 558; continue dispatch;
            }
            case 558: { // :cond_26
                // DEX operation 558: invoke-static {v14, v1}, Lk0/a;->q(Ljava/lang/String;Ljava/util/List;)Z
                i3 = k0.a.q(((java.lang.String) o14), ((java.util.List) o1)) ? 1 : 0;
                // DEX operation 560: if-nez v3, :cond_27
                if (i3 != 0) { block = 563; continue dispatch; }
                block = 561; continue dispatch;
            }
            case 561: { // 
                // DEX operation 561: iput-object v2, v4, Lcom/ledger/jz/setting/auto/parser/ParserModel;->shop:Ljava/lang/String;
                ((com.ledger.jz.setting.auto.parser.ParserModel) o4).shop = ((java.lang.String) o2);
                // DEX operation 562: goto/16 :goto_b
                block = 372; continue dispatch;
            }
            case 563: { // :cond_27
                // DEX operation 563: iput-object v14, v4, Lcom/ledger/jz/setting/auto/parser/ParserModel;->shop:Ljava/lang/String;
                ((com.ledger.jz.setting.auto.parser.ParserModel) o4).shop = ((java.lang.String) o14);
                // DEX operation 564: goto/16 :goto_b
                block = 372; continue dispatch;
            }
            case 565: { // :cond_28
                // DEX operation 565: const-string v6, "\u5361\u53f7"
                o6 = "\u5361\u53f7";
                // DEX operation 566: invoke-virtual {v6, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z
                i6 = ((java.lang.String) o6).equals(((java.lang.Object) o3)) ? 1 : 0;
                // DEX operation 568: move/from16 v29, v6
                i29 = i6;
                // DEX operation 569: const-string v6, "****"
                o6 = "****";
                // DEX operation 570: move-object/from16 v30, v14
                o30 = o14;
                // DEX operation 571: const-string v14, "\u5c3e\u53f7"
                o14 = "\u5c3e\u53f7";
                // DEX operation 572: if-eqz v29, :cond_29
                if (i29 == 0) { block = 606; continue dispatch; }
                block = 573; continue dispatch;
            }
            case 573: { // 
                // DEX operation 573: if-eqz v21, :cond_29
                if (i21 == 0) { block = 606; continue dispatch; }
                block = 574; continue dispatch;
            }
            case 574: { // 
                // DEX operation 574: add-int/lit8 v7, v26, 0x1
                i7 = i26 + (1);
                // DEX operation 575: invoke-interface {v1, v7}, Ljava/util/List;->get(I)Ljava/lang/Object;
                o2 = ((java.util.List) o1).get(i7);
                // DEX operation 577: check-cast v2, Ljava/lang/String;
                o2 = ((java.lang.String) o2);
                // DEX operation 578: invoke-virtual {v2, v14, v10}, Ljava/lang/String;->replace(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;
                o2 = ((java.lang.String) o2).replace(((java.lang.CharSequence) o14), ((java.lang.CharSequence) o10));
                // DEX operation 580: iput-object v2, v4, Lcom/ledger/jz/setting/auto/parser/ParserModel;->account:Ljava/lang/String;
                ((com.ledger.jz.setting.auto.parser.ParserModel) o4).account = ((java.lang.String) o2);
                // DEX operation 581: add-int/lit8 v2, v26, 0x2
                i2 = i26 + (2);
                // DEX operation 582: invoke-interface {v1}, Ljava/util/List;->size()I
                i3 = ((java.util.List) o1).size();
                // DEX operation 584: if-ge v2, v3, :cond_18
                if (i2 >= i3) { block = 372; continue dispatch; }
                block = 585; continue dispatch;
            }
            case 585: { // 
                // DEX operation 585: invoke-interface {v1, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;
                o3 = ((java.util.List) o1).get(i2);
                // DEX operation 587: check-cast v3, Ljava/lang/String;
                o3 = ((java.lang.String) o3);
                // DEX operation 588: invoke-virtual {v3, v6}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z
                i3 = ((java.lang.String) o3).contains(((java.lang.CharSequence) o6)) ? 1 : 0;
                // DEX operation 590: if-eqz v3, :cond_18
                if (i3 == 0) { block = 372; continue dispatch; }
                block = 591; continue dispatch;
            }
            case 591: { // 
                // DEX operation 591: new-instance v3, Ljava/lang/StringBuilder;
                o3 = new java.lang.StringBuilder();
                // DEX operation 593: iget-object v5, v4, Lcom/ledger/jz/setting/auto/parser/ParserModel;->account:Ljava/lang/String;
                o5 = ((com.ledger.jz.setting.auto.parser.ParserModel) o4).account;
                // DEX operation 594: invoke-virtual {v3, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;
                ((java.lang.StringBuilder) o3).append(((java.lang.String) o5));
                // DEX operation 595: invoke-interface {v1, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;
                o5 = ((java.util.List) o1).get(i2);
                // DEX operation 597: check-cast v5, Ljava/lang/String;
                o5 = ((java.lang.String) o5);
                // DEX operation 598: invoke-virtual {v3, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;
                ((java.lang.StringBuilder) o3).append(((java.lang.String) o5));
                // DEX operation 599: invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;
                o3 = ((java.lang.StringBuilder) o3).toString();
                // DEX operation 601: iput-object v3, v4, Lcom/ledger/jz/setting/auto/parser/ParserModel;->account:Ljava/lang/String;
                ((com.ledger.jz.setting.auto.parser.ParserModel) o4).account = ((java.lang.String) o3);
                // DEX operation 602: move/from16 v14, p1
                i14 = i38;
                // DEX operation 603: move-object v3, v1
                o3 = o1;
                // DEX operation 604: move v7, v2
                i7 = i2;
                // DEX operation 605: goto/16 :goto_c
                block = 374; continue dispatch;
            }
            case 606: { // :cond_29
                // DEX operation 606: move-object/from16 v29, v7
                o29 = o7;
                // DEX operation 607: const-string v7, "\u5bf9\u65b9\u5361\u53f7"
                o7 = "\u5bf9\u65b9\u5361\u53f7";
                // DEX operation 608: invoke-virtual {v7, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z
                i7 = ((java.lang.String) o7).equals(((java.lang.Object) o3)) ? 1 : 0;
                // DEX operation 610: if-eqz v7, :cond_2b
                if (i7 == 0) { block = 652; continue dispatch; }
                block = 611; continue dispatch;
            }
            case 611: { // 
                // DEX operation 611: if-eqz v21, :cond_2b
                if (i21 == 0) { block = 652; continue dispatch; }
                block = 612; continue dispatch;
            }
            case 612: { // 
                // DEX operation 612: const/4 v7, 0x2
                i7 = 2;
                // DEX operation 613: iput v7, v12, Lcom/ledger/jz/entity/DetailEntity;->detailType:I
                ((com.ledger.jz.entity.DetailEntity) o12).detailType = i7;
                // DEX operation 614: add-int/lit8 v7, v26, 0x1
                i7 = i26 + (1);
                // DEX operation 615: invoke-interface {v1, v7}, Ljava/util/List;->get(I)Ljava/lang/Object;
                o2 = ((java.util.List) o1).get(i7);
                // DEX operation 617: check-cast v2, Ljava/lang/String;
                o2 = ((java.lang.String) o2);
                // DEX operation 618: invoke-virtual {v2, v14, v10}, Ljava/lang/String;->replace(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;
                o2 = ((java.lang.String) o2).replace(((java.lang.CharSequence) o14), ((java.lang.CharSequence) o10));
                // DEX operation 620: iput-object v2, v4, Lcom/ledger/jz/setting/auto/parser/ParserModel;->account2:Ljava/lang/String;
                ((com.ledger.jz.setting.auto.parser.ParserModel) o4).account2 = ((java.lang.String) o2);
                // DEX operation 621: add-int/lit8 v2, v26, 0x2
                i2 = i26 + (2);
                // DEX operation 622: invoke-interface {v1}, Ljava/util/List;->size()I
                i3 = ((java.util.List) o1).size();
                // DEX operation 624: if-ge v2, v3, :cond_2a
                if (i2 >= i3) { block = 650; continue dispatch; }
                block = 625; continue dispatch;
            }
            case 625: { // 
                // DEX operation 625: invoke-interface {v1, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;
                o3 = ((java.util.List) o1).get(i2);
                // DEX operation 627: check-cast v3, Ljava/lang/String;
                o3 = ((java.lang.String) o3);
                // DEX operation 628: invoke-virtual {v3, v6}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z
                i3 = ((java.lang.String) o3).contains(((java.lang.CharSequence) o6)) ? 1 : 0;
                // DEX operation 630: if-eqz v3, :cond_2a
                if (i3 == 0) { block = 650; continue dispatch; }
                block = 631; continue dispatch;
            }
            case 631: { // 
                // DEX operation 631: new-instance v3, Ljava/lang/StringBuilder;
                o3 = new java.lang.StringBuilder();
                // DEX operation 633: iget-object v5, v4, Lcom/ledger/jz/setting/auto/parser/ParserModel;->account2:Ljava/lang/String;
                o5 = ((com.ledger.jz.setting.auto.parser.ParserModel) o4).account2;
                // DEX operation 634: invoke-virtual {v3, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;
                ((java.lang.StringBuilder) o3).append(((java.lang.String) o5));
                // DEX operation 635: invoke-interface {v1, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;
                o5 = ((java.util.List) o1).get(i2);
                // DEX operation 637: check-cast v5, Ljava/lang/String;
                o5 = ((java.lang.String) o5);
                // DEX operation 638: invoke-virtual {v3, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;
                ((java.lang.StringBuilder) o3).append(((java.lang.String) o5));
                // DEX operation 639: invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;
                o3 = ((java.lang.StringBuilder) o3).toString();
                // DEX operation 641: iput-object v3, v4, Lcom/ledger/jz/setting/auto/parser/ParserModel;->account2:Ljava/lang/String;
                ((com.ledger.jz.setting.auto.parser.ParserModel) o4).account2 = ((java.lang.String) o3);
                // DEX operation 642: move-object v3, v1
                o3 = o1;
                // DEX operation 643: move v7, v2
                i7 = i2;
                block = 644; continue dispatch;
            }
            case 644: { // :goto_11
                // DEX operation 644: move-object v2, v9
                o2 = o9;
                // DEX operation 645: move-object/from16 v21, v20
                o21 = o20;
                // DEX operation 646: move-object/from16 v6, v23
                o6 = o23;
                // DEX operation 647: move-object/from16 v1, v24
                o1 = o24;
                // DEX operation 648: const/4 v14, 0x1
                i14 = 1;
                // DEX operation 649: goto/16 :goto_d
                block = 378; continue dispatch;
            }
            case 650: { // :cond_2a
                // DEX operation 650: move-object v3, v1
                o3 = o1;
                // DEX operation 651: goto :goto_11
                block = 644; continue dispatch;
            }
            case 652: { // :cond_2b
                // DEX operation 652: const-string v6, "\u6536\u6b3e\u65b9"
                o6 = "\u6536\u6b3e\u65b9";
                // DEX operation 653: invoke-virtual {v6, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z
                i6 = ((java.lang.String) o6).equals(((java.lang.Object) o3)) ? 1 : 0;
                // DEX operation 655: if-eqz v6, :cond_2d
                if (i6 == 0) { block = 678; continue dispatch; }
                block = 656; continue dispatch;
            }
            case 656: { // 
                // DEX operation 656: if-eqz v21, :cond_2d
                if (i21 == 0) { block = 678; continue dispatch; }
                block = 657; continue dispatch;
            }
            case 657: { // 
                // DEX operation 657: add-int/lit8 v7, v26, 0x1
                i7 = i26 + (1);
                // DEX operation 658: invoke-interface {v1, v7}, Ljava/util/List;->get(I)Ljava/lang/Object;
                o2 = ((java.util.List) o1).get(i7);
                // DEX operation 660: move-object v11, v2
                o11 = o2;
                // DEX operation 661: check-cast v11, Ljava/lang/String;
                o11 = ((java.lang.String) o11);
                // DEX operation 662: iget v2, v12, Lcom/ledger/jz/entity/DetailEntity;->detailType:I
                i2 = ((com.ledger.jz.entity.DetailEntity) o12).detailType;
                // DEX operation 663: if-nez v2, :cond_18
                if (i2 != 0) { block = 372; continue dispatch; }
                block = 664; continue dispatch;
            }
            case 664: { // 
                // DEX operation 664: iget-object v2, v12, Lcom/ledger/jz/entity/DetailEntity;->remark:Ljava/lang/String;
                o2 = ((com.ledger.jz.entity.DetailEntity) o12).remark;
                // DEX operation 665: if-nez v2, :cond_2c
                if (o2 != null) { block = 668; continue dispatch; }
                block = 666; continue dispatch;
            }
            case 666: { // 
                // DEX operation 666: iput-object v11, v12, Lcom/ledger/jz/entity/DetailEntity;->remark:Ljava/lang/String;
                ((com.ledger.jz.entity.DetailEntity) o12).remark = ((java.lang.String) o11);
                // DEX operation 667: goto/16 :goto_b
                block = 372; continue dispatch;
            }
            case 668: { // :cond_2c
                // DEX operation 668: new-instance v2, Ljava/lang/StringBuilder;
                o2 = new java.lang.StringBuilder();
                // DEX operation 670: iget-object v3, v12, Lcom/ledger/jz/entity/DetailEntity;->remark:Ljava/lang/String;
                o3 = ((com.ledger.jz.entity.DetailEntity) o12).remark;
                // DEX operation 671: invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;
                ((java.lang.StringBuilder) o2).append(((java.lang.String) o3));
                // DEX operation 672: invoke-virtual {v2, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;
                ((java.lang.StringBuilder) o2).append(((java.lang.String) o5));
                // DEX operation 673: invoke-virtual {v2, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;
                ((java.lang.StringBuilder) o2).append(((java.lang.String) o11));
                // DEX operation 674: invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;
                o2 = ((java.lang.StringBuilder) o2).toString();
                // DEX operation 676: iput-object v2, v12, Lcom/ledger/jz/entity/DetailEntity;->remark:Ljava/lang/String;
                ((com.ledger.jz.entity.DetailEntity) o12).remark = ((java.lang.String) o2);
                // DEX operation 677: goto/16 :goto_b
                block = 372; continue dispatch;
            }
            case 678: { // :cond_2d
                // DEX operation 678: const-string v6, "\u4ed8\u6b3e\u65b9"
                o6 = "\u4ed8\u6b3e\u65b9";
                // DEX operation 679: invoke-virtual {v6, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z
                i6 = ((java.lang.String) o6).equals(((java.lang.Object) o3)) ? 1 : 0;
                // DEX operation 681: if-eqz v6, :cond_2e
                if (i6 == 0) { block = 698; continue dispatch; }
                block = 682; continue dispatch;
            }
            case 682: { // 
                // DEX operation 682: if-eqz v21, :cond_2e
                if (i21 == 0) { block = 698; continue dispatch; }
                block = 683; continue dispatch;
            }
            case 683: { // 
                // DEX operation 683: add-int/lit8 v7, v26, 0x1
                i7 = i26 + (1);
                // DEX operation 684: invoke-interface {v1, v7}, Ljava/util/List;->get(I)Ljava/lang/Object;
                o2 = ((java.util.List) o1).get(i7);
                // DEX operation 686: check-cast v2, Ljava/lang/String;
                o2 = ((java.lang.String) o2);
                // DEX operation 687: if-eqz v11, :cond_18
                if (o11 == null) { block = 372; continue dispatch; }
                block = 688; continue dispatch;
            }
            case 688: { // 
                // DEX operation 688: invoke-virtual {v11, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z
                i2 = ((java.lang.String) o11).equals(((java.lang.Object) o2)) ? 1 : 0;
                // DEX operation 690: if-eqz v2, :cond_18
                if (i2 == 0) { block = 372; continue dispatch; }
                block = 691; continue dispatch;
            }
            case 691: { // 
                // DEX operation 691: iget v2, v12, Lcom/ledger/jz/entity/DetailEntity;->detailType:I
                i2 = ((com.ledger.jz.entity.DetailEntity) o12).detailType;
                // DEX operation 692: const/4 v3, 0x2
                i3 = 2;
                // DEX operation 693: if-eq v2, v3, :cond_18
                if (i2 == i3) { block = 372; continue dispatch; }
                block = 694; continue dispatch;
            }
            case 694: { // 
                // DEX operation 694: iput v3, v12, Lcom/ledger/jz/entity/DetailEntity;->detailType:I
                ((com.ledger.jz.entity.DetailEntity) o12).detailType = i3;
                // DEX operation 695: iput-object v15, v12, Lcom/ledger/jz/entity/DetailEntity;->remark:Ljava/lang/String;
                ((com.ledger.jz.entity.DetailEntity) o12).remark = ((java.lang.String) o15);
                // DEX operation 696: iput-object v15, v4, Lcom/ledger/jz/setting/auto/parser/ParserModel;->shop:Ljava/lang/String;
                ((com.ledger.jz.setting.auto.parser.ParserModel) o4).shop = ((java.lang.String) o15);
                // DEX operation 697: goto/16 :goto_b
                block = 372; continue dispatch;
            }
            case 698: { // :cond_2e
                // DEX operation 698: const-string v6, "\u4ed8\u6b3e\u5361"
                o6 = "\u4ed8\u6b3e\u5361";
                // DEX operation 699: invoke-virtual {v3, v6}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z
                i7 = ((java.lang.String) o3).startsWith(((java.lang.String) o6)) ? 1 : 0;
                // DEX operation 701: if-nez v7, :cond_2f
                if (i7 != 0) { block = 713; continue dispatch; }
                block = 702; continue dispatch;
            }
            case 702: { // 
                // DEX operation 702: invoke-virtual {v8, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z
                i7 = ((java.lang.String) o8).equals(((java.lang.Object) o3)) ? 1 : 0;
                // DEX operation 704: if-nez v7, :cond_2f
                if (i7 != 0) { block = 713; continue dispatch; }
                block = 705; continue dispatch;
            }
            case 705: { // 
                // DEX operation 705: const-string v7, "\u9000\u6b3e\u65b9\u5f0f"
                o7 = "\u9000\u6b3e\u65b9\u5f0f";
                // DEX operation 706: invoke-virtual {v7, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z
                i7 = ((java.lang.String) o7).equals(((java.lang.Object) o3)) ? 1 : 0;
                // DEX operation 708: if-nez v7, :cond_2f
                if (i7 != 0) { block = 713; continue dispatch; }
                block = 709; continue dispatch;
            }
            case 709: { // 
                // DEX operation 709: const-string v7, "\u6765\u81ea\u4e8e"
                o7 = "\u6765\u81ea\u4e8e";
                // DEX operation 710: invoke-virtual {v7, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z
                i7 = ((java.lang.String) o7).equals(((java.lang.Object) o3)) ? 1 : 0;
                // DEX operation 712: if-eqz v7, :cond_30
                if (i7 == 0) { block = 720; continue dispatch; }
                block = 713; continue dispatch;
            }
            case 713: { // :cond_2f
                // DEX operation 713: if-eqz v21, :cond_30
                if (i21 == 0) { block = 720; continue dispatch; }
                block = 714; continue dispatch;
            }
            case 714: { // 
                // DEX operation 714: add-int/lit8 v7, v26, 0x1
                i7 = i26 + (1);
                // DEX operation 715: invoke-interface {v1, v7}, Ljava/util/List;->get(I)Ljava/lang/Object;
                o2 = ((java.util.List) o1).get(i7);
                // DEX operation 717: check-cast v2, Ljava/lang/String;
                o2 = ((java.lang.String) o2);
                // DEX operation 718: iput-object v2, v4, Lcom/ledger/jz/setting/auto/parser/ParserModel;->account:Ljava/lang/String;
                ((com.ledger.jz.setting.auto.parser.ParserModel) o4).account = ((java.lang.String) o2);
                // DEX operation 719: goto/16 :goto_b
                block = 372; continue dispatch;
            }
            case 720: { // :cond_30
                // DEX operation 720: const-string v7, "\u4fe1\u7528\u5361\u53f7"
                o7 = "\u4fe1\u7528\u5361\u53f7";
                // DEX operation 721: invoke-virtual {v7, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z
                i7 = ((java.lang.String) o7).equals(((java.lang.Object) o3)) ? 1 : 0;
                // DEX operation 723: const-string v14, "\u6536\u6b3e\u5361"
                o14 = "\u6536\u6b3e\u5361";
                // DEX operation 724: if-nez v7, :cond_32
                if (i7 != 0) { block = 735; continue dispatch; }
                block = 725; continue dispatch;
            }
            case 725: { // 
                // DEX operation 725: const-string v7, "\u6536\u6b3e\u65b9\u5f0f"
                o7 = "\u6536\u6b3e\u65b9\u5f0f";
                // DEX operation 726: invoke-virtual {v7, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z
                i7 = ((java.lang.String) o7).equals(((java.lang.Object) o3)) ? 1 : 0;
                // DEX operation 728: if-nez v7, :cond_32
                if (i7 != 0) { block = 735; continue dispatch; }
                block = 729; continue dispatch;
            }
            case 729: { // 
                // DEX operation 729: invoke-virtual {v14, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z
                i7 = ((java.lang.String) o14).equals(((java.lang.Object) o3)) ? 1 : 0;
                // DEX operation 731: if-eqz v7, :cond_31
                if (i7 == 0) { block = 733; continue dispatch; }
                block = 732; continue dispatch;
            }
            case 732: { // 
                // DEX operation 732: goto :goto_12
                block = 735; continue dispatch;
            }
            case 733: { // :cond_31
                // DEX operation 733: move-object/from16 v7, v20
                o7 = o20;
                // DEX operation 734: goto :goto_13
                block = 751; continue dispatch;
            }
            case 735: { // :cond_32, :goto_12
                // DEX operation 735: if-eqz v21, :cond_31
                if (i21 == 0) { block = 733; continue dispatch; }
                block = 736; continue dispatch;
            }
            case 736: { // 
                // DEX operation 736: iget v2, v12, Lcom/ledger/jz/entity/DetailEntity;->detailType:I
                i2 = ((com.ledger.jz.entity.DetailEntity) o12).detailType;
                // DEX operation 737: const/4 v3, 0x2
                i3 = 2;
                // DEX operation 738: if-ne v2, v3, :cond_33
                if (i2 != i3) { block = 745; continue dispatch; }
                block = 739; continue dispatch;
            }
            case 739: { // 
                // DEX operation 739: add-int/lit8 v7, v26, 0x1
                i7 = i26 + (1);
                // DEX operation 740: invoke-interface {v1, v7}, Ljava/util/List;->get(I)Ljava/lang/Object;
                o2 = ((java.util.List) o1).get(i7);
                // DEX operation 742: check-cast v2, Ljava/lang/String;
                o2 = ((java.lang.String) o2);
                // DEX operation 743: iput-object v2, v4, Lcom/ledger/jz/setting/auto/parser/ParserModel;->account2:Ljava/lang/String;
                ((com.ledger.jz.setting.auto.parser.ParserModel) o4).account2 = ((java.lang.String) o2);
                // DEX operation 744: goto/16 :goto_b
                block = 372; continue dispatch;
            }
            case 745: { // :cond_33
                // DEX operation 745: add-int/lit8 v7, v26, 0x1
                i7 = i26 + (1);
                // DEX operation 746: invoke-interface {v1, v7}, Ljava/util/List;->get(I)Ljava/lang/Object;
                o2 = ((java.util.List) o1).get(i7);
                // DEX operation 748: check-cast v2, Ljava/lang/String;
                o2 = ((java.lang.String) o2);
                // DEX operation 749: iput-object v2, v4, Lcom/ledger/jz/setting/auto/parser/ParserModel;->account:Ljava/lang/String;
                ((com.ledger.jz.setting.auto.parser.ParserModel) o4).account = ((java.lang.String) o2);
                // DEX operation 750: goto/16 :goto_b
                block = 372; continue dispatch;
            }
            case 751: { // :goto_13
                // DEX operation 751: invoke-virtual {v7, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z
                i20 = ((java.lang.String) o7).equals(((java.lang.Object) o3)) ? 1 : 0;
                // DEX operation 753: if-nez v20, :cond_34
                if (i20 != 0) { block = 764; continue dispatch; }
                block = 754; continue dispatch;
            }
            case 754: { // 
                // DEX operation 754: move-object/from16 v20, v8
                o20 = o8;
                // DEX operation 755: invoke-virtual {v3}, Ljava/lang/String;->length()I
                i8 = ((java.lang.String) o3).length();
                // DEX operation 757: move-object/from16 v31, v11
                o31 = o11;
                // DEX operation 758: const/4 v11, 0x4
                i11 = 4;
                // DEX operation 759: if-ne v8, v11, :cond_37
                if (i8 != i11) { block = 796; continue dispatch; }
                block = 760; continue dispatch;
            }
            case 760: { // 
                // DEX operation 760: invoke-virtual {v3, v7}, Ljava/lang/String;->endsWith(Ljava/lang/String;)Z
                i8 = ((java.lang.String) o3).endsWith(((java.lang.String) o7)) ? 1 : 0;
                // DEX operation 762: if-eqz v8, :cond_37
                if (i8 == 0) { block = 796; continue dispatch; }
                block = 763; continue dispatch;
            }
            case 763: { // 
                // DEX operation 763: goto :goto_14
                block = 766; continue dispatch;
            }
            case 764: { // :cond_34
                // DEX operation 764: move-object/from16 v20, v8
                o20 = o8;
                // DEX operation 765: move-object/from16 v31, v11
                o31 = o11;
                block = 766; continue dispatch;
            }
            case 766: { // :goto_14
                // DEX operation 766: if-eqz v21, :cond_37
                if (i21 == 0) { block = 796; continue dispatch; }
                block = 767; continue dispatch;
            }
            case 767: { // 
                // DEX operation 767: add-int/lit8 v2, v26, 0x1
                i2 = i26 + (1);
                // DEX operation 768: invoke-interface {v1, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;
                o3 = ((java.util.List) o1).get(i2);
                // DEX operation 770: check-cast v3, Ljava/lang/String;
                o3 = ((java.lang.String) o3);
                // DEX operation 771: const-string v5, "|"
                o5 = "|";
                // DEX operation 772: invoke-virtual {v3, v5}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z
                i6 = ((java.lang.String) o3).contains(((java.lang.CharSequence) o5)) ? 1 : 0;
                // DEX operation 774: if-eqz v6, :cond_35
                if (i6 == 0) { block = 781; continue dispatch; }
                block = 775; continue dispatch;
            }
            case 775: { // 
                // DEX operation 775: invoke-virtual {v3, v5}, Ljava/lang/String;->indexOf(Ljava/lang/String;)I
                i5 = ((java.lang.String) o3).indexOf(((java.lang.String) o5));
                // DEX operation 777: const/16 v19, 0x1
                i19 = 1;
                // DEX operation 778: add-int/lit8 v5, v5, 0x1
                i5 = i5 + (1);
                // DEX operation 779: invoke-virtual {v3, v5}, Ljava/lang/String;->substring(I)Ljava/lang/String;
                o3 = ((java.lang.String) o3).substring(i5);
                block = 781; continue dispatch;
            }
            case 781: { // :cond_35
                // DEX operation 781: const-string v5, "yyyy\u5e74MM\u6708dd\u65e5 HH:mm:ss"
                o5 = "yyyy\u5e74MM\u6708dd\u65e5 HH:mm:ss";
                // DEX operation 782: invoke-static {v3, v5}, La4/e;->f(Ljava/lang/String;Ljava/lang/String;)Ljava/util/Date;
                o3 = com.ledger.jz.setting.auto.billparser.e.f(((java.lang.String) o3), ((java.lang.String) o5));
                // DEX operation 784: iput-object v3, v12, Lcom/ledger/jz/entity/DetailEntity;->time:Ljava/util/Date;
                ((com.ledger.jz.entity.DetailEntity) o12).time = ((java.util.Date) o3);
                block = 785; continue dispatch;
            }
            case 785: { // :cond_36, :goto_15
                // DEX operation 785: move/from16 v14, p1
                i14 = i38;
                // DEX operation 786: move-object v3, v1
                o3 = o1;
                // DEX operation 787: move-object/from16 v21, v7
                o21 = o7;
                // DEX operation 788: move-object/from16 v8, v22
                o8 = o22;
                // DEX operation 789: move-object/from16 v6, v23
                o6 = o23;
                // DEX operation 790: move-object/from16 v1, v24
                o1 = o24;
                // DEX operation 791: move-object/from16 v11, v31
                o11 = o31;
                // DEX operation 792: const/16 v19, 0x1
                i19 = 1;
                // DEX operation 793: move v7, v2
                i7 = i2;
                // DEX operation 794: move-object v2, v9
                o2 = o9;
                // DEX operation 795: goto/16 :goto_22
                block = 1363; continue dispatch;
            }
            case 796: { // :cond_37
                // DEX operation 796: iget-object v8, v12, Lcom/ledger/jz/entity/DetailEntity;->time:Ljava/util/Date;
                o8 = ((com.ledger.jz.entity.DetailEntity) o12).time;
                // DEX operation 797: const-string v11, "yyyy-MM-dd HH:mm:ss"
                o11 = "yyyy-MM-dd HH:mm:ss";
                // DEX operation 798: if-nez v8, :cond_38
                if (o8 != null) { block = 812; continue dispatch; }
                block = 799; continue dispatch;
            }
            case 799: { // 
                // DEX operation 799: const-string v8, "\u521b\u5efa\u65f6\u95f4"
                o8 = "\u521b\u5efa\u65f6\u95f4";
                // DEX operation 800: invoke-virtual {v8, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z
                i8 = ((java.lang.String) o8).equals(((java.lang.Object) o3)) ? 1 : 0;
                // DEX operation 802: if-eqz v8, :cond_38
                if (i8 == 0) { block = 812; continue dispatch; }
                block = 803; continue dispatch;
            }
            case 803: { // 
                // DEX operation 803: if-eqz v21, :cond_38
                if (i21 == 0) { block = 812; continue dispatch; }
                block = 804; continue dispatch;
            }
            case 804: { // 
                // DEX operation 804: add-int/lit8 v2, v26, 0x1
                i2 = i26 + (1);
                // DEX operation 805: invoke-interface {v1, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;
                o3 = ((java.util.List) o1).get(i2);
                // DEX operation 807: check-cast v3, Ljava/lang/String;
                o3 = ((java.lang.String) o3);
                // DEX operation 808: invoke-static {v3, v11}, La4/e;->f(Ljava/lang/String;Ljava/lang/String;)Ljava/util/Date;
                o3 = com.ledger.jz.setting.auto.billparser.e.f(((java.lang.String) o3), ((java.lang.String) o11));
                // DEX operation 810: iput-object v3, v12, Lcom/ledger/jz/entity/DetailEntity;->time:Ljava/util/Date;
                ((com.ledger.jz.entity.DetailEntity) o12).time = ((java.util.Date) o3);
                // DEX operation 811: goto :goto_15
                block = 785; continue dispatch;
            }
            case 812: { // :cond_38
                // DEX operation 812: const-string v8, "\u5206\u7c7b"
                o8 = "\u5206\u7c7b";
                // DEX operation 813: invoke-virtual {v8, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z
                i8 = ((java.lang.String) o8).equals(((java.lang.Object) o3)) ? 1 : 0;
                // DEX operation 815: move/from16 v32, v8
                i32 = i8;
                // DEX operation 816: const-string v8, "\u4fe1\u7528\u5361\u8fd8\u6b3e"
                o8 = "\u4fe1\u7528\u5361\u8fd8\u6b3e";
                // DEX operation 817: if-eqz v32, :cond_3a
                if (i32 == 0) { block = 833; continue dispatch; }
                block = 818; continue dispatch;
            }
            case 818: { // 
                // DEX operation 818: if-eqz v21, :cond_3a
                if (i21 == 0) { block = 833; continue dispatch; }
                block = 819; continue dispatch;
            }
            case 819: { // 
                // DEX operation 819: add-int/lit8 v2, v26, 0x1
                i2 = i26 + (1);
                // DEX operation 820: invoke-interface {v1, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;
                o3 = ((java.util.List) o1).get(i2);
                // DEX operation 822: check-cast v3, Ljava/lang/String;
                o3 = ((java.lang.String) o3);
                // DEX operation 823: iput-object v3, v4, Lcom/ledger/jz/setting/auto/parser/ParserModel;->shop:Ljava/lang/String;
                ((com.ledger.jz.setting.auto.parser.ParserModel) o4).shop = ((java.lang.String) o3);
                // DEX operation 824: iget-object v5, v12, Lcom/ledger/jz/entity/DetailEntity;->remark:Ljava/lang/String;
                o5 = ((com.ledger.jz.entity.DetailEntity) o12).remark;
                // DEX operation 825: if-nez v5, :cond_39
                if (o5 != null) { block = 827; continue dispatch; }
                block = 826; continue dispatch;
            }
            case 826: { // 
                // DEX operation 826: iput-object v3, v12, Lcom/ledger/jz/entity/DetailEntity;->remark:Ljava/lang/String;
                ((com.ledger.jz.entity.DetailEntity) o12).remark = ((java.lang.String) o3);
                block = 827; continue dispatch;
            }
            case 827: { // :cond_39
                // DEX operation 827: invoke-virtual {v3, v8}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z
                i3 = ((java.lang.String) o3).contains(((java.lang.CharSequence) o8)) ? 1 : 0;
                // DEX operation 829: if-eqz v3, :cond_36
                if (i3 == 0) { block = 785; continue dispatch; }
                block = 830; continue dispatch;
            }
            case 830: { // 
                // DEX operation 830: const/4 v3, 0x2
                i3 = 2;
                // DEX operation 831: iput v3, v12, Lcom/ledger/jz/entity/DetailEntity;->detailType:I
                ((com.ledger.jz.entity.DetailEntity) o12).detailType = i3;
                // DEX operation 832: goto :goto_15
                block = 785; continue dispatch;
            }
            case 833: { // :cond_3a
                // DEX operation 833: move-object/from16 v32, v11
                o32 = o11;
                // DEX operation 834: const-string v11, "\u9644\u8a00"
                o11 = "\u9644\u8a00";
                // DEX operation 835: invoke-virtual {v11, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z
                i11 = ((java.lang.String) o11).equals(((java.lang.Object) o3)) ? 1 : 0;
                // DEX operation 837: if-eqz v11, :cond_3e
                if (i11 == 0) { block = 869; continue dispatch; }
                block = 838; continue dispatch;
            }
            case 838: { // 
                // DEX operation 838: if-eqz v21, :cond_3e
                if (i21 == 0) { block = 869; continue dispatch; }
                block = 839; continue dispatch;
            }
            case 839: { // 
                // DEX operation 839: add-int/lit8 v2, v26, 0x1
                i2 = i26 + (1);
                // DEX operation 840: invoke-interface {v1, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;
                o3 = ((java.util.List) o1).get(i2);
                // DEX operation 842: check-cast v3, Ljava/lang/String;
                o3 = ((java.lang.String) o3);
                // DEX operation 843: const-string v6, "\u65e0"
                o6 = "\u65e0";
                // DEX operation 844: invoke-virtual {v6, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z
                i6 = ((java.lang.String) o6).equals(((java.lang.Object) o3)) ? 1 : 0;
                // DEX operation 846: if-eqz v6, :cond_3b
                if (i6 == 0) { block = 848; continue dispatch; }
                block = 847; continue dispatch;
            }
            case 847: { // 
                // DEX operation 847: goto :goto_15
                block = 785; continue dispatch;
            }
            case 848: { // :cond_3b
                // DEX operation 848: const-string v6, "\u5fae\u4fe1\u96f6\u94b1\u63d0\u73b0"
                o6 = "\u5fae\u4fe1\u96f6\u94b1\u63d0\u73b0";
                // DEX operation 849: iget-object v8, v12, Lcom/ledger/jz/entity/DetailEntity;->remark:Ljava/lang/String;
                o8 = ((com.ledger.jz.entity.DetailEntity) o12).remark;
                // DEX operation 850: invoke-virtual {v6, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z
                i6 = ((java.lang.String) o6).equals(((java.lang.Object) o8)) ? 1 : 0;
                // DEX operation 852: if-eqz v6, :cond_3c
                if (i6 == 0) { block = 855; continue dispatch; }
                block = 853; continue dispatch;
            }
            case 853: { // 
                // DEX operation 853: const-string v6, "\u5fae\u4fe1\u94b1\u5305"
                o6 = "\u5fae\u4fe1\u94b1\u5305";
                // DEX operation 854: iput-object v6, v4, Lcom/ledger/jz/setting/auto/parser/ParserModel;->account:Ljava/lang/String;
                ((com.ledger.jz.setting.auto.parser.ParserModel) o4).account = ((java.lang.String) o6);
                block = 855; continue dispatch;
            }
            case 855: { // :cond_3c
                // DEX operation 855: iget-object v6, v12, Lcom/ledger/jz/entity/DetailEntity;->remark:Ljava/lang/String;
                o6 = ((com.ledger.jz.entity.DetailEntity) o12).remark;
                // DEX operation 856: if-nez v6, :cond_3d
                if (o6 != null) { block = 859; continue dispatch; }
                block = 857; continue dispatch;
            }
            case 857: { // 
                // DEX operation 857: iput-object v3, v12, Lcom/ledger/jz/entity/DetailEntity;->remark:Ljava/lang/String;
                ((com.ledger.jz.entity.DetailEntity) o12).remark = ((java.lang.String) o3);
                // DEX operation 858: goto/16 :goto_15
                block = 785; continue dispatch;
            }
            case 859: { // :cond_3d
                // DEX operation 859: new-instance v6, Ljava/lang/StringBuilder;
                o6 = new java.lang.StringBuilder();
                // DEX operation 861: iget-object v8, v12, Lcom/ledger/jz/entity/DetailEntity;->remark:Ljava/lang/String;
                o8 = ((com.ledger.jz.entity.DetailEntity) o12).remark;
                // DEX operation 862: invoke-virtual {v6, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;
                ((java.lang.StringBuilder) o6).append(((java.lang.String) o8));
                // DEX operation 863: invoke-virtual {v6, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;
                ((java.lang.StringBuilder) o6).append(((java.lang.String) o5));
                // DEX operation 864: invoke-virtual {v6, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;
                ((java.lang.StringBuilder) o6).append(((java.lang.String) o3));
                // DEX operation 865: invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;
                o3 = ((java.lang.StringBuilder) o6).toString();
                // DEX operation 867: iput-object v3, v12, Lcom/ledger/jz/entity/DetailEntity;->remark:Ljava/lang/String;
                ((com.ledger.jz.entity.DetailEntity) o12).remark = ((java.lang.String) o3);
                // DEX operation 868: goto/16 :goto_15
                block = 785; continue dispatch;
            }
            case 869: { // :cond_3e
                // DEX operation 869: const-string v11, "\u4ea4\u6613\u7c7b\u578b"
                o11 = "\u4ea4\u6613\u7c7b\u578b";
                // DEX operation 870: invoke-virtual {v11, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z
                i33 = ((java.lang.String) o11).equals(((java.lang.Object) o3)) ? 1 : 0;
                // DEX operation 872: if-eqz v33, :cond_40
                if (i33 == 0) { block = 887; continue dispatch; }
                block = 873; continue dispatch;
            }
            case 873: { // 
                // DEX operation 873: if-eqz v21, :cond_40
                if (i21 == 0) { block = 887; continue dispatch; }
                block = 874; continue dispatch;
            }
            case 874: { // 
                // DEX operation 874: add-int/lit8 v2, v26, 0x1
                i2 = i26 + (1);
                // DEX operation 875: invoke-interface {v1, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;
                o3 = ((java.util.List) o1).get(i2);
                // DEX operation 877: check-cast v3, Ljava/lang/String;
                o3 = ((java.lang.String) o3);
                // DEX operation 878: iget-object v5, v12, Lcom/ledger/jz/entity/DetailEntity;->remark:Ljava/lang/String;
                o5 = ((com.ledger.jz.entity.DetailEntity) o12).remark;
                // DEX operation 879: if-nez v5, :cond_3f
                if (o5 != null) { block = 881; continue dispatch; }
                block = 880; continue dispatch;
            }
            case 880: { // 
                // DEX operation 880: iput-object v3, v12, Lcom/ledger/jz/entity/DetailEntity;->remark:Ljava/lang/String;
                ((com.ledger.jz.entity.DetailEntity) o12).remark = ((java.lang.String) o3);
                block = 881; continue dispatch;
            }
            case 881: { // :cond_3f
                // DEX operation 881: invoke-virtual {v8, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z
                i3 = ((java.lang.String) o8).equals(((java.lang.Object) o3)) ? 1 : 0;
                // DEX operation 883: if-eqz v3, :cond_36
                if (i3 == 0) { block = 785; continue dispatch; }
                block = 884; continue dispatch;
            }
            case 884: { // 
                // DEX operation 884: const/4 v3, 0x2
                i3 = 2;
                // DEX operation 885: iput v3, v12, Lcom/ledger/jz/entity/DetailEntity;->detailType:I
                ((com.ledger.jz.entity.DetailEntity) o12).detailType = i3;
                // DEX operation 886: goto/16 :goto_15
                block = 785; continue dispatch;
            }
            case 887: { // :cond_40
                // DEX operation 887: move-object/from16 v33, v8
                o33 = o8;
                // DEX operation 888: const-string v8, "\u4fe1\u7528\u5361\u5361\u53f7"
                o8 = "\u4fe1\u7528\u5361\u5361\u53f7";
                // DEX operation 889: invoke-virtual {v8, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z
                i34 = ((java.lang.String) o8).equals(((java.lang.Object) o3)) ? 1 : 0;
                // DEX operation 891: if-eqz v34, :cond_41
                if (i34 == 0) { block = 902; continue dispatch; }
                block = 892; continue dispatch;
            }
            case 892: { // 
                // DEX operation 892: if-eqz v21, :cond_41
                if (i21 == 0) { block = 902; continue dispatch; }
                block = 893; continue dispatch;
            }
            case 893: { // 
                // DEX operation 893: add-int/lit8 v2, v26, 0x1
                i2 = i26 + (1);
                // DEX operation 894: invoke-interface {v1, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;
                o3 = ((java.util.List) o1).get(i2);
                // DEX operation 896: check-cast v3, Ljava/lang/String;
                o3 = ((java.lang.String) o3);
                // DEX operation 897: iput-object v3, v4, Lcom/ledger/jz/setting/auto/parser/ParserModel;->account2:Ljava/lang/String;
                ((com.ledger.jz.setting.auto.parser.ParserModel) o4).account2 = ((java.lang.String) o3);
                // DEX operation 898: iget-object v3, v4, Lcom/ledger/jz/setting/auto/parser/ParserModel;->account:Ljava/lang/String;
                o3 = ((com.ledger.jz.setting.auto.parser.ParserModel) o4).account;
                // DEX operation 899: if-nez v3, :cond_36
                if (o3 != null) { block = 785; continue dispatch; }
                block = 900; continue dispatch;
            }
            case 900: { // 
                // DEX operation 900: iput-object v10, v4, Lcom/ledger/jz/setting/auto/parser/ParserModel;->account:Ljava/lang/String;
                ((com.ledger.jz.setting.auto.parser.ParserModel) o4).account = ((java.lang.String) o10);
                // DEX operation 901: goto/16 :goto_15
                block = 785; continue dispatch;
            }
            case 902: { // :cond_41
                // DEX operation 902: move-object/from16 v34, v8
                o34 = o8;
                // DEX operation 903: const-string v8, "\u6536\u6b3e\u4eba"
                o8 = "\u6536\u6b3e\u4eba";
                // DEX operation 904: invoke-virtual {v8, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z
                i8 = ((java.lang.String) o8).equals(((java.lang.Object) o3)) ? 1 : 0;
                // DEX operation 906: if-eqz v8, :cond_43
                if (i8 == 0) { block = 940; continue dispatch; }
                block = 907; continue dispatch;
            }
            case 907: { // 
                // DEX operation 907: if-eqz v21, :cond_43
                if (i21 == 0) { block = 940; continue dispatch; }
                block = 908; continue dispatch;
            }
            case 908: { // 
                // DEX operation 908: iget-object v2, v12, Lcom/ledger/jz/entity/DetailEntity;->remark:Ljava/lang/String;
                o2 = ((com.ledger.jz.entity.DetailEntity) o12).remark;
                // DEX operation 909: if-nez v2, :cond_42
                if (o2 != null) { block = 916; continue dispatch; }
                block = 910; continue dispatch;
            }
            case 910: { // 
                // DEX operation 910: add-int/lit8 v2, v26, 0x1
                i2 = i26 + (1);
                // DEX operation 911: invoke-interface {v1, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;
                o3 = ((java.util.List) o1).get(i2);
                // DEX operation 913: check-cast v3, Ljava/lang/String;
                o3 = ((java.lang.String) o3);
                // DEX operation 914: iput-object v3, v12, Lcom/ledger/jz/entity/DetailEntity;->remark:Ljava/lang/String;
                ((com.ledger.jz.entity.DetailEntity) o12).remark = ((java.lang.String) o3);
                // DEX operation 915: goto/16 :goto_15
                block = 785; continue dispatch;
            }
            case 916: { // :cond_42
                // DEX operation 916: new-instance v2, Ljava/lang/StringBuilder;
                o2 = new java.lang.StringBuilder();
                // DEX operation 918: iget-object v3, v12, Lcom/ledger/jz/entity/DetailEntity;->remark:Ljava/lang/String;
                o3 = ((com.ledger.jz.entity.DetailEntity) o12).remark;
                // DEX operation 919: invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;
                ((java.lang.StringBuilder) o2).append(((java.lang.String) o3));
                // DEX operation 920: invoke-virtual {v2, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;
                ((java.lang.StringBuilder) o2).append(((java.lang.String) o5));
                // DEX operation 921: add-int/lit8 v3, v26, 0x1
                i3 = i26 + (1);
                // DEX operation 922: invoke-interface {v1, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;
                o5 = ((java.util.List) o1).get(i3);
                // DEX operation 924: check-cast v5, Ljava/lang/String;
                o5 = ((java.lang.String) o5);
                // DEX operation 925: invoke-virtual {v2, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;
                ((java.lang.StringBuilder) o2).append(((java.lang.String) o5));
                // DEX operation 926: invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;
                o2 = ((java.lang.StringBuilder) o2).toString();
                // DEX operation 928: iput-object v2, v12, Lcom/ledger/jz/entity/DetailEntity;->remark:Ljava/lang/String;
                ((com.ledger.jz.entity.DetailEntity) o12).remark = ((java.lang.String) o2);
                // DEX operation 929: move/from16 v14, p1
                i14 = i38;
                // DEX operation 930: move-object/from16 v21, v7
                o21 = o7;
                // DEX operation 931: move-object v2, v9
                o2 = o9;
                // DEX operation 932: move-object/from16 v8, v22
                o8 = o22;
                // DEX operation 933: move-object/from16 v6, v23
                o6 = o23;
                // DEX operation 934: move-object/from16 v11, v31
                o11 = o31;
                // DEX operation 935: const/16 v19, 0x1
                i19 = 1;
                // DEX operation 936: move v7, v3
                i7 = i3;
                // DEX operation 937: move-object v3, v1
                o3 = o1;
                // DEX operation 938: move-object/from16 v1, v24
                o1 = o24;
                // DEX operation 939: goto/16 :goto_22
                block = 1363; continue dispatch;
            }
            case 940: { // :cond_43
                // DEX operation 940: const-string v8, "\u8f6c\u51fa\u6210\u529f"
                o8 = "\u8f6c\u51fa\u6210\u529f";
                // DEX operation 941: invoke-virtual {v8, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z
                i8 = ((java.lang.String) o8).equals(((java.lang.Object) o3)) ? 1 : 0;
                // DEX operation 943: if-eqz v8, :cond_45
                if (i8 == 0) { block = 966; continue dispatch; }
                block = 944; continue dispatch;
            }
            case 944: { // 
                // DEX operation 944: if-lez v26, :cond_45
                if (i26 <= 0) { block = 966; continue dispatch; }
                block = 945; continue dispatch;
            }
            case 945: { // 
                // DEX operation 945: add-int/lit8 v2, v26, -0x1
                i2 = i26 + (-1);
                // DEX operation 946: invoke-interface {v1, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;
                o2 = ((java.util.List) o1).get(i2);
                // DEX operation 948: check-cast v2, Ljava/lang/String;
                o2 = ((java.lang.String) o2);
                // DEX operation 949: invoke-virtual {v2, v9}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z
                i3 = ((java.lang.String) o2).contains(((java.lang.CharSequence) o9)) ? 1 : 0;
                // DEX operation 951: if-eqz v3, :cond_44
                if (i3 == 0) { block = 959; continue dispatch; }
                block = 952; continue dispatch;
            }
            case 952: { // 
                // DEX operation 952: invoke-static {v2}, Lq2/d;->i(Ljava/lang/String;)Ljava/lang/String;
                o2 = com.ledger.jz.core.util.d.i(((java.lang.String) o2));
                // DEX operation 954: invoke-static {v2}, La4/e;->t(Ljava/lang/String;)Z
                i3 = com.ledger.jz.setting.auto.billparser.e.t(((java.lang.String) o2)) ? 1 : 0;
                // DEX operation 956: if-eqz v3, :cond_44
                if (i3 == 0) { block = 959; continue dispatch; }
                block = 957; continue dispatch;
            }
            case 957: { // 
                // DEX operation 957: invoke-virtual {v0, v12, v2}, La4/e;->m(Lcom/ledger/jz/entity/DetailEntity;Ljava/lang/String;)V
                ((com.ledger.jz.setting.auto.billparser.e) o0).m(((com.ledger.jz.entity.DetailEntity) o12), ((java.lang.String) o2));
                // DEX operation 958: iput-object v15, v4, Lcom/ledger/jz/setting/auto/parser/ParserModel;->shop:Ljava/lang/String;
                ((com.ledger.jz.setting.auto.parser.ParserModel) o4).shop = ((java.lang.String) o15);
                block = 959; continue dispatch;
            }
            case 959: { // :cond_44, :goto_16
                // DEX operation 959: move-object v3, v1
                o3 = o1;
                // DEX operation 960: move-object/from16 v21, v7
                o21 = o7;
                // DEX operation 961: move-object v2, v9
                o2 = o9;
                // DEX operation 962: move-object/from16 v8, v22
                o8 = o22;
                // DEX operation 963: move-object/from16 v6, v23
                o6 = o23;
                // DEX operation 964: move-object/from16 v1, v24
                o1 = o24;
                // DEX operation 965: goto/16 :goto_21
                block = 1359; continue dispatch;
            }
            case 966: { // :cond_45
                // DEX operation 966: const-string v8, "\u6536\u6b3e\u5361\u53f7"
                o8 = "\u6536\u6b3e\u5361\u53f7";
                // DEX operation 967: invoke-virtual {v8, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z
                i8 = ((java.lang.String) o8).equals(((java.lang.Object) o3)) ? 1 : 0;
                // DEX operation 969: if-eqz v8, :cond_46
                if (i8 == 0) { block = 980; continue dispatch; }
                block = 970; continue dispatch;
            }
            case 970: { // 
                // DEX operation 970: if-eqz v21, :cond_46
                if (i21 == 0) { block = 980; continue dispatch; }
                block = 971; continue dispatch;
            }
            case 971: { // 
                // DEX operation 971: add-int/lit8 v2, v26, 0x1
                i2 = i26 + (1);
                // DEX operation 972: invoke-interface {v1, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;
                o2 = ((java.util.List) o1).get(i2);
                // DEX operation 974: check-cast v2, Ljava/lang/String;
                o2 = ((java.lang.String) o2);
                // DEX operation 975: iput-object v2, v4, Lcom/ledger/jz/setting/auto/parser/ParserModel;->account2:Ljava/lang/String;
                ((com.ledger.jz.setting.auto.parser.ParserModel) o4).account2 = ((java.lang.String) o2);
                // DEX operation 976: iget-object v2, v4, Lcom/ledger/jz/setting/auto/parser/ParserModel;->account:Ljava/lang/String;
                o2 = ((com.ledger.jz.setting.auto.parser.ParserModel) o4).account;
                // DEX operation 977: if-nez v2, :cond_44
                if (o2 != null) { block = 959; continue dispatch; }
                block = 978; continue dispatch;
            }
            case 978: { // 
                // DEX operation 978: iput-object v10, v4, Lcom/ledger/jz/setting/auto/parser/ParserModel;->account:Ljava/lang/String;
                ((com.ledger.jz.setting.auto.parser.ParserModel) o4).account = ((java.lang.String) o10);
                // DEX operation 979: goto :goto_16
                block = 959; continue dispatch;
            }
            case 980: { // :cond_46
                // DEX operation 980: if-eqz p1, :cond_47
                if (i38 == 0) { block = 998; continue dispatch; }
                block = 981; continue dispatch;
            }
            case 981: { // 
                // DEX operation 981: const-string v8, "\u4ea4\u6613\u7c7b\u522b"
                o8 = "\u4ea4\u6613\u7c7b\u522b";
                // DEX operation 982: invoke-virtual {v8, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z
                i8 = ((java.lang.String) o8).equals(((java.lang.Object) o3)) ? 1 : 0;
                // DEX operation 984: if-eqz v8, :cond_47
                if (i8 == 0) { block = 998; continue dispatch; }
                block = 985; continue dispatch;
            }
            case 985: { // 
                // DEX operation 985: if-eqz v21, :cond_47
                if (i21 == 0) { block = 998; continue dispatch; }
                block = 986; continue dispatch;
            }
            case 986: { // 
                // DEX operation 986: add-int/lit8 v2, v26, 0x1
                i2 = i26 + (1);
                // DEX operation 987: invoke-interface {v1, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;
                o2 = ((java.util.List) o1).get(i2);
                // DEX operation 989: const-string v3, "\u5165\u8d26"
                o3 = "\u5165\u8d26";
                // DEX operation 990: invoke-virtual {v3, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z
                i2 = ((java.lang.String) o3).equals(((java.lang.Object) o2)) ? 1 : 0;
                // DEX operation 992: if-eqz v2, :cond_44
                if (i2 == 0) { block = 959; continue dispatch; }
                block = 993; continue dispatch;
            }
            case 993: { // 
                // DEX operation 993: iget-object v2, v4, Lcom/ledger/jz/setting/auto/parser/ParserModel;->account:Ljava/lang/String;
                o2 = ((com.ledger.jz.setting.auto.parser.ParserModel) o4).account;
                // DEX operation 994: iget-object v3, v4, Lcom/ledger/jz/setting/auto/parser/ParserModel;->account2:Ljava/lang/String;
                o3 = ((com.ledger.jz.setting.auto.parser.ParserModel) o4).account2;
                // DEX operation 995: iput-object v3, v4, Lcom/ledger/jz/setting/auto/parser/ParserModel;->account:Ljava/lang/String;
                ((com.ledger.jz.setting.auto.parser.ParserModel) o4).account = ((java.lang.String) o3);
                // DEX operation 996: iput-object v2, v4, Lcom/ledger/jz/setting/auto/parser/ParserModel;->account2:Ljava/lang/String;
                ((com.ledger.jz.setting.auto.parser.ParserModel) o4).account2 = ((java.lang.String) o2);
                // DEX operation 997: goto :goto_16
                block = 959; continue dispatch;
            }
            case 998: { // :cond_47
                // DEX operation 998: const-string v8, "\u4ea4\u6613"
                o8 = "\u4ea4\u6613";
                // DEX operation 999: invoke-virtual {v3, v8}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z
                i8 = ((java.lang.String) o3).contains(((java.lang.CharSequence) o8)) ? 1 : 0;
                // DEX operation 1001: if-eqz v8, :cond_59
                if (i8 == 0) { block = 1299; continue dispatch; }
                block = 1002; continue dispatch;
            }
            case 1002: { // 
                // DEX operation 1002: const-string v8, "\u72b6\u6001"
                o8 = "\u72b6\u6001";
                // DEX operation 1003: invoke-virtual {v3, v8}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z
                i8 = ((java.lang.String) o3).contains(((java.lang.CharSequence) o8)) ? 1 : 0;
                // DEX operation 1005: if-eqz v8, :cond_59
                if (i8 == 0) { block = 1299; continue dispatch; }
                block = 1006; continue dispatch;
            }
            case 1006: { // 
                // DEX operation 1006: invoke-virtual {v3, v7}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z
                i8 = ((java.lang.String) o3).contains(((java.lang.CharSequence) o7)) ? 1 : 0;
                // DEX operation 1008: if-eqz v8, :cond_59
                if (i8 == 0) { block = 1299; continue dispatch; }
                block = 1009; continue dispatch;
            }
            case 1009: { // 
                // DEX operation 1009: const-string v5, " \u4ea4\u6613\u7c7b\u578b"
                o5 = " \u4ea4\u6613\u7c7b\u578b";
                // DEX operation 1010: invoke-virtual {v3, v11, v5}, Ljava/lang/String;->replace(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;
                o3 = ((java.lang.String) o3).replace(((java.lang.CharSequence) o11), ((java.lang.CharSequence) o5));
                // DEX operation 1012: const-string v8, " \u5546\u6237\u540d\u79f0"
                o8 = " \u5546\u6237\u540d\u79f0";
                // DEX operation 1013: invoke-virtual {v3, v2, v8}, Ljava/lang/String;->replace(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;
                o3 = ((java.lang.String) o3).replace(((java.lang.CharSequence) o2), ((java.lang.CharSequence) o8));
                // DEX operation 1015: const-string v8, " \u4e58\u8f66\u7ebf\u8def"
                o8 = " \u4e58\u8f66\u7ebf\u8def";
                // DEX operation 1016: invoke-virtual {v3, v13, v8}, Ljava/lang/String;->replace(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;
                o3 = ((java.lang.String) o3).replace(((java.lang.CharSequence) o13), ((java.lang.CharSequence) o8));
                // DEX operation 1018: const-string v8, "\u8ba2\u5355\u65f6\u95f4"
                o8 = "\u8ba2\u5355\u65f6\u95f4";
                // DEX operation 1019: const-string v15, " \u8ba2\u5355\u65f6\u95f4"
                o15 = " \u8ba2\u5355\u65f6\u95f4";
                // DEX operation 1020: invoke-virtual {v3, v8, v15}, Ljava/lang/String;->replace(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;
                o3 = ((java.lang.String) o3).replace(((java.lang.CharSequence) o8), ((java.lang.CharSequence) o15));
                // DEX operation 1022: const-string v15, "\u6263\u6b3e\u65f6\u95f4"
                o15 = "\u6263\u6b3e\u65f6\u95f4";
                // DEX operation 1023: move-object/from16 v21, v7
                o21 = o7;
                // DEX operation 1024: const-string v7, " \u6263\u6b3e\u65f6\u95f4"
                o7 = " \u6263\u6b3e\u65f6\u95f4";
                // DEX operation 1025: invoke-virtual {v3, v15, v7}, Ljava/lang/String;->replace(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;
                o3 = ((java.lang.String) o3).replace(((java.lang.CharSequence) o15), ((java.lang.CharSequence) o7));
                // DEX operation 1027: const-string v7, "\u4ea4\u6613\u65f6\u95f4"
                o7 = "\u4ea4\u6613\u65f6\u95f4";
                // DEX operation 1028: move-object/from16 v35, v1
                o35 = o1;
                // DEX operation 1029: const-string v1, " \u4ea4\u6613\u65f6\u95f4"
                o1 = " \u4ea4\u6613\u65f6\u95f4";
                // DEX operation 1030: invoke-virtual {v3, v7, v1}, Ljava/lang/String;->replace(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;
                o1 = ((java.lang.String) o3).replace(((java.lang.CharSequence) o7), ((java.lang.CharSequence) o1));
                // DEX operation 1032: const-string v3, "\u4ed8\u6b3e\u5361\u53f7"
                o3 = "\u4ed8\u6b3e\u5361\u53f7";
                // DEX operation 1033: move-object/from16 v36, v9
                o36 = o9;
                // DEX operation 1034: const-string v9, " \u4ed8\u6b3e\u5361\u53f7"
                o9 = " \u4ed8\u6b3e\u5361\u53f7";
                // DEX operation 1035: invoke-virtual {v1, v3, v9}, Ljava/lang/String;->replace(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;
                o1 = ((java.lang.String) o1).replace(((java.lang.CharSequence) o3), ((java.lang.CharSequence) o9));
                // DEX operation 1037: const-string v9, "\u652f\u4ed8\u65b9\u5f0f"
                o9 = "\u652f\u4ed8\u65b9\u5f0f";
                // DEX operation 1038: const-string v0, " \u652f\u4ed8\u65b9\u5f0f"
                o0 = " \u652f\u4ed8\u65b9\u5f0f";
                // DEX operation 1039: invoke-virtual {v1, v9, v0}, Ljava/lang/String;->replace(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;
                o0 = ((java.lang.String) o1).replace(((java.lang.CharSequence) o9), ((java.lang.CharSequence) o0));
                // DEX operation 1041: const-string v1, " \u4ed8\u6b3e\u5361"
                o1 = " \u4ed8\u6b3e\u5361";
                // DEX operation 1042: invoke-virtual {v0, v6, v1}, Ljava/lang/String;->replace(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;
                o0 = ((java.lang.String) o0).replace(((java.lang.CharSequence) o6), ((java.lang.CharSequence) o1));
                // DEX operation 1044: const-string v1, " \u6536\u6b3e\u5361"
                o1 = " \u6536\u6b3e\u5361";
                // DEX operation 1045: invoke-virtual {v0, v14, v1}, Ljava/lang/String;->replace(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;
                o0 = ((java.lang.String) o0).replace(((java.lang.CharSequence) o14), ((java.lang.CharSequence) o1));
                // DEX operation 1047: invoke-virtual {v0, v11, v5}, Ljava/lang/String;->replace(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;
                o0 = ((java.lang.String) o0).replace(((java.lang.CharSequence) o11), ((java.lang.CharSequence) o5));
                // DEX operation 1049: const-string v1, " \u4fe1\u7528\u5361\u5361\u53f7"
                o1 = " \u4fe1\u7528\u5361\u5361\u53f7";
                // DEX operation 1050: move-object/from16 v5, v34
                o5 = o34;
                // DEX operation 1051: invoke-virtual {v0, v5, v1}, Ljava/lang/String;->replace(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;
                o0 = ((java.lang.String) o0).replace(((java.lang.CharSequence) o5), ((java.lang.CharSequence) o1));
                // DEX operation 1053: const-string v1, " \u8ba2\u5355\u91d1\u989d"
                o1 = " \u8ba2\u5355\u91d1\u989d";
                // DEX operation 1054: move-object/from16 v5, v29
                o5 = o29;
                // DEX operation 1055: invoke-virtual {v0, v5, v1}, Ljava/lang/String;->replace(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;
                o0 = ((java.lang.String) o0).replace(((java.lang.CharSequence) o5), ((java.lang.CharSequence) o1));
                // DEX operation 1057: const-string v1, "\u8ba2\u5355\u7f16\u53f7"
                o1 = "\u8ba2\u5355\u7f16\u53f7";
                // DEX operation 1058: const-string v5, " \u8ba2\u5355\u7f16\u53f7"
                o5 = " \u8ba2\u5355\u7f16\u53f7";
                // DEX operation 1059: invoke-virtual {v0, v1, v5}, Ljava/lang/String;->replace(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;
                o0 = ((java.lang.String) o0).replace(((java.lang.CharSequence) o1), ((java.lang.CharSequence) o5));
                // DEX operation 1061: const-string v1, "\u8ba2\u5355\u72b6\u6001"
                o1 = "\u8ba2\u5355\u72b6\u6001";
                // DEX operation 1062: const-string v5, " \u8ba2\u5355\u72b6\u6001"
                o5 = " \u8ba2\u5355\u72b6\u6001";
                // DEX operation 1063: invoke-virtual {v0, v1, v5}, Ljava/lang/String;->replace(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;
                o0 = ((java.lang.String) o0).replace(((java.lang.CharSequence) o1), ((java.lang.CharSequence) o5));
                // DEX operation 1065: const-string v1, "\u5546\u6237\u8ba2\u5355\u53f7"
                o1 = "\u5546\u6237\u8ba2\u5355\u53f7";
                // DEX operation 1066: const-string v5, " \u5546\u6237\u8ba2\u5355\u53f7"
                o5 = " \u5546\u6237\u8ba2\u5355\u53f7";
                // DEX operation 1067: invoke-virtual {v0, v1, v5}, Ljava/lang/String;->replace(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;
                o0 = ((java.lang.String) o0).replace(((java.lang.CharSequence) o1), ((java.lang.CharSequence) o5));
                // DEX operation 1069: const-string v1, "\u4f18\u60e0\u62b5\u6263"
                o1 = "\u4f18\u60e0\u62b5\u6263";
                // DEX operation 1070: const-string v5, " \u4f18\u60e0\u62b5\u6263"
                o5 = " \u4f18\u60e0\u62b5\u6263";
                // DEX operation 1071: invoke-virtual {v0, v1, v5}, Ljava/lang/String;->replace(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;
                o0 = ((java.lang.String) o0).replace(((java.lang.CharSequence) o1), ((java.lang.CharSequence) o5));
                // DEX operation 1073: const-string v1, "\u94f6\u884c\u540d\u79f0"
                o1 = "\u94f6\u884c\u540d\u79f0";
                // DEX operation 1074: const-string v5, " \u94f6\u884c\u540d\u79f0"
                o5 = " \u94f6\u884c\u540d\u79f0";
                // DEX operation 1075: invoke-virtual {v0, v1, v5}, Ljava/lang/String;->replace(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;
                o0 = ((java.lang.String) o0).replace(((java.lang.CharSequence) o1), ((java.lang.CharSequence) o5));
                // DEX operation 1077: const-string v1, "\u4ea4\u6613\u6d41\u6c34\u53f7"
                o1 = "\u4ea4\u6613\u6d41\u6c34\u53f7";
                // DEX operation 1078: const-string v5, " \u4ea4\u6613\u6d41\u6c34\u53f7"
                o5 = " \u4ea4\u6613\u6d41\u6c34\u53f7";
                // DEX operation 1079: invoke-virtual {v0, v1, v5}, Ljava/lang/String;->replace(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;
                o0 = ((java.lang.String) o0).replace(((java.lang.CharSequence) o1), ((java.lang.CharSequence) o5));
                // DEX operation 1081: const-string v1, "\u4ed8\u6b3e\u51ed\u8bc1\u53f7"
                o1 = "\u4ed8\u6b3e\u51ed\u8bc1\u53f7";
                // DEX operation 1082: const-string v5, " \u4ed8\u6b3e\u51ed\u8bc1\u53f7"
                o5 = " \u4ed8\u6b3e\u51ed\u8bc1\u53f7";
                // DEX operation 1083: invoke-virtual {v0, v1, v5}, Ljava/lang/String;->replace(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;
                o0 = ((java.lang.String) o0).replace(((java.lang.CharSequence) o1), ((java.lang.CharSequence) o5));
                // DEX operation 1085: const-string v1, "\u624b\u673a\u53f7\u7801"
                o1 = "\u624b\u673a\u53f7\u7801";
                // DEX operation 1086: const-string v5, " \u624b\u673a\u53f7\u7801"
                o5 = " \u624b\u673a\u53f7\u7801";
                // DEX operation 1087: invoke-virtual {v0, v1, v5}, Ljava/lang/String;->replace(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;
                o0 = ((java.lang.String) o0).replace(((java.lang.CharSequence) o1), ((java.lang.CharSequence) o5));
                // DEX operation 1089: const-string v1, "\u9762\u503c"
                o1 = "\u9762\u503c";
                // DEX operation 1090: const-string v5, " \u9762\u503c"
                o5 = " \u9762\u503c";
                // DEX operation 1091: invoke-virtual {v0, v1, v5}, Ljava/lang/String;->replace(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;
                o0 = ((java.lang.String) o0).replace(((java.lang.CharSequence) o1), ((java.lang.CharSequence) o5));
                // DEX operation 1093: const-string v1, "\u7528\u6237\u53f7"
                o1 = "\u7528\u6237\u53f7";
                // DEX operation 1094: const-string v5, " \u7528\u6237\u53f7"
                o5 = " \u7528\u6237\u53f7";
                // DEX operation 1095: invoke-virtual {v0, v1, v5}, Ljava/lang/String;->replace(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;
                o0 = ((java.lang.String) o0).replace(((java.lang.CharSequence) o1), ((java.lang.CharSequence) o5));
                // DEX operation 1097: const-string v1, "\u8f6c\u5165\u5361\u53f7"
                o1 = "\u8f6c\u5165\u5361\u53f7";
                // DEX operation 1098: const-string v5, " \u8f6c\u5165\u5361\u53f7"
                o5 = " \u8f6c\u5165\u5361\u53f7";
                // DEX operation 1099: invoke-virtual {v0, v1, v5}, Ljava/lang/String;->replace(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;
                o0 = ((java.lang.String) o0).replace(((java.lang.CharSequence) o1), ((java.lang.CharSequence) o5));
                // DEX operation 1101: const-string v1, "\u8f6c\u51fa\u91d1\u989d"
                o1 = "\u8f6c\u51fa\u91d1\u989d";
                // DEX operation 1102: const-string v5, " \u8f6c\u51fa\u91d1\u989d"
                o5 = " \u8f6c\u51fa\u91d1\u989d";
                // DEX operation 1103: invoke-virtual {v0, v1, v5}, Ljava/lang/String;->replace(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;
                o0 = ((java.lang.String) o0).replace(((java.lang.CharSequence) o1), ((java.lang.CharSequence) o5));
                // DEX operation 1105: const-string v1, "\u6536\u6b3e\u65b9\u9644\u8a00"
                o1 = "\u6536\u6b3e\u65b9\u9644\u8a00";
                // DEX operation 1106: const-string v5, " \u6536\u6b3e\u65b9\u9644\u8a00"
                o5 = " \u6536\u6b3e\u65b9\u9644\u8a00";
                // DEX operation 1107: invoke-virtual {v0, v1, v5}, Ljava/lang/String;->replace(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;
                o0 = ((java.lang.String) o0).replace(((java.lang.CharSequence) o1), ((java.lang.CharSequence) o5));
                // DEX operation 1109: move-object/from16 v1, v24
                o1 = o24;
                // DEX operation 1110: invoke-virtual {v0, v1}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;
                o0 = ((java.lang.String) o0).split(((java.lang.String) o1));
                // DEX operation 1112: array-length v5, v0
                i5 = ((Object[]) o0).length;
                // DEX operation 1113: move-object/from16 v24, v0
                o24 = o0;
                // DEX operation 1114: const/4 v0, 0x0
                i0 = 0;
                o0 = null;
                block = 1115; continue dispatch;
            }
            case 1115: { // :goto_17
                // DEX operation 1115: if-ge v0, v5, :cond_57
                if (i0 >= i5) { block = 1293; continue dispatch; }
                block = 1116; continue dispatch;
            }
            case 1116: { // 
                // DEX operation 1116: move/from16 v27, v0
                i27 = i0;
                // DEX operation 1117: aget-object v0, v24, v27
                o0 = ((Object[]) o24)[i27];
                // DEX operation 1118: invoke-virtual {v0, v2}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z
                i28 = ((java.lang.String) o0).contains(((java.lang.CharSequence) o2)) ? 1 : 0;
                // DEX operation 1120: if-eqz v28, :cond_48
                if (i28 == 0) { block = 1131; continue dispatch; }
                block = 1121; continue dispatch;
            }
            case 1121: { // 
                // DEX operation 1121: invoke-virtual {v0, v2, v10}, Ljava/lang/String;->replace(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;
                o0 = ((java.lang.String) o0).replace(((java.lang.CharSequence) o2), ((java.lang.CharSequence) o10));
                // DEX operation 1123: iput-object v0, v12, Lcom/ledger/jz/entity/DetailEntity;->remark:Ljava/lang/String;
                ((com.ledger.jz.entity.DetailEntity) o12).remark = ((java.lang.String) o0);
                block = 1124; continue dispatch;
            }
            case 1124: { // :goto_18
                // DEX operation 1124: move-object/from16 v29, v2
                o29 = o2;
                // DEX operation 1125: move-object/from16 v28, v8
                o28 = o8;
                // DEX operation 1126: move-object/from16 v2, v32
                o2 = o32;
                // DEX operation 1127: move-object/from16 v8, v34
                o8 = o34;
                // DEX operation 1128: move/from16 v32, v5
                i32 = i5;
                // DEX operation 1129: move-object/from16 v5, v33
                o5 = o33;
                // DEX operation 1130: goto/16 :goto_1e
                block = 1283; continue dispatch;
            }
            case 1131: { // :cond_48
                // DEX operation 1131: invoke-virtual {v0, v13}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z
                i28 = ((java.lang.String) o0).contains(((java.lang.CharSequence) o13)) ? 1 : 0;
                // DEX operation 1133: if-eqz v28, :cond_49
                if (i28 == 0) { block = 1140; continue dispatch; }
                block = 1134; continue dispatch;
            }
            case 1134: { // 
                // DEX operation 1134: invoke-virtual {v0, v13, v10}, Ljava/lang/String;->replace(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;
                o0 = ((java.lang.String) o0).replace(((java.lang.CharSequence) o13), ((java.lang.CharSequence) o10));
                // DEX operation 1136: iput-object v0, v12, Lcom/ledger/jz/entity/DetailEntity;->remark:Ljava/lang/String;
                ((com.ledger.jz.entity.DetailEntity) o12).remark = ((java.lang.String) o0);
                // DEX operation 1137: move-object/from16 v0, v30
                o0 = o30;
                // DEX operation 1138: iput-object v0, v4, Lcom/ledger/jz/setting/auto/parser/ParserModel;->shop:Ljava/lang/String;
                ((com.ledger.jz.setting.auto.parser.ParserModel) o4).shop = ((java.lang.String) o0);
                // DEX operation 1139: goto :goto_18
                block = 1124; continue dispatch;
            }
            case 1140: { // :cond_49
                // DEX operation 1140: invoke-virtual {v0, v8}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z
                i28 = ((java.lang.String) o0).contains(((java.lang.CharSequence) o8)) ? 1 : 0;
                // DEX operation 1142: if-eqz v28, :cond_4b
                if (i28 == 0) { block = 1170; continue dispatch; }
                block = 1143; continue dispatch;
            }
            case 1143: { // 
                // DEX operation 1143: move-object/from16 v29, v2
                o29 = o2;
                // DEX operation 1144: add-int/lit8 v2, v27, 0x1
                i2 = i27 + (1);
                // DEX operation 1145: if-ge v2, v5, :cond_4a
                if (i2 >= i5) { block = 1168; continue dispatch; }
                block = 1146; continue dispatch;
            }
            case 1146: { // 
                // DEX operation 1146: move/from16 v28, v2
                i28 = i2;
                // DEX operation 1147: new-instance v2, Ljava/lang/StringBuilder;
                o2 = new java.lang.StringBuilder();
                // DEX operation 1149: invoke-virtual {v0, v8, v10}, Ljava/lang/String;->replace(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;
                o0 = ((java.lang.String) o0).replace(((java.lang.CharSequence) o8), ((java.lang.CharSequence) o10));
                // DEX operation 1151: invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;
                ((java.lang.StringBuilder) o2).append(((java.lang.String) o0));
                // DEX operation 1152: invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;
                ((java.lang.StringBuilder) o2).append(((java.lang.String) o1));
                // DEX operation 1153: aget-object v0, v24, v28
                o0 = ((Object[]) o24)[i28];
                // DEX operation 1154: invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;
                ((java.lang.StringBuilder) o2).append(((java.lang.String) o0));
                // DEX operation 1155: invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;
                o0 = ((java.lang.StringBuilder) o2).toString();
                // DEX operation 1157: move-object/from16 v2, v32
                o2 = o32;
                // DEX operation 1158: invoke-static {v0, v2}, La4/e;->f(Ljava/lang/String;Ljava/lang/String;)Ljava/util/Date;
                o0 = com.ledger.jz.setting.auto.billparser.e.f(((java.lang.String) o0), ((java.lang.String) o2));
                // DEX operation 1160: iput-object v0, v12, Lcom/ledger/jz/entity/DetailEntity;->time:Ljava/util/Date;
                ((com.ledger.jz.entity.DetailEntity) o12).time = ((java.util.Date) o0);
                // DEX operation 1161: move/from16 v32, v5
                i32 = i5;
                // DEX operation 1162: move/from16 v0, v28
                i0 = i28;
                // DEX operation 1163: move-object/from16 v5, v33
                o5 = o33;
                // DEX operation 1164: const/16 v19, 0x1
                i19 = 1;
                // DEX operation 1165: move-object/from16 v28, v8
                o28 = o8;
                // DEX operation 1166: move-object/from16 v8, v34
                o8 = o34;
                // DEX operation 1167: goto/16 :goto_1f
                block = 1285; continue dispatch;
            }
            case 1168: { // :cond_4a, :goto_19
                // DEX operation 1168: move-object/from16 v2, v32
                o2 = o32;
                // DEX operation 1169: goto :goto_1a
                block = 1172; continue dispatch;
            }
            case 1170: { // :cond_4b
                // DEX operation 1170: move-object/from16 v29, v2
                o29 = o2;
                // DEX operation 1171: goto :goto_19
                block = 1168; continue dispatch;
            }
            case 1172: { // :goto_1a
                // DEX operation 1172: invoke-virtual {v0, v15}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z
                i28 = ((java.lang.String) o0).contains(((java.lang.CharSequence) o15)) ? 1 : 0;
                // DEX operation 1174: if-eqz v28, :cond_4c
                if (i28 == 0) { block = 1198; continue dispatch; }
                block = 1175; continue dispatch;
            }
            case 1175: { // 
                // DEX operation 1175: move-object/from16 v28, v8
                o28 = o8;
                // DEX operation 1176: add-int/lit8 v8, v27, 0x1
                i8 = i27 + (1);
                // DEX operation 1177: if-ge v8, v5, :cond_4d
                if (i8 >= i5) { block = 1199; continue dispatch; }
                block = 1178; continue dispatch;
            }
            case 1178: { // 
                // DEX operation 1178: move/from16 v32, v8
                i32 = i8;
                // DEX operation 1179: new-instance v8, Ljava/lang/StringBuilder;
                o8 = new java.lang.StringBuilder();
                // DEX operation 1181: invoke-virtual {v0, v15, v10}, Ljava/lang/String;->replace(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;
                o0 = ((java.lang.String) o0).replace(((java.lang.CharSequence) o15), ((java.lang.CharSequence) o10));
                // DEX operation 1183: invoke-virtual {v8, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;
                ((java.lang.StringBuilder) o8).append(((java.lang.String) o0));
                // DEX operation 1184: invoke-virtual {v8, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;
                ((java.lang.StringBuilder) o8).append(((java.lang.String) o1));
                // DEX operation 1185: aget-object v0, v24, v32
                o0 = ((Object[]) o24)[i32];
                // DEX operation 1186: invoke-virtual {v8, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;
                ((java.lang.StringBuilder) o8).append(((java.lang.String) o0));
                // DEX operation 1187: invoke-virtual {v8}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;
                o0 = ((java.lang.StringBuilder) o8).toString();
                // DEX operation 1189: invoke-static {v0, v2}, La4/e;->f(Ljava/lang/String;Ljava/lang/String;)Ljava/util/Date;
                o0 = com.ledger.jz.setting.auto.billparser.e.f(((java.lang.String) o0), ((java.lang.String) o2));
                // DEX operation 1191: iput-object v0, v12, Lcom/ledger/jz/entity/DetailEntity;->time:Ljava/util/Date;
                ((com.ledger.jz.entity.DetailEntity) o12).time = ((java.util.Date) o0);
                // DEX operation 1192: move/from16 v0, v32
                i0 = i32;
                // DEX operation 1193: move-object/from16 v8, v34
                o8 = o34;
                // DEX operation 1194: const/16 v19, 0x1
                i19 = 1;
                // DEX operation 1195: move/from16 v32, v5
                i32 = i5;
                // DEX operation 1196: move-object/from16 v5, v33
                o5 = o33;
                // DEX operation 1197: goto/16 :goto_1f
                block = 1285; continue dispatch;
            }
            case 1198: { // :cond_4c
                // DEX operation 1198: move-object/from16 v28, v8
                o28 = o8;
                block = 1199; continue dispatch;
            }
            case 1199: { // :cond_4d
                // DEX operation 1199: invoke-virtual {v0, v7}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z
                i8 = ((java.lang.String) o0).contains(((java.lang.CharSequence) o7)) ? 1 : 0;
                // DEX operation 1201: if-eqz v8, :cond_4e
                if (i8 == 0) { block = 1223; continue dispatch; }
                block = 1202; continue dispatch;
            }
            case 1202: { // 
                // DEX operation 1202: add-int/lit8 v8, v27, 0x1
                i8 = i27 + (1);
                // DEX operation 1203: if-ge v8, v5, :cond_4e
                if (i8 >= i5) { block = 1223; continue dispatch; }
                block = 1204; continue dispatch;
            }
            case 1204: { // 
                // DEX operation 1204: move/from16 v32, v5
                i32 = i5;
                // DEX operation 1205: new-instance v5, Ljava/lang/StringBuilder;
                o5 = new java.lang.StringBuilder();
                // DEX operation 1207: invoke-virtual {v0, v7, v10}, Ljava/lang/String;->replace(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;
                o0 = ((java.lang.String) o0).replace(((java.lang.CharSequence) o7), ((java.lang.CharSequence) o10));
                // DEX operation 1209: invoke-virtual {v5, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;
                ((java.lang.StringBuilder) o5).append(((java.lang.String) o0));
                // DEX operation 1210: invoke-virtual {v5, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;
                ((java.lang.StringBuilder) o5).append(((java.lang.String) o1));
                // DEX operation 1211: aget-object v0, v24, v8
                o0 = ((Object[]) o24)[i8];
                // DEX operation 1212: invoke-virtual {v5, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;
                ((java.lang.StringBuilder) o5).append(((java.lang.String) o0));
                // DEX operation 1213: invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;
                o0 = ((java.lang.StringBuilder) o5).toString();
                // DEX operation 1215: invoke-static {v0, v2}, La4/e;->f(Ljava/lang/String;Ljava/lang/String;)Ljava/util/Date;
                o0 = com.ledger.jz.setting.auto.billparser.e.f(((java.lang.String) o0), ((java.lang.String) o2));
                // DEX operation 1217: iput-object v0, v12, Lcom/ledger/jz/entity/DetailEntity;->time:Ljava/util/Date;
                ((com.ledger.jz.entity.DetailEntity) o12).time = ((java.util.Date) o0);
                // DEX operation 1218: move v0, v8
                i0 = i8;
                // DEX operation 1219: move-object/from16 v5, v33
                o5 = o33;
                // DEX operation 1220: move-object/from16 v8, v34
                o8 = o34;
                block = 1221; continue dispatch;
            }
            case 1221: { // :goto_1b
                // DEX operation 1221: const/16 v19, 0x1
                i19 = 1;
                // DEX operation 1222: goto/16 :goto_1f
                block = 1285; continue dispatch;
            }
            case 1223: { // :cond_4e
                // DEX operation 1223: move/from16 v32, v5
                i32 = i5;
                // DEX operation 1224: invoke-virtual {v0, v3}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z
                i5 = ((java.lang.String) o0).contains(((java.lang.CharSequence) o3)) ? 1 : 0;
                // DEX operation 1226: if-eqz v5, :cond_50
                if (i5 == 0) { block = 1233; continue dispatch; }
                block = 1227; continue dispatch;
            }
            case 1227: { // 
                // DEX operation 1227: invoke-virtual {v0, v3, v10}, Ljava/lang/String;->replace(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;
                o0 = ((java.lang.String) o0).replace(((java.lang.CharSequence) o3), ((java.lang.CharSequence) o10));
                // DEX operation 1229: iput-object v0, v4, Lcom/ledger/jz/setting/auto/parser/ParserModel;->account:Ljava/lang/String;
                ((com.ledger.jz.setting.auto.parser.ParserModel) o4).account = ((java.lang.String) o0);
                block = 1230; continue dispatch;
            }
            case 1230: { // :goto_1c
                // DEX operation 1230: move-object/from16 v5, v33
                o5 = o33;
                block = 1231; continue dispatch;
            }
            case 1231: { // :cond_4f, :goto_1d
                // DEX operation 1231: move-object/from16 v8, v34
                o8 = o34;
                // DEX operation 1232: goto :goto_1e
                block = 1283; continue dispatch;
            }
            case 1233: { // :cond_50
                // DEX operation 1233: invoke-virtual {v0, v9}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z
                i5 = ((java.lang.String) o0).contains(((java.lang.CharSequence) o9)) ? 1 : 0;
                // DEX operation 1235: if-eqz v5, :cond_51
                if (i5 == 0) { block = 1240; continue dispatch; }
                block = 1236; continue dispatch;
            }
            case 1236: { // 
                // DEX operation 1236: invoke-virtual {v0, v9, v10}, Ljava/lang/String;->replace(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;
                o0 = ((java.lang.String) o0).replace(((java.lang.CharSequence) o9), ((java.lang.CharSequence) o10));
                // DEX operation 1238: iput-object v0, v4, Lcom/ledger/jz/setting/auto/parser/ParserModel;->account:Ljava/lang/String;
                ((com.ledger.jz.setting.auto.parser.ParserModel) o4).account = ((java.lang.String) o0);
                // DEX operation 1239: goto :goto_1c
                block = 1230; continue dispatch;
            }
            case 1240: { // :cond_51
                // DEX operation 1240: invoke-virtual {v0, v6}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z
                i5 = ((java.lang.String) o0).contains(((java.lang.CharSequence) o6)) ? 1 : 0;
                // DEX operation 1242: if-eqz v5, :cond_52
                if (i5 == 0) { block = 1247; continue dispatch; }
                block = 1243; continue dispatch;
            }
            case 1243: { // 
                // DEX operation 1243: invoke-virtual {v0, v6, v10}, Ljava/lang/String;->replace(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;
                o0 = ((java.lang.String) o0).replace(((java.lang.CharSequence) o6), ((java.lang.CharSequence) o10));
                // DEX operation 1245: iput-object v0, v4, Lcom/ledger/jz/setting/auto/parser/ParserModel;->account:Ljava/lang/String;
                ((com.ledger.jz.setting.auto.parser.ParserModel) o4).account = ((java.lang.String) o0);
                // DEX operation 1246: goto :goto_1c
                block = 1230; continue dispatch;
            }
            case 1247: { // :cond_52
                // DEX operation 1247: invoke-virtual {v0, v14}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z
                i5 = ((java.lang.String) o0).contains(((java.lang.CharSequence) o14)) ? 1 : 0;
                // DEX operation 1249: if-eqz v5, :cond_53
                if (i5 == 0) { block = 1257; continue dispatch; }
                block = 1250; continue dispatch;
            }
            case 1250: { // 
                // DEX operation 1250: iget v5, v12, Lcom/ledger/jz/entity/DetailEntity;->detailType:I
                i5 = ((com.ledger.jz.entity.DetailEntity) o12).detailType;
                // DEX operation 1251: const/4 v8, 0x1
                i8 = 1;
                // DEX operation 1252: if-ne v5, v8, :cond_53
                if (i5 != i8) { block = 1257; continue dispatch; }
                block = 1253; continue dispatch;
            }
            case 1253: { // 
                // DEX operation 1253: invoke-virtual {v0, v14, v10}, Ljava/lang/String;->replace(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;
                o0 = ((java.lang.String) o0).replace(((java.lang.CharSequence) o14), ((java.lang.CharSequence) o10));
                // DEX operation 1255: iput-object v0, v4, Lcom/ledger/jz/setting/auto/parser/ParserModel;->account:Ljava/lang/String;
                ((com.ledger.jz.setting.auto.parser.ParserModel) o4).account = ((java.lang.String) o0);
                // DEX operation 1256: goto :goto_1c
                block = 1230; continue dispatch;
            }
            case 1257: { // :cond_53
                // DEX operation 1257: invoke-virtual {v0, v11}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z
                i5 = ((java.lang.String) o0).contains(((java.lang.CharSequence) o11)) ? 1 : 0;
                // DEX operation 1259: if-eqz v5, :cond_55
                if (i5 == 0) { block = 1272; continue dispatch; }
                block = 1260; continue dispatch;
            }
            case 1260: { // 
                // DEX operation 1260: invoke-virtual {v0, v11, v10}, Ljava/lang/String;->replace(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;
                o0 = ((java.lang.String) o0).replace(((java.lang.CharSequence) o11), ((java.lang.CharSequence) o10));
                // DEX operation 1262: iget-object v5, v12, Lcom/ledger/jz/entity/DetailEntity;->remark:Ljava/lang/String;
                o5 = ((com.ledger.jz.entity.DetailEntity) o12).remark;
                // DEX operation 1263: if-nez v5, :cond_54
                if (o5 != null) { block = 1265; continue dispatch; }
                block = 1264; continue dispatch;
            }
            case 1264: { // 
                // DEX operation 1264: iput-object v0, v12, Lcom/ledger/jz/entity/DetailEntity;->remark:Ljava/lang/String;
                ((com.ledger.jz.entity.DetailEntity) o12).remark = ((java.lang.String) o0);
                block = 1265; continue dispatch;
            }
            case 1265: { // :cond_54
                // DEX operation 1265: move-object/from16 v5, v33
                o5 = o33;
                // DEX operation 1266: invoke-virtual {v5, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z
                i0 = ((java.lang.String) o5).equals(((java.lang.Object) o0)) ? 1 : 0;
                // DEX operation 1268: if-eqz v0, :cond_4f
                if (i0 == 0) { block = 1231; continue dispatch; }
                block = 1269; continue dispatch;
            }
            case 1269: { // 
                // DEX operation 1269: const/4 v0, 0x2
                i0 = 2;
                // DEX operation 1270: iput v0, v12, Lcom/ledger/jz/entity/DetailEntity;->detailType:I
                ((com.ledger.jz.entity.DetailEntity) o12).detailType = i0;
                // DEX operation 1271: goto :goto_1d
                block = 1231; continue dispatch;
            }
            case 1272: { // :cond_55
                // DEX operation 1272: move-object/from16 v5, v33
                o5 = o33;
                // DEX operation 1273: move-object/from16 v8, v34
                o8 = o34;
                // DEX operation 1274: invoke-virtual {v0, v8}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z
                i33 = ((java.lang.String) o0).contains(((java.lang.CharSequence) o8)) ? 1 : 0;
                // DEX operation 1276: if-eqz v33, :cond_56
                if (i33 == 0) { block = 1283; continue dispatch; }
                block = 1277; continue dispatch;
            }
            case 1277: { // 
                // DEX operation 1277: invoke-virtual {v0, v8, v10}, Ljava/lang/String;->replace(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;
                o0 = ((java.lang.String) o0).replace(((java.lang.CharSequence) o8), ((java.lang.CharSequence) o10));
                // DEX operation 1279: iput-object v0, v4, Lcom/ledger/jz/setting/auto/parser/ParserModel;->account2:Ljava/lang/String;
                ((com.ledger.jz.setting.auto.parser.ParserModel) o4).account2 = ((java.lang.String) o0);
                // DEX operation 1280: iget-object v0, v4, Lcom/ledger/jz/setting/auto/parser/ParserModel;->account:Ljava/lang/String;
                o0 = ((com.ledger.jz.setting.auto.parser.ParserModel) o4).account;
                // DEX operation 1281: if-nez v0, :cond_56
                if (o0 != null) { block = 1283; continue dispatch; }
                block = 1282; continue dispatch;
            }
            case 1282: { // 
                // DEX operation 1282: iput-object v10, v4, Lcom/ledger/jz/setting/auto/parser/ParserModel;->account:Ljava/lang/String;
                ((com.ledger.jz.setting.auto.parser.ParserModel) o4).account = ((java.lang.String) o10);
                block = 1283; continue dispatch;
            }
            case 1283: { // :cond_56, :goto_1e
                // DEX operation 1283: move/from16 v0, v27
                i0 = i27;
                // DEX operation 1284: goto :goto_1b
                block = 1221; continue dispatch;
            }
            case 1285: { // :goto_1f
                // DEX operation 1285: add-int/lit8 v0, v0, 0x1
                i0 = i0 + (1);
                // DEX operation 1286: move-object/from16 v33, v5
                o33 = o5;
                // DEX operation 1287: move-object/from16 v34, v8
                o34 = o8;
                // DEX operation 1288: move-object/from16 v8, v28
                o8 = o28;
                // DEX operation 1289: move/from16 v5, v32
                i5 = i32;
                // DEX operation 1290: move-object/from16 v32, v2
                o32 = o2;
                // DEX operation 1291: move-object/from16 v2, v29
                o2 = o29;
                // DEX operation 1292: goto/16 :goto_17
                block = 1115; continue dispatch;
            }
            case 1293: { // :cond_57
                // DEX operation 1293: move-object/from16 v0, p0
                o0 = o37;
                block = 1294; continue dispatch;
            }
            case 1294: { // :cond_58
                // DEX operation 1294: move-object/from16 v8, v22
                o8 = o22;
                // DEX operation 1295: move-object/from16 v6, v23
                o6 = o23;
                // DEX operation 1296: move-object/from16 v3, v35
                o3 = o35;
                // DEX operation 1297: move-object/from16 v2, v36
                o2 = o36;
                // DEX operation 1298: goto/16 :goto_21
                block = 1359; continue dispatch;
            }
            case 1299: { // :cond_59
                // DEX operation 1299: move-object/from16 v35, v1
                o35 = o1;
                // DEX operation 1300: move-object/from16 v21, v7
                o21 = o7;
                // DEX operation 1301: move-object/from16 v36, v9
                o36 = o9;
                // DEX operation 1302: move-object/from16 v1, v24
                o1 = o24;
                // DEX operation 1303: move-object/from16 v0, p0
                o0 = o37;
                // DEX operation 1304: iget-boolean v2, v0, La4/e;->a:Z
                i2 = ((com.ledger.jz.setting.auto.billparser.e) o0).f38a ? 1 : 0;
                // DEX operation 1305: if-nez v2, :cond_58
                if (i2 != 0) { block = 1294; continue dispatch; }
                block = 1306; continue dispatch;
            }
            case 1306: { // 
                // DEX operation 1306: move-object/from16 v2, v36
                o2 = o36;
                // DEX operation 1307: invoke-virtual {v3, v2}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z
                i6 = ((java.lang.String) o3).contains(((java.lang.CharSequence) o2)) ? 1 : 0;
                // DEX operation 1309: if-eqz v6, :cond_5b
                if (i6 == 0) { block = 1336; continue dispatch; }
                block = 1310; continue dispatch;
            }
            case 1310: { // 
                // DEX operation 1310: invoke-virtual {v3, v2, v10}, Ljava/lang/String;->replace(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;
                o6 = ((java.lang.String) o3).replace(((java.lang.CharSequence) o2), ((java.lang.CharSequence) o10));
                // DEX operation 1312: invoke-virtual {v6, v5, v10}, Ljava/lang/String;->replace(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;
                o6 = ((java.lang.String) o6).replace(((java.lang.CharSequence) o5), ((java.lang.CharSequence) o10));
                // DEX operation 1314: move-object/from16 v7, v27
                o7 = o27;
                // DEX operation 1315: invoke-virtual {v6, v7, v10}, Ljava/lang/String;->replace(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;
                o6 = ((java.lang.String) o6).replace(((java.lang.CharSequence) o7), ((java.lang.CharSequence) o10));
                // DEX operation 1317: move-object/from16 v8, v28
                o8 = o28;
                // DEX operation 1318: invoke-virtual {v6, v8, v10}, Ljava/lang/String;->replace(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;
                o6 = ((java.lang.String) o6).replace(((java.lang.CharSequence) o8), ((java.lang.CharSequence) o10));
                // DEX operation 1320: invoke-static {v6}, La4/e;->t(Ljava/lang/String;)Z
                i8 = com.ledger.jz.setting.auto.billparser.e.t(((java.lang.String) o6)) ? 1 : 0;
                // DEX operation 1322: if-eqz v8, :cond_5b
                if (i8 == 0) { block = 1336; continue dispatch; }
                block = 1323; continue dispatch;
            }
            case 1323: { // 
                // DEX operation 1323: invoke-virtual {v0, v12, v6}, La4/e;->m(Lcom/ledger/jz/entity/DetailEntity;Ljava/lang/String;)V
                ((com.ledger.jz.setting.auto.billparser.e) o0).m(((com.ledger.jz.entity.DetailEntity) o12), ((java.lang.String) o6));
                // DEX operation 1324: invoke-virtual {v3, v7}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z
                i6 = ((java.lang.String) o3).startsWith(((java.lang.String) o7)) ? 1 : 0;
                // DEX operation 1326: if-eqz v6, :cond_5a
                if (i6 == 0) { block = 1329; continue dispatch; }
                block = 1327; continue dispatch;
            }
            case 1327: { // 
                // DEX operation 1327: const/4 v8, 0x1
                i8 = 1;
                // DEX operation 1328: iput v8, v12, Lcom/ledger/jz/entity/DetailEntity;->detailType:I
                ((com.ledger.jz.entity.DetailEntity) o12).detailType = i8;
                block = 1329; continue dispatch;
            }
            case 1329: { // :cond_5a
                // DEX operation 1329: invoke-virtual {v3, v7}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z
                i6 = ((java.lang.String) o3).startsWith(((java.lang.String) o7)) ? 1 : 0;
                // DEX operation 1331: if-nez v6, :cond_5c
                if (i6 != 0) { block = 1340; continue dispatch; }
                block = 1332; continue dispatch;
            }
            case 1332: { // 
                // DEX operation 1332: invoke-virtual {v3, v5}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z
                i3 = ((java.lang.String) o3).startsWith(((java.lang.String) o5)) ? 1 : 0;
                // DEX operation 1334: if-eqz v3, :cond_5b
                if (i3 == 0) { block = 1336; continue dispatch; }
                block = 1335; continue dispatch;
            }
            case 1335: { // 
                // DEX operation 1335: goto :goto_20
                block = 1340; continue dispatch;
            }
            case 1336: { // :cond_5b
                // DEX operation 1336: move-object/from16 v8, v22
                o8 = o22;
                // DEX operation 1337: move-object/from16 v6, v23
                o6 = o23;
                // DEX operation 1338: move-object/from16 v3, v35
                o3 = o35;
                // DEX operation 1339: goto :goto_21
                block = 1359; continue dispatch;
            }
            case 1340: { // :cond_5c, :goto_20
                // DEX operation 1340: add-int/lit8 v7, v26, -0x1
                i7 = i26 + (-1);
                // DEX operation 1341: if-ltz v7, :cond_5b
                if (i7 < 0) { block = 1336; continue dispatch; }
                block = 1342; continue dispatch;
            }
            case 1342: { // 
                // DEX operation 1342: move-object/from16 v3, v35
                o3 = o35;
                // DEX operation 1343: invoke-interface {v3, v7}, Ljava/util/List;->get(I)Ljava/lang/Object;
                o5 = ((java.util.List) o3).get(i7);
                // DEX operation 1345: move-object/from16 v6, v23
                o6 = o23;
                // DEX operation 1346: invoke-virtual {v6, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z
                i5 = ((java.lang.String) o6).equals(((java.lang.Object) o5)) ? 1 : 0;
                // DEX operation 1348: if-nez v5, :cond_1d
                if (i5 != 0) { block = 450; continue dispatch; }
                block = 1349; continue dispatch;
            }
            case 1349: { // 
                // DEX operation 1349: invoke-interface {v3, v7}, Ljava/util/List;->get(I)Ljava/lang/Object;
                o5 = ((java.util.List) o3).get(i7);
                // DEX operation 1351: move-object/from16 v8, v22
                o8 = o22;
                // DEX operation 1352: invoke-virtual {v8, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z
                i5 = ((java.lang.String) o8).equals(((java.lang.Object) o5)) ? 1 : 0;
                // DEX operation 1354: if-nez v5, :cond_5d
                if (i5 != 0) { block = 1359; continue dispatch; }
                block = 1355; continue dispatch;
            }
            case 1355: { // 
                // DEX operation 1355: invoke-interface {v3, v7}, Ljava/util/List;->get(I)Ljava/lang/Object;
                o5 = ((java.util.List) o3).get(i7);
                // DEX operation 1357: check-cast v5, Ljava/lang/String;
                o5 = ((java.lang.String) o5);
                // DEX operation 1358: iput-object v5, v12, Lcom/ledger/jz/entity/DetailEntity;->remark:Ljava/lang/String;
                ((com.ledger.jz.entity.DetailEntity) o12).remark = ((java.lang.String) o5);
                block = 1359; continue dispatch;
            }
            case 1359: { // :cond_5d, :goto_21
                // DEX operation 1359: move/from16 v14, p1
                i14 = i38;
                // DEX operation 1360: move/from16 v7, v26
                i7 = i26;
                // DEX operation 1361: move-object/from16 v11, v31
                o11 = o31;
                // DEX operation 1362: const/16 v19, 0x1
                i19 = 1;
                block = 1363; continue dispatch;
            }
            case 1363: { // :goto_22
                // DEX operation 1363: add-int/lit8 v7, v7, 0x1
                i7 = i7 + (1);
                // DEX operation 1364: move-object v5, v1
                o5 = o1;
                // DEX operation 1365: move-object v9, v2
                o9 = o2;
                // DEX operation 1366: move-object v1, v3
                o1 = o3;
                // DEX operation 1367: move-object v15, v8
                o15 = o8;
                // DEX operation 1368: move-object/from16 v8, v20
                o8 = o20;
                // DEX operation 1369: move-object/from16 v2, v21
                o2 = o21;
                // DEX operation 1370: move-object/from16 v13, v25
                o13 = o25;
                // DEX operation 1371: goto/16 :goto_6
                block = 263; continue dispatch;
            }
            case 1372: { // :cond_5e
                // DEX operation 1372: iget-boolean v1, v0, La4/e;->a:Z
                i1 = ((com.ledger.jz.setting.auto.billparser.e) o0).f38a ? 1 : 0;
                // DEX operation 1373: if-eqz v1, :cond_b
                if (i1 == 0) { block = 207; continue dispatch; }
                block = 1374; continue dispatch;
            }
            case 1374: { // 
                // DEX operation 1374: iget-object v1, v4, Lcom/ledger/jz/setting/auto/parser/ParserModel;->shop:Ljava/lang/String;
                o1 = ((com.ledger.jz.setting.auto.parser.ParserModel) o4).shop;
                // DEX operation 1375: if-nez v1, :cond_5f
                if (o1 != null) { block = 1378; continue dispatch; }
                block = 1376; continue dispatch;
            }
            case 1376: { // 
                // DEX operation 1376: iget-object v1, v12, Lcom/ledger/jz/entity/DetailEntity;->remark:Ljava/lang/String;
                o1 = ((com.ledger.jz.entity.DetailEntity) o12).remark;
                // DEX operation 1377: iput-object v1, v4, Lcom/ledger/jz/setting/auto/parser/ParserModel;->shop:Ljava/lang/String;
                ((com.ledger.jz.setting.auto.parser.ParserModel) o4).shop = ((java.lang.String) o1);
                block = 1378; continue dispatch;
            }
            case 1378: { // :cond_5f
                // DEX operation 1378: iget-wide v1, v12, Lcom/ledger/jz/entity/DetailEntity;->preferentialAmount:D
                d1 = ((com.ledger.jz.entity.DetailEntity) o12).preferentialAmount;
                // DEX operation 1379: cmpl-double v3, v1, v16
                i3 = (Double.isNaN(d1) || Double.isNaN(d16)) ? -1 : (d1 > d16 ? 1 : (d1 == d16 ? 0 : -1));
                // DEX operation 1380: if-lez v3, :cond_60
                if (i3 <= 0) { block = 1386; continue dispatch; }
                block = 1381; continue dispatch;
            }
            case 1381: { // 
                // DEX operation 1381: iget v3, v12, Lcom/ledger/jz/entity/DetailEntity;->detailType:I
                i3 = ((com.ledger.jz.entity.DetailEntity) o12).detailType;
                // DEX operation 1382: const/4 v7, 0x2
                i7 = 2;
                // DEX operation 1383: if-ne v3, v7, :cond_60
                if (i3 != i7) { block = 1386; continue dispatch; }
                block = 1384; continue dispatch;
            }
            case 1384: { // 
                // DEX operation 1384: neg-double v1, v1
                d1 = -d1;
                // DEX operation 1385: iput-wide v1, v4, Lcom/ledger/jz/setting/auto/parser/ParserModel;->handlingFee:D
                ((com.ledger.jz.setting.auto.parser.ParserModel) o4).handlingFee = d1;
                block = 1386; continue dispatch;
            }
            case 1386: { // :cond_60
                // DEX operation 1386: iput-object v12, v4, Lcom/ledger/jz/setting/auto/parser/ParserModel;->entity:Lcom/ledger/jz/entity/DetailEntity;
                ((com.ledger.jz.setting.auto.parser.ParserModel) o4).entity = ((com.ledger.jz.entity.DetailEntity) o12);
                block = 1387; continue dispatch;
            }
            case 1387: { // :goto_23
                // DEX operation 1387: return-object v4
                return ((com.ledger.jz.setting.auto.parser.ParserModel) o4);
            }
            case 1388: { // :pswitch_0
                // DEX operation 1388: invoke-direct/range {p0 .. p2}, La4/f;->Q(Ljava/util/ArrayList;I)Lcom/ledger/jz/setting/auto/parser/ParserModel;
                o1 = ((com.ledger.jz.setting.auto.billparser.f) o37).Q(((java.util.ArrayList) o38), i39);
                // DEX operation 1390: return-object v1
                return ((com.ledger.jz.setting.auto.parser.ParserModel) o1);
            }
            case 1391: { // :pswitch_1
                // DEX operation 1391: invoke-interface {v1}, Ljava/util/List;->isEmpty()Z
                i2 = ((java.util.List) o1).isEmpty() ? 1 : 0;
                // DEX operation 1393: if-eqz v2, :cond_61
                if (i2 == 0) { block = 1395; continue dispatch; }
                block = 1394; continue dispatch;
            }
            case 1394: { // 
                // DEX operation 1394: goto :goto_24
                block = 1414; continue dispatch;
            }
            case 1395: { // :cond_61
                // DEX operation 1395: const-string v2, "\u65f6\u95f4"
                o2 = "\u65f6\u95f4";
                // DEX operation 1396: invoke-static {v2, v1}, Lk0/a;->q(Ljava/lang/String;Ljava/util/List;)Z
                i4 = k0.a.q(((java.lang.String) o2), ((java.util.List) o1)) ? 1 : 0;
                // DEX operation 1398: const-string v5, "\u5145\u503c\u91d1\u989d"
                o5 = "\u5145\u503c\u91d1\u989d";
                // DEX operation 1399: const-string v6, "\u63d0\u73b0\u91d1\u989d"
                o6 = "\u63d0\u73b0\u91d1\u989d";
                // DEX operation 1400: if-eqz v4, :cond_62
                if (i4 == 0) { block = 1405; continue dispatch; }
                block = 1401; continue dispatch;
            }
            case 1401: { // 
                // DEX operation 1401: const-string v4, "\u5355\u53f7"
                o4 = "\u5355\u53f7";
                // DEX operation 1402: invoke-static {v4, v1}, Lk0/a;->q(Ljava/lang/String;Ljava/util/List;)Z
                i4 = k0.a.q(((java.lang.String) o4), ((java.util.List) o1)) ? 1 : 0;
                // DEX operation 1404: if-nez v4, :cond_65
                if (i4 != 0) { block = 1416; continue dispatch; }
                block = 1405; continue dispatch;
            }
            case 1405: { // :cond_62
                // DEX operation 1405: invoke-static {v6, v1}, Lk0/a;->w(Ljava/lang/String;Ljava/util/List;)Z
                i4 = k0.a.w(((java.lang.String) o6), ((java.util.List) o1)) ? 1 : 0;
                // DEX operation 1407: if-nez v4, :cond_65
                if (i4 != 0) { block = 1416; continue dispatch; }
                block = 1408; continue dispatch;
            }
            case 1408: { // 
                // DEX operation 1408: invoke-static {v5, v1}, Lk0/a;->w(Ljava/lang/String;Ljava/util/List;)Z
                i4 = k0.a.w(((java.lang.String) o5), ((java.util.List) o1)) ? 1 : 0;
                // DEX operation 1410: if-eqz v4, :cond_63
                if (i4 == 0) { block = 1412; continue dispatch; }
                block = 1411; continue dispatch;
            }
            case 1411: { // 
                // DEX operation 1411: goto :goto_25
                block = 1416; continue dispatch;
            }
            case 1412: { // :cond_63
                // DEX operation 1412: const-string v1, "[auto]\u6570\u636e\u4e0d\u5b8c\u6574"
                o1 = "[auto]\u6570\u636e\u4e0d\u5b8c\u6574";
                // DEX operation 1413: invoke-static {v1}, Lkotlin/reflect/w;->K(Ljava/lang/String;)V
                kotlin.reflect.w.K(((java.lang.String) o1));
                block = 1414; continue dispatch;
            }
            case 1414: { // :cond_64, :goto_24
                // DEX operation 1414: const/4 v3, 0x0
                i3 = 0;
                o3 = null;
                // DEX operation 1415: goto/16 :goto_29
                block = 1697; continue dispatch;
            }
            case 1416: { // :cond_65, :goto_25
                // DEX operation 1416: new-instance v4, Ljava/lang/StringBuilder;
                o4 = new java.lang.StringBuilder((java.lang.String) (o7 = "[auto] PddDetailParser parse type 0 "));
                // DEX operation 1419: invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;
                o7 = ((java.lang.Object) o1).toString();
                // DEX operation 1421: invoke-virtual {v4, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;
                ((java.lang.StringBuilder) o4).append(((java.lang.String) o7));
                // DEX operation 1422: invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;
                o4 = ((java.lang.StringBuilder) o4).toString();
                // DEX operation 1424: invoke-static {v4}, Lkotlin/reflect/w;->E(Ljava/lang/String;)V
                kotlin.reflect.w.E(((java.lang.String) o4));
                // DEX operation 1425: new-instance v4, Lcom/ledger/jz/setting/auto/parser/ParserModel;
                o4 = new com.ledger.jz.setting.auto.parser.ParserModel((java.lang.String) (o7 = "com.xunmeng.pinduoduo"));
                // DEX operation 1428: invoke-virtual {v0}, La4/e;->b()Lcom/ledger/jz/entity/DetailEntity;
                o7 = ((com.ledger.jz.setting.auto.billparser.e) o0).b();
                // DEX operation 1430: const/4 v9, 0x0
                i9 = 0;
                o9 = null;
                block = 1431; continue dispatch;
            }
            case 1431: { // :goto_26
                // DEX operation 1431: invoke-interface {v1}, Ljava/util/List;->size()I
                i10 = ((java.util.List) o1).size();
                // DEX operation 1433: const-string v11, "\u591a\u591a\u94b1\u5305"
                o11 = "\u591a\u591a\u94b1\u5305";
                // DEX operation 1434: if-ge v9, v10, :cond_78
                if (i9 >= i10) { block = 1685; continue dispatch; }
                block = 1435; continue dispatch;
            }
            case 1435: { // 
                // DEX operation 1435: invoke-interface {v1, v9}, Ljava/util/List;->get(I)Ljava/lang/Object;
                o10 = ((java.util.List) o1).get(i9);
                // DEX operation 1437: check-cast v10, Ljava/lang/String;
                o10 = ((java.lang.String) o10);
                // DEX operation 1438: invoke-interface {v1}, Ljava/util/List;->size()I
                i12 = ((java.util.List) o1).size();
                // DEX operation 1440: const/4 v13, 0x1
                i13 = 1;
                // DEX operation 1441: sub-int/2addr v12, v13
                i12 -= i13;
                // DEX operation 1442: if-ge v9, v12, :cond_66
                if (i9 >= i12) { block = 1445; continue dispatch; }
                block = 1443; continue dispatch;
            }
            case 1443: { // 
                // DEX operation 1443: move v12, v13
                i12 = i13;
                // DEX operation 1444: goto :goto_27
                block = 1446; continue dispatch;
            }
            case 1445: { // :cond_66
                // DEX operation 1445: const/4 v12, 0x0
                i12 = 0;
                o12 = null;
                block = 1446; continue dispatch;
            }
            case 1446: { // :goto_27
                // DEX operation 1446: iget-boolean v14, v0, La4/e;->a:Z
                i14 = ((com.ledger.jz.setting.auto.billparser.e) o0).f38a ? 1 : 0;
                // DEX operation 1447: const-string v15, "\u62fc\u591a\u591a\u4f59\u989d\u5145\u503c"
                o15 = "\u62fc\u591a\u591a\u4f59\u989d\u5145\u503c";
                // DEX operation 1448: const-string v3, "\u62fc\u591a\u591a\u4f59\u989d\u63d0\u73b0"
                o3 = "\u62fc\u591a\u591a\u4f59\u989d\u63d0\u73b0";
                // DEX operation 1449: const-string v8, "-"
                o8 = "-";
                // DEX operation 1450: const-string v13, ""
                o13 = "";
                // DEX operation 1451: if-nez v14, :cond_69
                if (i14 != 0) { block = 1507; continue dispatch; }
                block = 1452; continue dispatch;
            }
            case 1452: { // 
                // DEX operation 1452: const-string v14, "."
                o14 = ".";
                // DEX operation 1453: invoke-virtual {v10, v14}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z
                i18 = ((java.lang.String) o10).contains(((java.lang.CharSequence) o14)) ? 1 : 0;
                // DEX operation 1455: if-eqz v18, :cond_69
                if (i18 == 0) { block = 1507; continue dispatch; }
                block = 1456; continue dispatch;
            }
            case 1456: { // 
                // DEX operation 1456: invoke-virtual {v10, v14}, Ljava/lang/String;->indexOf(Ljava/lang/String;)I
                i14 = ((java.lang.String) o10).indexOf(((java.lang.String) o14));
                // DEX operation 1458: invoke-virtual {v10, v14}, Ljava/lang/String;->substring(I)Ljava/lang/String;
                o14 = ((java.lang.String) o10).substring(i14);
                // DEX operation 1460: invoke-virtual {v14}, Ljava/lang/String;->length()I
                i14 = ((java.lang.String) o14).length();
                // DEX operation 1462: move/from16 v18, v12
                i18 = i12;
                // DEX operation 1463: const/4 v12, 0x3
                i12 = 3;
                // DEX operation 1464: if-ne v14, v12, :cond_6a
                if (i14 != i12) { block = 1508; continue dispatch; }
                block = 1465; continue dispatch;
            }
            case 1465: { // 
                // DEX operation 1465: const-string v12, "+"
                o12 = "+";
                // DEX operation 1466: invoke-virtual {v10, v12, v13}, Ljava/lang/String;->replace(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;
                o14 = ((java.lang.String) o10).replace(((java.lang.CharSequence) o12), ((java.lang.CharSequence) o13));
                // DEX operation 1468: invoke-virtual {v14, v8, v13}, Ljava/lang/String;->replace(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;
                o8 = ((java.lang.String) o14).replace(((java.lang.CharSequence) o8), ((java.lang.CharSequence) o13));
                // DEX operation 1470: const-string v14, ","
                o14 = ",";
                // DEX operation 1471: invoke-virtual {v8, v14, v13}, Ljava/lang/String;->replace(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;
                o8 = ((java.lang.String) o8).replace(((java.lang.CharSequence) o14), ((java.lang.CharSequence) o13));
                // DEX operation 1473: invoke-static {v8}, La4/e;->t(Ljava/lang/String;)Z
                i13 = com.ledger.jz.setting.auto.billparser.e.t(((java.lang.String) o8)) ? 1 : 0;
                // DEX operation 1475: if-eqz v13, :cond_77
                if (i13 == 0) { block = 1683; continue dispatch; }
                block = 1476; continue dispatch;
            }
            case 1476: { // 
                // DEX operation 1476: invoke-virtual {v0, v7, v8}, La4/e;->m(Lcom/ledger/jz/entity/DetailEntity;Ljava/lang/String;)V
                ((com.ledger.jz.setting.auto.billparser.e) o0).m(((com.ledger.jz.entity.DetailEntity) o7), ((java.lang.String) o8));
                // DEX operation 1477: invoke-virtual {v10, v12}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z
                i8 = ((java.lang.String) o10).contains(((java.lang.CharSequence) o12)) ? 1 : 0;
                // DEX operation 1479: if-eqz v8, :cond_67
                if (i8 == 0) { block = 1483; continue dispatch; }
                block = 1480; continue dispatch;
            }
            case 1480: { // 
                // DEX operation 1480: const/4 v8, 0x1
                i8 = 1;
                // DEX operation 1481: iput v8, v7, Lcom/ledger/jz/entity/DetailEntity;->detailType:I
                ((com.ledger.jz.entity.DetailEntity) o7).detailType = i8;
                // DEX operation 1482: iput-object v11, v4, Lcom/ledger/jz/setting/auto/parser/ParserModel;->account:Ljava/lang/String;
                ((com.ledger.jz.setting.auto.parser.ParserModel) o4).account = ((java.lang.String) o11);
                block = 1483; continue dispatch;
            }
            case 1483: { // :cond_67
                // DEX operation 1483: add-int/lit8 v8, v9, -0x1
                i8 = i9 + (-1);
                // DEX operation 1484: invoke-interface {v1, v8}, Ljava/util/List;->get(I)Ljava/lang/Object;
                o8 = ((java.util.List) o1).get(i8);
                // DEX operation 1486: check-cast v8, Ljava/lang/String;
                o8 = ((java.lang.String) o8);
                // DEX operation 1487: iput-object v8, v7, Lcom/ledger/jz/entity/DetailEntity;->remark:Ljava/lang/String;
                ((com.ledger.jz.entity.DetailEntity) o7).remark = ((java.lang.String) o8);
                // DEX operation 1488: const-string v10, "\u4f59\u989d\u63d0\u73b0"
                o10 = "\u4f59\u989d\u63d0\u73b0";
                // DEX operation 1489: invoke-virtual {v10, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z
                i8 = ((java.lang.String) o10).equals(((java.lang.Object) o8)) ? 1 : 0;
                // DEX operation 1491: if-eqz v8, :cond_68
                if (i8 == 0) { block = 1497; continue dispatch; }
                block = 1492; continue dispatch;
            }
            case 1492: { // 
                // DEX operation 1492: const/4 v8, 0x2
                i8 = 2;
                // DEX operation 1493: iput v8, v7, Lcom/ledger/jz/entity/DetailEntity;->detailType:I
                ((com.ledger.jz.entity.DetailEntity) o7).detailType = i8;
                // DEX operation 1494: iput-object v11, v4, Lcom/ledger/jz/setting/auto/parser/ParserModel;->account:Ljava/lang/String;
                ((com.ledger.jz.setting.auto.parser.ParserModel) o4).account = ((java.lang.String) o11);
                // DEX operation 1495: iput-object v3, v7, Lcom/ledger/jz/entity/DetailEntity;->remark:Ljava/lang/String;
                ((com.ledger.jz.entity.DetailEntity) o7).remark = ((java.lang.String) o3);
                // DEX operation 1496: goto/16 :goto_28
                block = 1683; continue dispatch;
            }
            case 1497: { // :cond_68
                // DEX operation 1497: const/4 v8, 0x2
                i8 = 2;
                // DEX operation 1498: const-string v3, "\u4f59\u989d\u5145\u503c"
                o3 = "\u4f59\u989d\u5145\u503c";
                // DEX operation 1499: iget-object v10, v7, Lcom/ledger/jz/entity/DetailEntity;->remark:Ljava/lang/String;
                o10 = ((com.ledger.jz.entity.DetailEntity) o7).remark;
                // DEX operation 1500: invoke-virtual {v3, v10}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z
                i3 = ((java.lang.String) o3).equals(((java.lang.Object) o10)) ? 1 : 0;
                // DEX operation 1502: if-eqz v3, :cond_77
                if (i3 == 0) { block = 1683; continue dispatch; }
                block = 1503; continue dispatch;
            }
            case 1503: { // 
                // DEX operation 1503: iput v8, v7, Lcom/ledger/jz/entity/DetailEntity;->detailType:I
                ((com.ledger.jz.entity.DetailEntity) o7).detailType = i8;
                // DEX operation 1504: iput-object v11, v4, Lcom/ledger/jz/setting/auto/parser/ParserModel;->account2:Ljava/lang/String;
                ((com.ledger.jz.setting.auto.parser.ParserModel) o4).account2 = ((java.lang.String) o11);
                // DEX operation 1505: iput-object v15, v7, Lcom/ledger/jz/entity/DetailEntity;->remark:Ljava/lang/String;
                ((com.ledger.jz.entity.DetailEntity) o7).remark = ((java.lang.String) o15);
                // DEX operation 1506: goto/16 :goto_28
                block = 1683; continue dispatch;
            }
            case 1507: { // :cond_69
                // DEX operation 1507: move/from16 v18, v12
                i18 = i12;
                block = 1508; continue dispatch;
            }
            case 1508: { // :cond_6a
                // DEX operation 1508: const-string v12, "\u5546\u54c1\u8be6\u60c5"
                o12 = "\u5546\u54c1\u8be6\u60c5";
                // DEX operation 1509: invoke-virtual {v12, v10}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z
                i12 = ((java.lang.String) o12).equals(((java.lang.Object) o10)) ? 1 : 0;
                // DEX operation 1511: if-nez v12, :cond_6b
                if (i12 != 0) { block = 1520; continue dispatch; }
                block = 1512; continue dispatch;
            }
            case 1512: { // 
                // DEX operation 1512: const-string v12, "\u5173\u8054\u5546\u54c1"
                o12 = "\u5173\u8054\u5546\u54c1";
                // DEX operation 1513: invoke-virtual {v12, v10}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z
                i12 = ((java.lang.String) o12).equals(((java.lang.Object) o10)) ? 1 : 0;
                // DEX operation 1515: if-nez v12, :cond_6b
                if (i12 != 0) { block = 1520; continue dispatch; }
                block = 1516; continue dispatch;
            }
            case 1516: { // 
                // DEX operation 1516: const-string v12, "\u9000\u6b3e\u5546\u54c1"
                o12 = "\u9000\u6b3e\u5546\u54c1";
                // DEX operation 1517: invoke-virtual {v12, v10}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z
                i12 = ((java.lang.String) o12).equals(((java.lang.Object) o10)) ? 1 : 0;
                // DEX operation 1519: if-eqz v12, :cond_6d
                if (i12 == 0) { block = 1543; continue dispatch; }
                block = 1520; continue dispatch;
            }
            case 1520: { // :cond_6b
                // DEX operation 1520: if-eqz v18, :cond_6d
                if (i18 == 0) { block = 1543; continue dispatch; }
                block = 1521; continue dispatch;
            }
            case 1521: { // 
                // DEX operation 1521: iget-object v3, v7, Lcom/ledger/jz/entity/DetailEntity;->remark:Ljava/lang/String;
                o3 = ((com.ledger.jz.entity.DetailEntity) o7).remark;
                // DEX operation 1522: if-eqz v3, :cond_6c
                if (o3 == null) { block = 1537; continue dispatch; }
                block = 1523; continue dispatch;
            }
            case 1523: { // 
                // DEX operation 1523: new-instance v3, Ljava/lang/StringBuilder;
                o3 = new java.lang.StringBuilder();
                // DEX operation 1525: iget-object v10, v7, Lcom/ledger/jz/entity/DetailEntity;->remark:Ljava/lang/String;
                o10 = ((com.ledger.jz.entity.DetailEntity) o7).remark;
                // DEX operation 1526: invoke-virtual {v3, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;
                ((java.lang.StringBuilder) o3).append(((java.lang.String) o10));
                // DEX operation 1527: invoke-virtual {v3, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;
                ((java.lang.StringBuilder) o3).append(((java.lang.String) o8));
                // DEX operation 1528: add-int/lit8 v8, v9, 0x1
                i8 = i9 + (1);
                // DEX operation 1529: invoke-interface {v1, v8}, Ljava/util/List;->get(I)Ljava/lang/Object;
                o8 = ((java.util.List) o1).get(i8);
                // DEX operation 1531: check-cast v8, Ljava/lang/String;
                o8 = ((java.lang.String) o8);
                // DEX operation 1532: invoke-virtual {v3, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;
                ((java.lang.StringBuilder) o3).append(((java.lang.String) o8));
                // DEX operation 1533: invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;
                o3 = ((java.lang.StringBuilder) o3).toString();
                // DEX operation 1535: iput-object v3, v7, Lcom/ledger/jz/entity/DetailEntity;->remark:Ljava/lang/String;
                ((com.ledger.jz.entity.DetailEntity) o7).remark = ((java.lang.String) o3);
                // DEX operation 1536: goto/16 :goto_28
                block = 1683; continue dispatch;
            }
            case 1537: { // :cond_6c
                // DEX operation 1537: add-int/lit8 v3, v9, 0x1
                i3 = i9 + (1);
                // DEX operation 1538: invoke-interface {v1, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;
                o3 = ((java.util.List) o1).get(i3);
                // DEX operation 1540: check-cast v3, Ljava/lang/String;
                o3 = ((java.lang.String) o3);
                // DEX operation 1541: iput-object v3, v7, Lcom/ledger/jz/entity/DetailEntity;->remark:Ljava/lang/String;
                ((com.ledger.jz.entity.DetailEntity) o7).remark = ((java.lang.String) o3);
                // DEX operation 1542: goto/16 :goto_28
                block = 1683; continue dispatch;
            }
            case 1543: { // :cond_6d
                // DEX operation 1543: const-string v8, "\u652f\u4ed8\u65f6\u95f4"
                o8 = "\u652f\u4ed8\u65f6\u95f4";
                // DEX operation 1544: invoke-virtual {v10, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z
                i8 = ((java.lang.String) o10).equals(((java.lang.Object) o8)) ? 1 : 0;
                // DEX operation 1546: const-string v12, "yyyy-MM-dd HH:mm:ss"
                o12 = "yyyy-MM-dd HH:mm:ss";
                // DEX operation 1547: if-eqz v8, :cond_6e
                if (i8 == 0) { block = 1557; continue dispatch; }
                block = 1548; continue dispatch;
            }
            case 1548: { // 
                // DEX operation 1548: if-eqz v18, :cond_6e
                if (i18 == 0) { block = 1557; continue dispatch; }
                block = 1549; continue dispatch;
            }
            case 1549: { // 
                // DEX operation 1549: add-int/lit8 v3, v9, 0x1
                i3 = i9 + (1);
                // DEX operation 1550: invoke-interface {v1, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;
                o3 = ((java.util.List) o1).get(i3);
                // DEX operation 1552: check-cast v3, Ljava/lang/String;
                o3 = ((java.lang.String) o3);
                // DEX operation 1553: invoke-static {v3, v12}, La4/e;->f(Ljava/lang/String;Ljava/lang/String;)Ljava/util/Date;
                o3 = com.ledger.jz.setting.auto.billparser.e.f(((java.lang.String) o3), ((java.lang.String) o12));
                // DEX operation 1555: iput-object v3, v7, Lcom/ledger/jz/entity/DetailEntity;->time:Ljava/util/Date;
                ((com.ledger.jz.entity.DetailEntity) o7).time = ((java.util.Date) o3);
                // DEX operation 1556: goto/16 :goto_28
                block = 1683; continue dispatch;
            }
            case 1557: { // :cond_6e
                // DEX operation 1557: iget-object v8, v7, Lcom/ledger/jz/entity/DetailEntity;->time:Ljava/util/Date;
                o8 = ((com.ledger.jz.entity.DetailEntity) o7).time;
                // DEX operation 1558: if-nez v8, :cond_6f
                if (o8 != null) { block = 1571; continue dispatch; }
                block = 1559; continue dispatch;
            }
            case 1559: { // 
                // DEX operation 1559: invoke-virtual {v10, v2}, Ljava/lang/String;->endsWith(Ljava/lang/String;)Z
                i8 = ((java.lang.String) o10).endsWith(((java.lang.String) o2)) ? 1 : 0;
                // DEX operation 1561: if-eqz v8, :cond_6f
                if (i8 == 0) { block = 1571; continue dispatch; }
                block = 1562; continue dispatch;
            }
            case 1562: { // 
                // DEX operation 1562: if-eqz v18, :cond_6f
                if (i18 == 0) { block = 1571; continue dispatch; }
                block = 1563; continue dispatch;
            }
            case 1563: { // 
                // DEX operation 1563: add-int/lit8 v3, v9, 0x1
                i3 = i9 + (1);
                // DEX operation 1564: invoke-interface {v1, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;
                o3 = ((java.util.List) o1).get(i3);
                // DEX operation 1566: check-cast v3, Ljava/lang/String;
                o3 = ((java.lang.String) o3);
                // DEX operation 1567: invoke-static {v3, v12}, La4/e;->f(Ljava/lang/String;Ljava/lang/String;)Ljava/util/Date;
                o3 = com.ledger.jz.setting.auto.billparser.e.f(((java.lang.String) o3), ((java.lang.String) o12));
                // DEX operation 1569: iput-object v3, v7, Lcom/ledger/jz/entity/DetailEntity;->time:Ljava/util/Date;
                ((com.ledger.jz.entity.DetailEntity) o7).time = ((java.util.Date) o3);
                // DEX operation 1570: goto/16 :goto_28
                block = 1683; continue dispatch;
            }
            case 1571: { // :cond_6f
                // DEX operation 1571: const-string v8, "\u652f\u4ed8\u65b9\u5f0f"
                o8 = "\u652f\u4ed8\u65b9\u5f0f";
                // DEX operation 1572: invoke-virtual {v8, v10}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z
                i8 = ((java.lang.String) o8).equals(((java.lang.Object) o10)) ? 1 : 0;
                // DEX operation 1574: if-eqz v8, :cond_70
                if (i8 == 0) { block = 1578; continue dispatch; }
                block = 1575; continue dispatch;
            }
            case 1575: { // 
                // DEX operation 1575: if-eqz v18, :cond_70
                if (i18 == 0) { block = 1578; continue dispatch; }
                block = 1576; continue dispatch;
            }
            case 1576: { // 
                // DEX operation 1576: invoke-static {v4, v1, v9}, La4/f;->R(Lcom/ledger/jz/setting/auto/parser/ParserModel;Ljava/util/ArrayList;I)V
                com.ledger.jz.setting.auto.billparser.f.R(((com.ledger.jz.setting.auto.parser.ParserModel) o4), ((java.util.ArrayList) o1), i9);
                // DEX operation 1577: goto/16 :goto_28
                block = 1683; continue dispatch;
            }
            case 1578: { // :cond_70
                // DEX operation 1578: const-string v8, "\u63d0\u73b0\u81f3"
                o8 = "\u63d0\u73b0\u81f3";
                // DEX operation 1579: invoke-virtual {v8, v10}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z
                i8 = ((java.lang.String) o8).equals(((java.lang.Object) o10)) ? 1 : 0;
                // DEX operation 1581: if-eqz v8, :cond_71
                if (i8 == 0) { block = 1589; continue dispatch; }
                block = 1582; continue dispatch;
            }
            case 1582: { // 
                // DEX operation 1582: if-eqz v18, :cond_71
                if (i18 == 0) { block = 1589; continue dispatch; }
                block = 1583; continue dispatch;
            }
            case 1583: { // 
                // DEX operation 1583: add-int/lit8 v3, v9, 0x1
                i3 = i9 + (1);
                // DEX operation 1584: invoke-interface {v1, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;
                o3 = ((java.util.List) o1).get(i3);
                // DEX operation 1586: check-cast v3, Ljava/lang/String;
                o3 = ((java.lang.String) o3);
                // DEX operation 1587: iput-object v3, v4, Lcom/ledger/jz/setting/auto/parser/ParserModel;->account2:Ljava/lang/String;
                ((com.ledger.jz.setting.auto.parser.ParserModel) o4).account2 = ((java.lang.String) o3);
                // DEX operation 1588: goto/16 :goto_28
                block = 1683; continue dispatch;
            }
            case 1589: { // :cond_71
                // DEX operation 1589: invoke-virtual {v5, v10}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z
                i8 = ((java.lang.String) o5).equals(((java.lang.Object) o10)) ? 1 : 0;
                // DEX operation 1591: const-string v12, "\u00a5"
                o12 = "\u00a5";
                // DEX operation 1592: if-eqz v8, :cond_72
                if (i8 == 0) { block = 1609; continue dispatch; }
                block = 1593; continue dispatch;
            }
            case 1593: { // 
                // DEX operation 1593: if-eqz v18, :cond_72
                if (i18 == 0) { block = 1609; continue dispatch; }
                block = 1594; continue dispatch;
            }
            case 1594: { // 
                // DEX operation 1594: add-int/lit8 v3, v9, 0x1
                i3 = i9 + (1);
                // DEX operation 1595: invoke-interface {v1, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;
                o3 = ((java.util.List) o1).get(i3);
                // DEX operation 1597: check-cast v3, Ljava/lang/String;
                o3 = ((java.lang.String) o3);
                // DEX operation 1598: invoke-virtual {v3, v12, v13}, Ljava/lang/String;->replace(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;
                o3 = ((java.lang.String) o3).replace(((java.lang.CharSequence) o12), ((java.lang.CharSequence) o13));
                // DEX operation 1600: invoke-static {v3}, La4/e;->t(Ljava/lang/String;)Z
                i8 = com.ledger.jz.setting.auto.billparser.e.t(((java.lang.String) o3)) ? 1 : 0;
                // DEX operation 1602: if-eqz v8, :cond_77
                if (i8 == 0) { block = 1683; continue dispatch; }
                block = 1603; continue dispatch;
            }
            case 1603: { // 
                // DEX operation 1603: invoke-virtual {v0, v7, v3}, La4/e;->m(Lcom/ledger/jz/entity/DetailEntity;Ljava/lang/String;)V
                ((com.ledger.jz.setting.auto.billparser.e) o0).m(((com.ledger.jz.entity.DetailEntity) o7), ((java.lang.String) o3));
                // DEX operation 1604: const/4 v8, 0x2
                i8 = 2;
                // DEX operation 1605: iput v8, v7, Lcom/ledger/jz/entity/DetailEntity;->detailType:I
                ((com.ledger.jz.entity.DetailEntity) o7).detailType = i8;
                // DEX operation 1606: iput-object v11, v4, Lcom/ledger/jz/setting/auto/parser/ParserModel;->account2:Ljava/lang/String;
                ((com.ledger.jz.setting.auto.parser.ParserModel) o4).account2 = ((java.lang.String) o11);
                // DEX operation 1607: iput-object v15, v7, Lcom/ledger/jz/entity/DetailEntity;->remark:Ljava/lang/String;
                ((com.ledger.jz.entity.DetailEntity) o7).remark = ((java.lang.String) o15);
                // DEX operation 1608: goto/16 :goto_28
                block = 1683; continue dispatch;
            }
            case 1609: { // :cond_72
                // DEX operation 1609: invoke-virtual {v6, v10}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z
                i8 = ((java.lang.String) o6).equals(((java.lang.Object) o10)) ? 1 : 0;
                // DEX operation 1611: if-eqz v8, :cond_73
                if (i8 == 0) { block = 1628; continue dispatch; }
                block = 1612; continue dispatch;
            }
            case 1612: { // 
                // DEX operation 1612: if-eqz v18, :cond_73
                if (i18 == 0) { block = 1628; continue dispatch; }
                block = 1613; continue dispatch;
            }
            case 1613: { // 
                // DEX operation 1613: add-int/lit8 v8, v9, 0x1
                i8 = i9 + (1);
                // DEX operation 1614: invoke-interface {v1, v8}, Ljava/util/List;->get(I)Ljava/lang/Object;
                o8 = ((java.util.List) o1).get(i8);
                // DEX operation 1616: check-cast v8, Ljava/lang/String;
                o8 = ((java.lang.String) o8);
                // DEX operation 1617: invoke-virtual {v8, v12, v13}, Ljava/lang/String;->replace(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;
                o8 = ((java.lang.String) o8).replace(((java.lang.CharSequence) o12), ((java.lang.CharSequence) o13));
                // DEX operation 1619: invoke-static {v8}, La4/e;->t(Ljava/lang/String;)Z
                i10 = com.ledger.jz.setting.auto.billparser.e.t(((java.lang.String) o8)) ? 1 : 0;
                // DEX operation 1621: if-eqz v10, :cond_77
                if (i10 == 0) { block = 1683; continue dispatch; }
                block = 1622; continue dispatch;
            }
            case 1622: { // 
                // DEX operation 1622: invoke-virtual {v0, v7, v8}, La4/e;->m(Lcom/ledger/jz/entity/DetailEntity;Ljava/lang/String;)V
                ((com.ledger.jz.setting.auto.billparser.e) o0).m(((com.ledger.jz.entity.DetailEntity) o7), ((java.lang.String) o8));
                // DEX operation 1623: const/4 v8, 0x2
                i8 = 2;
                // DEX operation 1624: iput v8, v7, Lcom/ledger/jz/entity/DetailEntity;->detailType:I
                ((com.ledger.jz.entity.DetailEntity) o7).detailType = i8;
                // DEX operation 1625: iput-object v11, v4, Lcom/ledger/jz/setting/auto/parser/ParserModel;->account:Ljava/lang/String;
                ((com.ledger.jz.setting.auto.parser.ParserModel) o4).account = ((java.lang.String) o11);
                // DEX operation 1626: iput-object v3, v7, Lcom/ledger/jz/entity/DetailEntity;->remark:Ljava/lang/String;
                ((com.ledger.jz.entity.DetailEntity) o7).remark = ((java.lang.String) o3);
                // DEX operation 1627: goto/16 :goto_28
                block = 1683; continue dispatch;
            }
            case 1628: { // :cond_73
                // DEX operation 1628: const-string v3, "\u5145\u503c\u65b9\u5f0f"
                o3 = "\u5145\u503c\u65b9\u5f0f";
                // DEX operation 1629: invoke-virtual {v3, v10}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z
                i3 = ((java.lang.String) o3).equals(((java.lang.Object) o10)) ? 1 : 0;
                // DEX operation 1631: if-eqz v3, :cond_74
                if (i3 == 0) { block = 1635; continue dispatch; }
                block = 1632; continue dispatch;
            }
            case 1632: { // 
                // DEX operation 1632: if-eqz v18, :cond_74
                if (i18 == 0) { block = 1635; continue dispatch; }
                block = 1633; continue dispatch;
            }
            case 1633: { // 
                // DEX operation 1633: invoke-static {v4, v1, v9}, La4/f;->R(Lcom/ledger/jz/setting/auto/parser/ParserModel;Ljava/util/ArrayList;I)V
                com.ledger.jz.setting.auto.billparser.f.R(((com.ledger.jz.setting.auto.parser.ParserModel) o4), ((java.util.ArrayList) o1), i9);
                // DEX operation 1634: goto :goto_28
                block = 1683; continue dispatch;
            }
            case 1635: { // :cond_74
                // DEX operation 1635: const-string v3, "\u9000\u6b3e\u81f3"
                o3 = "\u9000\u6b3e\u81f3";
                // DEX operation 1636: invoke-virtual {v3, v10}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z
                i3 = ((java.lang.String) o3).equals(((java.lang.Object) o10)) ? 1 : 0;
                // DEX operation 1638: if-eqz v3, :cond_76
                if (i3 == 0) { block = 1657; continue dispatch; }
                block = 1639; continue dispatch;
            }
            case 1639: { // 
                // DEX operation 1639: if-eqz v18, :cond_76
                if (i18 == 0) { block = 1657; continue dispatch; }
                block = 1640; continue dispatch;
            }
            case 1640: { // 
                // DEX operation 1640: invoke-static {v4, v1, v9}, La4/f;->R(Lcom/ledger/jz/setting/auto/parser/ParserModel;Ljava/util/ArrayList;I)V
                com.ledger.jz.setting.auto.billparser.f.R(((com.ledger.jz.setting.auto.parser.ParserModel) o4), ((java.util.ArrayList) o1), i9);
                // DEX operation 1641: iget-object v3, v7, Lcom/ledger/jz/entity/DetailEntity;->remark:Ljava/lang/String;
                o3 = ((com.ledger.jz.entity.DetailEntity) o7).remark;
                // DEX operation 1642: invoke-static {v3}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z
                i3 = android.text.TextUtils.isEmpty(((java.lang.CharSequence) o3)) ? 1 : 0;
                // DEX operation 1644: if-eqz v3, :cond_75
                if (i3 == 0) { block = 1648; continue dispatch; }
                block = 1645; continue dispatch;
            }
            case 1645: { // 
                // DEX operation 1645: const-string v3, "\u9000\u6b3e"
                o3 = "\u9000\u6b3e";
                // DEX operation 1646: iput-object v3, v7, Lcom/ledger/jz/entity/DetailEntity;->remark:Ljava/lang/String;
                ((com.ledger.jz.entity.DetailEntity) o7).remark = ((java.lang.String) o3);
                // DEX operation 1647: goto :goto_28
                block = 1683; continue dispatch;
            }
            case 1648: { // :cond_75
                // DEX operation 1648: new-instance v3, Ljava/lang/StringBuilder;
                o3 = new java.lang.StringBuilder((java.lang.String) (o8 = "\u9000\u6b3e-"));
                // DEX operation 1651: iget-object v8, v7, Lcom/ledger/jz/entity/DetailEntity;->remark:Ljava/lang/String;
                o8 = ((com.ledger.jz.entity.DetailEntity) o7).remark;
                // DEX operation 1652: invoke-virtual {v3, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;
                ((java.lang.StringBuilder) o3).append(((java.lang.String) o8));
                // DEX operation 1653: invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;
                o3 = ((java.lang.StringBuilder) o3).toString();
                // DEX operation 1655: iput-object v3, v7, Lcom/ledger/jz/entity/DetailEntity;->remark:Ljava/lang/String;
                ((com.ledger.jz.entity.DetailEntity) o7).remark = ((java.lang.String) o3);
                // DEX operation 1656: goto :goto_28
                block = 1683; continue dispatch;
            }
            case 1657: { // :cond_76
                // DEX operation 1657: const-string v3, "\u539f\u91d1\u989d"
                o3 = "\u539f\u91d1\u989d";
                // DEX operation 1658: invoke-virtual {v3, v10}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z
                i3 = ((java.lang.String) o3).equals(((java.lang.Object) o10)) ? 1 : 0;
                // DEX operation 1660: if-eqz v3, :cond_77
                if (i3 == 0) { block = 1683; continue dispatch; }
                block = 1661; continue dispatch;
            }
            case 1661: { // 
                // DEX operation 1661: if-eqz v18, :cond_77
                if (i18 == 0) { block = 1683; continue dispatch; }
                block = 1662; continue dispatch;
            }
            case 1662: { // 
                // DEX operation 1662: iget-boolean v3, v0, La4/e;->a:Z
                i3 = ((com.ledger.jz.setting.auto.billparser.e) o0).f38a ? 1 : 0;
                // DEX operation 1663: if-eqz v3, :cond_77
                if (i3 == 0) { block = 1683; continue dispatch; }
                block = 1664; continue dispatch;
            }
            case 1664: { // 
                // DEX operation 1664: iget v3, v7, Lcom/ledger/jz/entity/DetailEntity;->detailType:I
                i3 = ((com.ledger.jz.entity.DetailEntity) o7).detailType;
                // DEX operation 1665: if-nez v3, :cond_77
                if (i3 != 0) { block = 1683; continue dispatch; }
                block = 1666; continue dispatch;
            }
            case 1666: { // 
                // DEX operation 1666: add-int/lit8 v3, v9, 0x1
                i3 = i9 + (1);
                // DEX operation 1667: invoke-interface {v1, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;
                o3 = ((java.util.List) o1).get(i3);
                // DEX operation 1669: check-cast v3, Ljava/lang/String;
                o3 = ((java.lang.String) o3);
                // DEX operation 1670: invoke-virtual {v3, v12, v13}, Ljava/lang/String;->replace(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;
                o3 = ((java.lang.String) o3).replace(((java.lang.CharSequence) o12), ((java.lang.CharSequence) o13));
                // DEX operation 1672: invoke-static {v3}, La4/e;->t(Ljava/lang/String;)Z
                i8 = com.ledger.jz.setting.auto.billparser.e.t(((java.lang.String) o3)) ? 1 : 0;
                // DEX operation 1674: if-eqz v8, :cond_77
                if (i8 == 0) { block = 1683; continue dispatch; }
                block = 1675; continue dispatch;
            }
            case 1675: { // 
                // DEX operation 1675: invoke-static {v3}, Lq2/d;->B(Ljava/lang/String;)D
                d10 = com.ledger.jz.core.util.d.B(((java.lang.String) o3));
                // DEX operation 1677: invoke-virtual {v7}, Lcom/ledger/jz/entity/DetailEntity;->h()D
                d12 = ((com.ledger.jz.entity.DetailEntity) o7).h();
                // DEX operation 1679: sub-double/2addr v10, v12
                d10 -= d12;
                // DEX operation 1680: invoke-static {v10, v11}, Lq2/d;->A(D)D
                d10 = com.ledger.jz.core.util.d.A(d10);
                // DEX operation 1682: iput-wide v10, v7, Lcom/ledger/jz/entity/DetailEntity;->preferentialAmount:D
                ((com.ledger.jz.entity.DetailEntity) o7).preferentialAmount = d10;
                block = 1683; continue dispatch;
            }
            case 1683: { // :cond_77, :goto_28
                // DEX operation 1683: add-int/lit8 v9, v9, 0x1
                i9 = i9 + (1);
                // DEX operation 1684: goto/16 :goto_26
                block = 1431; continue dispatch;
            }
            case 1685: { // :cond_78
                // DEX operation 1685: iget-boolean v1, v0, La4/e;->a:Z
                i1 = ((com.ledger.jz.setting.auto.billparser.e) o0).f38a ? 1 : 0;
                // DEX operation 1686: if-eqz v1, :cond_64
                if (i1 == 0) { block = 1414; continue dispatch; }
                block = 1687; continue dispatch;
            }
            case 1687: { // 
                // DEX operation 1687: const-string v1, "\u591a\u591a\u94b1\u5305\u4f59\u989d"
                o1 = "\u591a\u591a\u94b1\u5305\u4f59\u989d";
                // DEX operation 1688: iget-object v2, v4, Lcom/ledger/jz/setting/auto/parser/ParserModel;->account:Ljava/lang/String;
                o2 = ((com.ledger.jz.setting.auto.parser.ParserModel) o4).account;
                // DEX operation 1689: invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z
                i1 = ((java.lang.String) o1).equals(((java.lang.Object) o2)) ? 1 : 0;
                // DEX operation 1691: if-eqz v1, :cond_79
                if (i1 == 0) { block = 1693; continue dispatch; }
                block = 1692; continue dispatch;
            }
            case 1692: { // 
                // DEX operation 1692: iput-object v11, v4, Lcom/ledger/jz/setting/auto/parser/ParserModel;->account:Ljava/lang/String;
                ((com.ledger.jz.setting.auto.parser.ParserModel) o4).account = ((java.lang.String) o11);
                block = 1693; continue dispatch;
            }
            case 1693: { // :cond_79
                // DEX operation 1693: iget-object v1, v7, Lcom/ledger/jz/entity/DetailEntity;->remark:Ljava/lang/String;
                o1 = ((com.ledger.jz.entity.DetailEntity) o7).remark;
                // DEX operation 1694: iput-object v1, v4, Lcom/ledger/jz/setting/auto/parser/ParserModel;->shop:Ljava/lang/String;
                ((com.ledger.jz.setting.auto.parser.ParserModel) o4).shop = ((java.lang.String) o1);
                // DEX operation 1695: iput-object v7, v4, Lcom/ledger/jz/setting/auto/parser/ParserModel;->entity:Lcom/ledger/jz/entity/DetailEntity;
                ((com.ledger.jz.setting.auto.parser.ParserModel) o4).entity = ((com.ledger.jz.entity.DetailEntity) o7);
                // DEX operation 1696: move-object v3, v4
                o3 = o4;
                block = 1697; continue dispatch;
            }
            case 1697: { // :goto_29
                // DEX operation 1697: return-object v3
                return ((com.ledger.jz.setting.auto.parser.ParserModel) o3);
            }
            case 1698: { // :pswitch_2
                // DEX operation 1698: invoke-direct/range {p0 .. p2}, La4/f;->P(Ljava/util/ArrayList;I)Lcom/ledger/jz/setting/auto/parser/ParserModel;
                o1 = ((com.ledger.jz.setting.auto.billparser.f) o37).P(((java.util.ArrayList) o38), i39);
                // DEX operation 1700: return-object v1
                return ((com.ledger.jz.setting.auto.parser.ParserModel) o1);
            }
            case 1701: { // :pswitch_3
                // DEX operation 1701: invoke-direct/range {p0 .. p2}, La4/f;->O(Ljava/util/ArrayList;I)Lcom/ledger/jz/setting/auto/parser/ParserModel;
                o1 = ((com.ledger.jz.setting.auto.billparser.f) o37).O(((java.util.ArrayList) o38), i39);
                // DEX operation 1703: return-object v1
                return ((com.ledger.jz.setting.auto.parser.ParserModel) o1);
            }
            case 1704: { // :pswitch_4
                // DEX operation 1704: invoke-direct/range {p0 .. p2}, La4/f;->N(Ljava/util/ArrayList;I)Lcom/ledger/jz/setting/auto/parser/ParserModel;
                o1 = ((com.ledger.jz.setting.auto.billparser.f) o37).N(((java.util.ArrayList) o38), i39);
                // DEX operation 1706: return-object v1
                return ((com.ledger.jz.setting.auto.parser.ParserModel) o1);
            }
            default: throw new AssertionError("Invalid restored block " + block);
        }
    }
}

    public ParserModel S(String str, List list) {
        if (list.size() == 0) {
            return null;
        }
        w.E("[auto] TbDetailParser parse pay " + list);
        ParserModel parserModel = new ParserModel("com.eg.android.AlipayGphone");
        DetailEntity detailEntityB = b();
        for (int i10 = 0; i10 < list.size(); i10++) {
            String str2 = (String) list.get(i10);
            if (!this.f38a && str2.contains(".") && str2.substring(str2.indexOf(".")).length() == 3) {
                String strReplace = str2.replace("￥", "").replace("¥", "").replace(",", "");
                if (e.t(strReplace)) {
                    m(detailEntityB, strReplace);
                }
            } else if ("支付宝账号".equals(str2) && i10 < list.size() - 2) {
                parserModel.account = (String) list.get(i10 + 2);
            } else if ("云闪付".equals(str2)) {
                parserModel.account = "云闪付";
            } else if (("交易方式".equals(str2) || "付款方式".equals(str2)) && i10 < list.size() - 1) {
                parserModel.account = (String) list.get(i10 + 1);
            }
        }
        if (!this.f38a) {
            if (e.t(d)) {
                m(detailEntityB, d);
            }
            if (!this.f38a && parserModel.account != null) {
                m(detailEntityB, "0.00");
            }
        }
        if (!this.f38a) {
            return null;
        }
        if (detailEntityB.h() == 0.0d) {
            parserModel.error = "未获取到金额数据，建议您在支付宝账单中识别";
        }
        if ("账户余额".equals(parserModel.account) || "余额".equals(parserModel.account)) {
            parserModel.account = "支付宝";
        } else {
            String str3 = parserModel.account;
            if (str3 != null && str3.contains("花呗")) {
                parserModel.account = "花呗";
            }
        }
        parserModel.shop = "com.tmall.wireless".equals(str) ? "天猫" : "淘宝";
        detailEntityB.remark = androidx.appcompat.app.f.q(new StringBuilder(), parserModel.shop, "购物");
        parserModel.entity = detailEntityB;
        return parserModel;
    }
    public boolean i(String str) {
        switch (this.c) {
            case 0:
                if ("查看月付账单".equals(str) || "联系商家".equals(str) || "申请电子回单".equals(str) || "申请电子交易凭证".equals(str)) {
                    return true;
                }
                return super.i(str);
            default:
                return super.i(str);
        }
    }
}
