package com.cxincx.jz.setting.auto.service;

import android.text.TextUtils;
import com.cxincx.jz.entity.DetailEntity;
import com.cxincx.jz.setting.auto.parser.ParserModel;
import java.util.Arrays;
import java.util.Date;
import java.util.HashSet;
import java.util.Locale;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * Parses system payment/receipt notifications (WeChat, Alipay, UnionPay, Bank apps)
 * into a ParserModel. Completely immune to target app UI layout changes.
 */
public final class NotificationBillParser {

    public static final String KEY_NOTIFY_ENABLE = "notify_bill_enable";
    public static final String KEY_NOTIFY_WECHAT = "notify_bill_wechat";
    public static final String KEY_NOTIFY_ALIPAY = "notify_bill_alipay";
    public static final String KEY_NOTIFY_BANK = "notify_bill_bank";

    private static final String PKG_WECHAT = "com.tencent.mm";
    private static final String PKG_ALIPAY = "com.eg.android.AlipayGphone";
    private static final String PKG_UNIONPAY = "com.unionpay";

    private static final Set<String> BANK_PACKAGES = new HashSet<>(Arrays.asList(
            PKG_UNIONPAY,
            "com.icbc",
            "com.chinamworld.main",
            "cmb.pb",
            "com.chinamworld.bocmbci",
            "com.android.bankabc",
            "com.bankcomm.Bankcomm",
            "com.yitong.mbank.psbc",
            "com.pingan.paces.ccms",
            "com.ecitic.bank.mobile",
            "com.spdbccc.app",
            "com.cmbc.cc.mbank",
            "com.cebbank.mobile.cemb",
            "com.cib.cibmb",
            "com.cgbchina.xpt",
            "com.jd.jrapp",
            "cn.gov.pbc.dcep"
    ));

    private static final String[] NOISE_KEYWORDS = new String[]{
            "验证码", "动态密码", "校验码", "优惠券", "代金券", "立减金", "红包雨",
            "满减", "抽奖", "签到", "七日年化", "理财", "基金", "余额不足", "额度提醒",
            "账单已出", "还款提醒", "即将到期", "撤回了一条消息", "发来一条消息",
            "[图片]", "[语音]", "[视频]", "[表情]", "[动画表情]", "邀请你", "好友请求"
    };

    private static final Pattern PAT_AMT_MAIN = Pattern.compile(
            "(?:[¥￥]|RMB|人民币)\\s*(\\d{1,7}(?:,\\d{3})*(?:\\.\\d{1,2})?)|(\\d{1,7}(?:,\\d{3})*(?:\\.\\d{1,2})?)\\s*元");
    private static final Pattern PAT_AMT_KEY = Pattern.compile(
            "(?:收款|付款|支付|消费|支出|扣款|入账|到账|退款|转入|转出|金额)[:：\\s为]*[¥￥+-]?\\s*(\\d{1,7}(?:,\\d{3})*(?:\\.\\d{1,2})?)");
    private static final Pattern PAT_BALANCE_PREFIX = Pattern.compile("(?:余额|可用|当前余额|账户余额|零钱余额)\\s*[¥￥+-]?\\s*$");
    private static final Pattern PAT_SHOP_AT = Pattern.compile("(?:在|向|付款给|支付给|商户[:：]?|收款方[:：]?)\\s*([\\u4e00-\\u9fa5A-Za-z0-9()（）\\-·]{2,20})(?:消费|付款|支付|扣款|支出|元|\\s|$)");

    private static final String[] BANK_NAMES = new String[]{
            "招商银行", "工商银行", "建设银行", "农业银行", "中国银行", "交通银行",
            "邮储银行", "平安银行", "中信银行", "浦发银行", "民生银行", "光大银行",
            "兴业银行", "广发银行", "华夏银行", "北京银行", "上海银行", "江苏银行"
    };

    private NotificationBillParser() {
    }

    public static boolean isWeChatPackage(String pkg) {
        return PKG_WECHAT.equals(pkg);
    }

