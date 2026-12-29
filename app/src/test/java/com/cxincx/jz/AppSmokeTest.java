// Modified for source publication: local configuration and missing-configuration handling.
package com.cxincx.jz;

import android.app.Application;
import android.content.Context;
import android.os.Looper;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import androidx.test.core.app.ApplicationProvider;
import com.cxincx.base.activity.BaseApplication;
import com.cxincx.jz.setting.auto.service.AutoConfig;
import com.google.android.accessibility.selecttospeak.SelectToSpeakService;
import da.k;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import org.greenrobot.eventbus.ThreadMode;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.robolectric.RobolectricTestRunner;
import org.robolectric.Shadows;
import org.robolectric.annotation.Config;

@RunWith(RobolectricTestRunner.class)
@Config(sdk = 34, application = Application.class)
public class AppSmokeTest {

    private Context themedContext;

    @Before
    public void setUp() {
        Application app = ApplicationProvider.getApplicationContext();
        BaseApplication.f1092a = new BaseApplication() {
            @Override
            public void a() {}
            @Override
            public android.content.Context getApplicationContext() {
                return app;
            }
            @Override
            public android.content.res.Resources getResources() {
                return app.getResources();
            }
            @Override
            public android.content.res.AssetManager getAssets() {
                return app.getAssets();
            }
            @Override
            public android.content.pm.PackageManager getPackageManager() {
                return app.getPackageManager();
            }
            @Override
            public String getPackageName() {
                return app.getPackageName();
            }
            @Override
            public android.content.SharedPreferences getSharedPreferences(String name, int mode) {
                return app.getSharedPreferences(name, mode);
            }
        };
        int themeId = app.getResources().getIdentifier("AppTheme", "style", app.getPackageName());
        if (themeId == 0) {
            themeId = com.google.android.material.R.style.Theme_Material3_DayNight_NoActionBar;
        }
        themedContext = new ContextThemeWrapper(app, themeId);
    }

    public static class DummyEvent {
        public final String tag;
        public DummyEvent(String tag) { this.tag = tag; }
    }

    public static class DummySubscriber {
        public final AtomicBoolean called = new AtomicBoolean(false);
        public final AtomicBoolean onMainThread = new AtomicBoolean(false);
        public final AtomicReference<String> received = new AtomicReference<>();

        @k(threadMode = ThreadMode.MAIN)
        public void onDummy(DummyEvent ev) {
            called.set(true);
            onMainThread.set(Looper.getMainLooper() == Looper.myLooper());
            received.set(ev.tag);
        }
    }

    @Test
    public void testEventBusBackgroundToMainThreadDispatch() throws Exception {
        DummySubscriber sub = new DummySubscriber();
        da.e bus = da.e.b();
        bus.i(sub);
        try {
            CountDownLatch posted = new CountDownLatch(1);
            Thread bg = new Thread(() -> {
                bus.e(new DummyEvent("restore_ok"));
                posted.countDown();
            }, "test-bg-thread");
            bg.start();
            Assert.assertTrue("Background post timed out", posted.await(3, TimeUnit.SECONDS));
            // Must NOT have executed synchronously on background thread
            Assert.assertFalse("ThreadMode.MAIN executed on background thread!", sub.called.get());
            // Now drain main looper
            Shadows.shadowOf(Looper.getMainLooper()).idle();
            Assert.assertTrue("Subscriber not invoked on main thread", sub.called.get());
            Assert.assertTrue("Subscriber did not run on MainLooper", sub.onMainThread.get());
            Assert.assertEquals("restore_ok", sub.received.get());
        } finally {
            bus.k(sub);
        }
    }

    @Test
    public void testSelectToSpeakServiceExistsAndExtendsAutoService() throws Exception {
        SelectToSpeakService service = org.robolectric.Robolectric.setupService(SelectToSpeakService.class);
        Assert.assertNotNull(service);
        Assert.assertTrue(SelectToSpeakService.f2624w.endsWith("/com.google.android.accessibility.selecttospeak.SelectToSpeakService"));
        AutoConfig cfg = new AutoConfig();
        Assert.assertTrue("AutoConfig support packages should not be empty", cfg.getSupportPackages().length > 0);
    }

    @Test
    public void testStaleResourceTablesPointToRealR() {
        Assert.assertEquals(R.id.design_bottom_sheet, a6.h.design_bottom_sheet);
        Assert.assertEquals(R.string.base_network_not_connect, n2.f.base_network_not_connect);
        Assert.assertEquals(R.attr.colorSurface, a6.c.colorSurface);
    }

