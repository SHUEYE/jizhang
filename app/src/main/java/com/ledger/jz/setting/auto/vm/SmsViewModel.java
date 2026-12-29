package com.ledger.jz.setting.auto.vm;

import androidx.lifecycle.MutableLiveData;
import com.ledger.base.activity.BaseViewModel;
import com.ledger.jz.entity.SmsEntity;
import com.ledger.jz.setting.auto.parser.a;
import com.ledger.jz.setting.recycle.j;
import java.util.ArrayList;
import java.util.List;
import com.ledger.jz.core.util.g;

/* JADX INFO: loaded from: classes3.dex */
public class SmsViewModel extends BaseViewModel {
    public final MutableLiveData<List<SmsEntity>> mLiveData = new MutableLiveData<>();
    public a mSmsDetailParser;
    public int mUnreadNum;

    public MutableLiveData<List<SmsEntity>> getLiveData() {
        return this.mLiveData;
    }

    public a getSmsDetailParser() {
        return this.mSmsDetailParser;
    }

    public int getUnreadNum() {
        return this.mUnreadNum;
    }
    public void loadData() {
        g.a(new j(9, this));
    }

    public void readAll() {
        List<SmsEntity> value = this.mLiveData.getValue();
        ArrayList arrayList = new ArrayList();
        if (k0.a.C(value)) {
            for (SmsEntity smsEntity : value) {
                if (!smsEntity.read) {
                    smsEntity.read = true;
                    arrayList.add(smsEntity);
                }
            }
            if (k0.a.C(arrayList)) {
                g.a(new d4.a(arrayList, 1));
            }
        }
    }

    public void readOne() {
        this.mUnreadNum--;
    }

    public void testSms() {
    }
}
