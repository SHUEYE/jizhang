package com.ledger.jz.setting.auto;

import android.app.StatusBarManager;
import android.content.ComponentName;
import android.content.DialogInterface;
import android.graphics.drawable.Icon;
import android.os.Build;
import android.provider.Settings;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.appcompat.app.AlertDialog;
import com.ledger.jz.entity.AppConfigEntity;
import com.ledger.jz.setting.auto.service.AutoService;
import com.ledger.jz.setting.push.tile.OcrCaptureTile;
import com.ledger.jz.widget.CommonSettingSwitch;
import com.ledger.jz.widget.CommonSettingTextView;
import com.hjq.toast.Toaster;
import java.util.function.Consumer;

public final class OcrSettingHelper {

    public static final String KEY_OCR_MODE = "ocr_mode";
    public static final String KEY_OCR_USE_AI = "ocr_use_ai";
    public static final String KEY_OCR_DELAY_MS = "ocr_delay_ms";
    public static final String KEY_OCR_FILTER_STATUS_BAR = "ocr_filter_status_bar";
    public static final String ROW_TAG = "ocr_auto_row";

    public static final int MODE_LOCAL_FIRST = 0;
    public static final int MODE_AI_FIRST = 1;
    public static final int MODE_LOCAL_ONLY = 2;

    private OcrSettingHelper() {
    }

    public static int getOcrMode() {
        int saved = AppConfigEntity.b(KEY_OCR_MODE, -1);
        if (saved >= 0 && saved <= 2) {
            return saved;
        }
        if (!AppConfigEntity.a(KEY_OCR_USE_AI, true)) {
            return MODE_LOCAL_ONLY;
        }
        return MODE_LOCAL_FIRST;
    }

    public static String getModeLabel(int mode) {
        if (mode == MODE_AI_FIRST) return "AI 优先";
        if (mode == MODE_LOCAL_ONLY) return "纯本地";
        return "本地优先·极速";
    }

    public static String getRowSummary() {
        if (Build.VERSION.SDK_INT < 30) {
            return "需 Android 11+";
        }
        if (!AutoService.f2066t) {
            return "需开启无障碍";
        }
        return "已就绪·" + getModeLabel(getOcrMode());
    }

    public static void refreshRowStatus(AutoSettingActivity activity) {
        if (activity == null || activity.mBinding == null || activity.mBinding.layoutNotify == null) {
            return;
        }
        ViewGroup parent = (ViewGroup) activity.mBinding.layoutNotify.getParent();
        if (parent == null) {
            return;
        }
        View row = parent.findViewWithTag(ROW_TAG);
        if (row instanceof CommonSettingTextView) {
            ((CommonSettingTextView) row).setText(getRowSummary());
        }
    }