    @Test
    public void testDualConstructorSwitchFields() {
        com.cxincx.jz.setting.backup.backend.f localRestore = new com.cxincx.jz.setting.backup.backend.f(new com.cxincx.jz.setting.backup.backend.g(), null, null);
        Assert.assertEquals("com.cxincx.jz.setting.backup.backend.f local restore constructor must set d=0", 0, localRestore.d);

        com.cxincx.jz.setting.backup.backend.f secretFetch = new com.cxincx.jz.setting.backup.backend.f((com.cxincx.jz.setting.backup.vm.BackupFragmentViewModel) null, null, null);
        Assert.assertEquals("com.cxincx.jz.setting.backup.backend.f secret fetch constructor must set d=1", 1, secretFetch.d);

        com.cxincx.jz.core.db.l bookMigrate = new com.cxincx.jz.core.db.l(new HashSet(), null, new long[2], new HashMap(), new HashMap());
        Assert.assertEquals("com.cxincx.jz.core.db.l book migrate constructor must set f318a=0", 0, bookMigrate.f318a);

        com.cxincx.jz.core.db.l aliList = new com.cxincx.jz.core.db.l((c4.b) null, "drive", new String[1], "root", new ArrayList());
        Assert.assertEquals("com.cxincx.jz.core.db.l aliyunpan list constructor must set f318a=1", 1, aliList.f318a);
    }

    @Test
    public void testVoiceAmountParser() {
        double v1 = com.cxincx.jz.core.util.d.A(com.cxincx.jz.utils.a.a("25.5"));
        Assert.assertTrue("Parsed amount should be >= 0", v1 >= 0.0);
        double v2 = com.cxincx.jz.core.util.d.B("18.8");
        Assert.assertEquals(18.8, v2, 0.01);
    }

    @Test
    public void testAllAppLayoutsInflate() throws Exception {
        LayoutInflater inflater = LayoutInflater.from(themedContext);
        java.lang.reflect.Field[] fields = R.layout.class.getFields();
        java.util.List<String> failures = new ArrayList<>();
        int checked = 0;
        for (java.lang.reflect.Field f : fields) {
            String name = f.getName();
            // Skip AndroidX/Material internal layouts (abc_*, m3_*, mtrl_*, design_*, notification_*, select_dialog_*, support_*)
            if (name.startsWith("abc_") || name.startsWith("m3_") || name.startsWith("mtrl_")
                    || name.startsWith("design_") || name.startsWith("notification_")
                    || name.startsWith("select_dialog_") || name.startsWith("support_")
                    || name.startsWith("custom_dialog") || name.startsWith("ucrop_")
                    || name.startsWith("preference") || name.startsWith("expand_button")
                    || name.startsWith("image_frame") || name.startsWith("material_")
                    || name.startsWith("m3expressive_")) {
                continue;
            }
            int layoutId = f.getInt(null);
            checked++;
            try {
                View v = inflater.inflate(layoutId, null, false);
                if (v == null) {
                    failures.add(name + ": returned null");
                }
            } catch (android.view.InflateException ie) {
                if (ie.getMessage() != null && ie.getMessage().contains("<merge />")) {
                    try {
                        android.widget.LinearLayout parent = new android.widget.LinearLayout(themedContext);
                        inflater.inflate(layoutId, parent, true);
                    } catch (Throwable t2) {
                        Throwable root = t2;
                        while (root.getCause() != null) root = root.getCause();
                        failures.add(name + " (merge) -> " + root.getClass().getSimpleName() + ": " + root.getMessage());
                    }
                } else {
                    Throwable root = ie;
                    while (root.getCause() != null) root = root.getCause();
                    failures.add(name + " -> " + root.getClass().getSimpleName() + ": " + root.getMessage());
                }
            } catch (Throwable t) {
                Throwable root = t;
                while (root.getCause() != null) root = root.getCause();
                failures.add(name + " -> " + root.getClass().getSimpleName() + ": " + root.getMessage());
            }
        }
        System.out.println("Checked " + checked + " first-party layouts, failures=" + failures.size());
        for (String fail : failures) {
            System.out.println("  LAYOUT FAIL: " + fail);
        }
        Assert.assertTrue("Layout inflation failures (" + failures.size() + "):\n" + String.join("\n", failures), failures.isEmpty());
    }

