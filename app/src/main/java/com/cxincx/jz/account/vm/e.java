package com.cxincx.jz.account.vm;

import android.content.Context;
import android.content.Intent;
import android.util.Log;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import com.cxincx.jz.entity.AppConfigEntity;
import io.objectbox.Property;
import io.objectbox.query.QueryBuilder;

/* JADX INFO: loaded from: classes3.dex */
public abstract /* synthetic */ class e {
    public static Intent a(Context context, Class cls, String str, long j3) {
        Intent intent = new Intent(context, (Class<?>) cls);
        intent.putExtra(str, j3);
        return intent;
    }

    public static da.e b(String str, boolean z4) {
        AppConfigEntity.d(Boolean.valueOf(z4), str);
        return da.e.b();
    }

    public static String c(String str, StringBuilder sb) {
        sb.append(str);
        return sb.toString();
    }

    public static void d(QueryBuilder queryBuilder, Property property, boolean z4, Property property2) {
        queryBuilder.equal(property, z4);
        queryBuilder.or();
        queryBuilder.isNull(property2);
    }

    public static void e(Exception exc, StringBuilder sb, String str) {
        sb.append(exc.getMessage());
        Log.e(str, sb.toString());
    }

    public static /* synthetic */ void f(Object obj) {
        if (obj != null) {
            throw new ClassCastException();
        }
    }

    public static void g(String str, String str2) {
        j7.c.a(str + str2);
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: ?: TERNARY null = ((r0v0 java.lang.Object) != (null java.lang.Object)) ? true : false */
    public static /* synthetic */ boolean h(Object obj) {
        return obj != null;
    }

    public static void i(EditText... editTextArr) {
        if (editTextArr.length == 0) {
            return;
        }
        EditText editText2 = editTextArr[0];
        editText2.postDelayed(() -> {
            editText2.requestFocus();
            InputMethodManager imm = (InputMethodManager) editText2.getContext().getSystemService(Context.INPUT_METHOD_SERVICE);
            if (imm != null) {
                imm.showSoftInput(editText2, InputMethodManager.SHOW_IMPLICIT);
            }
        }, 100L);
    }
}
