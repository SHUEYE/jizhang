package com.cxincx.jz.setting.auto.accessibility;

import com.cxincx.jz.setting.auto.billparser.h;
import com.cxincx.jz.setting.auto.billparser.i;
import android.text.TextUtils;
import android.view.accessibility.AccessibilityNodeInfo;
import com.cxincx.jz.entity.AppConfigEntity;
import com.cxincx.jz.setting.auto.AutoWidget;
import com.cxincx.jz.setting.auto.parser.ParserModel;
import com.cxincx.jz.setting.auto.service.AutoService;
import com.yalantis.ucrop.view.CropImageView;
import java.util.ArrayList;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.regex.Pattern;
import kotlin.reflect.w;

/* JADX INFO: loaded from: classes3.dex */
public final class c implements Runnable {

    private static final ExecutorService sAiExecutor = Executors.newSingleThreadExecutor();
    private static final AtomicBoolean sAiRunning = new AtomicBoolean(false);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean f249a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ AccessibilityNodeInfo f250b;
    public final /* synthetic */ String c;
    public final /* synthetic */ int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f251e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ AutoService f252f;

    public c(AutoService autoService, boolean z4, AccessibilityNodeInfo accessibilityNodeInfo, String str, int i10, String str2) {
        this.f252f = autoService;
        this.f249a = z4;
        this.f250b = accessibilityNodeInfo;
        this.c = str;
        this.d = i10;
        this.f251e = str2;
    }