    public static boolean isAlipayPackage(String pkg) {
        return PKG_ALIPAY.equals(pkg);
    }

    public static boolean isBankOrUnionPayPackage(String pkg) {
        return pkg != null && BANK_PACKAGES.contains(pkg);
    }

    public static boolean isPackageAllowed(String pkg, boolean allowWeChat, boolean allowAlipay, boolean allowBank) {
        if (TextUtils.isEmpty(pkg)) {
            return false;
        }
        if (isWeChatPackage(pkg)) {
            return allowWeChat;
        }
        if (isAlipayPackage(pkg)) {
            return allowAlipay;
        }
        if (isBankOrUnionPayPackage(pkg)) {
            return allowBank;
        }
        return false;
    }

    /**
     * Pure parsing logic returning a lightweight ParsedNotification, or null if not a bill notification.
     */
    public static ParsedNotification parseRaw(String pkg, String title, String content) {
        if (pkg == null || pkg.isEmpty()) {
            return null;
        }
        String t = title != null ? title.trim() : "";
        String c = content != null ? content.trim() : "";
        String combined = (t + " " + c).trim();
        if (combined.length() < 4) {
            return null;
        }
        for (String noise : NOISE_KEYWORDS) {
            if (combined.contains(noise)) {
                return null;
            }
        }

        boolean isWeChat = isWeChatPackage(pkg);
        boolean isAlipay = isAlipayPackage(pkg);
        boolean isBank = isBankOrUnionPayPackage(pkg);
        if (!isWeChat && !isAlipay && !isBank) {
            return null;
        }

        if (isWeChat) {
            boolean trustedWeChatTitle = t.contains("微信支付")
                    || t.contains("微信收款")
                    || t.contains("服务通知")
                    || t.contains("微信红包")
                    || t.contains("微信转账");
            boolean explicitWeChatBillText = c.contains("微信支付收款")
                    || c.contains("微信支付付款")
                    || c.contains("微信支付凭证")
                    || c.contains("已支付")
                    || c.contains("支付成功")
                    || c.contains("付款成功")
                    || c.contains("收款到账")
                    || c.contains("收款成功")
                    || c.contains("已存入零钱")
                    || c.contains("你已收款")
                    || c.contains("扣费凭证")
                    || c.contains("免密支付");
            if (!trustedWeChatTitle && !explicitWeChatBillText) {
                return null;
            }
        } else {
            boolean hasBillVerb = combined.contains("支付") || combined.contains("付款")
                    || combined.contains("消费") || combined.contains("扣款")
                    || combined.contains("支出") || combined.contains("收款")
                    || combined.contains("收钱") || combined.contains("入账")
                    || combined.contains("到账") || combined.contains("退款")
                    || combined.contains("转账") || combined.contains("转入")
                    || combined.contains("转出") || combined.contains("还款");
            if (!hasBillVerb) {
                return null;
            }
        }

        double amount = extractAmount(c);
        if (amount <= 0.0d) {
            amount = extractAmount(combined);
        }
        if (amount <= 0.0d || amount > 9999999.0d) {
            return null;
        }

        int detailType = inferDetailType(combined);
        String account = inferAccount(pkg, combined);
        String shop = inferShop(combined, pkg, detailType);
        return new ParsedNotification(pkg, detailType, amount, account, shop, combined);
    }

    public static ParserModel toParserModel(ParsedNotification parsed) {
        if (parsed == null || parsed.amount <= 0.0d) {
            return null;
        }
        ParserModel pm = new ParserModel(parsed.pkg);
        pm.channel = "通知栏识别";
        DetailEntity entity;
        try {
            com.cxincx.jz.setting.auto.parser.a helper = new com.cxincx.jz.setting.auto.parser.a();
            entity = helper.b();
            helper.m(entity, String.format(Locale.US, "%.2f", parsed.amount));
        } catch (Throwable ignored) {
            entity = new DetailEntity();
            entity.from = 2;
            entity.amount = parsed.amount;
        }
        entity.detailType = parsed.detailType;
        entity.time = new Date();
        entity.remark = parsed.shop;
        pm.shop = parsed.shop;
        pm.account = parsed.account;
        try {
            com.cxincx.jz.setting.auto.billparser.e.s(entity);
        } catch (Throwable ignored) {
        }
        pm.entity = entity;
        return pm;
    }

