package com.ledger.jz.setting.auto.service;

import com.ledger.jz.setting.auto.billparser.a;
import com.ledger.jz.setting.auto.billparser.e;
import com.ledger.jz.setting.auto.billparser.f;
import com.ledger.jz.setting.auto.billparser.i;
import android.accessibilityservice.AccessibilityService;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorSpace;
import android.graphics.Paint;
import android.graphics.Rect;
import android.hardware.HardwareBuffer;
import android.os.Build;
import android.provider.Settings;
import android.text.TextUtils;
import android.view.Display;
import android.view.accessibility.AccessibilityNodeInfo;
import com.ledger.jz.entity.AppConfigEntity;
import com.ledger.jz.entity.DetailEntity;
import com.ledger.jz.setting.auto.AutoWidget;
import com.ledger.jz.setting.auto.OcrSettingHelper;
import com.ledger.jz.setting.auto.parser.ParserModel;
import com.google.android.gms.tasks.Tasks;
import com.google.mlkit.vision.common.InputImage;
import com.google.mlkit.vision.text.Text;
import com.google.mlkit.vision.text.TextRecognition;
import com.google.mlkit.vision.text.TextRecognizer;
import com.google.mlkit.vision.text.chinese.ChineseTextRecognizerOptions;
import com.hjq.toast.Toaster;
import j7.c;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.reflect.w;

public final class OcrCaptureHelper {

    public static final String ACTION_OCR_CAPTURE = ((com.ledger.jz.BuildConfig.APPLICATION_ID + ".auto.action.OCR_CAPTURE"));
    private static final int MAX_OCR_WIDTH = 960;
    private static final AtomicBoolean sCapturing = new AtomicBoolean(false);
    private static final AtomicBoolean sWarmedUp = new AtomicBoolean(false);
    private static volatile TextRecognizer sRecognizer;

    private static final Pattern PAT_KEY_AMOUNT = Pattern.compile(
            "(?:实付款?|实付金额|合计|总计|应付|支付金额|付款金额|消费金额|交易金额|收款金额|金额|消费|扣款|入账|付款|支付)[:：\\s]*[¥￥+-]?\\s*(\\d{1,7}(?:\\.\\d{1,2})?)");
    private static final Pattern PAT_SYM_AMOUNT = Pattern.compile(
            "(?:[¥￥]|(?<![A-Za-z0-9])[+-])\\s*(\\d{1,7}(?:\\.\\d{1,2})?)|(\\d{1,7}(?:\\.\\d{1,2})?)\\s*元");
    private static final Pattern PAT_DEC_AMOUNT = Pattern.compile("(?<![\\d.])(\\d{1,7}\\.\\d{2})(?![\\d.])");
    private static final Pattern PAT_IGNORE_PREFIX = Pattern.compile("(?:余额|可用|优惠|立减|折扣|满减|满|原价|积分|红包|补贴|运费险)\\s*[¥￥+-]?\\s*$");
    private static final Pattern PAT_TIME_FULL = Pattern.compile("(20\\d{2}[-/年]\\d{1,2}[-/月]\\d{1,2}[日\\s]+\\d{1,2}:\\d{2}(?::\\d{2})?)");

    private static final String[] BANK_NAMES = new String[]{
            "招商银行", "工商银行", "建设银行", "农业银行", "中国银行", "交通银行",
            "邮储银行", "平安银行", "中信银行", "浦发银行", "民生银行", "光大银行",
            "兴业银行", "广发银行", "华夏银行", "北京银行", "上海银行", "江苏银行"
    };

    private OcrCaptureHelper() {
    }

    private static synchronized TextRecognizer getRecognizer() {
        if (sRecognizer == null) {
            sRecognizer = TextRecognition.getClient(new ChineseTextRecognizerOptions.Builder().build());
        }
        return sRecognizer;
    }

    public static void warmUp() {
        if (!sWarmedUp.compareAndSet(false, true)) {
            return;
        }
        com.ledger.jz.core.util.g.a(new Runnable() {
            @Override
            public void run() {
                try {
                    getRecognizer();
                } catch (Throwable ignored) {
                    sWarmedUp.set(false);
                }
            }
        });
    }

