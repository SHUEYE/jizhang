package com.loper7.date_time_picker.controller;

import b9.b;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public interface DateTimeInterface {

    public static final class DefaultImpls {
        public static /* synthetic */ void setOnDateTimeChangedListener$default(DateTimeInterface dateTimeInterface, b bVar, int i10, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setOnDateTimeChangedListener");
            }
            if ((i10 & 1) != 0) {
                bVar = null;
            }
            dateTimeInterface.setOnDateTimeChangedListener(bVar);
        }

        /* JADX DEBUG: Multi-variable search result rejected for r0v0, resolved type: com.loper7.date_time_picker.controller.DateTimeInterface */
        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ void setWrapSelectorWheel$default(DateTimeInterface dateTimeInterface, List list, boolean z4, int i10, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setWrapSelectorWheel");
            }
            if ((i10 & 1) != 0) {
                list = null;
            }
            if ((i10 & 2) != 0) {
                z4 = true;
            }
            dateTimeInterface.setWrapSelectorWheel(list, z4);
        }
    }

    long getMillisecond();

    void setDefaultMillisecond(long j3);

    void setMaxMillisecond(long j3);

    void setMinMillisecond(long j3);

    void setOnDateTimeChangedListener(b bVar);

    void setWrapSelectorWheel(List<Integer> list, boolean z4);
}
