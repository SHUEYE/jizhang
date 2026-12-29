package n4;

import com.cxincx.jz.core.db.h;
import com.cxincx.jz.entity.AccountBookEntity;
import com.cxincx.jz.entity.DetailEntity;
import com.cxincx.jz.setting.currency.c;
import java.util.ArrayList;
import java.util.Iterator;
import com.cxincx.jz.core.state.d;

/* JADX INFO: loaded from: classes3.dex */
public final class a implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7763a;

    public a(int i10) {
        this.f7763a = i10;
    }
    public final void run() {
        ArrayList arrayListG = h.n(DetailEntity.class).g();
        Iterator it = arrayListG.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            int i10 = this.f7763a;
            if (!zHasNext) {
                h.n(DetailEntity.class).k(arrayListG);
                AccountBookEntity accountBookEntityA = d.s().a();
                accountBookEntityA.currency = i10;
                h.n(AccountBookEntity.class).j(accountBookEntityA);
                return;
            }
            DetailEntity detailEntity = (DetailEntity) it.next();
            if (detailEntity.currencyAmount == 0.0d) {
                double d = detailEntity.amount;
                if (d != 0.0d) {
                    detailEntity.currencyAmount = d;
                }
            }
            double dH = c.h(i10, detailEntity);
            detailEntity.amount = dH;
            double d7 = detailEntity.refundAmount;
            if (d7 > 0.0d) {
                double d10 = detailEntity.currencyAmount;
                if (d10 > 0.0d) {
                    if (detailEntity.refundCurrencyAmount == 0.0d) {
                        detailEntity.refundCurrencyAmount = d7;
                    }
                    if (detailEntity.currency == i10) {
                        detailEntity.refundAmount = detailEntity.refundCurrencyAmount;
                    } else {
                        detailEntity.refundAmount = com.cxincx.jz.core.util.d.A((detailEntity.refundCurrencyAmount * dH) / d10);
                    }
                }
            }
            double d11 = detailEntity.bxAmount;
            if (d11 > 0.0d) {
                double d12 = detailEntity.currencyAmount;
                if (d12 > 0.0d) {
                    if (detailEntity.bxCurrencyAmount == 0.0d) {
                        detailEntity.bxCurrencyAmount = d11;
                    }
                    if (detailEntity.currency == i10) {
                        detailEntity.bxAmount = detailEntity.bxCurrencyAmount;
                    } else {
                        detailEntity.bxAmount = com.cxincx.jz.core.util.d.A((detailEntity.bxCurrencyAmount * detailEntity.amount) / d12);
                    }
                }
            }
        }
    }
}
