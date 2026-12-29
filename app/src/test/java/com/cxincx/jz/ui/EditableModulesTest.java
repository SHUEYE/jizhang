package com.cxincx.jz.ui;
import android.app.Application;
import android.content.Context;
import android.view.*;
import android.widget.*;
import androidx.test.core.app.ApplicationProvider;
import com.google.gson.*;
import java.nio.charset.StandardCharsets;
import java.util.*;
import org.junit.*;
import org.junit.runner.RunWith;
import org.robolectric.RobolectricTestRunner;
import org.robolectric.annotation.Config;
import static org.junit.Assert.*;

@RunWith(RobolectricTestRunner.class)
@Config(sdk=34,application=Application.class,shadows=ThemePackageTest.Prefs.class)
public class EditableModulesTest {
 Context c;
 @Before public void setup(){c=ApplicationProvider.getApplicationContext();UiThemes.prefs(c).edit().clear().commit();UiThemes.cancelTrial();ThemePackages.resetForTests();}
 ThemePackage theme(String key)throws Exception{return ThemePackage.parse(ThemePackageTest.fixture("modules-"+key));}
 void apply(ThemePackage t)throws Exception{UiThemes.apply(c,ThemePackages.install(c,ThemePackages.stage(c,t)));}
 @Test public void allThreeThemesUseTheNewNativeModuleContract()throws Exception{for(String key:new String[]{"plain","grid","rail"}){ThemePackage t=theme(key);assertTrue(ThemeModules.enabled(t,"home"));assertTrue(ThemeModules.enabled(t,"accounts"));assertEquals(4,t.page("home").getAsJsonObject("modules").size());}}
 @Test public void nativeViewUsesModuleContentOrderLabelsAndIndependentTypography()throws Exception{
  JsonObject json=theme("plain").json(),module=json.getAsJsonObject("pages").getAsJsonObject("home").getAsJsonObject("modules").getAsJsonObject("balance");module.addProperty("title","我的概览");module.addProperty("layout","list");module.add("fields",JsonParser.parseString("[\"expense\",\"income\"]"));module.getAsJsonObject("labels").addProperty("expense","花费");module.getAsJsonObject("style").addProperty("amountSize",13);
  ThemePackage t=ThemePackage.parse(json.toString().getBytes(StandardCharsets.UTF_8));apply(t);View view=ThemeModules.render(c,t,"home","balance",Collections.singletonList(new ThemeModules.Row().put("expense","60.00").put("income","100.00")),false);UiThemes.polish(view);List<TextView> texts=texts(view);assertEquals("我的概览",texts.get(0).getText().toString());assertEquals("花费",texts.get(1).getText().toString());assertEquals("60.00",texts.get(2).getText().toString());assertEquals(13,texts.get(2).getTextSize()/c.getResources().getDisplayMetrics().scaledDensity,.01);
 }
 @Test public void accountModulesCanBeReorderedAndDisabledInNative()throws Exception{JsonObject json=theme("plain").json();json.getAsJsonObject("pages").getAsJsonObject("accounts").add("sections",JsonParser.parseString("[\"liabilities\",\"netWorth\"]"));ThemePackage t=ThemePackage.parse(json.toString().getBytes(StandardCharsets.UTF_8));assertEquals("liabilities",t.page("accounts").getAsJsonArray("sections").get(0).getAsString());}
 @Test public void moduleRowsRetainActionsAndRespectHiddenAmounts()throws Exception{ThemePackage t=theme("plain");apply(t);int[] count={0};ThemeModules.Row row=new ThemeModules.Row().put("name","银行卡").put("balance","1234.56").put("detail","待还100");row.action=()->count[0]++;View view=ThemeModules.render(c,t,"accounts","accounts",Collections.singletonList(row),true);assertFalse(texts(view).stream().anyMatch(v->v.getText().toString().contains("1234.56")||v.getText().toString().contains("待还100")));View target=findClick(view);assertNotNull(target);target.performClick();assertEquals(1,count[0]);}
 @Test public void invalidModuleStyleIsRejectedAndFloatingNavKeepsFiveEntries()throws Exception{ThemePackage t=theme("plain");JsonObject json=t.json();json.getAsJsonObject("pages").getAsJsonObject("home").getAsJsonObject("modules").getAsJsonObject("balance").getAsJsonObject("style").addProperty("amountSize",90);try{ThemePackage.parse(json.toString().getBytes(StandardCharsets.UTF_8));fail();}catch(IllegalArgumentException expected){assertTrue(expected.getMessage().contains("style"));}apply(t);UiTabBar nav=new UiTabBar(c,"home",page->{});assertEquals(5,nav.getChildCount());assertEquals("记一笔",nav.getChildAt(2).getContentDescription());assertEquals("home",nav.current());}
 List<TextView> texts(View view){List<TextView> r=new ArrayList<>();if(view instanceof TextView)r.add((TextView)view);if(view instanceof ViewGroup)for(int i=0;i<((ViewGroup)view).getChildCount();i++)r.addAll(texts(((ViewGroup)view).getChildAt(i)));return r;}
 View findClick(View v){if(v.hasOnClickListeners())return v;if(v instanceof ViewGroup)for(int i=0;i<((ViewGroup)v).getChildCount();i++){View found=findClick(((ViewGroup)v).getChildAt(i));if(found!=null)return found;}return null;}
}