    private static int inferDetailType(String text) {
        if (text.contains("零钱提现") || text.contains("零钱充值")
                || text.contains("信用卡还款") || text.contains("转入余额宝")
                || text.contains("转入零钱通")) {
            return 2;
        }
        if (text.contains("收款") || text.contains("收钱")
                || text.contains("收到") || text.contains("入账")
                || text.contains("到账") || text.contains("已存入零钱")
                || text.contains("退款") || text.contains("你已收款")) {
            return 1;
        }
        return 0;
    }

    private static String inferAccount(String pkg, String text) {
        if (text.contains("花呗")) {
            return "花呗";
        }
        if (text.contains("余额宝")) {
            return "余额宝";
        }
        if (text.contains("零钱通")) {
            return "零钱通";
        }
        for (String bank : BANK_NAMES) {
            if (text.contains(bank)) {
                return bank;
            }
        }
        if (isWeChatPackage(pkg)) {
            return "微信钱包";
        }
        if (isAlipayPackage(pkg)) {
            return "支付宝";
        }
        if (PKG_UNIONPAY.equals(pkg)) {
            return "云闪付";
        }
        return "银行卡";
    }

    private static String inferShop(String text, String pkg, int detailType) {
        Matcher m = PAT_SHOP_AT.matcher(text);
        if (m.find()) {
            String cand = m.group(1);
            if (cand != null) {
                cand = cand.trim();
                if (cand.length() >= 2
                        && !cand.contains("微信")
                        && !cand.contains("支付宝")
                        && !cand.contains("零钱")
                        && !cand.contains("人民币")) {
                    return cand;
                }
            }
        }
        if (isWeChatPackage(pkg)) {
            return detailType == 1 ? "微信收款" : "微信支付";
        }
        if (isAlipayPackage(pkg)) {
            return detailType == 1 ? "支付宝收款" : "支付宝支付";
        }
        if (PKG_UNIONPAY.equals(pkg)) {
            return detailType == 1 ? "云闪付收款" : "云闪付支付";
        }
        return detailType == 1 ? "银行入账" : "银行消费";
    }

    private static double extractAmount(String text) {
        if (text == null || text.isEmpty()) {
            return 0.0d;
        }
        Matcher m = PAT_AMT_MAIN.matcher(text);
        while (m.find()) {
            if (isPrecededByBalance(text, m.start())) {
                continue;
            }
            String num = m.group(1) != null ? m.group(1) : m.group(2);
            double v = parseNum(num);
            if (v > 0.0d) {
                return v;
            }
        }
        Matcher mk = PAT_AMT_KEY.matcher(text);
        while (mk.find()) {
            if (isPrecededByBalance(text, mk.start())) {
                continue;
            }
            double v = parseNum(mk.group(1));
            if (v > 0.0d) {
                return v;
            }
        }
        return 0.0d;
    }

    private static boolean isPrecededByBalance(String text, int startIdx) {
        int from = Math.max(0, startIdx - 12);
        String prefix = text.substring(from, startIdx);
        return PAT_BALANCE_PREFIX.matcher(prefix).find();
    }

    private static double parseNum(String raw) {
        if (raw == null) {
            return 0.0d;
        }
        try {
            return Double.parseDouble(raw.replace(",", "").trim());
        } catch (NumberFormatException ignored) {
            return 0.0d;
        }
    }

    public static final class ParsedNotification {
        public final String pkg;
        public final int detailType;
        public final double amount;
        public final String account;
        public final String shop;
        public final String rawText;

        public ParsedNotification(String pkg, int detailType, double amount, String account, String shop, String rawText) {
            this.pkg = pkg;
            this.detailType = detailType;
            this.amount = amount;
            this.account = account;
            this.shop = shop;
            this.rawText = rawText;
        }
    }
}
