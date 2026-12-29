package com.ledger.jz;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertNull;

import com.ledger.jz.setting.auto.service.NotificationBillParser;
import org.junit.Test;

public class NotificationBillParserTest {

    @Test
    public void testWeChatReceiptNotification() {
        NotificationBillParser.ParsedNotification p = NotificationBillParser.parseRaw(
                "com.tencent.mm",
                "微信支付",
                "微信支付收款0.10元(朋友到店)");
        assertNotNull(p);
        assertEquals(0.10d, p.amount, 0.001d);
        assertEquals(1, p.detailType);
        assertEquals("微信钱包", p.account);
    }

    @Test
    public void testWeChatPaymentNotification() {
        NotificationBillParser.ParsedNotification p = NotificationBillParser.parseRaw(
                "com.tencent.mm",
                "微信支付",
                "微信支付凭证：已支付¥18.50");
        assertNotNull(p);
        assertEquals(18.50d, p.amount, 0.001d);
        assertEquals(0, p.detailType);
        assertEquals("微信钱包", p.account);
    }

    @Test
    public void testWeChatOrdinaryChatIgnored() {
        NotificationBillParser.ParsedNotification p = NotificationBillParser.parseRaw(
                "com.tencent.mm",
                "张三",
                "昨天吃饭花了50元，明天还你");
        assertNull(p);
    }

    @Test
    public void testAlipayPaymentIgnoresBalance() {
        NotificationBillParser.ParsedNotification p = NotificationBillParser.parseRaw(
                "com.eg.android.AlipayGphone",
                "支付宝",
                "你在美团外卖消费28.80元，当前余额120.00元");
        assertNotNull(p);
        assertEquals(28.80d, p.amount, 0.001d);
        assertEquals(0, p.detailType);
        assertEquals("美团外卖", p.shop);
    }

    @Test
    public void testPromoAndOtpIgnored() {
        assertNull(NotificationBillParser.parseRaw(
                "com.eg.android.AlipayGphone",
                "支付宝",
                "验证码123456，领取20元优惠券"));
        assertNull(NotificationBillParser.parseRaw(
                "com.tencent.mm",
                "微信支付",
                "零钱通七日年化1.01%，满减立减金5元"));
    }

    @Test
    public void testBankNotification() {
        NotificationBillParser.ParsedNotification p = NotificationBillParser.parseRaw(
                "cmb.pb",
                "招商银行",
                "您尾号8888的账户消费人民币125.00元，当前余额5000.00元");
        assertNotNull(p);
        assertEquals(125.00d, p.amount, 0.001d);
        assertEquals(0, p.detailType);
        assertEquals("招商银行", p.account);
    }
}
