package com.cxincx.jz.setting.auto.billparser;

import com.cxincx.jz.entity.DetailEntity;
import com.cxincx.jz.setting.auto.parser.ParserModel;
import java.util.ArrayList;
import kotlin.reflect.w;

/* JADX INFO: loaded from: classes3.dex */
public final class h extends e {
    public boolean c;
    public boolean d;

    /* JADX WARN: Code duplicated, block: B:30:0x00ad A[EDGE_INSN: B:30:0x00ad->B:70:0x019d BREAK  A[LOOP:0: B:13:0x003a->B:69:0x0199]] */
    /* JADX WARN: Code duplicated, block: B:56:0x0149 A[EDGE_INSN: B:56:0x0149->B:70:0x019d BREAK  A[LOOP:0: B:13:0x003a->B:69:0x0199]] */
    /* JADX WARN: Code duplicated, block: B:68:0x0196 A[EDGE_INSN: B:68:0x0196->B:70:0x019d BREAK  A[LOOP:0: B:13:0x003a->B:69:0x0199]] */
    public final ParserModel u(ArrayList arrayList, int i10) {
        int iIndexOf;
        if (arrayList.size() == 0) {
            return null;
        }
        w.E("[auto] RedDetailParser parse type 0 " + arrayList.toString());
        ParserModel parserModel = new ParserModel((this.c || this.d) ? "com.eg.android.AlipayGphone" : "com.tencent.mm");
        DetailEntity detailEntityB = b();
        for (int i11 = 0; i11 < arrayList.size(); i11++) {
            String str = (String) arrayList.get(i11);
            if (str.contains("已领取") && str.contains("个，共") && str.contains("/")) {
                int iIndexOf2 = str.indexOf("元");
                if (iIndexOf2 > 4) {
                    String strReplace = str.substring(str.lastIndexOf("/") + 1, iIndexOf2).replace(",", "");
                    if (e.t(strReplace)) {
                        m(detailEntityB, strReplace);
                        if (i11 < 1) {
                            detailEntityB.remark = "支付宝红包";
                            break;
                        }
                        int i12 = i11 - 1;
                        if (!((String) arrayList.get(i12)).startsWith("恭喜发财")) {
                            detailEntityB.remark = "支付宝红包-" + ((String) arrayList.get(i12));
                            break;
                        }
                        detailEntityB.remark = "支付宝红包";
                        break;
                    }
                } else {
                    continue;
                }
            } else if (str.contains("红包金额")) {
                int iIndexOf3 = str.indexOf("元");
                if (iIndexOf3 > 4) {
                    String strReplace2 = str.substring(0, iIndexOf3).replace("红包金额", "").replace(",", "");
                    if (e.t(strReplace2)) {
                        m(detailEntityB, strReplace2);
                        if (!this.c) {
                            detailEntityB.remark = "微信红包";
                            break;
                        }
                        detailEntityB.remark = "支付宝红包";
                        break;
                    }
                } else {
                    continue;
                }
            } else if (str.contains("个红包共")) {
                int iIndexOf4 = str.indexOf("元");
                if (iIndexOf4 > 4) {
                    String strReplace3 = str.substring(str.indexOf("个红包共") + 4, iIndexOf4).replace(",", "");
                    if (e.t(strReplace3)) {
                        m(detailEntityB, strReplace3);
                        if (i11 < 1) {
                            detailEntityB.remark = "微信红包";
                            break;
                        }
                        int i13 = i11 - 1;
                        if (!((String) arrayList.get(i13)).endsWith("的红包") && !((String) arrayList.get(i13)).startsWith("恭喜发财") && !((String) arrayList.get(i13)).startsWith("回复表情")) {
                            detailEntityB.remark = "微信红包-" + ((String) arrayList.get(i13));
                            break;
                        }
                        detailEntityB.remark = "微信红包";
                        break;
                    }
                } else {
                    continue;
                }
            } else {
                if (str.contains("人已领取") && (iIndexOf = str.indexOf("元")) > 4) {
                    String strReplace4 = str.substring(str.indexOf("人已领取") + 6, iIndexOf).replace(",", "");
                    if (e.t(strReplace4)) {
                        m(detailEntityB, strReplace4);
                        if (i11 < 1) {
                            detailEntityB.remark = "支付宝红包";
                            break;
                        }
                        int i14 = i11 - 1;
                        if (!((String) arrayList.get(i14)).startsWith("恭喜发财")) {
                            detailEntityB.remark = "支付宝红包-" + ((String) arrayList.get(i14));
                            break;
                        }
                        detailEntityB.remark = "支付宝红包";
                        break;
                    }
                }
            }
        }
        if (!this.f38a) {
            return null;
        }
        parserModel.shop = "红包";
        parserModel.entity = detailEntityB;
        return parserModel;
    }