    @Test
    public void testAutoServiceEqualDataRatio() {
        // 80% prefix match -> must be true (catches JADX integer division bug i10 / iMin == 0)
        Assert.assertTrue(
                "80% prefix match should be considered equal page data",
                com.cxincx.jz.setting.auto.service.AutoService.f(null, "微信支付#学生用洗衣机#-2.90#AAA", "微信支付#学生用洗衣机#-2.90#BBB"));
        // 100% match -> true
        Assert.assertTrue(
                com.cxincx.jz.setting.auto.service.AutoService.f(null, "abcde", "abcde"));
        // 20% prefix match -> false
        Assert.assertFalse(
                "20% prefix match should be considered different page data",
                com.cxincx.jz.setting.auto.service.AutoService.f(null, "axxxxx", "ayyyyy"));

        // Unified bill key dedup between local rules and AI
        com.cxincx.jz.setting.auto.parser.ParserModel pm1 = new com.cxincx.jz.setting.auto.parser.ParserModel("com.tencent.mm");
        pm1.shop = "学生用洗衣机";
        pm1.entity = new com.cxincx.jz.entity.DetailEntity();
        pm1.entity.detailType = 0;
        pm1.entity.amount = 2.90d;
        pm1.entity.time = new java.util.Date(1797900000000L);
        com.cxincx.jz.setting.auto.parser.ParserModel pm2 = new com.cxincx.jz.setting.auto.parser.ParserModel("com.tencent.mm");
        pm2.shop = "学生用洗衣机";
        pm2.entity = new com.cxincx.jz.entity.DetailEntity();
        pm2.entity.detailType = 0;
        pm2.entity.amount = 2.90d;
        pm2.entity.time = new java.util.Date(1797900005000L);
        Assert.assertEquals(
                com.cxincx.jz.setting.auto.service.AutoService.buildBillKey(pm1),
                com.cxincx.jz.setting.auto.service.AutoService.buildBillKey(pm2));

        // Recent duplicate bill must survive AutoService.l() sub-view resets
        String bk = com.cxincx.jz.setting.auto.service.AutoService.buildBillKey(pm1);
        com.cxincx.jz.setting.auto.service.AutoService.recordRecognizedBill(bk);
        Assert.assertTrue("Should detect immediate duplicate bill",
                com.cxincx.jz.setting.auto.service.AutoService.isRecentDuplicateBill(bk));
        com.cxincx.jz.setting.auto.service.AutoService.l();
        Assert.assertTrue("Recent duplicate bill must survive sub-view AutoService.l() reset",
                com.cxincx.jz.setting.auto.service.AutoService.isRecentDuplicateBill(bk));
    }

    @Test
    public void testSmsParserParsesBankTransactionsAndIgnoresOtp() {
        com.cxincx.jz.setting.auto.parser.a parser = new com.cxincx.jz.setting.auto.parser.a();
        // 1. Bank expense SMS
        com.cxincx.jz.setting.auto.parser.ParserModel exp = parser.v(
                1797900000000L,
                "【招商银行】您尾号1234的储蓄卡于12月22日15:00快捷支付消费人民币38.50元，余额1200.00元。");
        Assert.assertNotNull("Bank expense SMS should be parsed", exp);
        Assert.assertNotNull(exp.entity);
        Assert.assertEquals(0, exp.entity.detailType);
        Assert.assertEquals(38.50d, exp.entity.amount, 0.01d);
        Assert.assertTrue(exp.account.contains("招商银行"));

        // 2. Bank income SMS
        com.cxincx.jz.setting.auto.parser.ParserModel inc = parser.v(
                1797900000000L,
                "【工商银行】您尾号8888账户12月22日工资入账人民币5000.00元，当前余额18000.00元。");
        Assert.assertNotNull("Bank income SMS should be parsed", inc);
        Assert.assertEquals(1, inc.entity.detailType);
        Assert.assertEquals(5000.00d, inc.entity.amount, 0.01d);

        // 3. OTP verification code SMS must be ignored
        com.cxincx.jz.setting.auto.parser.ParserModel otp = parser.v(
                1797900000000L,
                "【工商银行】您的验证码为123456，请勿泄露给他人，用于消费支付验证。");
        Assert.assertNull("OTP SMS must not be parsed as transaction", otp);
    }

