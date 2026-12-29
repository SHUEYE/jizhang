package com.ledger.jz.ui;

import android.content.Context;
import android.graphics.Typeface;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.ledger.jz.BuildConfig;

/** Local release notes, with no remote update or promotional actions. */
public final class UiReleaseNotes {
    private UiReleaseNotes() {}

    public static View content(Context context) {
        UiThemes.Palette palette = UiThemes.palette(context);
        LinearLayout body = column(context);
        int edge = UiThemes.dp(context, 20);
        body.setPadding(edge, UiThemes.dp(context, 12), edge, UiThemes.dp(context, 32));
        body.setBackgroundColor(palette.bg);

        TextView current = UiThemes.text(context, "本次更新", 18, palette.ink);
        current.setTypeface(null, Typeface.BOLD);
        body.addView(current);
        TextView version = UiThemes.text(context, BuildConfig.VERSION_NAME, 12, palette.muted);
        version.setPadding(0, UiThemes.dp(context, 6), 0, UiThemes.dp(context, 24));
        body.addView(version);

        item(body, palette, "三套主题与统一管理", "提供留白、方格、序列。主题卡片统一为收藏、使用、删除，点击卡片或预览图查看详情；导入示例与对应主题合并展示。");
        item(body, palette, "主题文件导入与回退", "从商店右上角导入主题，支持原生预览、应用、同标识更新及恢复上一版。删除主题不删除账本数据。");
        item(body, palette, "首页与账户模块独立编辑", "可分别配置标题、内容字段及顺序、显示隐藏、模块布局、底色、字号、圆角和间距。工坊配置由应用原生渲染，继续使用真实账本数据。");
        item(body, palette, "表格与图表自定义", "提供表格、排行、折线、柱状、环形、热力图和指标卡。可配置指标、分组、筛选、表格列与明细，也可放在首页。");
        item(body, palette, "悬浮胶囊导航", "底部采用半透明悬浮胶囊和圆角选中态，中间增加记账按钮；仍可选择常规底栏或顶部导航。");
        item(body, palette, "账单表头与页面切换", "账单采用合并单行表头，主页面内部切换统一导航，修复跳入另一套账单界面的问题，并改善搜索与页面刷新。");
        item(body, palette, "自动识别卡片", "每套主题的顶部、底部各保留两个具名样式，可独立选择。保留原有核对、草稿和保存功能，完善金额编辑及键盘适配。");
        item(body, palette, "数据兼容与备份整理", "沿用原数据恢复和账单导入方式，兼容原应用的备份与账单文件。移除阿里云盘备份，保留本地、坚果云及 WebDAV。");
        item(body, palette, "界面与名称整理", "应用内名称统一为记账，金额采用常规字号。关于页只显示本地更新说明，移除多余入口和底部信息。");
        return body;
    }

    private static LinearLayout column(Context context) {
        LinearLayout layout = new LinearLayout(context);
        layout.setOrientation(LinearLayout.VERTICAL);
        return layout;
    }

    private static void item(LinearLayout body, UiThemes.Palette palette, String title, String description) {
        Context context = body.getContext();
        LinearLayout row = new LinearLayout(context);
        TextView bullet = UiThemes.text(context, "•", 17, palette.accent);
        row.addView(bullet, new LinearLayout.LayoutParams(UiThemes.dp(context, 18), -2));
        LinearLayout copy = column(context);
        TextView heading = UiThemes.text(context, title, 14, palette.ink);
        heading.setTypeface(null, Typeface.BOLD);
        copy.addView(heading);
        TextView detail = UiThemes.text(context, description, 13, palette.muted);
        detail.setLineSpacing(UiThemes.dp(context, 4), 1);
        detail.setPadding(0, UiThemes.dp(context, 6), 0, 0);
        copy.addView(detail);
        row.addView(copy, new LinearLayout.LayoutParams(0, -2, 1));
        LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(-1, -2);
        params.bottomMargin = UiThemes.dp(context, 22);
        body.addView(row, params);
    }
}