    public static void captureAndRecognize(final AutoService svc) {
        if (svc == null) {
            return;
        }
        if (Build.VERSION.SDK_INT < 30) {
            Toaster.show((CharSequence) "截屏识别需要 Android 11 及以上系统");
            return;
        }
        if (AutoWidget.sShowing) {
            Toaster.show((CharSequence) "请先关闭当前记账弹窗");
            return;
        }
        try {
            if (!Settings.canDrawOverlays(svc)) {
                Toaster.show((CharSequence) "请先开启悬浮窗权限");
                return;
            }
        } catch (Throwable ignored) {
        }
        if (!sCapturing.compareAndSet(false, true)) {
            return;
        }

        ExecutorService exec = svc.d;
        final boolean ownExec = (exec == null || exec.isShutdown());
        final ExecutorService worker = ownExec ? Executors.newSingleThreadExecutor() : exec;

        String detectedPkg = null;
        try {
            AccessibilityNodeInfo root = svc.getRootInActiveWindow();
            if (root != null) {
                CharSequence pn = root.getPackageName();
                if (pn != null) {
                    detectedPkg = pn.toString();
                }
                root.recycle();
            }
        } catch (Throwable ignored) {
        }
        final String fgPkg = detectedPkg;

        try {
            svc.takeScreenshot(Display.DEFAULT_DISPLAY, worker, new AccessibilityService.TakeScreenshotCallback() {
                @Override
                public void onSuccess(AccessibilityService.ScreenshotResult result) {
                    Bitmap ocrBmp = null;
                    try {
                        long t0 = System.currentTimeMillis();
                        Toaster.show((CharSequence) "正在识别截屏...");
                        boolean filterStatus = true;
                        try {
                            filterStatus = AppConfigEntity.a(OcrSettingHelper.KEY_OCR_FILTER_STATUS_BAR, true);
                        } catch (Throwable ignored) {
                        }
                        HardwareBuffer hb = result.getHardwareBuffer();
                        ColorSpace cs = result.getColorSpace();
                        if (hb != null) {
                            Bitmap fullSoft = null;
                            try {
                                Bitmap wrapped = Bitmap.wrapHardwareBuffer(hb, cs);
                                if (wrapped != null) {
                                    fullSoft = wrapped.copy(Bitmap.Config.ARGB_8888, false);
                                    wrapped.recycle();
                                }
                            } finally {
                                hb.close();
                            }
                            if (fullSoft != null) {
                                ocrBmp = cropAndDownscale(fullSoft, filterStatus);
                                if (ocrBmp != fullSoft && !fullSoft.isRecycled()) {
                                    fullSoft.recycle();
                                }
                            }
                        }
                        if (ocrBmp == null) {
                            Toaster.show((CharSequence) "当前页面受安全保护，无法截屏");
                            return;
                        }
                        Text textResult = Tasks.await(
                                getRecognizer().process(InputImage.fromBitmap(ocrBmp, 0)),
                                10L,
                                TimeUnit.SECONDS);
                        long tOcr = System.currentTimeMillis() - t0;
                        List<String> lines = extractSortedLines(textResult);
                        if (lines.isEmpty()) {
                            Toaster.show((CharSequence) "截屏未识别到文字");
                            return;
                        }
                        String joined = TextUtils.join(" | ", lines);
                        c.a("[ocr] pkg=" + fgPkg + " ocrMs=" + tOcr + " lines(" + lines.size() + "): " + joined);

                        ParserModel pm = parseOcrLines(fgPkg, lines, joined);
                        if (pm == null || pm.entity == null || pm.entity.amount <= 0.0d) {
                            Toaster.show((CharSequence) "未能从截屏中识别出账单金额");
                            return;
                        }
                        if (TextUtils.isEmpty(pm.channel) || "ocr".equalsIgnoreCase(pm.channel)) {
                            pm.channel = "截屏识别";
                        }
                        final ParserModel finalPm = pm;
                        final String finalJoined = joined;
                        AutoWidget.sShowing = true;
                        com.ledger.jz.core.util.i.t(new Runnable() {
                            @Override
                            public void run() {
                                try {
                                    new AutoWidget(com.ledger.jz.utils.a.g(svc), finalPm, 0L, 0, "ocr", finalJoined).show();
                                } catch (Throwable t) {
                                    AutoWidget.sShowing = false;
                                    w.H(t instanceof Exception ? (Exception) t : new RuntimeException(t));
                                    Toaster.show((CharSequence) ("弹出记账窗口失败: " + t.getMessage()));
                                }
                            }
                        });
                    } catch (Throwable t) {
                        w.H(t instanceof Exception ? (Exception) t : new RuntimeException(t));
                        Toaster.show((CharSequence) "截屏识别异常，请重试");
                    } finally {
                        if (ocrBmp != null && !ocrBmp.isRecycled()) {
                            ocrBmp.recycle();
                        }
                        sCapturing.set(false);
                        if (ownExec) {
                            worker.shutdown();
                        }
                    }
                }

                @Override
                public void onFailure(int errorCode) {
                    sCapturing.set(false);
                    if (ownExec) {
                        worker.shutdown();
                    }
                    c.a("[ocr] takeScreenshot failed code=" + errorCode);
                    if (errorCode == 2) {
                        Toaster.show((CharSequence) "截屏权限未生效，请重新开关一次「自动记账」无障碍服务");
                    } else if (errorCode == 3) {
                        Toaster.show((CharSequence) "截屏过于频繁，请稍后再试");
                    } else if (errorCode == 4 || errorCode == 5) {
                        Toaster.show((CharSequence) "当前页面受安全保护，无法截屏");
                    } else {
                        Toaster.show((CharSequence) ("截屏失败 (错误码 " + errorCode + ")"));
                    }
                }
            });
        } catch (Throwable t) {
            sCapturing.set(false);
            if (ownExec) {
                worker.shutdown();
            }
            w.H(t instanceof Exception ? (Exception) t : new RuntimeException(t));
            Toaster.show((CharSequence) "发起截屏失败，请检查无障碍服务");
        }
    }