    /* JADX WARN: Code duplicated, block: B:202:0x0590 A[Catch: all -> 0x001f, TryCatch #0 {all -> 0x001f, blocks: (B:7:0x0018, B:9:0x001c, B:15:0x0032, B:17:0x0038, B:19:0x0042, B:21:0x004a, B:23:0x0062, B:27:0x0082, B:30:0x008a, B:32:0x00b5, B:33:0x00d8, B:35:0x00de, B:37:0x00e4, B:39:0x00f0, B:40:0x00fa, B:42:0x0104, B:44:0x0113, B:46:0x0125, B:48:0x012b, B:50:0x0135, B:52:0x013d, B:54:0x0155, B:56:0x0170, B:58:0x0176, B:59:0x0199, B:62:0x01a1, B:64:0x01b1, B:133:0x0477, B:135:0x0481, B:137:0x0487, B:139:0x0491, B:140:0x04b1, B:142:0x04b7, B:144:0x04bd, B:146:0x04c5, B:148:0x04cd, B:150:0x04d5, B:152:0x04e0, B:154:0x04e8, B:159:0x04f4, B:163:0x0500, B:165:0x0508, B:167:0x050e, B:173:0x051c, B:175:0x0524, B:182:0x0534, B:184:0x053c, B:189:0x0547, B:191:0x054f, B:195:0x055a, B:199:0x0568, B:201:0x056e, B:202:0x0590, B:204:0x0596, B:206:0x059d, B:207:0x05be, B:209:0x05c6, B:212:0x05ce, B:214:0x05d4, B:215:0x05d8, B:217:0x05e0, B:219:0x05e8, B:223:0x05f3, B:225:0x05fd, B:227:0x0606, B:229:0x060f, B:231:0x0619, B:233:0x0622, B:235:0x062c, B:237:0x0636, B:239:0x0640, B:241:0x064a, B:243:0x0654, B:245:0x065e, B:247:0x0668, B:249:0x0672, B:252:0x067d, B:254:0x0686, B:256:0x068e, B:258:0x0694, B:260:0x069c, B:262:0x06a4, B:264:0x06ac, B:266:0x06b4, B:268:0x06bc, B:272:0x06c7, B:275:0x06d2, B:277:0x06da, B:280:0x06e3, B:282:0x06f1, B:284:0x06f7, B:287:0x0700, B:289:0x0708, B:291:0x070e, B:296:0x071b, B:298:0x0723, B:300:0x072c, B:306:0x073a, B:308:0x0742, B:310:0x074a, B:312:0x0752, B:323:0x0773, B:329:0x0783, B:409:0x092b, B:413:0x093d, B:415:0x0950, B:417:0x0956, B:419:0x095a, B:421:0x0960, B:423:0x0964, B:425:0x096a, B:427:0x0972, B:435:0x0983, B:437:0x098b, B:439:0x0991, B:441:0x0997, B:448:0x09ca, B:442:0x09b8, B:444:0x09bc, B:446:0x09c4, B:450:0x09da, B:338:0x07ab, B:341:0x07b9, B:344:0x07c7, B:347:0x07d6, B:350:0x07e6, B:353:0x07f6, B:356:0x0805, B:359:0x0814, B:362:0x0824, B:365:0x0835, B:368:0x0846, B:371:0x0857, B:373:0x085d, B:376:0x087e, B:377:0x0890, B:379:0x0898, B:380:0x089f, B:383:0x08a9, B:385:0x08b7, B:387:0x08c0, B:389:0x08ce, B:390:0x08da, B:392:0x08e8, B:394:0x08f6, B:399:0x0903, B:401:0x090e, B:403:0x0916, B:404:0x091c, B:406:0x0923, B:317:0x075f, B:319:0x0768, B:65:0x01cd, B:67:0x01d5, B:68:0x01f1, B:70:0x01f9, B:71:0x0211, B:73:0x0219, B:75:0x0221, B:76:0x0239, B:78:0x0243, B:79:0x025b, B:81:0x0263, B:82:0x027b, B:84:0x0283, B:85:0x0292, B:87:0x029c, B:88:0x02b4, B:90:0x02bc, B:91:0x02d4, B:93:0x02de, B:94:0x02f7, B:96:0x02ff, B:97:0x0318, B:99:0x0320, B:100:0x0339, B:102:0x0341, B:103:0x035b, B:105:0x0365, B:106:0x037f, B:108:0x0387, B:109:0x03a1, B:111:0x03a9, B:112:0x03c3, B:114:0x03cb, B:115:0x03e5, B:117:0x03ed, B:118:0x0406, B:120:0x040e, B:121:0x0427, B:123:0x042f, B:125:0x0439, B:127:0x043f, B:129:0x0447, B:130:0x0460, B:132:0x046a, B:12:0x0022), top: B:456:0x0018 }] */
    /* JADX WARN: Code duplicated, block: B:274:0x06d0  */
    /* JADX WARN: Code duplicated, block: B:315:0x075b  */
    private ParserModel tryAiParse(ArrayList arrayList, String pkg, String strG) {
        if (arrayList == null || arrayList.size() < 4 || AutoWidget.sShowing) {
            return null;
        }
        // Never re-call AI for the same page signature (even if previous AI attempt failed or was dismissed)
        if (!TextUtils.isEmpty(strG)) {
            if (AutoService.f2067u != null && AutoService.f(this.f252f, AutoService.f2067u, strG)) {
                return null;
            }
            if (AutoService.sLastAiAttemptSig != null && AutoService.f(this.f252f, AutoService.sLastAiAttemptSig, strG)) {
                return null;
            }
        }
        // Exclude list/stats/non-bill pages
        if (k0.a.w("筛选", arrayList) || k0.a.w("统计", arrayList) || k0.a.w("月账单", arrayList)
                || k0.a.w("零钱通明细", arrayList) || k0.a.w("添加照片", arrayList)
                || (k0.a.w("账单", arrayList) && k0.a.w("常见问题", arrayList))) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        int limit = Math.min(arrayList.size(), 90);
        for (int idx = 0; idx < limit; idx++) {
            Object item = arrayList.get(idx);
            if (item != null) {
                String s = item.toString().trim();
                if (!s.isEmpty()) {
                    if (sb.length() > 0) {
                        sb.append(" | ");
                    }
                    sb.append(s);
                }
            }
        }
        if (i.C(pkg) && !TextUtils.isEmpty(this.f252f.f2074j)) {
            sb.append(" | [支付前付款方式]: ").append(this.f252f.f2074j);
        } else if ("com.eg.android.AlipayGphone".equals(pkg) && !TextUtils.isEmpty(this.f252f.f2075k)) {
            sb.append(" | [支付前付款方式]: ").append(this.f252f.f2075k);
        }
        AutoService.sLastAiAttemptSig = strG;
        try {
            return new com.cxincx.jz.setting.auto.parser.a().v(-1L, pkg + "\n" + sb.toString());
        } catch (Exception t) {
            w.H(t);
            return null;
        }
    }

    private static boolean isWeChatChatScreen(ArrayList arrayList) {
        if (arrayList == null) {
            return false;
        }
        return k0.a.w("切换到按住说话", arrayList)
                || k0.a.w("按住 说话", arrayList)
                || k0.a.w("切换到键盘", arrayList)
                || k0.a.q("更多功能按钮", arrayList)
                || k0.a.w("聊天信息", arrayList)
                || (k0.a.w("表情", arrayList) && k0.a.w("微信转账", arrayList));
    }

    private static boolean hasReceiptDetailMarker(ArrayList arrayList) {
        return k0.a.q("收款时间", arrayList)
                || k0.a.q("转账时间", arrayList)
                || k0.a.q("零钱余额", arrayList)
                || k0.a.q("账单详情", arrayList)
                || k0.a.q("资金已存入", arrayList)
                || k0.a.q("资金将存入", arrayList);
    }

