package com.cxincx.jz.setting.cycle.vm;

import androidx.annotation.Keep;
import d3.b;
import java.util.Calendar;
import java.util.Iterator;
import java.util.List;
import o1.h;

/* JADX INFO: loaded from: classes3.dex */
public class LegalWorkDayConfig {

    @Keep
    public List<String> holiday;

    @Keep
    public List<String> work;

    public static boolean a(Calendar calendar) {
        LegalWorkDayConfig legalWorkDayConfig = (LegalWorkDayConfig) com.cxincx.jz.utils.a.b(LegalWorkDayConfig.class, b.c("legal_work"));
        int i10 = calendar.get(7);
        if (i10 == 7 || i10 == 1) {
            if (legalWorkDayConfig == null || !k0.a.C(legalWorkDayConfig.work)) {
                return false;
            }
            String strV = h.v(calendar.getTimeInMillis());
            Iterator<String> it = legalWorkDayConfig.work.iterator();
            while (it.hasNext()) {
                if (strV.equals(it.next())) {
                }
            }
            return false;
        }
        if (legalWorkDayConfig != null && k0.a.C(legalWorkDayConfig.holiday)) {
            String strV2 = h.v(calendar.getTimeInMillis());
            Iterator<String> it2 = legalWorkDayConfig.holiday.iterator();
            while (it2.hasNext()) {
                if (strV2.equals(it2.next())) {
                    return false;
                }
            }
        }
        return true;
    }
}
