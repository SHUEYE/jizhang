package com.cxincx.jz.about;
import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
/** Free edition information; contains no orders, payment SDK, or purchase links. */
public final class FreeEditionActivity extends AppCompatActivity {
    public static void show(Activity activity, String ignoredLegacyValue) {
        activity.startActivity(new Intent(activity, FreeEditionActivity.class));
    }
    @Override public void onCreate(Bundle state) {
        super.onCreate(state);
        setTitle("免费开源版");
        TextView content=new TextView(this);
        int padding=(int)(24*getResources().getDisplayMetrics().density);
        content.setPadding(padding,padding,padding,padding);
        content.setTextSize(18);
        content.setText("记账 · 免费开源版\n\n本应用不售卖会员，不提供充值、订阅或购买入口。\n\n源码中的原创部分采用 MIT 许可证。\n\n自行配置的 AI、云存储等外部服务，可能由其服务提供者收费。");
        setContentView(content);
    }
}
