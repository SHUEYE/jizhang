package com.loper7.date_time_picker.utils.lunar;

import com.loper7.date_time_picker.ext.CalendarExtKt;
import java.util.Calendar;
import java.util.GregorianCalendar;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.k;

/* JADX INFO: loaded from: classes4.dex */
public final class Lunar {
    public static final Companion Companion = new Companion(null);
    private int day;
    private int hour;
    private boolean isLeapMonth;
    private int minute;
    private int month;
    private int seconds;
    private int year;

    public static final class Companion {
        private Companion() {
        }

        /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x0000: CONSTRUCTOR  A[MD:():void (m)] call: com.loper7.date_time_picker.utils.lunar.Lunar.Companion.<init>():void type: THIS */
        public /* synthetic */ Companion(Object gVar) {
            this();
        }

        public static /* synthetic */ Lunar getInstance$default(Companion companion, Calendar calendar, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                calendar = Calendar.getInstance();
                k.d(calendar, "getInstance()");
            }
            return companion.getInstance(calendar);
        }

        public final Lunar getInstance(long j3) {
            Calendar calendar = Calendar.getInstance();
            calendar.setTimeInMillis(j3);
            return getInstance(calendar);
        }

        /* JADX WARN: Code duplicated, block: B:35:0x007d  */
        /* JADX WARN: Code duplicated, block: B:37:0x0084 A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:39:0x0087 A[LOOP:0: B:17:0x0059->B:39:0x0087, LOOP_END] */
        /* JADX WARN: Code duplicated, block: B:43:0x0089 A[EDGE_INSN: B:43:0x0089->B:40:0x0089 BREAK  A[LOOP:0: B:17:0x0059->B:39:0x0087], SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:44:0x0072 A[SYNTHETIC] */
        public final Lunar getInstance(Calendar calendar) {
            int i10;
            int i11;
            int i12;
            boolean z4;
            int i13;
            int i14 = 0;
            int i15 = 0;
            int i16;
            boolean z7;
            k.e(calendar, "calendar");
            if (!hasLunarInfo(calendar)) {
                return null;
            }
            int i17 = calendar.get(1);
            int i18 = calendar.get(11);
            int maxDayAtYear = calendar.get(6) - 1;
            LunarConstants lunarConstants = LunarConstants.INSTANCE;
            int i19 = lunarConstants.getLUNAR_TABLE()[i17 - 1899];
            int i20 = i19 & 255;
            if (i20 > maxDayAtYear) {
                i10 = i17 - 1;
                maxDayAtYear += CalendarExtKt.getMaxDayAtYear(new GregorianCalendar(), i10);
                i11 = lunarConstants.getLUNAR_TABLE()[i17 - 1900];
                i20 = i11 & 255;
            } else {
                i10 = i17;
                i11 = i19;
            }
            int i21 = (maxDayAtYear - i20) + 1;
            int i22 = (i11 >> 8) & 15;
            int i23 = i22 > 0 ? 13 : 12;
            int i24 = 0;
            if (i23 > 0) {
                int i25 = 0;
                while (true) {
                    int i26 = i25 + 1;
                    if (1 > i22 || i22 > i25) {
                        i14 = 24 - i25;
                    } else {
                        if (i25 == i22) {
                            i15 = i11 >> 12;
                        } else {
                            i14 = 25 - i25;
                        }
                        i16 = (i15 & 1) + 29;
                        i21 -= i16;
                        if (i21 <= 0) {
                            int i27 = i21 + i16;
                            if (1 <= i22 || i22 > i25) {
                                z7 = false;
                                i24 = i26;
                            } else {
                                z7 = i25 == i22;
                                i24 = i25;
                            }
                            z4 = z7;
                            i12 = 13;
                            i13 = i27;
                        } else {
                            if (i26 >= i23) {
                                break;
                            }
                            i25 = i26;
                        }
                    }
                    i15 = i11 >> i14;
                    i16 = (i15 & 1) + 29;
                    i21 -= i16;
                    if (i21 <= 0) {
                        int i28 = i21 + i16;
                        if (1 <= i22) {
                            z7 = false;
                            i24 = i26;
                        } else {
                            z7 = false;
                            i24 = i26;
                        }
                        z4 = z7;
                        i12 = 13;
                        i13 = i28;
                    } else {
                        if (i26 >= i23) {
                            break;
                        }
                        i25 = i26;
                    }
                }
                i12 = 13;
                z4 = false;
                i13 = 0;
            } else {
                i12 = 13;
                z4 = false;
                i13 = 0;
            }
            return new Lunar(i10, i24, z4, i13, i18, calendar.get(12), calendar.get(i12));
        }