    private boolean isStrictAiFallbackScene(String pkg, ArrayList arrayList) {
        if (arrayList == null || arrayList.size() < 4) {
            return false;
        }
        if (isWeChatChatScreen(arrayList)) {
            return false;
        }
        if (k0.a.w("筛选", arrayList) || k0.a.w("统计", arrayList) || k0.a.w("月账单", arrayList)
                || k0.a.w("零钱通明细", arrayList) || k0.a.w("添加照片", arrayList)
                || k0.a.w("待支付", arrayList) || k0.a.w("确认付款", arrayList)
                || k0.a.w("请输入支付密码", arrayList) || k0.a.w("使用密码", arrayList)
                || k0.a.w("使用指纹", arrayList) || k0.a.w("立即支付", arrayList)
                || (k0.a.w("账单", arrayList) && k0.a.w("常见问题", arrayList))) {
            return false;
        }
        boolean isPayDone = k0.a.w("支付成功", arrayList) || k0.a.w("付款成功", arrayList)
                || k0.a.w("交易成功", arrayList) || k0.a.w("收款成功", arrayList)
                || k0.a.w("转账成功", arrayList) || k0.a.w("还款成功", arrayList)
                || k0.a.w("退款成功", arrayList) || k0.a.w("充值成功", arrayList)
                || k0.a.w("到账成功", arrayList) || k0.a.w("自动扣款成功", arrayList)
                || k0.a.w("代付成功", arrayList) || k0.a.q("付款成功", arrayList)
                || k0.a.q("支付成功", arrayList) || k0.a.q("你已收款", arrayList)
                || (k0.a.w("已收款", arrayList) && hasReceiptDetailMarker(arrayList))
                || k0.a.w("资金待入账", arrayList);
        boolean isSingleDetail = k0.a.q("单号", arrayList)
                || k0.a.w("账单详情", arrayList) || k0.a.w("收款详情", arrayList)
                || (k0.a.w("当前状态", arrayList) && k0.a.w("支付时间", arrayList));
        if (!isPayDone && !isSingleDetail) {
            return false;
        }
        Pattern amtPat = Pattern.compile("^[¥￥+-]?\\s*\\d+\\.\\d{2}元?$");
        int amtItems = 0;
        int limit = Math.min(arrayList.size(), 90);
        for (int idx = 0; idx < limit; idx++) {
            Object item = arrayList.get(idx);
            if (item != null && amtPat.matcher(item.toString().trim()).matches()) {
                amtItems++;
            }
        }
        return amtItems < 4 || k0.a.q("单号", arrayList);
    }

