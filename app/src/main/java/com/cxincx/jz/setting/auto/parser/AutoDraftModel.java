package com.cxincx.jz.setting.auto.parser;

import androidx.annotation.Keep;
import com.cxincx.jz.core.db.h;
import com.cxincx.jz.entity.DetailEntity;
import java.util.Date;
import com.cxincx.jz.core.state.d;

/* JADX INFO: loaded from: classes3.dex */
@Keep
public class AutoDraftModel {
    public double amount;
    public ParserModel data;
    public int detailType;
    public double preferentialAmount;
    public String remark;
    public long time;

    public ParserModel init() {
        this.data.entity = new DetailEntity();
        this.data.entity.accountBook.setTarget(d.s().a());
        DetailEntity detailEntity = this.data.entity;
        detailEntity.detailType = this.detailType;
        detailEntity.members.add(h.p());
        DetailEntity detailEntity2 = this.data.entity;
        detailEntity2.from = 2;
        detailEntity2.remark = this.remark;
        detailEntity2.C(this.amount, 0);
        this.data.entity.time = new Date(this.time);
        ParserModel parserModel = this.data;
        parserModel.entity.preferentialAmount = this.preferentialAmount;
        return parserModel;
    }
}
