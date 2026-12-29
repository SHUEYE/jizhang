package w2;

import android.graphics.Bitmap;
import android.net.Uri;
import android.webkit.URLUtil;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.ledger.base.webview.CommonWebView;
import com.ledger.jz.widget.CommonWebViewActivity;
import com.ledger.jz.widget.g;
import j7.c;
import kotlin.collections.c0;
import kotlin.reflect.w;

/* JADX INFO: loaded from: classes3.dex */
public final class a extends WebViewClient {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f9220a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public CommonWebView f9221b;

    public final b a() {
        CommonWebView commonWebView = this.f9221b;
        if (commonWebView != null) {
            return commonWebView.getWebViewListener();
        }
        return null;
    }
    public final void doUpdateVisitedHistory(WebView webView, String str, boolean z4) {
        w.t("CommonWebViewClient", "doUpdateVisitedHistory:" + str);
        if (a() != null) {
            ((g) a()).b();
        }
    }
    public final void onPageFinished(WebView webView, String str) {
        w.t("CommonWebViewClient", "onPageFinished:" + str);
        if (a() != null) {
            if (!this.f9220a) {
                ((CommonWebViewActivity) ((g) a()).f2489b).dismissContentLoading();
            }
            ((g) a()).b();
        }
    }
    public final void onPageStarted(WebView webView, String str, Bitmap bitmap) {
        w.t("CommonWebViewClient", "onPageStarted:" + str);
        if (URLUtil.isNetworkUrl(str) || URLUtil.isAssetUrl(str) || URLUtil.isFileUrl(str) || URLUtil.isContentUrl(str)) {
            this.f9220a = false;
            if (a() != null) {
                ((CommonWebViewActivity) ((g) a()).f2489b).showContentLoading();
            }
        }
    }
    public final void onReceivedError(WebView webView, int i10, String str, String str2) {
        w.t("CommonWebViewClient", "onReceivedError 6.0-");
        super.onReceivedError(webView, i10, str, str);
    }
    public final void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
        int errorCode;
        w.t("CommonWebViewClient", "onReceivedError 6.0+");
        if (webResourceRequest != null && webResourceRequest.isForMainFrame()) {
            if (webResourceError != null) {
                errorCode = webResourceError.getErrorCode();
                String.valueOf(webResourceError.getDescription());
            } else {
                errorCode = -1;
            }
            Uri url = webResourceRequest.getUrl();
            w.y("CommonWebViewClient", "onReceivedError[code:" + errorCode + "]:" + (url != null ? url.toString() : this.f9221b.getUrl()));
            this.f9220a = true;
            if (a() != null) {
                ((g) a()).a(errorCode);
            }
        }
        super.onReceivedError(webView, webResourceRequest, webResourceError);
    }
    public final boolean shouldOverrideUrlLoading(WebView webView, WebResourceRequest webResourceRequest) {
        if (webResourceRequest.getUrl() != null) {
            String string = webResourceRequest.getUrl().toString();
            c.a("shouldOverrideUrlLoading " + string);
            if (URLUtil.isNetworkUrl(string)) {
                c0.j(webView.getContext(), string);
                return true;
            }
        }
        return super.shouldOverrideUrlLoading(webView, webResourceRequest);
    }
}
