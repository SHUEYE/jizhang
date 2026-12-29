package d4;

import com.ledger.jz.setting.auto.billparser.e;
import android.text.TextUtils;
import androidx.lifecycle.MutableLiveData;
import com.ledger.jz.core.db.h;
import com.ledger.jz.entity.AccountBookEntity;
import com.ledger.jz.entity.AutoBookMapEntity;
import com.ledger.jz.entity.AutoBookMapEntity_;
import com.ledger.jz.entity.AutoRemarkMapEntity;
import com.ledger.jz.entity.AutoRemarkMapEntity_;
import com.ledger.jz.entity.DetailEntity;
import com.ledger.jz.setting.auto.parser.ParserModel;
import io.objectbox.query.Query;
import io.objectbox.query.QueryBuilder;
import java.util.ArrayList;
import com.ledger.jz.core.state.d;

/* JADX INFO: loaded from: classes3.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ParserModel f6126a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final DetailEntity f6127b;
    public final long c;
    public final String d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f6128e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f6129f;
    public final boolean g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f6130h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public ArrayList f6131i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f6132j = false;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final MutableLiveData f6133k = new MutableLiveData();

    public b(ParserModel parserModel, long j3, String str, String str2, int i10) {
        this.f6126a = parserModel;
        DetailEntity detailEntity = parserModel.entity;
        this.f6127b = detailEntity;
        this.c = j3;
        this.d = str;
        this.f6128e = str2;
        this.f6129f = i10;
        this.g = detailEntity.detailType == 1;
        this.f6130h = detailEntity.remark;
        int i11 = com.ledger.jz.core.state.d.S;
        if (i11 == 1) {
            detailEntity.remark = "";
        } else if (i11 == 2 && i10 == 0) {
            String str3 = parserModel.shop;
            if (!TextUtils.isEmpty(str3)) {
                QueryBuilder queryBuilderL = h.n(AutoRemarkMapEntity.class).l();
                queryBuilderL.equal(AutoRemarkMapEntity_.text, str3, QueryBuilder.StringOrder.CASE_SENSITIVE);
                queryBuilderL.order(AutoRemarkMapEntity_.useTime, 1);
                Query queryD = queryBuilderL.build();
                AutoRemarkMapEntity autoRemarkMapEntity = (AutoRemarkMapEntity) queryD.findFirst();
                queryD.close();
                if (autoRemarkMapEntity != null) {
                    detailEntity.remark = autoRemarkMapEntity.remark;
                }
            }
        }
        if (parserModel.account2 != null && parserModel.account == null) {
            parserModel.account = "";
        }
        if (j3 <= 0) {
            String str4 = parserModel.shop;
            long j4 = com.ledger.jz.core.state.d.I ? com.ledger.jz.core.state.d.s().a().id : com.ledger.jz.core.state.d.f9450h;
            if (j4 > 0) {
                AccountBookEntity accountBookEntity = (AccountBookEntity) h.n(AccountBookEntity.class).d(j4);
                if (accountBookEntity == null || accountBookEntity.isDelete) {
                    detailEntity.accountBook.setTarget(com.ledger.jz.core.state.d.s().a());
                } else {
                    detailEntity.accountBook.setTarget(accountBookEntity);
                }
            } else if (j4 == 0 || TextUtils.isEmpty(str4)) {
                detailEntity.accountBook.setTarget(com.ledger.jz.core.state.d.s().a());
            } else {
                QueryBuilder queryBuilderL2 = h.n(AutoBookMapEntity.class).l();
                queryBuilderL2.equal(AutoBookMapEntity_.text, str4, QueryBuilder.StringOrder.CASE_SENSITIVE);
                Query queryD2 = queryBuilderL2.build();
                AutoBookMapEntity autoBookMapEntity = (AutoBookMapEntity) queryD2.findFirst();
                queryD2.close();
                if (autoBookMapEntity == null || autoBookMapEntity.book.getTarget() == null || autoBookMapEntity.book.getTarget().isDelete) {
                    detailEntity.accountBook.setTarget(com.ledger.jz.core.state.d.s().a());
                } else {
                    detailEntity.accountBook.setTarget(autoBookMapEntity.book.getTarget());
                }
            }
            detailEntity.members.clear();
            detailEntity.members.add(h.o(detailEntity.accountBook.getTarget().id));
            e.r(detailEntity, parserModel.channel, parserModel.shop);
            e.q(detailEntity, parserModel.shop);
            e.p(detailEntity, parserModel.shop);
        }
    }

    public final long a() {
        return this.f6127b.accountBook.getTarget().id;
    }
}
