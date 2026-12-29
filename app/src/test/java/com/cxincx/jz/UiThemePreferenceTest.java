package com.cxincx.jz;

import android.app.Application;
import android.content.Context;
import androidx.test.core.app.ApplicationProvider;
import com.cxincx.jz.ui.UiThemes;
import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.robolectric.RobolectricTestRunner;
import org.robolectric.annotation.Config;
import static org.junit.Assert.*;

@RunWith(RobolectricTestRunner.class)
@Config(sdk=34,application=Application.class)
public class UiThemePreferenceTest {
    private Context context;
    @Before public void setup(){context=ApplicationProvider.getApplicationContext();UiThemes.prefs(context).edit().clear().commit();UiThemes.cancelTrial();}
    @Test public void applyingLayoutsDoesNotChangeExistingAccountingPreferences(){
        context.getSharedPreferences("jz_config",0).edit().putString("compatibility_sentinel","ledger-settings").putBoolean("show_amount",false).commit();
        for(String id:UiThemes.IDS){UiThemes.apply(context,id);assertEquals(id,UiThemes.selected(context));assertEquals("ledger-settings",context.getSharedPreferences("jz_config",0).getString("compatibility_sentinel",null));assertFalse(context.getSharedPreferences("jz_config",0).getBoolean("show_amount",true));}
    }
    @Test public void temporaryPreviewDoesNotReplaceStoredTheme(){UiThemes.apply(context,"plain");UiThemes.beginTrial("grid");assertEquals("grid",UiThemes.effective(context));assertEquals("plain",UiThemes.selected(context));UiThemes.cancelTrial();assertEquals("plain",UiThemes.effective(context));}
    @Test public void statisticsLayoutAndFavoriteAreIndependentOfBusinessData(){UiThemes.apply(context,"plain");UiThemes.setStatistics(context,"rail");UiThemes.favorite(context,"grid");assertEquals("plain",UiThemes.selected(context));assertEquals("rail",UiThemes.statistics(context));assertTrue(UiThemes.isFavorite(context,"grid"));UiThemes.favorite(context,"grid");assertFalse(UiThemes.isFavorite(context,"grid"));}
    @Test(expected=IllegalArgumentException.class) public void invalidThemeCannotBeApplied(){UiThemes.apply(context,"invalid");}
}
