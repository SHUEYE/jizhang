package com.ledger.jz.ui.debug;
import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
import com.ledger.jz.entity.AppConfigEntity;
import com.ledger.jz.setting.auto.AutoWidget;
import com.ledger.jz.setting.auto.parser.ParserModel;
import com.ledger.jz.setting.auto.service.NotificationBillParser;
public class RecognitionFixtureService extends Service {
 @Override public IBinder onBind(Intent intent){return null;}
 @Override public int onStartCommand(Intent intent,int flags,int id){
  if(intent==null)return START_NOT_STICKY;
  AppConfigEntity.d(intent.getIntExtra("test_position",0),"auto_card_style");
  String theme=intent.getStringExtra("test_theme");if(theme!=null&&(com.ledger.jz.ui.ThemePackages.get(this,theme)!=null||com.ledger.jz.ui.UiThemes.valid(theme)))com.ledger.jz.ui.UiThemes.apply(this,theme);
  com.ledger.jz.ui.UiCardPreferences.set(this,com.ledger.jz.ui.UiThemes.effective(this),intent.getIntExtra("test_position",0)==1,intent.getIntExtra("test_variant",0));
  double amount=intent.getDoubleExtra("test_amount",18.5);
  NotificationBillParser.ParsedNotification parsed=new NotificationBillParser.ParsedNotification("com.tencent.mm",0,amount,"现金","本机测试商户","仅本机样例交易");
  ParserModel pm=NotificationBillParser.toParserModel(parsed);pm.channel="本机样例测试";AutoWidget widget=new AutoWidget(this,pm,0,0,"com.tencent.mm",null);widget.show();android.util.Log.i("RecognitionUi","fixture showing="+widget.isShowing()+", activity="+widget.isFromActivity());return START_NOT_STICKY;
 }
}
