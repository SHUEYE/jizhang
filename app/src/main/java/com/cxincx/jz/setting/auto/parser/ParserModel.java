package com.cxincx.jz.setting.auto.parser;

import com.cxincx.jz.setting.auto.billparser.g;
import androidx.annotation.Keep;
import androidx.appcompat.app.f;
import com.cxincx.jz.entity.DetailEntity;
import com.cxincx.jz.setting.auto.service.AutoConfig;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
@Keep
public class ParserModel {
    public String account;
    public String account2;
    public String channel;
    public transient DetailEntity entity;
    public String error;
    public List<g> multiAccount;
    public String shop;
    public double handlingFee = 0.0d;
    public boolean outIncludeHandlingFee = false;
    public double interest = 0.0d;
    public boolean isSamePay = false;

    public ParserModel(String str) {
        if (str != null) {
            this.channel = AutoConfig.getAppName(str);
        }
    }

    public String getString(int i10, boolean z4, boolean z7) {
        if (z4) {
            return i10 + "#" + this.shop + "#" + this.entity.amount + "#" + this.entity.time + "#" + this.handlingFee + "#" + this.outIncludeHandlingFee + "#" + this.interest + "#" + this.isSamePay;
        }
        String str = i10 + "#" + this.account + "#" + this.account2 + "#" + this.shop + "#" + this.entity.amount + "#" + this.entity.time + "#" + this.handlingFee + "#" + this.outIncludeHandlingFee + "#" + this.interest + "#" + this.isSamePay;
        if (!z7) {
            return str;
        }
        StringBuilder sbW = f.w(str, "#");
        sbW.append(this.entity.remark);
        return sbW.toString();
    }

    public String toString() {
        String str;
        StringBuilder sb = new StringBuilder("ParserModel{channel='");
        sb.append(this.channel);
        sb.append("', account='");
        sb.append(this.account);
        sb.append("', account2='");
        sb.append(this.account2);
        sb.append("', multiAccount=");
        sb.append(this.multiAccount);
        sb.append(", shop='");
        sb.append(this.shop);
        sb.append("', entity=");
        if (this.entity == null) {
            str = "null";
        } else {
            str = this.entity.amount + " " + this.entity.remark;
        }
        sb.append(str);
        sb.append(", handlingFee=");
        sb.append(this.handlingFee);
        sb.append(", outIncludeHandlingFee=");
        sb.append(this.outIncludeHandlingFee);
        sb.append(", interest=");
        sb.append(this.interest);
        sb.append(", isSamePay=");
        sb.append(this.isSamePay);
        sb.append(", error='");
        return f.q(sb, this.error, "'}");
    }
}
