package com.cxincx.jz.entity;

import io.objectbox.annotation.Entity;
import java.util.Calendar;
import java.util.Date;

/* JADX INFO: loaded from: classes3.dex */
@Entity
public class CreditManageFeeEntity {
    public static final int TYPE_AMOUNT = 1;
    public static final int TYPE_COUNT = 0;
    public static final int TYPE_MONTH = 2;
    public long accountId;
    public long id;
    public Date startTime;
    public int type;
    public double value;

    public final Date a() {
        Date dateO;
        Calendar calendar = Calendar.getInstance();
        long timeInMillis = calendar.getTimeInMillis();
        Date date = this.startTime;
        if (date != null) {
            calendar.setTime(date);
        }
        do {
            dateO = com.cxincx.jz.setting.cycle.m.o(calendar.getTime());
            calendar.add(1, 1);
        } while (calendar.getTimeInMillis() <= timeInMillis);
        return dateO;
    }
}
