package androidx.appcompat.app;

import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.textfield.TextInputEditText;
import io.objectbox.Property;
import io.objectbox.query.QueryBuilder;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.k;

/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class f {
    public static void A(StringBuilder sb, String str, String str2, String str3, String str4) {
        sb.append(str);
        sb.append(str2);
        sb.append(str3);
        sb.append(str4);
    }

    public static float B(float f3, float f7, float f10, float f11) {
        return ((f3 - f7) / f10) + f11;
    }

    public static String C(String str, String str2) {
        return str + str2;
    }

    public static String D(String str, String str2, String str3) {
        return str + str2 + str3;
    }

    public static double a(double d, double d7, double d10) {
        return (Math.sin(d) * d7) + d10;
    }

    public static float b(float f3, float f7, float f10, float f11) {
        return ((f3 - f7) * f10) + f11;
    }

    public static ClassCastException c(Iterator it) {
        it.next().getClass();
        return new ClassCastException();
    }

    public static Object d(ArrayList arrayList, int i10) {
        return arrayList.get(arrayList.size() - i10);
    }

    public static Object e(List list, int i10) {
        return list.get(list.size() - i10);
    }

    public static String f(int i10, int i11, String str) {
        return str.substring(i11, str.length() - i10);
    }

    public static String g(int i10, String str) {
        return str + i10;
    }

    public static String h(int i10, String str, String str2) {
        return str + i10 + str2;
    }

    public static String i(long j3, String str) {
        return str + j3;
    }

    public static String j(RecyclerView recyclerView, StringBuilder sb) {
        sb.append(recyclerView.toString());
        return sb.toString();
    }

    public static String k(TextInputEditText textInputEditText) {
        return textInputEditText.getText().toString().trim();
    }

    public static String l(String str, Fragment fragment, String str2) {
        return str + fragment + str2;
    }

    public static String m(String str, String str2) {
        return str + str2;
    }

    public static String n(String str, String str2, String str3) {
        return str + str2 + str3;
    }

    public static String o(StringBuilder sb, char c, String str) {
        sb.append(c);
        String string = sb.toString();
        k.d(string, str);
        return string;
    }

    public static String p(StringBuilder sb, String str, int i10) {
        sb.append(i10);
        sb.append(str);
        return sb.toString();
    }

    public static String q(StringBuilder sb, String str, String str2) {
        sb.append(str);
        sb.append(str2);
        return sb.toString();
    }

    public static StringBuilder r(int i10, String str, String str2) {
        StringBuilder sb = new StringBuilder(str);
        sb.append(i10);
        sb.append(str2);
        return sb;
    }

    public static StringBuilder s(CharSequence charSequence, String str, b9.b bVar, String str2, CharSequence charSequence2) {
        k.e(charSequence, str);
        k.e(bVar, str2);
        StringBuilder sb = new StringBuilder();
        sb.append(charSequence2);
        return sb;
    }

    public static StringBuilder t(CharSequence charSequence, String str, b9.c cVar, String str2, CharSequence charSequence2) {
        k.e(charSequence, str);
        k.e(cVar, str2);
        StringBuilder sb = new StringBuilder();
        sb.append(charSequence2);
        return sb;
    }

    public static StringBuilder u(CharSequence charSequence, String str, CharSequence charSequence2, String str2, CharSequence charSequence3) {
        k.e(charSequence, str);
        k.e(charSequence2, str2);
        StringBuilder sb = new StringBuilder();
        sb.append(charSequence3);
        return sb;
    }

    public static StringBuilder v(String str) {
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        return sb;
    }

    public static StringBuilder w(String str, String str2) {
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append(str2);
        return sb;
    }

    public static StringBuilder x(String str, String str2, String str3) {
        StringBuilder sb = new StringBuilder(str);
        sb.append(str2);
        sb.append(str3);
        return sb;
    }

    public static void y(int i10, int i11, b9.b bVar) {
        bVar.invoke(Integer.valueOf(i10 + i11));
    }

    public static void z(QueryBuilder queryBuilder, Property property, long j3, Property property2) {
        queryBuilder.equal(property, j3);
        queryBuilder.or();
        queryBuilder.isNull(property2);
    }
}
