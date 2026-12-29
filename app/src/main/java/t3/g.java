package t3;

import android.content.Context;
import com.cxincx.jz.chart.ChartListActivity;

/* JADX INFO: loaded from: classes3.dex */
public final class g extends b {
    public final /* synthetic */ int c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ g(Context context, int i10) {
        super(context, 0);
        this.c = i10;
    }
    public final int c() {
        switch (this.c) {
            case 0:
                break;
            case 1:
                break;
        }
        return com.cxincx.jz.R.drawable.ic_action_chart_line;
    }
    public final int d() {
        switch (this.c) {
            case 0:
                return 313;
            case 1:
                return 314;
            default:
                return 315;
        }
    }
    public final String e() {
        switch (this.c) {
            case 0:
                return this.f9028a.getString(com.cxincx.jz.R.string.chart_type_balance_day);
            case 1:
                return this.f9028a.getString(com.cxincx.jz.R.string.chart_type_balance);
            default:
                return this.f9028a.getString(com.cxincx.jz.R.string.chart_type_balance_year);
        }
    }
    public final void g() {
        switch (this.c) {
            case 0:
                ChartListActivity.start(this.f9028a, com.cxincx.jz.R.string.chart_type_balance_day);
                break;
            case 1:
                ChartListActivity.start(this.f9028a, com.cxincx.jz.R.string.chart_type_balance);
                break;
            default:
                ChartListActivity.start(this.f9028a, com.cxincx.jz.R.string.chart_type_balance_year);
                break;
        }
    }
}
