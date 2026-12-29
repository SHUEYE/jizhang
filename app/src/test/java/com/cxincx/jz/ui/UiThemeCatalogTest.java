package com.cxincx.jz.ui;
import android.app.Application;
import android.content.Context;
import androidx.test.core.app.ApplicationProvider;
import com.google.gson.JsonObject;
import java.nio.charset.StandardCharsets;
import java.util.*;
import org.junit.*;
import org.junit.runner.RunWith;
import org.robolectric.RobolectricTestRunner;
import org.robolectric.annotation.Config;
import static org.junit.Assert.*;

@RunWith(RobolectricTestRunner.class)
@Config(sdk=34,application=Application.class,shadows=ThemePackageTest.Prefs.class)
public class UiThemeCatalogTest {
 Context context;
 @Before public void setup(){context=ApplicationProvider.getApplicationContext();UiThemes.prefs(context).edit().clear().commit();UiThemes.cancelTrial();ThemePackages.resetForTests();}
 ThemePackage example(String slot)throws Exception{return ThemePackage.parse(ThemePackageTest.fixture(slot));}
 ThemePackage custom()throws Exception{JsonObject json=example("plain").json();json.getAsJsonObject("meta").addProperty("id","user.custom");return ThemePackage.parse(json.toString().getBytes(StandardCharsets.UTF_8));}
 @Test public void threeImportedExamplesReplaceTheirBuiltInSlotsWithoutDuplicateCards()throws Exception{
  List<UiThemeCatalog.Entry> entries=UiThemeCatalog.entries(context,Arrays.asList(example("plain"),example("grid"),example("rail")),false);
  assertEquals(3,entries.size());for(UiThemeCatalog.Entry entry:entries){assertNotNull(entry.theme);assertEquals("community.ledger-"+entry.slot,entry.key);}
 }
 @Test public void genuinelyCustomThemeWithTheSameNameRemainsDistinct()throws Exception{
  List<UiThemeCatalog.Entry> entries=UiThemeCatalog.entries(context,Arrays.asList(example("plain"),custom()),false);
  assertEquals(4,entries.size());assertEquals("user.custom",entries.get(3).key);
 }
 @Test public void favoritesIncludeImportedThemesAndUseAStableKeyForReplacedSlots()throws Exception{
  UiThemes.favorite(context,"plain");UiThemes.favorite(context,"user.custom");
  List<UiThemeCatalog.Entry> favorites=UiThemeCatalog.entries(context,Arrays.asList(example("plain"),custom()),true);
  assertEquals(2,favorites.size());assertEquals("plain",favorites.get(0).favoriteKey());assertEquals("user.custom",favorites.get(1).key);
 }
 @Test public void hidingTheCurrentBuiltInRecoversToPlainAndPreservesOtherEntries(){
  UiThemes.apply(context,"grid");UiThemes.favorite(context,"grid");UiThemeCatalog.hideBuiltin(context,"grid");
  assertEquals("plain",UiThemes.selected(context));assertFalse(UiThemes.isFavorite(context,"grid"));assertEquals(2,UiThemeCatalog.entries(context,Collections.emptyList(),false).size());
 }
 @Test public void deletingMergedExampleHidesTheSlotAndReimportRestoresIt()throws Exception{
  UiThemes.favorite(context,"plain");UiThemeCatalog.onRemoved(context,"community.ledger-plain");
  assertFalse(UiThemes.isFavorite(context,"plain"));assertEquals(2,UiThemeCatalog.entries(context,Collections.emptyList(),false).size());
  UiThemeCatalog.onInstalled(context,"community.ledger-plain");assertEquals(3,UiThemeCatalog.entries(context,Collections.singletonList(example("plain")),false).size());
 }
}
