package com.cxincx.jz.setting.auto.billparser;

import android.text.TextUtils;
import com.cxincx.jz.entity.DetailEntity;
import com.cxincx.jz.setting.auto.parser.AutoParserConfig;
import com.cxincx.jz.setting.auto.parser.ParserModel;
import java.util.ArrayList;
import java.util.Date;
import kotlin.reflect.w;

/* JADX INFO: loaded from: classes3.dex */
public final class a extends e {
    public String c;

    public static boolean A(String str, String str2, ArrayList arrayList) {
        if (!"com.eg.android.AlipayGphone".equals(str)) {
            return false;
        }
        if ("com.alipay.android.msp.ui.views.MspContainerActivity".equals(str2) && k0.a.w("计算中", arrayList)) {
            return false;
        }
        if ("com.alipay.android.msp.ui.views.MspContainerActivity".equals(str2) || "com.alipay.android.msp.ui.views.MspUniRenderActivity".equals(str2) || "com.alipay.android.phone.discovery.envelope.get.SnsCouponDetailActivity".equals(str2)) {
            return true;
        }
        if (k0.a.w("支付成功", arrayList) && ((k0.a.w("交易方式", arrayList) || k0.a.w("付款方式", arrayList) || k0.a.w("碰一下立减", arrayList)) && k0.a.w("完成", arrayList))) {
            return true;
        }
        if (k0.a.w("完成", arrayList) && ((k0.a.w("提现成功", arrayList) || k0.a.w("转出中，提现申请已提交", arrayList)) && k0.a.q("提现金额", arrayList))) {
            return true;
        }
        if ((k0.a.w("向商家付钱", arrayList) || k0.a.w("向商家付款", arrayList)) && (k0.a.w("点击可查看付款码数字", arrayList) || k0.a.w("二维码收款", arrayList))) {
            return true;
        }
        return k0.a.w("还款信用卡", arrayList) && k0.a.w("还款金额", arrayList) && k0.a.q("银行处理中", arrayList);
    }

    public static boolean B(ArrayList arrayList) {
        return k0.a.w("网商银行·账单详情", arrayList);
    }

    public static boolean C(ArrayList arrayList) {
        return k0.a.w("账单详情", arrayList) && k0.a.w("评论", arrayList) && k0.a.w("账单备注", arrayList);
    }

    public static boolean D(ArrayList arrayList) {
        if (k0.a.w("转入详情", arrayList) && k0.a.w("转入到：余利宝", arrayList)) {
            return true;
        }
        if (k0.a.w("转出详情", arrayList) && k0.a.w("从哪转出：余利宝", arrayList)) {
            return true;
        }
        if (k0.a.w("收益详情", arrayList)) {
            return k0.a.w("收益发放： 余利宝", arrayList) || k0.a.w("收益发放：余利宝", arrayList);
        }
        return false;
    }

    public static String u(String str) {
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        if ("账户余额".equals(str) || "余额".equals(str)) {
            return "支付宝";
        }
        return str.contains("邮储银行信用购") ? "花呗" : str;
    }

    public static String v(String str, String str2) {
        return (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2) || !"滴滴出行".equals(str) || !(str2.contains("单车") || str2.contains("自行车") || str2.contains("电动车"))) ? str : "自行车";
    }

    public static boolean w(String str, ArrayList arrayList) {
        if (!"com.eg.android.AlipayGphone".equals(str) && !"com.mybank.android.phone".equals(str)) {
            return false;
        }
        if (k0.a.w("账单详情", arrayList) || D(arrayList) || k0.a.w("网商银行·账单详情", arrayList) || k0.a.w("余额明细详情", arrayList)) {
            return true;
        }
        if (k0.a.w("收款详情", arrayList) && k0.a.w("当前状态", arrayList)) {
            return true;
        }
        if (k0.a.w("账单管理", arrayList) && k0.a.w("对此订单有疑问", arrayList)) {
            return true;
        }
        return k0.a.w("收支详情", arrayList) && k0.a.q("流水号", arrayList);
    }

    public static boolean x(ArrayList arrayList, String str, int i10) {
        return "饿了么".equals(str) && i10 + 4 < arrayList.size() && ((String) arrayList.get(i10 + 1)).equals("右箭头");
    }

    public static boolean y(String str) {
        if (e.f37b == null) {
            AutoParserConfig autoParserConfig = (AutoParserConfig) com.cxincx.jz.utils.a.b(AutoParserConfig.class, d3.b.c("auto_parser"));
            e.f37b = autoParserConfig;
            if (autoParserConfig == null) {
                e.f37b = new AutoParserConfig();
            }
        }
        ArrayList<String> arrayList = e.f37b.ali;
        return arrayList != null && arrayList.contains(str);
    }

    public static boolean z(String str, String str2, ArrayList arrayList) {
        if (!"com.eg.android.AlipayGphone".equals(str)) {
            return false;
        }
        if ("com.alipay.android.phone.businesscommon.ucdp.nfc.activity.NResPageActivity".equals(str2) || "com.alipay.android.phone.nfcpay.ui.NfcPayActivity".equals(str2)) {
            return true;
        }
        if (k0.a.q("碰一下", arrayList) && k0.a.q("安全支付中", arrayList)) {
            return true;
        }
        return k0.a.w("支付成功", arrayList) && k0.a.w("计算中", arrayList);
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 48041. Try increasing type updates limit count.
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:79)
        */
    // Verified restoration copied from java-methods/a4/a.java; raw DEX member names.
    // Restoration source copied from java-methods/a4/a.java; raw DEX member names. See current build validation report.
    public final com.cxincx.jz.setting.auto.parser.ParserModel E(java.util.ArrayList texts, int parseType) {
    // Low-level restoration: every block and direct API call follows the original DEX.
    // Reference, integral and double slots are separated to retain DEX register reuse.
    Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null, o16 = null, o17 = null, o18 = null, o19 = null, o20 = null, o21 = null, o22 = null, o23 = null, o24 = null, o25 = null, o26 = null, o27 = null, o28 = null, o29 = null, o30 = null, o31 = null, o32 = null, o33 = null, o34 = null, o35 = null, o36 = null, o37 = null, o38 = null, o39 = null, o40 = null;
    int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0, i13 = 0, i14 = 0, i15 = 0, i16 = 0, i17 = 0, i18 = 0, i19 = 0, i20 = 0, i21 = 0, i22 = 0, i23 = 0, i24 = 0, i25 = 0, i26 = 0, i27 = 0, i28 = 0, i29 = 0, i30 = 0, i31 = 0, i32 = 0, i33 = 0, i34 = 0, i35 = 0, i36 = 0, i37 = 0, i38 = 0, i39 = 0, i40 = 0;
    double d0 = 0.0d, d1 = 0.0d, d2 = 0.0d, d3 = 0.0d, d4 = 0.0d, d5 = 0.0d, d6 = 0.0d, d7 = 0.0d, d8 = 0.0d, d9 = 0.0d, d10 = 0.0d, d11 = 0.0d, d12 = 0.0d, d13 = 0.0d, d14 = 0.0d, d15 = 0.0d, d16 = 0.0d, d17 = 0.0d, d18 = 0.0d, d19 = 0.0d, d20 = 0.0d, d21 = 0.0d, d22 = 0.0d, d23 = 0.0d, d24 = 0.0d, d25 = 0.0d, d26 = 0.0d, d27 = 0.0d, d28 = 0.0d, d29 = 0.0d, d30 = 0.0d, d31 = 0.0d, d32 = 0.0d, d33 = 0.0d, d34 = 0.0d, d35 = 0.0d, d36 = 0.0d, d37 = 0.0d, d38 = 0.0d, d39 = 0.0d, d40 = 0.0d;
    o38 = this; o39 = texts; i40 = parseType;
    int block = 0;
    dispatch: while (true) {
        switch (block) {
            case 0: { // 
                // DEX operation 0: move-object/from16 v0, p0
                o0 = o38;
                // DEX operation 1: move-object/from16 v1, p1
                o1 = o39;
                // DEX operation 2: move/from16 v2, p2
                i2 = i40;
                // DEX operation 3: invoke-interface {v1}, Ljava/util/List;->size()I
                i3 = ((java.util.List) o1).size();
                // DEX operation 5: if-nez v3, :cond_1
                if (i3 != 0) { block = 8; continue dispatch; }
                block = 6; continue dispatch;
            }
            case 6: { // :cond_0, :goto_0
                // DEX operation 6: const/16 v16, 0x0
                i16 = 0;
                o16 = null;
                // DEX operation 7: goto/16 :goto_45
                block = 2459; continue dispatch;
            }
            case 8: { // :cond_1
                // DEX operation 8: const/4 v3, 0x1
                i3 = 1;
                // DEX operation 9: move v5, v3
                i5 = i3;
                block = 10; continue dispatch;
            }
            case 10: { // :goto_1
                // DEX operation 10: invoke-interface {v1}, Ljava/util/List;->size()I
                i6 = ((java.util.List) o1).size();
                // DEX operation 12: if-ge v5, v6, :cond_3
                if (i5 >= i6) { block = 37; continue dispatch; }
                block = 13; continue dispatch;
            }
            case 13: { // 
                // DEX operation 13: add-int/lit8 v6, v5, -0x1
                i6 = i5 + (-1);
                // DEX operation 14: invoke-interface {v1, v6}, Ljava/util/List;->get(I)Ljava/lang/Object;
                o6 = ((java.util.List) o1).get(i6);
                // DEX operation 16: check-cast v6, Ljava/lang/String;
                o6 = ((java.lang.String) o6);
                // DEX operation 17: invoke-virtual {v6}, Ljava/lang/String;->length()I
                i7 = ((java.lang.String) o6).length();
                // DEX operation 19: if-lez v7, :cond_2
                if (i7 <= 0) { block = 35; continue dispatch; }
                block = 20; continue dispatch;
            }
            case 20: { // 
                // DEX operation 20: invoke-interface {v1, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;
                o7 = ((java.util.List) o1).get(i5);
                // DEX operation 22: check-cast v7, Ljava/lang/String;
                o7 = ((java.lang.String) o7);
                // DEX operation 23: invoke-virtual {v7, v6}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z
                i7 = ((java.lang.String) o7).startsWith(((java.lang.String) o6)) ? 1 : 0;
                // DEX operation 25: if-eqz v7, :cond_2
                if (i7 == 0) { block = 35; continue dispatch; }
                block = 26; continue dispatch;
            }
            case 26: { // 
                // DEX operation 26: invoke-interface {v1, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;
                o7 = ((java.util.List) o1).get(i5);
                // DEX operation 28: check-cast v7, Ljava/lang/String;
                o7 = ((java.lang.String) o7);
                // DEX operation 29: invoke-virtual {v6}, Ljava/lang/String;->length()I
                i6 = ((java.lang.String) o6).length();
                // DEX operation 31: invoke-virtual {v7, v6}, Ljava/lang/String;->substring(I)Ljava/lang/String;
                o6 = ((java.lang.String) o7).substring(i6);
                // DEX operation 33: invoke-interface {v1, v5, v6}, Ljava/util/List;->set(ILjava/lang/Object;)Ljava/lang/Object;
                ((java.util.List) o1).set(i5, ((java.lang.Object) o6));
                // DEX operation 34: add-int/lit8 v5, v5, 0x1
                i5 = i5 + (1);
                block = 35; continue dispatch;
            }
            case 35: { // :cond_2
                // DEX operation 35: add-int/2addr v5, v3
                i5 += i3;
                // DEX operation 36: goto :goto_1
                block = 10; continue dispatch;
            }
            case 37: { // :cond_3
                // DEX operation 37: new-instance v5, Ljava/lang/StringBuilder;
                o5 = new java.lang.StringBuilder((String) (o6 = "[auto] AlipayDetailParser parse type "));
                // DEX operation 40: invoke-virtual {v5, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;
                ((java.lang.StringBuilder) o5).append(i2);
                // DEX operation 41: const-string v6, " "
                o6 = " ";
                // DEX operation 42: invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;
                ((java.lang.StringBuilder) o5).append(((java.lang.String) o6));
                // DEX operation 43: invoke-virtual {v5, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;
                ((java.lang.StringBuilder) o5).append(((java.lang.Object) o1));
                // DEX operation 44: invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;
                o5 = ((java.lang.StringBuilder) o5).toString();
                // DEX operation 46: invoke-static {v5}, Lkotlin/reflect/w;->E(Ljava/lang/String;)V
                kotlin.reflect.w.E(((java.lang.String) o5));
                // DEX operation 47: const/4 v5, 0x2
                i5 = 2;
                // DEX operation 48: if-ne v2, v5, :cond_4
                if (i2 != i5) { block = 52; continue dispatch; }
                block = 49; continue dispatch;
            }
            case 49: { // 
                // DEX operation 49: invoke-virtual/range {p0 .. p1}, La4/a;->F(Ljava/util/ArrayList;)Lcom/cxincx/jz/setting/auto/parser/ParserModel;
                o1 = ((com.cxincx.jz.setting.auto.billparser.a) o38).F(((java.util.ArrayList) o39));
                // DEX operation 51: return-object v1
                return ((com.cxincx.jz.setting.auto.parser.ParserModel) o1);
            }
            case 52: { // :cond_4
                // DEX operation 52: invoke-static {v1}, La4/a;->D(Ljava/util/ArrayList;)Z
                i2 = com.cxincx.jz.setting.auto.billparser.a.D(((java.util.ArrayList) o1)) ? 1 : 0;
                // DEX operation 54: if-eqz v2, :cond_5
                if (i2 == 0) { block = 58; continue dispatch; }
                block = 55; continue dispatch;
            }
            case 55: { // 
                // DEX operation 55: invoke-virtual/range {p0 .. p1}, La4/a;->I(Ljava/util/ArrayList;)Lcom/cxincx/jz/setting/auto/parser/ParserModel;
                o1 = ((com.cxincx.jz.setting.auto.billparser.a) o38).I(((java.util.ArrayList) o39));
                // DEX operation 57: return-object v1
                return ((com.cxincx.jz.setting.auto.parser.ParserModel) o1);
            }
            case 58: { // :cond_5
                // DEX operation 58: invoke-static {v1}, La4/a;->B(Ljava/util/ArrayList;)Z
                i2 = com.cxincx.jz.setting.auto.billparser.a.B(((java.util.ArrayList) o1)) ? 1 : 0;
                // DEX operation 60: if-eqz v2, :cond_6
                if (i2 == 0) { block = 64; continue dispatch; }
                block = 61; continue dispatch;
            }
            case 61: { // 
                // DEX operation 61: invoke-virtual/range {p0 .. p1}, La4/a;->G(Ljava/util/ArrayList;)Lcom/cxincx/jz/setting/auto/parser/ParserModel;
                o1 = ((com.cxincx.jz.setting.auto.billparser.a) o38).G(((java.util.ArrayList) o39));
                // DEX operation 63: return-object v1
                return ((com.cxincx.jz.setting.auto.parser.ParserModel) o1);
            }
            case 64: { // :cond_6
                // DEX operation 64: invoke-static {v1}, La4/a;->C(Ljava/util/ArrayList;)Z
                i2 = com.cxincx.jz.setting.auto.billparser.a.C(((java.util.ArrayList) o1)) ? 1 : 0;
                // DEX operation 66: if-eqz v2, :cond_7
                if (i2 == 0) { block = 70; continue dispatch; }
                block = 67; continue dispatch;
            }
            case 67: { // 
                // DEX operation 67: invoke-virtual/range {p0 .. p1}, La4/a;->H(Ljava/util/ArrayList;)Lcom/cxincx/jz/setting/auto/parser/ParserModel;
                o1 = ((com.cxincx.jz.setting.auto.billparser.a) o38).H(((java.util.ArrayList) o39));
                // DEX operation 69: return-object v1
                return ((com.cxincx.jz.setting.auto.parser.ParserModel) o1);
            }
            case 70: { // :cond_7
                // DEX operation 70: new-instance v2, Lcom/cxincx/jz/setting/auto/parser/ParserModel;
                o2 = new com.cxincx.jz.setting.auto.parser.ParserModel((String) (o7 = "com.eg.android.AlipayGphone"));
                // DEX operation 73: const-string v7, "\u8ba2\u5355\u8be6\u60c5"
                o7 = "\u8ba2\u5355\u8be6\u60c5";
                // DEX operation 74: invoke-static {v7, v1}, Lk0/a;->w(Ljava/lang/String;Ljava/util/List;)Z
                i8 = k0.a.w(((java.lang.String) o7), ((java.util.List) o1)) ? 1 : 0;
                // DEX operation 76: if-eqz v8, :cond_8
                if (i8 == 0) { block = 82; continue dispatch; }
                block = 77; continue dispatch;
            }
            case 77: { // 
                // DEX operation 77: const-string v8, "\u8ba2\u5355\u7f16\u53f7:"
                o8 = "\u8ba2\u5355\u7f16\u53f7:";
                // DEX operation 78: invoke-static {v8, v1}, Lk0/a;->w(Ljava/lang/String;Ljava/util/List;)Z
                i8 = k0.a.w(((java.lang.String) o8), ((java.util.List) o1)) ? 1 : 0;
                // DEX operation 80: if-eqz v8, :cond_8
                if (i8 == 0) { block = 82; continue dispatch; }
                block = 81; continue dispatch;
            }
            case 81: { // 
                // DEX operation 81: goto/16 :goto_3f
                block = 2379; continue dispatch;
            }
            case 82: { // :cond_8
                // DEX operation 82: invoke-virtual {v0}, La4/e;->b()Lcom/cxincx/jz/entity/DetailEntity;
                o8 = ((com.cxincx.jz.setting.auto.billparser.e) o0).b();
                // DEX operation 84: const-string v9, "\u8d26\u5355\u8be6\u60c5"
                o9 = "\u8d26\u5355\u8be6\u60c5";
                // DEX operation 85: invoke-static {v9, v1}, Lk0/a;->w(Ljava/lang/String;Ljava/util/List;)Z
                i10 = k0.a.w(((java.lang.String) o9), ((java.util.List) o1)) ? 1 : 0;
                // DEX operation 87: if-nez v10, :cond_a
                if (i10 != 0) { block = 95; continue dispatch; }
                block = 88; continue dispatch;
            }
            case 88: { // 
                // DEX operation 88: const-string v10, "\u8d26\u5355\u7ba1\u7406"
                o10 = "\u8d26\u5355\u7ba1\u7406";
                // DEX operation 89: invoke-static {v10, v1}, Lk0/a;->w(Ljava/lang/String;Ljava/util/List;)Z
                i10 = k0.a.w(((java.lang.String) o10), ((java.util.List) o1)) ? 1 : 0;
                // DEX operation 91: if-eqz v10, :cond_9
                if (i10 == 0) { block = 93; continue dispatch; }
                block = 92; continue dispatch;
            }
            case 92: { // 
                // DEX operation 92: goto :goto_2
                block = 95; continue dispatch;
            }
            case 93: { // :cond_9
                // DEX operation 93: const/4 v10, 0x0
                i10 = 0;
                o10 = null;
                // DEX operation 94: goto :goto_3
                block = 96; continue dispatch;
            }
            case 95: { // :cond_a, :goto_2
                // DEX operation 95: move v10, v3
                i10 = i3;
                block = 96; continue dispatch;
            }
            case 96: { // :goto_3
                // DEX operation 96: const-string v12, "\u8ba2\u5355\u91d1\u989d"
                o12 = "\u8ba2\u5355\u91d1\u989d";
                // DEX operation 97: invoke-static {v12, v1}, Lk0/a;->w(Ljava/lang/String;Ljava/util/List;)Z
                i13 = k0.a.w(((java.lang.String) o12), ((java.util.List) o1)) ? 1 : 0;
                // DEX operation 99: const-string v14, "\u6536\u652f\u8be6\u60c5"
                o14 = "\u6536\u652f\u8be6\u60c5";
                // DEX operation 100: invoke-static {v14, v1}, Lk0/a;->w(Ljava/lang/String;Ljava/util/List;)Z
                i15 = k0.a.w(((java.lang.String) o14), ((java.util.List) o1)) ? 1 : 0;
                // DEX operation 102: const-string v4, "\u652f\u4ed8\u5b9d"
                o4 = "\u652f\u4ed8\u5b9d";
                // DEX operation 103: if-eqz v15, :cond_b
                if (i15 == 0) { block = 105; continue dispatch; }
                block = 104; continue dispatch;
            }
            case 104: { // 
                // DEX operation 104: iput-object v4, v2, Lcom/cxincx/jz/setting/auto/parser/ParserModel;->account:Ljava/lang/String;
                ((com.cxincx.jz.setting.auto.parser.ParserModel) o2).account = ((java.lang.String) o4);
                block = 105; continue dispatch;
            }
            case 105: { // :cond_b
                // DEX operation 105: const/4 v15, 0x0
                i15 = 0;
                o15 = null;
                // DEX operation 106: const/16 v17, 0x0
                i17 = 0;
                o17 = null;
                block = 107; continue dispatch;
            }
            case 107: { // :goto_4
                // DEX operation 107: invoke-interface {v1}, Ljava/util/List;->size()I
                i11 = ((java.util.List) o1).size();
                // DEX operation 109: move/from16 v18, v3
                i18 = i3;
                // DEX operation 110: const-string v3, "\u8f6c\u8d26"
                o3 = "\u8f6c\u8d26";
                // DEX operation 111: const-string v5, "\u4f59\u989d\u5b9d"
                o5 = "\u4f59\u989d\u5b9d";
                // DEX operation 112: if-ge v15, v11, :cond_17
                if (i15 >= i11) { block = 253; continue dispatch; }
                block = 113; continue dispatch;
            }
            case 113: { // 
                // DEX operation 113: invoke-interface {v1, v15}, Ljava/util/List;->get(I)Ljava/lang/Object;
                o11 = ((java.util.List) o1).get(i15);
                // DEX operation 115: check-cast v11, Ljava/lang/String;
                o11 = ((java.lang.String) o11);
                // DEX operation 116: invoke-interface {v1}, Ljava/util/List;->size()I
                i19 = ((java.util.List) o1).size();
                // DEX operation 118: move/from16 v20, v10
                i20 = i10;
                // DEX operation 119: add-int/lit8 v10, v19, -0x1
                i10 = i19 + (-1);
                // DEX operation 120: if-ge v15, v10, :cond_c
                if (i15 >= i10) { block = 123; continue dispatch; }
                block = 121; continue dispatch;
            }
            case 121: { // 
                // DEX operation 121: move/from16 v19, v18
                i19 = i18;
                // DEX operation 122: goto :goto_5
                block = 124; continue dispatch;
            }
            case 123: { // :cond_c
                // DEX operation 123: const/16 v19, 0x0
                i19 = 0;
                o19 = null;
                block = 124; continue dispatch;
            }
            case 124: { // :goto_5
                // DEX operation 124: const-string v10, "\u8f6c\u8d26\u5907\u6ce8"
                o10 = "\u8f6c\u8d26\u5907\u6ce8";
                // DEX operation 125: invoke-virtual {v10, v11}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z
                i10 = ((java.lang.String) o10).equals(((java.lang.Object) o11)) ? 1 : 0;
                // DEX operation 127: move/from16 v21, v10
                i21 = i10;
                // DEX operation 128: const-string v10, "\u652f\u4ed8\u5b9d\u5c0f\u8377\u5305"
                o10 = "\u652f\u4ed8\u5b9d\u5c0f\u8377\u5305";
                // DEX operation 129: if-eqz v21, :cond_10
                if (i21 == 0) { block = 173; continue dispatch; }
                block = 130; continue dispatch;
            }
            case 130: { // 
                // DEX operation 130: if-eqz v19, :cond_f
                if (i19 == 0) { block = 162; continue dispatch; }
                block = 131; continue dispatch;
            }
            case 131: { // 
                // DEX operation 131: add-int/lit8 v5, v15, 0x1
                i5 = i15 + (1);
                // DEX operation 132: invoke-interface {v1, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;
                o5 = ((java.util.List) o1).get(i5);
                // DEX operation 134: check-cast v5, Ljava/lang/String;
                o5 = ((java.lang.String) o5);
                // DEX operation 135: invoke-virtual {v5, v10}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z
                i10 = ((java.lang.String) o5).contains(((java.lang.CharSequence) o10)) ? 1 : 0;
                // DEX operation 137: if-eqz v10, :cond_d
                if (i10 == 0) { block = 142; continue dispatch; }
                block = 138; continue dispatch;
            }
            case 138: { // 
                // DEX operation 138: iput-object v5, v8, Lcom/cxincx/jz/entity/DetailEntity;->remark:Ljava/lang/String;
                ((com.cxincx.jz.entity.DetailEntity) o8).remark = ((java.lang.String) o5);
                // DEX operation 139: const/4 v3, 0x2
                i3 = 2;
                // DEX operation 140: iput v3, v8, Lcom/cxincx/jz/entity/DetailEntity;->detailType:I
                ((com.cxincx.jz.entity.DetailEntity) o8).detailType = i3;
                // DEX operation 141: goto :goto_6
                block = 151; continue dispatch;
            }
            case 142: { // :cond_d
                // DEX operation 142: invoke-virtual {v3, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z
                i3 = ((java.lang.String) o3).equals(((java.lang.Object) o5)) ? 1 : 0;
                // DEX operation 144: if-nez v3, :cond_e
                if (i3 != 0) { block = 150; continue dispatch; }
                block = 145; continue dispatch;
            }
            case 145: { // 
                // DEX operation 145: const-string v3, "\u8f6c\u8d26-"
                o3 = "\u8f6c\u8d26-";
                // DEX operation 146: invoke-virtual {v3, v5}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;
                o3 = ((java.lang.String) o3).concat(((java.lang.String) o5));
                // DEX operation 148: iput-object v3, v8, Lcom/cxincx/jz/entity/DetailEntity;->remark:Ljava/lang/String;
                ((com.cxincx.jz.entity.DetailEntity) o8).remark = ((java.lang.String) o3);
                // DEX operation 149: goto :goto_6
                block = 151; continue dispatch;
            }
            case 150: { // :cond_e
                // DEX operation 150: move/from16 v17, v18
                i17 = i18;
                block = 151; continue dispatch;
            }
            case 151: { // :goto_6
                // DEX operation 151: move-object/from16 v32, v6
                o32 = o6;
                // DEX operation 152: move-object/from16 v33, v9
                o33 = o9;
                // DEX operation 153: move-object v9, v12
                o9 = o12;
                // DEX operation 154: move/from16 v21, v13
                i21 = i13;
                // DEX operation 155: move-object/from16 v30, v14
                o30 = o14;
                // DEX operation 156: move/from16 v6, v18
                i6 = i18;
                // DEX operation 157: move/from16 v10, v20
                i10 = i20;
                // DEX operation 158: const/4 v3, 0x0
                i3 = 0;
                o3 = null;
                // DEX operation 159: move-object v12, v4
                o12 = o4;
                // DEX operation 160: move-object v4, v7
                o4 = o7;
                // DEX operation 161: goto/16 :goto_3e
                block = 2368; continue dispatch;
            }
            case 162: { // :cond_f
                // DEX operation 162: move-object/from16 v32, v6
                o32 = o6;
                // DEX operation 163: move-object/from16 v33, v9
                o33 = o9;
                // DEX operation 164: move-object v9, v12
                o9 = o12;
                // DEX operation 165: move/from16 v21, v13
                i21 = i13;
                block = 166; continue dispatch;
            }
            case 166: { // :goto_7
                // DEX operation 166: move-object/from16 v30, v14
                o30 = o14;
                // DEX operation 167: move v11, v15
                i11 = i15;
                // DEX operation 168: move/from16 v6, v18
                i6 = i18;
                // DEX operation 169: const/4 v3, 0x0
                i3 = 0;
                o3 = null;
                // DEX operation 170: move-object v12, v4
                o12 = o4;
                // DEX operation 171: move-object v4, v7
                o4 = o7;
                // DEX operation 172: goto/16 :goto_3d
                block = 2366; continue dispatch;
            }
            case 173: { // :cond_10
                // DEX operation 173: move/from16 v21, v13
                i21 = i13;
                // DEX operation 174: const-string v13, "\u6536\u6b3e\u65b9"
                o13 = "\u6536\u6b3e\u65b9";
                // DEX operation 175: invoke-virtual {v13, v11}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z
                i13 = ((java.lang.String) o13).equals(((java.lang.Object) o11)) ? 1 : 0;
                // DEX operation 177: if-eqz v13, :cond_11
                if (i13 == 0) { block = 188; continue dispatch; }
                block = 178; continue dispatch;
            }
            case 178: { // 
                // DEX operation 178: if-eqz v19, :cond_11
                if (i19 == 0) { block = 188; continue dispatch; }
                block = 179; continue dispatch;
            }
            case 179: { // 
                // DEX operation 179: add-int/lit8 v3, v15, 0x1
                i3 = i15 + (1);
                // DEX operation 180: invoke-interface {v1, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;
                o3 = ((java.util.List) o1).get(i3);
                // DEX operation 182: check-cast v3, Ljava/lang/String;
                o3 = ((java.lang.String) o3);
                // DEX operation 183: iput-object v3, v8, Lcom/cxincx/jz/entity/DetailEntity;->remark:Ljava/lang/String;
                ((com.cxincx.jz.entity.DetailEntity) o8).remark = ((java.lang.String) o3);
                // DEX operation 184: move-object/from16 v32, v6
                o32 = o6;
                // DEX operation 185: move-object/from16 v33, v9
                o33 = o9;
                // DEX operation 186: move-object v9, v12
                o9 = o12;
                // DEX operation 187: goto :goto_7
                block = 166; continue dispatch;
            }
            case 188: { // :cond_11
                // DEX operation 188: const-string v13, "\u8fd8\u6b3e\u6210\u529f"
                o13 = "\u8fd8\u6b3e\u6210\u529f";
                // DEX operation 189: invoke-virtual {v13, v11}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z
                i22 = ((java.lang.String) o13).equals(((java.lang.Object) o11)) ? 1 : 0;
                // DEX operation 191: move-object/from16 v23, v12
                o23 = o12;
                // DEX operation 192: const-string v12, "\u94f6\u884c\u5904\u7406\u4e2d"
                o12 = "\u94f6\u884c\u5904\u7406\u4e2d";
                // DEX operation 193: move-object/from16 v24, v7
                o24 = o7;
                // DEX operation 194: const-string v7, "\u4fe1\u7528\u5361\u8fd8\u6b3e"
                o7 = "\u4fe1\u7528\u5361\u8fd8\u6b3e";
                // DEX operation 195: move-object/from16 v25, v10
                o25 = o10;
                // DEX operation 196: const-string v10, "\u8fd8\u6b3e\u4fe1\u7528\u5361"
                o10 = "\u8fd8\u6b3e\u4fe1\u7528\u5361";
                // DEX operation 197: if-nez v22, :cond_13
                if (i22 != 0) { block = 205; continue dispatch; }
                block = 198; continue dispatch;
            }
            case 198: { // 
                // DEX operation 198: invoke-virtual {v12, v11}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z
                i22 = ((java.lang.String) o12).equals(((java.lang.Object) o11)) ? 1 : 0;
                // DEX operation 200: if-eqz v22, :cond_12
                if (i22 == 0) { block = 202; continue dispatch; }
                block = 201; continue dispatch;
            }
            case 201: { // 
                // DEX operation 201: goto :goto_8
                block = 205; continue dispatch;
            }
            case 202: { // :cond_12
                // DEX operation 202: move-object/from16 v26, v6
                o26 = o6;
                // DEX operation 203: move-object/from16 v22, v12
                o22 = o12;
                // DEX operation 204: goto/16 :goto_a
                block = 266; continue dispatch;
            }
            case 205: { // :cond_13, :goto_8
                // DEX operation 205: invoke-static {v10, v1}, Lk0/a;->w(Ljava/lang/String;Ljava/util/List;)Z
                i22 = k0.a.w(((java.lang.String) o10), ((java.util.List) o1)) ? 1 : 0;
                // DEX operation 207: if-eqz v22, :cond_12
                if (i22 == 0) { block = 202; continue dispatch; }
                block = 208; continue dispatch;
            }
            case 208: { // 
                // DEX operation 208: move-object/from16 v22, v12
                o22 = o12;
                // DEX operation 209: const-string v12, "\u5b9e\u4ed8\u91d1\u989d"
                o12 = "\u5b9e\u4ed8\u91d1\u989d";
                // DEX operation 210: invoke-static {v12, v1}, Lk0/a;->w(Ljava/lang/String;Ljava/util/List;)Z
                i26 = k0.a.w(((java.lang.String) o12), ((java.util.List) o1)) ? 1 : 0;
                // DEX operation 212: if-nez v26, :cond_14
                if (i26 != 0) { block = 219; continue dispatch; }
                block = 213; continue dispatch;
            }
            case 213: { // 
                // DEX operation 213: move-object/from16 v26, v6
                o26 = o6;
                // DEX operation 214: const-string v6, "\u8fd8\u6b3e\u91d1\u989d"
                o6 = "\u8fd8\u6b3e\u91d1\u989d";
                // DEX operation 215: invoke-static {v6, v1}, Lk0/a;->w(Ljava/lang/String;Ljava/util/List;)Z
                i6 = k0.a.w(((java.lang.String) o6), ((java.util.List) o1)) ? 1 : 0;
                // DEX operation 217: if-eqz v6, :cond_19
                if (i6 == 0) { block = 266; continue dispatch; }
                block = 218; continue dispatch;
            }
            case 218: { // 
                // DEX operation 218: goto :goto_9
                block = 220; continue dispatch;
            }
            case 219: { // :cond_14
                // DEX operation 219: move-object/from16 v26, v6
                o26 = o6;
                block = 220; continue dispatch;
            }
            case 220: { // :goto_9
                // DEX operation 220: invoke-interface {v1, v12}, Ljava/util/List;->indexOf(Ljava/lang/Object;)I
                i6 = ((java.util.List) o1).indexOf(((java.lang.Object) o12));
                // DEX operation 222: const/4 v11, -0x1
                i11 = -1;
                // DEX operation 223: if-ne v6, v11, :cond_15
                if (i6 != i11) { block = 227; continue dispatch; }
                block = 224; continue dispatch;
            }
            case 224: { // 
                // DEX operation 224: const-string v6, "\u8fd8\u6b3e\u91d1\u989d"
                o6 = "\u8fd8\u6b3e\u91d1\u989d";
                // DEX operation 225: invoke-interface {v1, v6}, Ljava/util/List;->indexOf(Ljava/lang/Object;)I
                i6 = ((java.util.List) o1).indexOf(((java.lang.Object) o6));
                block = 227; continue dispatch;
            }
            case 227: { // :cond_15
                // DEX operation 227: const/4 v11, 0x2
                i11 = 2;
                // DEX operation 228: add-int/2addr v6, v11
                i6 += i11;
                // DEX operation 229: invoke-interface {v1}, Ljava/util/List;->size()I
                i12 = ((java.util.List) o1).size();
                // DEX operation 231: if-ge v6, v12, :cond_18
                if (i6 >= i12) { block = 256; continue dispatch; }
                block = 232; continue dispatch;
            }
            case 232: { // 
                // DEX operation 232: invoke-interface {v1, v6}, Ljava/util/List;->get(I)Ljava/lang/Object;
                o6 = ((java.util.List) o1).get(i6);
                // DEX operation 234: check-cast v6, Ljava/lang/String;
                o6 = ((java.lang.String) o6);
                // DEX operation 235: invoke-static {v6}, La4/e;->t(Ljava/lang/String;)Z
                i12 = com.cxincx.jz.setting.auto.billparser.e.t(((java.lang.String) o6)) ? 1 : 0;
                // DEX operation 237: if-eqz v12, :cond_18
                if (i12 == 0) { block = 256; continue dispatch; }
                block = 238; continue dispatch;
            }
            case 238: { // 
                // DEX operation 238: invoke-virtual {v0, v8, v6}, La4/e;->m(Lcom/cxincx/jz/entity/DetailEntity;Ljava/lang/String;)V
                ((com.cxincx.jz.setting.auto.billparser.e) o0).m(((com.cxincx.jz.entity.DetailEntity) o8), ((java.lang.String) o6));
                // DEX operation 239: iput v11, v8, Lcom/cxincx/jz/entity/DetailEntity;->detailType:I
                ((com.cxincx.jz.entity.DetailEntity) o8).detailType = i11;
                // DEX operation 240: invoke-interface {v1, v10}, Ljava/util/List;->indexOf(Ljava/lang/Object;)I
                i6 = ((java.util.List) o1).indexOf(((java.lang.Object) o10));
                // DEX operation 242: add-int/lit8 v6, v6, 0x1
                i6 = i6 + (1);
                // DEX operation 243: invoke-interface {v1}, Ljava/util/List;->size()I
                i9 = ((java.util.List) o1).size();
                // DEX operation 245: if-ge v6, v9, :cond_16
                if (i6 >= i9) { block = 250; continue dispatch; }
                block = 246; continue dispatch;
            }
            case 246: { // 
                // DEX operation 246: invoke-interface {v1, v6}, Ljava/util/List;->get(I)Ljava/lang/Object;
                o1 = ((java.util.List) o1).get(i6);
                // DEX operation 248: check-cast v1, Ljava/lang/String;
                o1 = ((java.lang.String) o1);
                // DEX operation 249: iput-object v1, v2, Lcom/cxincx/jz/setting/auto/parser/ParserModel;->account2:Ljava/lang/String;
                ((com.cxincx.jz.setting.auto.parser.ParserModel) o2).account2 = ((java.lang.String) o1);
                block = 250; continue dispatch;
            }
            case 250: { // :cond_16
                // DEX operation 250: iget-object v1, v0, La4/a;->c:Ljava/lang/String;
                o1 = ((com.cxincx.jz.setting.auto.billparser.a) o0).c;
                // DEX operation 251: iput-object v1, v2, Lcom/cxincx/jz/setting/auto/parser/ParserModel;->account:Ljava/lang/String;
                ((com.cxincx.jz.setting.auto.parser.ParserModel) o2).account = ((java.lang.String) o1);
                // DEX operation 252: iput-object v7, v2, Lcom/cxincx/jz/setting/auto/parser/ParserModel;->shop:Ljava/lang/String;
                ((com.cxincx.jz.setting.auto.parser.ParserModel) o2).shop = ((java.lang.String) o7);
                block = 253; continue dispatch;
            }
            case 253: { // :cond_17
                // DEX operation 253: move-object v12, v4
                o12 = o4;
                // DEX operation 254: move-object v11, v5
                o11 = o5;
                // DEX operation 255: goto/16 :goto_40
                block = 2380; continue dispatch;
            }
            case 256: { // :cond_18
                // DEX operation 256: move-object v12, v4
                o12 = o4;
                // DEX operation 257: move-object/from16 v33, v9
                o33 = o9;
                // DEX operation 258: move-object/from16 v30, v14
                o30 = o14;
                // DEX operation 259: move v11, v15
                i11 = i15;
                // DEX operation 260: move/from16 v6, v18
                i6 = i18;
                // DEX operation 261: move-object/from16 v9, v23
                o9 = o23;
                // DEX operation 262: move-object/from16 v4, v24
                o4 = o24;
                // DEX operation 263: move-object/from16 v32, v26
                o32 = o26;
                // DEX operation 264: const/4 v3, 0x0
                i3 = 0;
                o3 = null;
                // DEX operation 265: goto/16 :goto_3d
                block = 2366; continue dispatch;
            }
            case 266: { // :cond_19, :goto_a
                // DEX operation 266: const-string v12, ","
                o12 = ",";
                // DEX operation 267: const/16 v27, 0x3
                i27 = 3;
                // DEX operation 268: const-string v6, "\u4ee3\u4ed8\u6210\u529f"
                o6 = "\u4ee3\u4ed8\u6210\u529f";
                // DEX operation 269: move-object/from16 v28, v10
                o28 = o10;
                // DEX operation 270: const-string v10, "\u5143"
                o10 = "\u5143";
                // DEX operation 271: move-object/from16 v29, v7
                o29 = o7;
                // DEX operation 272: const-string v7, "\u00a5"
                o7 = "\u00a5";
                // DEX operation 273: move-object/from16 v30, v14
                o30 = o14;
                // DEX operation 274: const-string v14, "\uffe5"
                o14 = "\uffe5";
                // DEX operation 275: move-object/from16 v31, v5
                o31 = o5;
                // DEX operation 276: const-string v5, ""
                o5 = "";
                // DEX operation 277: move-object/from16 v32, v3
                o32 = o3;
                // DEX operation 278: if-nez v20, :cond_1a
                if (i20 != 0) { block = 291; continue dispatch; }
                block = 279; continue dispatch;
            }
            case 279: { // 
                // DEX operation 279: const-string v3, "\u652f\u4ed8\u6210\u529f"
                o3 = "\u652f\u4ed8\u6210\u529f";
                // DEX operation 280: invoke-virtual {v3, v11}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z
                i3 = ((java.lang.String) o3).equals(((java.lang.Object) o11)) ? 1 : 0;
                // DEX operation 282: if-nez v3, :cond_1b
                if (i3 != 0) { block = 293; continue dispatch; }
                block = 283; continue dispatch;
            }
            case 283: { // 
                // DEX operation 283: invoke-virtual {v6, v11}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z
                i3 = ((java.lang.String) o6).equals(((java.lang.Object) o11)) ? 1 : 0;
                // DEX operation 285: if-nez v3, :cond_1b
                if (i3 != 0) { block = 293; continue dispatch; }
                block = 286; continue dispatch;
            }
            case 286: { // 
                // DEX operation 286: const-string v3, "\u63d0\u73b0\u6210\u529f"
                o3 = "\u63d0\u73b0\u6210\u529f";
                // DEX operation 287: invoke-virtual {v3, v11}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z
                i3 = ((java.lang.String) o3).equals(((java.lang.Object) o11)) ? 1 : 0;
                // DEX operation 289: if-eqz v3, :cond_1a
                if (i3 == 0) { block = 291; continue dispatch; }
                block = 290; continue dispatch;
            }
            case 290: { // 
                // DEX operation 290: goto :goto_b
                block = 293; continue dispatch;
            }
            case 291: { // :cond_1a
                // DEX operation 291: move-object/from16 v33, v4
                o33 = o4;
                // DEX operation 292: goto/16 :goto_f
                block = 425; continue dispatch;
            }
            case 293: { // :cond_1b, :goto_b
                // DEX operation 293: invoke-interface {v1}, Ljava/util/List;->size()I
                i3 = ((java.util.List) o1).size();
                // DEX operation 295: add-int/lit8 v3, v3, -0x3
                i3 = i3 + (-3);
                // DEX operation 296: if-ge v15, v3, :cond_1a
                if (i15 >= i3) { block = 291; continue dispatch; }
                block = 297; continue dispatch;
            }
            case 297: { // 
                // DEX operation 297: add-int/lit8 v3, v15, 0x1
                i3 = i15 + (1);
                // DEX operation 298: invoke-interface {v1, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;
                o13 = ((java.util.List) o1).get(i3);
                // DEX operation 300: check-cast v13, Ljava/lang/String;
                o13 = ((java.lang.String) o13);
                // DEX operation 301: move-object/from16 v33, v4
                o33 = o4;
                // DEX operation 302: const-string v4, "\u9884\u8ba1"
                o4 = "\u9884\u8ba1";
                // DEX operation 303: invoke-virtual {v13, v4}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z
                i4 = ((java.lang.String) o13).startsWith(((java.lang.String) o4)) ? 1 : 0;
                // DEX operation 305: if-eqz v4, :cond_1c
                if (i4 == 0) { block = 307; continue dispatch; }
                block = 306; continue dispatch;
            }
            case 306: { // 
                // DEX operation 306: goto/16 :goto_0
                block = 6; continue dispatch;
            }
            case 307: { // :cond_1c
                // DEX operation 307: invoke-interface {v1, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;
                o4 = ((java.util.List) o1).get(i3);
                // DEX operation 309: check-cast v4, Ljava/lang/String;
                o4 = ((java.lang.String) o4);
                // DEX operation 310: invoke-virtual {v4, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z
                i4 = ((java.lang.String) o4).equals(((java.lang.Object) o7)) ? 1 : 0;
                // DEX operation 312: if-nez v4, :cond_1d
                if (i4 != 0) { block = 319; continue dispatch; }
                block = 313; continue dispatch;
            }
            case 313: { // 
                // DEX operation 313: invoke-interface {v1, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;
                o4 = ((java.util.List) o1).get(i3);
                // DEX operation 315: check-cast v4, Ljava/lang/String;
                o4 = ((java.lang.String) o4);
                // DEX operation 316: invoke-virtual {v4, v14}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z
                i4 = ((java.lang.String) o4).equals(((java.lang.Object) o14)) ? 1 : 0;
                // DEX operation 318: if-eqz v4, :cond_1e
                if (i4 == 0) { block = 320; continue dispatch; }
                block = 319; continue dispatch;
            }
            case 319: { // :cond_1d
                // DEX operation 319: move v15, v3
                i15 = i3;
                block = 320; continue dispatch;
            }
            case 320: { // :cond_1e
                // DEX operation 320: add-int/lit8 v3, v15, 0x1
                i3 = i15 + (1);
                // DEX operation 321: invoke-interface {v1, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;
                o3 = ((java.util.List) o1).get(i3);
                // DEX operation 323: check-cast v3, Ljava/lang/String;
                o3 = ((java.lang.String) o3);
                // DEX operation 324: invoke-virtual {v3, v14, v5}, Ljava/lang/String;->replace(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;
                o3 = ((java.lang.String) o3).replace(((java.lang.CharSequence) o14), ((java.lang.CharSequence) o5));
                // DEX operation 326: invoke-virtual {v3, v7, v5}, Ljava/lang/String;->replace(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;
                o3 = ((java.lang.String) o3).replace(((java.lang.CharSequence) o7), ((java.lang.CharSequence) o5));
                // DEX operation 328: invoke-virtual {v3, v10, v5}, Ljava/lang/String;->replace(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;
                o3 = ((java.lang.String) o3).replace(((java.lang.CharSequence) o10), ((java.lang.CharSequence) o5));
                // DEX operation 330: invoke-virtual {v3, v12, v5}, Ljava/lang/String;->replace(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;
                o3 = ((java.lang.String) o3).replace(((java.lang.CharSequence) o12), ((java.lang.CharSequence) o5));
                // DEX operation 332: invoke-static {v3}, La4/e;->t(Ljava/lang/String;)Z
                i4 = com.cxincx.jz.setting.auto.billparser.e.t(((java.lang.String) o3)) ? 1 : 0;
                // DEX operation 334: if-eqz v4, :cond_1f
                if (i4 == 0) { block = 341; continue dispatch; }
                block = 335; continue dispatch;
            }
            case 335: { // 
                // DEX operation 335: invoke-virtual {v0, v8, v3}, La4/e;->m(Lcom/cxincx/jz/entity/DetailEntity;Ljava/lang/String;)V
                ((com.cxincx.jz.setting.auto.billparser.e) o0).m(((com.cxincx.jz.entity.DetailEntity) o8), ((java.lang.String) o3));
                // DEX operation 336: invoke-virtual {v6, v11}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z
                i4 = ((java.lang.String) o6).equals(((java.lang.Object) o11)) ? 1 : 0;
                // DEX operation 338: if-eqz v4, :cond_1f
                if (i4 == 0) { block = 341; continue dispatch; }
                block = 339; continue dispatch;
            }
            case 339: { // 
                // DEX operation 339: const-string v4, "\u652f\u4ed8\u5b9d\u4ee3\u4ed8"
                o4 = "\u652f\u4ed8\u5b9d\u4ee3\u4ed8";
                // DEX operation 340: iput-object v4, v8, Lcom/cxincx/jz/entity/DetailEntity;->remark:Ljava/lang/String;
                ((com.cxincx.jz.entity.DetailEntity) o8).remark = ((java.lang.String) o4);
                block = 341; continue dispatch;
            }
            case 341: { // :cond_1f
                // DEX operation 341: const-string v4, "\u4f18\u60e0"
                o4 = "\u4f18\u60e0";
                // DEX operation 342: invoke-virtual {v4, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z
                i3 = ((java.lang.String) o4).equals(((java.lang.Object) o3)) ? 1 : 0;
                // DEX operation 344: if-nez v3, :cond_23
                if (i3 != 0) { block = 403; continue dispatch; }
                block = 345; continue dispatch;
            }
            case 345: { // 
                // DEX operation 345: const-string v3, "\u67e5\u770b\u5f80\u6765\u8bb0\u5f55"
                o3 = "\u67e5\u770b\u5f80\u6765\u8bb0\u5f55";
                // DEX operation 346: invoke-static {v3, v1}, Lk0/a;->w(Ljava/lang/String;Ljava/util/List;)Z
                i3 = k0.a.w(((java.lang.String) o3), ((java.util.List) o1)) ? 1 : 0;
                // DEX operation 348: if-nez v3, :cond_23
                if (i3 != 0) { block = 403; continue dispatch; }
                block = 349; continue dispatch;
            }
            case 349: { // 
                // DEX operation 349: add-int/lit8 v3, v15, 0x2
                i3 = i15 + (2);
                // DEX operation 350: invoke-interface {v1, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;
                o3 = ((java.util.List) o1).get(i3);
                // DEX operation 352: check-cast v3, Ljava/lang/String;
                o3 = ((java.lang.String) o3);
                // DEX operation 353: invoke-virtual {v3, v14, v5}, Ljava/lang/String;->replace(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;
                o3 = ((java.lang.String) o3).replace(((java.lang.CharSequence) o14), ((java.lang.CharSequence) o5));
                // DEX operation 355: invoke-virtual {v3, v7, v5}, Ljava/lang/String;->replace(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;
                o3 = ((java.lang.String) o3).replace(((java.lang.CharSequence) o7), ((java.lang.CharSequence) o5));
                // DEX operation 357: invoke-virtual {v3, v10, v5}, Ljava/lang/String;->replace(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;
                o3 = ((java.lang.String) o3).replace(((java.lang.CharSequence) o10), ((java.lang.CharSequence) o5));
                // DEX operation 359: invoke-virtual {v3, v12, v5}, Ljava/lang/String;->replace(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;
                o3 = ((java.lang.String) o3).replace(((java.lang.CharSequence) o12), ((java.lang.CharSequence) o5));
                // DEX operation 361: iget-boolean v4, v0, La4/e;->a:Z
                i4 = ((com.cxincx.jz.setting.auto.billparser.e) o0).f38a ? 1 : 0;
                // DEX operation 362: if-nez v4, :cond_20
                if (i4 != 0) { block = 368; continue dispatch; }
                block = 363; continue dispatch;
            }
            case 363: { // 
                // DEX operation 363: invoke-static {v3}, La4/e;->t(Ljava/lang/String;)Z
                i4 = com.cxincx.jz.setting.auto.billparser.e.t(((java.lang.String) o3)) ? 1 : 0;
                // DEX operation 365: if-eqz v4, :cond_20
                if (i4 == 0) { block = 368; continue dispatch; }
                block = 366; continue dispatch;
            }
            case 366: { // 
                // DEX operation 366: invoke-virtual {v0, v8, v3}, La4/e;->m(Lcom/cxincx/jz/entity/DetailEntity;Ljava/lang/String;)V
                ((com.cxincx.jz.setting.auto.billparser.e) o0).m(((com.cxincx.jz.entity.DetailEntity) o8), ((java.lang.String) o3));
                // DEX operation 367: goto :goto_d
                block = 403; continue dispatch;
            }
            case 368: { // :cond_20
                // DEX operation 368: const-string v4, "\u65b9\u5f0f"
                o4 = "\u65b9\u5f0f";
                // DEX operation 369: invoke-virtual {v3, v4}, Ljava/lang/String;->endsWith(Ljava/lang/String;)Z
                i4 = ((java.lang.String) o3).endsWith(((java.lang.String) o4)) ? 1 : 0;
                // DEX operation 371: if-nez v4, :cond_23
                if (i4 != 0) { block = 403; continue dispatch; }
                block = 372; continue dispatch;
            }
            case 372: { // 
                // DEX operation 372: const-string v4, "\u91d1\u989d"
                o4 = "\u91d1\u989d";
                // DEX operation 373: invoke-virtual {v3, v4}, Ljava/lang/String;->endsWith(Ljava/lang/String;)Z
                i4 = ((java.lang.String) o3).endsWith(((java.lang.String) o4)) ? 1 : 0;
                // DEX operation 375: if-nez v4, :cond_23
                if (i4 != 0) { block = 403; continue dispatch; }
                block = 376; continue dispatch;
            }
            case 376: { // 
                // DEX operation 376: add-int/lit8 v4, v15, 0x3
                i4 = i15 + (3);
                block = 377; continue dispatch;
            }
            case 377: { // :goto_c
                // DEX operation 377: invoke-interface {v1}, Ljava/util/List;->size()I
                i5 = ((java.util.List) o1).size();
                // DEX operation 379: if-ge v4, v5, :cond_22
                if (i4 >= i5) { block = 402; continue dispatch; }
                block = 380; continue dispatch;
            }
            case 380: { // 
                // DEX operation 380: invoke-interface {v1, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;
                o5 = ((java.util.List) o1).get(i4);
                // DEX operation 382: check-cast v5, Ljava/lang/String;
                o5 = ((java.lang.String) o5);
                // DEX operation 383: invoke-virtual {v5, v14}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z
                i5 = ((java.lang.String) o5).startsWith(((java.lang.String) o14)) ? 1 : 0;
                // DEX operation 385: if-eqz v5, :cond_21
                if (i5 == 0) { block = 400; continue dispatch; }
                block = 386; continue dispatch;
            }
            case 386: { // 
                // DEX operation 386: add-int/lit8 v4, v4, -0x1
                i4 = i4 + (-1);
                // DEX operation 387: invoke-interface {v1, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;
                o3 = ((java.util.List) o1).get(i4);
                // DEX operation 389: check-cast v3, Ljava/lang/String;
                o3 = ((java.lang.String) o3);
                // DEX operation 390: const-string v4, "\u65b9\u5f0f"
                o4 = "\u65b9\u5f0f";
                // DEX operation 391: invoke-virtual {v3, v4}, Ljava/lang/String;->endsWith(Ljava/lang/String;)Z
                i4 = ((java.lang.String) o3).endsWith(((java.lang.String) o4)) ? 1 : 0;
                // DEX operation 393: if-nez v4, :cond_23
                if (i4 != 0) { block = 403; continue dispatch; }
                block = 394; continue dispatch;
            }
            case 394: { // 
                // DEX operation 394: const-string v4, "\u91d1\u989d"
                o4 = "\u91d1\u989d";
                // DEX operation 395: invoke-virtual {v3, v4}, Ljava/lang/String;->endsWith(Ljava/lang/String;)Z
                i4 = ((java.lang.String) o3).endsWith(((java.lang.String) o4)) ? 1 : 0;
                // DEX operation 397: if-nez v4, :cond_23
                if (i4 != 0) { block = 403; continue dispatch; }
                block = 398; continue dispatch;
            }
            case 398: { // 
                // DEX operation 398: iput-object v3, v8, Lcom/cxincx/jz/entity/DetailEntity;->remark:Ljava/lang/String;
                ((com.cxincx.jz.entity.DetailEntity) o8).remark = ((java.lang.String) o3);
                // DEX operation 399: goto :goto_d
                block = 403; continue dispatch;
            }
            case 400: { // :cond_21
                // DEX operation 400: add-int/lit8 v4, v4, 0x1
                i4 = i4 + (1);
                // DEX operation 401: goto :goto_c
                block = 377; continue dispatch;
            }
            case 402: { // :cond_22
                // DEX operation 402: iput-object v3, v8, Lcom/cxincx/jz/entity/DetailEntity;->remark:Ljava/lang/String;
                ((com.cxincx.jz.entity.DetailEntity) o8).remark = ((java.lang.String) o3);
                block = 403; continue dispatch;
            }
            case 403: { // :cond_23, :goto_d
                // DEX operation 403: iget-boolean v3, v0, La4/e;->a:Z
                i3 = ((com.cxincx.jz.setting.auto.billparser.e) o0).f38a ? 1 : 0;
                // DEX operation 404: if-nez v3, :cond_24
                if (i3 != 0) { block = 416; continue dispatch; }
                block = 405; continue dispatch;
            }
            case 405: { // 
                // DEX operation 405: if-lez v15, :cond_24
                if (i15 <= 0) { block = 416; continue dispatch; }
                block = 406; continue dispatch;
            }
            case 406: { // 
                // DEX operation 406: add-int/lit8 v3, v15, -0x1
                i3 = i15 + (-1);
                // DEX operation 407: invoke-interface {v1, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;
                o3 = ((java.util.List) o1).get(i3);
                // DEX operation 409: check-cast v3, Ljava/lang/String;
                o3 = ((java.lang.String) o3);
                // DEX operation 410: invoke-virtual {v3, v10}, Ljava/lang/String;->endsWith(Ljava/lang/String;)Z
                i3 = ((java.lang.String) o3).endsWith(((java.lang.String) o10)) ? 1 : 0;
                // DEX operation 412: if-eqz v3, :cond_24
                if (i3 == 0) { block = 416; continue dispatch; }
                block = 413; continue dispatch;
            }
            case 413: { // 
                // DEX operation 413: add-int/lit8 v15, v15, -0x1
                i15 = i15 + (-1);
                // DEX operation 414: move/from16 v10, v18
                i10 = i18;
                // DEX operation 415: goto :goto_e
                block = 417; continue dispatch;
            }
            case 416: { // :cond_24
                // DEX operation 416: move/from16 v10, v20
                i10 = i20;
                block = 417; continue dispatch;
            }
            case 417: { // :goto_e
                // DEX operation 417: move/from16 v6, v18
                i6 = i18;
                // DEX operation 418: move-object/from16 v4, v24
                o4 = o24;
                // DEX operation 419: move-object/from16 v32, v26
                o32 = o26;
                // DEX operation 420: move-object/from16 v12, v33
                o12 = o33;
                // DEX operation 421: const/4 v3, 0x0
                i3 = 0;
                o3 = null;
                // DEX operation 422: move-object/from16 v33, v9
                o33 = o9;
                // DEX operation 423: move-object/from16 v9, v23
                o9 = o23;
                // DEX operation 424: goto/16 :goto_3e
                block = 2368; continue dispatch;
            }
            case 425: { // :goto_f
                // DEX operation 425: const-string v3, "\u7b49\u5f85\u4ed8\u6b3e"
                o3 = "\u7b49\u5f85\u4ed8\u6b3e";
                // DEX operation 426: invoke-virtual {v3, v11}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z
                i3 = ((java.lang.String) o3).equals(((java.lang.Object) o11)) ? 1 : 0;
                // DEX operation 428: if-nez v3, :cond_ab
                if (i3 != 0) { block = 2379; continue dispatch; }
                block = 429; continue dispatch;
            }
            case 429: { // 
                // DEX operation 429: const-string v3, "\u4ea4\u6613\u5173\u95ed"
                o3 = "\u4ea4\u6613\u5173\u95ed";
                // DEX operation 430: invoke-virtual {v3, v11}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z
                i3 = ((java.lang.String) o3).equals(((java.lang.Object) o11)) ? 1 : 0;
                // DEX operation 432: if-eqz v3, :cond_25
                if (i3 == 0) { block = 434; continue dispatch; }
                block = 433; continue dispatch;
            }
            case 433: { // 
                // DEX operation 433: goto/16 :goto_3f
                block = 2379; continue dispatch;
            }
            case 434: { // :cond_25
                // DEX operation 434: iget-boolean v3, v0, La4/e;->a:Z
                i3 = ((com.cxincx.jz.setting.auto.billparser.e) o0).f38a ? 1 : 0;
                // DEX operation 435: const-string v4, "\u652f\u4ed8\u5b9d\u6536\u6b3e"
                o4 = "\u652f\u4ed8\u5b9d\u6536\u6b3e";
                // DEX operation 436: move/from16 v34, v3
                i34 = i3;
                // DEX operation 437: const-string v3, "+"
                o3 = "+";
                // DEX operation 438: if-nez v34, :cond_37
                if (i34 != 0) { block = 749; continue dispatch; }
                block = 439; continue dispatch;
            }
            case 439: { // 
                // DEX operation 439: move-object/from16 v34, v12
                o34 = o12;
                // DEX operation 440: const-string v12, "\u4ea4\u6613\u6210\u529f"
                o12 = "\u4ea4\u6613\u6210\u529f";
                // DEX operation 441: invoke-virtual {v12, v11}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z
                i12 = ((java.lang.String) o12).equals(((java.lang.Object) o11)) ? 1 : 0;
                // DEX operation 443: if-nez v12, :cond_28
                if (i12 != 0) { block = 571; continue dispatch; }
                block = 444; continue dispatch;
            }
            case 444: { // 
                // DEX operation 444: const-string v12, "\u652f\u4ed8\u6210\u529f"
                o12 = "\u652f\u4ed8\u6210\u529f";
                // DEX operation 445: invoke-virtual {v12, v11}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z
                i12 = ((java.lang.String) o12).equals(((java.lang.Object) o11)) ? 1 : 0;
                // DEX operation 447: if-nez v12, :cond_28
                if (i12 != 0) { block = 571; continue dispatch; }
                block = 448; continue dispatch;
            }
            case 448: { // 
                // DEX operation 448: const-string v12, "\u514d\u5bc6\u652f\u4ed8\u6210\u529f"
                o12 = "\u514d\u5bc6\u652f\u4ed8\u6210\u529f";
                // DEX operation 449: invoke-virtual {v12, v11}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z
                i12 = ((java.lang.String) o12).equals(((java.lang.Object) o11)) ? 1 : 0;
                // DEX operation 451: if-nez v12, :cond_28
                if (i12 != 0) { block = 571; continue dispatch; }
                block = 452; continue dispatch;
            }
            case 452: { // 
                // DEX operation 452: const-string v12, "\u81ea\u52a8\u7eed\u8d39\u6210\u529f"
                o12 = "\u81ea\u52a8\u7eed\u8d39\u6210\u529f";
                // DEX operation 453: invoke-virtual {v12, v11}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z
                i12 = ((java.lang.String) o12).equals(((java.lang.Object) o11)) ? 1 : 0;
                // DEX operation 455: if-nez v12, :cond_28
                if (i12 != 0) { block = 571; continue dispatch; }
                block = 456; continue dispatch;
            }
            case 456: { // 
                // DEX operation 456: const-string v12, "\u4ea4\u6613\u6210\u529f(\u4eb2\u60c5\u5361\u4ed8\u6b3e\u6210\u529f)"
                o12 = "\u4ea4\u6613\u6210\u529f(\u4eb2\u60c5\u5361\u4ed8\u6b3e\u6210\u529f)";
                // DEX operation 457: invoke-virtual {v12, v11}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z
                i12 = ((java.lang.String) o12).equals(((java.lang.Object) o11)) ? 1 : 0;
                // DEX operation 459: if-nez v12, :cond_28
                if (i12 != 0) { block = 571; continue dispatch; }
                block = 460; continue dispatch;
            }
            case 460: { // 
                // DEX operation 460: const-string v12, "\u6709\u9000\u6b3e"
                o12 = "\u6709\u9000\u6b3e";
                // DEX operation 461: invoke-virtual {v12, v11}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z
                i12 = ((java.lang.String) o12).equals(((java.lang.Object) o11)) ? 1 : 0;
                // DEX operation 463: if-nez v12, :cond_28
                if (i12 != 0) { block = 571; continue dispatch; }
                block = 464; continue dispatch;
            }
            case 464: { // 
                // DEX operation 464: const-string v12, "\u653e\u6b3e\u6210\u529f"
                o12 = "\u653e\u6b3e\u6210\u529f";
                // DEX operation 465: invoke-virtual {v12, v11}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z
                i12 = ((java.lang.String) o12).equals(((java.lang.Object) o11)) ? 1 : 0;
                // DEX operation 467: if-nez v12, :cond_28
                if (i12 != 0) { block = 571; continue dispatch; }
                block = 468; continue dispatch;
            }
            case 468: { // 
                // DEX operation 468: const-string v12, "\u81ea\u52a8\u6263\u6b3e\u6210\u529f"
                o12 = "\u81ea\u52a8\u6263\u6b3e\u6210\u529f";
                // DEX operation 469: invoke-virtual {v12, v11}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z
                i12 = ((java.lang.String) o12).equals(((java.lang.Object) o11)) ? 1 : 0;
                // DEX operation 471: if-nez v12, :cond_28
                if (i12 != 0) { block = 571; continue dispatch; }
                block = 472; continue dispatch;
            }
            case 472: { // 
                // DEX operation 472: const-string v12, "\u5df2\u5168\u989d\u9000\u6b3e"
                o12 = "\u5df2\u5168\u989d\u9000\u6b3e";
                // DEX operation 473: invoke-virtual {v12, v11}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z
                i12 = ((java.lang.String) o12).equals(((java.lang.Object) o11)) ? 1 : 0;
                // DEX operation 475: if-nez v12, :cond_28
                if (i12 != 0) { block = 571; continue dispatch; }
                block = 476; continue dispatch;
            }
            case 476: { // 
                // DEX operation 476: const-string v12, "\u9000\u6b3e\u6210\u529f"
                o12 = "\u9000\u6b3e\u6210\u529f";
                // DEX operation 477: invoke-virtual {v12, v11}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z
                i12 = ((java.lang.String) o12).equals(((java.lang.Object) o11)) ? 1 : 0;
                // DEX operation 479: if-nez v12, :cond_28
                if (i12 != 0) { block = 571; continue dispatch; }
                block = 480; continue dispatch;
            }
            case 480: { // 
                // DEX operation 480: const-string v12, "\u5df2\u9000\u6b3e(\uffe5"
                o12 = "\u5df2\u9000\u6b3e(\uffe5";
                // DEX operation 481: invoke-virtual {v11, v12}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z
                i12 = ((java.lang.String) o11).startsWith(((java.lang.String) o12)) ? 1 : 0;
                // DEX operation 483: if-nez v12, :cond_28
                if (i12 != 0) { block = 571; continue dispatch; }
                block = 484; continue dispatch;
            }
            case 484: { // 
                // DEX operation 484: invoke-virtual {v13, v11}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z
                i12 = ((java.lang.String) o13).equals(((java.lang.Object) o11)) ? 1 : 0;
                // DEX operation 486: if-nez v12, :cond_28
                if (i12 != 0) { block = 571; continue dispatch; }
                block = 487; continue dispatch;
            }
            case 487: { // 
                // DEX operation 487: const-string v12, "\u4eb2\u60c5\u5361\u4ed8\u6b3e\u6210\u529f"
                o12 = "\u4eb2\u60c5\u5361\u4ed8\u6b3e\u6210\u529f";
                // DEX operation 488: invoke-virtual {v12, v11}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z
                i12 = ((java.lang.String) o12).equals(((java.lang.Object) o11)) ? 1 : 0;
                // DEX operation 490: if-nez v12, :cond_28
                if (i12 != 0) { block = 571; continue dispatch; }
                block = 491; continue dispatch;
            }
            case 491: { // 
                // DEX operation 491: const-string v12, "\u7b49\u5f85\u5bf9\u65b9\u53d1\u8d27"
                o12 = "\u7b49\u5f85\u5bf9\u65b9\u53d1\u8d27";
                // DEX operation 492: invoke-virtual {v12, v11}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z
                i12 = ((java.lang.String) o12).equals(((java.lang.Object) o11)) ? 1 : 0;
                // DEX operation 494: if-nez v12, :cond_28
                if (i12 != 0) { block = 571; continue dispatch; }
                block = 495; continue dispatch;
            }
            case 495: { // 
                // DEX operation 495: const-string v12, "\u7b49\u5f85\u786e\u8ba4\u6536\u8d27"
                o12 = "\u7b49\u5f85\u786e\u8ba4\u6536\u8d27";
                // DEX operation 496: invoke-virtual {v12, v11}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z
                i12 = ((java.lang.String) o12).equals(((java.lang.Object) o11)) ? 1 : 0;
                // DEX operation 498: if-nez v12, :cond_28
                if (i12 != 0) { block = 571; continue dispatch; }
                block = 499; continue dispatch;
            }
            case 499: { // 
                // DEX operation 499: const-string v12, "\u7b49\u5f85\u5bf9\u65b9\u786e\u8ba4\u6536\u8d27"
                o12 = "\u7b49\u5f85\u5bf9\u65b9\u786e\u8ba4\u6536\u8d27";
                // DEX operation 500: invoke-virtual {v12, v11}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z
                i12 = ((java.lang.String) o12).equals(((java.lang.Object) o11)) ? 1 : 0;
                // DEX operation 502: if-nez v12, :cond_28
                if (i12 != 0) { block = 571; continue dispatch; }
                block = 503; continue dispatch;
            }
            case 503: { // 
                // DEX operation 503: const-string v12, "\u7f34\u8d39\u4e2d"
                o12 = "\u7f34\u8d39\u4e2d";
                // DEX operation 504: invoke-virtual {v12, v11}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z
                i12 = ((java.lang.String) o12).equals(((java.lang.Object) o11)) ? 1 : 0;
                // DEX operation 506: if-nez v12, :cond_28
                if (i12 != 0) { block = 571; continue dispatch; }
                block = 507; continue dispatch;
            }
            case 507: { // 
                // DEX operation 507: const-string v12, "\u51bb\u7ed3\u6210\u529f"
                o12 = "\u51bb\u7ed3\u6210\u529f";
                // DEX operation 508: invoke-virtual {v12, v11}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z
                i12 = ((java.lang.String) o12).equals(((java.lang.Object) o11)) ? 1 : 0;
                // DEX operation 510: if-nez v12, :cond_28
                if (i12 != 0) { block = 571; continue dispatch; }
                block = 511; continue dispatch;
            }
            case 511: { // 
                // DEX operation 511: const-string v12, "\u5145\u503c\u6210\u529f"
                o12 = "\u5145\u503c\u6210\u529f";
                // DEX operation 512: invoke-virtual {v12, v11}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z
                i12 = ((java.lang.String) o12).equals(((java.lang.Object) o11)) ? 1 : 0;
                // DEX operation 514: if-nez v12, :cond_28
                if (i12 != 0) { block = 571; continue dispatch; }
                block = 515; continue dispatch;
            }
            case 515: { // 
                // DEX operation 515: const-string v12, "\u8d54\u4ed8\u6210\u529f"
                o12 = "\u8d54\u4ed8\u6210\u529f";
                // DEX operation 516: invoke-virtual {v12, v11}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z
                i12 = ((java.lang.String) o12).equals(((java.lang.Object) o11)) ? 1 : 0;
                // DEX operation 518: if-nez v12, :cond_28
                if (i12 != 0) { block = 571; continue dispatch; }
                block = 519; continue dispatch;
            }
            case 519: { // 
                // DEX operation 519: const-string v12, "\u9886\u53d6\u4e2d"
                o12 = "\u9886\u53d6\u4e2d";
                // DEX operation 520: invoke-virtual {v12, v11}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z
                i12 = ((java.lang.String) o12).equals(((java.lang.Object) o11)) ? 1 : 0;
                // DEX operation 522: if-nez v12, :cond_28
                if (i12 != 0) { block = 571; continue dispatch; }
                block = 523; continue dispatch;
            }
            case 523: { // 
                // DEX operation 523: const-string v12, "\u6536\u6b3e\u6210\u529f"
                o12 = "\u6536\u6b3e\u6210\u529f";
                // DEX operation 524: invoke-virtual {v12, v11}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z
                i12 = ((java.lang.String) o12).equals(((java.lang.Object) o11)) ? 1 : 0;
                // DEX operation 526: if-nez v12, :cond_28
                if (i12 != 0) { block = 571; continue dispatch; }
                block = 527; continue dispatch;
            }
            case 527: { // 
                // DEX operation 527: const-string v12, "\u63d0\u73b0\u6210\u529f"
                o12 = "\u63d0\u73b0\u6210\u529f";
                // DEX operation 528: invoke-virtual {v12, v11}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z
                i12 = ((java.lang.String) o12).equals(((java.lang.Object) o11)) ? 1 : 0;
                // DEX operation 530: if-nez v12, :cond_28
                if (i12 != 0) { block = 571; continue dispatch; }
                block = 531; continue dispatch;
            }
            case 531: { // 
                // DEX operation 531: invoke-virtual {v6, v11}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z
                i12 = ((java.lang.String) o6).equals(((java.lang.Object) o11)) ? 1 : 0;
                // DEX operation 533: if-nez v12, :cond_28
                if (i12 != 0) { block = 571; continue dispatch; }
                block = 534; continue dispatch;
            }
            case 534: { // 
                // DEX operation 534: const-string v12, "\u7b49\u5f85\u53d1\u8d27"
                o12 = "\u7b49\u5f85\u53d1\u8d27";
                // DEX operation 535: invoke-virtual {v12, v11}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z
                i12 = ((java.lang.String) o12).equals(((java.lang.Object) o11)) ? 1 : 0;
                // DEX operation 537: if-nez v12, :cond_28
                if (i12 != 0) { block = 571; continue dispatch; }
                block = 538; continue dispatch;
            }
            case 538: { // 
                // DEX operation 538: const-string v12, "\u8f6c\u8d26\u6210\u529f"
                o12 = "\u8f6c\u8d26\u6210\u529f";
                // DEX operation 539: invoke-virtual {v12, v11}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z
                i12 = ((java.lang.String) o12).equals(((java.lang.Object) o11)) ? 1 : 0;
                // DEX operation 541: if-nez v12, :cond_28
                if (i12 != 0) { block = 571; continue dispatch; }
                block = 542; continue dispatch;
            }
            case 542: { // 
                // DEX operation 542: const-string v12, "\u5df2\u6536\u9f50"
                o12 = "\u5df2\u6536\u9f50";
                // DEX operation 543: invoke-virtual {v12, v11}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z
                i12 = ((java.lang.String) o12).equals(((java.lang.Object) o11)) ? 1 : 0;
                // DEX operation 545: if-nez v12, :cond_28
                if (i12 != 0) { block = 571; continue dispatch; }
                block = 546; continue dispatch;
            }
            case 546: { // 
                // DEX operation 546: const-string v12, "\u5df2\u5173\u95ed\uff0c\u672a\u6536\u9f50"
                o12 = "\u5df2\u5173\u95ed\uff0c\u672a\u6536\u9f50";
                // DEX operation 547: invoke-virtual {v12, v11}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z
                i12 = ((java.lang.String) o12).equals(((java.lang.Object) o11)) ? 1 : 0;
                // DEX operation 549: if-nez v12, :cond_28
                if (i12 != 0) { block = 571; continue dispatch; }
                block = 550; continue dispatch;
            }
            case 550: { // 
                // DEX operation 550: const-string v12, "\u8f6c\u5165\u6210\u529f"
                o12 = "\u8f6c\u5165\u6210\u529f";
                // DEX operation 551: invoke-virtual {v11, v12}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z
                i12 = ((java.lang.String) o11).contains(((java.lang.CharSequence) o12)) ? 1 : 0;
                // DEX operation 553: if-nez v12, :cond_28
                if (i12 != 0) { block = 571; continue dispatch; }
                block = 554; continue dispatch;
            }
            case 554: { // 
                // DEX operation 554: const-string v12, "\u8f6c\u51fa\u6210\u529f"
                o12 = "\u8f6c\u51fa\u6210\u529f";
                // DEX operation 555: invoke-virtual {v11, v12}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z
                i12 = ((java.lang.String) o11).contains(((java.lang.CharSequence) o12)) ? 1 : 0;
                // DEX operation 557: if-nez v12, :cond_28
                if (i12 != 0) { block = 571; continue dispatch; }
                block = 558; continue dispatch;
            }
            case 558: { // 
                // DEX operation 558: const-string v12, "\u4ed8\u6b3e\u6210\u529f"
                o12 = "\u4ed8\u6b3e\u6210\u529f";
                // DEX operation 559: invoke-virtual {v11, v12}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z
                i12 = ((java.lang.String) o11).contains(((java.lang.CharSequence) o12)) ? 1 : 0;
                // DEX operation 561: if-eqz v12, :cond_26
                if (i12 == 0) { block = 565; continue dispatch; }
                block = 562; continue dispatch;
            }
            case 562: { // 
                // DEX operation 562: invoke-static {v9, v1}, Lk0/a;->w(Ljava/lang/String;Ljava/util/List;)Z
                i12 = k0.a.w(((java.lang.String) o9), ((java.util.List) o1)) ? 1 : 0;
                // DEX operation 564: if-nez v12, :cond_28
                if (i12 != 0) { block = 571; continue dispatch; }
                block = 565; continue dispatch;
            }
            case 565: { // :cond_26
                // DEX operation 565: invoke-static {v11}, La4/a;->y(Ljava/lang/String;)Z
                i12 = com.cxincx.jz.setting.auto.billparser.a.y(((java.lang.String) o11)) ? 1 : 0;
                // DEX operation 567: if-eqz v12, :cond_27
                if (i12 == 0) { block = 569; continue dispatch; }
                block = 568; continue dispatch;
            }
            case 568: { // 
                // DEX operation 568: goto :goto_11
                block = 571; continue dispatch;
            }
            case 569: { // :cond_27, :goto_10
                // DEX operation 569: move-object/from16 v12, v33
                o12 = o33;
                // DEX operation 570: goto/16 :goto_18
                block = 751; continue dispatch;
            }
            case 571: { // :cond_28, :goto_11
                // DEX operation 571: if-lez v15, :cond_27
                if (i15 <= 0) { block = 569; continue dispatch; }
                block = 572; continue dispatch;
            }
            case 572: { // 
                // DEX operation 572: add-int/lit8 v5, v15, -0x1
                i5 = i15 + (-1);
                // DEX operation 573: const-string v6, "\u652f\u51faNaN\u5143"
                o6 = "\u652f\u51faNaN\u5143";
                // DEX operation 574: invoke-interface {v1, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;
                o7 = ((java.util.List) o1).get(i5);
                // DEX operation 576: invoke-virtual {v6, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z
                i6 = ((java.lang.String) o6).equals(((java.lang.Object) o7)) ? 1 : 0;
                // DEX operation 578: if-eqz v6, :cond_29
                if (i6 == 0) { block = 583; continue dispatch; }
                block = 579; continue dispatch;
            }
            case 579: { // 
                // DEX operation 579: const-string v6, "\u8d26\u5355\u91d1\u989d\u7684\u65e0\u969c\u788d\u6570\u636e\u5f02\u5e38\uff0c\u9700\u7b49\u5f85\u652f\u4ed8\u5b9d\u65b9\u4fee\u590d\uff0c\u8bf7\u60a8\u5148\u624b\u52a8\u8f93\u5165\u4e00\u4e0b\u54e6~"
                o6 = "\u8d26\u5355\u91d1\u989d\u7684\u65e0\u969c\u788d\u6570\u636e\u5f02\u5e38\uff0c\u9700\u7b49\u5f85\u652f\u4ed8\u5b9d\u65b9\u4fee\u590d\uff0c\u8bf7\u60a8\u5148\u624b\u52a8\u8f93\u5165\u4e00\u4e0b\u54e6~";
                // DEX operation 580: iput-object v6, v2, Lcom/cxincx/jz/setting/auto/parser/ParserModel;->error:Ljava/lang/String;
                ((com.cxincx.jz.setting.auto.parser.ParserModel) o2).error = ((java.lang.String) o6);
                // DEX operation 581: const-string v6, "0.00"
                o6 = "0.00";
                // DEX operation 582: goto :goto_12
                block = 588; continue dispatch;
            }
            case 583: { // :cond_29
                // DEX operation 583: invoke-interface {v1, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;
                o6 = ((java.util.List) o1).get(i5);
                // DEX operation 585: check-cast v6, Ljava/lang/String;
                o6 = ((java.lang.String) o6);
                // DEX operation 586: invoke-static {v6}, Lq2/d;->i(Ljava/lang/String;)Ljava/lang/String;
                o6 = com.cxincx.jz.core.util.d.i(((java.lang.String) o6));
                block = 588; continue dispatch;
            }
            case 588: { // :goto_12
                // DEX operation 588: invoke-static {v6}, La4/e;->t(Ljava/lang/String;)Z
                i7 = com.cxincx.jz.setting.auto.billparser.e.t(((java.lang.String) o6)) ? 1 : 0;
                // DEX operation 590: if-eqz v7, :cond_2f
                if (i7 == 0) { block = 657; continue dispatch; }
                block = 591; continue dispatch;
            }
            case 591: { // 
                // DEX operation 591: invoke-virtual {v0, v8, v6}, La4/e;->m(Lcom/cxincx/jz/entity/DetailEntity;Ljava/lang/String;)V
                ((com.cxincx.jz.setting.auto.billparser.e) o0).m(((com.cxincx.jz.entity.DetailEntity) o8), ((java.lang.String) o6));
                // DEX operation 592: invoke-virtual {v13, v11}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z
                i6 = ((java.lang.String) o13).equals(((java.lang.Object) o11)) ? 1 : 0;
                // DEX operation 594: if-eqz v6, :cond_2e
                if (i6 == 0) { block = 641; continue dispatch; }
                block = 595; continue dispatch;
            }
            case 595: { // 
                // DEX operation 595: move/from16 v6, v18
                i6 = i18;
                // DEX operation 596: if-le v15, v6, :cond_2e
                if (i15 <= i6) { block = 641; continue dispatch; }
                block = 597; continue dispatch;
            }
            case 597: { // 
                // DEX operation 597: add-int/lit8 v3, v15, -0x2
                i3 = i15 + (-2);
                // DEX operation 598: invoke-interface {v1, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;
                o3 = ((java.util.List) o1).get(i3);
                // DEX operation 600: check-cast v3, Ljava/lang/String;
                o3 = ((java.lang.String) o3);
                // DEX operation 601: iput-object v3, v2, Lcom/cxincx/jz/setting/auto/parser/ParserModel;->account2:Ljava/lang/String;
                ((com.cxincx.jz.setting.auto.parser.ParserModel) o2).account2 = ((java.lang.String) o3);
                // DEX operation 602: const-string v4, "\u5907\u7528\u91d1"
                o4 = "\u5907\u7528\u91d1";
                // DEX operation 603: invoke-virtual {v4, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z
                i3 = ((java.lang.String) o4).equals(((java.lang.Object) o3)) ? 1 : 0;
                // DEX operation 605: if-eqz v3, :cond_2d
                if (i3 == 0) { block = 635; continue dispatch; }
                block = 606; continue dispatch;
            }
            case 606: { // 
                // DEX operation 606: move-object/from16 v12, v33
                o12 = o33;
                // DEX operation 607: iput-object v12, v2, Lcom/cxincx/jz/setting/auto/parser/ParserModel;->account:Ljava/lang/String;
                ((com.cxincx.jz.setting.auto.parser.ParserModel) o2).account = ((java.lang.String) o12);
                // DEX operation 608: move/from16 v3, v27
                i3 = i27;
                // DEX operation 609: iput v3, v8, Lcom/cxincx/jz/entity/DetailEntity;->detailType:I
                ((com.cxincx.jz.entity.DetailEntity) o8).detailType = i3;
                // DEX operation 610: invoke-virtual {v8}, Lcom/cxincx/jz/entity/DetailEntity;->h()D
                d3 = ((com.cxincx.jz.entity.DetailEntity) o8).h();
                // DEX operation 612: const-wide v5, 0x407f400000000000L
                d5 = 500.0d;
                // DEX operation 613: cmpl-double v3, v3, v5
                i3 = (Double.isNaN(d3) || Double.isNaN(d5)) ? -1 : (d3 > d5 ? 1 : (d3 == d5 ? 0 : -1));
                // DEX operation 614: if-lez v3, :cond_2a
                if (i3 <= 0) { block = 625; continue dispatch; }
                block = 615; continue dispatch;
            }
            case 615: { // 
                // DEX operation 615: invoke-virtual {v8}, Lcom/cxincx/jz/entity/DetailEntity;->h()D
                d3 = ((com.cxincx.jz.entity.DetailEntity) o8).h();
                // DEX operation 617: const-wide v5, 0x407fe00000000000L
                d5 = 510.0d;
                // DEX operation 618: cmpg-double v3, v3, v5
                i3 = (Double.isNaN(d3) || Double.isNaN(d5)) ? 1 : (d3 > d5 ? 1 : (d3 == d5 ? 0 : -1));
                // DEX operation 619: if-gez v3, :cond_2a
                if (i3 >= 0) { block = 625; continue dispatch; }
                block = 620; continue dispatch;
            }
            case 620: { // 
                // DEX operation 620: invoke-virtual {v8}, Lcom/cxincx/jz/entity/DetailEntity;->h()D
                d3 = ((com.cxincx.jz.entity.DetailEntity) o8).h();
                // DEX operation 622: const-wide v5, 0x407f400000000000L
                d5 = 500.0d;
                // DEX operation 623: sub-double/2addr v3, v5
                d3 -= d5;
                // DEX operation 624: iput-wide v3, v2, Lcom/cxincx/jz/setting/auto/parser/ParserModel;->interest:D
                ((com.cxincx.jz.setting.auto.parser.ParserModel) o2).interest = d3;
                block = 625; continue dispatch;
            }
            case 625: { // :cond_2a
                // DEX operation 625: const-string v3, "\u5907\u7528\u91d1\u8fd8\u6b3e"
                o3 = "\u5907\u7528\u91d1\u8fd8\u6b3e";
                // DEX operation 626: iput-object v3, v2, Lcom/cxincx/jz/setting/auto/parser/ParserModel;->shop:Ljava/lang/String;
                ((com.cxincx.jz.setting.auto.parser.ParserModel) o2).shop = ((java.lang.String) o3);
                block = 627; continue dispatch;
            }
            case 627: { // :cond_2b, :goto_13
                // DEX operation 627: move-object/from16 v33, v9
                o33 = o9;
                // DEX operation 628: move v11, v15
                i11 = i15;
                // DEX operation 629: move-object/from16 v9, v23
                o9 = o23;
                // DEX operation 630: move-object/from16 v4, v24
                o4 = o24;
                // DEX operation 631: move-object/from16 v32, v26
                o32 = o26;
                block = 632; continue dispatch;
            }
            case 632: { // :goto_14
                // DEX operation 632: const/4 v3, 0x0
                i3 = 0;
                o3 = null;
                block = 633; continue dispatch;
            }
            case 633: { // :cond_2c, :goto_15
                // DEX operation 633: const/4 v6, 0x1
                i6 = 1;
                // DEX operation 634: goto/16 :goto_3d
                block = 2366; continue dispatch;
            }
            case 635: { // :cond_2d
                // DEX operation 635: move-object/from16 v12, v33
                o12 = o33;
                // DEX operation 636: const/4 v3, 0x2
                i3 = 2;
                // DEX operation 637: iput v3, v8, Lcom/cxincx/jz/entity/DetailEntity;->detailType:I
                ((com.cxincx.jz.entity.DetailEntity) o8).detailType = i3;
                // DEX operation 638: const-string v3, "\u4fe1\u7528\u8fd8\u6b3e"
                o3 = "\u4fe1\u7528\u8fd8\u6b3e";
                // DEX operation 639: iput-object v3, v2, Lcom/cxincx/jz/setting/auto/parser/ParserModel;->shop:Ljava/lang/String;
                ((com.cxincx.jz.setting.auto.parser.ParserModel) o2).shop = ((java.lang.String) o3);
                // DEX operation 640: goto :goto_13
                block = 627; continue dispatch;
            }
            case 641: { // :cond_2e
                // DEX operation 641: move-object/from16 v12, v33
                o12 = o33;
                // DEX operation 642: const-string v6, "\u653e\u6b3e\u6210\u529f"
                o6 = "\u653e\u6b3e\u6210\u529f";
                // DEX operation 643: invoke-virtual {v6, v11}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z
                i6 = ((java.lang.String) o6).equals(((java.lang.Object) o11)) ? 1 : 0;
                // DEX operation 645: if-eqz v6, :cond_30
                if (i6 == 0) { block = 658; continue dispatch; }
                block = 646; continue dispatch;
            }
            case 646: { // 
                // DEX operation 646: const/4 v6, 0x1
                i6 = 1;
                // DEX operation 647: if-le v15, v6, :cond_30
                if (i15 <= i6) { block = 658; continue dispatch; }
                block = 648; continue dispatch;
            }
            case 648: { // 
                // DEX operation 648: const/4 v6, 0x3
                i6 = 3;
                // DEX operation 649: iput v6, v8, Lcom/cxincx/jz/entity/DetailEntity;->detailType:I
                ((com.cxincx.jz.entity.DetailEntity) o8).detailType = i6;
                // DEX operation 650: add-int/lit8 v3, v15, -0x2
                i3 = i15 + (-2);
                // DEX operation 651: invoke-interface {v1, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;
                o3 = ((java.util.List) o1).get(i3);
                // DEX operation 653: check-cast v3, Ljava/lang/String;
                o3 = ((java.lang.String) o3);
                // DEX operation 654: iput-object v3, v2, Lcom/cxincx/jz/setting/auto/parser/ParserModel;->account:Ljava/lang/String;
                ((com.cxincx.jz.setting.auto.parser.ParserModel) o2).account = ((java.lang.String) o3);
                // DEX operation 655: iput-object v12, v2, Lcom/cxincx/jz/setting/auto/parser/ParserModel;->account2:Ljava/lang/String;
                ((com.cxincx.jz.setting.auto.parser.ParserModel) o2).account2 = ((java.lang.String) o12);
                // DEX operation 656: goto :goto_13
                block = 627; continue dispatch;
            }
            case 657: { // :cond_2f
                // DEX operation 657: move-object/from16 v12, v33
                o12 = o33;
                block = 658; continue dispatch;
            }
            case 658: { // :cond_30
                // DEX operation 658: const-string v6, "\u9000\u6b3e\u6210\u529f"
                o6 = "\u9000\u6b3e\u6210\u529f";
                // DEX operation 659: invoke-virtual {v6, v11}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z
                i6 = ((java.lang.String) o6).equals(((java.lang.Object) o11)) ? 1 : 0;
                // DEX operation 661: if-eqz v6, :cond_32
                if (i6 == 0) { block = 681; continue dispatch; }
                block = 662; continue dispatch;
            }
            case 662: { // 
                // DEX operation 662: const/4 v6, 0x1
                i6 = 1;
                // DEX operation 663: iput v6, v8, Lcom/cxincx/jz/entity/DetailEntity;->detailType:I
                ((com.cxincx.jz.entity.DetailEntity) o8).detailType = i6;
                // DEX operation 664: if-le v15, v6, :cond_31
                if (i15 <= i6) { block = 677; continue dispatch; }
                block = 665; continue dispatch;
            }
            case 665: { // 
                // DEX operation 665: new-instance v3, Ljava/lang/StringBuilder;
                // Allocation paired with the original constructor below.
                // DEX operation 666: invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V
                o3 = new java.lang.StringBuilder();
                // DEX operation 667: add-int/lit8 v6, v15, -0x2
                i6 = i15 + (-2);
                // DEX operation 668: invoke-interface {v1, v6}, Ljava/util/List;->get(I)Ljava/lang/Object;
                o6 = ((java.util.List) o1).get(i6);
                // DEX operation 670: check-cast v6, Ljava/lang/String;
                o6 = ((java.lang.String) o6);
                // DEX operation 671: const-string v7, "-\u9000\u6b3e"
                o7 = "-\u9000\u6b3e";
                // DEX operation 672: invoke-static {v3, v6, v7}, Landroidx/appcompat/app/f;->q(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
                o3 = androidx.appcompat.app.f.q(((java.lang.StringBuilder) o3), ((java.lang.String) o6), ((java.lang.String) o7));
                // DEX operation 674: iput-object v3, v8, Lcom/cxincx/jz/entity/DetailEntity;->remark:Ljava/lang/String;
                ((com.cxincx.jz.entity.DetailEntity) o8).remark = ((java.lang.String) o3);
                // DEX operation 675: iput-object v3, v2, Lcom/cxincx/jz/setting/auto/parser/ParserModel;->shop:Ljava/lang/String;
                ((com.cxincx.jz.setting.auto.parser.ParserModel) o2).shop = ((java.lang.String) o3);
                // DEX operation 676: goto :goto_16
                block = 709; continue dispatch;
            }
            case 677: { // :cond_31
                // DEX operation 677: const-string v3, "\u9000\u6b3e"
                o3 = "\u9000\u6b3e";
                // DEX operation 678: iput-object v3, v8, Lcom/cxincx/jz/entity/DetailEntity;->remark:Ljava/lang/String;
                ((com.cxincx.jz.entity.DetailEntity) o8).remark = ((java.lang.String) o3);
                // DEX operation 679: iput-object v3, v2, Lcom/cxincx/jz/setting/auto/parser/ParserModel;->shop:Ljava/lang/String;
                ((com.cxincx.jz.setting.auto.parser.ParserModel) o2).shop = ((java.lang.String) o3);
                // DEX operation 680: goto :goto_16
                block = 709; continue dispatch;
            }
            case 681: { // :cond_32
                // DEX operation 681: invoke-interface {v1, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;
                o6 = ((java.util.List) o1).get(i5);
                // DEX operation 683: check-cast v6, Ljava/lang/String;
                o6 = ((java.lang.String) o6);
                // DEX operation 684: invoke-virtual {v6, v3}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z
                i3 = ((java.lang.String) o6).contains(((java.lang.CharSequence) o3)) ? 1 : 0;
                // DEX operation 686: if-eqz v3, :cond_33
                if (i3 == 0) { block = 691; continue dispatch; }
                block = 687; continue dispatch;
            }
            case 687: { // 
                // DEX operation 687: const/4 v6, 0x1
                i6 = 1;
                // DEX operation 688: iput v6, v8, Lcom/cxincx/jz/entity/DetailEntity;->detailType:I
                ((com.cxincx.jz.entity.DetailEntity) o8).detailType = i6;
                // DEX operation 689: iput-object v4, v8, Lcom/cxincx/jz/entity/DetailEntity;->remark:Ljava/lang/String;
                ((com.cxincx.jz.entity.DetailEntity) o8).remark = ((java.lang.String) o4);
                // DEX operation 690: goto :goto_16
                block = 709; continue dispatch;
            }
            case 691: { // :cond_33
                // DEX operation 691: const/4 v6, 0x1
                i6 = 1;
                // DEX operation 692: if-le v15, v6, :cond_34
                if (i15 <= i6) { block = 707; continue dispatch; }
                block = 693; continue dispatch;
            }
            case 693: { // 
                // DEX operation 693: add-int/lit8 v3, v15, -0x2
                i3 = i15 + (-2);
                // DEX operation 694: invoke-interface {v1, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;
                o6 = ((java.util.List) o1).get(i3);
                // DEX operation 696: check-cast v6, Ljava/lang/String;
                o6 = ((java.lang.String) o6);
                // DEX operation 697: iput-object v6, v2, Lcom/cxincx/jz/setting/auto/parser/ParserModel;->shop:Ljava/lang/String;
                ((com.cxincx.jz.setting.auto.parser.ParserModel) o2).shop = ((java.lang.String) o6);
                // DEX operation 698: iget-object v6, v8, Lcom/cxincx/jz/entity/DetailEntity;->remark:Ljava/lang/String;
                o6 = ((com.cxincx.jz.entity.DetailEntity) o8).remark;
                // DEX operation 699: invoke-static {v6}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z
                i6 = android.text.TextUtils.isEmpty(((java.lang.CharSequence) o6)) ? 1 : 0;
                // DEX operation 701: if-eqz v6, :cond_35
                if (i6 == 0) { block = 709; continue dispatch; }
                block = 702; continue dispatch;
            }
            case 702: { // 
                // DEX operation 702: invoke-interface {v1, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;
                o3 = ((java.util.List) o1).get(i3);
                // DEX operation 704: check-cast v3, Ljava/lang/String;
                o3 = ((java.lang.String) o3);
                // DEX operation 705: iput-object v3, v8, Lcom/cxincx/jz/entity/DetailEntity;->remark:Ljava/lang/String;
                ((com.cxincx.jz.entity.DetailEntity) o8).remark = ((java.lang.String) o3);
                // DEX operation 706: goto :goto_16
                block = 709; continue dispatch;
            }
            case 707: { // :cond_34
                // DEX operation 707: const-string v3, "\u652f\u4ed8\u5b9d\u4ed8\u6b3e"
                o3 = "\u652f\u4ed8\u5b9d\u4ed8\u6b3e";
                // DEX operation 708: iput-object v3, v8, Lcom/cxincx/jz/entity/DetailEntity;->remark:Ljava/lang/String;
                ((com.cxincx.jz.entity.DetailEntity) o8).remark = ((java.lang.String) o3);
                block = 709; continue dispatch;
            }
            case 709: { // :cond_35, :goto_16
                // DEX operation 709: iget v3, v8, Lcom/cxincx/jz/entity/DetailEntity;->detailType:I
                i3 = ((com.cxincx.jz.entity.DetailEntity) o8).detailType;
                // DEX operation 710: if-nez v3, :cond_36
                if (i3 != 0) { block = 738; continue dispatch; }
                block = 711; continue dispatch;
            }
            case 711: { // 
                // DEX operation 711: invoke-interface {v1, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;
                o3 = ((java.util.List) o1).get(i5);
                // DEX operation 713: check-cast v3, Ljava/lang/String;
                o3 = ((java.lang.String) o3);
                // DEX operation 714: invoke-virtual {v3, v10}, Ljava/lang/String;->endsWith(Ljava/lang/String;)Z
                i3 = ((java.lang.String) o3).endsWith(((java.lang.String) o10)) ? 1 : 0;
                // DEX operation 716: if-eqz v3, :cond_36
                if (i3 == 0) { block = 738; continue dispatch; }
                block = 717; continue dispatch;
            }
            case 717: { // 
                // DEX operation 717: invoke-interface {v1, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;
                o3 = ((java.util.List) o1).get(i5);
                // DEX operation 719: check-cast v3, Ljava/lang/String;
                o3 = ((java.lang.String) o3);
                // DEX operation 720: const-string v6, "0\u5143"
                o6 = "0\u5143";
                // DEX operation 721: invoke-virtual {v3, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z
                i3 = ((java.lang.String) o3).equals(((java.lang.Object) o6)) ? 1 : 0;
                // DEX operation 723: if-nez v3, :cond_36
                if (i3 != 0) { block = 738; continue dispatch; }
                block = 724; continue dispatch;
            }
            case 724: { // 
                // DEX operation 724: invoke-interface {v1, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;
                o3 = ((java.util.List) o1).get(i5);
                // DEX operation 726: check-cast v3, Ljava/lang/String;
                o3 = ((java.lang.String) o3);
                // DEX operation 727: const-string v5, "\u652f\u51fa"
                o5 = "\u652f\u51fa";
                // DEX operation 728: invoke-virtual {v3, v5}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z
                i3 = ((java.lang.String) o3).startsWith(((java.lang.String) o5)) ? 1 : 0;
                // DEX operation 730: if-nez v3, :cond_36
                if (i3 != 0) { block = 738; continue dispatch; }
                block = 731; continue dispatch;
            }
            case 731: { // 
                // DEX operation 731: const-string v3, "\u4eb2\u60c5\u5361"
                o3 = "\u4eb2\u60c5\u5361";
                // DEX operation 732: invoke-static {v3, v1}, Lk0/a;->w(Ljava/lang/String;Ljava/util/List;)Z
                i3 = k0.a.w(((java.lang.String) o3), ((java.util.List) o1)) ? 1 : 0;
                // DEX operation 734: if-nez v3, :cond_36
                if (i3 != 0) { block = 738; continue dispatch; }
                block = 735; continue dispatch;
            }
            case 735: { // 
                // DEX operation 735: const/4 v6, 0x1
                i6 = 1;
                // DEX operation 736: iput v6, v8, Lcom/cxincx/jz/entity/DetailEntity;->detailType:I
                ((com.cxincx.jz.entity.DetailEntity) o8).detailType = i6;
                // DEX operation 737: goto :goto_17
                block = 739; continue dispatch;
            }
            case 738: { // :cond_36
                // DEX operation 738: const/4 v6, 0x1
                i6 = 1;
                block = 739; continue dispatch;
            }
            case 739: { // :goto_17
                // DEX operation 739: iget v3, v8, Lcom/cxincx/jz/entity/DetailEntity;->detailType:I
                i3 = ((com.cxincx.jz.entity.DetailEntity) o8).detailType;
                // DEX operation 740: if-ne v3, v6, :cond_2b
                if (i3 != i6) { block = 627; continue dispatch; }
                block = 741; continue dispatch;
            }
            case 741: { // 
                // DEX operation 741: iget-object v3, v2, Lcom/cxincx/jz/setting/auto/parser/ParserModel;->shop:Ljava/lang/String;
                o3 = ((com.cxincx.jz.setting.auto.parser.ParserModel) o2).shop;
                // DEX operation 742: if-eqz v3, :cond_2b
                if (o3 == null) { block = 627; continue dispatch; }
                block = 743; continue dispatch;
            }
            case 743: { // 
                // DEX operation 743: const-string v5, "***"
                o5 = "***";
                // DEX operation 744: invoke-virtual {v3, v5}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z
                i3 = ((java.lang.String) o3).contains(((java.lang.CharSequence) o5)) ? 1 : 0;
                // DEX operation 746: if-eqz v3, :cond_2b
                if (i3 == 0) { block = 627; continue dispatch; }
                block = 747; continue dispatch;
            }
            case 747: { // 
                // DEX operation 747: iput-object v4, v2, Lcom/cxincx/jz/setting/auto/parser/ParserModel;->shop:Ljava/lang/String;
                ((com.cxincx.jz.setting.auto.parser.ParserModel) o2).shop = ((java.lang.String) o4);
                // DEX operation 748: goto/16 :goto_13
                block = 627; continue dispatch;
            }
            case 749: { // :cond_37
                // DEX operation 749: move-object/from16 v34, v12
                o34 = o12;
                // DEX operation 750: goto/16 :goto_10
                block = 569; continue dispatch;
            }
            case 751: { // :goto_18
                // DEX operation 751: iget-boolean v13, v0, La4/e;->a:Z
                i13 = ((com.cxincx.jz.setting.auto.billparser.e) o0).f38a ? 1 : 0;
                // DEX operation 752: move-object/from16 v33, v9
                o33 = o9;
                // DEX operation 753: const-string v9, "\u4e70\u5165-"
                o9 = "\u4e70\u5165-";
                // DEX operation 754: move/from16 v35, v13
                i35 = i13;
                // DEX operation 755: const-string v13, "."
                o13 = ".";
                // DEX operation 756: move/from16 v36, v15
                i36 = i15;
                // DEX operation 757: const-string v15, "\u4f59\u5229\u5b9d"
                o15 = "\u4f59\u5229\u5b9d";
                // DEX operation 758: move-object/from16 v37, v6
                o37 = o6;
                // DEX operation 759: const-string v6, "-"
                o6 = "-";
                // DEX operation 760: if-nez v35, :cond_38
                if (i35 != 0) { block = 774; continue dispatch; }
                block = 761; continue dispatch;
            }
            case 761: { // 
                // DEX operation 761: invoke-virtual {v11, v14}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z
                i35 = ((java.lang.String) o11).contains(((java.lang.CharSequence) o14)) ? 1 : 0;
                // DEX operation 763: if-nez v35, :cond_39
                if (i35 != 0) { block = 777; continue dispatch; }
                block = 764; continue dispatch;
            }
            case 764: { // 
                // DEX operation 764: invoke-virtual {v11, v7}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z
                i35 = ((java.lang.String) o11).contains(((java.lang.CharSequence) o7)) ? 1 : 0;
                // DEX operation 766: if-nez v35, :cond_39
                if (i35 != 0) { block = 777; continue dispatch; }
                block = 767; continue dispatch;
            }
            case 767: { // 
                // DEX operation 767: invoke-virtual {v11, v6}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z
                i35 = ((java.lang.String) o11).startsWith(((java.lang.String) o6)) ? 1 : 0;
                // DEX operation 769: if-nez v35, :cond_39
                if (i35 != 0) { block = 777; continue dispatch; }
                block = 770; continue dispatch;
            }
            case 770: { // 
                // DEX operation 770: invoke-virtual {v11, v3}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z
                i35 = ((java.lang.String) o11).startsWith(((java.lang.String) o3)) ? 1 : 0;
                // DEX operation 772: if-eqz v35, :cond_38
                if (i35 == 0) { block = 774; continue dispatch; }
                block = 773; continue dispatch;
            }
            case 773: { // 
                // DEX operation 773: goto :goto_19
                block = 777; continue dispatch;
            }
            case 774: { // :cond_38
                // DEX operation 774: move-object/from16 v35, v11
                o35 = o11;
                // DEX operation 775: move-object/from16 v11, v31
                o11 = o31;
                // DEX operation 776: goto/16 :goto_22
                block = 1050; continue dispatch;
            }
            case 777: { // :cond_39, :goto_19
                // DEX operation 777: invoke-virtual {v11, v14, v5}, Ljava/lang/String;->replace(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;
                o10 = ((java.lang.String) o11).replace(((java.lang.CharSequence) o14), ((java.lang.CharSequence) o5));
                // DEX operation 779: invoke-virtual {v10, v7, v5}, Ljava/lang/String;->replace(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;
                o10 = ((java.lang.String) o10).replace(((java.lang.CharSequence) o7), ((java.lang.CharSequence) o5));
                // DEX operation 781: move-object/from16 v35, v11
                o35 = o11;
                // DEX operation 782: move-object/from16 v11, v34
                o11 = o34;
                // DEX operation 783: invoke-virtual {v10, v11, v5}, Ljava/lang/String;->replace(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;
                o10 = ((java.lang.String) o10).replace(((java.lang.CharSequence) o11), ((java.lang.CharSequence) o5));
                // DEX operation 785: invoke-virtual {v10, v3, v5}, Ljava/lang/String;->replace(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;
                o10 = ((java.lang.String) o10).replace(((java.lang.CharSequence) o3), ((java.lang.CharSequence) o5));
                // DEX operation 787: invoke-static {v10}, La4/e;->t(Ljava/lang/String;)Z
                i22 = com.cxincx.jz.setting.auto.billparser.e.t(((java.lang.String) o10)) ? 1 : 0;
                // DEX operation 789: if-nez v22, :cond_3a
                if (i22 != 0) { block = 806; continue dispatch; }
                block = 790; continue dispatch;
            }
            case 790: { // 
                // DEX operation 790: if-eqz v19, :cond_3a
                if (i19 == 0) { block = 806; continue dispatch; }
                block = 791; continue dispatch;
            }
            case 791: { // 
                // DEX operation 791: add-int/lit8 v10, v36, 0x1
                i10 = i36 + (1);
                // DEX operation 792: invoke-interface {v1, v10}, Ljava/util/List;->get(I)Ljava/lang/Object;
                o10 = ((java.util.List) o1).get(i10);
                // DEX operation 794: check-cast v10, Ljava/lang/String;
                o10 = ((java.lang.String) o10);
                // DEX operation 795: invoke-virtual {v10, v14, v5}, Ljava/lang/String;->replace(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;
                o14 = ((java.lang.String) o10).replace(((java.lang.CharSequence) o14), ((java.lang.CharSequence) o5));
                // DEX operation 797: invoke-virtual {v14, v7, v5}, Ljava/lang/String;->replace(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;
                o7 = ((java.lang.String) o14).replace(((java.lang.CharSequence) o7), ((java.lang.CharSequence) o5));
                // DEX operation 799: invoke-virtual {v7, v11, v5}, Ljava/lang/String;->replace(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;
                o7 = ((java.lang.String) o7).replace(((java.lang.CharSequence) o11), ((java.lang.CharSequence) o5));
                // DEX operation 801: invoke-virtual {v7, v3, v5}, Ljava/lang/String;->replace(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;
                o7 = ((java.lang.String) o7).replace(((java.lang.CharSequence) o3), ((java.lang.CharSequence) o5));
                // DEX operation 803: move-object v11, v10
                o11 = o10;
                // DEX operation 804: move-object v10, v7
                o10 = o7;
                // DEX operation 805: goto :goto_1a
                block = 807; continue dispatch;
            }
            case 806: { // :cond_3a
                // DEX operation 806: move-object/from16 v11, v35
                o11 = o35;
                block = 807; continue dispatch;
            }
            case 807: { // :goto_1a
                // DEX operation 807: invoke-static {v10}, La4/e;->t(Ljava/lang/String;)Z
                i7 = com.cxincx.jz.setting.auto.billparser.e.t(((java.lang.String) o10)) ? 1 : 0;
                // DEX operation 809: if-eqz v7, :cond_49
                if (i7 == 0) { block = 1047; continue dispatch; }
                block = 810; continue dispatch;
            }
            case 810: { // 
                // DEX operation 810: const-string v7, "\u4f7f\u7528\u5bc6\u7801"
                o7 = "\u4f7f\u7528\u5bc6\u7801";
                // DEX operation 811: invoke-static {v7, v1}, Lk0/a;->w(Ljava/lang/String;Ljava/util/List;)Z
                i7 = k0.a.w(((java.lang.String) o7), ((java.util.List) o1)) ? 1 : 0;
                // DEX operation 813: if-nez v7, :cond_49
                if (i7 != 0) { block = 1047; continue dispatch; }
                block = 814; continue dispatch;
            }
            case 814: { // 
                // DEX operation 814: const-string v7, "\u672c\u670d\u52a1\u7531"
                o7 = "\u672c\u670d\u52a1\u7531";
                // DEX operation 815: invoke-static {v7, v1}, Lk0/a;->q(Ljava/lang/String;Ljava/util/List;)Z
                i7 = k0.a.q(((java.lang.String) o7), ((java.util.List) o1)) ? 1 : 0;
                // DEX operation 817: if-nez v7, :cond_49
                if (i7 != 0) { block = 1047; continue dispatch; }
                block = 818; continue dispatch;
            }
            case 818: { // 
                // DEX operation 818: const-string v7, "\u6b63\u5728\u4ed8\u6b3e\u4e2d"
                o7 = "\u6b63\u5728\u4ed8\u6b3e\u4e2d";
                // DEX operation 819: invoke-static {v7, v1}, Lk0/a;->q(Ljava/lang/String;Ljava/util/List;)Z
                i7 = k0.a.q(((java.lang.String) o7), ((java.util.List) o1)) ? 1 : 0;
                // DEX operation 821: if-nez v7, :cond_49
                if (i7 != 0) { block = 1047; continue dispatch; }
                block = 822; continue dispatch;
            }
            case 822: { // 
                // DEX operation 822: const-string v7, "\u4ed8\u6b3e\u6210\u529f"
                o7 = "\u4ed8\u6b3e\u6210\u529f";
                // DEX operation 823: invoke-static {v7, v1}, Lk0/a;->w(Ljava/lang/String;Ljava/util/List;)Z
                i7 = k0.a.w(((java.lang.String) o7), ((java.util.List) o1)) ? 1 : 0;
                // DEX operation 825: if-nez v7, :cond_49
                if (i7 != 0) { block = 1047; continue dispatch; }
                block = 826; continue dispatch;
            }
            case 826: { // 
                // DEX operation 826: invoke-virtual {v0, v8, v10}, La4/e;->m(Lcom/cxincx/jz/entity/DetailEntity;Ljava/lang/String;)V
                ((com.cxincx.jz.setting.auto.billparser.e) o0).m(((com.cxincx.jz.entity.DetailEntity) o8), ((java.lang.String) o10));
                // DEX operation 827: if-lez v36, :cond_49
                if (i36 <= 0) { block = 1047; continue dispatch; }
                block = 828; continue dispatch;
            }
            case 828: { // 
                // DEX operation 828: add-int/lit8 v7, v36, -0x1
                i7 = i36 + (-1);
                // DEX operation 829: invoke-interface {v1, v7}, Ljava/util/List;->get(I)Ljava/lang/Object;
                o7 = ((java.util.List) o1).get(i7);
                // DEX operation 831: check-cast v7, Ljava/lang/String;
                o7 = ((java.lang.String) o7);
                // DEX operation 832: const-string v10, "\u6536\u6b3e\u91d1\u989d"
                o10 = "\u6536\u6b3e\u91d1\u989d";
                // DEX operation 833: invoke-virtual {v10, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z
                i10 = ((java.lang.String) o10).equals(((java.lang.Object) o7)) ? 1 : 0;
                // DEX operation 835: if-eqz v10, :cond_3b
                if (i10 == 0) { block = 840; continue dispatch; }
                block = 836; continue dispatch;
            }
            case 836: { // 
                // DEX operation 836: const/4 v10, 0x1
                i10 = 1;
                // DEX operation 837: iput v10, v8, Lcom/cxincx/jz/entity/DetailEntity;->detailType:I
                ((com.cxincx.jz.entity.DetailEntity) o8).detailType = i10;
                // DEX operation 838: const-string v7, "\u6536\u6b3e"
                o7 = "\u6536\u6b3e";
                // DEX operation 839: goto/16 :goto_1e
                block = 984; continue dispatch;
            }
            case 840: { // :cond_3b
                // DEX operation 840: invoke-virtual {v7, v13}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z
                i10 = ((java.lang.String) o7).contains(((java.lang.CharSequence) o13)) ? 1 : 0;
                // DEX operation 842: if-eqz v10, :cond_3f
                if (i10 == 0) { block = 913; continue dispatch; }
                block = 843; continue dispatch;
            }
            case 843: { // 
                // DEX operation 843: const-string v10, ":"
                o10 = ":";
                // DEX operation 844: invoke-virtual {v7, v10}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z
                i10 = ((java.lang.String) o7).contains(((java.lang.CharSequence) o10)) ? 1 : 0;
                // DEX operation 846: if-eqz v10, :cond_3f
                if (i10 == 0) { block = 913; continue dispatch; }
                block = 847; continue dispatch;
            }
            case 847: { // 
                // DEX operation 847: const-string v10, "yyyy.MM.dd HH:mm:ss"
                o10 = "yyyy.MM.dd HH:mm:ss";
                // DEX operation 848: invoke-static {v7, v10}, La4/e;->f(Ljava/lang/String;Ljava/lang/String;)Ljava/util/Date;
                o10 = com.cxincx.jz.setting.auto.billparser.e.f(((java.lang.String) o7), ((java.lang.String) o10));
                // DEX operation 850: if-eqz v10, :cond_43
                if (o10 == null) { block = 984; continue dispatch; }
                block = 851; continue dispatch;
            }
            case 851: { // 
                // DEX operation 851: iput-object v10, v8, Lcom/cxincx/jz/entity/DetailEntity;->time:Ljava/util/Date;
                ((com.cxincx.jz.entity.DetailEntity) o8).time = ((java.util.Date) o10);
                // DEX operation 852: add-int/lit8 v3, v36, -0x2
                i3 = i36 + (-2);
                // DEX operation 853: if-ltz v3, :cond_3c
                if (i3 < 0) { block = 883; continue dispatch; }
                block = 854; continue dispatch;
            }
            case 854: { // 
                // DEX operation 854: invoke-interface {v1, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;
                o3 = ((java.util.List) o1).get(i3);
                // DEX operation 856: check-cast v3, Ljava/lang/String;
                o3 = ((java.lang.String) o3);
                // DEX operation 857: iput-object v3, v8, Lcom/cxincx/jz/entity/DetailEntity;->remark:Ljava/lang/String;
                ((com.cxincx.jz.entity.DetailEntity) o8).remark = ((java.lang.String) o3);
                // DEX operation 858: invoke-virtual {v3, v6}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z
                i3 = ((java.lang.String) o3).contains(((java.lang.CharSequence) o6)) ? 1 : 0;
                // DEX operation 860: if-eqz v3, :cond_3e
                if (i3 == 0) { block = 906; continue dispatch; }
                block = 861; continue dispatch;
            }
            case 861: { // 
                // DEX operation 861: iget-object v3, v8, Lcom/cxincx/jz/entity/DetailEntity;->remark:Ljava/lang/String;
                o3 = ((com.cxincx.jz.entity.DetailEntity) o8).remark;
                // DEX operation 862: invoke-virtual {v3, v6}, Ljava/lang/String;->indexOf(Ljava/lang/String;)I
                i4 = ((java.lang.String) o3).indexOf(((java.lang.String) o6));
                // DEX operation 864: const/4 v5, 0x0
                i5 = 0;
                o5 = null;
                // DEX operation 865: invoke-virtual {v3, v5, v4}, Ljava/lang/String;->substring(II)Ljava/lang/String;
                o3 = ((java.lang.String) o3).substring(i5, i4);
                // DEX operation 867: iput-object v3, v2, Lcom/cxincx/jz/setting/auto/parser/ParserModel;->shop:Ljava/lang/String;
                ((com.cxincx.jz.setting.auto.parser.ParserModel) o2).shop = ((java.lang.String) o3);
                // DEX operation 868: iget-object v3, v8, Lcom/cxincx/jz/entity/DetailEntity;->remark:Ljava/lang/String;
                o3 = ((com.cxincx.jz.entity.DetailEntity) o8).remark;
                // DEX operation 869: invoke-virtual {v3, v9}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z
                i3 = ((java.lang.String) o3).contains(((java.lang.CharSequence) o9)) ? 1 : 0;
                // DEX operation 871: if-eqz v3, :cond_3d
                if (i3 == 0) { block = 888; continue dispatch; }
                block = 872; continue dispatch;
            }
            case 872: { // 
                // DEX operation 872: const/4 v3, 0x2
                i3 = 2;
                // DEX operation 873: iput v3, v8, Lcom/cxincx/jz/entity/DetailEntity;->detailType:I
                ((com.cxincx.jz.entity.DetailEntity) o8).detailType = i3;
                // DEX operation 874: iput-object v15, v2, Lcom/cxincx/jz/setting/auto/parser/ParserModel;->account:Ljava/lang/String;
                ((com.cxincx.jz.setting.auto.parser.ParserModel) o2).account = ((java.lang.String) o15);
                // DEX operation 875: iget-object v3, v8, Lcom/cxincx/jz/entity/DetailEntity;->remark:Ljava/lang/String;
                o3 = ((com.cxincx.jz.entity.DetailEntity) o8).remark;
                // DEX operation 876: invoke-virtual {v3, v9}, Ljava/lang/String;->indexOf(Ljava/lang/String;)I
                i4 = ((java.lang.String) o3).indexOf(((java.lang.String) o9));
                // DEX operation 878: const/16 v27, 0x3
                i27 = 3;
                // DEX operation 879: add-int/lit8 v4, v4, 0x3
                i4 = i4 + (3);
                // DEX operation 880: invoke-virtual {v3, v4}, Ljava/lang/String;->substring(I)Ljava/lang/String;
                o3 = ((java.lang.String) o3).substring(i4);
                // DEX operation 882: iput-object v3, v2, Lcom/cxincx/jz/setting/auto/parser/ParserModel;->account2:Ljava/lang/String;
                ((com.cxincx.jz.setting.auto.parser.ParserModel) o2).account2 = ((java.lang.String) o3);
                block = 883; continue dispatch;
            }
            case 883: { // :cond_3c, :goto_1b
                // DEX operation 883: move-object/from16 v9, v23
                o9 = o23;
                // DEX operation 884: move-object/from16 v4, v24
                o4 = o24;
                // DEX operation 885: move-object/from16 v32, v26
                o32 = o26;
                block = 886; continue dispatch;
            }
            case 886: { // :goto_1c
                // DEX operation 886: move/from16 v11, v36
                i11 = i36;
                // DEX operation 887: goto/16 :goto_14
                block = 632; continue dispatch;
            }
            case 888: { // :cond_3d
                // DEX operation 888: iget-object v3, v8, Lcom/cxincx/jz/entity/DetailEntity;->remark:Ljava/lang/String;
                o3 = ((com.cxincx.jz.entity.DetailEntity) o8).remark;
                // DEX operation 889: const-string v4, "\u8fd8\u6b3e-"
                o4 = "\u8fd8\u6b3e-";
                // DEX operation 890: invoke-virtual {v3, v4}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z
                i3 = ((java.lang.String) o3).contains(((java.lang.CharSequence) o4)) ? 1 : 0;
                // DEX operation 892: if-eqz v3, :cond_3c
                if (i3 == 0) { block = 883; continue dispatch; }
                block = 893; continue dispatch;
            }
            case 893: { // 
                // DEX operation 893: const/4 v3, 0x2
                i3 = 2;
                // DEX operation 894: iput v3, v8, Lcom/cxincx/jz/entity/DetailEntity;->detailType:I
                ((com.cxincx.jz.entity.DetailEntity) o8).detailType = i3;
                // DEX operation 895: iput-object v15, v2, Lcom/cxincx/jz/setting/auto/parser/ParserModel;->account:Ljava/lang/String;
                ((com.cxincx.jz.setting.auto.parser.ParserModel) o2).account = ((java.lang.String) o15);
                // DEX operation 896: iget-object v3, v8, Lcom/cxincx/jz/entity/DetailEntity;->remark:Ljava/lang/String;
                o3 = ((com.cxincx.jz.entity.DetailEntity) o8).remark;
                // DEX operation 897: const-string v4, "\u8fd8\u6b3e-"
                o4 = "\u8fd8\u6b3e-";
                // DEX operation 898: invoke-virtual {v3, v4}, Ljava/lang/String;->indexOf(Ljava/lang/String;)I
                i4 = ((java.lang.String) o3).indexOf(((java.lang.String) o4));
                // DEX operation 900: const/16 v27, 0x3
                i27 = 3;
                // DEX operation 901: add-int/lit8 v4, v4, 0x3
                i4 = i4 + (3);
                // DEX operation 902: invoke-virtual {v3, v4}, Ljava/lang/String;->substring(I)Ljava/lang/String;
                o3 = ((java.lang.String) o3).substring(i4);
                // DEX operation 904: iput-object v3, v2, Lcom/cxincx/jz/setting/auto/parser/ParserModel;->account2:Ljava/lang/String;
                ((com.cxincx.jz.setting.auto.parser.ParserModel) o2).account2 = ((java.lang.String) o3);
                // DEX operation 905: goto :goto_1b
                block = 883; continue dispatch;
            }
            case 906: { // :cond_3e
                // DEX operation 906: iget-object v3, v8, Lcom/cxincx/jz/entity/DetailEntity;->remark:Ljava/lang/String;
                o3 = ((com.cxincx.jz.entity.DetailEntity) o8).remark;
                // DEX operation 907: const-string v4, "\u652f\u4ed8"
                o4 = "\u652f\u4ed8";
                // DEX operation 908: invoke-virtual {v3, v4}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z
                i3 = ((java.lang.String) o3).contains(((java.lang.CharSequence) o4)) ? 1 : 0;
                // DEX operation 910: if-eqz v3, :cond_3c
                if (i3 == 0) { block = 883; continue dispatch; }
                block = 911; continue dispatch;
            }
            case 911: { // 
                // DEX operation 911: iput-object v15, v2, Lcom/cxincx/jz/setting/auto/parser/ParserModel;->account:Ljava/lang/String;
                ((com.cxincx.jz.setting.auto.parser.ParserModel) o2).account = ((java.lang.String) o15);
                // DEX operation 912: goto :goto_1b
                block = 883; continue dispatch;
            }
            case 913: { // :cond_3f
                // DEX operation 913: invoke-virtual {v7, v6}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z
                i6 = ((java.lang.String) o7).contains(((java.lang.CharSequence) o6)) ? 1 : 0;
                // DEX operation 915: if-eqz v6, :cond_43
                if (i6 == 0) { block = 984; continue dispatch; }
                block = 916; continue dispatch;
            }
            case 916: { // 
                // DEX operation 916: const-string v6, ":"
                o6 = ":";
                // DEX operation 917: invoke-virtual {v7, v6}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z
                i6 = ((java.lang.String) o7).contains(((java.lang.CharSequence) o6)) ? 1 : 0;
                // DEX operation 919: if-eqz v6, :cond_43
                if (i6 == 0) { block = 984; continue dispatch; }
                block = 920; continue dispatch;
            }
            case 920: { // 
                // DEX operation 920: const-string v6, "yyyy-MM-dd HH:mm"
                o6 = "yyyy-MM-dd HH:mm";
                // DEX operation 921: invoke-static {v7, v6}, La4/e;->f(Ljava/lang/String;Ljava/lang/String;)Ljava/util/Date;
                o6 = com.cxincx.jz.setting.auto.billparser.e.f(((java.lang.String) o7), ((java.lang.String) o6));
                // DEX operation 923: if-eqz v6, :cond_43
                if (o6 == null) { block = 984; continue dispatch; }
                block = 924; continue dispatch;
            }
            case 924: { // 
                // DEX operation 924: iput-object v6, v8, Lcom/cxincx/jz/entity/DetailEntity;->time:Ljava/util/Date;
                ((com.cxincx.jz.entity.DetailEntity) o8).time = ((java.util.Date) o6);
                // DEX operation 925: add-int/lit8 v15, v36, -0x3
                i15 = i36 + (-3);
                // DEX operation 926: if-ltz v15, :cond_3c
                if (i15 < 0) { block = 883; continue dispatch; }
                block = 927; continue dispatch;
            }
            case 927: { // 
                // DEX operation 927: invoke-interface {v1, v15}, Ljava/util/List;->get(I)Ljava/lang/Object;
                o3 = ((java.util.List) o1).get(i15);
                // DEX operation 929: check-cast v3, Ljava/lang/String;
                o3 = ((java.lang.String) o3);
                // DEX operation 930: const-string v4, "\u8f6c\u5165"
                o4 = "\u8f6c\u5165";
                // DEX operation 931: invoke-virtual {v3, v4}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z
                i3 = ((java.lang.String) o3).contains(((java.lang.CharSequence) o4)) ? 1 : 0;
                // DEX operation 933: if-nez v3, :cond_40
                if (i3 != 0) { block = 948; continue dispatch; }
                block = 934; continue dispatch;
            }
            case 934: { // 
                // DEX operation 934: invoke-interface {v1, v15}, Ljava/util/List;->get(I)Ljava/lang/Object;
                o3 = ((java.util.List) o1).get(i15);
                // DEX operation 936: check-cast v3, Ljava/lang/String;
                o3 = ((java.lang.String) o3);
                // DEX operation 937: const-string v4, "\u6536\u6b3e\u5230"
                o4 = "\u6536\u6b3e\u5230";
                // DEX operation 938: invoke-virtual {v3, v4}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z
                i3 = ((java.lang.String) o3).contains(((java.lang.CharSequence) o4)) ? 1 : 0;
                // DEX operation 940: if-nez v3, :cond_40
                if (i3 != 0) { block = 948; continue dispatch; }
                block = 941; continue dispatch;
            }
            case 941: { // 
                // DEX operation 941: invoke-interface {v1, v15}, Ljava/util/List;->get(I)Ljava/lang/Object;
                o3 = ((java.util.List) o1).get(i15);
                // DEX operation 943: check-cast v3, Ljava/lang/String;
                o3 = ((java.lang.String) o3);
                // DEX operation 944: const-string v4, "\u57fa\u91d1\u5356\u51fa"
                o4 = "\u57fa\u91d1\u5356\u51fa";
                // DEX operation 945: invoke-virtual {v3, v4}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z
                i3 = ((java.lang.String) o3).contains(((java.lang.CharSequence) o4)) ? 1 : 0;
                // DEX operation 947: if-eqz v3, :cond_41
                if (i3 == 0) { block = 951; continue dispatch; }
                block = 948; continue dispatch;
            }
            case 948: { // :cond_40
                // DEX operation 948: move-object/from16 v3, v32
                o3 = o32;
                // DEX operation 949: const/4 v11, 0x2
                i11 = 2;
                // DEX operation 950: goto :goto_1d
                block = 976; continue dispatch;
            }
            case 951: { // :cond_41
                // DEX operation 951: invoke-interface {v1, v15}, Ljava/util/List;->get(I)Ljava/lang/Object;
                o3 = ((java.util.List) o1).get(i15);
                // DEX operation 953: check-cast v3, Ljava/lang/String;
                o3 = ((java.lang.String) o3);
                // DEX operation 954: const-string v4, "\u8f6c\u51fa"
                o4 = "\u8f6c\u51fa";
                // DEX operation 955: invoke-virtual {v3, v4}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z
                i3 = ((java.lang.String) o3).contains(((java.lang.CharSequence) o4)) ? 1 : 0;
                // DEX operation 957: if-eqz v3, :cond_42
                if (i3 == 0) { block = 968; continue dispatch; }
                block = 958; continue dispatch;
            }
            case 958: { // 
                // DEX operation 958: const/4 v3, 0x2
                i3 = 2;
                // DEX operation 959: iput v3, v8, Lcom/cxincx/jz/entity/DetailEntity;->detailType:I
                ((com.cxincx.jz.entity.DetailEntity) o8).detailType = i3;
                // DEX operation 960: add-int/lit8 v15, v36, -0x2
                i15 = i36 + (-2);
                // DEX operation 961: invoke-interface {v1, v15}, Ljava/util/List;->get(I)Ljava/lang/Object;
                o3 = ((java.util.List) o1).get(i15);
                // DEX operation 963: check-cast v3, Ljava/lang/String;
                o3 = ((java.lang.String) o3);
                // DEX operation 964: iput-object v3, v2, Lcom/cxincx/jz/setting/auto/parser/ParserModel;->account:Ljava/lang/String;
                ((com.cxincx.jz.setting.auto.parser.ParserModel) o2).account = ((java.lang.String) o3);
                // DEX operation 965: move-object/from16 v3, v32
                o3 = o32;
                // DEX operation 966: iput-object v3, v2, Lcom/cxincx/jz/setting/auto/parser/ParserModel;->shop:Ljava/lang/String;
                ((com.cxincx.jz.setting.auto.parser.ParserModel) o2).shop = ((java.lang.String) o3);
                // DEX operation 967: goto/16 :goto_1b
                block = 883; continue dispatch;
            }
            case 968: { // :cond_42
                // DEX operation 968: invoke-interface {v1, v15}, Ljava/util/List;->get(I)Ljava/lang/Object;
                o3 = ((java.util.List) o1).get(i15);
                // DEX operation 970: check-cast v3, Ljava/lang/String;
                o3 = ((java.lang.String) o3);
                // DEX operation 971: iput-object v3, v2, Lcom/cxincx/jz/setting/auto/parser/ParserModel;->shop:Ljava/lang/String;
                ((com.cxincx.jz.setting.auto.parser.ParserModel) o2).shop = ((java.lang.String) o3);
                // DEX operation 972: iput-object v3, v8, Lcom/cxincx/jz/entity/DetailEntity;->remark:Ljava/lang/String;
                ((com.cxincx.jz.entity.DetailEntity) o8).remark = ((java.lang.String) o3);
                // DEX operation 973: move-object/from16 v11, v31
                o11 = o31;
                // DEX operation 974: iput-object v11, v2, Lcom/cxincx/jz/setting/auto/parser/ParserModel;->account:Ljava/lang/String;
                ((com.cxincx.jz.setting.auto.parser.ParserModel) o2).account = ((java.lang.String) o11);
                // DEX operation 975: goto/16 :goto_1b
                block = 883; continue dispatch;
            }
            case 976: { // :goto_1d
                // DEX operation 976: iput v11, v8, Lcom/cxincx/jz/entity/DetailEntity;->detailType:I
                ((com.cxincx.jz.entity.DetailEntity) o8).detailType = i11;
                // DEX operation 977: add-int/lit8 v15, v36, -0x2
                i15 = i36 + (-2);
                // DEX operation 978: invoke-interface {v1, v15}, Ljava/util/List;->get(I)Ljava/lang/Object;
                o4 = ((java.util.List) o1).get(i15);
                // DEX operation 980: check-cast v4, Ljava/lang/String;
                o4 = ((java.lang.String) o4);
                // DEX operation 981: iput-object v4, v2, Lcom/cxincx/jz/setting/auto/parser/ParserModel;->account2:Ljava/lang/String;
                ((com.cxincx.jz.setting.auto.parser.ParserModel) o2).account2 = ((java.lang.String) o4);
                // DEX operation 982: iput-object v3, v2, Lcom/cxincx/jz/setting/auto/parser/ParserModel;->shop:Ljava/lang/String;
                ((com.cxincx.jz.setting.auto.parser.ParserModel) o2).shop = ((java.lang.String) o3);
                // DEX operation 983: goto/16 :goto_1b
                block = 883; continue dispatch;
            }
            case 984: { // :cond_43, :goto_1e
                // DEX operation 984: invoke-virtual {v11, v3}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z
                i3 = ((java.lang.String) o11).contains(((java.lang.CharSequence) o3)) ? 1 : 0;
                // DEX operation 986: if-eqz v3, :cond_47
                if (i3 == 0) { block = 1012; continue dispatch; }
                block = 987; continue dispatch;
            }
            case 987: { // 
                // DEX operation 987: const-string v3, "\u5145\u503c"
                o3 = "\u5145\u503c";
                // DEX operation 988: iget-object v6, v8, Lcom/cxincx/jz/entity/DetailEntity;->remark:Ljava/lang/String;
                o6 = ((com.cxincx.jz.entity.DetailEntity) o8).remark;
                // DEX operation 989: invoke-virtual {v3, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z
                i3 = ((java.lang.String) o3).equals(((java.lang.Object) o6)) ? 1 : 0;
                // DEX operation 991: if-nez v3, :cond_44
                if (i3 != 0) { block = 996; continue dispatch; }
                block = 992; continue dispatch;
            }
            case 992: { // 
                // DEX operation 992: const-string v3, "\u4f59\u989d\u5145\u503c"
                o3 = "\u4f59\u989d\u5145\u503c";
                // DEX operation 993: invoke-virtual {v3, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z
                i3 = ((java.lang.String) o3).equals(((java.lang.Object) o7)) ? 1 : 0;
                // DEX operation 995: if-eqz v3, :cond_45
                if (i3 == 0) { block = 998; continue dispatch; }
                block = 996; continue dispatch;
            }
            case 996: { // :cond_44
                // DEX operation 996: move-object/from16 v3, v30
                o3 = o30;
                // DEX operation 997: goto :goto_1f
                block = 1000; continue dispatch;
            }
            case 998: { // :cond_45
                // DEX operation 998: move-object/from16 v3, v30
                o3 = o30;
                // DEX operation 999: goto :goto_20
                block = 1008; continue dispatch;
            }
            case 1000: { // :goto_1f
                // DEX operation 1000: invoke-static {v3, v1}, Lk0/a;->q(Ljava/lang/String;Ljava/util/List;)Z
                i6 = k0.a.q(((java.lang.String) o3), ((java.util.List) o1)) ? 1 : 0;
                // DEX operation 1002: if-eqz v6, :cond_46
                if (i6 == 0) { block = 1008; continue dispatch; }
                block = 1003; continue dispatch;
            }
            case 1003: { // 
                // DEX operation 1003: const/4 v11, 0x2
                i11 = 2;
                // DEX operation 1004: iput v11, v8, Lcom/cxincx/jz/entity/DetailEntity;->detailType:I
                ((com.cxincx.jz.entity.DetailEntity) o8).detailType = i11;
                // DEX operation 1005: iput-object v12, v2, Lcom/cxincx/jz/setting/auto/parser/ParserModel;->account2:Ljava/lang/String;
                ((com.cxincx.jz.setting.auto.parser.ParserModel) o2).account2 = ((java.lang.String) o12);
                // DEX operation 1006: iput-object v5, v2, Lcom/cxincx/jz/setting/auto/parser/ParserModel;->account:Ljava/lang/String;
                ((com.cxincx.jz.setting.auto.parser.ParserModel) o2).account = ((java.lang.String) o5);
                // DEX operation 1007: goto :goto_21
                block = 1048; continue dispatch;
            }
            case 1008: { // :cond_46, :goto_20
                // DEX operation 1008: iput-object v4, v8, Lcom/cxincx/jz/entity/DetailEntity;->remark:Ljava/lang/String;
                ((com.cxincx.jz.entity.DetailEntity) o8).remark = ((java.lang.String) o4);
                // DEX operation 1009: const/4 v6, 0x1
                i6 = 1;
                // DEX operation 1010: iput v6, v8, Lcom/cxincx/jz/entity/DetailEntity;->detailType:I
                ((com.cxincx.jz.entity.DetailEntity) o8).detailType = i6;
                // DEX operation 1011: goto :goto_21
                block = 1048; continue dispatch;
            }
            case 1012: { // :cond_47
                // DEX operation 1012: move-object/from16 v3, v30
                o3 = o30;
                // DEX operation 1013: iget-object v4, v8, Lcom/cxincx/jz/entity/DetailEntity;->remark:Ljava/lang/String;
                o4 = ((com.cxincx.jz.entity.DetailEntity) o8).remark;
                // DEX operation 1014: invoke-static {v4}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z
                i4 = android.text.TextUtils.isEmpty(((java.lang.CharSequence) o4)) ? 1 : 0;
                // DEX operation 1016: if-eqz v4, :cond_4a
                if (i4 == 0) { block = 1048; continue dispatch; }
                block = 1017; continue dispatch;
            }
            case 1017: { // 
                // DEX operation 1017: iput-object v7, v2, Lcom/cxincx/jz/setting/auto/parser/ParserModel;->shop:Ljava/lang/String;
                ((com.cxincx.jz.setting.auto.parser.ParserModel) o2).shop = ((java.lang.String) o7);
                // DEX operation 1018: iput-object v7, v8, Lcom/cxincx/jz/entity/DetailEntity;->remark:Ljava/lang/String;
                ((com.cxincx.jz.entity.DetailEntity) o8).remark = ((java.lang.String) o7);
                // DEX operation 1019: const-string v4, "\u63d0\u73b0"
                o4 = "\u63d0\u73b0";
                // DEX operation 1020: invoke-virtual {v4, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z
                i4 = ((java.lang.String) o4).equals(((java.lang.Object) o7)) ? 1 : 0;
                // DEX operation 1022: const-string v6, "\u4fe1\u7528\u5361\u8fd8\u6b3e-"
                o6 = "\u4fe1\u7528\u5361\u8fd8\u6b3e-";
                // DEX operation 1023: if-nez v4, :cond_48
                if (i4 != 0) { block = 1033; continue dispatch; }
                block = 1024; continue dispatch;
            }
            case 1024: { // 
                // DEX operation 1024: const-string v4, "\u4f59\u989d\u63d0\u73b0"
                o4 = "\u4f59\u989d\u63d0\u73b0";
                // DEX operation 1025: iget-object v7, v8, Lcom/cxincx/jz/entity/DetailEntity;->remark:Ljava/lang/String;
                o7 = ((com.cxincx.jz.entity.DetailEntity) o8).remark;
                // DEX operation 1026: invoke-virtual {v4, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z
                i4 = ((java.lang.String) o4).equals(((java.lang.Object) o7)) ? 1 : 0;
                // DEX operation 1028: if-nez v4, :cond_48
                if (i4 != 0) { block = 1033; continue dispatch; }
                block = 1029; continue dispatch;
            }
            case 1029: { // 
                // DEX operation 1029: iget-object v4, v8, Lcom/cxincx/jz/entity/DetailEntity;->remark:Ljava/lang/String;
                o4 = ((com.cxincx.jz.entity.DetailEntity) o8).remark;
                // DEX operation 1030: invoke-virtual {v4, v6}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z
                i4 = ((java.lang.String) o4).startsWith(((java.lang.String) o6)) ? 1 : 0;
                // DEX operation 1032: if-eqz v4, :cond_4a
                if (i4 == 0) { block = 1048; continue dispatch; }
                block = 1033; continue dispatch;
            }
            case 1033: { // :cond_48
                // DEX operation 1033: invoke-static {v3, v1}, Lk0/a;->q(Ljava/lang/String;Ljava/util/List;)Z
                i4 = k0.a.q(((java.lang.String) o3), ((java.util.List) o1)) ? 1 : 0;
                // DEX operation 1035: if-eqz v4, :cond_4a
                if (i4 == 0) { block = 1048; continue dispatch; }
                block = 1036; continue dispatch;
            }
            case 1036: { // 
                // DEX operation 1036: const/4 v11, 0x2
                i11 = 2;
                // DEX operation 1037: iput v11, v8, Lcom/cxincx/jz/entity/DetailEntity;->detailType:I
                ((com.cxincx.jz.entity.DetailEntity) o8).detailType = i11;
                // DEX operation 1038: iget-object v4, v8, Lcom/cxincx/jz/entity/DetailEntity;->remark:Ljava/lang/String;
                o4 = ((com.cxincx.jz.entity.DetailEntity) o8).remark;
                // DEX operation 1039: invoke-virtual {v4, v6}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z
                i4 = ((java.lang.String) o4).startsWith(((java.lang.String) o6)) ? 1 : 0;
                // DEX operation 1041: if-eqz v4, :cond_4a
                if (i4 == 0) { block = 1048; continue dispatch; }
                block = 1042; continue dispatch;
            }
            case 1042: { // 
                // DEX operation 1042: iget-object v4, v8, Lcom/cxincx/jz/entity/DetailEntity;->remark:Ljava/lang/String;
                o4 = ((com.cxincx.jz.entity.DetailEntity) o8).remark;
                // DEX operation 1043: invoke-virtual {v4, v6, v5}, Ljava/lang/String;->replace(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;
                o4 = ((java.lang.String) o4).replace(((java.lang.CharSequence) o6), ((java.lang.CharSequence) o5));
                // DEX operation 1045: iput-object v4, v2, Lcom/cxincx/jz/setting/auto/parser/ParserModel;->account2:Ljava/lang/String;
                ((com.cxincx.jz.setting.auto.parser.ParserModel) o2).account2 = ((java.lang.String) o4);
                // DEX operation 1046: goto :goto_21
                block = 1048; continue dispatch;
            }
            case 1047: { // :cond_49
                // DEX operation 1047: move-object/from16 v3, v30
                o3 = o30;
                block = 1048; continue dispatch;
            }
            case 1048: { // :cond_4a, :goto_21
                // DEX operation 1048: move-object/from16 v30, v3
                o30 = o3;
                // DEX operation 1049: goto/16 :goto_1b
                block = 883; continue dispatch;
            }
            case 1050: { // :goto_22
                // DEX operation 1050: iget-boolean v3, v0, La4/e;->a:Z
                i3 = ((com.cxincx.jz.setting.auto.billparser.e) o0).f38a ? 1 : 0;
                // DEX operation 1051: if-nez v3, :cond_4b
                if (i3 != 0) { block = 1073; continue dispatch; }
                block = 1052; continue dispatch;
            }
            case 1052: { // 
                // DEX operation 1052: const-string v3, "\u6210\u529f\u8f6c\u5165"
                o3 = "\u6210\u529f\u8f6c\u5165";
                // DEX operation 1053: move-object/from16 v31, v7
                o31 = o7;
                // DEX operation 1054: move-object/from16 v7, v35
                o7 = o35;
                // DEX operation 1055: invoke-virtual {v7, v3}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z
                i3 = ((java.lang.String) o7).startsWith(((java.lang.String) o3)) ? 1 : 0;
                // DEX operation 1057: if-eqz v3, :cond_4c
                if (i3 == 0) { block = 1075; continue dispatch; }
                block = 1058; continue dispatch;
            }
            case 1058: { // 
                // DEX operation 1058: invoke-virtual {v7, v10}, Ljava/lang/String;->endsWith(Ljava/lang/String;)Z
                i3 = ((java.lang.String) o7).endsWith(((java.lang.String) o10)) ? 1 : 0;
                // DEX operation 1060: if-eqz v3, :cond_4c
                if (i3 == 0) { block = 1075; continue dispatch; }
                block = 1061; continue dispatch;
            }
            case 1061: { // 
                // DEX operation 1061: invoke-static {v7}, Lq2/d;->i(Ljava/lang/String;)Ljava/lang/String;
                o3 = com.cxincx.jz.core.util.d.i(((java.lang.String) o7));
                // DEX operation 1063: invoke-static {v3}, La4/e;->t(Ljava/lang/String;)Z
                i4 = com.cxincx.jz.setting.auto.billparser.e.t(((java.lang.String) o3)) ? 1 : 0;
                // DEX operation 1065: if-eqz v4, :cond_3c
                if (i4 == 0) { block = 883; continue dispatch; }
                block = 1066; continue dispatch;
            }
            case 1066: { // 
                // DEX operation 1066: invoke-virtual {v0, v8, v3}, La4/e;->m(Lcom/cxincx/jz/entity/DetailEntity;Ljava/lang/String;)V
                ((com.cxincx.jz.setting.auto.billparser.e) o0).m(((com.cxincx.jz.entity.DetailEntity) o8), ((java.lang.String) o3));
                // DEX operation 1067: const/4 v3, 0x2
                i3 = 2;
                // DEX operation 1068: iput v3, v8, Lcom/cxincx/jz/entity/DetailEntity;->detailType:I
                ((com.cxincx.jz.entity.DetailEntity) o8).detailType = i3;
                // DEX operation 1069: iput-object v11, v2, Lcom/cxincx/jz/setting/auto/parser/ParserModel;->account2:Ljava/lang/String;
                ((com.cxincx.jz.setting.auto.parser.ParserModel) o2).account2 = ((java.lang.String) o11);
                // DEX operation 1070: const-string v3, "\u8f6c\u5165\u4f59\u989d\u5b9d"
                o3 = "\u8f6c\u5165\u4f59\u989d\u5b9d";
                // DEX operation 1071: iput-object v3, v2, Lcom/cxincx/jz/setting/auto/parser/ParserModel;->shop:Ljava/lang/String;
                ((com.cxincx.jz.setting.auto.parser.ParserModel) o2).shop = ((java.lang.String) o3);
                // DEX operation 1072: goto/16 :goto_1b
                block = 883; continue dispatch;
            }
            case 1073: { // :cond_4b
                // DEX operation 1073: move-object/from16 v31, v7
                o31 = o7;
                // DEX operation 1074: move-object/from16 v7, v35
                o7 = o35;
                block = 1075; continue dispatch;
            }
            case 1075: { // :cond_4c
                // DEX operation 1075: iget-boolean v3, v0, La4/e;->a:Z
                i3 = ((com.cxincx.jz.setting.auto.billparser.e) o0).f38a ? 1 : 0;
                // DEX operation 1076: if-nez v3, :cond_4f
                if (i3 != 0) { block = 1111; continue dispatch; }
                block = 1077; continue dispatch;
            }
            case 1077: { // 
                // DEX operation 1077: const-string v3, "\u652f\u51fa:"
                o3 = "\u652f\u51fa:";
                // DEX operation 1078: invoke-virtual {v3, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z
                i3 = ((java.lang.String) o3).equals(((java.lang.Object) o7)) ? 1 : 0;
                // DEX operation 1080: if-nez v3, :cond_4d
                if (i3 != 0) { block = 1085; continue dispatch; }
                block = 1081; continue dispatch;
            }
            case 1081: { // 
                // DEX operation 1081: const-string v3, "\u6536\u5165:"
                o3 = "\u6536\u5165:";
                // DEX operation 1082: invoke-virtual {v3, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z
                i3 = ((java.lang.String) o3).equals(((java.lang.Object) o7)) ? 1 : 0;
                // DEX operation 1084: if-eqz v3, :cond_4f
                if (i3 == 0) { block = 1111; continue dispatch; }
                block = 1085; continue dispatch;
            }
            case 1085: { // :cond_4d
                // DEX operation 1085: if-eqz v19, :cond_4f
                if (i19 == 0) { block = 1111; continue dispatch; }
                block = 1086; continue dispatch;
            }
            case 1086: { // 
                // DEX operation 1086: add-int/lit8 v15, v36, 0x1
                i15 = i36 + (1);
                // DEX operation 1087: invoke-interface {v1, v15}, Ljava/util/List;->get(I)Ljava/lang/Object;
                o3 = ((java.util.List) o1).get(i15);
                // DEX operation 1089: check-cast v3, Ljava/lang/String;
                o3 = ((java.lang.String) o3);
                // DEX operation 1090: invoke-virtual {v3, v10, v5}, Ljava/lang/String;->replace(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;
                o3 = ((java.lang.String) o3).replace(((java.lang.CharSequence) o10), ((java.lang.CharSequence) o5));
                // DEX operation 1092: invoke-static {v3}, La4/e;->t(Ljava/lang/String;)Z
                i4 = com.cxincx.jz.setting.auto.billparser.e.t(((java.lang.String) o3)) ? 1 : 0;
                // DEX operation 1094: if-eqz v4, :cond_4e
                if (i4 == 0) { block = 1103; continue dispatch; }
                block = 1095; continue dispatch;
            }
            case 1095: { // 
                // DEX operation 1095: invoke-virtual {v0, v8, v3}, La4/e;->m(Lcom/cxincx/jz/entity/DetailEntity;Ljava/lang/String;)V
                ((com.cxincx.jz.setting.auto.billparser.e) o0).m(((com.cxincx.jz.entity.DetailEntity) o8), ((java.lang.String) o3));
                // DEX operation 1096: const-string v3, "\u652f\u51fa:"
                o3 = "\u652f\u51fa:";
                // DEX operation 1097: invoke-virtual {v3, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z
                i3 = ((java.lang.String) o3).equals(((java.lang.Object) o7)) ? 1 : 0;
                // DEX operation 1099: const/16 v18, 0x1
                i18 = 1;
                // DEX operation 1100: xor-int/lit8 v3, v3, 0x1
                i3 = i3 ^ 1;
                // DEX operation 1101: iput v3, v8, Lcom/cxincx/jz/entity/DetailEntity;->detailType:I
                ((com.cxincx.jz.entity.DetailEntity) o8).detailType = i3;
                // DEX operation 1102: goto :goto_23
                block = 1104; continue dispatch;
            }
            case 1103: { // :cond_4e
                // DEX operation 1103: move/from16 v15, v36
                i15 = i36;
                block = 1104; continue dispatch;
            }
            case 1104: { // :goto_23
                // DEX operation 1104: move/from16 v10, v20
                i10 = i20;
                // DEX operation 1105: move-object/from16 v9, v23
                o9 = o23;
                // DEX operation 1106: move-object/from16 v4, v24
                o4 = o24;
                // DEX operation 1107: move-object/from16 v32, v26
                o32 = o26;
                block = 1108; continue dispatch;
            }
            case 1108: { // :goto_24
                // DEX operation 1108: const/4 v3, 0x0
                i3 = 0;
                o3 = null;
                block = 1109; continue dispatch;
            }
            case 1109: { // :goto_25
                // DEX operation 1109: const/4 v6, 0x1
                i6 = 1;
                // DEX operation 1110: goto/16 :goto_3e
                block = 2368; continue dispatch;
            }
            case 1111: { // :cond_4f
                // DEX operation 1111: const-string v3, "\u4ed8\u6b3e\u65b9\u5f0f"
                o3 = "\u4ed8\u6b3e\u65b9\u5f0f";
                // DEX operation 1112: invoke-virtual {v3, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z
                i3 = ((java.lang.String) o3).equals(((java.lang.Object) o7)) ? 1 : 0;
                // DEX operation 1114: if-nez v3, :cond_51
                if (i3 != 0) { block = 1142; continue dispatch; }
                block = 1115; continue dispatch;
            }
            case 1115: { // 
                // DEX operation 1115: const-string v3, "\u9000\u6b3e\u65b9\u5f0f"
                o3 = "\u9000\u6b3e\u65b9\u5f0f";
                // DEX operation 1116: invoke-virtual {v3, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z
                i3 = ((java.lang.String) o3).equals(((java.lang.Object) o7)) ? 1 : 0;
                // DEX operation 1118: if-nez v3, :cond_51
                if (i3 != 0) { block = 1142; continue dispatch; }
                block = 1119; continue dispatch;
            }
            case 1119: { // 
                // DEX operation 1119: const-string v3, "\u4ed8\u6b3e\u4fe1\u606f"
                o3 = "\u4ed8\u6b3e\u4fe1\u606f";
                // DEX operation 1120: invoke-virtual {v3, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z
                i3 = ((java.lang.String) o3).equals(((java.lang.Object) o7)) ? 1 : 0;
                // DEX operation 1122: if-nez v3, :cond_51
                if (i3 != 0) { block = 1142; continue dispatch; }
                block = 1123; continue dispatch;
            }
            case 1123: { // 
                // DEX operation 1123: const-string v3, "\u4ea4\u6613\u65b9\u5f0f"
                o3 = "\u4ea4\u6613\u65b9\u5f0f";
                // DEX operation 1124: invoke-virtual {v3, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z
                i3 = ((java.lang.String) o3).equals(((java.lang.Object) o7)) ? 1 : 0;
                // DEX operation 1126: if-nez v3, :cond_51
                if (i3 != 0) { block = 1142; continue dispatch; }
                block = 1127; continue dispatch;
            }
            case 1127: { // 
                // DEX operation 1127: const-string v3, "\u6536\u6b3e\u65b9\u5f0f"
                o3 = "\u6536\u6b3e\u65b9\u5f0f";
                // DEX operation 1128: invoke-virtual {v3, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z
                i3 = ((java.lang.String) o3).equals(((java.lang.Object) o7)) ? 1 : 0;
                // DEX operation 1130: if-nez v3, :cond_51
                if (i3 != 0) { block = 1142; continue dispatch; }
                block = 1131; continue dispatch;
            }
            case 1131: { // 
                // DEX operation 1131: const-string v3, "\u9000\u6b3e\u5230"
                o3 = "\u9000\u6b3e\u5230";
                // DEX operation 1132: invoke-virtual {v3, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z
                i3 = ((java.lang.String) o3).equals(((java.lang.Object) o7)) ? 1 : 0;
                // DEX operation 1134: if-nez v3, :cond_51
                if (i3 != 0) { block = 1142; continue dispatch; }
                block = 1135; continue dispatch;
            }
            case 1135: { // 
                // DEX operation 1135: const-string v3, "\u51bb\u7ed3\u65b9\u5f0f"
                o3 = "\u51bb\u7ed3\u65b9\u5f0f";
                // DEX operation 1136: invoke-virtual {v3, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z
                i3 = ((java.lang.String) o3).equals(((java.lang.Object) o7)) ? 1 : 0;
                // DEX operation 1138: if-eqz v3, :cond_50
                if (i3 == 0) { block = 1140; continue dispatch; }
                block = 1139; continue dispatch;
            }
            case 1139: { // 
                // DEX operation 1139: goto :goto_26
                block = 1142; continue dispatch;
            }
            case 1140: { // :cond_50
                // DEX operation 1140: move-object/from16 v10, v26
                o10 = o26;
                // DEX operation 1141: goto/16 :goto_2a
                block = 1327; continue dispatch;
            }
            case 1142: { // :cond_51, :goto_26
                // DEX operation 1142: if-eqz v19, :cond_50
                if (i19 == 0) { block = 1140; continue dispatch; }
                block = 1143; continue dispatch;
            }
            case 1143: { // 
                // DEX operation 1143: add-int/lit8 v15, v36, 0x1
                i15 = i36 + (1);
                // DEX operation 1144: invoke-interface {v1, v15}, Ljava/util/List;->get(I)Ljava/lang/Object;
                o3 = ((java.util.List) o1).get(i15);
                // DEX operation 1146: const-string v4, "\u5e2e\u52a9"
                o4 = "\u5e2e\u52a9";
                // DEX operation 1147: invoke-virtual {v4, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z
                i3 = ((java.lang.String) o4).equals(((java.lang.Object) o3)) ? 1 : 0;
                // DEX operation 1149: if-eqz v3, :cond_52
                if (i3 == 0) { block = 1155; continue dispatch; }
                block = 1150; continue dispatch;
            }
            case 1150: { // 
                // DEX operation 1150: add-int/lit8 v3, v36, 0x2
                i3 = i36 + (2);
                // DEX operation 1151: invoke-interface {v1}, Ljava/util/List;->size()I
                i4 = ((java.util.List) o1).size();
                // DEX operation 1153: if-ge v3, v4, :cond_52
                if (i3 >= i4) { block = 1155; continue dispatch; }
                block = 1154; continue dispatch;
            }
            case 1154: { // 
                // DEX operation 1154: goto :goto_27
                block = 1156; continue dispatch;
            }
            case 1155: { // :cond_52
                // DEX operation 1155: move/from16 v15, v36
                i15 = i36;
                block = 1156; continue dispatch;
            }
            case 1156: { // :goto_27
                // DEX operation 1156: add-int/lit8 v3, v15, 0x1
                i3 = i15 + (1);
                // DEX operation 1157: invoke-interface {v1, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;
                o4 = ((java.util.List) o1).get(i3);
                // DEX operation 1159: check-cast v4, Ljava/lang/String;
                o4 = ((java.lang.String) o4);
                // DEX operation 1160: invoke-virtual {v4}, Ljava/lang/String;->trim()Ljava/lang/String;
                o4 = ((java.lang.String) o4).trim();
                // DEX operation 1162: iput-object v4, v2, Lcom/cxincx/jz/setting/auto/parser/ParserModel;->account:Ljava/lang/String;
                ((com.cxincx.jz.setting.auto.parser.ParserModel) o2).account = ((java.lang.String) o4);
                // DEX operation 1163: const-string v4, "\u4ea4\u6613\u65b9\u5f0f"
                o4 = "\u4ea4\u6613\u65b9\u5f0f";
                // DEX operation 1164: invoke-virtual {v4, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z
                i4 = ((java.lang.String) o4).equals(((java.lang.Object) o7)) ? 1 : 0;
                // DEX operation 1166: if-eqz v4, :cond_54
                if (i4 == 0) { block = 1226; continue dispatch; }
                block = 1167; continue dispatch;
            }
            case 1167: { // 
                // DEX operation 1167: add-int/lit8 v4, v15, 0x4
                i4 = i15 + (4);
                // DEX operation 1168: invoke-interface {v1}, Ljava/util/List;->size()I
                i6 = ((java.util.List) o1).size();
                // DEX operation 1170: if-ge v4, v6, :cond_54
                if (i4 >= i6) { block = 1226; continue dispatch; }
                block = 1171; continue dispatch;
            }
            case 1171: { // 
                // DEX operation 1171: add-int/lit8 v6, v15, 0x2
                i6 = i15 + (2);
                // DEX operation 1172: invoke-interface {v1, v6}, Ljava/util/List;->get(I)Ljava/lang/Object;
                o9 = ((java.util.List) o1).get(i6);
                // DEX operation 1174: check-cast v9, Ljava/lang/String;
                o9 = ((java.lang.String) o9);
                // DEX operation 1175: invoke-virtual {v9, v14}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z
                i9 = ((java.lang.String) o9).startsWith(((java.lang.String) o14)) ? 1 : 0;
                // DEX operation 1177: if-eqz v9, :cond_53
                if (i9 == 0) { block = 1224; continue dispatch; }
                block = 1178; continue dispatch;
            }
            case 1178: { // 
                // DEX operation 1178: invoke-interface {v1, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;
                o9 = ((java.util.List) o1).get(i4);
                // DEX operation 1180: check-cast v9, Ljava/lang/String;
                o9 = ((java.lang.String) o9);
                // DEX operation 1181: invoke-virtual {v9, v14}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z
                i9 = ((java.lang.String) o9).startsWith(((java.lang.String) o14)) ? 1 : 0;
                // DEX operation 1183: if-eqz v9, :cond_53
                if (i9 == 0) { block = 1224; continue dispatch; }
                block = 1184; continue dispatch;
            }
            case 1184: { // 
                // DEX operation 1184: invoke-interface {v1, v6}, Ljava/util/List;->get(I)Ljava/lang/Object;
                o6 = ((java.util.List) o1).get(i6);
                // DEX operation 1186: check-cast v6, Ljava/lang/String;
                o6 = ((java.lang.String) o6);
                // DEX operation 1187: invoke-virtual {v6, v14, v5}, Ljava/lang/String;->replace(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;
                o6 = ((java.lang.String) o6).replace(((java.lang.CharSequence) o14), ((java.lang.CharSequence) o5));
                // DEX operation 1189: invoke-interface {v1, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;
                o4 = ((java.util.List) o1).get(i4);
                // DEX operation 1191: check-cast v4, Ljava/lang/String;
                o4 = ((java.lang.String) o4);
                // DEX operation 1192: invoke-virtual {v4, v14, v5}, Ljava/lang/String;->replace(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;
                o4 = ((java.lang.String) o4).replace(((java.lang.CharSequence) o14), ((java.lang.CharSequence) o5));
                // DEX operation 1194: invoke-static {v6}, La4/e;->t(Ljava/lang/String;)Z
                i5 = com.cxincx.jz.setting.auto.billparser.e.t(((java.lang.String) o6)) ? 1 : 0;
                // DEX operation 1196: if-eqz v5, :cond_53
                if (i5 == 0) { block = 1224; continue dispatch; }
                block = 1197; continue dispatch;
            }
            case 1197: { // 
                // DEX operation 1197: invoke-static {v4}, La4/e;->t(Ljava/lang/String;)Z
                i5 = com.cxincx.jz.setting.auto.billparser.e.t(((java.lang.String) o4)) ? 1 : 0;
                // DEX operation 1199: if-eqz v5, :cond_53
                if (i5 == 0) { block = 1224; continue dispatch; }
                block = 1200; continue dispatch;
            }
            case 1200: { // 
                // DEX operation 1200: new-instance v5, Ljava/util/ArrayList;
                o5 = new java.util.ArrayList(i11 = 2);
                // DEX operation 1203: iput-object v5, v2, Lcom/cxincx/jz/setting/auto/parser/ParserModel;->multiAccount:Ljava/util/List;
                ((com.cxincx.jz.setting.auto.parser.ParserModel) o2).multiAccount = ((java.util.List) o5);
                // DEX operation 1204: new-instance v9, La4/g;
                o9 = new com.cxincx.jz.setting.auto.billparser.g((String) (o3 = (String) ((java.util.List) o1).get(i3)), d10 = com.cxincx.jz.core.util.d.B((String) o6));
                // DEX operation 1211: invoke-virtual {v5, v9}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z
                ((java.util.ArrayList) o5).add(((java.lang.Object) o9));
                // DEX operation 1212: iget-object v3, v2, Lcom/cxincx/jz/setting/auto/parser/ParserModel;->multiAccount:Ljava/util/List;
                o3 = ((com.cxincx.jz.setting.auto.parser.ParserModel) o2).multiAccount;
                // DEX operation 1213: new-instance v5, La4/g;
                o5 = new com.cxincx.jz.setting.auto.billparser.g((String) (o6 = (String) ((java.util.List) o1).get(i6 = i15 + 3)), d9 = com.cxincx.jz.core.util.d.B((String) o4));
                // DEX operation 1221: invoke-interface {v3, v5}, Ljava/util/List;->add(Ljava/lang/Object;)Z
                ((java.util.List) o3).add(((java.lang.Object) o5));
                // DEX operation 1222: const/4 v3, 0x0
                i3 = 0;
                o3 = null;
                // DEX operation 1223: iput-object v3, v2, Lcom/cxincx/jz/setting/auto/parser/ParserModel;->account:Ljava/lang/String;
                ((com.cxincx.jz.setting.auto.parser.ParserModel) o2).account = ((java.lang.String) o3);
                block = 1224; continue dispatch;
            }
            case 1224: { // :cond_53
                // DEX operation 1224: move-object/from16 v10, v26
                o10 = o26;
                // DEX operation 1225: goto/16 :goto_28
                block = 1313; continue dispatch;
            }
            case 1226: { // :cond_54
                // DEX operation 1226: add-int/lit8 v4, v15, 0x2
                i4 = i15 + (2);
                // DEX operation 1227: invoke-interface {v1}, Ljava/util/List;->size()I
                i6 = ((java.util.List) o1).size();
                // DEX operation 1229: if-ge v4, v6, :cond_53
                if (i4 >= i6) { block = 1224; continue dispatch; }
                block = 1230; continue dispatch;
            }
            case 1230: { // 
                // DEX operation 1230: invoke-interface {v1, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;
                o6 = ((java.util.List) o1).get(i3);
                // DEX operation 1232: check-cast v6, Ljava/lang/String;
                o6 = ((java.lang.String) o6);
                // DEX operation 1233: invoke-virtual {v6, v13}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z
                i6 = ((java.lang.String) o6).contains(((java.lang.CharSequence) o13)) ? 1 : 0;
                // DEX operation 1235: if-eqz v6, :cond_53
                if (i6 == 0) { block = 1224; continue dispatch; }
                block = 1236; continue dispatch;
            }
            case 1236: { // 
                // DEX operation 1236: invoke-interface {v1, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;
                o6 = ((java.util.List) o1).get(i4);
                // DEX operation 1238: check-cast v6, Ljava/lang/String;
                o6 = ((java.lang.String) o6);
                // DEX operation 1239: invoke-virtual {v6, v13}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z
                i6 = ((java.lang.String) o6).contains(((java.lang.CharSequence) o13)) ? 1 : 0;
                // DEX operation 1241: if-eqz v6, :cond_53
                if (i6 == 0) { block = 1224; continue dispatch; }
                block = 1242; continue dispatch;
            }
            case 1242: { // 
                // DEX operation 1242: invoke-interface {v1, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;
                o6 = ((java.util.List) o1).get(i3);
                // DEX operation 1244: check-cast v6, Ljava/lang/String;
                o6 = ((java.lang.String) o6);
                // DEX operation 1245: move-object/from16 v10, v26
                o10 = o26;
                // DEX operation 1246: invoke-virtual {v6, v10}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z
                i6 = ((java.lang.String) o6).contains(((java.lang.CharSequence) o10)) ? 1 : 0;
                // DEX operation 1248: if-eqz v6, :cond_55
                if (i6 == 0) { block = 1313; continue dispatch; }
                block = 1249; continue dispatch;
            }
            case 1249: { // 
                // DEX operation 1249: invoke-interface {v1, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;
                o6 = ((java.util.List) o1).get(i4);
                // DEX operation 1251: check-cast v6, Ljava/lang/String;
                o6 = ((java.lang.String) o6);
                // DEX operation 1252: invoke-virtual {v6, v10}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z
                i6 = ((java.lang.String) o6).contains(((java.lang.CharSequence) o10)) ? 1 : 0;
                // DEX operation 1254: if-eqz v6, :cond_55
                if (i6 == 0) { block = 1313; continue dispatch; }
                block = 1255; continue dispatch;
            }
            case 1255: { // 
                // DEX operation 1255: invoke-interface {v1, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;
                o6 = ((java.util.List) o1).get(i3);
                // DEX operation 1257: check-cast v6, Ljava/lang/String;
                o6 = ((java.lang.String) o6);
                // DEX operation 1258: invoke-interface {v1, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;
                o9 = ((java.util.List) o1).get(i3);
                // DEX operation 1260: check-cast v9, Ljava/lang/String;
                o9 = ((java.lang.String) o9);
                // DEX operation 1261: invoke-virtual {v9, v10}, Ljava/lang/String;->indexOf(Ljava/lang/String;)I
                i9 = ((java.lang.String) o9).indexOf(((java.lang.String) o10));
                // DEX operation 1263: const/4 v11, 0x0
                i11 = 0;
                o11 = null;
                // DEX operation 1264: invoke-virtual {v6, v11, v9}, Ljava/lang/String;->substring(II)Ljava/lang/String;
                o6 = ((java.lang.String) o6).substring(i11, i9);
                // DEX operation 1266: invoke-interface {v1, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;
                o9 = ((java.util.List) o1).get(i4);
                // DEX operation 1268: check-cast v9, Ljava/lang/String;
                o9 = ((java.lang.String) o9);
                // DEX operation 1269: invoke-interface {v1, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;
                o13 = ((java.util.List) o1).get(i4);
                // DEX operation 1271: check-cast v13, Ljava/lang/String;
                o13 = ((java.lang.String) o13);
                // DEX operation 1272: invoke-virtual {v13, v10}, Ljava/lang/String;->indexOf(Ljava/lang/String;)I
                i13 = ((java.lang.String) o13).indexOf(((java.lang.String) o10));
                // DEX operation 1274: invoke-virtual {v9, v11, v13}, Ljava/lang/String;->substring(II)Ljava/lang/String;
                o9 = ((java.lang.String) o9).substring(i11, i13);
                // DEX operation 1276: invoke-interface {v1, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;
                o3 = ((java.util.List) o1).get(i3);
                // DEX operation 1278: check-cast v3, Ljava/lang/String;
                o3 = ((java.lang.String) o3);
                // DEX operation 1279: invoke-virtual {v3, v6, v5}, Ljava/lang/String;->replace(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;
                o3 = ((java.lang.String) o3).replace(((java.lang.CharSequence) o6), ((java.lang.CharSequence) o5));
                // DEX operation 1281: invoke-virtual {v3, v10, v5}, Ljava/lang/String;->replace(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;
                o3 = ((java.lang.String) o3).replace(((java.lang.CharSequence) o10), ((java.lang.CharSequence) o5));
                // DEX operation 1283: invoke-interface {v1, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;
                o4 = ((java.util.List) o1).get(i4);
                // DEX operation 1285: check-cast v4, Ljava/lang/String;
                o4 = ((java.lang.String) o4);
                // DEX operation 1286: invoke-virtual {v4, v9, v5}, Ljava/lang/String;->replace(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;
                o4 = ((java.lang.String) o4).replace(((java.lang.CharSequence) o9), ((java.lang.CharSequence) o5));
                // DEX operation 1288: invoke-virtual {v4, v10, v5}, Ljava/lang/String;->replace(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;
                o4 = ((java.lang.String) o4).replace(((java.lang.CharSequence) o10), ((java.lang.CharSequence) o5));
                // DEX operation 1290: invoke-static {v3}, La4/e;->t(Ljava/lang/String;)Z
                i5 = com.cxincx.jz.setting.auto.billparser.e.t(((java.lang.String) o3)) ? 1 : 0;
                // DEX operation 1292: if-eqz v5, :cond_55
                if (i5 == 0) { block = 1313; continue dispatch; }
                block = 1293; continue dispatch;
            }
            case 1293: { // 
                // DEX operation 1293: invoke-static {v4}, La4/e;->t(Ljava/lang/String;)Z
                i5 = com.cxincx.jz.setting.auto.billparser.e.t(((java.lang.String) o4)) ? 1 : 0;
                // DEX operation 1295: if-eqz v5, :cond_55
                if (i5 == 0) { block = 1313; continue dispatch; }
                block = 1296; continue dispatch;
            }
            case 1296: { // 
                // DEX operation 1296: new-instance v5, Ljava/util/ArrayList;
                o5 = new java.util.ArrayList(i11 = 2);
                // DEX operation 1299: iput-object v5, v2, Lcom/cxincx/jz/setting/auto/parser/ParserModel;->multiAccount:Ljava/util/List;
                ((com.cxincx.jz.setting.auto.parser.ParserModel) o2).multiAccount = ((java.util.List) o5);
                // DEX operation 1300: new-instance v11, La4/g;
                o11 = new com.cxincx.jz.setting.auto.billparser.g((String) o6, d13 = com.cxincx.jz.core.util.d.B((String) o3));
                // DEX operation 1304: invoke-virtual {v5, v11}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z
                ((java.util.ArrayList) o5).add(((java.lang.Object) o11));
                // DEX operation 1305: iget-object v3, v2, Lcom/cxincx/jz/setting/auto/parser/ParserModel;->multiAccount:Ljava/util/List;
                o3 = ((com.cxincx.jz.setting.auto.parser.ParserModel) o2).multiAccount;
                // DEX operation 1306: new-instance v5, La4/g;
                o5 = new com.cxincx.jz.setting.auto.billparser.g((String) o9, d13 = com.cxincx.jz.core.util.d.B((String) o4));
                // DEX operation 1310: invoke-interface {v3, v5}, Ljava/util/List;->add(Ljava/lang/Object;)Z
                ((java.util.List) o3).add(((java.lang.Object) o5));
                // DEX operation 1311: const/4 v3, 0x0
                i3 = 0;
                o3 = null;
                // DEX operation 1312: iput-object v3, v2, Lcom/cxincx/jz/setting/auto/parser/ParserModel;->account:Ljava/lang/String;
                ((com.cxincx.jz.setting.auto.parser.ParserModel) o2).account = ((java.lang.String) o3);
                block = 1313; continue dispatch;
            }
            case 1313: { // :cond_55, :goto_28
                // DEX operation 1313: const-string v3, "\u4ed8\u6b3e"
                o3 = "\u4ed8\u6b3e";
                // DEX operation 1314: invoke-virtual {v7, v3}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z
                i3 = ((java.lang.String) o7).contains(((java.lang.CharSequence) o3)) ? 1 : 0;
                // DEX operation 1316: if-eqz v3, :cond_56
                if (i3 == 0) { block = 1322; continue dispatch; }
                block = 1317; continue dispatch;
            }
            case 1317: { // 
                // DEX operation 1317: iget v3, v8, Lcom/cxincx/jz/entity/DetailEntity;->detailType:I
                i3 = ((com.cxincx.jz.entity.DetailEntity) o8).detailType;
                // DEX operation 1318: const/4 v6, 0x1
                i6 = 1;
                // DEX operation 1319: if-ne v3, v6, :cond_56
                if (i3 != i6) { block = 1322; continue dispatch; }
                block = 1320; continue dispatch;
            }
            case 1320: { // 
                // DEX operation 1320: const/4 v5, 0x0
                i5 = 0;
                o5 = null;
                // DEX operation 1321: iput v5, v8, Lcom/cxincx/jz/entity/DetailEntity;->detailType:I
                ((com.cxincx.jz.entity.DetailEntity) o8).detailType = i5;
                block = 1322; continue dispatch;
            }
            case 1322: { // :cond_56, :goto_29
                // DEX operation 1322: move-object/from16 v32, v10
                o32 = o10;
                // DEX operation 1323: move/from16 v10, v20
                i10 = i20;
                // DEX operation 1324: move-object/from16 v9, v23
                o9 = o23;
                // DEX operation 1325: move-object/from16 v4, v24
                o4 = o24;
                // DEX operation 1326: goto/16 :goto_24
                block = 1108; continue dispatch;
            }
            case 1327: { // :goto_2a
                // DEX operation 1327: const-string v3, "\u521b\u5efa\u65f6\u95f4"
                o3 = "\u521b\u5efa\u65f6\u95f4";
                // DEX operation 1328: invoke-virtual {v3, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z
                i3 = ((java.lang.String) o3).equals(((java.lang.Object) o7)) ? 1 : 0;
                // DEX operation 1330: if-nez v3, :cond_57
                if (i3 != 0) { block = 1351; continue dispatch; }
                block = 1331; continue dispatch;
            }
            case 1331: { // 
                // DEX operation 1331: const-string v3, "\u652f\u4ed8\u65f6\u95f4"
                o3 = "\u652f\u4ed8\u65f6\u95f4";
                // DEX operation 1332: invoke-virtual {v3, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z
                i3 = ((java.lang.String) o3).equals(((java.lang.Object) o7)) ? 1 : 0;
                // DEX operation 1334: if-nez v3, :cond_57
                if (i3 != 0) { block = 1351; continue dispatch; }
                block = 1335; continue dispatch;
            }
            case 1335: { // 
                // DEX operation 1335: const-string v3, "\u4ea4\u6613\u65f6\u95f4"
                o3 = "\u4ea4\u6613\u65f6\u95f4";
                // DEX operation 1336: invoke-virtual {v3, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z
                i3 = ((java.lang.String) o3).equals(((java.lang.Object) o7)) ? 1 : 0;
                // DEX operation 1338: if-nez v3, :cond_57
                if (i3 != 0) { block = 1351; continue dispatch; }
                block = 1339; continue dispatch;
            }
            case 1339: { // 
                // DEX operation 1339: const-string v3, "\u6536\u6b3e\u65f6\u95f4"
                o3 = "\u6536\u6b3e\u65f6\u95f4";
                // DEX operation 1340: invoke-virtual {v3, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z
                i3 = ((java.lang.String) o3).equals(((java.lang.Object) o7)) ? 1 : 0;
                // DEX operation 1342: if-nez v3, :cond_57
                if (i3 != 0) { block = 1351; continue dispatch; }
                block = 1343; continue dispatch;
            }
            case 1343: { // 
                // DEX operation 1343: const-string v3, "\u65f6\u95f4"
                o3 = "\u65f6\u95f4";
                // DEX operation 1344: invoke-virtual {v3, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z
                i3 = ((java.lang.String) o3).equals(((java.lang.Object) o7)) ? 1 : 0;
                // DEX operation 1346: if-nez v3, :cond_57
                if (i3 != 0) { block = 1351; continue dispatch; }
                block = 1347; continue dispatch;
            }
            case 1347: { // 
                // DEX operation 1347: const-string v3, "\u65f6\u95f4:"
                o3 = "\u65f6\u95f4:";
                // DEX operation 1348: invoke-virtual {v3, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z
                i3 = ((java.lang.String) o3).equals(((java.lang.Object) o7)) ? 1 : 0;
                // DEX operation 1350: if-eqz v3, :cond_5b
                if (i3 == 0) { block = 1380; continue dispatch; }
                block = 1351; continue dispatch;
            }
            case 1351: { // :cond_57
                // DEX operation 1351: if-eqz v19, :cond_5b
                if (i19 == 0) { block = 1380; continue dispatch; }
                block = 1352; continue dispatch;
            }
            case 1352: { // 
                // DEX operation 1352: const-string v3, "\u521b\u5efa\u65f6\u95f4"
                o3 = "\u521b\u5efa\u65f6\u95f4";
                // DEX operation 1353: invoke-virtual {v3, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z
                i3 = ((java.lang.String) o3).equals(((java.lang.Object) o7)) ? 1 : 0;
                // DEX operation 1355: if-eqz v3, :cond_58
                if (i3 == 0) { block = 1360; continue dispatch; }
                block = 1356; continue dispatch;
            }
            case 1356: { // 
                // DEX operation 1356: iget-object v3, v8, Lcom/cxincx/jz/entity/DetailEntity;->time:Ljava/util/Date;
                o3 = ((com.cxincx.jz.entity.DetailEntity) o8).time;
                // DEX operation 1357: if-eqz v3, :cond_58
                if (o3 == null) { block = 1360; continue dispatch; }
                block = 1358; continue dispatch;
            }
            case 1358: { // 
                // DEX operation 1358: add-int/lit8 v15, v36, 0x1
                i15 = i36 + (1);
                // DEX operation 1359: goto :goto_29
                block = 1322; continue dispatch;
            }
            case 1360: { // :cond_58
                // DEX operation 1360: add-int/lit8 v15, v36, 0x1
                i15 = i36 + (1);
                // DEX operation 1361: invoke-interface {v1, v15}, Ljava/util/List;->get(I)Ljava/lang/Object;
                o3 = ((java.util.List) o1).get(i15);
                // DEX operation 1363: check-cast v3, Ljava/lang/String;
                o3 = ((java.lang.String) o3);
                // DEX operation 1364: const-string v4, "yyyy-MM-dd HH:mm:ss"
                o4 = "yyyy-MM-dd HH:mm:ss";
                // DEX operation 1365: invoke-static {v3, v4}, La4/e;->f(Ljava/lang/String;Ljava/lang/String;)Ljava/util/Date;
                o3 = com.cxincx.jz.setting.auto.billparser.e.f(((java.lang.String) o3), ((java.lang.String) o4));
                // DEX operation 1367: iput-object v3, v8, Lcom/cxincx/jz/entity/DetailEntity;->time:Ljava/util/Date;
                ((com.cxincx.jz.entity.DetailEntity) o8).time = ((java.util.Date) o3);
                // DEX operation 1368: if-nez v3, :cond_59
                if (o3 != null) { block = 1376; continue dispatch; }
                block = 1369; continue dispatch;
            }
            case 1369: { // 
                // DEX operation 1369: invoke-interface {v1, v15}, Ljava/util/List;->get(I)Ljava/lang/Object;
                o3 = ((java.util.List) o1).get(i15);
                // DEX operation 1371: check-cast v3, Ljava/lang/String;
                o3 = ((java.lang.String) o3);
                // DEX operation 1372: const-string v4, "yyyy.MM.dd HH:mm"
                o4 = "yyyy.MM.dd HH:mm";
                // DEX operation 1373: invoke-static {v3, v4}, La4/e;->f(Ljava/lang/String;Ljava/lang/String;)Ljava/util/Date;
                o3 = com.cxincx.jz.setting.auto.billparser.e.f(((java.lang.String) o3), ((java.lang.String) o4));
                // DEX operation 1375: iput-object v3, v8, Lcom/cxincx/jz/entity/DetailEntity;->time:Ljava/util/Date;
                ((com.cxincx.jz.entity.DetailEntity) o8).time = ((java.util.Date) o3);
                block = 1376; continue dispatch;
            }
            case 1376: { // :cond_59
                // DEX operation 1376: move-object/from16 v32, v10
                o32 = o10;
                block = 1377; continue dispatch;
            }
            case 1377: { // :cond_5a, :goto_2b
                // DEX operation 1377: move-object/from16 v9, v23
                o9 = o23;
                // DEX operation 1378: move-object/from16 v4, v24
                o4 = o24;
                // DEX operation 1379: goto/16 :goto_1c
                block = 886; continue dispatch;
            }
            case 1380: { // :cond_5b
                // DEX operation 1380: const-string v3, "\u5546\u54c1\u8bf4\u660e"
                o3 = "\u5546\u54c1\u8bf4\u660e";
                // DEX operation 1381: invoke-virtual {v3, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z
                i26 = ((java.lang.String) o3).equals(((java.lang.Object) o7)) ? 1 : 0;
                // DEX operation 1383: move-object/from16 v32, v10
                o32 = o10;
                // DEX operation 1384: const-string v10, "-\u8f6c\u51fa\u5230"
                o10 = "-\u8f6c\u51fa\u5230";
                // DEX operation 1385: if-nez v26, :cond_5c
                if (i26 != 0) { block = 1424; continue dispatch; }
                block = 1386; continue dispatch;
            }
            case 1386: { // 
                // DEX operation 1386: move-object/from16 v26, v13
                o26 = o13;
                // DEX operation 1387: const-string v13, "\u7ea2\u5305\u8bf4\u660e"
                o13 = "\u7ea2\u5305\u8bf4\u660e";
                // DEX operation 1388: invoke-virtual {v13, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z
                i13 = ((java.lang.String) o13).equals(((java.lang.Object) o7)) ? 1 : 0;
                // DEX operation 1390: if-nez v13, :cond_5d
                if (i13 != 0) { block = 1425; continue dispatch; }
                block = 1391; continue dispatch;
            }
            case 1391: { // 
                // DEX operation 1391: const-string v13, "\u7ea2\u5305\u6765\u81ea"
                o13 = "\u7ea2\u5305\u6765\u81ea";
                // DEX operation 1392: invoke-virtual {v13, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z
                i13 = ((java.lang.String) o13).equals(((java.lang.Object) o7)) ? 1 : 0;
                // DEX operation 1394: if-nez v13, :cond_5d
                if (i13 != 0) { block = 1425; continue dispatch; }
                block = 1395; continue dispatch;
            }
            case 1395: { // 
                // DEX operation 1395: const-string v13, "\u653e\u6b3e\u8bf4\u660e"
                o13 = "\u653e\u6b3e\u8bf4\u660e";
                // DEX operation 1396: invoke-virtual {v13, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z
                i13 = ((java.lang.String) o13).equals(((java.lang.Object) o7)) ? 1 : 0;
                // DEX operation 1398: if-nez v13, :cond_5d
                if (i13 != 0) { block = 1425; continue dispatch; }
                block = 1399; continue dispatch;
            }
            case 1399: { // 
                // DEX operation 1399: const-string v13, "\u8fd8\u6b3e\u8bf4\u660e"
                o13 = "\u8fd8\u6b3e\u8bf4\u660e";
                // DEX operation 1400: invoke-virtual {v13, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z
                i13 = ((java.lang.String) o13).equals(((java.lang.Object) o7)) ? 1 : 0;
                // DEX operation 1402: if-nez v13, :cond_5d
                if (i13 != 0) { block = 1425; continue dispatch; }
                block = 1403; continue dispatch;
            }
            case 1403: { // 
                // DEX operation 1403: const-string v13, "\u7f34\u8d39\u8bf4\u660e"
                o13 = "\u7f34\u8d39\u8bf4\u660e";
                // DEX operation 1404: invoke-virtual {v13, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z
                i13 = ((java.lang.String) o13).equals(((java.lang.Object) o7)) ? 1 : 0;
                // DEX operation 1406: if-nez v13, :cond_5d
                if (i13 != 0) { block = 1425; continue dispatch; }
                block = 1407; continue dispatch;
            }
            case 1407: { // 
                // DEX operation 1407: const-string v13, "\u8f6c\u8d26\u8bf4\u660e"
                o13 = "\u8f6c\u8d26\u8bf4\u660e";
                // DEX operation 1408: invoke-virtual {v13, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z
                i13 = ((java.lang.String) o13).equals(((java.lang.Object) o7)) ? 1 : 0;
                // DEX operation 1410: if-nez v13, :cond_5d
                if (i13 != 0) { block = 1425; continue dispatch; }
                block = 1411; continue dispatch;
            }
            case 1411: { // 
                // DEX operation 1411: const-string v13, "\u4ea4\u6613\u8bf4\u660e"
                o13 = "\u4ea4\u6613\u8bf4\u660e";
                // DEX operation 1412: invoke-virtual {v13, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z
                i13 = ((java.lang.String) o13).equals(((java.lang.Object) o7)) ? 1 : 0;
                // DEX operation 1414: if-nez v13, :cond_5d
                if (i13 != 0) { block = 1425; continue dispatch; }
                block = 1415; continue dispatch;
            }
            case 1415: { // 
                // DEX operation 1415: const-string v13, "\u8ba2\u5355\u5907\u6ce8"
                o13 = "\u8ba2\u5355\u5907\u6ce8";
                // DEX operation 1416: invoke-virtual {v13, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z
                i13 = ((java.lang.String) o13).equals(((java.lang.Object) o7)) ? 1 : 0;
                // DEX operation 1418: if-nez v13, :cond_5d
                if (i13 != 0) { block = 1425; continue dispatch; }
                block = 1419; continue dispatch;
            }
            case 1419: { // 
                // DEX operation 1419: const-string v13, "\u5907\u6ce8:"
                o13 = "\u5907\u6ce8:";
                // DEX operation 1420: invoke-virtual {v13, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z
                i13 = ((java.lang.String) o13).equals(((java.lang.Object) o7)) ? 1 : 0;
                // DEX operation 1422: if-eqz v13, :cond_77
                if (i13 == 0) { block = 1687; continue dispatch; }
                block = 1423; continue dispatch;
            }
            case 1423: { // 
                // DEX operation 1423: goto :goto_2c
                block = 1425; continue dispatch;
            }
            case 1424: { // :cond_5c
                // DEX operation 1424: move-object/from16 v26, v13
                o26 = o13;
                block = 1425; continue dispatch;
            }
            case 1425: { // :cond_5d, :goto_2c
                // DEX operation 1425: if-eqz v19, :cond_77
                if (i19 == 0) { block = 1687; continue dispatch; }
                block = 1426; continue dispatch;
            }
            case 1426: { // 
                // DEX operation 1426: add-int/lit8 v13, v36, 0x1
                i13 = i36 + (1);
                // DEX operation 1427: invoke-interface {v1, v13}, Ljava/util/List;->get(I)Ljava/lang/Object;
                o13 = ((java.util.List) o1).get(i13);
                // DEX operation 1429: check-cast v13, Ljava/lang/String;
                o13 = ((java.lang.String) o13);
                // DEX operation 1430: const-string v14, "\u7ea2\u5305\u8bf4\u660e"
                o14 = "\u7ea2\u5305\u8bf4\u660e";
                // DEX operation 1431: invoke-virtual {v14, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z
                i14 = ((java.lang.String) o14).equals(((java.lang.Object) o7)) ? 1 : 0;
                // DEX operation 1433: if-eqz v14, :cond_61
                if (i14 == 0) { block = 1454; continue dispatch; }
                block = 1434; continue dispatch;
            }
            case 1434: { // 
                // DEX operation 1434: iget-object v14, v2, Lcom/cxincx/jz/setting/auto/parser/ParserModel;->shop:Ljava/lang/String;
                o14 = ((com.cxincx.jz.setting.auto.parser.ParserModel) o2).shop;
                // DEX operation 1435: if-eqz v14, :cond_5e
                if (o14 == null) { block = 1441; continue dispatch; }
                block = 1436; continue dispatch;
            }
            case 1436: { // 
                // DEX operation 1436: move-object/from16 v34, v11
                o34 = o11;
                // DEX operation 1437: const-string v11, "\u9000\u6b3e"
                o11 = "\u9000\u6b3e";
                // DEX operation 1438: invoke-virtual {v14, v11}, Ljava/lang/String;->endsWith(Ljava/lang/String;)Z
                i11 = ((java.lang.String) o14).endsWith(((java.lang.String) o11)) ? 1 : 0;
                // DEX operation 1440: if-nez v11, :cond_62
                if (i11 != 0) { block = 1455; continue dispatch; }
                block = 1441; continue dispatch;
            }
            case 1441: { // :cond_5e
                // DEX operation 1441: iget-object v3, v8, Lcom/cxincx/jz/entity/DetailEntity;->remark:Ljava/lang/String;
                o3 = ((com.cxincx.jz.entity.DetailEntity) o8).remark;
                // DEX operation 1442: invoke-virtual {v4, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z
                i3 = ((java.lang.String) o4).equals(((java.lang.Object) o3)) ? 1 : 0;
                // DEX operation 1444: if-eqz v3, :cond_60
                if (i3 == 0) { block = 1451; continue dispatch; }
                block = 1445; continue dispatch;
            }
            case 1445: { // 
                // DEX operation 1445: iget-object v3, v2, Lcom/cxincx/jz/setting/auto/parser/ParserModel;->shop:Ljava/lang/String;
                o3 = ((com.cxincx.jz.setting.auto.parser.ParserModel) o2).shop;
                // DEX operation 1446: if-eqz v3, :cond_5f
                if (o3 == null) { block = 1449; continue dispatch; }
                block = 1447; continue dispatch;
            }
            case 1447: { // 
                // DEX operation 1447: iput-object v3, v8, Lcom/cxincx/jz/entity/DetailEntity;->remark:Ljava/lang/String;
                ((com.cxincx.jz.entity.DetailEntity) o8).remark = ((java.lang.String) o3);
                // DEX operation 1448: goto :goto_2d
                block = 1451; continue dispatch;
            }
            case 1449: { // :cond_5f
                // DEX operation 1449: const-string v3, "\u652f\u4ed8\u5b9d\u7ea2\u5305"
                o3 = "\u652f\u4ed8\u5b9d\u7ea2\u5305";
                // DEX operation 1450: iput-object v3, v8, Lcom/cxincx/jz/entity/DetailEntity;->remark:Ljava/lang/String;
                ((com.cxincx.jz.entity.DetailEntity) o8).remark = ((java.lang.String) o3);
                block = 1451; continue dispatch;
            }
            case 1451: { // :cond_60, :goto_2d
                // DEX operation 1451: const-string v3, "\u7ea2\u5305"
                o3 = "\u7ea2\u5305";
                // DEX operation 1452: iput-object v3, v2, Lcom/cxincx/jz/setting/auto/parser/ParserModel;->shop:Ljava/lang/String;
                ((com.cxincx.jz.setting.auto.parser.ParserModel) o2).shop = ((java.lang.String) o3);
                // DEX operation 1453: goto/16 :goto_2b
                block = 1377; continue dispatch;
            }
            case 1454: { // :cond_61
                // DEX operation 1454: move-object/from16 v34, v11
                o34 = o11;
                block = 1455; continue dispatch;
            }
            case 1455: { // :cond_62
                // DEX operation 1455: invoke-virtual {v3, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z
                i11 = ((java.lang.String) o3).equals(((java.lang.Object) o7)) ? 1 : 0;
                // DEX operation 1457: if-eqz v11, :cond_74
                if (i11 == 0) { block = 1661; continue dispatch; }
                block = 1458; continue dispatch;
            }
            case 1458: { // 
                // DEX operation 1458: const-string v4, "\u5546\u6237\u5355\u53f7"
                o4 = "\u5546\u6237\u5355\u53f7";
                // DEX operation 1459: invoke-virtual {v13, v4}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z
                i4 = ((java.lang.String) o13).startsWith(((java.lang.String) o4)) ? 1 : 0;
                // DEX operation 1461: if-eqz v4, :cond_63
                if (i4 == 0) { block = 1463; continue dispatch; }
                block = 1462; continue dispatch;
            }
            case 1462: { // :goto_2e
                // DEX operation 1462: goto/16 :goto_2b
                block = 1377; continue dispatch;
            }
            case 1463: { // :cond_63
                // DEX operation 1463: const-string v4, "-\u7f8e\u56e2App-"
                o4 = "-\u7f8e\u56e2App-";
                // DEX operation 1464: invoke-virtual {v13, v4}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z
                i4 = ((java.lang.String) o13).contains(((java.lang.CharSequence) o4)) ? 1 : 0;
                // DEX operation 1466: if-eqz v4, :cond_64
                if (i4 == 0) { block = 1473; continue dispatch; }
                block = 1467; continue dispatch;
            }
            case 1467: { // 
                // DEX operation 1467: const-string v4, "-\u7f8e\u56e2App-"
                o4 = "-\u7f8e\u56e2App-";
                // DEX operation 1468: invoke-virtual {v13, v4}, Ljava/lang/String;->indexOf(Ljava/lang/String;)I
                i4 = ((java.lang.String) o13).indexOf(((java.lang.String) o4));
                // DEX operation 1470: const/4 v11, 0x0
                i11 = 0;
                o11 = null;
                // DEX operation 1471: invoke-virtual {v13, v11, v4}, Ljava/lang/String;->substring(II)Ljava/lang/String;
                o13 = ((java.lang.String) o13).substring(i11, i4);
                block = 1473; continue dispatch;
            }
            case 1473: { // :cond_64
                // DEX operation 1473: invoke-virtual {v3, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z
                i3 = ((java.lang.String) o3).equals(((java.lang.Object) o7)) ? 1 : 0;
                // DEX operation 1475: if-eqz v3, :cond_65
                if (i3 == 0) { block = 1486; continue dispatch; }
                block = 1476; continue dispatch;
            }
            case 1476: { // 
                // DEX operation 1476: iget-object v3, v8, Lcom/cxincx/jz/entity/DetailEntity;->remark:Ljava/lang/String;
                o3 = ((com.cxincx.jz.entity.DetailEntity) o8).remark;
                // DEX operation 1477: if-eqz v3, :cond_65
                if (o3 == null) { block = 1486; continue dispatch; }
                block = 1478; continue dispatch;
            }
            case 1478: { // 
                // DEX operation 1478: invoke-static {v13, v6}, Landroidx/appcompat/app/f;->w(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;
                o3 = androidx.appcompat.app.f.w(((java.lang.String) o13), ((java.lang.String) o6));
                // DEX operation 1480: iget-object v4, v8, Lcom/cxincx/jz/entity/DetailEntity;->remark:Ljava/lang/String;
                o4 = ((com.cxincx.jz.entity.DetailEntity) o8).remark;
                // DEX operation 1481: invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;
                ((java.lang.StringBuilder) o3).append(((java.lang.String) o4));
                // DEX operation 1482: invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;
                o3 = ((java.lang.StringBuilder) o3).toString();
                // DEX operation 1484: iput-object v3, v8, Lcom/cxincx/jz/entity/DetailEntity;->remark:Ljava/lang/String;
                ((com.cxincx.jz.entity.DetailEntity) o8).remark = ((java.lang.String) o3);
                // DEX operation 1485: goto :goto_2f
                block = 1487; continue dispatch;
            }
            case 1486: { // :cond_65
                // DEX operation 1486: iput-object v13, v8, Lcom/cxincx/jz/entity/DetailEntity;->remark:Ljava/lang/String;
                ((com.cxincx.jz.entity.DetailEntity) o8).remark = ((java.lang.String) o13);
                block = 1487; continue dispatch;
            }
            case 1487: { // :goto_2f
                // DEX operation 1487: invoke-virtual {v13, v10}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z
                i3 = ((java.lang.String) o13).contains(((java.lang.CharSequence) o10)) ? 1 : 0;
                // DEX operation 1489: if-eqz v3, :cond_66
                if (i3 == 0) { block = 1501; continue dispatch; }
                block = 1490; continue dispatch;
            }
            case 1490: { // 
                // DEX operation 1490: const/4 v3, 0x2
                i3 = 2;
                // DEX operation 1491: iput v3, v8, Lcom/cxincx/jz/entity/DetailEntity;->detailType:I
                ((com.cxincx.jz.entity.DetailEntity) o8).detailType = i3;
                // DEX operation 1492: invoke-virtual {v13, v10}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;
                o3 = ((java.lang.String) o13).split(((java.lang.String) o10));
                // DEX operation 1494: const/4 v5, 0x0
                i5 = 0;
                o5 = null;
                // DEX operation 1495: aget-object v4, v3, v5
                o4 = ((Object[]) o3)[i5];
                // DEX operation 1496: iput-object v4, v2, Lcom/cxincx/jz/setting/auto/parser/ParserModel;->account:Ljava/lang/String;
                ((com.cxincx.jz.setting.auto.parser.ParserModel) o2).account = ((java.lang.String) o4);
                // DEX operation 1497: const/16 v18, 0x1
                i18 = 1;
                // DEX operation 1498: aget-object v3, v3, v18
                o3 = ((Object[]) o3)[i18];
                // DEX operation 1499: iput-object v3, v2, Lcom/cxincx/jz/setting/auto/parser/ParserModel;->account2:Ljava/lang/String;
                ((com.cxincx.jz.setting.auto.parser.ParserModel) o2).account2 = ((java.lang.String) o3);
                // DEX operation 1500: goto/16 :goto_2b
                block = 1377; continue dispatch;
            }
            case 1501: { // :cond_66
                // DEX operation 1501: const-string v3, "\u8f6c\u8d26\u6536\u6b3e\u5230\u4f59\u989d\u5b9d"
                o3 = "\u8f6c\u8d26\u6536\u6b3e\u5230\u4f59\u989d\u5b9d";
                // DEX operation 1502: invoke-virtual {v3, v13}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z
                i3 = ((java.lang.String) o3).equals(((java.lang.Object) o13)) ? 1 : 0;
                // DEX operation 1504: if-nez v3, :cond_67
                if (i3 != 0) { block = 1509; continue dispatch; }
                block = 1505; continue dispatch;
            }
            case 1505: { // 
                // DEX operation 1505: const-string v3, "\u4f59\u989d\u5b9d-\u7b14\u7b14\u6512"
                o3 = "\u4f59\u989d\u5b9d-\u7b14\u7b14\u6512";
                // DEX operation 1506: invoke-virtual {v13, v3}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z
                i3 = ((java.lang.String) o13).startsWith(((java.lang.String) o3)) ? 1 : 0;
                // DEX operation 1508: if-eqz v3, :cond_68
                if (i3 == 0) { block = 1511; continue dispatch; }
                block = 1509; continue dispatch;
            }
            case 1509: { // :cond_67
                // DEX operation 1509: const/4 v3, 0x2
                i3 = 2;
                // DEX operation 1510: goto/16 :goto_31
                block = 1657; continue dispatch;
            }
            case 1511: { // :cond_68
                // DEX operation 1511: const-string v3, "\u4f59\u5229\u5b9d\u8f6c\u5165"
                o3 = "\u4f59\u5229\u5b9d\u8f6c\u5165";
                // DEX operation 1512: invoke-virtual {v3, v13}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z
                i3 = ((java.lang.String) o3).equals(((java.lang.Object) o13)) ? 1 : 0;
                // DEX operation 1514: if-eqz v3, :cond_69
                if (i3 == 0) { block = 1519; continue dispatch; }
                block = 1515; continue dispatch;
            }
            case 1515: { // 
                // DEX operation 1515: const/4 v3, 0x2
                i3 = 2;
                // DEX operation 1516: iput v3, v8, Lcom/cxincx/jz/entity/DetailEntity;->detailType:I
                ((com.cxincx.jz.entity.DetailEntity) o8).detailType = i3;
                // DEX operation 1517: iput-object v15, v2, Lcom/cxincx/jz/setting/auto/parser/ParserModel;->account2:Ljava/lang/String;
                ((com.cxincx.jz.setting.auto.parser.ParserModel) o2).account2 = ((java.lang.String) o15);
                // DEX operation 1518: goto/16 :goto_2b
                block = 1377; continue dispatch;
            }
            case 1519: { // :cond_69
                // DEX operation 1519: const/4 v3, 0x2
                i3 = 2;
                // DEX operation 1520: const-string v4, "-\u4e70\u5165"
                o4 = "-\u4e70\u5165";
                // DEX operation 1521: invoke-virtual {v13, v4}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z
                i4 = ((java.lang.String) o13).contains(((java.lang.CharSequence) o4)) ? 1 : 0;
                // DEX operation 1523: if-eqz v4, :cond_6b
                if (i4 == 0) { block = 1533; continue dispatch; }
                block = 1524; continue dispatch;
            }
            case 1524: { // 
                // DEX operation 1524: iput v3, v8, Lcom/cxincx/jz/entity/DetailEntity;->detailType:I
                ((com.cxincx.jz.entity.DetailEntity) o8).detailType = i3;
                // DEX operation 1525: iget-object v3, v2, Lcom/cxincx/jz/setting/auto/parser/ParserModel;->account:Ljava/lang/String;
                o3 = ((com.cxincx.jz.setting.auto.parser.ParserModel) o2).account;
                // DEX operation 1526: if-nez v3, :cond_6a
                if (o3 != null) { block = 1528; continue dispatch; }
                block = 1527; continue dispatch;
            }
            case 1527: { // 
                // DEX operation 1527: iput-object v5, v2, Lcom/cxincx/jz/setting/auto/parser/ParserModel;->account:Ljava/lang/String;
                ((com.cxincx.jz.setting.auto.parser.ParserModel) o2).account = ((java.lang.String) o5);
                block = 1528; continue dispatch;
            }
            case 1528: { // :cond_6a
                // DEX operation 1528: const-string v3, "-\u4e70\u5165"
                o3 = "-\u4e70\u5165";
                // DEX operation 1529: invoke-virtual {v13, v3, v5}, Ljava/lang/String;->replace(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;
                o3 = ((java.lang.String) o13).replace(((java.lang.CharSequence) o3), ((java.lang.CharSequence) o5));
                // DEX operation 1531: iput-object v3, v2, Lcom/cxincx/jz/setting/auto/parser/ParserModel;->account2:Ljava/lang/String;
                ((com.cxincx.jz.setting.auto.parser.ParserModel) o2).account2 = ((java.lang.String) o3);
                // DEX operation 1532: goto/16 :goto_2b
                block = 1377; continue dispatch;
            }
            case 1533: { // :cond_6b
                // DEX operation 1533: invoke-virtual {v13, v9}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z
                i3 = ((java.lang.String) o13).contains(((java.lang.CharSequence) o9)) ? 1 : 0;
                // DEX operation 1535: if-eqz v3, :cond_6d
                if (i3 == 0) { block = 1549; continue dispatch; }
                block = 1536; continue dispatch;
            }
            case 1536: { // 
                // DEX operation 1536: const/4 v3, 0x2
                i3 = 2;
                // DEX operation 1537: iput v3, v8, Lcom/cxincx/jz/entity/DetailEntity;->detailType:I
                ((com.cxincx.jz.entity.DetailEntity) o8).detailType = i3;
                // DEX operation 1538: iget-object v3, v2, Lcom/cxincx/jz/setting/auto/parser/ParserModel;->account:Ljava/lang/String;
                o3 = ((com.cxincx.jz.setting.auto.parser.ParserModel) o2).account;
                // DEX operation 1539: if-nez v3, :cond_6c
                if (o3 != null) { block = 1541; continue dispatch; }
                block = 1540; continue dispatch;
            }
            case 1540: { // 
                // DEX operation 1540: iput-object v5, v2, Lcom/cxincx/jz/setting/auto/parser/ParserModel;->account:Ljava/lang/String;
                ((com.cxincx.jz.setting.auto.parser.ParserModel) o2).account = ((java.lang.String) o5);
                block = 1541; continue dispatch;
            }
            case 1541: { // :cond_6c
                // DEX operation 1541: invoke-virtual {v13, v9}, Ljava/lang/String;->indexOf(Ljava/lang/String;)I
                i3 = ((java.lang.String) o13).indexOf(((java.lang.String) o9));
                // DEX operation 1543: const/16 v27, 0x3
                i27 = 3;
                // DEX operation 1544: add-int/lit8 v3, v3, 0x3
                i3 = i3 + (3);
                // DEX operation 1545: invoke-virtual {v13, v3}, Ljava/lang/String;->substring(I)Ljava/lang/String;
                o3 = ((java.lang.String) o13).substring(i3);
                // DEX operation 1547: iput-object v3, v2, Lcom/cxincx/jz/setting/auto/parser/ParserModel;->account2:Ljava/lang/String;
                ((com.cxincx.jz.setting.auto.parser.ParserModel) o2).account2 = ((java.lang.String) o3);
                // DEX operation 1548: goto/16 :goto_2b
                block = 1377; continue dispatch;
            }
            case 1549: { // :cond_6d
                // DEX operation 1549: const-string v3, "-\u5356\u51fa\u81f3"
                o3 = "-\u5356\u51fa\u81f3";
                // DEX operation 1550: invoke-virtual {v13, v3}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z
                i4 = ((java.lang.String) o13).contains(((java.lang.CharSequence) o3)) ? 1 : 0;
                // DEX operation 1552: if-eqz v4, :cond_6e
                if (i4 == 0) { block = 1570; continue dispatch; }
                block = 1553; continue dispatch;
            }
            case 1553: { // 
                // DEX operation 1553: const/4 v11, 0x2
                i11 = 2;
                // DEX operation 1554: iput v11, v8, Lcom/cxincx/jz/entity/DetailEntity;->detailType:I
                ((com.cxincx.jz.entity.DetailEntity) o8).detailType = i11;
                // DEX operation 1555: invoke-virtual {v13, v3}, Ljava/lang/String;->indexOf(Ljava/lang/String;)I
                i4 = ((java.lang.String) o13).indexOf(((java.lang.String) o3));
                // DEX operation 1557: const/4 v11, 0x0
                i11 = 0;
                o11 = null;
                // DEX operation 1558: invoke-virtual {v13, v11, v4}, Ljava/lang/String;->substring(II)Ljava/lang/String;
                o4 = ((java.lang.String) o13).substring(i11, i4);
                // DEX operation 1560: iput-object v4, v2, Lcom/cxincx/jz/setting/auto/parser/ParserModel;->account:Ljava/lang/String;
                ((com.cxincx.jz.setting.auto.parser.ParserModel) o2).account = ((java.lang.String) o4);
                block = 1561; continue dispatch;
            }
            case 1561: { // :try_start_0
                try {
                // DEX operation 1561: invoke-virtual {v13, v3}, Ljava/lang/String;->indexOf(Ljava/lang/String;)I
                i3 = ((java.lang.String) o13).indexOf(((java.lang.String) o3));
                // DEX operation 1563: add-int/lit8 v3, v3, 0x4
                i3 = i3 + (4);
                // DEX operation 1564: invoke-virtual {v13, v3}, Ljava/lang/String;->substring(I)Ljava/lang/String;
                o3 = ((java.lang.String) o13).substring(i3);
                // DEX operation 1566: iput-object v3, v2, Lcom/cxincx/jz/setting/auto/parser/ParserModel;->account2:Ljava/lang/String;
                ((com.cxincx.jz.setting.auto.parser.ParserModel) o2).account2 = ((java.lang.String) o3);
                } catch (Exception originalException) { block = 1568; continue dispatch; }
                block = 1567; continue dispatch;
            }
            case 1567: { // :try_end_0
                // DEX operation 1567: goto/16 :goto_2b
                block = 1377; continue dispatch;
            }
            case 1568: { // :catch_0
                // DEX operation 1568: iput-object v5, v2, Lcom/cxincx/jz/setting/auto/parser/ParserModel;->account2:Ljava/lang/String;
                ((com.cxincx.jz.setting.auto.parser.ParserModel) o2).account2 = ((java.lang.String) o5);
                // DEX operation 1569: goto/16 :goto_2b
                block = 1377; continue dispatch;
            }
            case 1570: { // :cond_6e
                // DEX operation 1570: const-string v3, "\u7406\u8d22\u8d4e\u56de-"
                o3 = "\u7406\u8d22\u8d4e\u56de-";
                // DEX operation 1571: invoke-virtual {v13, v3}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z
                i3 = ((java.lang.String) o13).contains(((java.lang.CharSequence) o3)) ? 1 : 0;
                // DEX operation 1573: if-eqz v3, :cond_6f
                if (i3 == 0) { block = 1584; continue dispatch; }
                block = 1574; continue dispatch;
            }
            case 1574: { // 
                // DEX operation 1574: const/4 v3, 0x2
                i3 = 2;
                // DEX operation 1575: iput v3, v8, Lcom/cxincx/jz/entity/DetailEntity;->detailType:I
                ((com.cxincx.jz.entity.DetailEntity) o8).detailType = i3;
                // DEX operation 1576: const-string v3, "\u7406\u8d22\u8d4e\u56de-"
                o3 = "\u7406\u8d22\u8d4e\u56de-";
                // DEX operation 1577: invoke-virtual {v13, v3, v5}, Ljava/lang/String;->replace(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;
                o3 = ((java.lang.String) o13).replace(((java.lang.CharSequence) o3), ((java.lang.CharSequence) o5));
                // DEX operation 1579: iput-object v3, v2, Lcom/cxincx/jz/setting/auto/parser/ParserModel;->account:Ljava/lang/String;
                ((com.cxincx.jz.setting.auto.parser.ParserModel) o2).account = ((java.lang.String) o3);
                // DEX operation 1580: iget-object v3, v2, Lcom/cxincx/jz/setting/auto/parser/ParserModel;->account2:Ljava/lang/String;
                o3 = ((com.cxincx.jz.setting.auto.parser.ParserModel) o2).account2;
                // DEX operation 1581: if-nez v3, :cond_5a
                if (o3 != null) { block = 1377; continue dispatch; }
                block = 1582; continue dispatch;
            }
            case 1582: { // 
                // DEX operation 1582: iput-object v5, v2, Lcom/cxincx/jz/setting/auto/parser/ParserModel;->account2:Ljava/lang/String;
                ((com.cxincx.jz.setting.auto.parser.ParserModel) o2).account2 = ((java.lang.String) o5);
                // DEX operation 1583: goto/16 :goto_2b
                block = 1377; continue dispatch;
            }
            case 1584: { // :cond_6f
                // DEX operation 1584: const-string v3, "\u8f6c\u5165"
                o3 = "\u8f6c\u5165";
                // DEX operation 1585: invoke-virtual {v13, v3}, Ljava/lang/String;->endsWith(Ljava/lang/String;)Z
                i3 = ((java.lang.String) o13).endsWith(((java.lang.String) o3)) ? 1 : 0;
                // DEX operation 1587: if-eqz v3, :cond_72
                if (i3 == 0) { block = 1631; continue dispatch; }
                block = 1588; continue dispatch;
            }
            case 1588: { // 
                // DEX operation 1588: const/4 v3, 0x2
                i3 = 2;
                // DEX operation 1589: iput v3, v8, Lcom/cxincx/jz/entity/DetailEntity;->detailType:I
                ((com.cxincx.jz.entity.DetailEntity) o8).detailType = i3;
                // DEX operation 1590: iget-object v3, v2, Lcom/cxincx/jz/setting/auto/parser/ParserModel;->account:Ljava/lang/String;
                o3 = ((com.cxincx.jz.setting.auto.parser.ParserModel) o2).account;
                // DEX operation 1591: if-nez v3, :cond_70
                if (o3 != null) { block = 1593; continue dispatch; }
                block = 1592; continue dispatch;
            }
            case 1592: { // 
                // DEX operation 1592: iput-object v5, v2, Lcom/cxincx/jz/setting/auto/parser/ParserModel;->account:Ljava/lang/String;
                ((com.cxincx.jz.setting.auto.parser.ParserModel) o2).account = ((java.lang.String) o5);
                block = 1593; continue dispatch;
            }
            case 1593: { // :cond_70
                // DEX operation 1593: invoke-virtual {v13, v6}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z
                i3 = ((java.lang.String) o13).contains(((java.lang.CharSequence) o6)) ? 1 : 0;
                // DEX operation 1595: if-eqz v3, :cond_71
                if (i3 == 0) { block = 1603; continue dispatch; }
                block = 1596; continue dispatch;
            }
            case 1596: { // 
                // DEX operation 1596: invoke-virtual {v13, v6}, Ljava/lang/String;->indexOf(Ljava/lang/String;)I
                i3 = ((java.lang.String) o13).indexOf(((java.lang.String) o6));
                // DEX operation 1598: const/4 v5, 0x0
                i5 = 0;
                o5 = null;
                // DEX operation 1599: invoke-virtual {v13, v5, v3}, Ljava/lang/String;->substring(II)Ljava/lang/String;
                o3 = ((java.lang.String) o13).substring(i5, i3);
                // DEX operation 1601: iput-object v3, v2, Lcom/cxincx/jz/setting/auto/parser/ParserModel;->account2:Ljava/lang/String;
                ((com.cxincx.jz.setting.auto.parser.ParserModel) o2).account2 = ((java.lang.String) o3);
                // DEX operation 1602: goto :goto_30
                block = 1604; continue dispatch;
            }
            case 1603: { // :cond_71
                // DEX operation 1603: iput-object v5, v2, Lcom/cxincx/jz/setting/auto/parser/ParserModel;->account2:Ljava/lang/String;
                ((com.cxincx.jz.setting.auto.parser.ParserModel) o2).account2 = ((java.lang.String) o5);
                block = 1604; continue dispatch;
            }
            case 1604: { // :goto_30
                // DEX operation 1604: iget-boolean v3, v0, La4/e;->a:Z
                i3 = ((com.cxincx.jz.setting.auto.billparser.e) o0).f38a ? 1 : 0;
                // DEX operation 1605: if-eqz v3, :cond_5a
                if (i3 == 0) { block = 1377; continue dispatch; }
                block = 1606; continue dispatch;
            }
            case 1606: { // 
                // DEX operation 1606: const-string v3, "\u8f6c\u5165\u91d1\u989d"
                o3 = "\u8f6c\u5165\u91d1\u989d";
                // DEX operation 1607: invoke-interface {v1, v3}, Ljava/util/List;->indexOf(Ljava/lang/Object;)I
                i3 = ((java.util.List) o1).indexOf(((java.lang.Object) o3));
                // DEX operation 1609: const/4 v11, -0x1
                i11 = -1;
                // DEX operation 1610: if-eq v3, v11, :cond_5a
                if (i3 == i11) { block = 1377; continue dispatch; }
                block = 1611; continue dispatch;
            }
            case 1611: { // 
                // DEX operation 1611: add-int/lit8 v3, v3, 0x1
                i3 = i3 + (1);
                // DEX operation 1612: invoke-interface {v1}, Ljava/util/List;->size()I
                i4 = ((java.util.List) o1).size();
                // DEX operation 1614: if-ge v3, v4, :cond_5a
                if (i3 >= i4) { block = 1377; continue dispatch; }
                block = 1615; continue dispatch;
            }
            case 1615: { // 
                // DEX operation 1615: invoke-interface {v1, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;
                o3 = ((java.util.List) o1).get(i3);
                // DEX operation 1617: check-cast v3, Ljava/lang/String;
                o3 = ((java.lang.String) o3);
                // DEX operation 1618: invoke-static {v3}, La4/e;->t(Ljava/lang/String;)Z
                i4 = com.cxincx.jz.setting.auto.billparser.e.t(((java.lang.String) o3)) ? 1 : 0;
                // DEX operation 1620: if-eqz v4, :cond_5a
                if (i4 == 0) { block = 1377; continue dispatch; }
                block = 1621; continue dispatch;
            }
            case 1621: { // 
                // DEX operation 1621: invoke-static {v3}, Lq2/d;->B(Ljava/lang/String;)D
                d3 = com.cxincx.jz.core.util.d.B(((java.lang.String) o3));
                // DEX operation 1623: iget-wide v5, v8, Lcom/cxincx/jz/entity/DetailEntity;->amount:D
                d5 = ((com.cxincx.jz.entity.DetailEntity) o8).amount;
                // DEX operation 1624: cmpl-double v7, v3, v5
                i7 = (Double.isNaN(d3) || Double.isNaN(d5)) ? -1 : (d3 > d5 ? 1 : (d3 == d5 ? 0 : -1));
                // DEX operation 1625: if-lez v7, :cond_5a
                if (i7 <= 0) { block = 1377; continue dispatch; }
                block = 1626; continue dispatch;
            }
            case 1626: { // 
                // DEX operation 1626: sub-double/2addr v5, v3
                d5 -= d3;
                // DEX operation 1627: invoke-static {v5, v6}, Lq2/d;->A(D)D
                d3 = com.cxincx.jz.core.util.d.A(d5);
                // DEX operation 1629: iput-wide v3, v2, Lcom/cxincx/jz/setting/auto/parser/ParserModel;->handlingFee:D
                ((com.cxincx.jz.setting.auto.parser.ParserModel) o2).handlingFee = d3;
                // DEX operation 1630: goto/16 :goto_2b
                block = 1377; continue dispatch;
            }
            case 1631: { // :cond_72
                // DEX operation 1631: const-string v3, "\u652f\u4ed8\u5b9d\u8f6c\u5165\u5230"
                o3 = "\u652f\u4ed8\u5b9d\u8f6c\u5165\u5230";
                // DEX operation 1632: invoke-virtual {v13, v3}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z
                i3 = ((java.lang.String) o13).startsWith(((java.lang.String) o3)) ? 1 : 0;
                // DEX operation 1634: if-eqz v3, :cond_73
                if (i3 == 0) { block = 1647; continue dispatch; }
                block = 1635; continue dispatch;
            }
            case 1635: { // 
                // DEX operation 1635: const/4 v3, 0x2
                i3 = 2;
                // DEX operation 1636: iput v3, v8, Lcom/cxincx/jz/entity/DetailEntity;->detailType:I
                ((com.cxincx.jz.entity.DetailEntity) o8).detailType = i3;
                // DEX operation 1637: iput-object v12, v2, Lcom/cxincx/jz/setting/auto/parser/ParserModel;->account:Ljava/lang/String;
                ((com.cxincx.jz.setting.auto.parser.ParserModel) o2).account = ((java.lang.String) o12);
                // DEX operation 1638: const-string v4, "\u8f6c\u5165\u5230"
                o4 = "\u8f6c\u5165\u5230";
                // DEX operation 1639: invoke-virtual {v13, v4}, Ljava/lang/String;->indexOf(Ljava/lang/String;)I
                i4 = ((java.lang.String) o13).indexOf(((java.lang.String) o4));
                // DEX operation 1641: const/16 v27, 0x3
                i27 = 3;
                // DEX operation 1642: add-int/lit8 v4, v4, 0x3
                i4 = i4 + (3);
                // DEX operation 1643: invoke-virtual {v13, v4}, Ljava/lang/String;->substring(I)Ljava/lang/String;
                o4 = ((java.lang.String) o13).substring(i4);
                // DEX operation 1645: iput-object v4, v2, Lcom/cxincx/jz/setting/auto/parser/ParserModel;->account2:Ljava/lang/String;
                ((com.cxincx.jz.setting.auto.parser.ParserModel) o2).account2 = ((java.lang.String) o4);
                // DEX operation 1646: goto/16 :goto_2b
                block = 1377; continue dispatch;
            }
            case 1647: { // :cond_73
                // DEX operation 1647: const/4 v3, 0x2
                i3 = 2;
                // DEX operation 1648: const-string v4, "\u652f\u4ed8\u5b9d\u5c0f\u8377\u5305-\u8f6c\u51fa"
                o4 = "\u652f\u4ed8\u5b9d\u5c0f\u8377\u5305-\u8f6c\u51fa";
                // DEX operation 1649: invoke-virtual {v4, v13}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z
                i4 = ((java.lang.String) o4).equals(((java.lang.Object) o13)) ? 1 : 0;
                // DEX operation 1651: if-eqz v4, :cond_5a
                if (i4 == 0) { block = 1377; continue dispatch; }
                block = 1652; continue dispatch;
            }
            case 1652: { // 
                // DEX operation 1652: iput v3, v8, Lcom/cxincx/jz/entity/DetailEntity;->detailType:I
                ((com.cxincx.jz.entity.DetailEntity) o8).detailType = i3;
                // DEX operation 1653: move-object/from16 v4, v25
                o4 = o25;
                // DEX operation 1654: iput-object v4, v2, Lcom/cxincx/jz/setting/auto/parser/ParserModel;->account:Ljava/lang/String;
                ((com.cxincx.jz.setting.auto.parser.ParserModel) o2).account = ((java.lang.String) o4);
                // DEX operation 1655: iput-object v12, v2, Lcom/cxincx/jz/setting/auto/parser/ParserModel;->account2:Ljava/lang/String;
                ((com.cxincx.jz.setting.auto.parser.ParserModel) o2).account2 = ((java.lang.String) o12);
                // DEX operation 1656: goto/16 :goto_2b
                block = 1377; continue dispatch;
            }
            case 1657: { // :goto_31
                // DEX operation 1657: iput v3, v8, Lcom/cxincx/jz/entity/DetailEntity;->detailType:I
                ((com.cxincx.jz.entity.DetailEntity) o8).detailType = i3;
                // DEX operation 1658: move-object/from16 v11, v34
                o11 = o34;
                // DEX operation 1659: iput-object v11, v2, Lcom/cxincx/jz/setting/auto/parser/ParserModel;->account2:Ljava/lang/String;
                ((com.cxincx.jz.setting.auto.parser.ParserModel) o2).account2 = ((java.lang.String) o11);
                // DEX operation 1660: goto/16 :goto_2b
                block = 1377; continue dispatch;
            }
            case 1661: { // :cond_74
                // DEX operation 1661: iget-object v3, v8, Lcom/cxincx/jz/entity/DetailEntity;->remark:Ljava/lang/String;
                o3 = ((com.cxincx.jz.entity.DetailEntity) o8).remark;
                // DEX operation 1662: if-eqz v3, :cond_75
                if (o3 == null) { block = 1668; continue dispatch; }
                block = 1663; continue dispatch;
            }
            case 1663: { // 
                // DEX operation 1663: const-string v5, "-\u9000\u6b3e"
                o5 = "-\u9000\u6b3e";
                // DEX operation 1664: invoke-virtual {v3, v5}, Ljava/lang/String;->endsWith(Ljava/lang/String;)Z
                i3 = ((java.lang.String) o3).endsWith(((java.lang.String) o5)) ? 1 : 0;
                // DEX operation 1666: if-eqz v3, :cond_75
                if (i3 == 0) { block = 1668; continue dispatch; }
                block = 1667; continue dispatch;
            }
            case 1667: { // 
                // DEX operation 1667: goto/16 :goto_2e
                block = 1462; continue dispatch;
            }
            case 1668: { // :cond_75
                // DEX operation 1668: iget-object v3, v8, Lcom/cxincx/jz/entity/DetailEntity;->remark:Ljava/lang/String;
                o3 = ((com.cxincx.jz.entity.DetailEntity) o8).remark;
                // DEX operation 1669: if-eqz v3, :cond_76
                if (o3 == null) { block = 1685; continue dispatch; }
                block = 1670; continue dispatch;
            }
            case 1670: { // 
                // DEX operation 1670: invoke-virtual {v3, v4}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z
                i3 = ((java.lang.String) o3).startsWith(((java.lang.String) o4)) ? 1 : 0;
                // DEX operation 1672: if-nez v3, :cond_76
                if (i3 != 0) { block = 1685; continue dispatch; }
                block = 1673; continue dispatch;
            }
            case 1673: { // 
                // DEX operation 1673: const-string v3, "\u5907\u6ce8:"
                o3 = "\u5907\u6ce8:";
                // DEX operation 1674: invoke-virtual {v3, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z
                i3 = ((java.lang.String) o3).equals(((java.lang.Object) o7)) ? 1 : 0;
                // DEX operation 1676: if-nez v3, :cond_76
                if (i3 != 0) { block = 1685; continue dispatch; }
                block = 1677; continue dispatch;
            }
            case 1677: { // 
                // DEX operation 1677: invoke-static {v13, v6}, Landroidx/appcompat/app/f;->w(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;
                o3 = androidx.appcompat.app.f.w(((java.lang.String) o13), ((java.lang.String) o6));
                // DEX operation 1679: iget-object v4, v8, Lcom/cxincx/jz/entity/DetailEntity;->remark:Ljava/lang/String;
                o4 = ((com.cxincx.jz.entity.DetailEntity) o8).remark;
                // DEX operation 1680: invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;
                ((java.lang.StringBuilder) o3).append(((java.lang.String) o4));
                // DEX operation 1681: invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;
                o3 = ((java.lang.StringBuilder) o3).toString();
                // DEX operation 1683: iput-object v3, v8, Lcom/cxincx/jz/entity/DetailEntity;->remark:Ljava/lang/String;
                ((com.cxincx.jz.entity.DetailEntity) o8).remark = ((java.lang.String) o3);
                // DEX operation 1684: goto/16 :goto_2b
                block = 1377; continue dispatch;
            }
            case 1685: { // :cond_76
                // DEX operation 1685: iput-object v13, v8, Lcom/cxincx/jz/entity/DetailEntity;->remark:Ljava/lang/String;
                ((com.cxincx.jz.entity.DetailEntity) o8).remark = ((java.lang.String) o13);
                // DEX operation 1686: goto/16 :goto_2b
                block = 1377; continue dispatch;
            }
            case 1687: { // :cond_77
                // DEX operation 1687: const-string v3, "\u8fd8\u6b3e\u5230"
                o3 = "\u8fd8\u6b3e\u5230";
                // DEX operation 1688: invoke-virtual {v3, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z
                i3 = ((java.lang.String) o3).equals(((java.lang.Object) o7)) ? 1 : 0;
                // DEX operation 1690: if-nez v3, :cond_78
                if (i3 != 0) { block = 1703; continue dispatch; }
                block = 1691; continue dispatch;
            }
            case 1691: { // 
                // DEX operation 1691: const-string v3, "\u63d0\u73b0\u5230"
                o3 = "\u63d0\u73b0\u5230";
                // DEX operation 1692: invoke-virtual {v3, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z
                i3 = ((java.lang.String) o3).equals(((java.lang.Object) o7)) ? 1 : 0;
                // DEX operation 1694: if-nez v3, :cond_78
                if (i3 != 0) { block = 1703; continue dispatch; }
                block = 1695; continue dispatch;
            }
            case 1695: { // 
                // DEX operation 1695: const-string v3, "\u8f6c\u5165\u8d26\u6237"
                o3 = "\u8f6c\u5165\u8d26\u6237";
                // DEX operation 1696: invoke-virtual {v3, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z
                i3 = ((java.lang.String) o3).equals(((java.lang.Object) o7)) ? 1 : 0;
                // DEX operation 1698: if-nez v3, :cond_78
                if (i3 != 0) { block = 1703; continue dispatch; }
                block = 1699; continue dispatch;
            }
            case 1699: { // 
                // DEX operation 1699: const-string v3, "\u5230\u8d26\u94f6\u884c\u5361"
                o3 = "\u5230\u8d26\u94f6\u884c\u5361";
                // DEX operation 1700: invoke-virtual {v3, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z
                i3 = ((java.lang.String) o3).equals(((java.lang.Object) o7)) ? 1 : 0;
                // DEX operation 1702: if-eqz v3, :cond_79
                if (i3 == 0) { block = 1712; continue dispatch; }
                block = 1703; continue dispatch;
            }
            case 1703: { // :cond_78
                // DEX operation 1703: if-eqz v19, :cond_79
                if (i19 == 0) { block = 1712; continue dispatch; }
                block = 1704; continue dispatch;
            }
            case 1704: { // 
                // DEX operation 1704: const/4 v3, 0x2
                i3 = 2;
                // DEX operation 1705: iput v3, v8, Lcom/cxincx/jz/entity/DetailEntity;->detailType:I
                ((com.cxincx.jz.entity.DetailEntity) o8).detailType = i3;
                // DEX operation 1706: add-int/lit8 v15, v36, 0x1
                i15 = i36 + (1);
                // DEX operation 1707: invoke-interface {v1, v15}, Ljava/util/List;->get(I)Ljava/lang/Object;
                o3 = ((java.util.List) o1).get(i15);
                // DEX operation 1709: check-cast v3, Ljava/lang/String;
                o3 = ((java.lang.String) o3);
                // DEX operation 1710: iput-object v3, v2, Lcom/cxincx/jz/setting/auto/parser/ParserModel;->account2:Ljava/lang/String;
                ((com.cxincx.jz.setting.auto.parser.ParserModel) o2).account2 = ((java.lang.String) o3);
                // DEX operation 1711: goto/16 :goto_2b
                block = 1377; continue dispatch;
            }
            case 1712: { // :cond_79
                // DEX operation 1712: const-string v3, "\u63d0\u4ea4\u8f6c\u51fa\u7533\u8bf7"
                o3 = "\u63d0\u4ea4\u8f6c\u51fa\u7533\u8bf7";
                // DEX operation 1713: invoke-virtual {v3, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z
                i3 = ((java.lang.String) o3).equals(((java.lang.Object) o7)) ? 1 : 0;
                // DEX operation 1715: if-eqz v3, :cond_7a
                if (i3 == 0) { block = 1737; continue dispatch; }
                block = 1716; continue dispatch;
            }
            case 1716: { // 
                // DEX operation 1716: if-eqz v19, :cond_7a
                if (i19 == 0) { block = 1737; continue dispatch; }
                block = 1717; continue dispatch;
            }
            case 1717: { // 
                // DEX operation 1717: const/4 v3, 0x2
                i3 = 2;
                // DEX operation 1718: iput v3, v8, Lcom/cxincx/jz/entity/DetailEntity;->detailType:I
                ((com.cxincx.jz.entity.DetailEntity) o8).detailType = i3;
                // DEX operation 1719: add-int/lit8 v15, v36, 0x1
                i15 = i36 + (1);
                // DEX operation 1720: invoke-interface {v1, v15}, Ljava/util/List;->get(I)Ljava/lang/Object;
                o3 = ((java.util.List) o1).get(i15);
                // DEX operation 1722: check-cast v3, Ljava/lang/String;
                o3 = ((java.lang.String) o3);
                // DEX operation 1723: iput-object v3, v2, Lcom/cxincx/jz/setting/auto/parser/ParserModel;->account2:Ljava/lang/String;
                ((com.cxincx.jz.setting.auto.parser.ParserModel) o2).account2 = ((java.lang.String) o3);
                // DEX operation 1724: const-string v4, "\n"
                o4 = "\n";
                // DEX operation 1725: invoke-virtual {v3, v4}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z
                i3 = ((java.lang.String) o3).contains(((java.lang.CharSequence) o4)) ? 1 : 0;
                // DEX operation 1727: if-eqz v3, :cond_5a
                if (i3 == 0) { block = 1377; continue dispatch; }
                block = 1728; continue dispatch;
            }
            case 1728: { // 
                // DEX operation 1728: iget-object v3, v2, Lcom/cxincx/jz/setting/auto/parser/ParserModel;->account2:Ljava/lang/String;
                o3 = ((com.cxincx.jz.setting.auto.parser.ParserModel) o2).account2;
                // DEX operation 1729: const-string v4, "\n"
                o4 = "\n";
                // DEX operation 1730: invoke-virtual {v3, v4}, Ljava/lang/String;->indexOf(Ljava/lang/String;)I
                i4 = ((java.lang.String) o3).indexOf(((java.lang.String) o4));
                // DEX operation 1732: const/4 v5, 0x0
                i5 = 0;
                o5 = null;
                // DEX operation 1733: invoke-virtual {v3, v5, v4}, Ljava/lang/String;->substring(II)Ljava/lang/String;
                o3 = ((java.lang.String) o3).substring(i5, i4);
                // DEX operation 1735: iput-object v3, v2, Lcom/cxincx/jz/setting/auto/parser/ParserModel;->account2:Ljava/lang/String;
                ((com.cxincx.jz.setting.auto.parser.ParserModel) o2).account2 = ((java.lang.String) o3);
                // DEX operation 1736: goto/16 :goto_2b
                block = 1377; continue dispatch;
            }
            case 1737: { // :cond_7a
                // DEX operation 1737: const-string v3, "\u63d0\u73b0\u8bf4\u660e"
                o3 = "\u63d0\u73b0\u8bf4\u660e";
                // DEX operation 1738: invoke-virtual {v3, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z
                i3 = ((java.lang.String) o3).equals(((java.lang.Object) o7)) ? 1 : 0;
                // DEX operation 1740: if-eqz v3, :cond_7b
                if (i3 == 0) { block = 1745; continue dispatch; }
                block = 1741; continue dispatch;
            }
            case 1741: { // 
                // DEX operation 1741: iput-object v12, v2, Lcom/cxincx/jz/setting/auto/parser/ParserModel;->account:Ljava/lang/String;
                ((com.cxincx.jz.setting.auto.parser.ParserModel) o2).account = ((java.lang.String) o12);
                // DEX operation 1742: const-string v3, "\u63d0\u73b0"
                o3 = "\u63d0\u73b0";
                // DEX operation 1743: iput-object v3, v2, Lcom/cxincx/jz/setting/auto/parser/ParserModel;->shop:Ljava/lang/String;
                ((com.cxincx.jz.setting.auto.parser.ParserModel) o2).shop = ((java.lang.String) o3);
                // DEX operation 1744: goto/16 :goto_2b
                block = 1377; continue dispatch;
            }
            case 1745: { // :cond_7b
                // DEX operation 1745: const-string v3, "\u8f6c\u51fa\u8bf4\u660e"
                o3 = "\u8f6c\u51fa\u8bf4\u660e";
                // DEX operation 1746: invoke-virtual {v3, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z
                i3 = ((java.lang.String) o3).equals(((java.lang.Object) o7)) ? 1 : 0;
                // DEX operation 1748: if-eqz v3, :cond_7c
                if (i3 == 0) { block = 1763; continue dispatch; }
                block = 1749; continue dispatch;
            }
            case 1749: { // 
                // DEX operation 1749: if-eqz v19, :cond_7c
                if (i19 == 0) { block = 1763; continue dispatch; }
                block = 1750; continue dispatch;
            }
            case 1750: { // 
                // DEX operation 1750: add-int/lit8 v15, v36, 0x1
                i15 = i36 + (1);
                // DEX operation 1751: invoke-interface {v1, v15}, Ljava/util/List;->get(I)Ljava/lang/Object;
                o3 = ((java.util.List) o1).get(i15);
                // DEX operation 1753: check-cast v3, Ljava/lang/String;
                o3 = ((java.lang.String) o3);
                // DEX operation 1754: invoke-virtual {v3, v10}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z
                i4 = ((java.lang.String) o3).contains(((java.lang.CharSequence) o10)) ? 1 : 0;
                // DEX operation 1756: if-eqz v4, :cond_5a
                if (i4 == 0) { block = 1377; continue dispatch; }
                block = 1757; continue dispatch;
            }
            case 1757: { // 
                // DEX operation 1757: invoke-virtual {v3, v10}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;
                o3 = ((java.lang.String) o3).split(((java.lang.String) o10));
                // DEX operation 1759: const/4 v5, 0x0
                i5 = 0;
                o5 = null;
                // DEX operation 1760: aget-object v3, v3, v5
                o3 = ((Object[]) o3)[i5];
                // DEX operation 1761: iput-object v3, v2, Lcom/cxincx/jz/setting/auto/parser/ParserModel;->account:Ljava/lang/String;
                ((com.cxincx.jz.setting.auto.parser.ParserModel) o2).account = ((java.lang.String) o3);
                // DEX operation 1762: goto/16 :goto_2b
                block = 1377; continue dispatch;
            }
            case 1763: { // :cond_7c
                // DEX operation 1763: const-string v3, "\u6536\u76ca\u53d1\u653e"
                o3 = "\u6536\u76ca\u53d1\u653e";
                // DEX operation 1764: invoke-virtual {v7, v3}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z
                i3 = ((java.lang.String) o7).contains(((java.lang.CharSequence) o3)) ? 1 : 0;
                // DEX operation 1766: if-nez v3, :cond_7d
                if (i3 != 0) { block = 1783; continue dispatch; }
                block = 1767; continue dispatch;
            }
            case 1767: { // 
                // DEX operation 1767: const-string v3, "\u5956\u52b1\u53d1\u653e"
                o3 = "\u5956\u52b1\u53d1\u653e";
                // DEX operation 1768: invoke-virtual {v7, v3}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z
                i3 = ((java.lang.String) o7).contains(((java.lang.CharSequence) o3)) ? 1 : 0;
                // DEX operation 1770: if-nez v3, :cond_7d
                if (i3 != 0) { block = 1783; continue dispatch; }
                block = 1771; continue dispatch;
            }
            case 1771: { // 
                // DEX operation 1771: const-string v3, "\u7406\u8d22\u8d4e\u56de"
                o3 = "\u7406\u8d22\u8d4e\u56de";
                // DEX operation 1772: invoke-virtual {v7, v3}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z
                i3 = ((java.lang.String) o7).contains(((java.lang.CharSequence) o3)) ? 1 : 0;
                // DEX operation 1774: if-nez v3, :cond_7d
                if (i3 != 0) { block = 1783; continue dispatch; }
                block = 1775; continue dispatch;
            }
            case 1775: { // 
                // DEX operation 1775: const-string v3, "\u5356\u51fa\u81f3"
                o3 = "\u5356\u51fa\u81f3";
                // DEX operation 1776: invoke-virtual {v7, v3}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z
                i3 = ((java.lang.String) o7).contains(((java.lang.CharSequence) o3)) ? 1 : 0;
                // DEX operation 1778: if-nez v3, :cond_7d
                if (i3 != 0) { block = 1783; continue dispatch; }
                block = 1779; continue dispatch;
            }
            case 1779: { // 
                // DEX operation 1779: const-string v3, "\u4f59\u989d\u6536\u76ca"
                o3 = "\u4f59\u989d\u6536\u76ca";
                // DEX operation 1780: invoke-virtual {v7, v3}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z
                i3 = ((java.lang.String) o7).contains(((java.lang.CharSequence) o3)) ? 1 : 0;
                // DEX operation 1782: if-eqz v3, :cond_7e
                if (i3 == 0) { block = 1788; continue dispatch; }
                block = 1783; continue dispatch;
            }
            case 1783: { // :cond_7d
                // DEX operation 1783: move-object/from16 v9, v23
                o9 = o23;
                // DEX operation 1784: move-object/from16 v4, v24
                o4 = o24;
                // DEX operation 1785: move/from16 v11, v36
                i11 = i36;
                // DEX operation 1786: const/4 v3, 0x0
                i3 = 0;
                o3 = null;
                // DEX operation 1787: goto/16 :goto_3c
                block = 2361; continue dispatch;
            }
            case 1788: { // :cond_7e
                // DEX operation 1788: const-string v3, "\u5145\u503c\u6210\u529f"
                o3 = "\u5145\u503c\u6210\u529f";
                // DEX operation 1789: invoke-virtual {v3, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z
                i3 = ((java.lang.String) o3).equals(((java.lang.Object) o7)) ? 1 : 0;
                // DEX operation 1791: if-eqz v3, :cond_80
                if (i3 == 0) { block = 1819; continue dispatch; }
                block = 1792; continue dispatch;
            }
            case 1792: { // 
                // DEX operation 1792: if-eqz v19, :cond_80
                if (i19 == 0) { block = 1819; continue dispatch; }
                block = 1793; continue dispatch;
            }
            case 1793: { // 
                // DEX operation 1793: add-int/lit8 v15, v36, 0x1
                i15 = i36 + (1);
                // DEX operation 1794: invoke-interface {v1, v15}, Ljava/util/List;->get(I)Ljava/lang/Object;
                o3 = ((java.util.List) o1).get(i15);
                // DEX operation 1796: check-cast v3, Ljava/lang/String;
                o3 = ((java.lang.String) o3);
                // DEX operation 1797: invoke-static {v3}, La4/e;->t(Ljava/lang/String;)Z
                i3 = com.cxincx.jz.setting.auto.billparser.e.t(((java.lang.String) o3)) ? 1 : 0;
                // DEX operation 1799: if-eqz v3, :cond_5a
                if (i3 == 0) { block = 1377; continue dispatch; }
                block = 1800; continue dispatch;
            }
            case 1800: { // 
                // DEX operation 1800: invoke-interface {v1, v15}, Ljava/util/List;->get(I)Ljava/lang/Object;
                o3 = ((java.util.List) o1).get(i15);
                // DEX operation 1802: check-cast v3, Ljava/lang/String;
                o3 = ((java.lang.String) o3);
                // DEX operation 1803: invoke-virtual {v0, v8, v3}, La4/e;->m(Lcom/cxincx/jz/entity/DetailEntity;Ljava/lang/String;)V
                ((com.cxincx.jz.setting.auto.billparser.e) o0).m(((com.cxincx.jz.entity.DetailEntity) o8), ((java.lang.String) o3));
                // DEX operation 1804: const-string v3, "\u8bdd\u8d39"
                o3 = "\u8bdd\u8d39";
                // DEX operation 1805: invoke-static {v3, v1}, Lk0/a;->q(Ljava/lang/String;Ljava/util/List;)Z
                i3 = k0.a.q(((java.lang.String) o3), ((java.util.List) o1)) ? 1 : 0;
                // DEX operation 1807: if-eqz v3, :cond_7f
                if (i3 == 0) { block = 1815; continue dispatch; }
                block = 1808; continue dispatch;
            }
            case 1808: { // 
                // DEX operation 1808: const/4 v5, 0x0
                i5 = 0;
                o5 = null;
                // DEX operation 1809: iput v5, v8, Lcom/cxincx/jz/entity/DetailEntity;->detailType:I
                ((com.cxincx.jz.entity.DetailEntity) o8).detailType = i5;
                // DEX operation 1810: const-string v3, "\u8bdd\u8d39"
                o3 = "\u8bdd\u8d39";
                // DEX operation 1811: iput-object v3, v2, Lcom/cxincx/jz/setting/auto/parser/ParserModel;->shop:Ljava/lang/String;
                ((com.cxincx.jz.setting.auto.parser.ParserModel) o2).shop = ((java.lang.String) o3);
                // DEX operation 1812: const-string v3, "\u8bdd\u8d39\u5145\u503c"
                o3 = "\u8bdd\u8d39\u5145\u503c";
                // DEX operation 1813: iput-object v3, v8, Lcom/cxincx/jz/entity/DetailEntity;->remark:Ljava/lang/String;
                ((com.cxincx.jz.entity.DetailEntity) o8).remark = ((java.lang.String) o3);
                // DEX operation 1814: goto/16 :goto_2b
                block = 1377; continue dispatch;
            }
            case 1815: { // :cond_7f
                // DEX operation 1815: const/4 v3, 0x2
                i3 = 2;
                // DEX operation 1816: iput v3, v8, Lcom/cxincx/jz/entity/DetailEntity;->detailType:I
                ((com.cxincx.jz.entity.DetailEntity) o8).detailType = i3;
                // DEX operation 1817: iput-object v12, v2, Lcom/cxincx/jz/setting/auto/parser/ParserModel;->account2:Ljava/lang/String;
                ((com.cxincx.jz.setting.auto.parser.ParserModel) o2).account2 = ((java.lang.String) o12);
                // DEX operation 1818: goto/16 :goto_2b
                block = 1377; continue dispatch;
            }
            case 1819: { // :cond_80
                // DEX operation 1819: const-string v3, "\u670d\u52a1\u8d39"
                o3 = "\u670d\u52a1\u8d39";
                // DEX operation 1820: invoke-virtual {v3, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z
                i3 = ((java.lang.String) o3).equals(((java.lang.Object) o7)) ? 1 : 0;
                // DEX operation 1822: if-eqz v3, :cond_85
                if (i3 == 0) { block = 1857; continue dispatch; }
                block = 1823; continue dispatch;
            }
            case 1823: { // 
                // DEX operation 1823: if-eqz v19, :cond_85
                if (i19 == 0) { block = 1857; continue dispatch; }
                block = 1824; continue dispatch;
            }
            case 1824: { // 
                // DEX operation 1824: add-int/lit8 v15, v36, 0x1
                i15 = i36 + (1);
                // DEX operation 1825: invoke-interface {v1, v15}, Ljava/util/List;->get(I)Ljava/lang/Object;
                o3 = ((java.util.List) o1).get(i15);
                // DEX operation 1827: check-cast v3, Ljava/lang/String;
                o3 = ((java.lang.String) o3);
                // DEX operation 1828: invoke-virtual {v3, v14, v5}, Ljava/lang/String;->replace(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;
                o3 = ((java.lang.String) o3).replace(((java.lang.CharSequence) o14), ((java.lang.CharSequence) o5));
                // DEX operation 1830: move-object/from16 v4, v31
                o4 = o31;
                // DEX operation 1831: invoke-virtual {v3, v4, v5}, Ljava/lang/String;->replace(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;
                o3 = ((java.lang.String) o3).replace(((java.lang.CharSequence) o4), ((java.lang.CharSequence) o5));
                // DEX operation 1833: invoke-static {v3}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z
                i4 = android.text.TextUtils.isEmpty(((java.lang.CharSequence) o3)) ? 1 : 0;
                // DEX operation 1835: if-eqz v4, :cond_81
                if (i4 == 0) { block = 1843; continue dispatch; }
                block = 1836; continue dispatch;
            }
            case 1836: { // 
                // DEX operation 1836: add-int/lit8 v15, v36, 0x2
                i15 = i36 + (2);
                // DEX operation 1837: invoke-interface {v1}, Ljava/util/List;->size()I
                i4 = ((java.util.List) o1).size();
                // DEX operation 1839: if-ge v15, v4, :cond_81
                if (i15 >= i4) { block = 1843; continue dispatch; }
                block = 1840; continue dispatch;
            }
            case 1840: { // 
                // DEX operation 1840: invoke-interface {v1, v15}, Ljava/util/List;->get(I)Ljava/lang/Object;
                o3 = ((java.util.List) o1).get(i15);
                // DEX operation 1842: check-cast v3, Ljava/lang/String;
                o3 = ((java.lang.String) o3);
                block = 1843; continue dispatch;
            }
            case 1843: { // :cond_81
                // DEX operation 1843: invoke-static {v3}, La4/e;->t(Ljava/lang/String;)Z
                i4 = com.cxincx.jz.setting.auto.billparser.e.t(((java.lang.String) o3)) ? 1 : 0;
                // DEX operation 1845: if-eqz v4, :cond_82
                if (i4 == 0) { block = 1852; continue dispatch; }
                block = 1846; continue dispatch;
            }
            case 1846: { // 
                // DEX operation 1846: invoke-static {v3}, Lq2/d;->C(Ljava/lang/String;)D
                d3 = com.cxincx.jz.core.util.d.C(((java.lang.String) o3));
                // DEX operation 1848: iput-wide v3, v2, Lcom/cxincx/jz/setting/auto/parser/ParserModel;->handlingFee:D
                ((com.cxincx.jz.setting.auto.parser.ParserModel) o2).handlingFee = d3;
                // DEX operation 1849: const/4 v3, 0x0
                i3 = 0;
                o3 = null;
                // DEX operation 1850: iput-boolean v3, v2, Lcom/cxincx/jz/setting/auto/parser/ParserModel;->outIncludeHandlingFee:Z
                ((com.cxincx.jz.setting.auto.parser.ParserModel) o2).outIncludeHandlingFee = (i3 != 0);
                // DEX operation 1851: goto :goto_32
                block = 1853; continue dispatch;
            }
            case 1852: { // :cond_82
                // DEX operation 1852: const/4 v3, 0x0
                i3 = 0;
                o3 = null;
                block = 1853; continue dispatch;
            }
            case 1853: { // :cond_83, :goto_32
                // DEX operation 1853: move-object/from16 v9, v23
                o9 = o23;
                // DEX operation 1854: move-object/from16 v4, v24
                o4 = o24;
                block = 1855; continue dispatch;
            }
            case 1855: { // :cond_84, :goto_33
                // DEX operation 1855: move/from16 v11, v36
                i11 = i36;
                // DEX operation 1856: goto/16 :goto_15
                block = 633; continue dispatch;
            }
            case 1857: { // :cond_85
                // DEX operation 1857: move-object/from16 v4, v31
                o4 = o31;
                // DEX operation 1858: const/4 v3, 0x0
                i3 = 0;
                o3 = null;
                // DEX operation 1859: const-string v9, "\u63d0\u73b0\u91d1\u989d"
                o9 = "\u63d0\u73b0\u91d1\u989d";
                // DEX operation 1860: invoke-virtual {v9, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z
                i9 = ((java.lang.String) o9).equals(((java.lang.Object) o7)) ? 1 : 0;
                // DEX operation 1862: if-eqz v9, :cond_86
                if (i9 == 0) { block = 1880; continue dispatch; }
                block = 1863; continue dispatch;
            }
            case 1863: { // 
                // DEX operation 1863: if-eqz v19, :cond_86
                if (i19 == 0) { block = 1880; continue dispatch; }
                block = 1864; continue dispatch;
            }
            case 1864: { // 
                // DEX operation 1864: add-int/lit8 v15, v36, 0x1
                i15 = i36 + (1);
                // DEX operation 1865: invoke-interface {v1, v15}, Ljava/util/List;->get(I)Ljava/lang/Object;
                o6 = ((java.util.List) o1).get(i15);
                // DEX operation 1867: check-cast v6, Ljava/lang/String;
                o6 = ((java.lang.String) o6);
                // DEX operation 1868: invoke-virtual {v6, v14, v5}, Ljava/lang/String;->replace(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;
                o6 = ((java.lang.String) o6).replace(((java.lang.CharSequence) o14), ((java.lang.CharSequence) o5));
                // DEX operation 1870: invoke-virtual {v6, v4, v5}, Ljava/lang/String;->replace(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;
                o4 = ((java.lang.String) o6).replace(((java.lang.CharSequence) o4), ((java.lang.CharSequence) o5));
                // DEX operation 1872: invoke-static {v4}, La4/e;->t(Ljava/lang/String;)Z
                i5 = com.cxincx.jz.setting.auto.billparser.e.t(((java.lang.String) o4)) ? 1 : 0;
                // DEX operation 1874: if-eqz v5, :cond_83
                if (i5 == 0) { block = 1853; continue dispatch; }
                block = 1875; continue dispatch;
            }
            case 1875: { // 
                // DEX operation 1875: invoke-virtual {v0, v8, v4}, La4/e;->m(Lcom/cxincx/jz/entity/DetailEntity;Ljava/lang/String;)V
                ((com.cxincx.jz.setting.auto.billparser.e) o0).m(((com.cxincx.jz.entity.DetailEntity) o8), ((java.lang.String) o4));
                // DEX operation 1876: const/4 v11, 0x2
                i11 = 2;
                // DEX operation 1877: iput v11, v8, Lcom/cxincx/jz/entity/DetailEntity;->detailType:I
                ((com.cxincx.jz.entity.DetailEntity) o8).detailType = i11;
                // DEX operation 1878: iput-object v12, v2, Lcom/cxincx/jz/setting/auto/parser/ParserModel;->account:Ljava/lang/String;
                ((com.cxincx.jz.setting.auto.parser.ParserModel) o2).account = ((java.lang.String) o12);
                // DEX operation 1879: goto :goto_32
                block = 1853; continue dispatch;
            }
            case 1880: { // :cond_86
                // DEX operation 1880: const-string v4, "\u4ed8\u6b3e\u65b9\u7559\u8a00"
                o4 = "\u4ed8\u6b3e\u65b9\u7559\u8a00";
                // DEX operation 1881: invoke-virtual {v4, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z
                i4 = ((java.lang.String) o4).equals(((java.lang.Object) o7)) ? 1 : 0;
                // DEX operation 1883: const-string v9, "\u4ea4\u6613\u8be6\u60c5"
                o9 = "\u4ea4\u6613\u8be6\u60c5";
                // DEX operation 1884: if-nez v4, :cond_87
                if (i4 != 0) { block = 1901; continue dispatch; }
                block = 1885; continue dispatch;
            }
            case 1885: { // 
                // DEX operation 1885: const-string v4, "\u4ed8\u6b3e\u5907\u6ce8"
                o4 = "\u4ed8\u6b3e\u5907\u6ce8";
                // DEX operation 1886: invoke-virtual {v4, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z
                i4 = ((java.lang.String) o4).equals(((java.lang.Object) o7)) ? 1 : 0;
                // DEX operation 1888: if-nez v4, :cond_87
                if (i4 != 0) { block = 1901; continue dispatch; }
                block = 1889; continue dispatch;
            }
            case 1889: { // 
                // DEX operation 1889: const-string v4, "\u670d\u52a1\u8be6\u60c5"
                o4 = "\u670d\u52a1\u8be6\u60c5";
                // DEX operation 1890: invoke-virtual {v4, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z
                i4 = ((java.lang.String) o4).equals(((java.lang.Object) o7)) ? 1 : 0;
                // DEX operation 1892: if-nez v4, :cond_87
                if (i4 != 0) { block = 1901; continue dispatch; }
                block = 1893; continue dispatch;
            }
            case 1893: { // 
                // DEX operation 1893: move-object/from16 v4, v24
                o4 = o24;
                // DEX operation 1894: invoke-virtual {v4, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z
                i10 = ((java.lang.String) o4).equals(((java.lang.Object) o7)) ? 1 : 0;
                // DEX operation 1896: if-nez v10, :cond_88
                if (i10 != 0) { block = 1902; continue dispatch; }
                block = 1897; continue dispatch;
            }
            case 1897: { // 
                // DEX operation 1897: invoke-virtual {v9, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z
                i10 = ((java.lang.String) o9).equals(((java.lang.Object) o7)) ? 1 : 0;
                // DEX operation 1899: if-eqz v10, :cond_99
                if (i10 == 0) { block = 2083; continue dispatch; }
                block = 1900; continue dispatch;
            }
            case 1900: { // 
                // DEX operation 1900: goto :goto_34
                block = 1902; continue dispatch;
            }
            case 1901: { // :cond_87
                // DEX operation 1901: move-object/from16 v4, v24
                o4 = o24;
                block = 1902; continue dispatch;
            }
            case 1902: { // :cond_88, :goto_34
                // DEX operation 1902: if-eqz v19, :cond_99
                if (i19 == 0) { block = 2083; continue dispatch; }
                block = 1903; continue dispatch;
            }
            case 1903: { // 
                // DEX operation 1903: const-string v10, "\u670d\u52a1\u8be6\u60c5"
                o10 = "\u670d\u52a1\u8be6\u60c5";
                // DEX operation 1904: invoke-virtual {v10, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z
                i10 = ((java.lang.String) o10).equals(((java.lang.Object) o7)) ? 1 : 0;
                // DEX operation 1906: const-string v13, "\u66f4\u591a"
                o13 = "\u66f4\u591a";
                // DEX operation 1907: if-nez v10, :cond_89
                if (i10 != 0) { block = 1914; continue dispatch; }
                block = 1908; continue dispatch;
            }
            case 1908: { // 
                // DEX operation 1908: invoke-virtual {v4, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z
                i10 = ((java.lang.String) o4).equals(((java.lang.Object) o7)) ? 1 : 0;
                // DEX operation 1910: if-nez v10, :cond_89
                if (i10 != 0) { block = 1914; continue dispatch; }
                block = 1911; continue dispatch;
            }
            case 1911: { // 
                // DEX operation 1911: invoke-virtual {v9, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z
                i10 = ((java.lang.String) o9).equals(((java.lang.Object) o7)) ? 1 : 0;
                // DEX operation 1913: if-eqz v10, :cond_93
                if (i10 == 0) { block = 2030; continue dispatch; }
                block = 1914; continue dispatch;
            }
            case 1914: { // :cond_89
                // DEX operation 1914: add-int/lit8 v15, v36, 0x1
                i15 = i36 + (1);
                // DEX operation 1915: invoke-interface {v1, v15}, Ljava/util/List;->get(I)Ljava/lang/Object;
                o10 = ((java.util.List) o1).get(i15);
                // DEX operation 1917: move-object/from16 v14, v37
                o14 = o37;
                // DEX operation 1918: invoke-virtual {v14, v10}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z
                i10 = ((java.lang.String) o14).equals(((java.lang.Object) o10)) ? 1 : 0;
                // DEX operation 1920: if-nez v10, :cond_8a
                if (i10 != 0) { block = 1933; continue dispatch; }
                block = 1921; continue dispatch;
            }
            case 1921: { // 
                // DEX operation 1921: const-string v10, "\u5546\u54c1\u56fe\u7247"
                o10 = "\u5546\u54c1\u56fe\u7247";
                // DEX operation 1922: invoke-interface {v1, v15}, Ljava/util/List;->get(I)Ljava/lang/Object;
                o14 = ((java.util.List) o1).get(i15);
                // DEX operation 1924: invoke-virtual {v10, v14}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z
                i10 = ((java.lang.String) o10).equals(((java.lang.Object) o14)) ? 1 : 0;
                // DEX operation 1926: if-nez v10, :cond_8a
                if (i10 != 0) { block = 1933; continue dispatch; }
                block = 1927; continue dispatch;
            }
            case 1927: { // 
                // DEX operation 1927: invoke-interface {v1, v15}, Ljava/util/List;->get(I)Ljava/lang/Object;
                o10 = ((java.util.List) o1).get(i15);
                // DEX operation 1929: check-cast v10, Ljava/lang/String;
                o10 = ((java.lang.String) o10);
                // DEX operation 1930: invoke-virtual {v0, v10}, La4/e;->i(Ljava/lang/String;)Z
                i10 = ((com.cxincx.jz.setting.auto.billparser.e) o0).i(((java.lang.String) o10)) ? 1 : 0;
                // DEX operation 1932: if-eqz v10, :cond_93
                if (i10 == 0) { block = 2030; continue dispatch; }
                block = 1933; continue dispatch;
            }
            case 1933: { // :cond_8a
                // DEX operation 1933: add-int/lit8 v15, v36, 0x2
                i15 = i36 + (2);
                // DEX operation 1934: invoke-interface {v1}, Ljava/util/List;->size()I
                i10 = ((java.util.List) o1).size();
                // DEX operation 1936: if-ge v15, v10, :cond_93
                if (i15 >= i10) { block = 2030; continue dispatch; }
                block = 1937; continue dispatch;
            }
            case 1937: { // 
                // DEX operation 1937: invoke-interface {v1, v15}, Ljava/util/List;->get(I)Ljava/lang/Object;
                o10 = ((java.util.List) o1).get(i15);
                // DEX operation 1939: invoke-virtual {v13, v10}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z
                i10 = ((java.lang.String) o13).equals(((java.lang.Object) o10)) ? 1 : 0;
                // DEX operation 1941: if-eqz v10, :cond_8c
                if (i10 == 0) { block = 1945; continue dispatch; }
                block = 1942; continue dispatch;
            }
            case 1942: { // :cond_8b, :goto_35
                // DEX operation 1942: move/from16 v10, v20
                i10 = i20;
                // DEX operation 1943: move-object/from16 v9, v23
                o9 = o23;
                // DEX operation 1944: goto/16 :goto_25
                block = 1109; continue dispatch;
            }
            case 1945: { // :cond_8c
                // DEX operation 1945: invoke-interface {v1, v15}, Ljava/util/List;->get(I)Ljava/lang/Object;
                o10 = ((java.util.List) o1).get(i15);
                // DEX operation 1947: check-cast v10, Ljava/lang/String;
                o10 = ((java.lang.String) o10);
                // DEX operation 1948: iput-object v10, v8, Lcom/cxincx/jz/entity/DetailEntity;->remark:Ljava/lang/String;
                ((com.cxincx.jz.entity.DetailEntity) o8).remark = ((java.lang.String) o10);
                // DEX operation 1949: invoke-virtual {v9, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z
                i7 = ((java.lang.String) o9).equals(((java.lang.Object) o7)) ? 1 : 0;
                // DEX operation 1951: if-eqz v7, :cond_92
                if (i7 == 0) { block = 2006; continue dispatch; }
                block = 1952; continue dispatch;
            }
            case 1952: { // 
                // DEX operation 1952: add-int/lit8 v7, v36, 0x4
                i7 = i36 + (4);
                // DEX operation 1953: const-string v9, "\u5171"
                o9 = "\u5171";
                // DEX operation 1954: const-string v10, "\u4ef6"
                o10 = "\u4ef6";
                // DEX operation 1955: filled-new-array {v9, v10}, [Ljava/lang/String;
                o9 = new java.lang.String[] {((java.lang.String) o9), ((java.lang.String) o10)};
                // DEX operation 1957: invoke-static {v9, v1, v7}, Lk0/a;->r([Ljava/lang/String;Ljava/util/List;I)Z
                i9 = k0.a.r(((java.lang.String[]) o9), ((java.util.List) o1), i7) ? 1 : 0;
                // DEX operation 1959: if-nez v9, :cond_8d
                if (i9 != 0) { block = 1966; continue dispatch; }
                block = 1960; continue dispatch;
            }
            case 1960: { // 
                // DEX operation 1960: const-string v9, "\u9000\u7968\u6539\u7b7e"
                o9 = "\u9000\u7968\u6539\u7b7e";
                // DEX operation 1961: filled-new-array {v9}, [Ljava/lang/String;
                o9 = new java.lang.String[] {((java.lang.String) o9)};
                // DEX operation 1963: invoke-static {v9, v1, v7}, Lk0/a;->r([Ljava/lang/String;Ljava/util/List;I)Z
                i9 = k0.a.r(((java.lang.String[]) o9), ((java.util.List) o1), i7) ? 1 : 0;
                // DEX operation 1965: if-eqz v9, :cond_92
                if (i9 == 0) { block = 2006; continue dispatch; }
                block = 1966; continue dispatch;
            }
            case 1966: { // :cond_8d
                // DEX operation 1966: iput-object v5, v8, Lcom/cxincx/jz/entity/DetailEntity;->remark:Ljava/lang/String;
                ((com.cxincx.jz.entity.DetailEntity) o8).remark = ((java.lang.String) o5);
                // DEX operation 1967: move v15, v7
                i15 = i7;
                block = 1968; continue dispatch;
            }
            case 1968: { // :goto_36
                // DEX operation 1968: invoke-interface {v1}, Ljava/util/List;->size()I
                i5 = ((java.util.List) o1).size();
                // DEX operation 1970: if-ge v15, v5, :cond_97
                if (i15 >= i5) { block = 2058; continue dispatch; }
                block = 1971; continue dispatch;
            }
            case 1971: { // 
                // DEX operation 1971: add-int/lit8 v5, v15, 0x1
                i5 = i15 + (1);
                // DEX operation 1972: invoke-interface {v1, v15}, Ljava/util/List;->get(I)Ljava/lang/Object;
                o6 = ((java.util.List) o1).get(i15);
                // DEX operation 1974: check-cast v6, Ljava/lang/String;
                o6 = ((java.lang.String) o6);
                // DEX operation 1975: const-string v7, "\u5171"
                o7 = "\u5171";
                // DEX operation 1976: invoke-virtual {v6, v7}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z
                i7 = ((java.lang.String) o6).contains(((java.lang.CharSequence) o7)) ? 1 : 0;
                // DEX operation 1978: if-eqz v7, :cond_8e
                if (i7 == 0) { block = 1984; continue dispatch; }
                block = 1979; continue dispatch;
            }
            case 1979: { // 
                // DEX operation 1979: const-string v7, "\u4ef6"
                o7 = "\u4ef6";
                // DEX operation 1980: invoke-virtual {v6, v7}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z
                i7 = ((java.lang.String) o6).contains(((java.lang.CharSequence) o7)) ? 1 : 0;
                // DEX operation 1982: if-eqz v7, :cond_8e
                if (i7 == 0) { block = 1984; continue dispatch; }
                block = 1983; continue dispatch;
            }
            case 1983: { // 
                // DEX operation 1983: goto :goto_37
                block = 1992; continue dispatch;
            }
            case 1984: { // :cond_8e
                // DEX operation 1984: invoke-virtual {v6, v13}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z
                i7 = ((java.lang.String) o6).equals(((java.lang.Object) o13)) ? 1 : 0;
                // DEX operation 1986: if-eqz v7, :cond_8f
                if (i7 == 0) { block = 1988; continue dispatch; }
                block = 1987; continue dispatch;
            }
            case 1987: { // 
                // DEX operation 1987: goto :goto_37
                block = 1992; continue dispatch;
            }
            case 1988: { // :cond_8f
                // DEX operation 1988: const-string v7, "\u9000\u7968\u6539\u7b7e"
                o7 = "\u9000\u7968\u6539\u7b7e";
                // DEX operation 1989: invoke-virtual {v6, v7}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z
                i7 = ((java.lang.String) o6).contains(((java.lang.CharSequence) o7)) ? 1 : 0;
                // DEX operation 1991: if-eqz v7, :cond_90
                if (i7 == 0) { block = 1994; continue dispatch; }
                block = 1992; continue dispatch;
            }
            case 1992: { // :goto_37
                // DEX operation 1992: move v15, v5
                i15 = i5;
                // DEX operation 1993: goto/16 :goto_3b
                block = 2058; continue dispatch;
            }
            case 1994: { // :cond_90
                // DEX operation 1994: invoke-virtual {v0, v6}, La4/e;->i(Ljava/lang/String;)Z
                i7 = ((com.cxincx.jz.setting.auto.billparser.e) o0).i(((java.lang.String) o6)) ? 1 : 0;
                // DEX operation 1996: if-eqz v7, :cond_91
                if (i7 == 0) { block = 1998; continue dispatch; }
                block = 1997; continue dispatch;
            }
            case 1997: { // 
                // DEX operation 1997: goto :goto_38
                block = 2004; continue dispatch;
            }
            case 1998: { // :cond_91
                // DEX operation 1998: new-instance v7, Ljava/lang/StringBuilder;
                // Allocation paired with the original constructor below.
                // DEX operation 1999: invoke-direct {v7}, Ljava/lang/StringBuilder;-><init>()V
                o7 = new java.lang.StringBuilder();
                // DEX operation 2000: iget-object v9, v8, Lcom/cxincx/jz/entity/DetailEntity;->remark:Ljava/lang/String;
                o9 = ((com.cxincx.jz.entity.DetailEntity) o8).remark;
                // DEX operation 2001: invoke-static {v7, v9, v6}, Landroidx/appcompat/app/f;->q(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
                o6 = androidx.appcompat.app.f.q(((java.lang.StringBuilder) o7), ((java.lang.String) o9), ((java.lang.String) o6));
                // DEX operation 2003: iput-object v6, v8, Lcom/cxincx/jz/entity/DetailEntity;->remark:Ljava/lang/String;
                ((com.cxincx.jz.entity.DetailEntity) o8).remark = ((java.lang.String) o6);
                block = 2004; continue dispatch;
            }
            case 2004: { // :goto_38
                // DEX operation 2004: move v15, v5
                i15 = i5;
                // DEX operation 2005: goto :goto_36
                block = 1968; continue dispatch;
            }
            case 2006: { // :cond_92
                // DEX operation 2006: add-int/lit8 v5, v36, 0x3
                i5 = i36 + (3);
                // DEX operation 2007: invoke-interface {v1}, Ljava/util/List;->size()I
                i7 = ((java.util.List) o1).size();
                // DEX operation 2009: if-ge v5, v7, :cond_97
                if (i5 >= i7) { block = 2058; continue dispatch; }
                block = 2010; continue dispatch;
            }
            case 2010: { // 
                // DEX operation 2010: invoke-interface {v1, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;
                o7 = ((java.util.List) o1).get(i5);
                // DEX operation 2012: check-cast v7, Ljava/lang/String;
                o7 = ((java.lang.String) o7);
                // DEX operation 2013: const-string v9, "\u652f\u4ed8\u573a\u666f"
                o9 = "\u652f\u4ed8\u573a\u666f";
                // DEX operation 2014: invoke-virtual {v7, v9}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z
                i7 = ((java.lang.String) o7).contains(((java.lang.CharSequence) o9)) ? 1 : 0;
                // DEX operation 2016: if-eqz v7, :cond_97
                if (i7 == 0) { block = 2058; continue dispatch; }
                block = 2017; continue dispatch;
            }
            case 2017: { // 
                // DEX operation 2017: new-instance v7, Ljava/lang/StringBuilder;
                // Allocation paired with the original constructor below.
                // DEX operation 2018: invoke-direct {v7}, Ljava/lang/StringBuilder;-><init>()V
                o7 = new java.lang.StringBuilder();
                // DEX operation 2019: iget-object v9, v8, Lcom/cxincx/jz/entity/DetailEntity;->remark:Ljava/lang/String;
                o9 = ((com.cxincx.jz.entity.DetailEntity) o8).remark;
                // DEX operation 2020: invoke-virtual {v7, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;
                ((java.lang.StringBuilder) o7).append(((java.lang.String) o9));
                // DEX operation 2021: invoke-virtual {v7, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;
                ((java.lang.StringBuilder) o7).append(((java.lang.String) o6));
                // DEX operation 2022: invoke-interface {v1, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;
                o6 = ((java.util.List) o1).get(i5);
                // DEX operation 2024: check-cast v6, Ljava/lang/String;
                o6 = ((java.lang.String) o6);
                // DEX operation 2025: invoke-virtual {v7, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;
                ((java.lang.StringBuilder) o7).append(((java.lang.String) o6));
                // DEX operation 2026: invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;
                o6 = ((java.lang.StringBuilder) o7).toString();
                // DEX operation 2028: iput-object v6, v8, Lcom/cxincx/jz/entity/DetailEntity;->remark:Ljava/lang/String;
                ((com.cxincx.jz.entity.DetailEntity) o8).remark = ((java.lang.String) o6);
                // DEX operation 2029: goto :goto_37
                block = 1992; continue dispatch;
            }
            case 2030: { // :cond_93
                // DEX operation 2030: add-int/lit8 v15, v36, 0x1
                i15 = i36 + (1);
                // DEX operation 2031: invoke-interface {v1, v15}, Ljava/util/List;->get(I)Ljava/lang/Object;
                o5 = ((java.util.List) o1).get(i15);
                // DEX operation 2033: invoke-virtual {v13, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z
                i5 = ((java.lang.String) o13).equals(((java.lang.Object) o5)) ? 1 : 0;
                // DEX operation 2035: if-eqz v5, :cond_95
                if (i5 == 0) { block = 2038; continue dispatch; }
                block = 2036; continue dispatch;
            }
            case 2036: { // :cond_94, :goto_39
                // DEX operation 2036: move-object/from16 v9, v23
                o9 = o23;
                // DEX operation 2037: goto/16 :goto_33
                block = 1855; continue dispatch;
            }
            case 2038: { // :cond_95
                // DEX operation 2038: iget-object v5, v8, Lcom/cxincx/jz/entity/DetailEntity;->remark:Ljava/lang/String;
                o5 = ((com.cxincx.jz.entity.DetailEntity) o8).remark;
                // DEX operation 2039: if-eqz v5, :cond_96
                if (o5 == null) { block = 2053; continue dispatch; }
                block = 2040; continue dispatch;
            }
            case 2040: { // 
                // DEX operation 2040: new-instance v5, Ljava/lang/StringBuilder;
                // Allocation paired with the original constructor below.
                // DEX operation 2041: invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V
                o5 = new java.lang.StringBuilder();
                // DEX operation 2042: iget-object v7, v8, Lcom/cxincx/jz/entity/DetailEntity;->remark:Ljava/lang/String;
                o7 = ((com.cxincx.jz.entity.DetailEntity) o8).remark;
                // DEX operation 2043: invoke-virtual {v5, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;
                ((java.lang.StringBuilder) o5).append(((java.lang.String) o7));
                // DEX operation 2044: invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;
                ((java.lang.StringBuilder) o5).append(((java.lang.String) o6));
                // DEX operation 2045: invoke-interface {v1, v15}, Ljava/util/List;->get(I)Ljava/lang/Object;
                o6 = ((java.util.List) o1).get(i15);
                // DEX operation 2047: check-cast v6, Ljava/lang/String;
                o6 = ((java.lang.String) o6);
                // DEX operation 2048: invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;
                ((java.lang.StringBuilder) o5).append(((java.lang.String) o6));
                // DEX operation 2049: invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;
                o5 = ((java.lang.StringBuilder) o5).toString();
                // DEX operation 2051: iput-object v5, v8, Lcom/cxincx/jz/entity/DetailEntity;->remark:Ljava/lang/String;
                ((com.cxincx.jz.entity.DetailEntity) o8).remark = ((java.lang.String) o5);
                // DEX operation 2052: goto :goto_3a
                block = 2057; continue dispatch;
            }
            case 2053: { // :cond_96
                // DEX operation 2053: invoke-interface {v1, v15}, Ljava/util/List;->get(I)Ljava/lang/Object;
                o5 = ((java.util.List) o1).get(i15);
                // DEX operation 2055: check-cast v5, Ljava/lang/String;
                o5 = ((java.lang.String) o5);
                // DEX operation 2056: iput-object v5, v8, Lcom/cxincx/jz/entity/DetailEntity;->remark:Ljava/lang/String;
                ((com.cxincx.jz.entity.DetailEntity) o8).remark = ((java.lang.String) o5);
                block = 2057; continue dispatch;
            }
            case 2057: { // :goto_3a
                // DEX operation 2057: move/from16 v15, v36
                i15 = i36;
                block = 2058; continue dispatch;
            }
            case 2058: { // :cond_97, :goto_3b
                // DEX operation 2058: iget-object v5, v8, Lcom/cxincx/jz/entity/DetailEntity;->remark:Ljava/lang/String;
                o5 = ((com.cxincx.jz.entity.DetailEntity) o8).remark;
                // DEX operation 2059: if-eqz v5, :cond_8b
                if (o5 == null) { block = 1942; continue dispatch; }
                block = 2060; continue dispatch;
            }
            case 2060: { // 
                // DEX operation 2060: const-string v6, "\u5c0f\u732a\u6512\u94b1"
                o6 = "\u5c0f\u732a\u6512\u94b1";
                // DEX operation 2061: invoke-virtual {v5, v6}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z
                i5 = ((java.lang.String) o5).contains(((java.lang.CharSequence) o6)) ? 1 : 0;
                // DEX operation 2063: if-eqz v5, :cond_98
                if (i5 == 0) { block = 2068; continue dispatch; }
                block = 2064; continue dispatch;
            }
            case 2064: { // 
                // DEX operation 2064: const/4 v5, 0x2
                i5 = 2;
                // DEX operation 2065: iput v5, v8, Lcom/cxincx/jz/entity/DetailEntity;->detailType:I
                ((com.cxincx.jz.entity.DetailEntity) o8).detailType = i5;
                // DEX operation 2066: iput-object v11, v2, Lcom/cxincx/jz/setting/auto/parser/ParserModel;->account2:Ljava/lang/String;
                ((com.cxincx.jz.setting.auto.parser.ParserModel) o2).account2 = ((java.lang.String) o11);
                // DEX operation 2067: goto/16 :goto_35
                block = 1942; continue dispatch;
            }
            case 2068: { // :cond_98
                // DEX operation 2068: const/4 v5, 0x2
                i5 = 2;
                // DEX operation 2069: iget-object v6, v8, Lcom/cxincx/jz/entity/DetailEntity;->remark:Ljava/lang/String;
                o6 = ((com.cxincx.jz.entity.DetailEntity) o8).remark;
                // DEX operation 2070: const-string v7, "\u4e70\u5165"
                o7 = "\u4e70\u5165";
                // DEX operation 2071: invoke-virtual {v6, v7}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z
                i6 = ((java.lang.String) o6).contains(((java.lang.CharSequence) o7)) ? 1 : 0;
                // DEX operation 2073: if-eqz v6, :cond_8b
                if (i6 == 0) { block = 1942; continue dispatch; }
                block = 2074; continue dispatch;
            }
            case 2074: { // 
                // DEX operation 2074: iget-object v6, v8, Lcom/cxincx/jz/entity/DetailEntity;->remark:Ljava/lang/String;
                o6 = ((com.cxincx.jz.entity.DetailEntity) o8).remark;
                // DEX operation 2075: const-string v7, "\u8682\u8681\u8d22\u5bcc"
                o7 = "\u8682\u8681\u8d22\u5bcc";
                // DEX operation 2076: invoke-virtual {v6, v7}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z
                i6 = ((java.lang.String) o6).contains(((java.lang.CharSequence) o7)) ? 1 : 0;
                // DEX operation 2078: if-eqz v6, :cond_8b
                if (i6 == 0) { block = 1942; continue dispatch; }
                block = 2079; continue dispatch;
            }
            case 2079: { // 
                // DEX operation 2079: iput v5, v8, Lcom/cxincx/jz/entity/DetailEntity;->detailType:I
                ((com.cxincx.jz.entity.DetailEntity) o8).detailType = i5;
                // DEX operation 2080: const-string v5, "\u8682\u8681\u8d22\u5bcc"
                o5 = "\u8682\u8681\u8d22\u5bcc";
                // DEX operation 2081: iput-object v5, v2, Lcom/cxincx/jz/setting/auto/parser/ParserModel;->account2:Ljava/lang/String;
                ((com.cxincx.jz.setting.auto.parser.ParserModel) o2).account2 = ((java.lang.String) o5);
                // DEX operation 2082: goto/16 :goto_35
                block = 1942; continue dispatch;
            }
            case 2083: { // :cond_99
                // DEX operation 2083: const-string v9, "\u4ea4\u6613\u7c7b\u578b"
                o9 = "\u4ea4\u6613\u7c7b\u578b";
                // DEX operation 2084: invoke-virtual {v9, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z
                i9 = ((java.lang.String) o9).equals(((java.lang.Object) o7)) ? 1 : 0;
                // DEX operation 2086: if-eqz v9, :cond_9a
                if (i9 == 0) { block = 2101; continue dispatch; }
                block = 2087; continue dispatch;
            }
            case 2087: { // 
                // DEX operation 2087: if-eqz v19, :cond_9a
                if (i19 == 0) { block = 2101; continue dispatch; }
                block = 2088; continue dispatch;
            }
            case 2088: { // 
                // DEX operation 2088: add-int/lit8 v15, v36, 0x1
                i15 = i36 + (1);
                // DEX operation 2089: invoke-interface {v1, v15}, Ljava/util/List;->get(I)Ljava/lang/Object;
                o5 = ((java.util.List) o1).get(i15);
                // DEX operation 2091: check-cast v5, Ljava/lang/String;
                o5 = ((java.lang.String) o5);
                // DEX operation 2092: iput-object v5, v8, Lcom/cxincx/jz/entity/DetailEntity;->remark:Ljava/lang/String;
                ((com.cxincx.jz.entity.DetailEntity) o8).remark = ((java.lang.String) o5);
                // DEX operation 2093: iput-object v5, v2, Lcom/cxincx/jz/setting/auto/parser/ParserModel;->shop:Ljava/lang/String;
                ((com.cxincx.jz.setting.auto.parser.ParserModel) o2).shop = ((java.lang.String) o5);
                // DEX operation 2094: move-object/from16 v9, v29
                o9 = o29;
                // DEX operation 2095: invoke-virtual {v9, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z
                i5 = ((java.lang.String) o9).equals(((java.lang.Object) o5)) ? 1 : 0;
                // DEX operation 2097: if-eqz v5, :cond_94
                if (i5 == 0) { block = 2036; continue dispatch; }
                block = 2098; continue dispatch;
            }
            case 2098: { // 
                // DEX operation 2098: const/4 v11, 0x2
                i11 = 2;
                // DEX operation 2099: iput v11, v8, Lcom/cxincx/jz/entity/DetailEntity;->detailType:I
                ((com.cxincx.jz.entity.DetailEntity) o8).detailType = i11;
                // DEX operation 2100: goto/16 :goto_39
                block = 2036; continue dispatch;
            }
            case 2101: { // :cond_9a
                // DEX operation 2101: move-object/from16 v9, v29
                o9 = o29;
                // DEX operation 2102: const-string v10, "\u4ed8\u6b3e\u8d26\u6237"
                o10 = "\u4ed8\u6b3e\u8d26\u6237";
                // DEX operation 2103: invoke-virtual {v10, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z
                i10 = ((java.lang.String) o10).equals(((java.lang.Object) o7)) ? 1 : 0;
                // DEX operation 2105: if-eqz v10, :cond_9b
                if (i10 == 0) { block = 2125; continue dispatch; }
                block = 2106; continue dispatch;
            }
            case 2106: { // 
                // DEX operation 2106: add-int/lit8 v10, v36, 0x2
                i10 = i36 + (2);
                // DEX operation 2107: invoke-interface {v1}, Ljava/util/List;->size()I
                i11 = ((java.util.List) o1).size();
                // DEX operation 2109: if-ge v10, v11, :cond_9b
                if (i10 >= i11) { block = 2125; continue dispatch; }
                block = 2110; continue dispatch;
            }
            case 2110: { // 
                // DEX operation 2110: new-instance v5, Ljava/lang/StringBuilder;
                // Allocation paired with the original constructor below.
                // DEX operation 2111: invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V
                o5 = new java.lang.StringBuilder();
                // DEX operation 2112: add-int/lit8 v15, v36, 0x1
                i15 = i36 + (1);
                // DEX operation 2113: invoke-interface {v1, v15}, Ljava/util/List;->get(I)Ljava/lang/Object;
                o6 = ((java.util.List) o1).get(i15);
                // DEX operation 2115: check-cast v6, Ljava/lang/String;
                o6 = ((java.lang.String) o6);
                // DEX operation 2116: invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;
                ((java.lang.StringBuilder) o5).append(((java.lang.String) o6));
                // DEX operation 2117: invoke-interface {v1, v10}, Ljava/util/List;->get(I)Ljava/lang/Object;
                o6 = ((java.util.List) o1).get(i10);
                // DEX operation 2119: check-cast v6, Ljava/lang/String;
                o6 = ((java.lang.String) o6);
                // DEX operation 2120: invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;
                ((java.lang.StringBuilder) o5).append(((java.lang.String) o6));
                // DEX operation 2121: invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;
                o5 = ((java.lang.StringBuilder) o5).toString();
                // DEX operation 2123: iput-object v5, v2, Lcom/cxincx/jz/setting/auto/parser/ParserModel;->account:Ljava/lang/String;
                ((com.cxincx.jz.setting.auto.parser.ParserModel) o2).account = ((java.lang.String) o5);
                // DEX operation 2124: goto/16 :goto_39
                block = 2036; continue dispatch;
            }
            case 2125: { // :cond_9b
                // DEX operation 2125: const-string v10, "\u6536\u6b3e\u8d26\u6237"
                o10 = "\u6536\u6b3e\u8d26\u6237";
                // DEX operation 2126: invoke-virtual {v10, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z
                i10 = ((java.lang.String) o10).equals(((java.lang.Object) o7)) ? 1 : 0;
                // DEX operation 2128: if-eqz v10, :cond_9c
                if (i10 == 0) { block = 2148; continue dispatch; }
                block = 2129; continue dispatch;
            }
            case 2129: { // 
                // DEX operation 2129: add-int/lit8 v10, v36, 0x2
                i10 = i36 + (2);
                // DEX operation 2130: invoke-interface {v1}, Ljava/util/List;->size()I
                i11 = ((java.util.List) o1).size();
                // DEX operation 2132: if-ge v10, v11, :cond_9c
                if (i10 >= i11) { block = 2148; continue dispatch; }
                block = 2133; continue dispatch;
            }
            case 2133: { // 
                // DEX operation 2133: new-instance v5, Ljava/lang/StringBuilder;
                // Allocation paired with the original constructor below.
                // DEX operation 2134: invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V
                o5 = new java.lang.StringBuilder();
                // DEX operation 2135: add-int/lit8 v15, v36, 0x1
                i15 = i36 + (1);
                // DEX operation 2136: invoke-interface {v1, v15}, Ljava/util/List;->get(I)Ljava/lang/Object;
                o6 = ((java.util.List) o1).get(i15);
                // DEX operation 2138: check-cast v6, Ljava/lang/String;
                o6 = ((java.lang.String) o6);
                // DEX operation 2139: invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;
                ((java.lang.StringBuilder) o5).append(((java.lang.String) o6));
                // DEX operation 2140: invoke-interface {v1, v10}, Ljava/util/List;->get(I)Ljava/lang/Object;
                o6 = ((java.util.List) o1).get(i10);
                // DEX operation 2142: check-cast v6, Ljava/lang/String;
                o6 = ((java.lang.String) o6);
                // DEX operation 2143: invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;
                ((java.lang.StringBuilder) o5).append(((java.lang.String) o6));
                // DEX operation 2144: invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;
                o5 = ((java.lang.StringBuilder) o5).toString();
                // DEX operation 2146: iput-object v5, v2, Lcom/cxincx/jz/setting/auto/parser/ParserModel;->account2:Ljava/lang/String;
                ((com.cxincx.jz.setting.auto.parser.ParserModel) o2).account2 = ((java.lang.String) o5);
                // DEX operation 2147: goto/16 :goto_39
                block = 2036; continue dispatch;
            }
            case 2148: { // :cond_9c
                // DEX operation 2148: const-string v10, "\u5bf9\u65b9\u8d26\u6237"
                o10 = "\u5bf9\u65b9\u8d26\u6237";
                // DEX operation 2149: invoke-virtual {v10, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z
                i10 = ((java.lang.String) o10).equals(((java.lang.Object) o7)) ? 1 : 0;
                // DEX operation 2151: if-eqz v10, :cond_9d
                if (i10 == 0) { block = 2159; continue dispatch; }
                block = 2152; continue dispatch;
            }
            case 2152: { // 
                // DEX operation 2152: if-eqz v19, :cond_9d
                if (i19 == 0) { block = 2159; continue dispatch; }
                block = 2153; continue dispatch;
            }
            case 2153: { // 
                // DEX operation 2153: add-int/lit8 v15, v36, 0x1
                i15 = i36 + (1);
                // DEX operation 2154: invoke-interface {v1, v15}, Ljava/util/List;->get(I)Ljava/lang/Object;
                o5 = ((java.util.List) o1).get(i15);
                // DEX operation 2156: check-cast v5, Ljava/lang/String;
                o5 = ((java.lang.String) o5);
                // DEX operation 2157: iput-object v5, v2, Lcom/cxincx/jz/setting/auto/parser/ParserModel;->account2:Ljava/lang/String;
                ((com.cxincx.jz.setting.auto.parser.ParserModel) o2).account2 = ((java.lang.String) o5);
                // DEX operation 2158: goto/16 :goto_39
                block = 2036; continue dispatch;
            }
            case 2159: { // :cond_9d
                // DEX operation 2159: const-string v10, "\u6536\u6b3e\u65b9\u5f0f"
                o10 = "\u6536\u6b3e\u65b9\u5f0f";
                // DEX operation 2160: invoke-virtual {v10, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z
                i10 = ((java.lang.String) o10).equals(((java.lang.Object) o7)) ? 1 : 0;
                // DEX operation 2162: if-eqz v10, :cond_9e
                if (i10 == 0) { block = 2170; continue dispatch; }
                block = 2163; continue dispatch;
            }
            case 2163: { // 
                // DEX operation 2163: if-eqz v19, :cond_9e
                if (i19 == 0) { block = 2170; continue dispatch; }
                block = 2164; continue dispatch;
            }
            case 2164: { // 
                // DEX operation 2164: add-int/lit8 v15, v36, 0x1
                i15 = i36 + (1);
                // DEX operation 2165: invoke-interface {v1, v15}, Ljava/util/List;->get(I)Ljava/lang/Object;
                o5 = ((java.util.List) o1).get(i15);
                // DEX operation 2167: check-cast v5, Ljava/lang/String;
                o5 = ((java.lang.String) o5);
                // DEX operation 2168: iput-object v5, v2, Lcom/cxincx/jz/setting/auto/parser/ParserModel;->account2:Ljava/lang/String;
                ((com.cxincx.jz.setting.auto.parser.ParserModel) o2).account2 = ((java.lang.String) o5);
                // DEX operation 2169: goto/16 :goto_39
                block = 2036; continue dispatch;
            }
            case 2170: { // :cond_9e
                // DEX operation 2170: const-string v10, "\u8fd8\u6b3e\u6210\u529f\uff0c"
                o10 = "\u8fd8\u6b3e\u6210\u529f\uff0c";
                // DEX operation 2171: invoke-virtual {v7, v10}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z
                i10 = ((java.lang.String) o7).startsWith(((java.lang.String) o10)) ? 1 : 0;
                // DEX operation 2173: const-string v11, "\u652f\u4ed8\u5b9d\u4fe1\u7528\u5361\u8fd8\u6b3e"
                o11 = "\u652f\u4ed8\u5b9d\u4fe1\u7528\u5361\u8fd8\u6b3e";
                // DEX operation 2174: if-eqz v10, :cond_9f
                if (i10 == 0) { block = 2184; continue dispatch; }
                block = 2175; continue dispatch;
            }
            case 2175: { // 
                // DEX operation 2175: const/4 v10, 0x2
                i10 = 2;
                // DEX operation 2176: iput v10, v8, Lcom/cxincx/jz/entity/DetailEntity;->detailType:I
                ((com.cxincx.jz.entity.DetailEntity) o8).detailType = i10;
                // DEX operation 2177: iput-object v5, v2, Lcom/cxincx/jz/setting/auto/parser/ParserModel;->account:Ljava/lang/String;
                ((com.cxincx.jz.setting.auto.parser.ParserModel) o2).account = ((java.lang.String) o5);
                // DEX operation 2178: const-string v6, "\u8fd8\u6b3e\u6210\u529f\uff0c"
                o6 = "\u8fd8\u6b3e\u6210\u529f\uff0c";
                // DEX operation 2179: invoke-virtual {v7, v6, v5}, Ljava/lang/String;->replace(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;
                o5 = ((java.lang.String) o7).replace(((java.lang.CharSequence) o6), ((java.lang.CharSequence) o5));
                // DEX operation 2181: iput-object v5, v2, Lcom/cxincx/jz/setting/auto/parser/ParserModel;->account2:Ljava/lang/String;
                ((com.cxincx.jz.setting.auto.parser.ParserModel) o2).account2 = ((java.lang.String) o5);
                // DEX operation 2182: iput-object v11, v8, Lcom/cxincx/jz/entity/DetailEntity;->remark:Ljava/lang/String;
                ((com.cxincx.jz.entity.DetailEntity) o8).remark = ((java.lang.String) o11);
                // DEX operation 2183: goto/16 :goto_39
                block = 2036; continue dispatch;
            }
            case 2184: { // :cond_9f
                // DEX operation 2184: const-string v10, "\u652f\u4ed8\u6210\u529f\uff0c\u94f6\u884c\u5904\u7406\u4e2d"
                o10 = "\u652f\u4ed8\u6210\u529f\uff0c\u94f6\u884c\u5904\u7406\u4e2d";
                // DEX operation 2185: invoke-virtual {v7, v10}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z
                i10 = ((java.lang.String) o7).startsWith(((java.lang.String) o10)) ? 1 : 0;
                // DEX operation 2187: if-eqz v10, :cond_a0
                if (i10 == 0) { block = 2195; continue dispatch; }
                block = 2188; continue dispatch;
            }
            case 2188: { // 
                // DEX operation 2188: invoke-static {v9, v1}, Lk0/a;->q(Ljava/lang/String;Ljava/util/List;)Z
                i9 = k0.a.q(((java.lang.String) o9), ((java.util.List) o1)) ? 1 : 0;
                // DEX operation 2190: if-eqz v9, :cond_a0
                if (i9 == 0) { block = 2195; continue dispatch; }
                block = 2191; continue dispatch;
            }
            case 2191: { // 
                // DEX operation 2191: const/4 v10, 0x2
                i10 = 2;
                // DEX operation 2192: iput v10, v8, Lcom/cxincx/jz/entity/DetailEntity;->detailType:I
                ((com.cxincx.jz.entity.DetailEntity) o8).detailType = i10;
                // DEX operation 2193: iput-object v11, v8, Lcom/cxincx/jz/entity/DetailEntity;->remark:Ljava/lang/String;
                ((com.cxincx.jz.entity.DetailEntity) o8).remark = ((java.lang.String) o11);
                // DEX operation 2194: goto/16 :goto_39
                block = 2036; continue dispatch;
            }
            case 2195: { // :cond_a0
                // DEX operation 2195: const/4 v10, 0x2
                i10 = 2;
                // DEX operation 2196: move-object/from16 v9, v22
                o9 = o22;
                // DEX operation 2197: invoke-virtual {v7, v9}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z
                i9 = ((java.lang.String) o7).startsWith(((java.lang.String) o9)) ? 1 : 0;
                // DEX operation 2199: if-eqz v9, :cond_a1
                if (i9 == 0) { block = 2207; continue dispatch; }
                block = 2200; continue dispatch;
            }
            case 2200: { // 
                // DEX operation 2200: move-object/from16 v9, v28
                o9 = o28;
                // DEX operation 2201: invoke-static {v9, v1}, Lk0/a;->q(Ljava/lang/String;Ljava/util/List;)Z
                i9 = k0.a.q(((java.lang.String) o9), ((java.util.List) o1)) ? 1 : 0;
                // DEX operation 2203: if-eqz v9, :cond_a1
                if (i9 == 0) { block = 2207; continue dispatch; }
                block = 2204; continue dispatch;
            }
            case 2204: { // 
                // DEX operation 2204: iput v10, v8, Lcom/cxincx/jz/entity/DetailEntity;->detailType:I
                ((com.cxincx.jz.entity.DetailEntity) o8).detailType = i10;
                // DEX operation 2205: iput-object v11, v8, Lcom/cxincx/jz/entity/DetailEntity;->remark:Ljava/lang/String;
                ((com.cxincx.jz.entity.DetailEntity) o8).remark = ((java.lang.String) o11);
                // DEX operation 2206: goto/16 :goto_39
                block = 2036; continue dispatch;
            }
            case 2207: { // :cond_a1
                // DEX operation 2207: const-string v9, "\u5143\u8fd8\u6b3e\u6210\u529f"
                o9 = "\u5143\u8fd8\u6b3e\u6210\u529f";
                // DEX operation 2208: invoke-virtual {v7, v9}, Ljava/lang/String;->endsWith(Ljava/lang/String;)Z
                i9 = ((java.lang.String) o7).endsWith(((java.lang.String) o9)) ? 1 : 0;
                // DEX operation 2210: if-eqz v9, :cond_a2
                if (i9 == 0) { block = 2229; continue dispatch; }
                block = 2211; continue dispatch;
            }
            case 2211: { // 
                // DEX operation 2211: const-string v9, "\u82b1\u5457"
                o9 = "\u82b1\u5457";
                // DEX operation 2212: invoke-static {v9, v1}, Lk0/a;->q(Ljava/lang/String;Ljava/util/List;)Z
                i9 = k0.a.q(((java.lang.String) o9), ((java.util.List) o1)) ? 1 : 0;
                // DEX operation 2214: if-eqz v9, :cond_a2
                if (i9 == 0) { block = 2229; continue dispatch; }
                block = 2215; continue dispatch;
            }
            case 2215: { // 
                // DEX operation 2215: const-string v6, "\u5143\u8fd8\u6b3e\u6210\u529f"
                o6 = "\u5143\u8fd8\u6b3e\u6210\u529f";
                // DEX operation 2216: invoke-virtual {v7, v6, v5}, Ljava/lang/String;->replace(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;
                o5 = ((java.lang.String) o7).replace(((java.lang.CharSequence) o6), ((java.lang.CharSequence) o5));
                // DEX operation 2218: invoke-static {v5}, La4/e;->t(Ljava/lang/String;)Z
                i6 = com.cxincx.jz.setting.auto.billparser.e.t(((java.lang.String) o5)) ? 1 : 0;
                // DEX operation 2220: if-eqz v6, :cond_94
                if (i6 == 0) { block = 2036; continue dispatch; }
                block = 2221; continue dispatch;
            }
            case 2221: { // 
                // DEX operation 2221: invoke-virtual {v0, v8, v5}, La4/e;->m(Lcom/cxincx/jz/entity/DetailEntity;Ljava/lang/String;)V
                ((com.cxincx.jz.setting.auto.billparser.e) o0).m(((com.cxincx.jz.entity.DetailEntity) o8), ((java.lang.String) o5));
                // DEX operation 2222: const/4 v11, 0x2
                i11 = 2;
                // DEX operation 2223: iput v11, v8, Lcom/cxincx/jz/entity/DetailEntity;->detailType:I
                ((com.cxincx.jz.entity.DetailEntity) o8).detailType = i11;
                // DEX operation 2224: const-string v5, "\u82b1\u5457\u8fd8\u6b3e"
                o5 = "\u82b1\u5457\u8fd8\u6b3e";
                // DEX operation 2225: iput-object v5, v8, Lcom/cxincx/jz/entity/DetailEntity;->remark:Ljava/lang/String;
                ((com.cxincx.jz.entity.DetailEntity) o8).remark = ((java.lang.String) o5);
                // DEX operation 2226: const-string v5, "\u82b1\u5457"
                o5 = "\u82b1\u5457";
                // DEX operation 2227: iput-object v5, v2, Lcom/cxincx/jz/setting/auto/parser/ParserModel;->account2:Ljava/lang/String;
                ((com.cxincx.jz.setting.auto.parser.ParserModel) o2).account2 = ((java.lang.String) o5);
                // DEX operation 2228: goto/16 :goto_39
                block = 2036; continue dispatch;
            }
            case 2229: { // :cond_a2
                // DEX operation 2229: const-string v9, "\u533b\u4fdd\u4e2a\u4eba\u8d26\u6237\u652f\u4ed8\u91d1\u989d"
                o9 = "\u533b\u4fdd\u4e2a\u4eba\u8d26\u6237\u652f\u4ed8\u91d1\u989d";
                // DEX operation 2230: invoke-virtual {v9, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z
                i9 = ((java.lang.String) o9).equals(((java.lang.Object) o7)) ? 1 : 0;
                // DEX operation 2232: if-eqz v9, :cond_a5
                if (i9 == 0) { block = 2254; continue dispatch; }
                block = 2233; continue dispatch;
            }
            case 2233: { // 
                // DEX operation 2233: if-eqz v19, :cond_a5
                if (i19 == 0) { block = 2254; continue dispatch; }
                block = 2234; continue dispatch;
            }
            case 2234: { // 
                // DEX operation 2234: add-int/lit8 v15, v36, 0x1
                i15 = i36 + (1);
                // DEX operation 2235: invoke-interface {v1, v15}, Ljava/util/List;->get(I)Ljava/lang/Object;
                o5 = ((java.util.List) o1).get(i15);
                // DEX operation 2237: check-cast v5, Ljava/lang/String;
                o5 = ((java.lang.String) o5);
                // DEX operation 2238: invoke-static {v5}, La4/e;->t(Ljava/lang/String;)Z
                i6 = com.cxincx.jz.setting.auto.billparser.e.t(((java.lang.String) o5)) ? 1 : 0;
                // DEX operation 2240: if-eqz v6, :cond_a4
                if (i6 == 0) { block = 2252; continue dispatch; }
                block = 2241; continue dispatch;
            }
            case 2241: { // 
                // DEX operation 2241: iget-boolean v6, v0, La4/e;->a:Z
                i6 = ((com.cxincx.jz.setting.auto.billparser.e) o0).f38a ? 1 : 0;
                // DEX operation 2242: if-eqz v6, :cond_a3
                if (i6 == 0) { block = 2248; continue dispatch; }
                block = 2243; continue dispatch;
            }
            case 2243: { // 
                // DEX operation 2243: invoke-virtual {v8}, Lcom/cxincx/jz/entity/DetailEntity;->h()D
                d6 = ((com.cxincx.jz.entity.DetailEntity) o8).h();
                // DEX operation 2245: const-wide/16 v9, 0x0
                d9 = 0.0d;
                // DEX operation 2246: cmpg-double v6, v6, v9
                i6 = (Double.isNaN(d6) || Double.isNaN(d9)) ? 1 : (d6 > d9 ? 1 : (d6 == d9 ? 0 : -1));
                // DEX operation 2247: if-gtz v6, :cond_8b
                if (i6 > 0) { block = 1942; continue dispatch; }
                block = 2248; continue dispatch;
            }
            case 2248: { // :cond_a3
                // DEX operation 2248: invoke-virtual {v0, v8, v5}, La4/e;->m(Lcom/cxincx/jz/entity/DetailEntity;Ljava/lang/String;)V
                ((com.cxincx.jz.setting.auto.billparser.e) o0).m(((com.cxincx.jz.entity.DetailEntity) o8), ((java.lang.String) o5));
                // DEX operation 2249: const-string v5, "\u533b\u4fdd\u4e2a\u4eba\u8d26\u6237"
                o5 = "\u533b\u4fdd\u4e2a\u4eba\u8d26\u6237";
                // DEX operation 2250: iput-object v5, v2, Lcom/cxincx/jz/setting/auto/parser/ParserModel;->account:Ljava/lang/String;
                ((com.cxincx.jz.setting.auto.parser.ParserModel) o2).account = ((java.lang.String) o5);
                // DEX operation 2251: goto/16 :goto_35
                block = 1942; continue dispatch;
            }
            case 2252: { // :cond_a4
                // DEX operation 2252: move/from16 v15, v36
                i15 = i36;
                // DEX operation 2253: goto/16 :goto_35
                block = 1942; continue dispatch;
            }
            case 2254: { // :cond_a5
                // DEX operation 2254: const-string v9, "\u5145\u503c\u8bf4\u660e"
                o9 = "\u5145\u503c\u8bf4\u660e";
                // DEX operation 2255: invoke-virtual {v9, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z
                i9 = ((java.lang.String) o9).equals(((java.lang.Object) o7)) ? 1 : 0;
                // DEX operation 2257: if-eqz v9, :cond_a6
                if (i9 == 0) { block = 2265; continue dispatch; }
                block = 2258; continue dispatch;
            }
            case 2258: { // 
                // DEX operation 2258: if-eqz v19, :cond_a6
                if (i19 == 0) { block = 2265; continue dispatch; }
                block = 2259; continue dispatch;
            }
            case 2259: { // 
                // DEX operation 2259: add-int/lit8 v15, v36, 0x1
                i15 = i36 + (1);
                // DEX operation 2260: invoke-interface {v1, v15}, Ljava/util/List;->get(I)Ljava/lang/Object;
                o5 = ((java.util.List) o1).get(i15);
                // DEX operation 2262: check-cast v5, Ljava/lang/String;
                o5 = ((java.lang.String) o5);
                // DEX operation 2263: iput-object v5, v8, Lcom/cxincx/jz/entity/DetailEntity;->remark:Ljava/lang/String;
                ((com.cxincx.jz.entity.DetailEntity) o8).remark = ((java.lang.String) o5);
                // DEX operation 2264: goto/16 :goto_39
                block = 2036; continue dispatch;
            }
            case 2265: { // :cond_a6
                // DEX operation 2265: const-string v9, "\u4ece\u54ea\u8f6c\u51fa\uff1a\u4f59\u5229\u5b9d"
                o9 = "\u4ece\u54ea\u8f6c\u51fa\uff1a\u4f59\u5229\u5b9d";
                // DEX operation 2266: invoke-virtual {v9, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z
                i9 = ((java.lang.String) o9).equals(((java.lang.Object) o7)) ? 1 : 0;
                // DEX operation 2268: if-eqz v9, :cond_a7
                if (i9 == 0) { block = 2271; continue dispatch; }
                block = 2269; continue dispatch;
            }
            case 2269: { // 
                // DEX operation 2269: iput-object v15, v2, Lcom/cxincx/jz/setting/auto/parser/ParserModel;->account:Ljava/lang/String;
                ((com.cxincx.jz.setting.auto.parser.ParserModel) o2).account = ((java.lang.String) o15);
                // DEX operation 2270: goto/16 :goto_39
                block = 2036; continue dispatch;
            }
            case 2271: { // :cond_a7
                // DEX operation 2271: move-object/from16 v9, v23
                o9 = o23;
                // DEX operation 2272: invoke-virtual {v9, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z
                i10 = ((java.lang.String) o9).equals(((java.lang.Object) o7)) ? 1 : 0;
                // DEX operation 2274: if-eqz v10, :cond_a8
                if (i10 == 0) { block = 2297; continue dispatch; }
                block = 2275; continue dispatch;
            }
            case 2275: { // 
                // DEX operation 2275: if-eqz v19, :cond_a8
                if (i19 == 0) { block = 2297; continue dispatch; }
                block = 2276; continue dispatch;
            }
            case 2276: { // 
                // DEX operation 2276: iget-boolean v10, v0, La4/e;->a:Z
                i10 = ((com.cxincx.jz.setting.auto.billparser.e) o0).f38a ? 1 : 0;
                // DEX operation 2277: if-eqz v10, :cond_a8
                if (i10 == 0) { block = 2297; continue dispatch; }
                block = 2278; continue dispatch;
            }
            case 2278: { // 
                // DEX operation 2278: iget v10, v8, Lcom/cxincx/jz/entity/DetailEntity;->detailType:I
                i10 = ((com.cxincx.jz.entity.DetailEntity) o8).detailType;
                // DEX operation 2279: if-nez v10, :cond_a8
                if (i10 != 0) { block = 2297; continue dispatch; }
                block = 2280; continue dispatch;
            }
            case 2280: { // 
                // DEX operation 2280: add-int/lit8 v15, v36, 0x1
                i15 = i36 + (1);
                // DEX operation 2281: invoke-interface {v1, v15}, Ljava/util/List;->get(I)Ljava/lang/Object;
                o5 = ((java.util.List) o1).get(i15);
                // DEX operation 2283: check-cast v5, Ljava/lang/String;
                o5 = ((java.lang.String) o5);
                // DEX operation 2284: invoke-static {v5}, La4/e;->t(Ljava/lang/String;)Z
                i6 = com.cxincx.jz.setting.auto.billparser.e.t(((java.lang.String) o5)) ? 1 : 0;
                // DEX operation 2286: if-eqz v6, :cond_84
                if (i6 == 0) { block = 1855; continue dispatch; }
                block = 2287; continue dispatch;
            }
            case 2287: { // 
                // DEX operation 2287: invoke-static {v5}, Lq2/d;->B(Ljava/lang/String;)D
                d5 = com.cxincx.jz.core.util.d.B(((java.lang.String) o5));
                // DEX operation 2289: iget-wide v10, v8, Lcom/cxincx/jz/entity/DetailEntity;->amount:D
                d10 = ((com.cxincx.jz.entity.DetailEntity) o8).amount;
                // DEX operation 2290: cmpl-double v7, v5, v10
                i7 = (Double.isNaN(d5) || Double.isNaN(d10)) ? -1 : (d5 > d10 ? 1 : (d5 == d10 ? 0 : -1));
                // DEX operation 2291: if-lez v7, :cond_84
                if (i7 <= 0) { block = 1855; continue dispatch; }
                block = 2292; continue dispatch;
            }
            case 2292: { // 
                // DEX operation 2292: sub-double/2addr v5, v10
                d5 -= d10;
                // DEX operation 2293: invoke-static {v5, v6}, Lq2/d;->A(D)D
                d5 = com.cxincx.jz.core.util.d.A(d5);
                // DEX operation 2295: iput-wide v5, v8, Lcom/cxincx/jz/entity/DetailEntity;->preferentialAmount:D
                ((com.cxincx.jz.entity.DetailEntity) o8).preferentialAmount = d5;
                // DEX operation 2296: goto/16 :goto_33
                block = 1855; continue dispatch;
            }
            case 2297: { // :cond_a8
                // DEX operation 2297: move/from16 v11, v36
                i11 = i36;
                // DEX operation 2298: invoke-static {v1, v7, v11}, La4/a;->x(Ljava/util/ArrayList;Ljava/lang/String;I)Z
                i10 = com.cxincx.jz.setting.auto.billparser.a.x(((java.util.ArrayList) o1), ((java.lang.String) o7), i11) ? 1 : 0;
                // DEX operation 2300: if-eqz v10, :cond_a9
                if (i10 == 0) { block = 2307; continue dispatch; }
                block = 2301; continue dispatch;
            }
            case 2301: { // 
                // DEX operation 2301: add-int/lit8 v15, v11, 0x4
                i15 = i11 + (4);
                // DEX operation 2302: invoke-interface {v1, v15}, Ljava/util/List;->get(I)Ljava/lang/Object;
                o5 = ((java.util.List) o1).get(i15);
                // DEX operation 2304: check-cast v5, Ljava/lang/String;
                o5 = ((java.lang.String) o5);
                // DEX operation 2305: invoke-static {v8, v5}, La4/e;->a(Lcom/cxincx/jz/entity/DetailEntity;Ljava/lang/String;)V
                com.cxincx.jz.setting.auto.billparser.e.a(((com.cxincx.jz.entity.DetailEntity) o8), ((java.lang.String) o5));
                // DEX operation 2306: goto/16 :goto_15
                block = 633; continue dispatch;
            }
            case 2307: { // :cond_a9
                // DEX operation 2307: iget-boolean v10, v0, La4/e;->a:Z
                i10 = ((com.cxincx.jz.setting.auto.billparser.e) o0).f38a ? 1 : 0;
                // DEX operation 2308: if-eqz v10, :cond_aa
                if (i10 == 0) { block = 2333; continue dispatch; }
                block = 2309; continue dispatch;
            }
            case 2309: { // 
                // DEX operation 2309: const-string v10, "-\uffe5"
                o10 = "-\uffe5";
                // DEX operation 2310: invoke-virtual {v7, v10}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z
                i10 = ((java.lang.String) o7).startsWith(((java.lang.String) o10)) ? 1 : 0;
                // DEX operation 2312: if-eqz v10, :cond_aa
                if (i10 == 0) { block = 2333; continue dispatch; }
                block = 2313; continue dispatch;
            }
            case 2313: { // 
                // DEX operation 2313: add-int/lit8 v15, v11, -0x1
                i15 = i11 + (-1);
                // DEX operation 2314: if-lez v15, :cond_aa
                if (i15 <= 0) { block = 2333; continue dispatch; }
                block = 2315; continue dispatch;
            }
            case 2315: { // 
                // DEX operation 2315: iget v10, v8, Lcom/cxincx/jz/entity/DetailEntity;->detailType:I
                i10 = ((com.cxincx.jz.entity.DetailEntity) o8).detailType;
                // DEX operation 2316: if-nez v10, :cond_aa
                if (i10 != 0) { block = 2333; continue dispatch; }
                block = 2317; continue dispatch;
            }
            case 2317: { // 
                // DEX operation 2317: const-string v6, "-\uffe5"
                o6 = "-\uffe5";
                // DEX operation 2318: invoke-virtual {v7, v6, v5}, Ljava/lang/String;->replace(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;
                o5 = ((java.lang.String) o7).replace(((java.lang.CharSequence) o6), ((java.lang.CharSequence) o5));
                // DEX operation 2320: invoke-virtual {v5}, Ljava/lang/String;->trim()Ljava/lang/String;
                o5 = ((java.lang.String) o5).trim();
                // DEX operation 2322: invoke-static {v5}, La4/e;->t(Ljava/lang/String;)Z
                i6 = com.cxincx.jz.setting.auto.billparser.e.t(((java.lang.String) o5)) ? 1 : 0;
                // DEX operation 2324: if-eqz v6, :cond_2c
                if (i6 == 0) { block = 633; continue dispatch; }
                block = 2325; continue dispatch;
            }
            case 2325: { // 
                // DEX operation 2325: invoke-static {v5}, Lq2/d;->B(Ljava/lang/String;)D
                d5 = com.cxincx.jz.core.util.d.B(((java.lang.String) o5));
                // DEX operation 2327: iget-wide v13, v8, Lcom/cxincx/jz/entity/DetailEntity;->preferentialAmount:D
                d13 = ((com.cxincx.jz.entity.DetailEntity) o8).preferentialAmount;
                // DEX operation 2328: add-double/2addr v5, v13
                d5 += d13;
                // DEX operation 2329: invoke-static {v5, v6}, Lq2/d;->A(D)D
                d5 = com.cxincx.jz.core.util.d.A(d5);
                // DEX operation 2331: iput-wide v5, v8, Lcom/cxincx/jz/entity/DetailEntity;->preferentialAmount:D
                ((com.cxincx.jz.entity.DetailEntity) o8).preferentialAmount = d5;
                // DEX operation 2332: goto/16 :goto_15
                block = 633; continue dispatch;
            }
            case 2333: { // :cond_aa
                // DEX operation 2333: if-eqz v20, :cond_2c
                if (i20 == 0) { block = 633; continue dispatch; }
                block = 2334; continue dispatch;
            }
            case 2334: { // 
                // DEX operation 2334: iget-boolean v10, v0, La4/e;->a:Z
                i10 = ((com.cxincx.jz.setting.auto.billparser.e) o0).f38a ? 1 : 0;
                // DEX operation 2335: if-eqz v10, :cond_2c
                if (i10 == 0) { block = 633; continue dispatch; }
                block = 2336; continue dispatch;
            }
            case 2336: { // 
                // DEX operation 2336: iget v10, v8, Lcom/cxincx/jz/entity/DetailEntity;->detailType:I
                i10 = ((com.cxincx.jz.entity.DetailEntity) o8).detailType;
                // DEX operation 2337: if-nez v10, :cond_2c
                if (i10 != 0) { block = 633; continue dispatch; }
                block = 2338; continue dispatch;
            }
            case 2338: { // 
                // DEX operation 2338: if-nez v21, :cond_2c
                if (i21 != 0) { block = 633; continue dispatch; }
                block = 2339; continue dispatch;
            }
            case 2339: { // 
                // DEX operation 2339: invoke-virtual {v7, v6}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z
                i10 = ((java.lang.String) o7).startsWith(((java.lang.String) o6)) ? 1 : 0;
                // DEX operation 2341: if-eqz v10, :cond_2c
                if (i10 == 0) { block = 633; continue dispatch; }
                block = 2342; continue dispatch;
            }
            case 2342: { // 
                // DEX operation 2342: move-object/from16 v10, v26
                o10 = o26;
                // DEX operation 2343: invoke-virtual {v7, v10}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z
                i10 = ((java.lang.String) o7).contains(((java.lang.CharSequence) o10)) ? 1 : 0;
                // DEX operation 2345: if-eqz v10, :cond_2c
                if (i10 == 0) { block = 633; continue dispatch; }
                block = 2346; continue dispatch;
            }
            case 2346: { // 
                // DEX operation 2346: invoke-virtual {v7, v6, v5}, Ljava/lang/String;->replace(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;
                o5 = ((java.lang.String) o7).replace(((java.lang.CharSequence) o6), ((java.lang.CharSequence) o5));
                // DEX operation 2348: invoke-virtual {v5}, Ljava/lang/String;->trim()Ljava/lang/String;
                o5 = ((java.lang.String) o5).trim();
                // DEX operation 2350: invoke-static {v5}, La4/e;->t(Ljava/lang/String;)Z
                i6 = com.cxincx.jz.setting.auto.billparser.e.t(((java.lang.String) o5)) ? 1 : 0;
                // DEX operation 2352: if-eqz v6, :cond_2c
                if (i6 == 0) { block = 633; continue dispatch; }
                block = 2353; continue dispatch;
            }
            case 2353: { // 
                // DEX operation 2353: invoke-static {v5}, Lq2/d;->B(Ljava/lang/String;)D
                d5 = com.cxincx.jz.core.util.d.B(((java.lang.String) o5));
                // DEX operation 2355: iget-wide v13, v8, Lcom/cxincx/jz/entity/DetailEntity;->preferentialAmount:D
                d13 = ((com.cxincx.jz.entity.DetailEntity) o8).preferentialAmount;
                // DEX operation 2356: add-double/2addr v5, v13
                d5 += d13;
                // DEX operation 2357: invoke-static {v5, v6}, Lq2/d;->A(D)D
                d5 = com.cxincx.jz.core.util.d.A(d5);
                // DEX operation 2359: iput-wide v5, v8, Lcom/cxincx/jz/entity/DetailEntity;->preferentialAmount:D
                ((com.cxincx.jz.entity.DetailEntity) o8).preferentialAmount = d5;
                // DEX operation 2360: goto/16 :goto_15
                block = 633; continue dispatch;
            }
            case 2361: { // :goto_3c
                // DEX operation 2361: iget v5, v8, Lcom/cxincx/jz/entity/DetailEntity;->detailType:I
                i5 = ((com.cxincx.jz.entity.DetailEntity) o8).detailType;
                // DEX operation 2362: const/4 v10, 0x2
                i10 = 2;
                // DEX operation 2363: if-eq v5, v10, :cond_2c
                if (i5 == i10) { block = 633; continue dispatch; }
                block = 2364; continue dispatch;
            }
            case 2364: { // 
                // DEX operation 2364: const/4 v6, 0x1
                i6 = 1;
                // DEX operation 2365: iput v6, v8, Lcom/cxincx/jz/entity/DetailEntity;->detailType:I
                ((com.cxincx.jz.entity.DetailEntity) o8).detailType = i6;
                block = 2366; continue dispatch;
            }
            case 2366: { // :goto_3d
                // DEX operation 2366: move v15, v11
                i15 = i11;
                // DEX operation 2367: move/from16 v10, v20
                i10 = i20;
                block = 2368; continue dispatch;
            }
            case 2368: { // :goto_3e
                // DEX operation 2368: add-int/2addr v15, v6
                i15 += i6;
                // DEX operation 2369: move-object v7, v4
                o7 = o4;
                // DEX operation 2370: move v3, v6
                i3 = i6;
                // DEX operation 2371: move-object v4, v12
                o4 = o12;
                // DEX operation 2372: move/from16 v13, v21
                i13 = i21;
                // DEX operation 2373: move-object/from16 v14, v30
                o14 = o30;
                // DEX operation 2374: move-object/from16 v6, v32
                o6 = o32;
                // DEX operation 2375: const/4 v5, 0x2
                i5 = 2;
                // DEX operation 2376: move-object v12, v9
                o12 = o9;
                // DEX operation 2377: move-object/from16 v9, v33
                o9 = o33;
                // DEX operation 2378: goto/16 :goto_4
                block = 107; continue dispatch;
            }
            case 2379: { // :cond_ab, :goto_3f
                // DEX operation 2379: return-object v2
                return ((com.cxincx.jz.setting.auto.parser.ParserModel) o2);
            }
            case 2380: { // :goto_40
                // DEX operation 2380: iget-boolean v1, v0, La4/e;->a:Z
                i1 = ((com.cxincx.jz.setting.auto.billparser.e) o0).f38a ? 1 : 0;
                // DEX operation 2381: if-eqz v1, :cond_0
                if (i1 == 0) { block = 6; continue dispatch; }
                block = 2382; continue dispatch;
            }
            case 2382: { // 
                // DEX operation 2382: iget-object v1, v2, Lcom/cxincx/jz/setting/auto/parser/ParserModel;->account:Ljava/lang/String;
                o1 = ((com.cxincx.jz.setting.auto.parser.ParserModel) o2).account;
                // DEX operation 2383: invoke-static {v1}, La4/a;->u(Ljava/lang/String;)Ljava/lang/String;
                o1 = com.cxincx.jz.setting.auto.billparser.a.u(((java.lang.String) o1));
                // DEX operation 2385: iput-object v1, v2, Lcom/cxincx/jz/setting/auto/parser/ParserModel;->account:Ljava/lang/String;
                ((com.cxincx.jz.setting.auto.parser.ParserModel) o2).account = ((java.lang.String) o1);
                // DEX operation 2386: iget-object v1, v2, Lcom/cxincx/jz/setting/auto/parser/ParserModel;->account2:Ljava/lang/String;
                o1 = ((com.cxincx.jz.setting.auto.parser.ParserModel) o2).account2;
                // DEX operation 2387: invoke-static {v1}, La4/a;->u(Ljava/lang/String;)Ljava/lang/String;
                o1 = com.cxincx.jz.setting.auto.billparser.a.u(((java.lang.String) o1));
                // DEX operation 2389: iput-object v1, v2, Lcom/cxincx/jz/setting/auto/parser/ParserModel;->account2:Ljava/lang/String;
                ((com.cxincx.jz.setting.auto.parser.ParserModel) o2).account2 = ((java.lang.String) o1);
                // DEX operation 2390: iget-object v1, v2, Lcom/cxincx/jz/setting/auto/parser/ParserModel;->multiAccount:Ljava/util/List;
                o1 = ((com.cxincx.jz.setting.auto.parser.ParserModel) o2).multiAccount;
                // DEX operation 2391: if-eqz v1, :cond_ac
                if (o1 == null) { block = 2405; continue dispatch; }
                block = 2392; continue dispatch;
            }
            case 2392: { // 
                // DEX operation 2392: invoke-interface {v1}, Ljava/util/List;->iterator()Ljava/util/Iterator;
                o1 = ((java.util.List) o1).iterator();
                block = 2394; continue dispatch;
            }
            case 2394: { // :goto_41
                // DEX operation 2394: invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z
                i4 = ((java.util.Iterator) o1).hasNext() ? 1 : 0;
                // DEX operation 2396: if-eqz v4, :cond_ac
                if (i4 == 0) { block = 2405; continue dispatch; }
                block = 2397; continue dispatch;
            }
            case 2397: { // 
                // DEX operation 2397: invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;
                o4 = ((java.util.Iterator) o1).next();
                // DEX operation 2399: check-cast v4, La4/g;
                o4 = ((com.cxincx.jz.setting.auto.billparser.g) o4);
                // DEX operation 2400: iget-object v5, v4, La4/g;->a:Ljava/lang/String;
                o5 = ((com.cxincx.jz.setting.auto.billparser.g) o4).f39a;
                // DEX operation 2401: invoke-static {v5}, La4/a;->u(Ljava/lang/String;)Ljava/lang/String;
                o5 = com.cxincx.jz.setting.auto.billparser.a.u(((java.lang.String) o5));
                // DEX operation 2403: iput-object v5, v4, La4/g;->a:Ljava/lang/String;
                ((com.cxincx.jz.setting.auto.billparser.g) o4).f39a = ((java.lang.String) o5);
                // DEX operation 2404: goto :goto_41
                block = 2394; continue dispatch;
            }
            case 2405: { // :cond_ac
                // DEX operation 2405: if-eqz v17, :cond_ad
                if (i17 == 0) { block = 2417; continue dispatch; }
                block = 2406; continue dispatch;
            }
            case 2406: { // 
                // DEX operation 2406: iget v1, v8, Lcom/cxincx/jz/entity/DetailEntity;->detailType:I
                i1 = ((com.cxincx.jz.entity.DetailEntity) o8).detailType;
                // DEX operation 2407: const/4 v6, 0x1
                i6 = 1;
                // DEX operation 2408: if-eq v1, v6, :cond_ad
                if (i1 == i6) { block = 2417; continue dispatch; }
                block = 2409; continue dispatch;
            }
            case 2409: { // 
                // DEX operation 2409: new-instance v1, Ljava/lang/StringBuilder;
                o1 = new java.lang.StringBuilder((String) (o4 = "\u8f6c\u8d26\u7ed9"));
                // DEX operation 2412: iget-object v4, v8, Lcom/cxincx/jz/entity/DetailEntity;->remark:Ljava/lang/String;
                o4 = ((com.cxincx.jz.entity.DetailEntity) o8).remark;
                // DEX operation 2413: invoke-virtual {v1, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;
                ((java.lang.StringBuilder) o1).append(((java.lang.String) o4));
                // DEX operation 2414: invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;
                o1 = ((java.lang.StringBuilder) o1).toString();
                // DEX operation 2416: iput-object v1, v8, Lcom/cxincx/jz/entity/DetailEntity;->remark:Ljava/lang/String;
                ((com.cxincx.jz.entity.DetailEntity) o8).remark = ((java.lang.String) o1);
                block = 2417; continue dispatch;
            }
            case 2417: { // :cond_ad
                // DEX operation 2417: iget v1, v8, Lcom/cxincx/jz/entity/DetailEntity;->detailType:I
                i1 = ((com.cxincx.jz.entity.DetailEntity) o8).detailType;
                // DEX operation 2418: const/4 v10, 0x2
                i10 = 2;
                // DEX operation 2419: if-ne v1, v10, :cond_ae
                if (i1 != i10) { block = 2424; continue dispatch; }
                block = 2420; continue dispatch;
            }
            case 2420: { // 
                // DEX operation 2420: iget-object v1, v2, Lcom/cxincx/jz/setting/auto/parser/ParserModel;->shop:Ljava/lang/String;
                o1 = ((com.cxincx.jz.setting.auto.parser.ParserModel) o2).shop;
                // DEX operation 2421: if-nez v1, :cond_b0
                if (o1 != null) { block = 2441; continue dispatch; }
                block = 2422; continue dispatch;
            }
            case 2422: { // 
                // DEX operation 2422: iput-object v3, v2, Lcom/cxincx/jz/setting/auto/parser/ParserModel;->shop:Ljava/lang/String;
                ((com.cxincx.jz.setting.auto.parser.ParserModel) o2).shop = ((java.lang.String) o3);
                // DEX operation 2423: goto :goto_43
                block = 2441; continue dispatch;
            }
            case 2424: { // :cond_ae
                // DEX operation 2424: invoke-virtual {v8}, Lcom/cxincx/jz/entity/DetailEntity;->x()Z
                i1 = ((com.cxincx.jz.entity.DetailEntity) o8).x() ? 1 : 0;
                // DEX operation 2426: if-eqz v1, :cond_b0
                if (i1 == 0) { block = 2441; continue dispatch; }
                block = 2427; continue dispatch;
            }
            case 2427: { // 
                // DEX operation 2427: iget-object v1, v2, Lcom/cxincx/jz/setting/auto/parser/ParserModel;->account:Ljava/lang/String;
                o1 = ((com.cxincx.jz.setting.auto.parser.ParserModel) o2).account;
                // DEX operation 2428: if-nez v1, :cond_b0
                if (o1 != null) { block = 2441; continue dispatch; }
                block = 2429; continue dispatch;
            }
            case 2429: { // 
                // DEX operation 2429: iget-object v1, v8, Lcom/cxincx/jz/entity/DetailEntity;->remark:Ljava/lang/String;
                o1 = ((com.cxincx.jz.entity.DetailEntity) o8).remark;
                // DEX operation 2430: if-eqz v1, :cond_af
                if (o1 == null) { block = 2436; continue dispatch; }
                block = 2431; continue dispatch;
            }
            case 2431: { // 
                // DEX operation 2431: invoke-virtual {v1, v11}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z
                i1 = ((java.lang.String) o1).contains(((java.lang.CharSequence) o11)) ? 1 : 0;
                // DEX operation 2433: if-eqz v1, :cond_af
                if (i1 == 0) { block = 2436; continue dispatch; }
                block = 2434; continue dispatch;
            }
            case 2434: { // 
                // DEX operation 2434: iput-object v11, v2, Lcom/cxincx/jz/setting/auto/parser/ParserModel;->account:Ljava/lang/String;
                ((com.cxincx.jz.setting.auto.parser.ParserModel) o2).account = ((java.lang.String) o11);
                // DEX operation 2435: goto :goto_42
                block = 2437; continue dispatch;
            }
            case 2436: { // :cond_af
                // DEX operation 2436: iput-object v12, v2, Lcom/cxincx/jz/setting/auto/parser/ParserModel;->account:Ljava/lang/String;
                ((com.cxincx.jz.setting.auto.parser.ParserModel) o2).account = ((java.lang.String) o12);
                block = 2437; continue dispatch;
            }
            case 2437: { // :goto_42
                // DEX operation 2437: iget-object v1, v2, Lcom/cxincx/jz/setting/auto/parser/ParserModel;->account2:Ljava/lang/String;
                o1 = ((com.cxincx.jz.setting.auto.parser.ParserModel) o2).account2;
                // DEX operation 2438: if-eqz v1, :cond_b0
                if (o1 == null) { block = 2441; continue dispatch; }
                block = 2439; continue dispatch;
            }
            case 2439: { // 
                // DEX operation 2439: const/4 v3, 0x0
                i3 = 0;
                o3 = null;
                // DEX operation 2440: iput-object v3, v2, Lcom/cxincx/jz/setting/auto/parser/ParserModel;->account2:Ljava/lang/String;
                ((com.cxincx.jz.setting.auto.parser.ParserModel) o2).account2 = ((java.lang.String) o3);
                block = 2441; continue dispatch;
            }
            case 2441: { // :cond_b0, :goto_43
                // DEX operation 2441: iget-object v1, v2, Lcom/cxincx/jz/setting/auto/parser/ParserModel;->shop:Ljava/lang/String;
                o1 = ((com.cxincx.jz.setting.auto.parser.ParserModel) o2).shop;
                // DEX operation 2442: if-nez v1, :cond_b2
                if (o1 != null) { block = 2452; continue dispatch; }
                block = 2443; continue dispatch;
            }
            case 2443: { // 
                // DEX operation 2443: iget-object v1, v8, Lcom/cxincx/jz/entity/DetailEntity;->remark:Ljava/lang/String;
                o1 = ((com.cxincx.jz.entity.DetailEntity) o8).remark;
                // DEX operation 2444: invoke-static {v1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z
                i1 = android.text.TextUtils.isEmpty(((java.lang.CharSequence) o1)) ? 1 : 0;
                // DEX operation 2446: if-nez v1, :cond_b1
                if (i1 != 0) { block = 2450; continue dispatch; }
                block = 2447; continue dispatch;
            }
            case 2447: { // 
                // DEX operation 2447: iget-object v1, v8, Lcom/cxincx/jz/entity/DetailEntity;->remark:Ljava/lang/String;
                o1 = ((com.cxincx.jz.entity.DetailEntity) o8).remark;
                // DEX operation 2448: iput-object v1, v2, Lcom/cxincx/jz/setting/auto/parser/ParserModel;->shop:Ljava/lang/String;
                ((com.cxincx.jz.setting.auto.parser.ParserModel) o2).shop = ((java.lang.String) o1);
                // DEX operation 2449: goto :goto_44
                block = 2452; continue dispatch;
            }
            case 2450: { // :cond_b1
                // DEX operation 2450: const-string v1, "\u652f\u4ed8\u5b9d\u8ba2\u5355"
                o1 = "\u652f\u4ed8\u5b9d\u8ba2\u5355";
                // DEX operation 2451: iput-object v1, v2, Lcom/cxincx/jz/setting/auto/parser/ParserModel;->shop:Ljava/lang/String;
                ((com.cxincx.jz.setting.auto.parser.ParserModel) o2).shop = ((java.lang.String) o1);
                block = 2452; continue dispatch;
            }
            case 2452: { // :cond_b2, :goto_44
                // DEX operation 2452: iget-object v1, v2, Lcom/cxincx/jz/setting/auto/parser/ParserModel;->shop:Ljava/lang/String;
                o1 = ((com.cxincx.jz.setting.auto.parser.ParserModel) o2).shop;
                // DEX operation 2453: iget-object v3, v8, Lcom/cxincx/jz/entity/DetailEntity;->remark:Ljava/lang/String;
                o3 = ((com.cxincx.jz.entity.DetailEntity) o8).remark;
                // DEX operation 2454: invoke-static {v1, v3}, La4/a;->v(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
                o1 = com.cxincx.jz.setting.auto.billparser.a.v(((java.lang.String) o1), ((java.lang.String) o3));
                // DEX operation 2456: iput-object v1, v2, Lcom/cxincx/jz/setting/auto/parser/ParserModel;->shop:Ljava/lang/String;
                ((com.cxincx.jz.setting.auto.parser.ParserModel) o2).shop = ((java.lang.String) o1);
                // DEX operation 2457: iput-object v8, v2, Lcom/cxincx/jz/setting/auto/parser/ParserModel;->entity:Lcom/cxincx/jz/entity/DetailEntity;
                ((com.cxincx.jz.setting.auto.parser.ParserModel) o2).entity = ((com.cxincx.jz.entity.DetailEntity) o8);
                // DEX operation 2458: return-object v2
                return ((com.cxincx.jz.setting.auto.parser.ParserModel) o2);
            }
            case 2459: { // :goto_45
                // DEX operation 2459: return-object v16
                return ((com.cxincx.jz.setting.auto.parser.ParserModel) o16);
            }
            default: throw new AssertionError("Invalid restored block " + block);
        }
    }
}

    public final ParserModel F(ArrayList arrayList) {
        w.E("[auto] AlipayDetailParser parseTransfer");
        ParserModel parserModel = new ParserModel("com.eg.android.AlipayGphone");
        DetailEntity detailEntityB = b();
        int i10 = 0;
        while (i10 < arrayList.size()) {
            String str = (String) arrayList.get(i10);
            boolean z4 = i10 < arrayList.size() - 1;
            if ("收款方".equals(str) && z4) {
                detailEntityB.remark = "转账给" + ((String) arrayList.get(i10 + 1));
            } else if ("转账成功".equals(str) && i10 < arrayList.size() - 2) {
                String strReplace = ((String) arrayList.get(i10 + 1)).replace("￥", "").replace("¥", "").replace("元", "").replace(",", "");
                if (!e.t(strReplace)) {
                    strReplace = ((String) arrayList.get(i10 + 2)).replace("￥", "").replace("¥", "").replace("元", "").replace(",", "");
                }
                if (e.t(strReplace)) {
                    m(detailEntityB, strReplace);
                }
            } else if (parserModel.account == null && str.length() == 4 && str.endsWith("方式") && z4) {
                parserModel.account = (String) arrayList.get(i10 + 1);
                int i11 = i10 + 2;
                if (i11 < arrayList.size() && ((String) arrayList.get(i11)).startsWith("(") && ((String) arrayList.get(i11)).endsWith(")")) {
                    parserModel.account += ((String) arrayList.get(i11));
                }
            }
            i10++;
        }
        if (!this.f38a) {
            return null;
        }
        if (!TextUtils.isEmpty(parserModel.account) && TextUtils.isEmpty(detailEntityB.remark)) {
            detailEntityB.remark = "支付宝转账";
        }
        if ("账户余额".equals(parserModel.account) || "余额".equals(parserModel.account)) {
            parserModel.account = "支付宝";
        }
        parserModel.shop = detailEntityB.remark;
        parserModel.entity = detailEntityB;
        return parserModel;
    }

    public final ParserModel G(ArrayList arrayList) {
        int i10;
        int i11;
        w.E("[auto] AlipayDetailParser parseWsBank");
        ParserModel parserModel = new ParserModel("com.eg.android.AlipayGphone");
        DetailEntity detailEntityB = b();
        int i12 = 0;
        while (i12 < arrayList.size()) {
            String str = (String) arrayList.get(i12);
            boolean z4 = i12 < arrayList.size() - 1;
            if (!this.f38a && "¥".equals(str) && (i10 = i12 + 2) < arrayList.size()) {
                String strI = com.cxincx.jz.core.util.d.i((String) arrayList.get(i12 + 1));
                if (e.t(strI)) {
                    m(detailEntityB, strI);
                    int i13 = i12 - 2;
                    if (i13 >= 0) {
                        String str2 = (String) arrayList.get(i13);
                        if ("icon".equals(str2) && (i11 = i12 - 3) >= 0) {
                            str2 = (String) arrayList.get(i11);
                        }
                        String str3 = (String) arrayList.get(i10);
                        if ("退款成功".equals(str3)) {
                            detailEntityB.detailType = 1;
                            parserModel.shop = "退款";
                            detailEntityB.remark = str2;
                        } else if ("转入成功".equals(str3)) {
                            detailEntityB.detailType = 2;
                            if ("余利宝".equals(str2)) {
                                parserModel.account2 = "余利宝";
                            }
                        } else if ("转出成功".equals(str3)) {
                            detailEntityB.detailType = 2;
                            if ("余利宝".equals(str2)) {
                                parserModel.account = "余利宝";
                            }
                        } else {
                            parserModel.shop = str2;
                            detailEntityB.remark = str2;
                        }
                    }
                }
            } else if ("交易类型".equals(str) && z4) {
                String str4 = (String) arrayList.get(i12 + 1);
                parserModel.shop = str4;
                if ("还信用卡".equals(str4) || "还款".equals(parserModel.shop)) {
                    detailEntityB.detailType = 2;
                    detailEntityB.remark = "";
                    parserModel.shop = "信用还款";
                    String str5 = parserModel.account2;
                    if (str5 != null && !str5.endsWith("信用卡")) {
                        parserModel.account2 = androidx.appcompat.app.f.q(new StringBuilder(), parserModel.account2, "信用卡");
                    }
                } else if ("结息".equals(parserModel.shop)) {
                    detailEntityB.detailType = 1;
                    parserModel.shop = "利息";
                } else if ("存入".equals(parserModel.shop)) {
                    detailEntityB.detailType = 1;
                }
            } else if (("付款账户".equals(str) || "付款机构".equals(str)) && z4) {
                parserModel.account = (String) arrayList.get(i12 + 1);
            } else if (("收款账户".equals(str) || "收款机构".equals(str)) && z4) {
                parserModel.account2 = (String) arrayList.get(i12 + 1);
            } else if (("创建时间".equals(str) || "支付时间".equals(str) || "交易时间".equals(str) || "收款时间".equals(str) || "时间".equals(str) || "时间:".equals(str)) && z4) {
                detailEntityB.time = e.f((String) arrayList.get(i12 + 1), "yyyy-MM-dd HH:mm:ss");
            } else if ("备注".equals(str) && z4) {
                String str6 = (String) arrayList.get(i12 + 1);
                detailEntityB.remark = str6;
                if (detailEntityB.detailType == 2 && str6.contains("余利宝")) {
                    detailEntityB.remark = "";
                }
            }
            i12++;
        }
        if (!this.f38a) {
            return null;
        }
        parserModel.entity = detailEntityB;
        if (detailEntityB.detailType != 2 && parserModel.account == null) {
            parserModel.account = "网商银行";
        }
        if (parserModel.shop == null) {
            if (TextUtils.isEmpty(detailEntityB.remark)) {
                parserModel.shop = "网商银行账单";
            } else {
                parserModel.shop = detailEntityB.remark;
            }
        }
        parserModel.shop = v(parserModel.shop, detailEntityB.remark);
        return parserModel;
    }

    public final ParserModel H(ArrayList arrayList) {
        w.E("[auto] AlipayDetailParser parseXiaoHeBao");
        ParserModel parserModel = new ParserModel("com.eg.android.AlipayGphone");
        DetailEntity detailEntityB = b();
        int i10 = 0;
        while (i10 < arrayList.size()) {
            String str = (String) arrayList.get(i10);
            boolean z4 = i10 < arrayList.size() - 1;
            if (!this.f38a && z4 && ("交易成功".equals(str) || str.contains("提现成功") || str.contains("付款成功") || "退款成功".equals(str))) {
                int i11 = i10 - 1;
                String strI = com.cxincx.jz.core.util.d.i((String) arrayList.get(i11));
                if (e.t(strI)) {
                    m(detailEntityB, strI);
                    if ("退款成功".equals(str)) {
                        detailEntityB.detailType = 1;
                        parserModel.shop = "退款";
                    } else if (((String) arrayList.get(i11)).startsWith("+")) {
                        detailEntityB.detailType = 1;
                    }
                }
            } else if ("转账说明".equals(str) && z4) {
                String str2 = (String) arrayList.get(i10 + 1);
                detailEntityB.remark = str2;
                if (str2.endsWith("收益")) {
                    detailEntityB.detailType = 1;
                } else if (detailEntityB.remark.startsWith("转出到")) {
                    detailEntityB.detailType = 2;
                    parserModel.account = "支付宝小荷包";
                    parserModel.account2 = u(detailEntityB.remark.replace("转出到", ""));
                } else if (detailEntityB.remark.contains("转入")) {
                    detailEntityB.detailType = 2;
                    parserModel.account2 = "支付宝小荷包";
                } else if (detailEntityB.remark.contains("转出")) {
                    detailEntityB.detailType = 2;
                    parserModel.account = "支付宝小荷包";
                }
            } else if ("账单分类".equals(str) && z4 && parserModel.shop == null) {
                parserModel.shop = (String) arrayList.get(i10 + 1);
            } else if (("创建时间".equals(str) || "支付时间".equals(str) || "交易时间".equals(str) || "收款时间".equals(str) || "时间".equals(str) || "时间:".equals(str)) && z4) {
                int i12 = i10 + 1;
                Date dateF = e.f((String) arrayList.get(i12), "yyyy-MM-dd HH:mm:ss");
                detailEntityB.time = dateF;
                if (dateF == null) {
                    detailEntityB.time = e.f((String) arrayList.get(i12), "yyyy.MM.dd HH:mm");
                }
            }
            i10++;
        }
        if (!this.f38a) {
            return null;
        }
        parserModel.entity = detailEntityB;
        if (detailEntityB.detailType != 2 && parserModel.account == null) {
            parserModel.account = "支付宝小荷包";
        }
        if (parserModel.shop == null) {
            if (TextUtils.isEmpty(detailEntityB.remark)) {
                parserModel.shop = "小荷包账单";
            } else {
                parserModel.shop = detailEntityB.remark;
            }
        }
        parserModel.shop = v(parserModel.shop, detailEntityB.remark);
        return parserModel;
    }

    public final ParserModel I(ArrayList arrayList) {
        int i10;
        int i11;
        int i12;
        w.E("[auto] AlipayDetailParser parseYuLiBao");
        ParserModel parserModel = new ParserModel("com.eg.android.AlipayGphone");
        DetailEntity detailEntityB = b();
        int i13 = 0;
        while (i13 < arrayList.size()) {
            String str = (String) arrayList.get(i13);
            if ("转入".equals(str) && (i12 = i13 + 2) < arrayList.size()) {
                String strI = com.cxincx.jz.core.util.d.i((String) arrayList.get(i12));
                if (e.t(strI)) {
                    m(detailEntityB, strI);
                    detailEntityB.time = e.f((String) arrayList.get(i13 + 1), "yyyy.MM.dd HH:mm");
                    detailEntityB.detailType = 2;
                    parserModel.account2 = "余利宝";
                    parserModel.shop = "转入余利宝";
                    i13 = i12;
                }
            } else if (str.startsWith("付款账号：")) {
                parserModel.account = str.replace("付款账号：", "");
            } else if (str.startsWith("转出到") && (i11 = i13 + 2) < arrayList.size()) {
                String strI2 = com.cxincx.jz.core.util.d.i((String) arrayList.get(i11));
                if (e.t(strI2)) {
                    m(detailEntityB, strI2);
                    detailEntityB.time = e.f((String) arrayList.get(i13 + 1), "yyyy.MM.dd HH:mm");
                    detailEntityB.detailType = 2;
                    parserModel.account = "余利宝";
                    parserModel.account2 = str.replace("转出到", "");
                    parserModel.shop = "余利宝转出";
                    i13 = i11;
                }
            } else if (str.startsWith("收款账号：")) {
                parserModel.account2 = str.replace("收款账号：", "");
            } else if (("收益".equals(str) || str.endsWith("奖励发放") || str.endsWith("收益发放")) && (i10 = i13 + 2) < arrayList.size()) {
                String strI3 = com.cxincx.jz.core.util.d.i((String) arrayList.get(i10));
                if (e.t(strI3)) {
                    m(detailEntityB, strI3);
                    detailEntityB.time = e.f((String) arrayList.get(i13 + 1), "yyyy.MM.dd HH:mm");
                    detailEntityB.detailType = 1;
                    parserModel.account = "余利宝";
                    detailEntityB.remark = "余利宝收益";
                    parserModel.shop = "余利宝收益";
                    i13 = i10;
                }
            }
            i13++;
        }
        if (!this.f38a) {
            return null;
        }
        parserModel.entity = detailEntityB;
        return parserModel;
    }

    public final void J(String str) {
        this.c = str;
    }
}
