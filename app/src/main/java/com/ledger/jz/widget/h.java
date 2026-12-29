// Modified for the free edition: billing flows removed; bookkeeping and backup retained.
package com.ledger.jz.widget;

import android.view.KeyEvent;
import android.webkit.JsPromptResult;
import android.webkit.WebChromeClient;
import android.webkit.WebView;

/* JADX INFO: loaded from: classes3.dex */
public final class h extends WebChromeClient {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2490a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ KeyEvent.Callback f2491b;

    public /* synthetic */ h(KeyEvent.Callback callback, int i10) {
        this.f2490a = i10;
        this.f2491b = callback;
    }
    public boolean onJsPrompt(WebView webView, String str, String str2, String str3, JsPromptResult jsPromptResult) {
        switch (this.f2490a) {
            
            default:
                return super.onJsPrompt(webView, str, str2, str3, jsPromptResult);
        }
    }
    public void onProgressChanged(WebView webView, int i10) {
        switch (this.f2490a) {
            
            default:
                super.onProgressChanged(webView, i10);
                break;
        }
    }
    public final void onReceivedTitle(WebView webView, String str) {
        switch (this.f2490a) {
            case 0:
                if (str != null) {
                    ((CommonWebViewActivity) this.f2491b).setActionBarTitle(str);
                    return;
                }
                return;
            default: return;
        }
    }
}
