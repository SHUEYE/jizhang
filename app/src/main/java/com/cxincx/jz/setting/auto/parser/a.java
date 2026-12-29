// Modified for source publication: local configuration and missing-configuration handling.
package com.cxincx.jz.setting.auto.parser;

import com.cxincx.jz.setting.auto.billparser.e;
import android.text.TextUtils;
import androidx.appcompat.app.f;
import androidx.exifinterface.media.ExifInterface;
import c0.b;
import com.cxincx.base.activity.BaseApplication;
import com.cxincx.jz.entity.AccountEntity;
import com.cxincx.jz.entity.AppConfigEntity;
import com.cxincx.jz.entity.CurrencyEntity;
import com.cxincx.jz.entity.DetailEntity;
import com.cxincx.jz.entity.TypeEntity;
import com.cxincx.jz.setting.cycle.m;
import com.umeng.analytics.pro.bv;
import com.umeng.commonsdk.statistics.SdkVersion;
import j7.c;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collections;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;
import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import kotlin.reflect.w;
import o1.h;
import org.json.JSONArray;
import org.json.JSONObject;
import com.cxincx.jz.core.util.d;
import com.cxincx.jz.core.state.l;

/* JADX INFO: loaded from: classes3.dex */
public final class a extends e {
    private static final OkHttpClient sAiHttpClient = new OkHttpClient.Builder()
            .connectTimeout(6, TimeUnit.SECONDS)
            .readTimeout(10, TimeUnit.SECONDS)
            .writeTimeout(6, TimeUnit.SECONDS)
            .build();
    private static final MediaType JSON_MEDIA = MediaType.parse("application/json; charset=UTF-8");
    public final ArrayList<SmsModel.Item> c;

    public a() {
        ArrayList<SmsModel.Item> arrayList;
        ArrayList<SmsModel.Item> arrayList2 = new ArrayList<>();
        // Publication change: an unconfigured legacy rule service must not crash
        // construction. Existing local bank-SMS parsing remains available.
        String legacyRuleConfiguration = l.u(8);
        if (legacyRuleConfiguration == null || legacyRuleConfiguration.length() < 15) {
            this.c = arrayList2;
            return;
        }
        SmsModel smsModel = (SmsModel) com.cxincx.jz.utils.a.b(SmsModel.class, b.e(d3.b.c("sms"), legacyRuleConfiguration.substring(1, 15) + "01"));
        if (smsModel == null || smsModel.d == null || smsModel.f2054t <= 1784107449536L) {
            BaseApplication baseApplication = BaseApplication.f1092a;
            StringBuilder sb = new StringBuilder();
            try (InputStream inputStreamOpen = baseApplication.getAssets().open(bv.az);
                 BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStreamOpen))) {
                String line;
                while ((line = bufferedReader.readLine()) != null) {
                    sb.append(line);
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
            smsModel = (SmsModel) com.cxincx.jz.utils.a.b(SmsModel.class, b.e(sb.toString(), l.safeSub(l.u(8), 1, 15) + "01"));
            j7.c.a("sms getRule local config");
        } else {
            w.E("sms getRule online config");
        }
        if (smsModel != null && (arrayList = smsModel.d) != null) {
            for (SmsModel.Item item : arrayList) {
                String str = item.f2057s;
                if (str != null) {
                    if (str.contains("[") && item.f2057s.contains("]")) {
                        item.f2057s = item.f2057s.replace("[", "【").replace("]", "】");
                    }
                    String strReplace = item.f2057s.replace(",", "，");
                    item.f2057s = strReplace;
                    String strReplace2 = strReplace.replace("农信】", "银行】");
                    item.f2057s = strReplace2;
                    String strReplace3 = strReplace2.replace("信合】", "银行】");
                    item.f2057s = strReplace3;
                    String strReplace4 = strReplace3.replace("信用卡】", "银行】");
                    item.f2057s = strReplace4;
                    String strReplace5 = strReplace4.replace("农商行】", "银行】");
                    item.f2057s = strReplace5;
                    String strReplace6 = strReplace5.replace("农金】", "银行】");
                    item.f2057s = strReplace6;
                    item.f2057s = strReplace6.replace("农商】", "银行】");
                }
            }
            arrayList2.addAll(smsModel.d);
            if (w.c) {
                j7.c.a("sms getRule " + arrayList2.size() + " " + h.y(smsModel.f2054t));
            }
        }
        this.c = arrayList2;
    }

