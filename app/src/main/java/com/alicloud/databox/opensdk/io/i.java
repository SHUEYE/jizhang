package com.alicloud.databox.opensdk.io;

import java.util.concurrent.ThreadPoolExecutor;

/* JADX INFO: loaded from: classes3.dex */
public final class i extends a8.a {
    public final ThreadPoolExecutor d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(com.alicloud.databox.opensdk.e client, com.alicloud.databox.opensdk.auth.a aVar) {
        super(client);
        kotlin.jvm.internal.k.e(client, "client");
        this.d = a8.a.a(2, "upload-group");
    }
}
