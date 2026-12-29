// Modified for the free edition: billing flows removed; bookkeeping and backup retained.
package com.ledger.jz.setting.auto.service;

import com.ledger.jz.setting.auto.billparser.i;
import androidx.annotation.Keep;
import com.ledger.base.activity.BaseApplication;
import com.ledger.jz.utils.a;
import java.util.ArrayList;
import java.util.Objects;
import com.ledger.jz.core.state.d;

/* JADX INFO: loaded from: classes3.dex */
@Keep
public class AutoConfig {
    public ArrayList<String> pkgWx;
    public boolean wx = true;
    public boolean ali = true;
    public boolean ysf = true;
    public boolean tb = true;
    public boolean tm = true;
    public boolean pdd = true;
    public boolean mt = true;
    public boolean mtwm = true;
    public boolean mtyx = true;
    public boolean dzdp = true;
    public boolean jd = true;
    public boolean jdjr = true;
    public boolean jdwm = true;
    public boolean dy = true;
    public boolean dyjs = true;
    public boolean dyhs = true;
    public boolean szrmb = true;
    public boolean dysc = true;
    public boolean wsbank = true;
    public boolean dss = true;

    public static int getAppIcon(String str) {
        if (i.C(str)) {
            return com.ledger.jz.R.drawable.ic_channel_wechat;
        }
        if ("com.eg.android.AlipayGphone".equals(str)) {
            return com.ledger.jz.R.drawable.ic_channel_alipay;
        }
        if ("com.unionpay".equals(str)) {
            return com.ledger.jz.R.drawable.ic_ysf;
        }
        if ("com.taobao.taobao".equals(str)) {
            return com.ledger.jz.R.drawable.ic_taobao;
        }
        if ("com.tmall.wireless".equals(str)) {
            return com.ledger.jz.R.drawable.ic_tianmao;
        }
        if ("com.xunmeng.pinduoduo".equals(str)) {
            return com.ledger.jz.R.drawable.ic_pdd;
        }
        if ("com.sankuai.meituan".equals(str)) {
            return com.ledger.jz.R.drawable.ic_meituan;
        }
        if ("com.sankuai.meituan.takeoutnew".equals(str)) {
            return com.ledger.jz.R.drawable.bank_mt;
        }
        if ("com.sankuai.youxuan".equals(str)) {
            return com.ledger.jz.R.drawable.ic_app_mtyx;
        }
        if ("com.jingdong.app.mall".equals(str) || "com.jd.jrapp".equals(str) || "com.jd.waimai".equals(str)) {
            return com.ledger.jz.R.drawable.bank_jd;
        }
        if (com.ledger.jz.setting.auto.billparser.f.E(str)) {
            return com.ledger.jz.R.drawable.bank_dy;
        }
        if ("cn.gov.pbc.dcep".equals(str)) {
            return com.ledger.jz.R.drawable.ic_bank_szrmb;
        }
        if ("com.dianping.v1".equals(str)) {
            return com.ledger.jz.R.drawable.ic_app_dzdp;
        }
        return "com.mybank.android.phone".equals(str) ? com.ledger.jz.R.drawable.bank_wanshang : com.ledger.jz.R.drawable.ic_logo;
    }

    public static String getAppName(String str) {
        if (i.C(str)) {
            return BaseApplication.f1092a.getString(com.ledger.jz.R.string.auto_config_wx);
        }
        if ("com.eg.android.AlipayGphone".equals(str)) {
            return BaseApplication.f1092a.getString(com.ledger.jz.R.string.auto_config_ali);
        }
        if ("com.unionpay".equals(str)) {
            return BaseApplication.f1092a.getString(com.ledger.jz.R.string.auto_config_ysf);
        }
        if ("com.taobao.taobao".equals(str)) {
            return BaseApplication.f1092a.getString(com.ledger.jz.R.string.auto_config_tb);
        }
        if ("com.tmall.wireless".equals(str)) {
            return BaseApplication.f1092a.getString(com.ledger.jz.R.string.auto_config_tm);
        }
        if ("com.xunmeng.pinduoduo".equals(str)) {
            return BaseApplication.f1092a.getString(com.ledger.jz.R.string.auto_config_pdd);
        }
        if ("com.sankuai.meituan".equals(str)) {
            return BaseApplication.f1092a.getString(com.ledger.jz.R.string.auto_config_mt);
        }
        if ("com.sankuai.meituan.takeoutnew".equals(str)) {
            return BaseApplication.f1092a.getString(com.ledger.jz.R.string.auto_config_mtwm);
        }
        if ("com.sankuai.youxuan".equals(str)) {
            return BaseApplication.f1092a.getString(com.ledger.jz.R.string.auto_config_mtyx);
        }
        if ("com.dianping.v1".equals(str)) {
            return BaseApplication.f1092a.getString(com.ledger.jz.R.string.auto_config_dzdp);
        }
        if ("com.jingdong.app.mall".equals(str)) {
            return BaseApplication.f1092a.getString(com.ledger.jz.R.string.auto_config_jd);
        }
        if ("com.jd.jrapp".equals(str)) {
            return BaseApplication.f1092a.getString(com.ledger.jz.R.string.auto_config_jdjr);
        }
        if ("com.jd.waimai".equals(str)) {
            return BaseApplication.f1092a.getString(com.ledger.jz.R.string.auto_config_jdwm);
        }
        if ("com.ss.android.ugc.aweme".equals(str)) {
            return BaseApplication.f1092a.getString(com.ledger.jz.R.string.auto_config_dy);
        }
        if ("com.ss.android.ugc.lifeservices".equals(str)) {
            return BaseApplication.f1092a.getString(com.ledger.jz.R.string.auto_config_dss);
        }
        if ("com.ss.android.ugc.aweme.lite".equals(str)) {
            return BaseApplication.f1092a.getString(com.ledger.jz.R.string.auto_config_dyjs);
        }
        if ("com.ss.android.ugc.livelite".equals(str)) {
            return BaseApplication.f1092a.getString(com.ledger.jz.R.string.auto_config_dysc);
        }
        if ("com.ss.android.ugc.live".equals(str)) {
            return BaseApplication.f1092a.getString(com.ledger.jz.R.string.auto_config_dyhs);
        }
        if ("cn.gov.pbc.dcep".equals(str)) {
            return BaseApplication.f1092a.getString(com.ledger.jz.R.string.auto_config_szrmb);
        }
        if ("scheme".equals(str)) {
            return BaseApplication.f1092a.getString(com.ledger.jz.R.string.scheme);
        }
        return "com.mybank.android.phone".equals(str) ? BaseApplication.f1092a.getString(com.ledger.jz.R.string.auto_config_wsbank) : "";
    }

