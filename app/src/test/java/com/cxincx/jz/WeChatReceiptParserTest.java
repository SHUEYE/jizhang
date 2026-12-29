package com.cxincx.jz;

import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import com.cxincx.jz.setting.auto.billparser.e;
import com.cxincx.jz.setting.auto.billparser.i;
import java.util.ArrayList;
import java.util.Arrays;
import org.junit.Test;

public class WeChatReceiptParserTest {

    @Test
    public void testWeChatReceiptDetectionWithNewLayout() {
        ArrayList<String> nodes = new ArrayList<>(Arrays.asList(
                "你已收款，资金已存入零钱",
                "¥\u00A00.10",
                "零钱余额",
                "转账时间",
                "2026年12月24日 12:44:13",
                "收款时间",
                "2026年12月24日 12:44:18",
                "零钱通 七日年化1.01%",
                "转入零钱通，能赚又能花",
                "转入",
                "账单详情"
        ));
        if (i.f41e == null) {
            i.f41e = new ArrayList<>();
            i.f41e.add("com.tencent.mm");
        }
        assertTrue(i.z("com.tencent.mm", "android.widget.FrameLayout", nodes));
        String cleaned = nodes.get(1)
                .replace("￥", "")
                .replace("¥", "")
                .replace("元", "")
                .replace(",", "")
                .replaceAll("[\\s\\u00A0\\u200B]+", "")
                .trim();
        assertTrue(e.t(cleaned));
    }

    @Test
    public void testWeChatReceiptWithSplitCurrencyAndCombinedTime() {
        ArrayList<String> nodes = new ArrayList<>(Arrays.asList(
                "你已收款，资金已存入零钱",
                "¥",
                "0.10",
                "零钱余额",
                "收款时间 2026年12月24日 12:44:18",
                "账单详情"
        ));
        if (i.f41e == null) {
            i.f41e = new ArrayList<>();
            i.f41e.add("com.tencent.mm");
        }
        assertTrue(i.z("com.tencent.mm", "android.widget.FrameLayout", nodes));
    }

    @Test
    public void testWeChatChatBubbleDoesNotMatchReceiptDetail() {
        ArrayList<String> chatNodes = new ArrayList<>(Arrays.asList(
                "聊天信息",
                "来自王宇的¥7.00",
                "已收款",
                "微信转账",
                "切换到按住说话"
        ));
        if (i.f41e == null) {
            i.f41e = new ArrayList<>();
            i.f41e.add("com.tencent.mm");
        }
        assertFalse(i.z("com.tencent.mm", "android.widget.FrameLayout", chatNodes));
    }
}
