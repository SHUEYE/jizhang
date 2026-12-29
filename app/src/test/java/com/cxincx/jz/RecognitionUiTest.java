package com.cxincx.jz;
import android.app.Application;
import android.content.Context;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.widget.FrameLayout;
import androidx.test.core.app.ApplicationProvider;
import com.cxincx.jz.databinding.AutoWidgetLayoutBinding;
import com.cxincx.jz.ui.UiThemes;
import com.cxincx.jz.ui.UiRecognitionCard;
import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.robolectric.RobolectricTestRunner;
import org.robolectric.annotation.Config;
import static org.junit.Assert.*;
@RunWith(RobolectricTestRunner.class) @Config(sdk=34,application=Application.class)
public class RecognitionUiTest {
 @Before public void setup(){new AppSmokeTest().setUp();UiThemes.cancelTrial();}
 private void verify(String id){verify(id,0);}
 private void verify(String id,int variant){
  Context app=ApplicationProvider.getApplicationContext();UiThemes.apply(app,id);com.cxincx.jz.ui.UiCardPreferences.set(app,id,false,variant);Context base=new ContextThemeWrapper(app,R.style.Theme_Jz);Context themed=UiThemes.wrap(base);
  AutoWidgetLayoutBinding b=AutoWidgetLayoutBinding.inflate(LayoutInflater.from(themed));new FrameLayout(themed).addView(b.getRoot());
  b.chips.f1612l=new com.cxincx.jz.detail.widget.DetailActionChip(themed);b.chips.f1612l.setText("今天 12:22");b.chips.addView(b.chips.f1612l);
  b.chips.f1614n=new com.cxincx.jz.detail.widget.DetailActionChip(themed);b.chips.f1614n.setText("本人");b.chips.addView(b.chips.f1614n);
  b.chips.f1615o=new com.cxincx.jz.detail.widget.DetailActionChip(themed);b.chips.f1615o.setText("测试商家");b.chips.addView(b.chips.f1615o);
  b.chips.f1616p=new com.cxincx.jz.detail.widget.DetailActionChip(themed);b.chips.f1616p.setText("日常");b.chips.addView(b.chips.f1616p);
  int[] clicks={0};b.btnSave.setOnClickListener(v->clicks[0]++);b.btnDraft.setOnClickListener(v->clicks[0]++);b.btnCancel.setOnClickListener(v->clicks[0]++);b.layoutType.setOnClickListener(v->clicks[0]++);
  UiRecognitionCard.render(b,"通知识别",false,false,true,true);
  assertSame(b.layoutCard,b.btnLayout.getParent());assertSame(b.tvAmount,b.getRoot().findViewById(R.id.tv_amount));assertSame(b.layoutAccount2,b.getRoot().findViewById(R.id.layout_account2));assertSame(b.layoutMore,b.getRoot().findViewById(R.id.layout_more));assertEquals(4,b.tab.getTabCount());
  b.btnSave.performClick();b.btnDraft.performClick();b.btnCancel.performClick();b.layoutType.performClick();assertEquals(4,clicks[0]);
  float sp=b.tvAmount.getTextSize()/themed.getResources().getDisplayMetrics().scaledDensity;assertTrue(sp<=20.01f);
  UiRecognitionCard.render(b,"通知识别",false,false,true,true);b.btnSave.performClick();assertEquals(5,clicks[0]);
  // A soft keyboard leaves a short window. The expanded form must yield space to the actions.
  b.layoutCreate.setVisibility(android.view.View.VISIBLE);b.layoutCreate.setMinimumHeight(UiThemes.dp(themed,1000));int width=UiThemes.dp(themed,360),height=UiThemes.dp(themed,360);
  b.layoutCard.measure(android.view.View.MeasureSpec.makeMeasureSpec(width,android.view.View.MeasureSpec.EXACTLY),android.view.View.MeasureSpec.makeMeasureSpec(height,android.view.View.MeasureSpec.AT_MOST));b.layoutCard.layout(0,0,b.layoutCard.getMeasuredWidth(),b.layoutCard.getMeasuredHeight());assertTrue(b.btnLayout.getMeasuredHeight()>=UiThemes.dp(themed,42));assertTrue(b.btnLayout.getBottom()<=b.layoutCard.getMeasuredHeight());
 }
 @Test public void plainKeepsAllFieldsAndOriginalCallbacks(){verify("plain");}
 @Test public void gridKeepsAllFieldsAndOriginalCallbacks(){verify("grid");}
 @Test public void railKeepsAllFieldsAndOriginalCallbacks(){verify("rail");}
 @Test public void receiptKeepsActionsVisibleInShortWindow(){verify("plain",1);}
 @Test public void bluePageKeepsActionsVisibleInShortWindow(){verify("grid",1);}
 @Test public void shortStripKeepsActionsVisibleInShortWindow(){verify("rail",1);}
 public static class StubService extends android.app.Service {@Override public android.os.IBinder onBind(android.content.Intent i){return null;}}
 @Test public void serviceWithoutMaterialThemeCanInflateRecognitionForm(){
  StubService service=org.robolectric.Robolectric.buildService(StubService.class).create().get();service.setTheme(android.R.style.Theme_DeviceDefault);
  for(String id:UiThemes.IDS){UiThemes.apply(service,id);Context themed=UiThemes.wrap(service);AutoWidgetLayoutBinding b=AutoWidgetLayoutBinding.inflate(LayoutInflater.from(themed));assertNotNull(new com.cxincx.jz.detail.widget.DetailActionChip(themed));assertNotNull(b.tvAmount);assertNotNull(b.btnSave);assertEquals(4,b.tab.getTabCount());}
 }
 @Test public void overlayUsesManualNightModeAndReadableThemeColors(){
  StubService service=org.robolectric.Robolectric.buildService(StubService.class).create().get();int previous=com.cxincx.jz.core.state.d.f9457m;
  try{com.cxincx.jz.core.state.d.f9457m=2;for(String id:UiThemes.IDS){UiThemes.apply(service,id);Context themed=UiThemes.wrap(service);assertEquals(android.content.res.Configuration.UI_MODE_NIGHT_YES,themed.getResources().getConfiguration().uiMode&android.content.res.Configuration.UI_MODE_NIGHT_MASK);UiThemes.Palette p=UiThemes.palette(themed);assertTrue(androidx.core.graphics.ColorUtils.calculateContrast(p.ink,p.bg)>=4.5);assertNotNull(androidx.appcompat.content.res.AppCompatResources.getDrawable(themed,R.drawable.ic_camera));}}
  finally{com.cxincx.jz.core.state.d.f9457m=previous;}
 }
}
