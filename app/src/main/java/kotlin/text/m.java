package kotlin.text;

import android.content.Context;
import android.text.TextUtils;
import com.cxincx.jz.entity.DetailEntity;
import com.cxincx.jz.entity.DetailEntity_;
import com.cxincx.jz.main.praise.PraiseModel;
import io.objectbox.Property;
import io.objectbox.query.Query;
import io.objectbox.query.QueryBuilder;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.lang.reflect.Type;
import java.net.Socket;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes2.dex */
public abstract class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static volatile boolean f7295a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static volatile String f7296b;
    public static long c;


    public static String b() {
        return c(6001, "", "");
    }

    public static String c(int i10, String str, String str2) {
        StringBuilder sb = new StringBuilder("resultStatus={");
        sb.append(i10);
        sb.append("};memo={");
        sb.append(str);
        sb.append("};result={");
        return androidx.appcompat.app.f.q(sb, str2, "}");
    }




    public static synchronized void g(Context context, String str, String str2) {
    }

    public static synchronized void h(Context context, l5.a aVar) {
    }

    public static void i(StringBuilder sb, Object obj, b9.b bVar) {
        if (bVar != null) {
            sb.append((CharSequence) bVar.invoke(obj));
            return;
        }
        if (obj == null ? true : obj instanceof CharSequence) {
            sb.append((CharSequence) obj);
        } else if (obj instanceof Character) {
            sb.append(((Character) obj).charValue());
        } else {
            sb.append((CharSequence) String.valueOf(obj));
        }
    }

    public static void j(float f3, float[] fArr) {
        if (f3 <= 0.5f) {
            fArr[0] = 1.0f - (f3 * 2.0f);
            fArr[1] = 0.0f;
        } else {
            fArr[0] = 0.0f;
            fArr[1] = (f3 * 2.0f) - 1.0f;
        }
    }

    public static void k() {
        QueryBuilder queryBuilderL = com.cxincx.jz.core.db.h.n(DetailEntity.class).l();
        queryBuilderL.filter(new c8.d(2));
        Query queryD = queryBuilderL.build();
        List listR = queryD.find();
        queryD.close();
        if (k0.a.C(listR)) {
            com.cxincx.jz.core.db.h.I(new com.cxincx.jz.core.db.b(listR, 0));
            j7.c.a("fixBaseCurrencyAmountNotEqualAmount " + listR.size());
        }
    }

    public static void l() {
        QueryBuilder queryBuilderL = com.cxincx.jz.core.db.h.n(DetailEntity.class).l();
        Property<DetailEntity> property = DetailEntity_.amount;
        queryBuilderL.greater(property, 0L);
        queryBuilderL.or();
        queryBuilderL.less(property, 0L);
        Property<DetailEntity> property2 = DetailEntity_.baseCurrencyAmount;
        queryBuilderL.isNull(property2);
        queryBuilderL.or();
        queryBuilderL.between(property2, 0L, 0L);
        Query queryD = queryBuilderL.build();
        List<DetailEntity> listR = queryD.find();
        queryD.close();
        if (k0.a.C(listR)) {
            int i10 = com.cxincx.jz.core.state.d.s().a().currency;
            for (DetailEntity detailEntity : listR) {
                detailEntity.baseCurrencyAmount = detailEntity.amount;
                detailEntity.baseCurrency = i10;
            }
            com.cxincx.jz.core.db.h.n(DetailEntity.class).k(listR);
            j7.c.a("fix 3300 fixBaseCurrencyAmount " + listR.size());
        }
        QueryBuilder queryBuilderL2 = com.cxincx.jz.core.db.h.n(DetailEntity.class).l();
        Property<DetailEntity> property3 = DetailEntity_.accountAmount;
        queryBuilderL2.isNull(property3);
        queryBuilderL2.or();
        Property<DetailEntity> property4 = DetailEntity_.accountAmount2;
        queryBuilderL2.isNull(property4);
        queryBuilderL2.or();
        queryBuilderL2.between(property3, 0L, 0L);
        queryBuilderL2.or();
        queryBuilderL2.between(property4, 0L, 0L);
        Query queryD2 = queryBuilderL2.build();
        List<DetailEntity> listR2 = queryD2.find();
        queryD2.close();
        if (k0.a.C(listR2)) {
            for (DetailEntity detailEntity2 : listR2) {
                if (detailEntity2.currencyAmount == 0.0d) {
                    double d = detailEntity2.baseCurrencyAmount;
                    if (d != 0.0d || detailEntity2.amount != 0.0d) {
                        if (d != 0.0d) {
                            detailEntity2.currencyAmount = d;
                            detailEntity2.currency = detailEntity2.baseCurrency;
                        } else {
                            detailEntity2.currencyAmount = detailEntity2.amount;
                            detailEntity2.currency = com.cxincx.jz.core.state.d.s().a().currency;
                        }
                    }
                }
                if (detailEntity2.currencyAmount == 0.0d) {
                    detailEntity2.accountAmount2 = 0.0d;
                    detailEntity2.accountAmount = 0.0d;
                } else {
                    int iD = detailEntity2.d();
                    if (iD == detailEntity2.baseCurrency) {
                        detailEntity2.accountAmount = detailEntity2.baseCurrencyAmount;
                    } else {
                        detailEntity2.accountAmount = com.cxincx.jz.setting.currency.c.b(detailEntity2.currencyAmount, detailEntity2.currency, iD);
                    }
                    int iC = detailEntity2.c();
                    if (iC == detailEntity2.baseCurrency) {
                        detailEntity2.accountAmount2 = detailEntity2.baseCurrencyAmount;
                    } else {
                        detailEntity2.accountAmount2 = com.cxincx.jz.setting.currency.c.b(detailEntity2.currencyAmount, detailEntity2.currency, iC);
                    }
                }
            }
            com.cxincx.jz.core.db.h.n(DetailEntity.class).k(listR2);
            j7.c.a("fix 3300 currency " + listR2.size());
        }
    }

    public static void m() {
        QueryBuilder queryBuilderL = com.cxincx.jz.core.db.h.n(DetailEntity.class).l();
        queryBuilderL.equal(DetailEntity_.from, 3L);
        queryBuilderL.greater(DetailEntity_.installment, 1L);
        queryBuilderL.greater(DetailEntity_.preferentialAmount, 0L);
        Query queryD = queryBuilderL.build();
        List listR = queryD.find();
        queryD.close();
        if (k0.a.C(listR)) {
            Iterator it = listR.iterator();
            while (it.hasNext()) {
                ((DetailEntity) it.next()).preferentialAmount = 0.0d;
            }
            com.cxincx.jz.core.db.h.n(DetailEntity.class).k(listR);
            j7.c.a("fixCyclePreferentialAmount " + listR.size());
        }
    }


    public static PraiseModel o() {
        PraiseModel praiseModel = (PraiseModel) com.cxincx.jz.utils.a.b(PraiseModel.class, com.cxincx.jz.core.state.d.q("praise_data", ""));
        return praiseModel == null ? new PraiseModel() : praiseModel;
    }





    /* JADX DEBUG: Class process forced to load method for inline: kotlin.collections.n.a0(java.util.ArrayList, java.lang.StringBuilder):void */
}
