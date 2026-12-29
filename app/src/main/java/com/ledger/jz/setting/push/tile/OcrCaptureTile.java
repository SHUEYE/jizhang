package com.ledger.jz.setting.push.tile;

import android.app.PendingIntent;
import android.content.Intent;
import android.os.Build;
import android.service.quicksettings.Tile;
import androidx.annotation.RequiresApi;
import com.ledger.jz.core.db.h;
import com.ledger.jz.setting.auto.AutoSettingActivity;
import com.ledger.jz.setting.auto.service.AutoService;
import com.hjq.toast.Toaster;
import f1.b;

@RequiresApi(api = 24)
public class OcrCaptureTile extends BaseTile {

    @Override
    public void onStartListening() {
        super.onStartListening();
        Tile tile = getQsTile();
        if (tile != null) {
            tile.setState(AutoService.f2066t ? Tile.STATE_ACTIVE : Tile.STATE_INACTIVE);
            tile.updateTile();
        }
    }

    @Override
    public void onClick() {
        if (!h.w()) {
            Toaster.show(com.ledger.jz.R.string.data_no_init);
            return;
        }
        if (Build.VERSION.SDK_INT < 30) {
            Toaster.show((CharSequence) "截屏识别需要 Android 11 及以上系统");
            return;
        }
        if (!AutoService.f2066t) {
            Toaster.show((CharSequence) "请先开启「记账-自动记账」无障碍服务");
            launchAndCollapse(AutoSettingActivity.class, true);
            return;
        }
        launchAndCollapse(OcrTriggerActivity.class, false);
    }

    private void launchAndCollapse(Class<?> targetCls, boolean applyTileFlag) {
        Intent intent = new Intent(this, targetCls);
        if (applyTileFlag) {
            BaseTile.a(intent);
        }
        if (!b.s(34)) {
            intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
            startActivityAndCollapse(intent);
            return;
        }
        intent.setAction(String.valueOf(System.currentTimeMillis()));
        PendingIntent pi = PendingIntent.getActivity(this, 0, intent, 201326592);
        startActivityAndCollapse(pi);
    }
}