        public final boolean hasLunarInfo(Calendar calendar) {
            k.e(calendar, "calendar");
            try {
                int i10 = calendar.get(1);
                int i11 = calendar.get(6) - 1;
                int i12 = i10 - 1899;
                if (i12 >= 0) {
                    LunarConstants lunarConstants = LunarConstants.INSTANCE;
                    if (i12 < lunarConstants.getLUNAR_TABLE().length) {
                        if ((lunarConstants.getLUNAR_TABLE()[i12] & 255) > i11) {
                            i10--;
                        }
                        return i10 >= 1899;
                    }
                }
                return false;
            } catch (Throwable th) {
                th.printStackTrace();
                return false;
            }
        }
    }

    public Lunar(int i10, int i11, boolean z4, int i12, int i13, int i14, int i15) {
        this.year = i10;
        this.month = i11;
        this.isLeapMonth = z4;
        this.day = i12;
        this.hour = i13;
        this.minute = i14;
        this.seconds = i15;
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof Lunar)) {
            Lunar lunar = (Lunar) obj;
            if (lunar.year == this.year && lunar.month == this.month && lunar.isLeapMonth == this.isLeapMonth) {
                return true;
            }
        }
        return false;
    }

    public final int getDay() {
        return this.day;
    }

    public final String getDayName() {
        return LunarConstants.INSTANCE.getLUNAR_DAY_NAMES()[this.day - 1];
    }

    public final int getHour() {
        return this.hour;
    }

    public final String getHourName() {
        return k.i("时", LunarConstants.INSTANCE.getLUNAR_DZ()[((this.hour + 1) / 2) % 12]);
    }

    public final int getMaxDayInMonth() {
        int i10 = LunarConstants.INSTANCE.getLUNAR_TABLE()[this.year - 1899];
        return ((this.isLeapMonth ? i10 >> 12 : i10 >> (25 - this.month)) & 1) + 29;
    }

    public final int getMinute() {
        return this.minute;
    }

    public final int getMonth() {
        return this.month;
    }

    public final String getMonthName() {
        return k.i(LunarConstants.INSTANCE.getLUNAR_MONTH_NAMES()[this.month - 1], this.isLeapMonth ? "闰" : "");
    }

    public final int getSeconds() {
        return this.seconds;
    }

    public final int getYear() {
        return this.year;
    }

    public final String getYearName() {
        LunarConstants lunarConstants = LunarConstants.INSTANCE;
        return lunarConstants.getLUNAR_TG()[(this.year - 4) % 10] + lunarConstants.getLUNAR_DZ()[(this.year - 4) % 12] + (char) 24180;
    }

    public final boolean isLeapMonth() {
        return this.isLeapMonth;
    }

    public final void setDay(int i10) {
        this.day = i10;
    }

    public final void setHour(int i10) {
        this.hour = i10;
    }

    public final void setLeapMonth(boolean z4) {
        this.isLeapMonth = z4;
    }

    public final void setMinute(int i10) {
        this.minute = i10;
    }

    public final void setMonth(int i10) {
        this.month = i10;
    }

    public final void setSeconds(int i10) {
        this.seconds = i10;
    }

    public final void setYear(int i10) {
        this.year = i10;
    }

    public String toString() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("year", Integer.valueOf(this.year));
        linkedHashMap.put("month", Integer.valueOf(this.month));
        linkedHashMap.put("day", Integer.valueOf(this.day));
        linkedHashMap.put("hour", Integer.valueOf(this.hour));
        linkedHashMap.put("minute", Integer.valueOf(this.minute));
        linkedHashMap.put("seconds", Integer.valueOf(this.seconds));
        linkedHashMap.put("isLeapMonth", Boolean.valueOf(this.isLeapMonth));
        linkedHashMap.put("yearName", getYearName());
        linkedHashMap.put("monthName", getMonthName());
        linkedHashMap.put("dayName", getDayName());
        linkedHashMap.put("hourName", getHourName());
        return linkedHashMap.toString();
    }
}