    private static Bitmap cropAndDownscale(Bitmap src, boolean filterStatusBar) {
        int srcW = src.getWidth();
        int srcH = src.getHeight();
        int top = filterStatusBar ? (int) (srcH * 0.035f) : 0;
        int bottom = filterStatusBar ? (int) (srcH * 0.97f) : srcH;
        int cropH = bottom - top;
        if (cropH <= 100) {
            top = 0;
            cropH = srcH;
        }
        int dstW = srcW > MAX_OCR_WIDTH ? MAX_OCR_WIDTH : srcW;
        int dstH = Math.max(1, Math.round(cropH * ((float) dstW / (float) srcW)));
        if (top == 0 && cropH == srcH && dstW == srcW) {
            return src;
        }
        Bitmap out = Bitmap.createBitmap(dstW, dstH, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(out);
        Paint paint = new Paint(Paint.FILTER_BITMAP_FLAG);
        canvas.drawBitmap(src, new Rect(0, top, srcW, top + cropH), new Rect(0, 0, dstW, dstH), paint);
        return out;
    }

    private static List<String> extractSortedLines(Text textResult) {
        ArrayList<Text.Line> rawLines = new ArrayList<>();
        if (textResult != null) {
            for (Text.TextBlock block : textResult.getTextBlocks()) {
                for (Text.Line line : block.getLines()) {
                    String s = line.getText();
                    if (s == null || s.trim().isEmpty()) {
                        continue;
                    }
                    rawLines.add(line);
                }
            }
        }
        Collections.sort(rawLines, new Comparator<Text.Line>() {
            @Override
            public int compare(Text.Line a, Text.Line b) {
                Rect ra = a.getBoundingBox();
                Rect rb = b.getBoundingBox();
                if (ra == null && rb == null) return 0;
                if (ra == null) return 1;
                if (rb == null) return -1;
                if (Math.abs(ra.top - rb.top) > 14) {
                    return Integer.compare(ra.top, rb.top);
                }
                return Integer.compare(ra.left, rb.left);
            }
        });
        ArrayList<String> out = new ArrayList<>(rawLines.size());
        for (Text.Line line : rawLines) {
            String t = line.getText().trim();
            if (!t.isEmpty()) {
                out.add(t);
            }
        }
        return out;
    }

    private static ParserModel parseOcrLines(String fgPkg, List<String> lines, String joined) {
        int mode = OcrSettingHelper.MODE_LOCAL_FIRST;
        boolean aiEnabled = false;
        try {
            mode = OcrSettingHelper.getOcrMode();
            aiEnabled = AppConfigEntity.a("ai_auto_enable", false);
        } catch (Throwable ignored) {
        }

        if (mode == OcrSettingHelper.MODE_AI_FIRST && aiEnabled) {
            ParserModel aiPm = tryAiParse(joined);
            if (aiPm != null) {
                return aiPm;
            }
            ParserModel nativePm = tryNativeCardParsers(fgPkg, lines, joined);
            if (nativePm != null) {
                return nativePm;
            }
            return parseFallbackOcrText(lines, joined);
        }

        // MODE_LOCAL_FIRST or MODE_LOCAL_ONLY:
        // Step 1: Run the app's exact native card-recognition keyword parsers (WeChat/Alipay/Meituan/JD/UnionPay/PDD/Douyin) in <5ms!
        ParserModel nativePm = tryNativeCardParsers(fgPkg, lines, joined);
        if (nativePm != null && nativePm.entity != null && nativePm.entity.amount > 0.0d) {
            c.a("[ocr] matched native card parser: " + nativePm.channel + " amt=" + nativePm.entity.amount);
            return nativePm;
        }
        // Step 2: Universal local keyword parser (<2ms)
        ParserModel localPm = parseFallbackOcrText(lines, joined);
        if (localPm != null && localPm.entity != null && localPm.entity.amount > 0.0d) {
            return localPm;
        }
        // Step 3: AI fallback only if local failed & AI enabled
        if (mode == OcrSettingHelper.MODE_LOCAL_FIRST && aiEnabled) {
            return tryAiParse(joined);
        }
        return null;
    }

    private static final String[] NATIVE_KEY_LABELS = new String[]{
            "当前状态", "支付时间", "转账时间", "收款时间", "交易时间", "创建时间", "下单时间",
            "支付方式", "付款方式", "收款方式", "交易方式",
            "商户全称", "商户名称", "收款方全称", "收款方", "商家名称", "商品说明", "商品", "收款方备注", "转账说明",
            "交易单号", "商户单号", "订单号", "订单编号", "卡号", "交易类别", "订单金额", "实付款", "实付金额", "优惠"
    };

    public static ArrayList<String> expandKeywordPairs(List<String> lines) {
        ArrayList<String> out = new ArrayList<>(lines != null ? lines.size() + 8 : 8);
        if (lines == null) return out;
        for (String raw : lines) {
            if (raw == null) continue;
            String s = raw.trim();
            if (s.isEmpty()) continue;
            boolean splitDone = false;
            for (String label : NATIVE_KEY_LABELS) {
                if (s.startsWith(label) && s.length() > label.length()) {
                    String rest = s.substring(label.length()).replaceAll("^[:：\\s]+", "").trim();
                    if (!rest.isEmpty()) {
                        out.add(label);
                        out.add(rest);
                        splitDone = true;
                        break;
                    }
                }
            }
            if (!splitDone) {
                out.add(s);
            }
        }
        return out;
    }

    private static boolean isValidPm(ParserModel pm) {
        return pm != null && pm.entity != null && pm.entity.amount > 0.0d && pm.entity.amount <= 9999999.0d;
    }

    private static ParserModel tryNativeCardParsers(String fgPkg, List<String> lines, String joined) {
        ArrayList<String> list = expandKeywordPairs(lines);
        if (list.size() < 3) {
            return null;
        }
        boolean isWeChat = "com.tencent.mm".equals(fgPkg) || (joined != null && (joined.contains("微信支付") || joined.contains("零钱") || joined.contains("当前状态") || joined.contains("商户全称")));
        boolean isAlipay = "com.eg.android.AlipayGphone".equals(fgPkg) || (joined != null && (joined.contains("支付宝") || joined.contains("花呗") || joined.contains("余额宝") || joined.contains("付款方式")));
        boolean isUnionPay = "com.unionpay".equals(fgPkg) || (joined != null && (joined.contains("云闪付") || joined.contains("银联")));
        boolean isMeituan = (fgPkg != null && (fgPkg.contains("meituan") || fgPkg.contains("dianping"))) || (joined != null && joined.contains("美团"));
        boolean isJd = (fgPkg != null && (fgPkg.contains("jingdong") || fgPkg.contains("jd."))) || (joined != null && joined.contains("京东"));
        boolean isPdd = "com.xunmeng.pinduoduo".equals(fgPkg) || (joined != null && joined.contains("拼多多"));
        boolean isDouyin = (fgPkg != null && fgPkg.startsWith("com.ss.android.ugc")) || (joined != null && joined.contains("抖音"));
        boolean isDcep = "cn.gov.pbc.dcep".equals(fgPkg) || (joined != null && joined.contains("数字人民币"));

        try {
            if (isWeChat) {
                ParserModel pm = new i().D(list, 0);
                if (isValidPm(pm)) return pm;
                pm = new i().D(list, 1);
                if (isValidPm(pm)) return pm;
                pm = new i().D(list, 4);
                if (isValidPm(pm)) return pm;
            }
            if (isAlipay) {
                ParserModel pm = new a().E(list, 0);
                if (isValidPm(pm)) return pm;
                pm = new a().E(list, 2);
                if (isValidPm(pm)) return pm;
            }
            if (isUnionPay) {
                ParserModel pm = new f(6).M(list, 0);
                if (isValidPm(pm)) return pm;
                pm = new f(6).M(list, 1);
                if (isValidPm(pm)) return pm;
            }
            if (isMeituan) {
                ParserModel pm = new f(1).M(list, 0);
                if (isValidPm(pm)) return pm;
                pm = new f(1).M(list, 1);
                if (isValidPm(pm)) return pm;
            }
            if (isJd) {
                ParserModel pm = new f(2).M(list, 0);
                if (isValidPm(pm)) return pm;
            }
            if (isPdd) {
                ParserModel pm = new f(0).M(list, 0);
                if (isValidPm(pm)) return pm;
                pm = new f(0).M(list, 1);
                if (isValidPm(pm)) return pm;
            }
            if (isDouyin) {
                ParserModel pm = new f(4).M(list, 0);
                if (isValidPm(pm)) return pm;
                pm = new f(4).M(list, 1);
                if (isValidPm(pm)) return pm;
            }
            if (isDcep) {
                ParserModel pm = new f(3).M(list, 0);
                if (isValidPm(pm)) return pm;
            }
        } catch (Throwable t) {
            c.a("[ocr] native parser err: " + t.getMessage());
        }
        return null;
    }

    private static ParserModel tryAiParse(String joined) {
        try {
            ParserModel aiPm = new com.ledger.jz.setting.auto.parser.a().v(-1L, "ocr\n" + joined);
            if (aiPm != null && aiPm.entity != null && aiPm.entity.amount > 0.0d) {
                return aiPm;
            }
        } catch (Throwable t) {
            w.H(t instanceof Exception ? (Exception) t : new RuntimeException(t));
        }
        return null;
    }

    public static ParserModel parseFallbackOcrText(List<String> lines, String joined) {
        return parseUniversalText(lines, null, joined);
    }

    public static ParserModel parseUniversalText(List<String> rawLines, String pkg, String joined) {
        if (rawLines == null || rawLines.isEmpty()) {
            return null;
        }
        List<String> lines = mergeSplitCurrencyTokens(rawLines);
        String text = joined != null ? joined : TextUtils.join(" | ", lines);
        double amount = extractBestAmount(lines, text);
        if (amount <= 0.0d) {
            return null;
        }

        int detailType = 0;
        if (text.contains("转账到") || text.contains("转入余额宝") || text.contains("信用卡还款") || text.contains("零钱提现") || text.contains("零钱充值")) {
            detailType = 2;
        } else if (text.contains("你已收款") || text.contains("已收款") || text.contains("收款成功") || text.contains("收款金额")
                || text.contains("入账") || text.contains("到账") || text.contains("资金已存入") || text.contains("资金将存入")
                || text.contains("转入") || text.contains("退款成功") || text.contains("已退款")
                || Pattern.compile("(?<![A-Za-z0-9])\\+\\s*" + Pattern.quote(String.format(Locale.US, "%.2f", amount))).matcher(text).find()) {
            detailType = 1;
        }

        String account = extractAccount(text);
        if (TextUtils.isEmpty(account)) {
            if ("com.tencent.mm".equals(pkg)) {
                account = "微信钱包";
            } else if ("com.eg.android.AlipayGphone".equals(pkg)) {
                account = "支付宝";
            }
        }
        String shop = extractShop(lines);
        Date parsedTime = extractTime(text);

        ParserModel pm = new ParserModel(pkg);
        if (TextUtils.isEmpty(pm.channel)) {
            pm.channel = "截屏识别";
        }
        DetailEntity entity;
        try {
            com.ledger.jz.setting.auto.billparser.a helper = new com.ledger.jz.setting.auto.billparser.a();
            entity = helper.b();
            helper.m(entity, String.format(Locale.US, "%.2f", amount));
        } catch (Throwable ignored) {
            entity = new DetailEntity();
            entity.from = 2;
            entity.amount = amount;
        }
        entity.detailType = detailType;
        entity.time = parsedTime != null ? parsedTime : new Date();
        if (!TextUtils.isEmpty(shop)) {
            pm.shop = shop;
            entity.remark = shop;
        } else if (detailType == 1 && "com.tencent.mm".equals(pkg)) {
            pm.shop = "微信收款";
            entity.remark = "微信收款";
        } else {
            entity.remark = pm.channel;
        }
        if (!TextUtils.isEmpty(account)) {
            pm.account = account;
        }
        try {
            e.s(entity);
        } catch (Throwable ignored) {
        }
        pm.entity = entity;
        return pm;
    }

    private static List<String> mergeSplitCurrencyTokens(List<String> rawLines) {
        ArrayList<String> out = new ArrayList<>(rawLines.size());
        int n = rawLines.size();
        for (int i = 0; i < n; i++) {
            String cur = rawLines.get(i);
            if (cur == null) continue;
            String s = cur.trim();
            if (s.isEmpty()) continue;
            if ((s.equals("¥") || s.equals("￥") || s.equals("+") || s.equals("-")
                    || s.equals("-¥") || s.equals("+¥") || s.equals("-￥") || s.equals("+￥"))
                    && i + 1 < n && rawLines.get(i + 1) != null) {
                String nxt = rawLines.get(i + 1).trim();
                if (nxt.matches("^\\d{1,7}(?:\\.\\d{1,2})?元?$")) {
                    out.add(s + nxt);
                    i++;
                    continue;
                }
            }
            out.add(s.replaceAll("([¥￥])\\s+(\\d)", "$1$2"));
        }
        return out;
    }

    private static Date extractTime(String text) {
        if (TextUtils.isEmpty(text)) return null;
        Matcher m = PAT_TIME_FULL.matcher(text);
        if (m.find()) {
            String norm = m.group(1).replace("年", "-").replace("月", "-").replace("日", " ").replace("/", "-").replaceAll("\\s+", " ").trim();
            try {
                return new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.US).parse(norm);
            } catch (Exception ignored) {
                try {
                    return new SimpleDateFormat("yyyy-MM-dd HH:mm", Locale.US).parse(norm);
                } catch (Exception ignored2) {
                }
            }
        }
        return null;
    }

