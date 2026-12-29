package com.ledger.jz.core.state;

import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class i implements InvocationHandler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f9471a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f9472b;
    public String c;

    public i(ArrayList arrayList) {
        this.f9471a = arrayList;
    }
    public final Object invoke(Object proxy, Method method, Object[] objArr) throws Throwable {
        kotlin.jvm.internal.k.e(proxy, "proxy");
        kotlin.jvm.internal.k.e(method, "method");
        if (objArr == null) {
            objArr = new Object[0];
        }
        String name = method.getName();
        Class<?> returnType = method.getReturnType();
        if (kotlin.jvm.internal.k.a(name, "supports") && kotlin.jvm.internal.k.a(Boolean.TYPE, returnType)) {
            return Boolean.TRUE;
        }
        if (kotlin.jvm.internal.k.a(name, "unsupported") && kotlin.jvm.internal.k.a(Void.TYPE, returnType)) {
            this.f9472b = true;
            return null;
        }
        boolean zA = kotlin.jvm.internal.k.a(name, "protocols");
        ArrayList arrayList = this.f9471a;
        if (zA && objArr.length == 0) {
            return arrayList;
        }
        if ((kotlin.jvm.internal.k.a(name, "selectProtocol") || kotlin.jvm.internal.k.a(name, "select")) && String.class.equals(returnType) && objArr.length == 1) {
            Object obj = objArr[0];
            if (obj instanceof List) {
                if (obj == null) {
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.collections.List<*>");
                }
                List list = (List) obj;
                int size = list.size();
                if (size >= 0) {
                    int i10 = 0;
                    while (true) {
                        int i11 = i10 + 1;
                        Object obj2 = list.get(i10);
                        if (obj2 == null) {
                            throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                        }
                        String str = (String) obj2;
                        if (arrayList.contains(str)) {
                            this.c = str;
                            return str;
                        }
                        if (i10 != size) {
                            i10 = i11;
                        }
                    }
                }
                String str2 = (String) arrayList.get(0);
                this.c = str2;
                return str2;
            }
        }
        if ((!kotlin.jvm.internal.k.a(name, "protocolSelected") && !kotlin.jvm.internal.k.a(name, "selected")) || objArr.length != 1) {
            return method.invoke(this, Arrays.copyOf(objArr, objArr.length));
        }
        Object obj3 = objArr[0];
        if (obj3 == null) {
            throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
        }
        this.c = (String) obj3;
        return null;
    }
}
