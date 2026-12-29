package com.alicloud.databox.opensdk.http;

import com.alicloud.databox.opensdk.AliyunpanException;
import kotlin.jvm.internal.k;

/* JADX INFO: loaded from: classes3.dex */
public final class AliyunpanUrlExpiredException extends AliyunpanException {
    private final String code;
    private final String message;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AliyunpanUrlExpiredException(String code, String message) {
        super(code, message);
        k.e(code, "code");
        k.e(message, "message");
        this.code = code;
        this.message = message;
    }
    public String getCode() {
        return this.code;
    }
    public String getMessage() {
        return this.message;
    }
    public String toString() {
        return "AliyunpanUrlExpiredException(code='" + getCode() + "', message='" + getMessage() + "')";
    }
}