    private static double extractBestAmount(List<String> lines, String joined) {
        Matcher m1 = PAT_KEY_AMOUNT.matcher(joined);
        while (m1.find()) {
            double v = safeParseAmount(m1.group(1));
            if (v > 0.0d) {
                return v;
            }
        }
        for (String line : lines) {
            if (isDiscountOrBalanceLine(line)) {
                continue;
            }
            Matcher m2 = PAT_SYM_AMOUNT.matcher(line);
            while (m2.find()) {
                String prefix = line.substring(0, m2.start());
                if (PAT_IGNORE_PREFIX.matcher(prefix).find()) {
                    continue;
                }
                String num = m2.group(1) != null ? m2.group(1) : m2.group(2);
                double v = safeParseAmount(num);
                if (v > 0.0d) {
                    return v;
                }
            }
        }
        for (String line : lines) {
            if (isDiscountOrBalanceLine(line)) {
                continue;
            }
            Matcher m3 = PAT_DEC_AMOUNT.matcher(line);
            while (m3.find()) {
                String prefix = line.substring(0, m3.start());
                if (PAT_IGNORE_PREFIX.matcher(prefix).find()) {
                    continue;
                }
                double v = safeParseAmount(m3.group(1));
                if (v > 0.0d) {
                    return v;
                }
            }
        }
        return 0.0d;
    }

