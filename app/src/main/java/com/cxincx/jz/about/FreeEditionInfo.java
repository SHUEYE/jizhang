package com.cxincx.jz.about;
import android.app.Activity;
import com.google.android.material.dialog.MaterialAlertDialogBuilder;
/** Information destination for historical feature-help links. */
public final class FreeEditionInfo {
    private FreeEditionInfo() {}
    public static void showDialog(Activity activity, int ignoredLegacyFeature) {
        new MaterialAlertDialogBuilder(activity).setTitle("免费开源版")
            .setMessage("本应用不提供付费解锁。请返回对应功能继续使用；如操作失败，请提交脱敏的问题反馈。")
            .setPositiveButton(android.R.string.ok, null).show();
    }
}
