package h3;

import android.widget.TextView;
import com.cxincx.jz.account.AccountChartActivity;
import com.cxincx.jz.entity.DetailEntity;
import com.github.mikephil.charting.components.MarkerView;
import com.github.mikephil.charting.data.Entry;
import com.github.mikephil.charting.highlight.Highlight;
import com.github.mikephil.charting.utils.MPPointF;

/* JADX INFO: loaded from: classes3.dex */
public final class a extends MarkerView {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final TextView f6320a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final TextView f6321b;
    public final TextView c;

    public a(AccountChartActivity accountChartActivity, int i10) {
        super(accountChartActivity, i10);
        this.f6321b = (TextView) findViewById(com.cxincx.jz.R.id.tv_balance);
        this.f6320a = (TextView) findViewById(com.cxincx.jz.R.id.tv_title);
        this.c = (TextView) findViewById(com.cxincx.jz.R.id.tv_change);
    }
    public MPPointF getOffset() {
        return new MPPointF(-(getWidth() / 2), -2.14748365E9f);
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0067  */
    public final void refreshContent(Entry entry, Highlight highlight) {
        Object data = entry.getData();
        TextView textView = this.f6321b;
        TextView textView2 = this.f6320a;
        TextView textView3 = this.c;
        if (data != null) {
            Object data2 = entry.getData();
            if (data2 instanceof h) {
                w0.d dVar = ((h) data2).d;
                if (com.cxincx.jz.account.vm.e.h(dVar)) {
                    textView2.setText(dVar.f9213b);
                    textView.setText(dVar.c);
                    textView3.setText(dVar.d);
                    if (dVar.d.startsWith("+")) {
                        textView3.setTextColor(DetailEntity.q(getContext(), 1, 0, false));
                    } else if (dVar.d.startsWith("-")) {
                        textView3.setTextColor(DetailEntity.q(getContext(), 0, 0, false));
                    } else {
                        textView3.setTextColor(com.cxincx.jz.core.util.c.j(getContext()));
                    }
                } else {
                    textView2.setText(com.cxincx.jz.R.string.empty_data);
                    textView.setText("- -");
                    textView3.setText("- -");
                    textView3.setTextColor(com.cxincx.jz.core.util.c.j(getContext()));
                }
            } else {
                textView2.setText(com.cxincx.jz.R.string.empty_data);
                textView.setText("- -");
                textView3.setText("- -");
                textView3.setTextColor(com.cxincx.jz.core.util.c.j(getContext()));
            }
        } else {
            textView2.setText(com.cxincx.jz.R.string.empty_data);
            textView.setText("- -");
            textView3.setText("- -");
            textView3.setTextColor(com.cxincx.jz.core.util.c.j(getContext()));
        }
        super.refreshContent(entry, highlight);
    }
}
