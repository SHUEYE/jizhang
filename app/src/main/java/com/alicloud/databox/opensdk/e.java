// Modified for source publication: local configuration and missing-configuration handling.
package com.alicloud.databox.opensdk;

import android.content.Context;
import android.content.IntentFilter;
import android.os.Handler;
import android.os.Looper;
import com.umeng.analytics.pro.cl;
import java.io.IOException;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.collections.z;
import kotlin.jvm.functions.Function0;
import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.HttpUrl;
import okhttp3.Interceptor;
import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import okhttp3.ResponseBody;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final f f510a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Handler f511b;
    public final Lazy c;
    public final OkHttpClient d;

    public e(final f fVar) {
        this.f510a = fVar;
        Looper looperMyLooper = Looper.myLooper();
        if (looperMyLooper == null) {
            looperMyLooper = Looper.getMainLooper();
        }
        this.f511b = new Handler(looperMyLooper);
        this.c = LazyKt.lazy(new Function0<com.alicloud.databox.opensdk.io.e>() {
            @Override
            public com.alicloud.databox.opensdk.io.e invoke() {
                String str = e.this.f510a.f514e;
                if (str.length() == 0) {
                    return null;
                }
                e eVar = e.this;
                return new com.alicloud.databox.opensdk.io.e(eVar, str, eVar.f510a.f513b);
            }
        });
        LazyKt.lazy(new Function0<com.alicloud.databox.opensdk.io.i>() {
            @Override
            public com.alicloud.databox.opensdk.io.i invoke() {
                e eVar = e.this;
                return new com.alicloud.databox.opensdk.io.i(eVar, eVar.f510a.d);
            }
        });
        this.d = new OkHttpClient.Builder()
            .addInterceptor(new Interceptor() {
                @Override
                public Response intercept(Chain chain) throws IOException {
                    Request.Builder reqBuilder = chain.request().newBuilder();
                    com.alicloud.databox.opensdk.auth.b token = fVar.d.c;
                    if (token != null && token.f501a != null && token.f501a.length() > 0) {
                        reqBuilder.header("Authorization", "Bearer " + token.f501a);
                    }
                    Object ua = fVar.f515f.getValue();
                    if (ua != null) {
                        reqBuilder.header("User-Agent", ua.toString());
                    }
                    return chain.proceed(reqBuilder.build());
                }
            })
            .build();
        com.alicloud.databox.opensdk.auth.b bVar = fVar.d.c;
        boolean z4 = false;
        if (bVar != null && bVar.f501a.length() > 0 && System.currentTimeMillis() < bVar.c) {
            z4 = true;
        }
        Context context = fVar.f512a;
        if (z4) {
            IntentFilter intentFilter = a.f498a;
            a.a(context, AliyunpanAction.NOTIFY_LOGIN_SUCCESS, null);
        } else {
            IntentFilter intentFilter2 = a.f498a;
            a.a(context, AliyunpanAction.NOTIFY_RESET_STATUS, null);
        }
    }

    public final Request a(h hVar) {
        HttpUrl url = new HttpUrl.Builder()
            .scheme("https")
            .host("openapi.alipan.com")
            .addPathSegments(hVar.d())
            .build();
        Map mapA = hVar.a();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : ((java.util.Map<?, ?>) mapA).entrySet()) {
            if (entry.getValue() != null) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        String string = new JSONObject(linkedHashMap).toString();
        kotlin.jvm.internal.k.d(string, "JSONObject(scope.getRequ…              .toString()");
        RequestBody body = RequestBody.create(string, MediaType.parse("application/json"));
        return new Request.Builder().url(url).post(body).build();
    }

    private void enqueueRequest(Request request, final i onSuccess, final i onError) {
        this.d.newCall(request).enqueue(new Callback() {
            @Override
            public void onFailure(Call call, final IOException e) {
                e.this.f511b.post(new Runnable() {
                    @Override
                    public void run() {
                        if (onError != null) {
                            onError.accept(e);
                        }
                    }
                });
            }

            @Override
            public void onResponse(Call call, Response response) {
                try {
                    ResponseBody body = response.body();
                    byte[] bytes = body != null ? body.bytes() : new byte[0];
                    final k result = new k(response.code(), new j(bytes, 0));
                    e.this.f511b.post(new Runnable() {
                        @Override
                        public void run() {
                            if (onSuccess != null) {
                                onSuccess.accept(result);
                            }
                        }
                    });
                } catch (final Exception ex) {
                    e.this.f511b.post(new Runnable() {
                        @Override
                        public void run() {
                            if (onError != null) {
                                onError.accept(ex);
                            }
                        }
                    });
                } finally {
                    response.close();
                }
            }
        });
    }

    public final void b(String str, String str2) {
        int i10 = 0;
        f fVar = this.f510a;
        Context context = fVar.f512a;
        if (str2 != null && str2.length() != 0) {
            String msg = "fetchToken error = ".concat(str2);
            kotlin.jvm.internal.k.e(msg, "msg");
            IntentFilter intentFilter = a.f498a;
            a.a(context, AliyunpanAction.NOTIFY_LOGIN_CANCEL, str2);
            return;
        }
        if (str == null || str.length() == 0) {
            IntentFilter intentFilter2 = a.f498a;
            a.a(context, AliyunpanAction.NOTIFY_LOGIN_FAILED, "code is null or empty");
            return;
        }
        com.alicloud.databox.opensdk.auth.a aVar = fVar.d;
        JSONObject jSONObject = new JSONObject(z.k(new Pair("client_id", ""), new Pair("grant_type", "authorization_code"), new Pair(cl.g, str), new Pair("code_verifier", aVar.d)));
        HttpUrl url = new HttpUrl.Builder()
            .scheme("https")
            .host("openapi.alipan.com")
            .addPathSegments("oauth/access_token")
            .build();
        String string = jSONObject.toString();
        kotlin.jvm.internal.k.d(string, "requestJson\n                        .toString()");
        RequestBody body = RequestBody.create(string, MediaType.parse("application/json"));
        Request req = new Request.Builder().url(url).post(body).build();
        enqueueRequest(req, new d(i10, aVar, context), new c(1, context));
    }

    public final void c(h hVar, i iVar, i iVar2) {
        enqueueRequest(a(hVar), iVar, iVar2);
    }

    public final k d(h hVar) {
        Request req = a(hVar);
        try {
            Response resp = this.d.newCall(req).execute();
            try {
                ResponseBody body = resp.body();
                byte[] bytes = body != null ? body.bytes() : new byte[0];
                return new k(resp.code(), new j(bytes, 0));
            } finally {
                resp.close();
            }
        } catch (IOException ex) {
            throw new RuntimeException(ex);
        }
    }
}