    public static String[] u(String str, SmsModel.Item item) {
        String[] strArrSplit = item.f2057s.split("#x;");
        int i10 = 0;
        int length = 0;
        while (i10 < strArrSplit.length && length < str.length()) {
            if (TextUtils.isEmpty(strArrSplit[i10]) || (i10 == strArrSplit.length - 1 && ("【".equals(strArrSplit[i10]) || "[".equals(strArrSplit[i10])))) {
                i10++;
            } else if (str.startsWith(strArrSplit[i10], length)) {
                length += strArrSplit[i10].length();
                i10++;
            } else {
                length++;
            }
        }
        if (i10 == strArrSplit.length) {
            return strArrSplit;
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:69:0x0135  */
    public final ParserModel v(long j3, String str) {
        if (j3 == -3L) {
            ParserModel result = new ParserModel(null);
            try {
                String[] parts = str != null ? str.split("\n", -1) : new String[0];
                String baseUrl = parts.length > 0 ? parts[0].trim() : "";
                String apiKey = parts.length > 1 ? parts[1].trim() : "";
                if (TextUtils.isEmpty(baseUrl) || TextUtils.isEmpty(apiKey)) {
                    result.error = "请先填写接口地址和 API Key";
                    return result;
                }
                String endpoint = baseUrl;
                while (endpoint.endsWith("/")) {
                    endpoint = endpoint.substring(0, endpoint.length() - 1);
                }
                if (endpoint.endsWith("/chat/completions")) {
                    endpoint = endpoint.substring(0, endpoint.length() - "/chat/completions".length());
                }
                if (!endpoint.endsWith("/models")) {
                    if (endpoint.endsWith("/v1")) {
                        endpoint = endpoint + "/models";
                    } else {
                        endpoint = endpoint + "/v1/models";
                    }
                }
                HttpURLConnection conn = (HttpURLConnection) new URL(endpoint).openConnection();
                conn.setRequestMethod("GET");
                conn.setConnectTimeout(8000);
                conn.setReadTimeout(8000);
                conn.setRequestProperty("Authorization", "Bearer " + apiKey);
                int code = conn.getResponseCode();
                InputStream is = (code >= 200 && code < 300) ? conn.getInputStream() : conn.getErrorStream();
                StringBuilder resp = new StringBuilder();
                if (is != null) {
                    BufferedReader br = new BufferedReader(new InputStreamReader(is, "UTF-8"));
                    String line;
                    while ((line = br.readLine()) != null) {
                        resp.append(line);
                    }
                    br.close();
                }
                conn.disconnect();
                if (code >= 200 && code < 300) {
                    JSONObject obj = new JSONObject(resp.toString());
                    JSONArray data = obj.optJSONArray("data");
                    ArrayList<String> ids = new ArrayList<String>();
                    if (data != null) {
                        for (int i = 0; i < data.length(); i++) {
                            JSONObject item = data.optJSONObject(i);
                            if (item != null) {
                                String id = item.optString("id", "").trim();
                                if (!id.isEmpty()) {
                                    ids.add(id);
                                }
                            }
                        }
                    }
                    Collections.sort(ids);
                    if (ids.isEmpty()) {
                        result.error = "接口返回模型列表为空，请手动输入模型名";
                    } else {
                        StringBuilder sb = new StringBuilder();
                        for (int i = 0; i < ids.size(); i++) {
                            if (i > 0) sb.append("\n");
                            sb.append(ids.get(i));
                        }
                        result.shop = sb.toString();
                    }
                } else {
                    String snippet = resp.length() > 80 ? resp.substring(0, 80) : resp.toString();
                    result.error = "获取模型失败 HTTP " + code + ": " + snippet;
                }
            } catch (Exception t) {
                result.error = "获取模型异常: " + (t.getMessage() != null ? t.getMessage() : t.getClass().getSimpleName());
            }
            return result;
        }

        if (j3 == -2L) {
            ParserModel result = new ParserModel(null);
            long t0 = System.currentTimeMillis();
            try {
                String[] parts = str != null ? str.split("\n", -1) : new String[0];
                String baseUrl = parts.length > 0 ? parts[0].trim() : "";
                String apiKey = parts.length > 1 ? parts[1].trim() : "";
                String modelName = parts.length > 2 ? parts[2].trim() : "";
                if (TextUtils.isEmpty(baseUrl) || TextUtils.isEmpty(apiKey) || TextUtils.isEmpty(modelName)) {
                    result.error = "请先填写接口地址、API Key 和模型名称";
                    return result;
                }
                String endpoint = baseUrl;
                while (endpoint.endsWith("/")) {
                    endpoint = endpoint.substring(0, endpoint.length() - 1);
                }
                if (!endpoint.endsWith("/chat/completions")) {
                    if (endpoint.endsWith("/v1")) {
                        endpoint = endpoint + "/chat/completions";
                    } else {
                        endpoint = endpoint + "/v1/chat/completions";
                    }
                }
                JSONObject req = new JSONObject();
                req.put("model", modelName);
                req.put("max_tokens", 16);
                req.put("temperature", 0);
                JSONArray msgs = new JSONArray();
                JSONObject u = new JSONObject();
                u.put("role", "user");
                u.put("content", "Reply OK");
                msgs.put(u);
                req.put("messages", msgs);

                HttpURLConnection conn = (HttpURLConnection) new URL(endpoint).openConnection();
                conn.setRequestMethod("POST");
                conn.setConnectTimeout(8000);
                conn.setReadTimeout(8000);
                conn.setDoOutput(true);
                conn.setRequestProperty("Content-Type", "application/json; charset=UTF-8");
                conn.setRequestProperty("Authorization", "Bearer " + apiKey);
                byte[] body = req.toString().getBytes("UTF-8");
                OutputStream os = conn.getOutputStream();
                os.write(body);
                os.flush();
                os.close();

                int code = conn.getResponseCode();
                InputStream is = (code >= 200 && code < 300) ? conn.getInputStream() : conn.getErrorStream();
                StringBuilder resp = new StringBuilder();
                if (is != null) {
                    BufferedReader br = new BufferedReader(new InputStreamReader(is, "UTF-8"));
                    String line;
                    while ((line = br.readLine()) != null) {
                        resp.append(line);
                    }
                    br.close();
                }
                conn.disconnect();
                long cost = System.currentTimeMillis() - t0;
                if (code >= 200 && code < 300) {
                    result.error = "连接成功 (" + cost + "ms) · " + modelName;
                } else {
                    String snippet = resp.length() > 80 ? resp.substring(0, 80) : resp.toString();
                    result.error = "连接失败 HTTP " + code + ": " + snippet;
                }
            } catch (Exception t) {
                result.error = "连接异常: " + (t.getMessage() != null ? t.getMessage() : t.getClass().getSimpleName());
            }
            return result;
        }

        boolean aiEnabled = false;
        boolean aiFirst = false;
        try {
            aiEnabled = AppConfigEntity.a("ai_auto_enable", false);
            aiFirst = aiEnabled && AppConfigEntity.a("ai_auto_first", false);
        } catch (Throwable ignored) {
        }

        ParserModel localResult = null;
        if (j3 >= 0L && !aiFirst && !TextUtils.isEmpty(str)) {
            ParserModel universalFirst = parseUniversalBankSms(j3, str);
            if (universalFirst != null && (this.c == null || this.c.isEmpty())) {
                return universalFirst;
            }
            j7.c.a("sms parse:" + str);
            String strReplace;
            if (str.contains(",")) {
                char[] charArray = str.toCharArray();
                for (int i12 = 0; i12 < charArray.length; i12++) {
                    int i10 = i12 - 1;
                    int i11 = i12 + 1;
                    if (charArray[i12] == ',' && i10 >= 0 && i11 < charArray.length && (!Character.isDigit(charArray[i10]) || !Character.isDigit(charArray[i11]))) {
                        charArray[i12] = 65292;
                    }
                }
                strReplace = String.valueOf(charArray);
            } else {
                strReplace = str;
            }
            if (strReplace.contains("[") && strReplace.contains("]")) {
                strReplace = strReplace.replace("[", "【").replace("]", "】");
            }
            if (strReplace.contains("【") && strReplace.contains("信合】")) {
                strReplace = strReplace.replace("信合】", "银行】");
            } else if (strReplace.contains("【") && strReplace.contains("农信】")) {
                strReplace = strReplace.replace("农信】", "银行】");
            } else if (strReplace.contains("【") && strReplace.contains("信用卡】")) {
                strReplace = strReplace.replace("信用卡】", "银行】");
            } else if (strReplace.contains("【") && strReplace.contains("农商行】")) {
                strReplace = strReplace.replace("农商行】", "银行】");
            } else if (strReplace.contains("【") && strReplace.contains("农金】")) {
                strReplace = strReplace.replace("农金】", "银行】");
            } else if (strReplace.contains("【") && strReplace.contains("农商】")) {
                strReplace = strReplace.replace("农商】", "银行】");
            }
            String string;
            if (!strReplace.contains("【") || !strReplace.contains("】")) {
                string = null;
            } else if (strReplace.startsWith("【")) {
                int iIndexOf = strReplace.indexOf("】") + 1;
                string = strReplace.substring(iIndexOf) + strReplace.substring(0, iIndexOf);
            } else if (strReplace.endsWith("】")) {
                int iLastIndexOf = strReplace.lastIndexOf("【");
                string = strReplace.substring(iLastIndexOf) + strReplace.substring(0, iLastIndexOf);
            } else {
                string = null;
            }
            j7.c.a("sms:" + strReplace + "\nsms:" + string);
            try {
                if (this.c != null) {
                    for (int idx = 0; idx < this.c.size(); idx++) {
                        SmsModel.Item item = this.c.get(idx);
                        String[] strArr = u(strReplace, item);
                        String str2 = strReplace;
                        if (strArr == null && string != null) {
                            strArr = u(string, item);
                            if (strArr != null) {
                                str2 = string;
                            }
                        }
                        if (strArr != null) {
                            if (TextUtils.isEmpty(item.f2056r)) {
                                w.K("sms skip:" + item.f2057s);
                                return null;
                            }
                            w.E("sms match:" + item.f2057s);
                            localResult = w(str2, strArr, item, str, j3);
                            break;
                        }
                    }
                }
            } catch (Exception e2) {
                w.H(e2);
            }
            if (localResult != null) {
                return localResult;
            }
        }

        if (aiEnabled && !TextUtils.isEmpty(str)) {
            try {
                String baseUrl = AppConfigEntity.c("ai_api_url", "").trim();
                String apiKey = AppConfigEntity.c("ai_api_key", "").trim();
                String modelName = AppConfigEntity.c("ai_api_model", "").trim();
                if (!TextUtils.isEmpty(baseUrl) && !TextUtils.isEmpty(apiKey) && !TextUtils.isEmpty(modelName)) {
                    String pkg = null;
                    String rawText = str;
                    if (j3 == -1L) {
                        int nl = str.indexOf('\n');
                        if (nl > 0) {
                            pkg = str.substring(0, nl);
                            rawText = str.substring(nl + 1);
                        }
                    }
                    boolean hasAmount = Pattern.compile("([¥￥]|元|[+-])\\s*\\d+(\\.\\d{1,2})?|\\d+\\.\\d{2}").matcher(rawText).find()
                        || ("ocr".equals(pkg) && Pattern.compile("\\d+(\\.\\d{1,2})?").matcher(rawText).find());
                    boolean allowSms = j3 < 0L || rawText.contains("消费") || rawText.contains("支出") || rawText.contains("收入")
                        || rawText.contains("扣款") || rawText.contains("入账") || rawText.contains("转账") || rawText.contains("还款");

                    if (hasAmount && allowSms) {
                        String trimmed = rawText.length() > 900 ? rawText.substring(0, 900) : rawText;

                        List typeEntities = com.cxincx.jz.core.db.h.n(TypeEntity.class).l().build().find();
                        StringBuilder expTypes = new StringBuilder();
                        StringBuilder incTypes = new StringBuilder();
                        int expCnt = 0;
                        int incCnt = 0;
                        if (typeEntities != null) {
                            for (int i = 0; i < typeEntities.size(); i++) {
                                TypeEntity te = (TypeEntity) typeEntities.get(i);
                                if (te != null && !te.isDelete && !TextUtils.isEmpty(te.name)) {
                                    if (te.detailType == 0 && expCnt < 30) {
                                        if (expTypes.length() > 0) expTypes.append("、");
                                        expTypes.append(te.name);
                                        expCnt++;
                                    } else if (te.detailType == 1 && incCnt < 15) {
                                        if (incTypes.length() > 0) incTypes.append("、");
                                        incTypes.append(te.name);
                                        incCnt++;
                                    }
                                }
                            }
                        }

                        List accEntities = com.cxincx.jz.core.db.h.n(AccountEntity.class).l().build().find();
                        StringBuilder accNames = new StringBuilder();
                        int accCnt = 0;
                        if (accEntities != null) {
                            for (int i = 0; i < accEntities.size(); i++) {
                                AccountEntity ae = (AccountEntity) accEntities.get(i);
                                if (ae != null && !ae.isDelete && !TextUtils.isEmpty(ae.name) && accCnt < 25) {
                                    if (accNames.length() > 0) accNames.append("、");
                                    accNames.append(ae.name);
                                    accCnt++;
                                }
                            }
                        }

                        String sysPrompt = "你是记账账单解析助手。输入是用 | 分隔的手机支付完成页、单笔账单详情页或银行短信文本。请严格只输出一个JSON对象，不要输出任何额外文字。"
                            + "字段: {\"is_bill\":boolean,\"type\":\"支出\"|\"收入\"|\"转账\",\"amount\":number,\"time\":\"yyyy-MM-dd HH:mm:ss\",\"category\":string,\"account\":string,\"shop\":string,\"remark\":string}。"
                            + "规则：1.如果是账单列表、聊天、广告、待支付或余额查询，is_bill设为false；"
                            + "2.amount为正数实付金额；3.time提取支付时间(无时间留空)；"
                            + "4.shop提取商户或收款方名称，remark提取商品说明或简洁备注；"
                            + "5.category必须从以下真实分类中选最贴切的：支出[" + expTypes.toString() + "]，收入[" + incTypes.toString() + "]；"
                            + "6.account提取支付方式/付款方式(如零钱、花呗、银行卡)，若能匹配以下已有账户则直接填对应账户名：[" + accNames.toString() + "]。";

                        String endpoint = baseUrl;
                        while (endpoint.endsWith("/")) {
                            endpoint = endpoint.substring(0, endpoint.length() - 1);
                        }
                        if (!endpoint.endsWith("/chat/completions")) {
                            if (endpoint.endsWith("/v1")) {
                                endpoint = endpoint + "/chat/completions";
                            } else {
                                endpoint = endpoint + "/v1/chat/completions";
                            }
                        }

                        JSONObject req = new JSONObject();
                        req.put("model", modelName);
                        req.put("temperature", 0);
                        req.put("max_tokens", 180);
                        JSONArray msgs = new JSONArray();
                        JSONObject sMsg = new JSONObject();
                        sMsg.put("role", "system");
                        sMsg.put("content", sysPrompt);
                        msgs.put(sMsg);
                        JSONObject uMsg = new JSONObject();
                        uMsg.put("role", "user");
                        uMsg.put("content", trimmed);
                        msgs.put(uMsg);
                        req.put("messages", msgs);

                        Request httpReq = new Request.Builder()
                                .url(endpoint)
                                .header("Authorization", "Bearer " + apiKey)
                                .post(RequestBody.create(req.toString(), JSON_MEDIA))
                                .build();
                        try (Response httpResp = sAiHttpClient.newCall(httpReq).execute()) {
                            if (httpResp.isSuccessful() && httpResp.body() != null) {
                                String respStr = httpResp.body().string();
                                JSONObject rootObj = new JSONObject(respStr);
                            JSONArray choices = rootObj.optJSONArray("choices");
                            if (choices != null && choices.length() > 0) {
                                String content = choices.getJSONObject(0).getJSONObject("message").optString("content", "");
                                int start = content.indexOf('{');
                                int end = content.lastIndexOf('}');
                                if (start >= 0 && end > start) {
                                    JSONObject bill = new JSONObject(content.substring(start, end + 1));
                                    boolean isBill = bill.optBoolean("is_bill", false);
                                    double amount = bill.optDouble("amount", 0.0d);
                                    if (isBill && amount > 0.0d) {
                                        String typeStr = bill.optString("type", "支出");
                                        int detailType = 0;
                                        if ("收入".equals(typeStr)) {
                                            detailType = 1;
                                        } else if ("转账".equals(typeStr)) {
                                            detailType = 2;
                                        }
                                        String timeStr = bill.optString("time", "").trim();
                                        String category = bill.optString("category", "").trim();
                                        String account = bill.optString("account", "").trim();
                                        String shop = bill.optString("shop", "").trim();
                                        String remark = bill.optString("remark", "").trim();

                                        ParserModel pm = new ParserModel(pkg);
                                        DetailEntity entity = b();
                                        pm.entity = entity;
                                        entity.detailType = detailType;
                                        m(entity, String.format(Locale.US, "%.2f", Double.valueOf(amount)));
                                        if (!TextUtils.isEmpty(shop) && !TextUtils.isEmpty(remark) && !remark.contains(shop)) {
                                            entity.remark = shop + "-" + remark;
                                        } else {
                                            entity.remark = !TextUtils.isEmpty(remark) ? remark : shop;
                                        }

                                        Date parsedTime = null;
                                        if (!TextUtils.isEmpty(timeStr)) {
                                            String normTime = timeStr.replace("年", "-").replace("月", "-").replace("日", " ").replace("/", "-").trim();
                                            try {
                                                parsedTime = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.US).parse(normTime);
                                            } catch (Exception ignored) {
                                                try {
                                                    parsedTime = new SimpleDateFormat("yyyy-MM-dd HH:mm", Locale.US).parse(normTime);
                                                } catch (Exception ignored2) {
                                                }
                                            }
                                        }
                                        entity.time = parsedTime != null ? parsedTime : (j3 > 0L ? new Date(j3) : new Date());

                                        if (!TextUtils.isEmpty(shop)) {
                                            pm.shop = shop;
                                        }
                                        if (!TextUtils.isEmpty(account)) {
                                            pm.account = account;
                                            if (accEntities != null && entity.account != null) {
                                                AccountEntity matchedAcc = null;
                                                for (int i = 0; i < accEntities.size(); i++) {
                                                    AccountEntity ae = (AccountEntity) accEntities.get(i);
                                                    if (ae != null && !ae.isDelete && account.equals(ae.name)) {
                                                        matchedAcc = ae;
                                                        break;
                                                    }
                                                }
                                                if (matchedAcc == null) {
                                                    for (int i = 0; i < accEntities.size(); i++) {
                                                        AccountEntity ae = (AccountEntity) accEntities.get(i);
                                                        if (ae != null && !ae.isDelete && ae.name != null && (ae.name.contains(account) || account.contains(ae.name))) {
                                                            matchedAcc = ae;
                                                            break;
                                                        }
                                                    }
                                                }
                                                if (matchedAcc != null) {
                                                    entity.account.setTarget(matchedAcc);
                                                }
                                            }
                                        }
                                        if (!TextUtils.isEmpty(category) && typeEntities != null && entity.type != null) {
                                            TypeEntity matched = null;
                                            for (int i = 0; i < typeEntities.size(); i++) {
                                                TypeEntity te = (TypeEntity) typeEntities.get(i);
                                                if (te != null && !te.isDelete && te.detailType == detailType && category.equals(te.name)) {
                                                    matched = te;
                                                    break;
                                                }
                                            }
                                            if (matched == null) {
                                                for (int i = 0; i < typeEntities.size(); i++) {
                                                    TypeEntity te = (TypeEntity) typeEntities.get(i);
                                                    if (te != null && !te.isDelete && te.detailType == detailType && te.name != null && (te.name.contains(category) || category.contains(te.name))) {
                                                        matched = te;
                                                        break;
                                                    }
                                                }
                                            }
                                            if (matched != null) {
                                                entity.type.setTarget(matched);
                                            }
                                        }
                                        w.E("[auto][AI]解析成功: " + amount + " " + shop + " " + account);
                                        return pm;
                                    }
                                }
                            }
                            }
                        }
                    }
                }
            } catch (Exception t) {
                w.H(t);
            }
        }

        if (j3 >= 0L && aiFirst && !TextUtils.isEmpty(str)) {
            try {
                if (this.c != null) {
                    for (int idx = 0; idx < this.c.size(); idx++) {
                        SmsModel.Item item = this.c.get(idx);
                        String[] strArr = u(str, item);
                        if (strArr != null) {
                            if (TextUtils.isEmpty(item.f2056r)) {
                                return null;
                            }
                            return w(str, strArr, item, str, j3);
                        }
                    }
                }
            } catch (Exception e2) {
                w.H(e2);
            }
        }
        if (j3 >= 0L && !TextUtils.isEmpty(str)) {
            ParserModel universalFallback = parseUniversalBankSms(j3, str);
            if (universalFallback != null) {
                return universalFallback;
            }
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:40:0x00ca  */
    public final ParserModel w(String str, String[] strArr, SmsModel.Item item, String str2, long j3) {
        int i10;
        int i11;
        String strSubstring;
        byte b10;
        String string;
        ParserModel parserModel = null;
        ParserModel parserModel2 = new ParserModel(null);
        DetailEntity detailEntityB = b();
        parserModel2.entity = detailEntityB;
        detailEntityB.remark = str2;
        detailEntityB.detailType = item.d;
        String[] strArrSplit = item.f2056r.split(";");
        int length = strArr.length;
        int i12 = 0;
        String str3 = str;
        String str4 = null;
        int i13 = 0;
        while (i13 < length - 1) {
            String str5 = strArrSplit[i13];
            String strSubstring2 = str3.substring(strArr[i13].length());
            i13++;
            int iIndexOf = strSubstring2.indexOf(strArr[i13]);
            ParserModel parserModel3 = parserModel;
            if (iIndexOf != -1) {
                String strSubstring3 = strSubstring2.substring(i12, iIndexOf);
                strSubstring = strSubstring2.substring(strSubstring3.length());
                strSubstring2 = strSubstring3;
            } else {
                strSubstring = strSubstring2;
            }
            w.E("value " + strSubstring2 + " type " + str5);
            int iHashCode = str5.hashCode();
            if (iHashCode != 49) {
                if (iHashCode != 50) {
                    if (iHashCode != 97) {
                        if (iHashCode != 98) {
                            if (iHashCode != 100) {
                                if (iHashCode == 105 && str5.equals("i")) {
                                    b10 = 5;
                                } else {
                                    b10 = -1;
                                }
                            } else if (str5.equals("d")) {
                                b10 = 3;
                            } else {
                                b10 = -1;
                            }
                        } else if (str5.equals("b")) {
                            b10 = 4;
                        } else {
                            b10 = -1;
                        }
                    } else if (str5.equals("a")) {
                        b10 = 2;
                    } else {
                        b10 = -1;
                    }
                } else if (str5.equals(ExifInterface.GPS_MEASUREMENT_2D)) {
                    b10 = 1;
                } else {
                    b10 = -1;
                }
            } else if (str5.equals(SdkVersion.MINI_VERSION)) {
                b10 = 0;
            } else {
                b10 = -1;
            }
            if (b10 == 0) {
                parserModel2.account = f.q(new StringBuilder(), str4 == null ? item.f2055b : str4, strSubstring2);
            } else if (b10 == 1) {
                parserModel2.account2 = f.q(new StringBuilder(), str4 == null ? item.f2055b : str4, strSubstring2);
            } else if (b10 == 2) {
                String strI = d.i(strSubstring2);
                if (e.t(strI)) {
                    m(parserModel2.entity, strI);
                }
            } else if (b10 == 3) {
                parserModel2.entity.time = new Date(m.l(j3, strSubstring2));
            } else if (b10 == 4) {
                if (TextUtils.isEmpty(item.f2055b)) {
                    string = strSubstring2.concat("银行");
                } else {
                    StringBuilder sbV = f.v(strSubstring2);
                    sbV.append(item.f2055b);
                    string = sbV.toString();
                }
                str4 = string;
                if (parserModel2.account != null) {
                    StringBuilder sbV2 = f.v(strSubstring2);
                    sbV2.append(parserModel2.account);
                    parserModel2.account = sbV2.toString();
                }
                if (parserModel2.account2 != null) {
                    StringBuilder sbV3 = f.v(strSubstring2);
                    sbV3.append(parserModel2.account2);
                    parserModel2.account2 = sbV3.toString();
                }
            }
            str3 = strSubstring;
            parserModel = parserModel3;
            i12 = 0;
        }
        ParserModel parserModel4 = parserModel;
        if (!this.f38a || parserModel2.entity.h() <= 0.0d) {
            return parserModel4;
        }
        if (str4 != null) {
            parserModel2.shop = str4;
        } else {
            parserModel2.shop = TextUtils.isEmpty(item.f2055b) ? parserModel2.account : item.f2055b;
        }
        String str6 = parserModel2.shop;
        boolean z4 = str6 != null && str6.contains("信用卡");
        int i14 = item.d;
        if (i14 == 0) {
            StringBuilder sb = new StringBuilder();
            sb.append(parserModel2.shop);
            sb.append(z4 ? "消费" : "转出");
            parserModel2.shop = sb.toString();
            if (parserModel2.account == null) {
                if (str4 == null) {
                    str4 = item.f2055b;
                }
                parserModel2.account = str4;
            }
        } else if (i14 != 1) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(parserModel2.shop);
            sb2.append(z4 ? "还款" : "转账");
            parserModel2.shop = sb2.toString();
            if (parserModel2.account == null) {
                parserModel2.account = "";
            }
            if (parserModel2.account2 == null) {
                if (z4) {
                    if (str4 == null) {
                        str4 = item.f2055b;
                    }
                    parserModel2.account2 = str4;
                } else {
                    parserModel2.account2 = "";
                }
            }
        } else {
            parserModel2.shop = f.q(new StringBuilder(), parserModel2.shop, "转入");
            if (parserModel2.account == null) {
                if (str4 == null) {
                    str4 = item.f2055b;
                }
                parserModel2.account = str4;
            }
        }
        DetailEntity detailEntity = parserModel2.entity;
        if (detailEntity.time != null) {
            Calendar calendar = Calendar.getInstance();
            calendar.setTime(parserModel2.entity.time);
            if (calendar.get(1) < 2000) {
                d3.b.e("sms time error:" + parserModel2.entity.remark);
                if (j3 > 0) {
                    parserModel2.entity.time = new Date(j3);
                } else {
                    parserModel2.entity.time = new Date();
                }
            }
        } else if (j3 > 0) {
            detailEntity.time = new Date(j3);
        }
        if (!parserModel2.entity.remark.contains("人民币") && !parserModel2.entity.remark.contains("RMB") && !parserModel2.entity.remark.contains("CNY")) {
            Iterator it = com.cxincx.jz.setting.currency.c.f().entrySet().iterator();
            while (it.hasNext()) {
                CurrencyEntity currencyEntity = (CurrencyEntity) ((Map.Entry) it.next()).getValue();
                if (currencyEntity.id > 0 && (parserModel2.entity.remark.contains(currencyEntity.name) || parserModel2.entity.remark.contains(currencyEntity.code))) {
                    DetailEntity detailEntity2 = parserModel2.entity;
                    detailEntity2.C(detailEntity2.h(), (int) currencyEntity.id);
                    break;
                }
                if (!"TRY".equals(currencyEntity.code) || !parserModel2.entity.remark.contains("土耳其里拉")) {
                    if ("KER".equals(currencyEntity.code) && parserModel2.entity.remark.contains("韩国圆")) {
                        DetailEntity detailEntity3 = parserModel2.entity;
                        detailEntity3.C(detailEntity3.h(), (int) currencyEntity.id);
                        break;
                    }
                } else {
                    DetailEntity detailEntity4 = parserModel2.entity;
                    detailEntity4.C(detailEntity4.h(), (int) currencyEntity.id);
                    break;
                }
            }
        }
        String str7 = parserModel2.account;
        if (str7 == null || !str7.endsWith("的")) {
            i10 = 0;
            i11 = 1;
        } else {
            i10 = 0;
            i11 = 1;
            parserModel2.account = f.f(1, 0, parserModel2.account);
        }
        String str8 = parserModel2.account2;
        if (str8 != null && str8.endsWith("的")) {
            parserModel2.account2 = f.f(i11, i10, parserModel2.account2);
        }
        return parserModel2;
    }

    private static boolean looksLikeTransactionSms(String str) {
        if (TextUtils.isEmpty(str) || str.length() < 8) {
            return false;
        }
        if (str.contains("验证码") || str.contains("校验码") || str.contains("动态码")
                || str.contains("登录密码") || str.contains("退订") || str.contains("回T")) {
            return false;
        }
        boolean hasSender = str.contains("银行") || str.contains("信用卡") || str.contains("储蓄卡")
                || str.contains("借记卡") || str.contains("尾号") || str.contains("账户")
                || str.contains("支付宝") || str.contains("微信支付") || str.contains("财付通")
                || str.contains("云闪付") || str.contains("花呗") || str.contains("白条");
        boolean hasAction = str.contains("消费") || str.contains("支出") || str.contains("扣款")
                || str.contains("支付") || str.contains("支取") || str.contains("转出")
                || str.contains("扣收") || str.contains("代扣") || str.contains("取款")
                || str.contains("收入") || str.contains("转入") || str.contains("入账")
                || str.contains("存入") || str.contains("到账") || str.contains("收款")
                || str.contains("退款") || str.contains("返现") || str.contains("代发")
                || str.contains("工资") || str.contains("还款") || str.contains("转账");
        return hasSender && hasAction;
    }

    private static ParserModel parseUniversalBankSms(long j3, String str) {
        if (!looksLikeTransactionSms(str)) {
            return null;
        }
        // Strip balance clauses so we never accidentally pick the account balance as transaction amount
        String cleaned = str.replaceAll("(?:当前|可用|活期|账户)?余额(?:为|约)?\\s*[人民币RMB￥¥CNY]*\\s*[0-9,]+(?:\\.[0-9]{1,2})?\\s*元?", "");
        cleaned = cleaned.replaceAll("可用额度\\s*[人民币RMB￥¥CNY]*\\s*[0-9,]+(?:\\.[0-9]{1,2})?\\s*元?", "");

        // Determine transaction type
        int detailType = -1;
        if (str.contains("退款") || str.contains("收入") || str.contains("转入") || str.contains("入账")
                || str.contains("存入") || str.contains("到账") || str.contains("收款")
                || str.contains("返现") || str.contains("工资") || str.contains("代发")) {
            detailType = 1;
        } else if (str.contains("还款")) {
            detailType = 2;
        } else if (str.contains("消费") || str.contains("支出") || str.contains("扣款")
                || str.contains("支付") || str.contains("支取") || str.contains("转出")
                || str.contains("扣收") || str.contains("代扣") || str.contains("取款")
                || str.contains("转账")) {
            detailType = 0;
        }
        if (detailType < 0) {
            return null;
        }

        // Extract transaction amount
        double amount = 0.0d;
        Pattern pAmt = Pattern.compile("(?:人民币|RMB|CNY|￥|¥|金额为?|消费|支出|扣款|支付|支取|转出|收入|转入|入账|存入|到账|收款|退款|还款|转账)[^0-9]{0,8}([0-9,]+(?:\\.[0-9]{1,2})?)\\s*元?");
        java.util.regex.Matcher mAmt = pAmt.matcher(cleaned);
        if (mAmt.find()) {
            try {
                amount = Double.parseDouble(mAmt.group(1).replace(",", ""));
            } catch (Exception ignored) {
            }
        }
        if (amount <= 0.0d) {
            Pattern pFallback = Pattern.compile("([0-9,]+\\.[0-9]{1,2})\\s*元");
            java.util.regex.Matcher m2 = pFallback.matcher(cleaned);
            if (m2.find()) {
                try {
                    amount = Double.parseDouble(m2.group(1).replace(",", ""));
                } catch (Exception ignored) {
                }
            }
        }
        if (amount <= 0.0d) {
            return null;
        }

        // Extract bank/sender name from 【...】 or [...]
        String bank = "";
        java.util.regex.Matcher mBank = Pattern.compile("[【\\[]([^】\\]]{2,16})[】\\]]").matcher(str);
        if (mBank.find()) {
            bank = mBank.group(1).trim();
        }
        // Extract card last 4 digits if present
        String tail = "";
        java.util.regex.Matcher mTail = Pattern.compile("(?:尾号|卡号|\\*+)\\s*(\\d{4})").matcher(str);
        if (mTail.find()) {
            tail = mTail.group(1);
        }
        String accountName = bank;
        if (!TextUtils.isEmpty(tail)) {
            accountName = TextUtils.isEmpty(bank) ? ("尾号" + tail) : (bank + "(" + tail + ")");
        }

        ParserModel pm = new ParserModel(null);
        pm.channel = TextUtils.isEmpty(bank) ? "短信" : bank;
        pm.account = TextUtils.isEmpty(accountName) ? "银行卡" : accountName;
        pm.shop = TextUtils.isEmpty(bank) ? "银行交易" : (bank + (detailType == 1 ? "转入" : (detailType == 2 ? "还款" : "消费")));
        DetailEntity de = new DetailEntity();
        de.detailType = detailType;
        try {
            de.C(amount, 0);
        } catch (Throwable ignored) {
            de.amount = amount;
            de.currencyAmount = amount;
            de.currency = 0;
        }
        de.remark = str;
        de.from = 2;
        de.time = j3 > 0 ? new Date(j3) : new Date();
        pm.entity = de;
        return pm;
    }
}
