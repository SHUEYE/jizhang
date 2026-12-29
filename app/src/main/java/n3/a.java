package n3;

import android.text.TextUtils;
import com.ledger.jz.core.db.h;
import com.ledger.jz.core.db.m;
import com.ledger.jz.detail.vm.DetailCreateActivityViewModel;
import com.ledger.jz.entity.AccountBookEntity;
import com.ledger.jz.entity.AccountBookEntity_;
import com.ledger.jz.entity.ConfigEntity;
import com.ledger.jz.entity.DetailEntity;
import com.ledger.jz.setting.auto.parser.ParserModel;
import com.hjq.toast.Toaster;
import io.objectbox.query.Query;
import io.objectbox.query.QueryBuilder;
import j7.c;
import java.util.ArrayList;
import java.util.Date;
import kotlin.reflect.w;
import com.ledger.jz.core.state.d;

/* JADX INFO: loaded from: classes3.dex */
public final class a {
    public android.net.Uri f7763a;
    public android.content.Context f7764b;
    public a() {}
    public a(android.content.Context ctx, android.net.Uri uri) { this.f7764b = ctx; this.f7763a = uri; }
    public String e(String key, String def) { try { String v = f7763a != null ? f7763a.getQueryParameter(key) : null; return v != null ? v : def; } catch (Exception ex) { return def; } }

    public static void g(a aVar, String[] strArr, String str) {
        s4.a.d = 0;
        s4.a.g = false;
        s4.a.c = -1L;
        String[] strArr2 = new String[14];
        strArr2[0] = "类型";
        ArrayList arrayList = new ArrayList();
        s4.a.f8965f = arrayList;
        arrayList.add(strArr2);
        s4.a.f8965f.add(strArr);
        if (TextUtils.isEmpty(str)) {
            s4.a.f8964e = d.c();
        } else {
            QueryBuilder queryBuilderL = h.n(AccountBookEntity.class).l();
            queryBuilderL.equal(AccountBookEntity_.name, str, QueryBuilder.StringOrder.CASE_SENSITIVE);
            Query queryD = queryBuilderL.build();
            AccountBookEntity accountBookEntity = (AccountBookEntity) queryD.findFirst();
            queryD.close();
            s4.a.f8964e = accountBookEntity == null ? d.c() : accountBookEntity.id;
        }
        ArrayList arrayListL = s4.d.a().l();
        s4.a.f8965f = null;
        w.E("release import data");
        if (arrayListL == null || arrayListL.size() != 1) {
            Toaster.show(com.ledger.jz.R.string.scheme_error);
            return;
        }
        DetailEntity detailEntity = (DetailEntity) arrayListL.get(0);
        String strVerifyDetailEntity = DetailCreateActivityViewModel.verifyDetailEntity(detailEntity);
        if (strVerifyDetailEntity != null) {
            Toaster.show((CharSequence) strVerifyDetailEntity);
            return;
        }
        ConfigEntity configEntityS = d.s();
        int i10 = configEntityS.usc + 1;
        configEntityS.usc = i10;
        if (i10 <= s5.a.r()) {
            h.n(ConfigEntity.class).j(configEntityS);
        }
        c.a("save detail");
        detailEntity.id = 0L;
        detailEntity.from = 8;
        m.j(detailEntity, 0.0d, false, 0.0d, true);
        Toaster.show(com.ledger.jz.R.string.save_success);
    }

    /* JADX WARN: Code duplicated, block: B:4:0x0033  */
    public ParserModel h() {
        ParserModel parserModel = new ParserModel(null);
        DetailEntity detailEntity = new DetailEntity();
        detailEntity.accountBook.setTarget(d.s().a());
        detailEntity.members.add(h.p());
        int i10 = 2;
        detailEntity.from = 2;
        String strE = e("type", "支出");
        if ("支出".equals(strE)) {
            i10 = 0;
        } else if ("收入".equals(strE)) {
            i10 = 1;
        } else if (!"转账".equals(strE)) {
            if ("借贷".equals(strE)) {
                i10 = 3;
            } else {
                i10 = 0;
            }
        }
        detailEntity.detailType = i10;
        detailEntity.time = new Date(com.ledger.jz.setting.cycle.m.l(0L, e("time", "")));
        detailEntity.C(com.ledger.jz.core.util.d.A(Math.abs(com.ledger.jz.core.util.d.C(e("amount", "0")))), 0);
        parserModel.shop = e("shop", "");
        detailEntity.remark = e("remark", "");
        parserModel.account = e("account", "");
        parserModel.account2 = e("account2", "");
        parserModel.channel = e("channel", "");
        parserModel.entity = detailEntity;
        return parserModel;
    }
}
