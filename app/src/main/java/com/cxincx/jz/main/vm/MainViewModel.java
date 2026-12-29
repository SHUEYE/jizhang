package com.cxincx.jz.main.vm;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ShortcutManager;
import android.graphics.drawable.Icon;
import android.content.pm.ShortcutInfo;
import androidx.lifecycle.MutableLiveData;
import com.cxincx.base.activity.BaseViewModel;
import com.cxincx.jz.detail.DetailCreateActivity;
import com.cxincx.jz.detail.search.SearchActivity;
import com.cxincx.jz.entity.AppConfigEntity;
import f1.b;
import java.util.ArrayList;
import o1.i;
import com.cxincx.jz.core.util.g;

/* JADX INFO: loaded from: classes3.dex */
public class MainViewModel extends BaseViewModel {
    public int mBottomBarStyle;
    public int mCurrentSelectId;
    public final MutableLiveData<Long> mNetTimeLiveData = new MutableLiveData<>();
    public boolean mExitApp = true;
    public boolean mOpenAccessibilitySetting = false;

    public MainViewModel() {
        int iB = AppConfigEntity.b("bottom_bar_style", 0);
        this.mBottomBarStyle = iB;
        this.mCurrentSelectId = iB != 2 ? 0 : 1;
    }

    public int getBottomBarStyle() {
        return this.mBottomBarStyle;
    }

    public int getCurrentSelectId() {
        return this.mCurrentSelectId;
    }

    public MutableLiveData<Long> getNetTimeLiveData() {
        return this.mNetTimeLiveData;
    }

    public boolean isExitApp() {
        return this.mExitApp;
    }

    public boolean isOpenAccessibilitySetting() {
        return this.mOpenAccessibilitySetting;
    }
    public void loadData() {
    }

    public void requestNetworkTime() {
        g.a(new i(14, this));
    }

    public void setBottomBarStyle(int i10) {
        this.mBottomBarStyle = i10;
    }

    public void setCurrentSelectId(int i10) {
        this.mCurrentSelectId = i10;
    }

    public void setExitApp(boolean z4) {
        this.mExitApp = z4;
    }

    public void setOpenAccessibilitySetting(boolean z4) {
        this.mOpenAccessibilitySetting = z4;
    }

    public void setupShortcuts(Context context) {
        if (b.s(25)) {
            boolean zP = b.p();
            try {
                ShortcutManager shortcutManagerF = context.getSystemService(ShortcutManager.class);
                ArrayList<ShortcutInfo> arrayList = new ArrayList<>();
                Intent intent = new Intent(context, (Class<?>) DetailCreateActivity.class);
                intent.setAction("android.intent.action.VIEW");
                if (!zP) {
                    intent.addFlags(8388608);
                }
                arrayList.add(new ShortcutInfo.Builder(context, "create").setShortLabel(context.getString(com.cxincx.jz.R.string.shortcut_create)).setLongLabel(context.getString(com.cxincx.jz.R.string.shortcut_create)).setIcon(Icon.createWithResource(context, com.cxincx.jz.R.drawable.ic_shortcut_create)).setIntent(intent).build());
                Intent intent2 = new Intent(context, (Class<?>) DetailCreateActivity.class);
                intent2.putExtra("INIT_TEMPLATE", true);
                intent2.setAction("android.intent.action.VIEW");
                if (!zP) {
                    intent2.addFlags(8388608);
                }
                arrayList.add(new ShortcutInfo.Builder(context, "template").setShortLabel(context.getString(com.cxincx.jz.R.string.template_title)).setLongLabel(context.getString(com.cxincx.jz.R.string.template_title)).setIcon(Icon.createWithResource(context, com.cxincx.jz.R.drawable.ic_shortcut_template)).setIntent(intent2).build());
                Intent intent3 = new Intent(context, (Class<?>) SearchActivity.class);
                intent3.setAction("android.intent.action.VIEW");
                if (!zP) {
                    intent3.addFlags(8388608);
                }
                arrayList.add(new ShortcutInfo.Builder(context, "search").setShortLabel(context.getString(com.cxincx.jz.R.string.action_search)).setLongLabel(context.getString(com.cxincx.jz.R.string.action_search)).setIcon(Icon.createWithResource(context, com.cxincx.jz.R.drawable.ic_shortcut_search)).setIntent(intent3).build());
                if (shortcutManagerF != null) {
                    shortcutManagerF.setDynamicShortcuts(arrayList);
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }
}
