package h3;

import android.text.TextUtils;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.ledger.jz.chart.ChartListActivity;
import com.ledger.jz.entity.DetailEntity;
import com.github.mikephil.charting.components.MarkerView;
import com.github.mikephil.charting.data.Entry;
import com.github.mikephil.charting.highlight.Highlight;
import com.github.mikephil.charting.utils.MPPointF;

/* JADX INFO: loaded from: classes3.dex */
public final class d extends MarkerView {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final TextView f6324a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final TextView f6325b;
    public final TextView c;
    public final TextView d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final LinearLayout f6326e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final LinearLayout f6327f;
    public final LinearLayout g;

    public d(ChartListActivity chartListActivity, int i10) {
        super(chartListActivity, i10);
        this.f6325b = (TextView) findViewById(com.ledger.jz.R.id.tv_speeding);
        this.c = (TextView) findViewById(com.ledger.jz.R.id.tv_income);
        this.d = (TextView) findViewById(com.ledger.jz.R.id.tv_balance);
        this.f6324a = (TextView) findViewById(com.ledger.jz.R.id.tv_title);
        this.f6326e = (LinearLayout) findViewById(com.ledger.jz.R.id.layout_income);
        this.f6327f = (LinearLayout) findViewById(com.ledger.jz.R.id.layout_speeding);
        this.g = (LinearLayout) findViewById(com.ledger.jz.R.id.layout_balance);
    }
    public MPPointF getOffset() {
        return new MPPointF(-(getWidth() / 2), -2.14748365E9f);
    }
    public final void refreshContent(Entry entry, Highlight highlight) {
        if (entry.getData() != null && (entry.getData() instanceof c)) {
            c cVar = (c) entry.getData();
            this.f6324a.setText(cVar.f6322a);
            boolean zIsEmpty = TextUtils.isEmpty(cVar.c);
            LinearLayout linearLayout = this.f6326e;
            if (zIsEmpty) {
                linearLayout.setVisibility(8);
            } else {
                linearLayout.setVisibility(0);
                String str = cVar.c;
                TextView textView = this.c;
                textView.setText(str);
                textView.setTextColor(DetailEntity.q(getContext(), 1, 0, false));
            }
            boolean zIsEmpty2 = TextUtils.isEmpty(cVar.f6323b);
            LinearLayout linearLayout2 = this.f6327f;
            if (zIsEmpty2) {
                linearLayout2.setVisibility(8);
            } else {
                linearLayout2.setVisibility(0);
                String str2 = cVar.f6323b;
                TextView textView2 = this.f6325b;
                textView2.setText(str2);
                textView2.setTextColor(DetailEntity.q(getContext(), 0, 0, false));
            }
            boolean zIsEmpty3 = TextUtils.isEmpty(cVar.d);
            LinearLayout linearLayout3 = this.g;
            if (zIsEmpty3) {
                linearLayout3.setVisibility(8);
            } else {
                linearLayout3.setVisibility(0);
                this.d.setText(cVar.d);
            }
        }
        super.refreshContent(entry, highlight);
    }
}
