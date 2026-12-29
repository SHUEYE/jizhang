// Modified for the free edition: billing flows removed; bookkeeping and backup retained.
package kotlin.collections;

import android.app.Activity;
import android.content.Context;
import android.text.Editable;
import android.text.TextUtils;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.TextView;
import com.ledger.jz.base.XXBaseActivity;
import com.ledger.jz.databinding.BudgetListItemBinding;
import com.ledger.jz.entity.BudgetItemEntity;
import com.ledger.jz.main.budget.BudgetDetailActivity;
import com.ledger.jz.about.FreeEditionInfo;
import com.umeng.analytics.pro.ek;
import java.io.UnsupportedEncodingException;
import java.security.KeyFactory;
import java.security.PublicKey;
import java.security.Signature;
import java.security.spec.X509EncodedKeySpec;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;
import kotlin.Pair;

/* JADX INFO: loaded from: classes2.dex */
public abstract class z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static o0.a f7231a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static String f7232b;
    public static String c;
    public static final byte[] d = {-1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 62, -1, -1, -1, 63, 52, 53, 54, 55, 56, 57, 58, 59, 60, 61, -1, -1, -1, -1, -1, -1, -1, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, -1, -1, -1, -1, -1, -1, 26, 27, 28, 29, 30, 31, 32, 33, 34, 35, 36, 37, 38, 39, 40, 41, 42, 43, 44, 45, 46, 47, 48, 49, 50, 51, -1, -1, -1, -1, -1};

    public static String a(String str) {
        String strSubstring = null;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        String[] strArrSplit = str.split(";");
        for (int i10 = 0; i10 < strArrSplit.length; i10++) {
            if (strArrSplit[i10].startsWith("result={") && strArrSplit[i10].endsWith("}")) {
                String str2 = strArrSplit[i10];
                String[] strArrSplit2 = str2.substring(8, str2.length() - 1).split("&");
                for (int i11 = 0; i11 < strArrSplit2.length; i11++) {
                    if (strArrSplit2[i11].startsWith("trade_token=\"") && strArrSplit2[i11].endsWith("\"")) {
                        strSubstring = androidx.appcompat.app.f.f(1, 13, strArrSplit2[i11]);
                        break;
                    }
                    if (strArrSplit2[i11].startsWith("trade_token=")) {
                        strSubstring = strArrSplit2[i11].substring(12);
                        break;
                    }
                }
            }
        }
        return strSubstring;
    }

    

    public static byte[] c(String str) throws UnsupportedEncodingException {
        byte[] bArr;
        int i10;
        byte b10;
        int i11;
        byte b11;
        int i12;
        byte b12;
        int i13;
        byte b13;
        StringBuffer stringBuffer = new StringBuffer();
        byte[] bytes = str.getBytes("US-ASCII");
        int length = bytes.length;
        int i14 = 0;
        loop0: while (i14 < length) {
            while (true) {
                bArr = d;
                i10 = i14 + 1;
                b10 = bArr[bytes[i14]];
                if (i10 >= length || b10 != -1) {
                    break;
                }
                i14 = i10;
            }
            if (b10 == -1) {
                break;
            }
            while (true) {
                i11 = i10 + 1;
                b11 = bArr[bytes[i10]];
                if (i11 >= length || b11 != -1) {
                    break;
                }
                i10 = i11;
            }
            if (b11 == -1) {
                break;
            }
            stringBuffer.append((char) ((b10 << 2) | ((b11 & 48) >>> 4)));
            while (true) {
                i12 = i11 + 1;
                byte b14 = bytes[i11];
                if (b14 == 61) {
                    break loop0;
                }
                b12 = bArr[b14];
                if (i12 >= length || b12 != -1) {
                    break;
                }
                i11 = i12;
            }
            if (b12 == -1) {
                break;
            }
            stringBuffer.append((char) (((b11 & ek.f5203m) << 4) | ((b12 & 60) >>> 2)));
            while (true) {
                i13 = i12 + 1;
                byte b15 = bytes[i12];
                if (b15 == 61) {
                    break loop0;
                }
                b13 = bArr[b15];
                if (i13 >= length || b13 != -1) {
                    break;
                }
                i12 = i13;
            }
            if (b13 == -1) {
                break;
            }
            stringBuffer.append((char) (b13 | ((b12 & 3) << 6)));
            i14 = i13;
        }
        return stringBuffer.toString().getBytes("iso8859-1");
    }

    public static byte[] d(byte[] bArr) {
        b1.b bVar = new b1.b();
        bVar.c = new int[256];
        for (int i10 = 0; i10 < 256; i10++) {
            ((int[]) bVar.c)[i10] = i10;
        }
        bVar.f238a = 0;
        bVar.f239b = 0;
        int i11 = 0;
        int i12 = 0;
        for (int i13 = 0; i13 < 256; i13++) {
            try {
                char cCharAt = "QrMgt8GGYI6T52ZY5AnhtxkLzb8egpFn3j5JELI8H6wtACbUnZ5cc3aYTsTRbmkAkRJeYbtx92LPBWm7nBO9UIl7y5i5MQNmUZNf5QENurR5tGyo7yJ2G0MBjWvy6iAtlAbacKP0SwOUeUWx5dsBdyhxa7Id1APtybSdDgicBDuNjI0mlZFUzZSS9dmN8lBD0WTVOMz0pRZbR3cysomRXOO1ghqjJdTcyDIxzpNAEszN8RMGjrzyU7Hjbmwi6YNK".charAt(i11);
                int[] iArr = (int[]) bVar.c;
                int i14 = iArr[i13];
                i12 = ((cCharAt + i14) + i12) % 256;
                iArr[i13] = iArr[i12];
                iArr[i12] = i14;
                i11 = (i11 + 1) % 256;
            } catch (Exception unused) {
                bVar = null;
            }
        }
        if (bVar == null) {
            return null;
        }
        int i15 = bVar.f238a;
        int i16 = bVar.f239b;
        for (int i17 = 0; i17 < bArr.length; i17++) {
            i15 = (i15 + 1) % 256;
            int[] iArr2 = (int[]) bVar.c;
            int i18 = iArr2[i15];
            i16 = (i16 + i18) % 256;
            iArr2[i15] = iArr2[i16];
            iArr2[i16] = i18;
            bArr[i17] = (byte) (iArr2[(iArr2[i15] + i18) % 256] ^ bArr[i17]);
        }
        bVar.f238a = i15;
        bVar.f239b = i16;
        return bArr;
    }



    public static Map g() {
        EmptyMap emptyMap = EmptyMap.INSTANCE;
        kotlin.jvm.internal.k.c(emptyMap, "null cannot be cast to non-null type kotlin.collections.Map<K of kotlin.collections.MapsKt__MapsKt.emptyMap, V of kotlin.collections.MapsKt__MapsKt.emptyMap>");
        return emptyMap;
    }

    public static void h(Activity activity) {
        try {
            View currentFocus = activity.getCurrentFocus();
            if (currentFocus == null) {
                currentFocus = new View(activity);
            }
            InputMethodManager inputMethodManager = (InputMethodManager) activity.getSystemService("input_method");
            if (inputMethodManager == null) {
                return;
            }
            inputMethodManager.hideSoftInputFromWindow(currentFocus.getWindowToken(), 0);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public static void i(View view, Context context) {
        try {
            InputMethodManager inputMethodManager = (InputMethodManager) context.getSystemService("input_method");
            if (inputMethodManager == null) {
                return;
            }
            inputMethodManager.hideSoftInputFromWindow(view.getWindowToken(), 0);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public static int j(int i10) {
        if (i10 < 0) {
            return i10;
        }
        if (i10 < 3) {
            return i10 + 1;
        }
        if (i10 < 1073741824) {
            return (int) ((i10 / 0.75f) + 1.0f);
        }
        return Integer.MAX_VALUE;
    }

    public static Map k(Pair... pairArr) {
        if (pairArr.length <= 0) {
            return g();
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(j(pairArr.length));
        m(linkedHashMap, pairArr);
        return linkedHashMap;
    }

    public static void l(XXBaseActivity xXBaseActivity, BudgetItemEntity budgetItemEntity) {
        int i10;
        if (budgetItemEntity.isDefault || o1.a.f7875i) {
            BudgetDetailActivity.startForBudget(xXBaseActivity, budgetItemEntity.id);
            return;
        }
        int i11 = budgetItemEntity.detailType;
        if (i11 == 1) {
            i10 = 52;
        } else {
            i10 = i11 == 0 ? 3 : 37;
        }
        FreeEditionInfo.showDialog(xXBaseActivity, i10);
    }

    public static final void m(LinkedHashMap linkedHashMap, Pair[] pairArr) {
        for (Pair pair : pairArr) {
            linkedHashMap.put(pair.component1(), pair.component2());
        }
    }

    public static void n(EditText editText, XXBaseActivity xXBaseActivity) {
        p(editText, xXBaseActivity, 300, false);
    }

    public static void o(EditText editText, Context context) {
        p(editText, context, 200, false);
    }

    public static void p(EditText editText, Context context, int i10, boolean z4) {
        editText.setFocusable(true);
        editText.setFocusableInTouchMode(true);
        editText.requestFocus();
        Editable text = editText.getText();
        if (text != null) {
            try {
                if (z4) {
                    editText.selectAll();
                } else {
                    editText.setSelection(text.length());
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
        editText.postDelayed(new com.ledger.jz.account.vm.f(context, editText, z4), i10);
    }

    public static Map q(ArrayList arrayList) {
        int size = arrayList.size();
        if (size == 0) {
            return g();
        }
        if (size == 1) {
            Pair pair = (Pair) arrayList.get(0);
            kotlin.jvm.internal.k.e(pair, "pair");
            Map mapSingletonMap = Collections.singletonMap(pair.getFirst(), pair.getSecond());
            kotlin.jvm.internal.k.d(mapSingletonMap, "singletonMap(pair.first, pair.second)");
            return mapSingletonMap;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(j(arrayList.size()));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Pair pair2 = (Pair) it.next();
            linkedHashMap.put(pair2.component1(), pair2.component2());
        }
        return linkedHashMap;
    }

    public static Map r(Map map) {
        kotlin.jvm.internal.k.e(map, "<this>");
        int size = map.size();
        if (size == 0) {
            return g();
        }
        if (size != 1) {
            return new LinkedHashMap(map);
        }
        kotlin.jvm.internal.k.e(map, "<this>");
        Map.Entry entry = (Map.Entry) map.entrySet().iterator().next();
        Map mapSingletonMap = Collections.singletonMap(entry.getKey(), entry.getValue());
        kotlin.jvm.internal.k.d(mapSingletonMap, "with(entries.iterator().…ingletonMap(key, value) }");
        return mapSingletonMap;
    }

    public static void s(Context context, BudgetItemEntity budgetItemEntity, BudgetListItemBinding budgetListItemBinding, boolean z4, boolean z7) {
        double d7;
        int i10;
        double d10;
        double dA;
        double d11;
        budgetListItemBinding.progressBar.setType(budgetItemEntity.detailType);
        l3.b.g(budgetItemEntity.icon, budgetItemEntity.detailType, budgetListItemBinding.imgIcon);
        if (!z7) {
            budgetListItemBinding.imgHome.setVisibility(budgetItemEntity.showHome ? 0 : 8);
        }
        budgetListItemBinding.tvName.setText(budgetItemEntity.name);
        if (budgetItemEntity.isRepeat) {
            budgetListItemBinding.tvDate.setText("");
        } else {
            budgetListItemBinding.tvDate.setText(o1.h.i(budgetItemEntity.startDate, budgetItemEntity.endDate));
        }
        if (budgetItemEntity.isDefault || o1.a.f7875i) {
            double d12 = budgetItemEntity.d();
            if (budgetItemEntity.detailType != 2) {
                d7 = 0.0d;
                i10 = 1;
                d10 = 100.0d;
                dA = com.ledger.jz.core.util.d.A(d12 - budgetItemEntity.speeding);
                if (dA >= 0.0d) {
                    budgetListItemBinding.tvBudget.setText(com.ledger.jz.utils.b.g(dA));
                    budgetListItemBinding.tvBudgetBalanceTitle.setTextColor(com.ledger.jz.core.util.c.j(context));
                    budgetListItemBinding.tvBudgetBalanceTitle.setText(com.ledger.jz.R.string.home_budget_balance);
                } else {
                    budgetListItemBinding.tvBudget.setText(com.ledger.jz.utils.b.g(dA * (-1.0d)));
                    if (budgetItemEntity.detailType == 0) {
                        budgetListItemBinding.tvBudgetBalanceTitle.setTextColor(com.ledger.jz.core.util.c.b(context));
                        budgetListItemBinding.tvBudgetBalanceTitle.setText(com.ledger.jz.R.string.home_budget_balance2);
                    } else {
                        budgetListItemBinding.tvBudgetBalanceTitle.setTextColor(context.getColor(com.ledger.jz.R.color.amount_green));
                        budgetListItemBinding.tvBudgetBalanceTitle.setText(com.ledger.jz.R.string.home_budget_balance2_income);
                    }
                }
                budgetListItemBinding.progressBar.setProgress((int) Math.ceil(d12 > 0.0d ? (budgetItemEntity.speeding / d12) * 100.0d : 100.0d));
            } else if (d12 >= 0.0d) {
                d10 = 100.0d;
                dA = com.ledger.jz.core.util.d.A(d12 - budgetItemEntity.speeding);
                if (dA >= 0.0d) {
                    budgetListItemBinding.tvBudget.setText(com.ledger.jz.utils.b.g(dA));
                    budgetListItemBinding.tvBudgetBalanceTitle.setTextColor(com.ledger.jz.core.util.c.j(context));
                    budgetListItemBinding.tvBudgetBalanceTitle.setText(com.ledger.jz.R.string.home_budget_balance);
                } else {
                    budgetListItemBinding.tvBudget.setText(com.ledger.jz.utils.b.g((-1.0d) * dA));
                    budgetListItemBinding.tvBudgetBalanceTitle.setTextColor(context.getColor(com.ledger.jz.R.color.amount_green));
                    budgetListItemBinding.tvBudgetBalanceTitle.setText(com.ledger.jz.R.string.home_budget_balance2_income);
                }
                d7 = 0.0d;
                double d13 = budgetItemEntity.speeding;
                if (d12 == 0.0d) {
                    d11 = d13 >= 0.0d ? 100 : 0;
                } else {
                    d11 = (d13 / d12) * 100.0d;
                }
                budgetListItemBinding.progressBar.setProgress((int) Math.ceil(d11));
                i10 = 1;
            } else {
                d7 = 0.0d;
                d10 = 100.0d;
                double d14 = -d12;
                dA = com.ledger.jz.core.util.d.A(budgetItemEntity.speeding + d14);
                if (dA >= 0.0d) {
                    budgetListItemBinding.tvBudget.setText(com.ledger.jz.utils.b.g(dA));
                    budgetListItemBinding.tvBudgetBalanceTitle.setTextColor(com.ledger.jz.core.util.c.j(context));
                    budgetListItemBinding.tvBudgetBalanceTitle.setText(com.ledger.jz.R.string.home_budget_balance);
                } else {
                    budgetListItemBinding.tvBudget.setText(com.ledger.jz.utils.b.g((-1.0d) * dA));
                    budgetListItemBinding.tvBudgetBalanceTitle.setTextColor(com.ledger.jz.core.util.c.b(context));
                    budgetListItemBinding.tvBudgetBalanceTitle.setText(com.ledger.jz.R.string.home_budget_balance2);
                }
                i10 = 1;
                budgetListItemBinding.progressBar.setProgress((int) Math.ceil(((-budgetItemEntity.speeding) / d14) * 100.0d));
            }
            Date date = new Date();
            String strE = com.ledger.jz.utils.b.e(d12);
            if (budgetItemEntity.isRepeat || !budgetItemEntity.f(date)) {
                int iJ = com.ledger.jz.setting.cycle.m.j(new Date(), budgetItemEntity.endDate);
                if (budgetItemEntity.detailType == 2 && d12 < d7) {
                    d12 = -d12;
                }
                double dMax = Math.max(d7, dA / ((double) iJ));
                TextView textView = budgetListItemBinding.tvValue;
                int i11 = com.ledger.jz.R.string.budget_last_amount;
                Object[] objArr = new Object[2];
                objArr[0] = com.ledger.jz.utils.b.e(budgetItemEntity.speeding);
                objArr[i10] = strE;
                textView.setText(context.getString(i11, objArr));
                TextView textView2 = budgetListItemBinding.tvLastAvg;
                int i12 = com.ledger.jz.R.string.budget_last_amount2;
                Object[] objArr2 = new Object[i10];
                objArr2[0] = com.ledger.jz.utils.b.e(dMax);
                textView2.setText(context.getString(i12, objArr2));
                budgetListItemBinding.progressBar.setSecondaryProgress(d12 > 0.0d ? (int) Math.ceil((((d12 / ((double) com.ledger.jz.setting.cycle.m.j(budgetItemEntity.startDate, budgetItemEntity.endDate))) * ((double) com.ledger.jz.setting.cycle.m.j(budgetItemEntity.startDate, new Date()))) / d12) * d10) : 0);
            } else {
                budgetListItemBinding.progressBar.setSecondaryProgress(0);
                budgetListItemBinding.tvLastAvg.setText("");
                TextView textView3 = budgetListItemBinding.tvValue;
                int i13 = com.ledger.jz.R.string.budget_last_amount;
                Object[] objArr3 = new Object[2];
                objArr3[0] = com.ledger.jz.utils.b.e(budgetItemEntity.speeding);
                objArr3[i10] = strE;
                textView3.setText(context.getString(i13, objArr3));
            }
        } else {
            budgetListItemBinding.progressBar.setProgress(0);
            budgetListItemBinding.progressBar.setSecondaryProgress(0);
            budgetListItemBinding.tvValue.setText(com.ledger.jz.R.string.budget_no_vip_tip);
            budgetListItemBinding.tvLastAvg.setVisibility(8);
            budgetListItemBinding.tvBudget.setText("");
            budgetListItemBinding.tvBudgetBalanceTitle.setText("");
        }
        if (z4) {
            budgetListItemBinding.imgSort.setVisibility(0);
        } else {
            budgetListItemBinding.imgSort.setVisibility(8);
        }
    }

    public static boolean t(String str, String str2, String str3) {
        try {
            PublicKey publicKeyGeneratePublic = KeyFactory.getInstance("RSA").generatePublic(new X509EncodedKeySpec(s5.b.a(str3)));
            Signature signature = Signature.getInstance("SHA256WithRSA");
            signature.initVerify(publicKeyGeneratePublic);
            signature.update(str.getBytes("UTF-8"));
            return signature.verify(s5.b.a(str2));
        } catch (Exception unused) {
            return false;
        }
    }
}
