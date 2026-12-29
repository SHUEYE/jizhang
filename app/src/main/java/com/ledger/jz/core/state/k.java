package com.ledger.jz.core.state;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.net.ssl.SSLParameters;
import javax.net.ssl.SSLSocket;
import okhttp3.Protocol;

/* JADX INFO: loaded from: classes4.dex */
public final class k extends n {
    public static final boolean c;

    /* JADX WARN: Code duplicated, block: B:22:0x0045  */
    /* JADX WARN: Code duplicated, block: B:35:0x0064 A[EDGE_INSN: B:35:0x0064->B:37:0x006e BREAK  A[LOOP:0: B:21:0x0043->B:33:0x005f]] */
    /* JADX WARN: Code duplicated, block: B:36:0x0069 A[EDGE_INSN: B:36:0x0069->B:37:0x006e BREAK  A[LOOP:0: B:21:0x0043->B:33:0x005f]] */
    /* JADX WARN: Code duplicated, block: B:48:0x0062 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:4:0x000d  */
    static {
        boolean z4 = true;
        try {
            SSLSocket.class.getMethod("getApplicationProtocol", (Class<?>[]) null);
        } catch (NoSuchMethodException unused) {
            z4 = false;
        }
        c = z4;
    }
    public final void d(SSLSocket sSLSocket, String str, List protocols) {
        kotlin.jvm.internal.k.e(protocols, "protocols");
        SSLParameters sSLParameters = sSLSocket.getSSLParameters();
        ArrayList arrayList = new ArrayList();
        for (Object obj : protocols) {
            if (((Protocol) obj) != Protocol.HTTP_1_0) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(((Protocol) it.next()).toString());
        }
        Object[] array = arrayList2.toArray(new String[0]);
        if (array == null) {
            throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
        }
        sSLParameters.setApplicationProtocols((String[]) array);
        sSLSocket.setSSLParameters(sSLParameters);
    }
    public final String f(SSLSocket sSLSocket) {
        try {
            String applicationProtocol = sSLSocket.getApplicationProtocol();
            if (applicationProtocol == null ? true : applicationProtocol.equals("")) {
                return null;
            }
            return applicationProtocol;
        } catch (UnsupportedOperationException unused) {
            return null;
        }
    }
}
