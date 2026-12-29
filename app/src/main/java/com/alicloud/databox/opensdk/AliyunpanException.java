package com.alicloud.databox.opensdk;

/* JADX INFO: loaded from: classes3.dex */
public class AliyunpanException extends Exception {
    public static final String CODE_AUTH_QRCODE_ERROR = "AuthQRCodeError";
    public static final String CODE_AUTH_REDIRECT_ERROR = "AuthRedirectError";
    public static final String CODE_AUTH_REDIRECT_INVALID = "AuthRedirectInvalid";
    public static final String CODE_DOWNLOAD_ERROR = "DownloadError";
    public static final String CODE_REQUEST_INVALID = "RequestInvalid";
    public static final String CODE_UPLOAD_ERROR = "UploadError";
    public static final g Companion = new g();
    private final String code;
    private final String message;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AliyunpanException(String code, String message) {
        super(message);
        kotlin.jvm.internal.k.e(code, "code");
        kotlin.jvm.internal.k.e(message, "message");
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
        return "AliyunpanException(code='" + getCode() + "', message='" + getMessage() + "')";
    }
}
