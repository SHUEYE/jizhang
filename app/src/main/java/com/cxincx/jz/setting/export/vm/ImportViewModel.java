package com.cxincx.jz.setting.export.vm;

import c0.b;
import com.cxincx.base.activity.BaseApplication;
import com.cxincx.base.activity.BaseViewModel;
import com.cxincx.jz.entity.AccountBookEntity;
import java.io.File;
import com.cxincx.jz.core.state.d;

/* JADX INFO: loaded from: classes3.dex */
public class ImportViewModel extends BaseViewModel {
    public AccountBookEntity mAccountBookEntity = d.s().a();
    public int type;

    public static String getTemplateDir() {
        StringBuilder sb = new StringBuilder();
        sb.append(b.h());
        String str = File.separator;
        sb.append(str);
        sb.append(BaseApplication.f1092a.getString(com.cxincx.jz.R.string.app_name));
        sb.append(str);
        sb.append("模板文件");
        return sb.toString();
    }

    public AccountBookEntity getAccountBookEntity() {
        return this.mAccountBookEntity;
    }

    public int getType() {
        return this.type;
    }
    public void loadData() {
    }

    public void setAccountBookEntity(AccountBookEntity accountBookEntity) {
        this.mAccountBookEntity = accountBookEntity;
    }

    public void setType(int i10) {
        this.type = i10;
    }
}