    public static AutoConfig getInstance() {
        AutoConfig autoConfig = (AutoConfig) a.b(AutoConfig.class, d.q("auto_config", ""));
        return autoConfig == null ? new AutoConfig() : autoConfig;
    }

    public static void save(AutoConfig autoConfig) {
        d.A(a.f(autoConfig), "auto_config");
        i.G(autoConfig);
    }

    public String[] getSupportPackages() {
        ArrayList arrayList = new ArrayList();
        if (this.wx) {
            arrayList.add("com.tencent.mm");
            if (k0.a.C(this.pkgWx)) {
                arrayList.addAll(this.pkgWx);
            }
        }
        if (this.ali) {
            arrayList.add("com.eg.android.AlipayGphone");
        }
        if (this.wsbank) {
            arrayList.add("com.mybank.android.phone");
        }
        if (this.ysf) {
            arrayList.add("com.unionpay");
        }
        if (this.pdd) {
            arrayList.add("com.xunmeng.pinduoduo");
        }
        if (this.mt) {
            arrayList.add("com.sankuai.meituan");
        }
        if (this.mtwm) {
            arrayList.add("com.sankuai.meituan.takeoutnew");
        }
        if (this.mtyx) {
            arrayList.add("com.sankuai.youxuan");
        }
        if (this.dzdp) {
            arrayList.add("com.dianping.v1");
        }
        if (this.jd) {
            arrayList.add("com.jingdong.app.mall");
        }
        if (this.jdjr) {
            arrayList.add("com.jd.jrapp");
        }
        if (this.jdwm) {
            arrayList.add("com.jd.waimai");
        }
        if (this.dy) {
            arrayList.add("com.ss.android.ugc.aweme");
        }
        if (this.dyjs) {
            arrayList.add("com.ss.android.ugc.aweme.lite");
        }
        if (this.dyhs) {
            arrayList.add("com.ss.android.ugc.live");
        }
        if (this.dysc) {
            arrayList.add("com.ss.android.ugc.livelite");
        }
        if (this.dss) {
            arrayList.add("com.ss.android.ugc.lifeservices");
        }
        if (this.szrmb) {
            arrayList.add("cn.gov.pbc.dcep");
        }
        return k0.a.L(arrayList);
    }

    public boolean isEqual(AutoConfig autoConfig) {
        return this.wx == autoConfig.wx && this.ali == autoConfig.ali && this.wsbank == autoConfig.wsbank && this.ysf == autoConfig.ysf && this.tb == autoConfig.tb && this.tm == autoConfig.tm && this.pdd == autoConfig.pdd && this.mt == autoConfig.mt && this.mtwm == autoConfig.mtwm && this.mtyx == autoConfig.mtyx && this.dzdp == autoConfig.dzdp && this.jd == autoConfig.jd && this.jdjr == autoConfig.jdjr && this.jdwm == autoConfig.jdwm && this.dy == autoConfig.dy && this.dyjs == autoConfig.dyjs && this.dyhs == autoConfig.dyhs && this.dysc == autoConfig.dysc && this.dss == autoConfig.dss && this.szrmb == autoConfig.szrmb && Objects.equals(this.pkgWx, autoConfig.pkgWx);
    }
}
