package com.cxincx.jz;
import android.app.Application;
import android.content.Context;
import android.provider.Settings;
import androidx.test.core.app.ApplicationProvider;
import com.cxincx.jz.entity.DetailEntity;
import com.cxincx.jz.setting.auto.parser.ParserModel;
import com.cxincx.jz.setting.auto.service.AutoService;
import com.cxincx.jz.setting.auto.service.BillNotificationListenerService;
import com.cxincx.jz.setting.auto.service.NotificationBillParser;
import com.cxincx.jz.ui.UiAutoDashboard;
import java.util.Date;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.robolectric.RobolectricTestRunner;
import org.robolectric.annotation.Config;
import static org.junit.Assert.*;
@RunWith(RobolectricTestRunner.class) @Config(sdk=34,application=Application.class)
public class AutoRecognitionRegressionTest {
 private ParserModel bill(String channel,double amount,int type,long minute){ParserModel p=new ParserModel(null);p.channel=channel;p.shop="示例咖啡店";p.entity=new DetailEntity();p.entity.amount=amount;p.entity.detailType=type;p.entity.time=new Date(minute*60000);return p;}
 @Test public void disabledSourcesStayDisabled(){assertFalse(NotificationBillParser.isPackageAllowed("com.tencent.mm",false,true,true));assertFalse(NotificationBillParser.isPackageAllowed("com.eg.android.AlipayGphone",true,false,true));assertFalse(NotificationBillParser.isPackageAllowed("cmb.pb",true,true,false));assertFalse(NotificationBillParser.isPackageAllowed("example.chat",true,true,true));}
 @Test public void readinessDistinguishesEnableAndPermission(){assertEquals("未开启",UiAutoDashboard.state(false,true));assertEquals("待授权",UiAutoDashboard.state(true,false));assertEquals("已就绪",UiAutoDashboard.state(true,true));}
 @Test public void sameBillAcrossSourcesUsesSameDuplicateKey(){assertEquals(AutoService.buildBillKey(bill("通知识别",18.5,0,100)),AutoService.buildBillKey(bill("页面识别",18.5,0,100)));}
 @Test public void differentTransactionsKeepDifferentKeys(){String key=AutoService.buildBillKey(bill("通知识别",18.5,0,100));assertNotEquals(key,AutoService.buildBillKey(bill("通知识别",18.6,0,100)));assertNotEquals(key,AutoService.buildBillKey(bill("通知识别",18.5,1,100)));assertNotEquals(key,AutoService.buildBillKey(bill("通知识别",18.5,0,101)));}
 @Test public void duplicateWindowExpiresAndIgnoresEmptyValues(){AutoService.recordRecognizedBill("sample-bill");assertTrue(AutoService.isRecentDuplicateBill("sample-bill"));assertFalse(AutoService.isRecentDuplicateBill("different"));assertFalse(AutoService.isRecentDuplicateBill(""));AutoService.sLastBillTime=System.currentTimeMillis()-21000;assertFalse(AutoService.isRecentDuplicateBill("sample-bill"));AutoService.sLastBillKey=null;}
 @Test public void notificationPermissionBelongsToThisApplication(){Context c=ApplicationProvider.getApplicationContext();Settings.Secure.putString(c.getContentResolver(),"enabled_notification_listeners","another.app/com.cxincx.jz.setting.auto.service.BillNotificationListenerService");assertFalse(BillNotificationListenerService.isNotificationAccessGranted(c));Settings.Secure.putString(c.getContentResolver(),"enabled_notification_listeners",c.getPackageName()+"/com.cxincx.jz.setting.auto.service.BillNotificationListenerService");assertTrue(BillNotificationListenerService.isNotificationAccessGranted(c));}
}
