package com.cxincx.jz;

import android.app.Application;
import androidx.test.core.app.ApplicationProvider;
import java.io.File;
import java.lang.reflect.Field;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.robolectric.RobolectricTestRunner;
import org.robolectric.annotation.Config;
import static org.junit.Assert.*;

@RunWith(RobolectricTestRunner.class)
@Config(sdk=34,application=Application.class)
public class ApplicationBrandingTest {
 @Test public void compiledInterfaceStringsUseCurrentApplicationName() throws Exception {
  Application app=ApplicationProvider.getApplicationContext();assertEquals("记账",app.getString(R.string.app_name));
  for(Field field:R.string.class.getFields()){String value=app.getString(field.getInt(null));assertFalse("Old branding in "+field.getName(),value.contains("小星"));}
 }
 @Test public void automaticAccountingNotificationUsesCurrentName(){
  String oldPrimary=com.cxincx.jz.setting.auto.accessibility.b.f247a,oldSecondary=com.cxincx.jz.setting.auto.accessibility.b.f248b;
  try{com.cxincx.jz.setting.auto.accessibility.b.f247a=null;com.cxincx.jz.setting.auto.accessibility.b.f248b=null;assertEquals("记账",com.cxincx.jz.setting.auto.accessibility.b.a());}finally{com.cxincx.jz.setting.auto.accessibility.b.f247a=oldPrimary;com.cxincx.jz.setting.auto.accessibility.b.f248b=oldSecondary;}
 }
 @Test public void templateNamesAreRecognized(){
  h4.a filter=new h4.a();filter.f6336a=0;
  assertTrue(filter.accept(new File("记账模板_2026.csv")));
  assertTrue(filter.accept(new File("记账模板_2024.xls")));
  assertFalse(filter.accept(new File("other.csv")));
 }
}
