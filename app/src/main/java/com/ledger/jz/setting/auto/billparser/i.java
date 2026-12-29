package com.ledger.jz.setting.auto.billparser;

import android.text.TextUtils;
import androidx.exifinterface.media.ExifInterface;
import com.ledger.jz.entity.DetailEntity;
import com.ledger.jz.setting.auto.parser.ParserModel;
import com.ledger.jz.setting.auto.service.AutoConfig;
import com.ledger.jz.setting.cycle.m;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import kotlin.reflect.w;

/* JADX INFO: loaded from: classes3.dex */
public final class i extends e {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static ArrayList f41e;
    public String c;
    public boolean d;

    public static boolean A(String str) {
        return "com.tencent.mm.plugin.wallet.balance.ui.lqt.WalletLqtSaveFetchFinishUI".equals(str);
    }

    public static boolean B(String str, ArrayList arrayList) {
        return C(str) && k0.a.w("收款详情", arrayList) && !k0.a.q("群收款", arrayList);
    }

    public static boolean C(String str) {
        if (f41e == null) {
            G(AutoConfig.getInstance());
        }
        return f41e.contains(str);
    }

    public static String E(ArrayList arrayList) {
        String strReplace = null;
        int i10 = 0;
        int i11 = 0;
        int i12 = 0;
        int iIndexOf = 0;
        int i13 = 0;
        if (k0.a.q("支付方式，", arrayList) || k0.a.q("付款方式，", arrayList) || k0.a.q("支付工具，", arrayList) || k0.a.q("资金渠道，", arrayList)) {
            int iX = k0.a.x("付款方式，", arrayList);
            if (iX == -1) {
                iX = k0.a.x("支付方式，", arrayList);
            }
            if (iX == -1) {
                iX = k0.a.x("支付工具，", arrayList);
            }
            if (iX == -1) {
                iX = k0.a.x("资金渠道，", arrayList);
            }
            if (iX != -1) {
                String[] strArrSplit = ((String) arrayList.get(iX)).split("，");
                if (strArrSplit.length > 1) {
                    String strReplace2 = strArrSplit[1].replace("已选择", "");
                    com.ledger.jz.account.vm.e.g("[auto]微信支付账户 ", strReplace2);
                    return strReplace2;
                }
            }
        }
        int iIndexOf2 = arrayList.indexOf("支付方式");
        if (iIndexOf2 == -1 || (i13 = iIndexOf2 + 1) >= arrayList.size()) {
            int iIndexOf3 = arrayList.indexOf("优先使用此支付方式付款") - 1;
            if (iIndexOf3 >= 0) {
                strReplace = ((String) arrayList.get(iIndexOf3)).replace(" ", "");
                com.ledger.jz.account.vm.e.g("[auto]微信支付 ", strReplace);
            } else {
                int iIndexOf4 = arrayList.indexOf("优先使用此付款方式") - 1;
                if (iIndexOf4 >= 0) {
                    strReplace = ((String) arrayList.get(iIndexOf4)).replace(" ", "");
                    com.ledger.jz.account.vm.e.g("[auto]微信支付 ", strReplace);
                } else {
                    int iX2 = k0.a.x("支付方式,", arrayList);
                    if (iX2 != -1) {
                        strReplace = ((String) arrayList.get(iX2)).replace("支付方式,", "").replace(",按钮", "").replace(" ", "");
                        com.ledger.jz.account.vm.e.g("[auto]微信支付 ", strReplace);
                    } else {
                        int iX3 = k0.a.x("付款方式,", arrayList);
                        if (iX3 != -1) {
                            strReplace = ((String) arrayList.get(iX3)).replace("付款方式,", "").replace(",按钮", "").replace(" ", "");
                            com.ledger.jz.account.vm.e.g("[auto]微信支付 ", strReplace);
                        } else {
                            int iX4 = k0.a.x("付款方式", arrayList);
                            if (iX4 == -1 || (i12 = iX4 + 1) >= arrayList.size()) {
                                int iX5 = k0.a.x("资金渠道", arrayList);
                                if (iX5 == -1 || (i11 = iX5 + 1) >= arrayList.size()) {
                                    int iX6 = k0.a.x("支付工具", arrayList);
                                    if (iX6 == -1 || (i10 = iX6 + 1) >= arrayList.size()) {
                                        strReplace = null;
                                    } else {
                                        strReplace = ((String) arrayList.get(i10)).replace(" ", "");
                                        com.ledger.jz.account.vm.e.g("[auto]微信支付 ", strReplace);
                                    }
                                } else {
                                    strReplace = ((String) arrayList.get(i11)).replace(" ", "");
                                    com.ledger.jz.account.vm.e.g("[auto]微信支付 ", strReplace);
                                }
                            } else {
                                strReplace = ((String) arrayList.get(i12)).replace(" ", "");
                                com.ledger.jz.account.vm.e.g("[auto]微信支付 ", strReplace);
                            }
                        }
                    }
                }
            }
        } else {
            strReplace = ((String) arrayList.get(i13)).replace(" ", "");
            com.ledger.jz.account.vm.e.g("[auto]微信支付 ", strReplace);
        }
        if (!"更改".equals(strReplace) || (iIndexOf = arrayList.indexOf("更改") + 1) >= arrayList.size()) {
            return strReplace;
        }
        String strReplace3 = ((String) arrayList.get(iIndexOf)).replace(" ", "");
        com.ledger.jz.account.vm.e.g("[auto]微信支付new ", strReplace3);
        return strReplace3;
    }

