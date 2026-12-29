package com.ledger.base.webview;

import android.content.Context;
import android.util.AttributeSet;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import java.util.Map;
import kotlin.reflect.w;
import w2.a;
import w2.b;

/* JADX INFO: loaded from: classes3.dex */
public class CommonWebView extends WebView {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public b f1111a;

    public CommonWebView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        a();
    }

    public CommonWebView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        a();
    }

    public final void a() {
        setScrollBarStyle(0);
        try {
            WebSettings settings = getSettings();
            settings.setJavaScriptEnabled(true);
            settings.setDomStorageEnabled(true);
            settings.setSupportZoom(true);
            settings.setBuiltInZoomControls(true);
            settings.setDisplayZoomControls(false);
            settings.setCacheMode(2);
            settings.setAllowFileAccess(true);
            settings.setAllowFileAccessFromFileURLs(true);
            settings.setAllowUniversalAccessFromFileURLs(true);
            settings.setMixedContentMode(0);
            settings.setGeolocationEnabled(false);
            settings.setTextZoom(100);
            settings.setMediaPlaybackRequiresUserGesture(false);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        a aVar = new a();
        aVar.f9220a = false;
        aVar.f9221b = this;
        setWebViewClient(aVar);
    }

    public b getWebViewListener() {
        return this.f1111a;
    }
    public final void loadUrl(String str) {
        try {
            w.t("CommonWebView", "loadUrl : " + str);
            super.loadUrl(str);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }
    public final void loadUrl(String str, Map map) {
        try {
            w.t("CommonWebView", "loadUrl : " + str + "\nheaders : " + map);
            super.loadUrl(str, map);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }
    public final void onPause() {
        super.onPause();
        w.t("CommonWebView", "onPause");
    }
    public final void onResume() {
        super.onResume();
        w.t("CommonWebView", "onResume");
    }
    public void setWebViewClient(WebViewClient webViewClient) {
        if (!(webViewClient instanceof a)) {
            throw new IllegalArgumentException("client must instanceof CommonWebViewClient");
        }
        ((a) webViewClient).f9221b = this;
        super.setWebViewClient(webViewClient);
    }

    public void setWebViewListener(b bVar) {
        this.f1111a = bVar;
    }
}