    private static boolean isDiscountOrBalanceLine(String line) {
        if (line == null) return true;
        return line.contains("余额") || line.contains("优惠") || line.contains("立减")
                || line.contains("折扣") || line.contains("原价") || line.contains("红包");
    }

    private static double safeParseAmount(String s) {
        if (TextUtils.isEmpty(s)) return 0.0d;
        try {
            double v = Double.parseDouble(s.trim());
            if (v > 0.0d && v <= 9999999.0d) {
                return v;
            }
        } catch (Exception ignored) {
        }
        return 0.0d;
    }

    private static String extractAccount(String text) {
        if (text == null) return null;
        if (text.contains("存入零钱") && !text.contains("存入零钱通")) {
            return "微信钱包";
        }
        String cleaned = text.replaceAll("零钱通[^|]*?(?:年化|能赚又能花)[^|]*", "")
                .replace("转入零钱通，能赚又能花", "");
        for (String bank : BANK_NAMES) {
            if (cleaned.contains(bank)) {
                return bank;
            }
        }
        if (cleaned.contains("花呗")) return "花呗";
        if (cleaned.contains("余额宝")) return "余额宝";
        if (cleaned.contains("零钱通")) return "零钱通";
        if (cleaned.contains("微信支付") || cleaned.contains("微信零钱") || cleaned.contains("零钱")) return "微信钱包";
        if (cleaned.contains("支付宝")) return "支付宝";
        if (cleaned.contains("云闪付")) return "云闪付";
        return null;
    }