    public static synchronized void G(AutoConfig autoConfig) {
        try {
            ArrayList arrayList = f41e;
            if (arrayList == null) {
                f41e = new ArrayList();
            } else {
                arrayList.clear();
            }
            f41e.add("com.tencent.mm");
            ArrayList<String> arrayList2 = autoConfig.pkgWx;
            if (k0.a.C(arrayList2)) {
                f41e.addAll(arrayList2);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public static String u(ArrayList arrayList) {
        int iIndexOf = arrayList.indexOf("转入方式") + 1;
        if (iIndexOf < arrayList.size()) {
            return (String) arrayList.get(iIndexOf);
        }
        return null;
    }

    public static boolean v(String str, ArrayList arrayList) {
        return C(str) && k0.a.w("零钱提现", arrayList) && k0.a.w("到账成功", arrayList);
    }

    public static boolean w(String str, ArrayList arrayList) {
        if (!C(str) || arrayList == null || arrayList.size() < 4 || k0.a.w("支付金额", arrayList) || k0.a.w("退款金额", arrayList)) {
            return false;
        }
        if ((k0.a.w("账单", arrayList) && k0.a.w("常见问题", arrayList)) || k0.a.w("零钱通明细", arrayList)) {
            return false;
        }
        boolean zQ = k0.a.q("单号", arrayList);
        if (zQ && ((k0.a.q("状态", arrayList) || k0.a.w("本服务由财付通提供", arrayList)) && (k0.a.q("本服务由财付通提供", arrayList) || k0.a.w("提现单号", arrayList) || k0.a.w("账单服务", arrayList) || k0.a.w("商户单号", arrayList)))) {
            j7.c.a("[auto]微信账单");
            return true;
        }
        if (zQ && k0.a.w("交易单号", arrayList) && k0.a.w("零钱通余额", arrayList)) {
            j7.c.a("[auto]零钱通明细");
            return true;
        }
        if (zQ && k0.a.q("时间", arrayList) && (k0.a.w("余额", arrayList) || k0.a.w("零钱余额", arrayList) || k0.a.w("退款单号", arrayList))) {
            j7.c.a("[auto]零钱明细");
            return true;
        }
        if (!zQ || !k0.a.w("当前状态", arrayList) || (!k0.a.w("已收钱", arrayList) && !k0.a.w("已存入经营账户", arrayList))) {
            return zQ && k0.a.q("还款成功", arrayList) && k0.a.q("还款金额", arrayList);
        }
        j7.c.a("[auto]二维码收款");
        return true;
    }

    public static boolean x(String str) {
        return "com.tencent.mm.plugin.wallet.balance.ui.lqt.WalletLqtSaveFetchFinishProgressNewUI".equals(str);
    }

    public static boolean y(String str, ArrayList arrayList) {
        return "com.tencent.mm.plugin.wallet.balance.ui.lqt.WalletLqtSaveFetchUI".equals(str) && k0.a.w("转入方式", arrayList);
    }

    public static boolean z(String str, String str2, ArrayList arrayList) {
        if (C(str)) {
            if ("com.tencent.mm.plugin.remittance.ui.RemittanceBusiUI".equals(str2) || "com.tencent.mm.plugin.remittance.ui.RemittanceUI".equals(str2) || "com.tencent.mm.plugin.offline.ui.WalletOfflineCoinPurseUI".equals(str2) || "com.tencent.mm.plugin.wallet_index.ui.WalletBrandUI".equals(str2) || "com.tencent.mm.plugin.luckymoney.ui.LuckyMoneyDetailUI".equals(str2) || "com.tencent.mm.plugin.luckymoney.ui.LuckyMoneyNewReceiveUI".equals(str2) || "com.tencent.mm.plugin.luckymoney.ui.LuckyMoneyNotHookReceiveUI".equals(str2) || "com.tencent.mm.plugin.luckymoney.ui.LuckyMoneyBeforeDetailUI".equals(str2) || "com.tencent.mm.plugin.wallet_index.ui.OrderHandlerUI".equals(str2) || "com.tencent.mm.plugin.remittance.ui.RemittanceDetailUI".equals(str2) || "com.tencent.mm.plugin.luckymoney.ui.LuckyMoneyBusiReceiveUI".equals(str2) || "com.tencent.mm.plugin.luckymoney.ui.LuckyMoneyBusiDetailUI".equals(str2) || "com.tencent.mm.plugin.aa.ui.PaylistAAUI".equals(str2) || "com.tencent.mm.plugin.wallet.balance.ui.WalletBalanceResultUI".equals(str2)) {
                return true;
            }
            if ((k0.a.w("支付方式", arrayList) || k0.a.w("付款方式", arrayList) || k0.a.w("支付工具", arrayList) || k0.a.w("资金渠道", arrayList) || k0.a.t("付款方式，", arrayList) || k0.a.t("支付方式，", arrayList) || k0.a.t("支付工具，", arrayList) || k0.a.t("资金渠道，", arrayList) || k0.a.t("支付方式,", arrayList) || k0.a.t("付款方式,", arrayList)) && (k0.a.w("使用密码", arrayList) || k0.a.w("使用指纹", arrayList) || k0.a.w("更改", arrayList) || k0.a.w("请输入支付密码", arrayList))) {
                return true;
            }
            if (k0.a.w("返回", arrayList) && k0.a.s("的红包", arrayList)) {
                if (k0.a.w("未领取的红包，将于24小时后发起退款", arrayList)) {
                    return true;
                }
                if ((k0.a.q("个红包共", arrayList) && k0.a.s("元", arrayList)) || k0.a.t("已存入零钱", arrayList)) {
                    return true;
                }
            }
            if ((k0.a.w("收付款", arrayList) || k0.a.w("付款码", arrayList)) && (k0.a.w("向商家付款", arrayList) || k0.a.w("二维码收款", arrayList))) {
                return true;
            }
            if (k0.a.w("支付成功", arrayList) && ((k0.a.w("完成", arrayList) || k0.a.w("返回商家", arrayList)) && !k0.a.q("状态", arrayList) && !k0.a.q("单号", arrayList) && k0.a.D("浮窗", arrayList) && k0.a.D("查看账单详情", arrayList) && k0.a.D("订单支付成功通知", arrayList))) {
                return true;
            }
            if ((k0.a.q("你已收款", arrayList) || k0.a.q("资金已存入", arrayList) || k0.a.q("资金将存入", arrayList))
                    && (k0.a.q("收款时间", arrayList) || k0.a.q("转账时间", arrayList) || k0.a.q("零钱余额", arrayList) || k0.a.q("账单详情", arrayList))) {
                return true;
            }
            if (arrayList != null && arrayList.size() > 3 && ((String) arrayList.get(0)).endsWith("发起的群收款") && k0.a.q("¥", arrayList)) {
                return true;
            }
        }
        return false;
    }

    public final ParserModel D(ArrayList arrayList, int i10) {
        CharSequence charSequence = null;
        String str = null;
        String str2 = null;
        String str3 = null;
        String str4 = null;
        String strSubstring = null;
        int i11 = 0;
        int i12 = 0;
        if (arrayList.isEmpty()) {
            return null;
        }
        w.E("[auto] WxDetailParser parse type" + i10 + " " + arrayList);
        String str5 = "零钱";
        String str6 = "yyyy年MM月dd日 HH:mm:ss";
        if (i10 != 1) {
            String str7 = "零钱";
            CharSequence charSequence2 = ".";
            if (i10 == 3) {
                ParserModel parserModel = new ParserModel("com.tencent.mm");
                DetailEntity detailEntityB = b();
                int i13 = 0;
                while (i13 < arrayList.size()) {
                    String str8 = (String) arrayList.get(i13);
                    String str9 = str7;
                    if ((str8.contains("你已收款") || "已收款".equals(str8) || str8.contains("资金已存入") || str8.contains("资金将存入")) && i13 < arrayList.size() - 1) {
                        if (str8.contains("资金将存入")) {
                            parserModel.account = str8.substring(str8.indexOf("资金将存入") + 5).trim();
                        } else if (str8.contains("资金已存入")) {
                            parserModel.account = str8.substring(str8.indexOf("资金已存入") + 5).trim();
                        }
                        if (!this.f38a) {
                            int maxLookAhead = Math.min(arrayList.size() - 1, i13 + 5);
                            for (int look = i13 + 1; look <= maxLookAhead; look++) {
                                String cand = ((String) arrayList.get(look))
                                        .replace("￥", "")
                                        .replace("¥", "")
                                        .replace("元", "")
                                        .replace(",", "")
                                        .replaceAll("[\\s\\u00A0\\u200B]+", "")
                                        .trim();
                                if (!TextUtils.isEmpty(cand) && e.t(cand)) {
                                    m(detailEntityB, cand);
                                    break;
                                }
                            }
                        }
                    } else if (str8.startsWith("收款时间")) {
                        String timeVal = "收款时间".equals(str8)
                                ? (i13 < arrayList.size() - 1 ? (String) arrayList.get(i13 + 1) : "")
                                : str8.substring(4).replaceAll("^[:：\\s]+", "").trim();
                        if (!TextUtils.isEmpty(timeVal)) {
                            detailEntityB.time = e.f(timeVal, "yyyy年MM月dd日 HH:mm:ss");
                        }
                    } else if ("转账说明".equals(str8) && i13 < arrayList.size() - 1) {
                        detailEntityB.remark = "微信收款-" + ((String) arrayList.get(i13 + 1));
                    }
                    i13++;
                    str7 = str9;
                }
                String str10 = str7;
                if (!this.f38a) {
                    return null;
                }
                if (detailEntityB.remark == null) {
                    detailEntityB.remark = "微信收款";
                }
                parserModel.shop = "微信收款";
                String str11 = parserModel.account;
                if (str11 == null || str10.equals(str11)) {
                    parserModel.account = "微信钱包";
                }
                detailEntityB.detailType = 1;
                parserModel.entity = detailEntityB;
                return parserModel;
            }
            if (i10 == 2) {
                ParserModel parserModel2 = new ParserModel("com.tencent.mm");
                DetailEntity detailEntityB2 = b();
                int i14 = 0;
                while (i14 < arrayList.size()) {
                    String str12 = (String) arrayList.get(i14);
                    String strReplace2 = str12.replace("￥", "").replace("¥", "").replace("元", "").replace(",", "").replace(" ", "").trim();
                    if (!this.f38a) {
                        if (strReplace2.contains(".") && e.t(strReplace2)) {
                            m(detailEntityB2, strReplace2);
                        }
                        i14++;
                        continue;
                    }
                    if ("转账时间".equals(str12) && i14 < arrayList.size() - 1) {
                        detailEntityB2.time = e.f((String) arrayList.get(i14 + 1), "yyyy年MM月dd日 HH:mm:ss");
                    } else if ("转账说明".equals(str12) && i14 < arrayList.size() - 1) {
                        detailEntityB2.remark = "微信转账-" + ((String) arrayList.get(i14 + 1));
                    }
                    i14++;
                }
                if (!this.f38a) {
                    return null;
                }
                if (detailEntityB2.remark == null) {
                    detailEntityB2.remark = "微信转账";
                }
                parserModel2.shop = "微信转账";
                parserModel2.entity = detailEntityB2;
                return parserModel2;
            }
            if (i10 != 4) {
                return F(arrayList);
            }
            ParserModel parserModel3 = new ParserModel("com.tencent.mm");
            DetailEntity detailEntityB3 = b();
            int i15 = 0;
            while (i15 < arrayList.size()) {
                boolean z4 = i15 < arrayList.size() + (-1);
                String str13 = (String) arrayList.get(i15);
                if ("支付金额".equals(str13) && z4) {
                    String strReplace3 = ((String) arrayList.get(i15 + 1)).replace("￥", "").replace("¥", "").replace("元", "").replace(",", "").replace(" ", "").trim();
                    if (e.t(strReplace3)) {
                        m(detailEntityB3, strReplace3);
                    }
                } else if ("交易时间".equals(str13) && z4) {
                    detailEntityB3.time = e.f((String) arrayList.get(i15 + 1), "yyyy-MM-dd HH:mm:ss");
                } else if ("商品名称".equals(str13) && z4) {
                    detailEntityB3.remark = "微信收款-" + ((String) arrayList.get(i15 + 1));
                }
                i15++;
            }
            if (!this.f38a || detailEntityB3.amount <= 0.0d) {
                return null;
            }
            if (TextUtils.isEmpty(detailEntityB3.remark)) {
                detailEntityB3.remark = "微信收款";
            }
            parserModel3.shop = detailEntityB3.remark;
            parserModel3.account = "微信商家账户";
            detailEntityB3.detailType = 1;
            parserModel3.entity = detailEntityB3;
            return parserModel3;
        }
        if ("二维码收款".equals(arrayList.get(0)) || k0.a.w("你已退还", arrayList) || k0.a.w("已被退还", arrayList) || k0.a.w("已退还", arrayList)) {
            return null;
        }
        ParserModel parserModel4 = new ParserModel("com.tencent.mm");
        DetailEntity detailEntityB4 = b();
        boolean zS = k0.a.s("发起的群收款", arrayList);
        if (zS) {
            j7.c.a("[auto]微信群收款");
            if (k0.a.w("你无需支付", arrayList)) {
                return null;
            }
        }
        int i16 = 1;
        int i17 = 0;
        while (true) {
            if (i17 >= arrayList.size()) {
                str = str5;
                break;
            }
            String str14 = (String) arrayList.get(i17);
            String strReplace4 = str14.replace("￥", "").replace("¥", "").replace(",", "").replace(" ", "").trim();
            boolean z7 = zS;
            if (!this.f38a && strReplace4.contains(".") && e.t(strReplace4)) {
                int i18 = i17 - 2;
                str2 = str5;
                if ((i18 < 0 || !"支付".equals(arrayList.get(i18))) && ((i12 = i17 - 1) < 0 || !"原价".equals(arrayList.get(i12)))) {
                    m(detailEntityB4, strReplace4);
                    if (this.d) {
                        detailEntityB4.detailType = 2;
                        if (k0.a.w("已转入", arrayList)) {
                            parserModel4.account = this.c;
                            parserModel4.account2 = "零钱通";
                            detailEntityB4.remark = "转入零钱通";
                        } else {
                            parserModel4.account = "零钱通";
                            parserModel4.account2 = "";
                            detailEntityB4.remark = "零钱通转出";
                        }
                        str = str2;
                        break;
                    }
                }
                str3 = str6;
                str4 = str2;
            } else {
                str2 = str5;
                if (!"收款方".equals(str14) || i17 >= arrayList.size() - 1) {
                    if (!"支付成功".equals(str14) || i17 >= arrayList.size() - 2) {
                        str6 = str6;
                        if (z7 && str14.contains("已收齐") && i17 < arrayList.size() - 1) {
                            String strReplace5 = ((String) arrayList.get(i17 + 1)).replace("收到¥", "");
                            detailEntityB4.detailType = i16;
                            if (e.t(strReplace5)) {
                                m(detailEntityB4, strReplace5);
                                detailEntityB4.remark = "微信群收款";
                                parserModel4.account = "微信钱包";
                                str = str2;
                                break;
                            }
                            str4 = str2;
                            str3 = str6;
                        } else {
                            if (z7 && str14.contains("已支付")) {
                                String strReplace6 = strReplace4.replace("已支付", "");
                                if (e.t(strReplace6)) {
                                    m(detailEntityB4, strReplace6);
                                    detailEntityB4.remark = (String) arrayList.get(0);
                                    str = str2;
                                    break;
                                }
                            } else if ("充值成功".equals(str14)) {
                                detailEntityB4.detailType = 2;
                                parserModel4.account2 = "微信钱包";
                                detailEntityB4.remark = "微信零钱充值";
                            } else if (this.f38a && str14.startsWith("原价")) {
                                if (!str14.equals("原价") || (i11 = i17 + 1) >= arrayList.size()) {
                                    strSubstring = str14.contains("￥") ? str14.substring(str14.indexOf("￥") + 1) : null;
                                } else {
                                    strSubstring = com.ledger.jz.core.util.d.i((String) arrayList.get(i11));
                                }
                                if (e.t(strSubstring)) {
                                    int i19 = detailEntityB4.detailType;
                                    if (i19 == 2) {
                                        parserModel4.handlingFee = detailEntityB4.h() - com.ledger.jz.core.util.d.B(strSubstring);
                                    } else if (i19 == 0) {
                                        detailEntityB4.preferentialAmount = com.ledger.jz.core.util.d.B(strSubstring) - detailEntityB4.h();
                                    }
                                }
                            } else {
                                if (!"退款时间".equals(str14) || i17 >= arrayList.size() - 1) {
                                    str3 = str6;
                                    if (str14.startsWith("已退款到")) {
                                        String strReplace7 = str14.replace("已退款到", "").replace(" 详情", "");
                                        parserModel4.account = strReplace7;
                                        str4 = str2;
                                        if (str4.equals(strReplace7)) {
                                            parserModel4.account = "微信钱包";
                                        }
                                    }
                                } else {
                                    detailEntityB4.detailType = 1;
                                    str3 = str6;
                                    detailEntityB4.time = e.f((String) arrayList.get(i17 + 1), str3);
                                    detailEntityB4.remark = "微信转账退回";
                                }
                                str4 = str2;
                            }
                            str4 = str2;
                            str3 = str6;
                        }
                    } else {
                        int i20 = i17 + 1;
                        if (((String) arrayList.get(i20)).contains("¥")) {
                            str6 = str6;
                        } else {
                            if ("信用卡还款".equals(arrayList.get(i20))) {
                                parserModel4.shop = (String) arrayList.get(i20);
                                detailEntityB4.detailType = 2;
                            } else if (((String) arrayList.get(i20)).startsWith("待") && ((String) arrayList.get(i20)).endsWith("确认收款")) {
                                detailEntityB4.remark = "微信转账给" + ((String) arrayList.get(i20)).replace("待", "").replace("确认收款", "");
                            } else {
                                detailEntityB4.remark = (String) arrayList.get(i20);
                            }
                            if (this.f38a) {
                                String strReplace8 = ((String) arrayList.get(i17 + 2)).replace("￥", "").replace("¥", "").replace(",", "");
                                if (strReplace8.contains(".") && e.t(strReplace8)) {
                                    m(detailEntityB4, strReplace8);
                                    j7.c.a("[auto]wx update amount");
                                }
                            }
                        }
                        str4 = str2;
                        str3 = str6;
                    }
                } else {
                    detailEntityB4.remark = (String) arrayList.get(i17 + 1);
                    str3 = str6;
                    str4 = str2;
                }
            }
            i17++;
            String str15 = str4;
            str6 = str3;
            str5 = str15;
            zS = z7;
            i16 = 1;
        }
        if (!TextUtils.isEmpty(this.c)) {
            if (str.equals(this.c)) {
                this.c = "微信钱包";
            }
            parserModel4.account = this.c;
        }
        if (!this.f38a) {
            return null;
        }
        if (parserModel4.shop == null) {
            parserModel4.shop = detailEntityB4.remark;
        }
        parserModel4.entity = detailEntityB4;
        return parserModel4;
    }

    public final ParserModel F(ArrayList arrayList) {
        int i10 = 0;
        String str = null;
        String str2 = null;
        ParserModel parserModel = null;
        int i11 = 0;
        int i12 = 0;
        int i13 = 0;
        int i14 = 0;
        String str3 = null;
        String str4 = "购买理财通-";
        ParserModel parserModel2 = new ParserModel("com.tencent.mm");
        DetailEntity detailEntityB = b();
        int i15 = 0;
        while (i15 < arrayList.size()) {
            String str5 = (String) arrayList.get(i15);
            boolean z4 = i15 < arrayList.size() - 1;
            if (str5.contains(",") || str5.contains("¥")) {
                i10 = i15;
                str = " ";
                str2 = str4;
                if (str5.contains("支出") || str5.contains("收入") || str5.contains("转入") || str5.contains("转出") || str5.contains("还款") || str5.contains("购买理财通") || str5.contains("零钱充值") || str5.contains("零钱提现") || "提现金额".equals(str5)) {
                    parserModel = parserModel2;
                    i11 = i10;
                    String str6 = (String) arrayList.get(i10);
                    String[] strArrSplit = (k0.a.q("零钱通余额", arrayList) && str5.contains(str)) ? str5.split(str) : str5.split(",");
                    String str7 = strArrSplit[strArrSplit.length - 1];
                    String strI = com.ledger.jz.core.util.d.i(str7);
                    if (e.t(strI)) {
                        m(detailEntityB, strI);
                        String str8 = strArrSplit[0];
                        detailEntityB.remark = str8;
                        parserModel.shop = str8;
                        if (str6.contains("转入") || str6.contains("转出") || str6.contains("还款") || str6.contains("购买理财通") || str6.contains("零钱充值") || str6.contains("零钱提现") || "提现金额".equals(str6)) {
                            detailEntityB.detailType = 2;
                            if ("提现金额".equals(str6)) {
                                parserModel.account = "微信钱包";
                                parserModel.outIncludeHandlingFee = true;
                                detailEntityB.remark = "微信零钱提现";
                            } else if (str6.contains("购买理财通")) {
                                parserModel.account2 = "理财通";
                            } else {
                                String str9 = strArrSplit[0];
                                int iIndexOf = str9.indexOf("-");
                                if (iIndexOf != -1) {
                                    try {
                                        if (str9.startsWith("转入")) {
                                            parserModel.account2 = str9.substring(2, iIndexOf);
                                            parserModel.account = str9.substring(iIndexOf + 3);
                                        } else if (str9.contains("转出")) {
                                            try {
                                                parserModel.account = str9.substring(0, str9.indexOf("转出"));
                                                parserModel.account2 = str9.substring(iIndexOf + 2);
                                            } catch (Exception e2) {
                                                e2.printStackTrace();
                                            }
                                        } else if (str9.contains("还款")) {
                                            String[] strArrSplit2 = str9.split("还款");
                                            if (strArrSplit2.length >= 2) {
                                                parserModel.account2 = strArrSplit2[1].substring(1);
                                            }
                                        } else if (str9.contains("零钱充值")) {
                                            parserModel.account2 = "微信钱包";
                                        } else if (str9.contains("零钱提现")) {
                                            parserModel.account = "微信钱包";
                                        }
                                    } catch (Exception e5) {
                                        e5.printStackTrace();
                                    }
                                }
                            }
                        } else if (str7.contains("收入")) {
                            detailEntityB.detailType = 1;
                        }
                    }
                    i15 = i11 + 1;
                    parserModel2 = parserModel;
                    str4 = str2;
                    continue;
                }
            } else {
                str2 = str4;
                str = " ";
                i10 = i15;
            }
            if (this.f38a) {
                parserModel = parserModel2;
            } else {
                ParserModel parserModel3 = parserModel2;
                if (str5.contains("转入") || str5.contains("转出") || str5.contains("还款") || str5.contains("充值-来自") || str5.contains("提现-到") || "提现金额".equals(str5) || str5.contains("购买理财通") || str5.contains("QQ钱包转到零钱")) {
                    int i16 = i10 + 1;
                    if (i16 < arrayList.size()) {
                        String strReplace = ((String) arrayList.get(i16)).replace("¥", "").replace("￥", "").replace("+", "").replace("-", "");
                        if (e.t(strReplace)) {
                            m(detailEntityB, strReplace);
                            detailEntityB.detailType = 2;
                            if ("还款金额".equals(str5)) {
                                parserModel = parserModel3;
                                parserModel.shop = "信用卡还款";
                                parserModel.outIncludeHandlingFee = true;
                            } else {
                                parserModel = parserModel3;
                                if ("提现金额".equals(str5)) {
                                    parserModel.account = "微信钱包";
                                    parserModel.outIncludeHandlingFee = true;
                                    detailEntityB.remark = "提现";
                                } else if (str5.contains("QQ钱包转到零钱")) {
                                    parserModel.account = "QQ钱包";
                                    parserModel.account2 = "微信钱包";
                                    parserModel.shop = "账户互转";
                                } else {
                                    detailEntityB.remark = str5;
                                    int iIndexOf2 = str5.indexOf("-");
                                    if (iIndexOf2 != -1) {
                                        try {
                                            if (str5.startsWith("转入")) {
                                                parserModel.account2 = str5.substring(2, iIndexOf2);
                                                parserModel.account = str5.substring(iIndexOf2 + 3);
                                            } else if (str5.contains("转出")) {
                                                parserModel.account = str5.substring(0, str5.indexOf("转出"));
                                                parserModel.account2 = str5.substring(iIndexOf2 + 2);
                                            } else if (str5.contains("还款")) {
                                                String[] strArrSplit3 = str5.split("还款");
                                                if (strArrSplit3.length >= 2) {
                                                    parserModel.account2 = strArrSplit3[1].substring(1);
                                                }
                                            } else if (str5.contains("充值-来自")) {
                                                parserModel.account2 = str5.substring(0, str5.indexOf("充值-来自"));
                                            } else if (str5.contains("提现-到")) {
                                                parserModel.account = str5.substring(0, str5.indexOf("提现-到"));
                                            } else {
                                                str3 = str2;
                                                try {
                                                    if (str5.contains(str3)) {
                                                        parserModel.account2 = str5.replace(str3, "");
                                                    }
                                                } catch (Exception e10) {
                                                    e10.printStackTrace();
                                                }
                                            }
                                            str3 = str2;
                                        } catch (Exception e11) {
                                            e11.printStackTrace();
                                            str3 = str2;
                                        }
                                    }
                                }
                            }
                        } else {
                            str3 = str2;
                            parserModel = parserModel3;
                        }
                        str2 = str3;
                    } else {
                        parserModel = parserModel3;
                    }
                    i11 = i10;
                    i15 = i11 + 1;
                    parserModel2 = parserModel;
                    str4 = str2;
                    continue;
                } else {
                    parserModel = parserModel3;
                }
            }
            String str10 = str2;
            if (this.f38a || !((str5.startsWith("金额") || str5.startsWith("-") || str5.startsWith("+")) && str5.contains("."))) {
                i12 = i10;
                if (!this.f38a && str5.startsWith("￥") && k0.a.w("已收钱", arrayList)) {
                    String strReplace2 = str5.replace("￥", "");
                    if (e.t(strReplace2)) {
                        m(detailEntityB, strReplace2);
                        detailEntityB.detailType = 1;
                        parserModel.shop = "二维码收款";
                        int i17 = i12 - 1;
                        if (i17 >= 0) {
                            detailEntityB.remark = "二维码收款-来自" + ((String) arrayList.get(i17));
                        }
                    }
                } else if (((detailEntityB.time == null && str5.endsWith("时间")) || (detailEntityB.detailType == 1 && "收款时间".equals(str5))) && z4) {
                    String str11 = (String) arrayList.get(i12 + 1);
                    if (str11.contains("年")) {
                        detailEntityB.time = e.f(str11, "yyyy年MM月dd日 HH:mm:ss");
                    } else {
                        detailEntityB.time = e.f(str11, "yyyy-MM-dd HH:mm:ss");
                    }
                } else if (parserModel.account == null && (("支付方式".equals(str5) || "收款帐号".equals(str5) || "退款方式".equals(str5)) && z4)) {
                    parserModel.account = (String) arrayList.get(i12 + 1);
                    if (str5.contains("收")) {
                        detailEntityB.detailType = 1;
                    }
                } else if (("商品".equals(str5) || "转账说明".equals(str5) || "付款备注".equals(str5) || "付款方留言".equals(str5)) && z4) {
                    if (detailEntityB.remark != null) {
                        detailEntityB.remark = ((String) arrayList.get(i12 + 1)) + "-" + detailEntityB.remark;
                    } else {
                        detailEntityB.remark = (String) arrayList.get(i12 + 1);
                    }
                } else if (("提现银行".equals(str5) || "到账银行卡".equals(str5)) && z4) {
                    parserModel.account2 = (String) arrayList.get(i12 + 1);
                    if (parserModel.account == null && this.d) {
                        parserModel.account = "零钱通";
                        detailEntityB.remark = "零钱通转出";
                    }
                } else if (("服务费".equals(str5) || "手续费".equals(str5)) && z4) {
                    String strI2 = com.ledger.jz.core.util.d.i((String) arrayList.get(i12 + 1));
                    if (e.t(strI2)) {
                        parserModel.handlingFee = com.ledger.jz.core.util.d.C(strI2);
                    }
                } else if (detailEntityB.time == null && str5.startsWith("交易时间 ")) {
                    String strReplace3 = str5.replace("交易时间 ", "");
                    if (strReplace3.contains("年")) {
                        detailEntityB.time = e.f(strReplace3, "yyyy年MM月dd日 HH点mm分ss秒");
                    } else {
                        detailEntityB.time = e.f(strReplace3, "yyyy-MM-dd HH:mm:ss");
                    }
                } else if (detailEntityB.time == null && "转出资金".equals(str5) && z4) {
                    detailEntityB.time = e.f((String) arrayList.get(i12 + 1), "yyyy年MM月dd日 HH点mm分ss秒");
                } else if (parserModel.account == null && str5.startsWith("零钱通余额")) {
                    parserModel.account = "零钱通";
                } else if ("还款到".equals(str5) && z4) {
                    parserModel.account2 = (String) arrayList.get(i12 + 1);
                    if (parserModel.account == null) {
                        parserModel.account = "";
                    }
                } else if (detailEntityB.detailType == 2 && detailEntityB.time == null && "付款成功".equals(str5) && z4) {
                    String str12 = (String) arrayList.get(i12 + 1);
                    if (str12.startsWith(ExifInterface.GPS_MEASUREMENT_2D)) {
                        detailEntityB.time = e.f(str12, "yyyy-MM-dd HH:mm:ss");
                    } else {
                        detailEntityB.time = e.f(Calendar.getInstance().get(1) + "-" + str12, "yyyy-MM-dd HH:mm:ss");
                    }
                } else if (("商户简称".equals(str5) || "支付场景".equals(str5)) && z4) {
                    int i18 = i12 + 1;
                    parserModel.shop = (String) arrayList.get(i18);
                    if (detailEntityB.remark != null) {
                        detailEntityB.remark = ((String) arrayList.get(i18)) + "-" + detailEntityB.remark;
                    } else {
                        detailEntityB.remark = (String) arrayList.get(i18);
                    }
                } else if (parserModel.handlingFee > 0.0d && "零钱余额".equals(str5) && z4) {
                    String strI3 = com.ledger.jz.core.util.d.i((String) arrayList.get(i12 + 1));
                    if (e.t(strI3) && com.ledger.jz.core.util.d.B(strI3) > 0.0d) {
                        parserModel.outIncludeHandlingFee = true;
                    }
                } else if (detailEntityB.detailType == 1 && "当前状态".equals(str5) && z4) {
                    String str13 = (String) arrayList.get(i12 + 1);
                    if (str13.startsWith("已存入")) {
                        String strReplace4 = str13.replace("已存入", "");
                        if (!TextUtils.isEmpty(strReplace4)) {
                            parserModel.account2 = strReplace4;
                        }
                    }
                } else if (this.f38a && "原价".equals(str5) && (i14 = i12 + 1) < arrayList.size()) {
                    String strI4 = com.ledger.jz.core.util.d.i((String) arrayList.get(i14));
                    if (e.t(strI4)) {
                        int i19 = detailEntityB.detailType;
                        if (i19 == 2) {
                            parserModel.handlingFee = detailEntityB.h() - com.ledger.jz.core.util.d.B(strI4);
                        } else if (i19 == 0) {
                            detailEntityB.preferentialAmount = com.ledger.jz.core.util.d.B(strI4) - detailEntityB.h();
                        }
                    }
                } else {
                    if ("提现账户".equals(str5) && z4) {
                        i13 = i12 + 1;
                        parserModel.account = (String) arrayList.get(i13);
                        str2 = str10;
                        i11 = i13;
                        i15 = i11 + 1;
                        parserModel2 = parserModel;
                        str4 = str2;
                        continue;
                    } else if ("收款账户".equals(str5) && z4) {
                        i13 = i12 + 1;
                        parserModel.account2 = (String) arrayList.get(i13);
                        str2 = str10;
                        i11 = i13;
                        i15 = i11 + 1;
                        parserModel2 = parserModel;
                        str4 = str2;
                        continue;
                    } else if (detailEntityB.time == null && str5.startsWith("发起提现") && str5.contains("-")) {
                        detailEntityB.time = new Date(m.l(0L, str5.replace("发起提现", "")));
                    } else if (detailEntityB.time == null && str5.startsWith("提交预约") && str5.contains("-")) {
                        detailEntityB.time = new Date(m.l(0L, str5.replace("提交预约", "")));
                    }
                }
            } else {
                String strReplace5 = str5.replace("+", "").replace("-", "").replace(str, "").replace("金额", "");
                if (e.t(strReplace5)) {
                    m(detailEntityB, strReplace5);
                    i12 = i10;
                    if (i10 == 0 || (i12 >= 1 && "交易详情".equals(arrayList.get(i12 - 1)) && z4)) {
                        int i20 = i12 + 1;
                        detailEntityB.remark = (String) arrayList.get(i20);
                        parserModel.shop = (String) arrayList.get(i20);
                    } else if (i12 > 0) {
                        int i21 = i12 - 1;
                        detailEntityB.remark = (String) arrayList.get(i21);
                        parserModel.shop = (String) arrayList.get(i21);
                    }
                    if (str5.contains("+")) {
                        detailEntityB.detailType = 1;
                    }
                } else {
                    i12 = i10;
                }
            }
            str2 = str10;
            i11 = i12;
            i15 = i11 + 1;
            parserModel2 = parserModel;
            str4 = str2;
        }
        ParserModel parserModel4 = parserModel2;
        if (!this.f38a) {
            return null;
        }
        if ("零钱".equals(parserModel4.account)) {
            parserModel4.account = "微信钱包";
        }
        if ("零钱".equals(parserModel4.account2)) {
            parserModel4.account2 = "微信钱包";
        }
        int i22 = detailEntityB.detailType;
        if (i22 == 1 && parserModel4.account == null) {
            parserModel4.account = "微信钱包";
        }
        if (parserModel4.shop == null) {
            parserModel4.shop = detailEntityB.remark;
        }
        String str14 = parserModel4.shop;
        if (str14 != null && i22 == 1) {
            if (str14.contains("经营收款-来自")) {
                parserModel4.shop = "经营收款";
            } else if (parserModel4.shop.contains("二维码收款-来自")) {
                parserModel4.shop = "二维码收款";
            }
        }
        parserModel4.entity = detailEntityB;
        return parserModel4;
    }

    public final void H(String str) {
        this.c = str;
    }
}