    public final void run() {
        ArrayList arrayList;
        char c;
        boolean z4;
        ParserModel parserModel;
        boolean z7;
        ParserModel parserModelU;
        int iIndexOf;
        int i10 = 0;
        if (AutoService.f2065s || !com.cxincx.jz.core.state.d.w() || AutoWidget.sShowing) {
            w.K("pause or widget showing return");
            return;
        }
        try {
            AccessibilityNodeInfo rootInActiveWindow = this.f252f.getRootInActiveWindow();
            if (rootInActiveWindow == null && this.f249a) {
                rootInActiveWindow = this.f250b;
            }
            if (rootInActiveWindow != null) {
                String string = rootInActiveWindow.getPackageName() != null ? rootInActiveWindow.getPackageName().toString() : "";
                if (!TextUtils.equals(string, this.c)) {
                    w.x("package changed,return. cur pkg:" + string + ",init pkg:" + this.c);
                    rootInActiveWindow.recycle();
                    if (this.f249a && this.f250b != null && this.f250b != rootInActiveWindow) {
                        this.f250b.recycle();
                    }
                    return;
                }
                AutoService autoService = this.f252f;
                autoService.f2080p = 0;
                autoService.f2081q = new ArrayList();
                autoService.k(rootInActiveWindow);
                arrayList = autoService.f2081q;
                this.f252f.f2081q = null;
                boolean usedSourceAsPrimary = (rootInActiveWindow == this.f250b);
                rootInActiveWindow.recycle();
                if (this.f249a && !usedSourceAsPrimary && this.f250b != null) {
                    try {
                        String srcPkg = this.f250b.getPackageName() != null ? this.f250b.getPackageName().toString() : "";
                        if (TextUtils.equals(srcPkg, this.c) && (arrayList == null || arrayList.size() < 4)) {
                            autoService.f2080p = 0;
                            autoService.f2081q = new ArrayList();
                            autoService.k(this.f250b);
                            if (autoService.f2081q != null && autoService.f2081q.size() > (arrayList == null ? 0 : arrayList.size())) {
                                arrayList = autoService.f2081q;
                            }
                            this.f252f.f2081q = null;
                        }
                    } finally {
                        this.f250b.recycle();
                    }
                }
                if (com.cxincx.jz.setting.auto.billparser.e.g(arrayList)) {
                    return;
                }
                if (!AutoWidget.sShowing && arrayList != null && arrayList.size() >= 3) {
                    boolean leftToListOrChat = isWeChatChatScreen(arrayList)
                            || k0.a.w("筛选", arrayList)
                            || k0.a.w("月账单", arrayList)
                            || k0.a.w("零钱通明细", arrayList)
                            || (k0.a.w("账单", arrayList) && k0.a.w("常见问题", arrayList))
                            || (k0.a.w("全部账单", arrayList) && !k0.a.q("单号", arrayList) && !k0.a.w("当前状态", arrayList));
                    if (leftToListOrChat) {
                        AutoService.clearRecentBillOnPageLeave();
                        return;
                    }
                }
            } else {
                arrayList = null;
            }
            if (w.c) {
                w.s("[" + this.d + "][auto] current package:" + this.c + " class:" + this.f251e);
                if (k0.a.C(arrayList)) {
                    w.s("[" + this.d + "][auto]界面数据[" + arrayList.size() + "]:" + arrayList);
                }
            }
            if (this.f252f.g && this.f252f.f2072h != null && !this.f252f.f2072h.equals(this.c)) {
                w.K("package changed reset");
                this.f252f.m();
            }
            if (com.cxincx.jz.setting.auto.billparser.a.z(this.c, this.f251e, arrayList)) {
                w.E("[auto]支付宝碰一下");
                if (!com.cxincx.jz.setting.auto.billparser.a.A(this.c, this.f251e, arrayList)) {
                    w.E("[auto]准备重新获取");
                    Thread.sleep(1500L);
                    AccessibilityNodeInfo rootInActiveWindow2 = this.f252f.getRootInActiveWindow();
                    if (rootInActiveWindow2 != null) {
                        String string2 = rootInActiveWindow2.getPackageName() != null ? rootInActiveWindow2.getPackageName().toString() : "";
                        if (!TextUtils.equals(string2, this.c)) {
                            w.x("package changed,return. cur pkg:" + string2 + ",init pkg:" + this.c);
                            return;
                        }
                        AutoService autoService2 = this.f252f;
                        autoService2.f2080p = 0;
                        autoService2.f2081q = new ArrayList();
                        autoService2.k(rootInActiveWindow2);
                        arrayList = autoService2.f2081q;
                        this.f252f.f2081q = null;
                        rootInActiveWindow2.recycle();
                        if (w.c && k0.a.C(arrayList)) {
                            w.s("[" + this.d + "][auto]重新获取界面数据[" + arrayList.size() + "]:" + arrayList);
                        }
                        if (com.cxincx.jz.setting.auto.billparser.e.g(arrayList)) {
                            return;
                        }
                    }
                }
            }
            if (i.A(this.f251e)) {
                w.E("[auto]微信零钱通_WX_PAY");
                this.f252f.g = true;
                this.f252f.f2076l = true;
                this.f252f.f2073i = 1;
                this.f252f.f2072h = this.c;
            } else if (i.x(this.f251e)) {
                w.E("[auto]微信零钱通_WX_BILL");
                this.f252f.g = true;
                this.f252f.f2076l = true;
                this.f252f.f2073i = 3;
                this.f252f.f2072h = this.c;
            } else if (i.B(this.c, arrayList)) {
                w.E("[auto]微信收款详情");
                this.f252f.f2073i = 12;
                this.f252f.g = true;
                this.f252f.f2072h = this.c;
            } else if (this.f252f.f2073i != 12 && i.w(this.c, arrayList)) {
                w.E("[auto]微信新版账单详情");
                this.f252f.f2073i = 11;
                this.f252f.g = true;
                this.f252f.f2072h = this.c;
            } else if (i.z(this.c, this.f251e, arrayList)) {
                w.E("[auto]微信支付界面");
                this.f252f.f2073i = 1;
                this.f252f.g = true;
                this.f252f.f2072h = this.c;
            } else if (i.v(this.c, arrayList)) {
                w.E("[auto]微信账单详情");
                this.f252f.f2073i = 3;
                this.f252f.g = true;
                this.f252f.f2072h = this.c;
            } else if (i.y(this.f251e, arrayList)) {
                w.E("[auto]微信零钱通转入");
                this.f252f.f2074j = i.u(arrayList);
            } else if (com.cxincx.jz.setting.auto.billparser.a.A(this.c, this.f251e, arrayList)) {
                w.E("[auto]支付宝支付界面");
                this.f252f.f2073i = 2;
                this.f252f.g = true;
                this.f252f.f2072h = this.c;
            } else if (com.cxincx.jz.setting.auto.billparser.a.w(this.c, arrayList)) {
                w.E("[auto]支付宝账单详情");
                this.f252f.f2073i = 6;
                this.f252f.g = true;
                this.f252f.f2072h = this.c;
            } else if (com.cxincx.jz.setting.auto.billparser.f.H(this.c, this.f251e, arrayList)) {
                w.E("[auto]云闪付支付界面");
                this.f252f.f2073i = 4;
                this.f252f.g = true;
                this.f252f.f2072h = this.c;
            } else if (com.cxincx.jz.setting.auto.billparser.f.C(this.c, arrayList)) {
                w.E("[auto]云闪付账单详情");
                this.f252f.f2073i = 5;
                this.f252f.g = true;
                this.f252f.f2072h = this.c;
            } else if (com.cxincx.jz.setting.auto.billparser.f.z(this.c, arrayList)) {
                w.E("[auto]美团账单详情");
                this.f252f.f2073i = 7;
                this.f252f.g = true;
                this.f252f.f2072h = this.c;
            } else if (com.cxincx.jz.setting.auto.billparser.f.y(this.c, arrayList)) {
                w.E("[auto]京东账单详情");
                this.f252f.f2073i = 8;
                this.f252f.g = true;
                this.f252f.f2072h = this.c;
            } else if (com.cxincx.jz.setting.auto.billparser.f.F(this.c, this.f251e, arrayList)) {
                w.E("[auto]京东支付界面");
                this.f252f.f2073i = 9;
                this.f252f.g = true;
                this.f252f.f2072h = this.c;
            } else if (com.cxincx.jz.setting.auto.billparser.f.G(this.c, arrayList)) {
                w.E("[auto]抖音支付界面");
                this.f252f.f2073i = 15;
                this.f252f.g = true;
                this.f252f.f2072h = this.c;
            } else if (com.cxincx.jz.setting.auto.billparser.f.x(this.c, arrayList)) {
                w.E("[auto]抖音账单详情");
                this.f252f.f2073i = 14;
                this.f252f.g = true;
                this.f252f.f2072h = this.c;
            } else if (com.cxincx.jz.setting.auto.billparser.f.I(this.c, arrayList)) {
                w.E("[auto]数字人民币支付界面");
                this.f252f.f2073i = 17;
                this.f252f.g = true;
                this.f252f.f2072h = this.c;
            } else if (com.cxincx.jz.setting.auto.billparser.f.B(this.c, arrayList)) {
                w.E("[auto]数字人民币账单详情");
                this.f252f.f2073i = 18;
                this.f252f.g = true;
                this.f252f.f2072h = this.c;
            } else if (com.cxincx.jz.setting.auto.billparser.f.A(this.c, arrayList)) {
                w.E("[auto]拼多多账单详情");
                this.f252f.f2073i = 10;
                this.f252f.g = true;
                this.f252f.f2072h = this.c;
            } else if (com.cxincx.jz.setting.auto.billparser.f.K(this.c, arrayList)) {
                w.E("[auto]淘宝支付-Start");
                this.f252f.f2077m = arrayList;
                return;
            } else if (this.f252f.f2077m != null && com.cxincx.jz.setting.auto.billparser.f.J(this.c, arrayList)) {
                w.E("[auto]淘宝支付-End");
                this.f252f.f2073i = 16;
                this.f252f.g = true;
                this.f252f.f2072h = this.c;
            } else if (com.cxincx.jz.setting.auto.billparser.e.h(this.c, this.f251e, arrayList)) {
                w.K("[auto]退出");
                this.f252f.m();
                AutoService.clearRecentBillOnPageLeave();
            }
            String strG = AutoService.g(this.f252f, arrayList);
            if (AutoService.f2067u != null && strG.length() >= 12 && !AutoService.f(this.f252f, AutoService.f2067u, strG)) {
                w.K("[auto]activity change, reset last data");
                w.s("[auto]lastData:" + AutoService.f2067u);
                w.s("[auto]currentData:".concat(strG));
                AutoService.l();
            }
            if (this.f252f.g && k0.a.C(arrayList)) {
                if (this.f252f.f2073i == 6 && (k0.a.w("添加照片", arrayList) || k0.a.w("筛选", arrayList))) {
                    w.K("[auto]无效账单详情");
                    this.f252f.m();
                    return;
                }
                boolean z10 = k0.a.w("支付成功", arrayList) || k0.a.w("充值成功", arrayList);
                if (this.f252f.f2073i == 2 && !z10) {
                    z10 = k0.a.w("代付成功", arrayList) || k0.a.w("还款成功", arrayList) || k0.a.w("银行处理中", arrayList);
                    if (!z10) {
                        z10 = k0.a.w("提现成功", arrayList) || k0.a.w("转出中，提现申请已提交", arrayList);
                    }
                    if (!z10) {
                        z10 = k0.a.q("成功转入", arrayList) && k0.a.w("付款方式", arrayList);
                    }
                    if (!z10) {
                        z10 = k0.a.q("元还款成功", arrayList) && k0.a.q("花呗", arrayList);
                    }
                    int iIndexOf2 = arrayList.indexOf("交易方式");
                    if (iIndexOf2 != -1) {
                        int i11 = iIndexOf2 + 1;
                        if (i11 < arrayList.size()) {
                            this.f252f.f2075k = ((String) arrayList.get(i11)).replace(" ", "");
                            w.s("[auto]支付宝支付 " + this.f252f.f2075k);
                        } else {
                            iIndexOf = arrayList.indexOf("付款方式");
                            if (iIndexOf != -1 && (i10 = iIndexOf + 1) < arrayList.size()) {
                                this.f252f.f2075k = ((String) arrayList.get(i10)).replace(" ", "");
                                w.s("[auto]支付宝支付 " + this.f252f.f2075k);
                            }
                        }
                    } else {
                        iIndexOf = arrayList.indexOf("付款方式");
                        if (iIndexOf != -1 && (i10 = iIndexOf + 1) < arrayList.size()) {
                            this.f252f.f2075k = ((String) arrayList.get(i10)).replace(" ", "");
                            w.s("[auto]支付宝支付 " + this.f252f.f2075k);
                        }
                    }
                }
                if (this.f252f.f2073i == 1) {
                    if (this.f252f.f2076l) {
                        z10 = true;
                    } else {
                        String strE = i.E(arrayList);
                        if (strE != null) {
                            this.f252f.f2074j = strE;
                        }
                        if (k0.a.s("发起的群收款", arrayList) && !k0.a.q("已收到", arrayList) && !k0.a.w("你需支付", arrayList)) {
                            z10 = true;
                        }
                    }
                }
                if (!z10) {
                    if (this.f252f.f2073i == 11 || this.f252f.f2073i == 3 || this.f252f.f2073i == 6 || this.f252f.f2073i == 12 || this.f252f.f2073i == 7 || this.f252f.f2073i == 8 || this.f252f.f2073i == 10 || this.f252f.f2073i == 13 || this.f252f.f2073i == 15 || this.f252f.f2073i == 14 || this.f252f.f2073i == 16 || this.f252f.f2073i == 9 || this.f252f.f2073i == 18 || this.f252f.f2073i == 17) {
                        z10 = true;
                    } else if (this.f252f.f2073i == 2) {
                        if (k0.a.w("交易成功", arrayList) || k0.a.w("还款成功", arrayList) || k0.a.w("退款成功", arrayList) || k0.a.w("自动扣款成功", arrayList) || k0.a.w("有退款", arrayList) || k0.a.w("已全额退款", arrayList) || k0.a.w("亲情卡付款成功", arrayList) || k0.a.q("付款成功", arrayList)) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                    } else if (this.f252f.f2073i == 5 || (this.f252f.f2073i == 1 && k0.a.q("已退还", arrayList))) {
                        z10 = true;
                    }
                }
                if (isWeChatChatScreen(arrayList)) {
                    return;
                }
                boolean zW = k0.a.w("转账成功", arrayList);
                if (k0.a.q("你已收款", arrayList) || (k0.a.w("已收款", arrayList) && hasReceiptDetailMarker(arrayList)) || k0.a.w("资金待入账", arrayList)) {
                    c = 1;
                } else {
                    c = (this.f252f.f2073i == 1 && ((k0.a.q("已收款", arrayList) && hasReceiptDetailMarker(arrayList)) || k0.a.q("提醒对方收款", arrayList))) ? (char) 3 : (char) 0;
                }
                boolean z11 = k0.a.w("支付宝红包", arrayList) || (this.f252f.f2073i == 2 && k0.a.q("红包编号", arrayList));
                if (z11) {
                    if (k0.a.q("红包金额", arrayList) || k0.a.q("个红包共", arrayList) || k0.a.q("人已领取", arrayList) || k0.a.q("领取成功", arrayList)) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                } else if (this.f252f.f2073i == 5 || !k0.a.q("的红包", arrayList)) {
                    z4 = false;
                } else {
                    z4 = true;
                }
                boolean aiOn = AppConfigEntity.a("ai_auto_enable", false);
                boolean aiFirst = aiOn && AppConfigEntity.a("ai_auto_first", false);
                boolean shouldRecognize = z10 || zW || c != 0 || z4;
                parserModelU = null;
                z7 = false;
                if (aiFirst && shouldRecognize) {
                    if (AutoWidget.sShowing) {
                        w.K("[auto]AutoWidget is showing return");
                        return;
                    }
                    if (!TextUtils.isEmpty(strG) && AutoService.f2067u != null && AutoService.f(this.f252f, AutoService.f2067u, strG)) {
                        w.K("[auto]ai-first same page return");
                        return;
                    }
                    parserModelU = tryAiParse(arrayList, this.c, strG);
                }
                if (parserModelU == null) {
                if (z10) {
                    int i12 = this.f252f.f2073i;
                    if (i12 == 2 || i12 == 6) {
                        com.cxincx.jz.setting.auto.billparser.a aVar = new com.cxincx.jz.setting.auto.billparser.a();
                        if (i12 == 2) {
                            aVar.J(this.f252f.f2075k);
                        }
                        parserModelU = aVar.E(arrayList, 0);
                    } else if (i12 == 1) {
                        i iVar = new i();
                        iVar.H(this.f252f.f2074j);
                        iVar.d = this.f252f.f2076l;
                        parserModelU = iVar.D(arrayList, 1);
                    } else if (i12 == 3 || i12 == 11) {
                        i iVar2 = new i();
                        iVar2.d = this.f252f.f2076l;
                        parserModelU = iVar2.D(arrayList, 0);
                    } else if (i12 == 12) {
                        parserModelU = new i().D(arrayList, 4);
                    } else if (i12 == 4) {
                        parserModelU = new com.cxincx.jz.setting.auto.billparser.f(6).M(arrayList, 1);
                    } else if (i12 == 5) {
                        parserModelU = new com.cxincx.jz.setting.auto.billparser.f(6).M(arrayList, 0);
                    } else if (i12 == 7) {
                        parserModelU = new com.cxincx.jz.setting.auto.billparser.f(2).M(arrayList, 0);
                    } else if (i12 == 8) {
                        parserModelU = new com.cxincx.jz.setting.auto.billparser.f(1).M(arrayList, 0);
                    } else if (i12 == 9) {
                        parserModelU = new com.cxincx.jz.setting.auto.billparser.f(1).M(arrayList, 1);
                    } else if (i12 == 15) {
                        parserModelU = new com.cxincx.jz.setting.auto.billparser.f(0).M(arrayList, 1);
                    } else if (i12 == 17) {
                        parserModelU = new com.cxincx.jz.setting.auto.billparser.f(4).M(arrayList, 1);
                    } else if (i12 == 14) {
                        parserModelU = new com.cxincx.jz.setting.auto.billparser.f(0).M(arrayList, 0);
                    } else if (i12 == 18) {
                        parserModelU = new com.cxincx.jz.setting.auto.billparser.f(4).M(arrayList, 0);
                    } else if (i12 == 10) {
                        parserModelU = new com.cxincx.jz.setting.auto.billparser.f(3).M(arrayList, 0);
                    } else if (i12 != 16 || this.f252f.f2077m == null) {
                        parserModel = null;
                        z7 = false;
                        parserModelU = parserModel;
                    } else {
                        ParserModel parserModelS = new com.cxincx.jz.setting.auto.billparser.f(5).S(this.f252f.f2072h, this.f252f.f2077m);
                        this.f252f.f2077m = null;
                        com.cxincx.jz.setting.auto.billparser.f.T(null);
                        parserModelU = parserModelS;
                    }
                    z7 = false;
                } else {
                    parserModel = null;
                    if (zW) {
                        parserModelU = new com.cxincx.jz.setting.auto.billparser.a().E(arrayList, 2);
                    } else if (c != 0) {
                        if (this.f252f.f2073i == 2) {
                            parserModelU = new com.cxincx.jz.setting.auto.billparser.a().E(arrayList, 0);
                        } else {
                            parserModelU = c == 1 ? new i().D(arrayList, 3) : new i().D(arrayList, 2);
                        }
                    } else if (z4) {
                        h hVar = new h();
                        hVar.w(z11, this.f252f.f2073i == 6 || this.f252f.f2073i == 2);
                        if (this.f252f.f2073i == 1 && k0.a.q("已存入零钱", arrayList)) {
                            parserModelU = hVar.v(arrayList);
                        } else {
                            z7 = false;
                            parserModelU = hVar.u(arrayList, 0);
                            if (parserModelU == null) {
                                parserModelU = hVar.v(arrayList);
                            }
                        }
                    } else {
                        z7 = false;
                        parserModelU = parserModel;
                    }
                    z7 = false;
                }
                }
                // Layer 2: Universal local semantic fallback (<2ms, immune to UI/layout/space changes)
                if (parserModelU == null && shouldRecognize && !AutoWidget.sShowing) {
                    parserModelU = com.cxincx.jz.setting.auto.service.OcrCaptureHelper.parseUniversalText(arrayList, this.c, null);
                }
                // Layer 3: Fallback to AI asynchronously so AutoService.d single-thread queue is NEVER blocked by network I/O
                if (parserModelU == null && aiOn && !aiFirst && shouldRecognize && !AutoWidget.sShowing) {
                    dispatchAsyncAiFallback(new ArrayList(arrayList), this.c, strG);
                    return;
                }
                if (parserModelU == null) {
                    w.x("[auto]解析失败");
                    return;
                }
                w.E("[auto]解析成功");
                boolean z12 = this.f252f.f2073i == 12 ? true : z7;
                int i13 = this.f252f.f2073i;
                String str = this.f252f.f2072h;
                this.f252f.m();
                if (parserModelU.entity == null) {
                    w.K("[auto]entity null return");
                    return;
                }
                if (parserModelU.isSamePay) {
                    w.K("[auto]same pay return");
                    return;
                }
                if (AutoWidget.sShowing) {
                    w.K("[auto]AutoWidget is showing return");
                    return;
                }
                if (com.cxincx.jz.core.util.d.x(CropImageView.DEFAULT_IMAGE_TO_CROP_BOUNDS_ANIM_DURATION)) {
                    w.K("[auto]isProcessing return");
                    return;
                }
                boolean z13 = i13 == 1 ? true : z7;
                if (i13 == 14) {
                    z7 = true;
                }
                String string3 = parserModelU.getString(i13, z13, z7);
                String billKey = AutoService.buildBillKey(parserModelU);
                if (AutoService.isRecentDuplicateBill(billKey)) {
                    w.K("[auto]last billKey equal return");
                    AutoService.f2067u = strG;
                    return;
                }
                String str2 = AutoService.v;
                if (str2 == null) {
                    String str3 = AutoService.f2067u;
                    if (str3 != null && AutoService.f(this.f252f, str3, strG)) {
                        w.K("[auto]last data equal return");
                        return;
                    }
                } else {
                    if (str2.equals(string3)) {
                        w.K("[auto]last parse data equal return");
                        return;
                    }
                    w.s("[auto]current:" + string3);
                    w.s("[auto]last:" + AutoService.v);
                }
                AutoService.f2067u = strG;
                AutoService.v = string3;
                AutoService.recordRecognizedBill(billKey);
                this.f252f.n(parserModelU, z12, str, String.valueOf(arrayList));
            } else if (!this.f252f.g && k0.a.C(arrayList)
                    && !AutoWidget.sShowing && !com.cxincx.jz.setting.auto.billparser.e.h(this.c, this.f251e, arrayList)
                    && isStrictAiFallbackScene(this.c, arrayList)) {
                if (com.cxincx.jz.core.util.d.x(CropImageView.DEFAULT_IMAGE_TO_CROP_BOUNDS_ANIM_DURATION)) {
                    return;
                }
                // Layer 2: Try universal local semantic parser first (works offline, <2ms)
                ParserModel localUniversal = com.cxincx.jz.setting.auto.service.OcrCaptureHelper.parseUniversalText(arrayList, this.c, null);
                if (localUniversal != null && localUniversal.entity != null && localUniversal.entity.amount > 0.0d && !AutoWidget.sShowing) {
                    String billKey = AutoService.buildBillKey(localUniversal);
                    if (AutoService.isRecentDuplicateBill(billKey)) {
                        AutoService.f2067u = strG;
                        return;
                    }
                    String fp = localUniversal.getString(98, false, false);
                    if (AutoService.v != null && AutoService.v.equals(fp)) {
                        AutoService.f2067u = strG;
                        return;
                    }
                    AutoService.f2067u = strG;
                    AutoService.v = fp;
                    AutoService.recordRecognizedBill(billKey);
                    this.f252f.n(localUniversal, false, this.c, String.valueOf(arrayList));
                    return;
                }
                // Layer 3: Async AI fallback when enabled
                if (AppConfigEntity.a("ai_auto_enable", false)) {
                    dispatchAsyncAiFallback(new ArrayList(arrayList), this.c, strG);
                }
            }
        } catch (Throwable th) {
            d3.b.f(th);
            this.f252f.m();
        }
    }