    public final ParserModel v(ArrayList arrayList) {
        int i10;
        int i11;
        if (arrayList.size() == 0) {
            return null;
        }
        j7.c.a("[auto]RedDetailParser parseIncome:" + arrayList.toString());
        ParserModel parserModel = new ParserModel((this.c || this.d) ? "com.eg.android.AlipayGphone" : "com.tencent.mm");
        DetailEntity detailEntityB = b();
        int i12 = 0;
        if (this.c) {
            while (i12 < arrayList.size()) {
                if ("元".equals(arrayList.get(i12)) && i12 > 2) {
                    int i13 = i12 - 1;
                    if (e.t(((String) arrayList.get(i13)).replace(",", ""))) {
                        m(detailEntityB, (String) arrayList.get(i13));
                        detailEntityB.remark = androidx.appcompat.app.f.q(new StringBuilder(), (String) arrayList.get(i12 - 3), "的红包");
                        break;
                    }
                }
                i12++;
            }
        } else if (arrayList.size() > 4 && (k0.a.q("已存入", arrayList) || k0.a.w("回复表情到聊天", arrayList) || k0.a.w("用此表情回复", arrayList))) {
            while (i12 < arrayList.size()) {
                String strReplace = ((String) arrayList.get(i12)).replace("元", "").replace(",", "");
                if (e.t(strReplace)) {
                    m(detailEntityB, strReplace);
                    if (i12 >= arrayList.size() - 1 || !(((String) arrayList.get(i12)).contains("元") || ((String) arrayList.get(i12 + 1)).contains("元"))) {
                        if (this.d && i12 >= 2) {
                            int i14 = i12 - 2;
                            if (((String) arrayList.get(i14)).contains("的红包")) {
                                String str = (String) arrayList.get(i14);
                                detailEntityB.remark = str;
                                if (!"发的红包".equals(str) || (i10 = i12 - 3) < 0) {
                                    break;
                                }
                                detailEntityB.remark = ((String) arrayList.get(i10)) + detailEntityB.remark;
                                break;
                            }
                        }
                        i12++;
                    } else {
                        int i15 = i12 - 1;
                        while (i15 >= 0 && !((String) arrayList.get(i15)).endsWith("的红包")) {
                            i15--;
                        }
                        if (i15 >= 0) {
                            String str2 = (String) arrayList.get(i15);
                            detailEntityB.remark = str2;
                            if ("发的红包".equals(str2) && (i11 = i15 - 1) >= 0) {
                                detailEntityB.remark = ((String) arrayList.get(i11)) + detailEntityB.remark;
                            }
                            int i16 = i15 + 1;
                            if (!((String) arrayList.get(i16)).contains("恭喜发财")) {
                                detailEntityB.remark += "-" + ((String) arrayList.get(i16));
                                break;
                            }
                            break;
                        }
                        i12++;
                    }
                } else {
                    if (strReplace.endsWith("被抢光")) {
                        break;
                    }
                    i12++;
                }
            }
        }
        if (!this.f38a) {
            return null;
        }
        parserModel.account = (this.c || this.d) ? "支付宝" : "微信钱包";
        detailEntityB.detailType = 1;
        parserModel.shop = "红包";
        parserModel.entity = detailEntityB;
        return parserModel;
    }

    public final void w(boolean z4, boolean z7) {
        this.c = z4;
        this.d = z7;
    }
}
