package h3;

import com.github.mikephil.charting.data.Entry;
import com.github.mikephil.charting.formatter.ValueFormatter;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class i extends ValueFormatter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6334a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final List f6335b;

    public /* synthetic */ i(List list, int i10) {
        this.f6334a = i10;
        this.f6335b = list;
    }
    public final String getFormattedValue(float f3) {
        switch (this.f6334a) {
            case 0:
                List<Entry> list = this.f6335b;
                if (list != null) {
                    for (Entry entry : list) {
                        if (f3 == entry.getX() && entry.getData() != null && (entry.getData() instanceof h)) {
                            return ((h) entry.getData()).f6333b;
                        }
                    }
                }
                return "";
            default:
                ArrayList arrayList = (ArrayList) this.f6335b;
                return (arrayList == null || f3 < 0.0f || f3 >= ((float) arrayList.size())) ? "" : (String) arrayList.get((int) f3);
        }
    }
}
