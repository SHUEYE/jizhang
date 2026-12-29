package h3;

import com.github.mikephil.charting.data.BarEntry;
import com.github.mikephil.charting.data.Entry;
import com.github.mikephil.charting.formatter.ValueFormatter;

/* JADX INFO: loaded from: classes3.dex */
public final class g extends ValueFormatter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f6330a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f6331b = false;
    public final String getBarLabel(BarEntry barEntry) {
        double dDoubleValue;
        if (barEntry.getData() == null) {
            dDoubleValue = barEntry.getY();
        } else if (barEntry.getData() instanceof Double) {
            dDoubleValue = ((Double) barEntry.getData()).doubleValue();
        } else {
            dDoubleValue = barEntry.getData() instanceof h ? ((h) barEntry.getData()).c : 0.0d;
        }
        if (this.f6331b && dDoubleValue == 0.0d) {
            return "";
        }
        return (this.f6330a && barEntry.getData() != null && (barEntry.getData() instanceof h) && ((h) barEntry.getData()).f6332a) ? com.cxincx.jz.utils.b.e(dDoubleValue * (-1.0d)) : com.cxincx.jz.utils.b.e(dDoubleValue);
    }
    public final String getFormattedValue(float f3) {
        return com.cxincx.jz.utils.b.e(f3);
    }
    public final String getPointLabel(Entry entry) {
        return (!(this.f6331b && entry.getY() == 0.0f) && entry.getData() != null && (entry.getData() instanceof h) && ((h) entry.getData()).f6332a) ? com.cxincx.jz.utils.b.e(entry.getY()) : "";
    }
}