    private static String extractShop(List<String> lines) {
        String[] labelPrefixes = new String[]{"商户全称", "收款方", "商家名称", "商品说明", "商户", "商家", "门店", "对方账户", "商品"};
        for (int i = 0; i < lines.size(); i++) {
            String line = lines.get(i);
            for (String label : labelPrefixes) {
                if (line.startsWith(label)) {
                    String rest = line.substring(label.length()).replaceAll("^[:：\\s]+", "").trim();
                    if (!rest.isEmpty() && rest.length() <= 40) {
                        return rest;
                    }
                    if (i + 1 < lines.size()) {
                        String next = lines.get(i + 1).trim();
                        if (!next.isEmpty() && next.length() <= 40 && !next.matches("^[¥￥+-]?\\d+(\\.\\d{1,2})?$")) {
                            return next;
                        }
                    }
                }
            }
        }
        for (String line : lines) {
            if (line.length() < 2 || line.length() > 30) continue;
            if (line.contains("支付成功") || line.contains("付款成功") || line.contains("账单详情")
                    || line.contains("交易成功") || line.contains("完成") || line.contains("全部账单")
                    || line.contains("当前状态") || line.contains("支付方式") || line.contains("支付时间")
                    || line.contains("交易单号") || line.contains("订单号") || line.contains("余额")
                    || line.contains("你已收款") || line.contains("转账时间") || line.contains("收款时间")
                    || line.contains("零钱通") || line.contains("能赚又能花")) {
                continue;
            }
            if (line.matches(".*[\\u4e00-\\u9fa5].*") && !line.matches(".*[¥￥]\\s*\\d+.*") && !line.matches("^\\d{4}[-/年].*")) {
                return line;
            }
        }
        return null;
    }
}
