package com.ledger.jz.ui.debug;
import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.ledger.jz.ui.UiThemes;
/** Debug-only local emulator fixture. Never merged into release. Uses real recognition form callbacks. */
public class RecognitionFixtureActivity extends AppCompatActivity {
 @Override public void onCreate(Bundle state){UiThemes.overlay(this);super.onCreate(state);TextView label=new TextView(this);label.setText("仅调试包：以下为本机样例交易。保存会写入当前测试账本。");label.setTextSize(16);label.setPadding(32,100,32,32);setContentView(label);Intent fixture=new Intent(this,RecognitionFixtureService.class);fixture.putExtras(getIntent());startService(fixture);}
}
