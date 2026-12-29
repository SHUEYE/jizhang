package com.ledger.jz.setting.auto;

import android.content.DialogInterface;
import android.content.Intent;
import android.text.InputType;
import android.view.View;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.appcompat.app.AlertDialog;
import com.ledger.jz.detail.DetailListActivity;
import com.ledger.jz.detail.vm.DetailQueryModel;
import com.ledger.jz.entity.AccountBookEntity;
import com.ledger.jz.entity.AccountBookEntity_;
import com.ledger.jz.entity.AppConfigEntity;
import com.ledger.jz.setting.AutoNotifySettingActivity;
import com.ledger.jz.setting.HelpActivity;
import com.ledger.jz.widget.CommonSettingSwitch;
import com.ledger.jz.widget.CommonSettingTextView;
import com.hjq.toast.Toaster;
import io.objectbox.query.Query;
import io.objectbox.query.QueryBuilder;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class o implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2051a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ AutoSettingActivity f2052b;

    public /* synthetic */ o(AutoSettingActivity autoSettingActivity, int i10) {
        this.f2051a = i10;
        this.f2052b = autoSettingActivity;
    }
    public final void onClick(View view) {
        switch (this.f2051a) {
            case 0:
                HelpActivity.start(this.f2052b.getActivity(), "file:///android_asset/support/auto/index.html");
                break;
            case 1:
                if (this.f2052b.mBinding.switchAuto.c.isChecked()) {
                    this.f2052b.mBinding.switchAuto.setChecked(false);
                } else if (o1.a.f7875i || !AutoSettingActivity.canUse()) {
                    o1.a.w(this.f2052b, 0, new com.ledger.jz.chart.g(12, this), null, true);
                } else {
                    this.f2052b.openAutoService();
                }
                break;
            case 2:
                AutoSettingActivity autoSettingActivity = this.f2052b;
                autoSettingActivity.startActivity(new Intent(autoSettingActivity.getActivity(), (Class<?>) AutoNotifySettingActivity.class));
                break;
            case 3:
                AutoSettingActivity autoSettingActivity2 = this.f2052b;
                autoSettingActivity2.startActivity(new Intent(autoSettingActivity2.getActivity(), (Class<?>) AutoDefaultTypeActivity.class));
                break;
            case 4:
                if (this.f2052b.mBinding.switchSms.c.isChecked()) {
                    this.f2052b.mBinding.switchSms.setChecked(false);
                } else if (o1.a.f7875i || !AutoSettingActivity.canUse()) {
                    o1.a.w(this.f2052b, 0, new com.ledger.jz.chart.g(13, this), null, true);
                } else {
                    this.f2052b.openSms();
                }
                break;
            case 5:
                d3.b.a("auto_open_list");
                DetailQueryModel detailQueryModel = new DetailQueryModel();
                detailQueryModel.f1563x = 2;
                int i10 = com.ledger.jz.R.string.auto_detail_list_title;
                AutoSettingActivity autoSettingActivity3 = this.f2052b;
                detailQueryModel.f1544a = autoSettingActivity3.getString(i10);
                detailQueryModel.f1564y = true;
                detailQueryModel.f1545b = com.ledger.jz.R.string.auto_detail_empty_tip;
                detailQueryModel.c = false;
                detailQueryModel.d = false;
                detailQueryModel.f1546e = false;
                detailQueryModel.C = 500L;
                detailQueryModel.F = true;
                DetailListActivity.start(autoSettingActivity3.getActivity(), detailQueryModel);
                break;
            case 6:
                AutoSettingActivity autoSettingActivity4 = this.f2052b;
                autoSettingActivity4.startActivity(new Intent(autoSettingActivity4.getActivity(), (Class<?>) SmsActivity.class));
                break;
            case 7:
                AutoSettingActivity autoSettingActivity5 = this.f2052b;
                autoSettingActivity5.startActivity(new Intent(autoSettingActivity5.getActivity(), (Class<?>) AutoAccountSettingActivity.class));
                break;
            case 8:
                QueryBuilder queryBuilderL = com.ledger.jz.core.db.h.n(AccountBookEntity.class).l();
                queryBuilderL.equal(AccountBookEntity_.isDelete, false);
                queryBuilderL.order(AccountBookEntity_.order, 0);
                Query queryD = queryBuilderL.build();
                List listR = queryD.find();
                queryD.close();
                String[] strArr = new String[listR.size() + 2];
                int i11 = com.ledger.jz.R.string.auto_book_default_cur;
                AutoSettingActivity autoSettingActivity6 = this.f2052b;
                strArr[0] = autoSettingActivity6.getString(i11);
                strArr[1] = autoSettingActivity6.getString(com.ledger.jz.R.string.auto_book_default);
                for (int i12 = 0; i12 < listR.size(); i12++) {
                    strArr[i12 + 2] = ((AccountBookEntity) listR.get(i12)).name;
                }
                com.ledger.jz.widget.dialog.d.o(autoSettingActivity6.getActivity(), strArr, false, new com.ledger.jz.account.p(this, strArr, listR, 7));
                break;
            case 9:
                HelpActivity.start(this.f2052b.getActivity(), "file:///android_asset/support/auto/16.html");
                break;
            case 10:
                AutoSettingActivity autoSettingActivity7 = this.f2052b;
                autoSettingActivity7.startActivity(new Intent(autoSettingActivity7.getActivity(), (Class<?>) AutoDraftActivity.class));
                break;
            case 11:
                AutoSettingActivity autoSettingActivity8 = this.f2052b;
                autoSettingActivity8.startActivity(new Intent(autoSettingActivity8.getActivity(), (Class<?>) AutoConfigActivity.class));
                break;
            case 12:
                AutoSettingActivity autoSettingActivity9 = this.f2052b;
                autoSettingActivity9.startActivity(new Intent(autoSettingActivity9.getActivity(), (Class<?>) SmsFilterActivity.class));
                break;
            case 13:
                com.ledger.jz.widget.dialog.d.k(this.f2052b.getActivity(), com.ledger.jz.R.array.auto_remark, new com.ledger.jz.book.f(28, this));
                break;
            case 14:
                com.ledger.jz.widget.dialog.d.k(this.f2052b.getActivity(), com.ledger.jz.R.array.auto_tag, new com.ledger.jz.book.f(29, this));
                break;
            case 100: {
                AutoSettingActivity activity = this.f2052b;
                String[] styles = new String[]{"经典底部面板", "顶部悬浮卡片"};
                com.ledger.jz.widget.dialog.d.o(activity, styles, false, new q(activity, 100));
                break;
            }
            case 101: {
                AutoSettingActivity activity = this.f2052b;
                ScrollView scrollView = new ScrollView(activity);
                LinearLayout box = new LinearLayout(activity);
                box.setOrientation(LinearLayout.VERTICAL);
                int padH = f1.b.j(activity, 16.0f);
                int padV = f1.b.j(activity, 8.0f);
                box.setPadding(padH, padV, padH, padV);

                CommonSettingSwitch swEnable = new CommonSettingSwitch(activity, null);
                swEnable.setTag("ai_sw_enable");
                swEnable.setTitle("启用 AI 识别");
                swEnable.setCheckedWithoutAnim(AppConfigEntity.a("ai_auto_enable", false));
                swEnable.setOnClickListener(new com.ledger.jz.widget.d(swEnable, 1));
                box.addView(swEnable, new LinearLayout.LayoutParams(LinearLayout.LayoutParams.MATCH_PARENT, LinearLayout.LayoutParams.WRAP_CONTENT));

                CommonSettingSwitch swFirst = new CommonSettingSwitch(activity, null);
                swFirst.setTag("ai_sw_first");
                swFirst.setTitle("优先使用 AI 解析");
                swFirst.removeView(swFirst.f2419a);
                TextView firstSub = new TextView(activity, null, 0, com.ledger.jz.R.style.Text_SettingItemSubTitle);
                firstSub.setText("关闭：本地规则优先，失败自动 AI 兜底");
                firstSub.setPadding(0, f1.b.j(activity, 4.0f), 0, 0);
                swFirst.f2420b = firstSub;
                LinearLayout firstTitleBox = new LinearLayout(activity);
                firstTitleBox.setOrientation(LinearLayout.VERTICAL);
                firstTitleBox.addView(swFirst.f2419a, new LinearLayout.LayoutParams(LinearLayout.LayoutParams.WRAP_CONTENT, LinearLayout.LayoutParams.WRAP_CONTENT));
                firstTitleBox.addView(firstSub, new LinearLayout.LayoutParams(LinearLayout.LayoutParams.WRAP_CONTENT, LinearLayout.LayoutParams.WRAP_CONTENT));
                int vPad = f1.b.j(activity, 8.0f);
                firstTitleBox.setPadding(0, vPad, 0, vPad);
                swFirst.setPadding(padH, 0, padH, 0);
                swFirst.addView(firstTitleBox, 0, new LinearLayout.LayoutParams(0, LinearLayout.LayoutParams.WRAP_CONTENT, 1.0f));
                swFirst.setCheckedWithoutAnim(AppConfigEntity.a("ai_auto_first", false));
                swFirst.setOnClickListener(new com.ledger.jz.widget.d(swFirst, 1));
                box.addView(swFirst, new LinearLayout.LayoutParams(LinearLayout.LayoutParams.MATCH_PARENT, LinearLayout.LayoutParams.WRAP_CONTENT));

                CommonSettingTextView presetDeepSeek = new CommonSettingTextView(activity, null);
                presetDeepSeek.setTitle("DeepSeek 预设");
                presetDeepSeek.setText("一键填入");
                com.ledger.jz.core.util.j.e(presetDeepSeek.c, com.ledger.jz.R.drawable.ic_arrow_right, com.ledger.jz.core.util.c.e(activity));
                presetDeepSeek.setOnClickListener(new o(activity, 102));
                box.addView(presetDeepSeek, new LinearLayout.LayoutParams(LinearLayout.LayoutParams.MATCH_PARENT, LinearLayout.LayoutParams.WRAP_CONTENT));

                TextView lblUrl = new TextView(activity, null, 0, com.ledger.jz.R.style.Text_Category);
                lblUrl.setText("接口地址 (Base URL)");
                box.addView(lblUrl);
                EditText etUrl = new EditText(activity);
                etUrl.setTag("ai_et_url");
                etUrl.setHint("https://api.deepseek.com/v1");
                etUrl.setSingleLine(true);
                etUrl.setText(AppConfigEntity.c("ai_api_url", "https://api.deepseek.com/v1"));
                box.addView(etUrl, new LinearLayout.LayoutParams(LinearLayout.LayoutParams.MATCH_PARENT, LinearLayout.LayoutParams.WRAP_CONTENT));

                TextView lblKey = new TextView(activity, null, 0, com.ledger.jz.R.style.Text_Category);
                lblKey.setText("API Key（仅存本机）");
                box.addView(lblKey);
                EditText etKey = new EditText(activity);
                etKey.setTag("ai_et_key");
                etKey.setHint("sk-...");
                etKey.setSingleLine(true);
                etKey.setInputType(InputType.TYPE_CLASS_TEXT | InputType.TYPE_TEXT_VARIATION_PASSWORD);
                etKey.setText(AppConfigEntity.c("ai_api_key", ""));
                box.addView(etKey, new LinearLayout.LayoutParams(LinearLayout.LayoutParams.MATCH_PARENT, LinearLayout.LayoutParams.WRAP_CONTENT));

                TextView lblModel = new TextView(activity, null, 0, com.ledger.jz.R.style.Text_Category);
                lblModel.setText("模型名称 (Model)");
                box.addView(lblModel);
                EditText etModel = new EditText(activity);
                etModel.setTag("ai_et_model");
                etModel.setHint("deepseek-chat / gpt-4o-mini 等");
                etModel.setSingleLine(true);
                etModel.setText(AppConfigEntity.c("ai_api_model", "deepseek-chat"));
                box.addView(etModel, new LinearLayout.LayoutParams(LinearLayout.LayoutParams.MATCH_PARENT, LinearLayout.LayoutParams.WRAP_CONTENT));
                activity.mBinding.layoutNotify.setTag(etModel);

                CommonSettingTextView fetchModels = new CommonSettingTextView(activity, null);
                fetchModels.setTitle("从接口获取模型列表");
                fetchModels.setText("选择");
                com.ledger.jz.core.util.j.e(fetchModels.c, com.ledger.jz.R.drawable.ic_arrow_right, com.ledger.jz.core.util.c.e(activity));
                fetchModels.setOnClickListener(new o(activity, 103));
                box.addView(fetchModels, new LinearLayout.LayoutParams(LinearLayout.LayoutParams.MATCH_PARENT, LinearLayout.LayoutParams.WRAP_CONTENT));

                scrollView.addView(box);
                AlertDialog dialog = com.ledger.jz.widget.dialog.d.a(activity).create();
                dialog.setTitle("AI 大模型识别设置");
                dialog.setView(scrollView);
                dialog.setButton(DialogInterface.BUTTON_POSITIVE, "保存", new q(activity, 101));
                dialog.setButton(DialogInterface.BUTTON_NEUTRAL, "测试连接", new q(activity, 102));
                dialog.setButton(DialogInterface.BUTTON_NEGATIVE, "取消", (DialogInterface.OnClickListener) null);
                dialog.show();
                break;
            }
            case 102: {
                View root = view != null ? view.getRootView() : null;
                if (root != null) {
                    View u = root.findViewWithTag("ai_et_url");
                    View m = root.findViewWithTag("ai_et_model");
                    if (u instanceof EditText) {
                        ((EditText) u).setText("https://api.deepseek.com/v1");
                    }
                    if (m instanceof EditText) {
                        ((EditText) m).setText("deepseek-chat");
                    }
                    Toaster.show("已填入 DeepSeek 官方配置");
                }
                break;
            }
            case 103: {
                AutoSettingActivity activity = this.f2052b;
                View root = view != null ? view.getRootView() : null;
                if (root != null) {
                    View u = root.findViewWithTag("ai_et_url");
                    View k = root.findViewWithTag("ai_et_key");
                    String url = u instanceof EditText ? ((EditText) u).getText().toString().trim() : "";
                    String key = k instanceof EditText ? ((EditText) k).getText().toString().trim() : "";
                    if (url.isEmpty() || key.isEmpty()) {
                        Toaster.show("请先填写接口地址和 API Key");
                    } else {
                        Toaster.show("正在获取模型列表...");
                        com.ledger.jz.core.util.g.a(new com.ledger.jz.setting.auto.accessibility.e(null, new Object[]{activity, url, key}, 0L, 102));
                    }
                }
                break;
            }
            default:
                com.ledger.jz.widget.dialog.d.k(this.f2052b.getActivity(), com.ledger.jz.R.array.auto_tag, new s(0, this));
                break;
        }
    }
}
