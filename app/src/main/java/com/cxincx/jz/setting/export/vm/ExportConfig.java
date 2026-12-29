package com.cxincx.jz.setting.export.vm;

import android.text.TextUtils;
import androidx.annotation.Keep;
import com.cxincx.jz.entity.AppConfigEntity;
import com.cxincx.jz.utils.a;

/* JADX INFO: loaded from: classes3.dex */
@Keep
public class ExportConfig {
    public static final String KEY = "export_config";
    public boolean book = true;
    public boolean date = true;
    public boolean type = true;
    public boolean itemType = true;
    public boolean amount = true;
    public boolean account = true;
    public boolean preferential = true;
    public boolean refund = true;
    public boolean currency = true;
    public boolean shop = true;
    public boolean member = true;
    public boolean bx = true;
    public boolean include = true;
    public boolean budget = true;
    public boolean tag = true;
    public boolean remark = true;
    public boolean picture = true;
    public boolean link = true;

    public static ExportConfig getConfig() {
        ExportConfig exportConfig = (ExportConfig) a.b(ExportConfig.class, AppConfigEntity.c(KEY, ""));
        return exportConfig == null ? new ExportConfig() : exportConfig;
    }

    public static boolean isSelectAll() {
        String strC = AppConfigEntity.c(KEY, "");
        return TextUtils.isEmpty(strC) || !strC.contains("false");
    }

    public static void saveConfig(ExportConfig exportConfig) {
        AppConfigEntity.d(a.f(exportConfig), KEY);
    }
}