    @Test
    public void testOcrFallbackParserAndComponents() {
        // 1. Food delivery / payment screen with discount & balance noise
        java.util.List<String> lines = java.util.Arrays.asList(
                "支付成功",
                "商户全称: 瑞幸咖啡(湘潭店)",
                "原价 ¥29.00",
                "优惠立减 ¥10.00",
                "实付款 ¥19.00",
                "支付方式 微信支付",
                "当前余额 1200.50");
        com.cxincx.jz.setting.auto.parser.ParserModel exp =
                com.cxincx.jz.setting.auto.service.OcrCaptureHelper.parseFallbackOcrText(lines, null);
        Assert.assertNotNull("OCR expense receipt should be parsed", exp);
        Assert.assertNotNull(exp.entity);
        Assert.assertEquals(0, exp.entity.detailType);
        Assert.assertEquals(19.00d, exp.entity.amount, 0.01d);
        Assert.assertEquals("瑞幸咖啡(湘潭店)", exp.shop);
        Assert.assertEquals("微信钱包", exp.account);
        Assert.assertEquals("截屏识别", exp.channel);

        // 2. Income / refund screen
        java.util.List<String> incLines = java.util.Arrays.asList(
                "退款成功",
                "商家 美团外卖",
                "+25.50",
                "退回至 支付宝");
        com.cxincx.jz.setting.auto.parser.ParserModel inc =
                com.cxincx.jz.setting.auto.service.OcrCaptureHelper.parseFallbackOcrText(incLines, null);
        Assert.assertNotNull("OCR income receipt should be parsed", inc);
        Assert.assertEquals(1, inc.entity.detailType);
        Assert.assertEquals(25.50d, inc.entity.amount, 0.01d);
        Assert.assertEquals("美团外卖", inc.shop);
        Assert.assertEquals("支付宝", inc.account);

        // 3. Non-bill screen without amount
        java.util.List<String> noAmt = java.util.Arrays.asList("设置", "关于我们", "检查更新");
        Assert.assertNull(
                "Non-bill screen should return null",
                com.cxincx.jz.setting.auto.service.OcrCaptureHelper.parseFallbackOcrText(noAmt, null));

        // 4. Verify Tile & TriggerActivity classes exist
        Assert.assertNotNull(com.cxincx.jz.setting.push.tile.OcrCaptureTile.class);
        Assert.assertNotNull(com.cxincx.jz.setting.push.tile.OcrTriggerActivity.class);

        // 5. Verify k0.a.r requires ALL keywords in a single item (not always-true)
        Assert.assertFalse(
                "k0.a.r must return false when keywords absent",
                k0.a.r(new String[]{"共", "件"}, java.util.Arrays.asList("支付成功", "瑞幸咖啡", "19.00"), 0));
        Assert.assertTrue(
                "k0.a.r must return true when all keywords present in one item",
                k0.a.r(new String[]{"共", "件"}, java.util.Arrays.asList("支付成功", "共2件商品", "19.00"), 0));

        // 6. Verify Layer-2 universal semantic parser on latest WeChat split-symbol receipt page
        java.util.List<String> wxNewReceipt = java.util.Arrays.asList(
                "你已收款，资金已存入零钱",
                "¥",
                "0.10",
                "零钱余额",
                "转账时间",
                "2026年12月24日 12:44:13",
                "收款时间",
                "2026年12月24日 12:44:18",
                "零钱通 七日年化1.01%",
                "转入零钱通，能赚又能花",
                "账单详情");
        com.cxincx.jz.setting.auto.parser.ParserModel wxPm =
                com.cxincx.jz.setting.auto.service.OcrCaptureHelper.parseUniversalText(wxNewReceipt, "com.tencent.mm", null);
        Assert.assertNotNull("Latest WeChat receipt page must be parsed by Layer-2 universal parser", wxPm);
        Assert.assertEquals(1, wxPm.entity.detailType);
        Assert.assertEquals(0.10d, wxPm.entity.amount, 0.001d);
        Assert.assertEquals("微信钱包", wxPm.account);
    }

    @Test
    public void testCoreLayoutsInflateWithoutException() {
        LayoutInflater inflater = LayoutInflater.from(themedContext);
        int[] layouts = new int[] {
            R.layout.backup_dialog,
            R.layout.backup_import_dialog,
            R.layout.main_home_fragment,
            R.layout.main_home_fragment_detail_list,
            R.layout.main_home_fragment_calendar,
            R.layout.main_home_fragment_budget_item,
            R.layout.main_home_fragment_quick_entry,
            R.layout.chart_fragment,
            R.layout.setting_theme_activity,
            R.layout.setting_auto_activity,
        };
        for (int layoutId : layouts) {
            String name = themedContext.getResources().getResourceEntryName(layoutId);
            View v = inflater.inflate(layoutId, null, false);
            Assert.assertNotNull("Failed to inflate layout: " + name, v);
        }
    }
}