    private void dispatchAsyncAiFallback(final ArrayList snapshot, final String pkg, final String strG) {
        if (snapshot == null || snapshot.size() < 4 || AutoWidget.sShowing) {
            return;
        }
        if (!TextUtils.isEmpty(strG)) {
            if (AutoService.f2067u != null && AutoService.f(this.f252f, AutoService.f2067u, strG)) {
                return;
            }
            if (AutoService.sLastAiAttemptSig != null && AutoService.f(this.f252f, AutoService.sLastAiAttemptSig, strG)) {
                return;
            }
        }
        if (!sAiRunning.compareAndSet(false, true)) {
            return;
        }
        sAiExecutor.execute(new Runnable() {
            @Override
            public void run() {
                try {
                    ParserModel aiPm = tryAiParse(snapshot, pkg, strG);
                    if (aiPm != null && aiPm.entity != null && !AutoWidget.sShowing) {
                        String billKey = AutoService.buildBillKey(aiPm);
                        if (AutoService.isRecentDuplicateBill(billKey)) {
                            AutoService.f2067u = strG;
                            return;
                        }
                        String fp = aiPm.getString(99, false, false);
                        if (AutoService.v != null && AutoService.v.equals(fp)) {
                            AutoService.f2067u = strG;
                            return;
                        }
                        AutoService.f2067u = strG;
                        AutoService.v = fp;
                        AutoService.recordRecognizedBill(billKey);
                        f252f.n(aiPm, false, pkg, String.valueOf(snapshot));
                    }
                } catch (Throwable t) {
                    d3.b.f(t);
                } finally {
                    sAiRunning.set(false);
                }
            }
        });
    }
}