    public static void addOcrRow(final AutoSettingActivity activity, LinearLayout parent, int index, int vPad) {
        CommonSettingTextView ocrItem = new CommonSettingTextView(activity, null);
        ocrItem.setTag(ROW_TAG);
        ocrItem.setTitle("截屏识别设置");
        ocrItem.setText("");
        ocrItem.removeView(ocrItem.f2422b);
        TextView ocrSub = new TextView(activity, null, 0, com.ledger.jz.R.style.Text_SettingItemSubTitle);
        ocrSub.setText("自定义下拉控制中心一键截屏与离线识别策略");
        ocrSub.setPadding(0, f1.b.j(activity, 4.0f), 0, 0);
        ocrItem.d = ocrSub;
        LinearLayout titleBox = new LinearLayout(activity);
        titleBox.setOrientation(LinearLayout.VERTICAL);
        titleBox.addView(ocrItem.f2422b, new LinearLayout.LayoutParams(LinearLayout.LayoutParams.WRAP_CONTENT, LinearLayout.LayoutParams.WRAP_CONTENT));
        titleBox.addView(ocrSub, new LinearLayout.LayoutParams(LinearLayout.LayoutParams.WRAP_CONTENT, LinearLayout.LayoutParams.WRAP_CONTENT));
        titleBox.setPadding(0, vPad, 0, vPad);
        ocrItem.addView(titleBox, 1, new LinearLayout.LayoutParams(0, LinearLayout.LayoutParams.WRAP_CONTENT, 1.0f));
        com.ledger.jz.core.util.j.e(ocrItem.c, com.ledger.jz.R.drawable.ic_arrow_right, com.ledger.jz.core.util.c.e(activity));
        ocrItem.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                activity.startActivity(new android.content.Intent(activity, AutoOcrSettingActivity.class));
            }
        });
        parent.addView(ocrItem, index, new LinearLayout.LayoutParams(LinearLayout.LayoutParams.MATCH_PARENT, LinearLayout.LayoutParams.WRAP_CONTENT));
    }

    public static void showOcrSettingDialog(final AutoSettingActivity activity) {
        ScrollView scrollView = new ScrollView(activity);
        LinearLayout box = new LinearLayout(activity);
        box.setOrientation(LinearLayout.VERTICAL);
        int padH = f1.b.j(activity, 8.0f);
        int padV = f1.b.j(activity, 8.0f);
        int vPad = f1.b.j(activity, 10.0f);
        int swPadH = f1.b.j(activity, 16.0f);
        box.setPadding(padH, padV, padH, padV);

        boolean overlayOk;
        try {
            overlayOk = Settings.canDrawOverlays(activity);
        } catch (Exception ignored) {
            overlayOk = false;
        }
        final boolean serviceOk = AutoService.f2066t;
        final boolean finalOverlayOk = overlayOk;

        // 1. Service & permission status row
        CommonSettingTextView statusRow = buildTextRow(
                activity,
                "服务与权限状态",
                "无障碍：" + (serviceOk ? "已运行" : "未开启") + "  ·  悬浮窗：" + (overlayOk ? "已授权" : "未授权"),
                (serviceOk && overlayOk) ? "正常" : "去开启",
                vPad);
        statusRow.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (!finalOverlayOk) {
                    AutoSettingActivity.showOverlayDialog(activity);
                } else if (!serviceOk) {
                    kotlin.collections.c0.h(activity.getActivity());
                } else {
                    Toaster.show((CharSequence) "无障碍与悬浮窗权限均已就绪");
                }
            }
        });
        box.addView(statusRow, new LinearLayout.LayoutParams(LinearLayout.LayoutParams.MATCH_PARENT, LinearLayout.LayoutParams.WRAP_CONTENT));

        // 2. 1-tap add Quick Settings tile (Android 13+)
        CommonSettingTextView addTileRow = buildTextRow(
                activity,
                "添加到下拉控制中心",
                "将「截屏记账」快捷磁贴添加到系统控制中心",
                Build.VERSION.SDK_INT >= 33 ? "一键添加" : "查看方法",
                vPad);
        addTileRow.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                requestAddTile(activity);
            }
        });
        box.addView(addTileRow, new LinearLayout.LayoutParams(LinearLayout.LayoutParams.MATCH_PARENT, LinearLayout.LayoutParams.WRAP_CONTENT));

        // 3. Parsing speed / accuracy mode picker
        final int[] modeHolder = new int[]{getOcrMode()};
        final CommonSettingTextView modeRow = buildTextRow(
                activity,
                "识别解析策略",
                "本地优先不到1秒即可弹窗；AI优先分类更细但需等待网络",
                getModeLabel(modeHolder[0]),
                vPad);
        modeRow.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String[] labels = new String[]{
                        "本地优先·极速（推荐，本地失败再走AI）",
                        "AI 优先（分类最准，约 2~3 秒）",
                        "纯本地（完全离线，不耗 AI 额度）"
                };
                com.ledger.jz.widget.dialog.d.o(activity, labels, false, new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialog, int which) {
                        if (which >= 0 && which <= 2) {
                            modeHolder[0] = which;
                            modeRow.setText(getModeLabel(which));
                        }
                    }
                });
            }
        });
        box.addView(modeRow, new LinearLayout.LayoutParams(LinearLayout.LayoutParams.MATCH_PARENT, LinearLayout.LayoutParams.WRAP_CONTENT));

        // 4. Filter top status bar switch
        final CommonSettingSwitch swStatus = buildSwitchRow(
                activity,
                "自动过滤顶部状态栏",
                "裁剪屏幕顶部状态栏与底部导航条，提速并防止误识别金额",
                AppConfigEntity.a(KEY_OCR_FILTER_STATUS_BAR, true),
                vPad,
                swPadH);
        box.addView(swStatus, new LinearLayout.LayoutParams(LinearLayout.LayoutParams.MATCH_PARENT, LinearLayout.LayoutParams.WRAP_CONTENT));

        // 5. Collapse delay picker
        final int[] delayHolder = new int[]{normalizeDelay(AppConfigEntity.b(KEY_OCR_DELAY_MS, 400))};
        final CommonSettingTextView delayRow = buildTextRow(
                activity,
                "收起下拉栏延迟",
                "等待控制中心完全收起后再截屏，数值越小越快",
                delayHolder[0] + "ms",
                vPad);
        delayRow.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                final int[] values = new int[]{300, 400, 600, 900};
                String[] labels = new String[]{"300ms（极速）", "400ms（推荐）", "600ms（稳妥）", "900ms（慢速兼容）"};
                com.ledger.jz.widget.dialog.d.o(activity, labels, false, new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialog, int which) {
                        if (which >= 0 && which < values.length) {
                            delayHolder[0] = values[which];
                            delayRow.setText(delayHolder[0] + "ms");
                        }
                    }
                });
            }
        });
        box.addView(delayRow, new LinearLayout.LayoutParams(LinearLayout.LayoutParams.MATCH_PARENT, LinearLayout.LayoutParams.WRAP_CONTENT));

        // 6. Tip note in native subtitle style
        TextView tip = new TextView(activity, null, 0, com.ledger.jz.R.style.Text_SettingItemSubTitle);
        tip.setText("提示：默认已开启「本地优先·极速」与智能缩图预热；若遇到极复杂账单想让 AI 精细分类，可切换为「AI 优先」。");
        tip.setPadding(swPadH, f1.b.j(activity, 8.0f), swPadH, f1.b.j(activity, 4.0f));
        box.addView(tip, new LinearLayout.LayoutParams(LinearLayout.LayoutParams.MATCH_PARENT, LinearLayout.LayoutParams.WRAP_CONTENT));

        scrollView.addView(box);
        AlertDialog dialog = com.ledger.jz.widget.dialog.d.a(activity).create();
        dialog.setTitle("截屏 OCR 记账设置");
        dialog.setView(scrollView);
        dialog.setButton(DialogInterface.BUTTON_POSITIVE, "保存", new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface d, int which) {
                AppConfigEntity.d(Integer.valueOf(modeHolder[0]), KEY_OCR_MODE);
                AppConfigEntity.d(Boolean.valueOf(modeHolder[0] != MODE_LOCAL_ONLY), KEY_OCR_USE_AI);
                AppConfigEntity.d(Boolean.valueOf(swStatus.c.isChecked()), KEY_OCR_FILTER_STATUS_BAR);
                AppConfigEntity.d(Integer.valueOf(delayHolder[0]), KEY_OCR_DELAY_MS);
                refreshRowStatus(activity);
                Toaster.show((CharSequence) "截屏 OCR 设置已保存");
            }
        });
        dialog.setButton(DialogInterface.BUTTON_NEGATIVE, "取消", (DialogInterface.OnClickListener) null);
        dialog.show();
    }

    private static CommonSettingTextView buildTextRow(AutoSettingActivity activity, String title, String sub, String value, int vPad) {
        CommonSettingTextView row = new CommonSettingTextView(activity, null);
        row.setTitle(title);
        row.setText(value);
        row.removeView(row.f2422b);
        TextView subView = new TextView(activity, null, 0, com.ledger.jz.R.style.Text_SettingItemSubTitle);
        subView.setText(sub);
        subView.setPadding(0, f1.b.j(activity, 4.0f), 0, 0);
        row.d = subView;
        LinearLayout titleBox = new LinearLayout(activity);
        titleBox.setOrientation(LinearLayout.VERTICAL);
        titleBox.addView(row.f2422b, new LinearLayout.LayoutParams(LinearLayout.LayoutParams.WRAP_CONTENT, LinearLayout.LayoutParams.WRAP_CONTENT));
        titleBox.addView(subView, new LinearLayout.LayoutParams(LinearLayout.LayoutParams.WRAP_CONTENT, LinearLayout.LayoutParams.WRAP_CONTENT));
        titleBox.setPadding(0, vPad, 0, vPad);
        row.addView(titleBox, 1, new LinearLayout.LayoutParams(0, LinearLayout.LayoutParams.WRAP_CONTENT, 1.0f));
        com.ledger.jz.core.util.j.e(row.c, com.ledger.jz.R.drawable.ic_arrow_right, com.ledger.jz.core.util.c.e(activity));
        return row;
    }

    private static CommonSettingSwitch buildSwitchRow(AutoSettingActivity activity, String title, String sub, boolean checked, int vPad, int hPad) {
        CommonSettingSwitch sw = new CommonSettingSwitch(activity, null);
        sw.setTitle(title);
        sw.removeView(sw.f2419a);
        TextView subView = new TextView(activity, null, 0, com.ledger.jz.R.style.Text_SettingItemSubTitle);
        subView.setText(sub);
        subView.setPadding(0, f1.b.j(activity, 4.0f), 0, 0);
        sw.f2420b = subView;
        LinearLayout titleBox = new LinearLayout(activity);
        titleBox.setOrientation(LinearLayout.VERTICAL);
        titleBox.addView(sw.f2419a, new LinearLayout.LayoutParams(LinearLayout.LayoutParams.WRAP_CONTENT, LinearLayout.LayoutParams.WRAP_CONTENT));
        titleBox.addView(subView, new LinearLayout.LayoutParams(LinearLayout.LayoutParams.WRAP_CONTENT, LinearLayout.LayoutParams.WRAP_CONTENT));
        titleBox.setPadding(0, vPad, 0, vPad);
        sw.setPadding(hPad, 0, hPad, 0);
        sw.addView(titleBox, 0, new LinearLayout.LayoutParams(0, LinearLayout.LayoutParams.WRAP_CONTENT, 1.0f));
        sw.setCheckedWithoutAnim(checked);
        sw.setOnClickListener(new com.ledger.jz.widget.d(sw, 1));
        return sw;
    }

    private static int normalizeDelay(int ms) {
        if (ms < 200) return 300;
        if (ms > 1500) return 900;
        return ms;
    }

    public static void requestAddTilePublic(final android.content.Context activity) {
        if (Build.VERSION.SDK_INT < 33) {
            Toaster.show((CharSequence) "请下拉控制中心点击「编辑」，将「截屏记账」拖入常用栏");
            return;
        }
        try {
            StatusBarManager sbm = activity.getSystemService(StatusBarManager.class);
            if (sbm == null) {
                Toaster.show((CharSequence) "请下拉控制中心点击「编辑」，手动添加「截屏记账」");
                return;
            }
            sbm.requestAddTileService(
                    new ComponentName(activity, OcrCaptureTile.class),
                    activity.getString(com.ledger.jz.R.string.tile_ocr),
                    Icon.createWithResource(activity, com.ledger.jz.R.drawable.ic_tile_ocr),
                    activity.getMainExecutor(),
                    new Consumer<Integer>() {
                        @Override
                        public void accept(Integer resultCode) {
                            if (resultCode == null) return;
                            int code = resultCode.intValue();
                            if (code == StatusBarManager.TILE_ADD_REQUEST_RESULT_TILE_ADDED) {
                                Toaster.show((CharSequence) "已成功将「截屏记账」添加到控制中心");
                            } else if (code == StatusBarManager.TILE_ADD_REQUEST_RESULT_TILE_ALREADY_ADDED) {
                                Toaster.show((CharSequence) "「截屏记账」已在控制中心中");
                            } else if (code == StatusBarManager.TILE_ADD_REQUEST_RESULT_TILE_NOT_ADDED) {
                                Toaster.show((CharSequence) "已取消添加，可随时在控制中心编辑栏手动添加");
                            }
                        }
                    });
        } catch (Throwable t) {
            Toaster.show((CharSequence) "请下拉控制中心点击「编辑」，手动添加「截屏记账」");
        }
    }

    private static void requestAddTile(final AutoSettingActivity activity) {
        requestAddTilePublic(activity);
    }
}
