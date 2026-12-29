package t3;

import android.content.Context;
import com.cxincx.jz.chart.ChartListActivity;

/* JADX INFO: loaded from: classes3.dex */
public final class f extends b {
    public final /* synthetic */ int c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ f(Context context, int i10) {
        super(context, 3);
        this.c = i10;
    }
    public final int c() {
        switch (this.c) {
            case 0:
                return com.cxincx.jz.R.drawable.ic_chart_outline;
            case 1:
                return com.cxincx.jz.R.drawable.ic_action_chart_line;
            case 2:
                return com.cxincx.jz.R.drawable.ic_chart_outline;
            case 3:
                return com.cxincx.jz.R.drawable.ic_chart_outline;
            case 4:
                return com.cxincx.jz.R.drawable.ic_chart_outline;
            case 5:
                return com.cxincx.jz.R.drawable.ic_chart_outline;
            default:
                return com.cxincx.jz.R.drawable.ic_chart_outline;
        }
    }
    public final int d() {
        switch (this.c) {
            case 0:
                return 311;
            case 1:
                return 316;
            case 2:
                return 301;
            case 3:
                return 307;
            case 4:
                return 309;
            case 5:
                return 305;
            default:
                return 303;
        }
    }
    public final String e() {
        switch (this.c) {
            case 0:
                return this.f9028a.getString(com.cxincx.jz.R.string.chart_type_speeding_account);
            case 1:
                return this.f9028a.getString(com.cxincx.jz.R.string.chart_type_speeding_month);
            case 2:
                return this.f9028a.getString(com.cxincx.jz.R.string.chart_type_speeding_item);
            case 3:
                return this.f9028a.getString(com.cxincx.jz.R.string.chart_type_speeding_member);
            case 4:
                return this.f9028a.getString(com.cxincx.jz.R.string.chart_type_speeding_shop);
            case 5:
                return this.f9028a.getString(com.cxincx.jz.R.string.chart_type_speeding_tag);
            default:
                return this.f9028a.getString(com.cxincx.jz.R.string.chart_type_speeding);
        }
    }
    public final void g() {
        switch (this.c) {
            case 0:
                ChartListActivity.start(this.f9028a, com.cxincx.jz.R.string.chart_type_speeding_account);
                break;
            case 1:
                ChartListActivity.start(this.f9028a, com.cxincx.jz.R.string.chart_type_speeding_month);
                break;
            case 2:
                ChartListActivity.start(this.f9028a, com.cxincx.jz.R.string.chart_type_speeding_item);
                break;
            case 3:
                ChartListActivity.start(this.f9028a, com.cxincx.jz.R.string.chart_type_speeding_member);
                break;
            case 4:
                ChartListActivity.start(this.f9028a, com.cxincx.jz.R.string.chart_type_speeding_shop);
                break;
            case 5:
                ChartListActivity.start(this.f9028a, com.cxincx.jz.R.string.chart_type_speeding_tag);
                break;
            default:
                ChartListActivity.start(this.f9028a, com.cxincx.jz.R.string.chart_type_speeding);
                break;
        }
    }
}
