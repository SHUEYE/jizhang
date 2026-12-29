package com.ledger.jz.ui;
import android.content.Context;
/** Theme and position are independent dimensions; only the approved A and B layouts exist. */
public final class UiCardPreferences {
 private UiCardPreferences(){}
 private static String key(String theme,boolean top){return "recognition_"+theme+(top?"_top":"_bottom");}
 public static int get(Context context,String theme,boolean top){return UiThemes.prefs(context).getInt(key(theme,top),ThemePackages.cached(theme)==null?0:ThemePackages.cached(theme).defaultCard(top))==1?1:0;}
 public static void set(Context context,String theme,boolean top,int variant){if(!UiThemes.valid(theme)||variant<0||variant>1)throw new IllegalArgumentException("Unsupported card layout");UiThemes.prefs(context).edit().putInt(key(theme,top),variant).apply();}
 public static String name(String theme,int variant){ThemePackage t=ThemePackages.cached(theme);if(t!=null)return t.cardName(false,variant);if("grid".equals(theme))return variant==0?"两栏工作台":"蓝色页签";if("rail".equals(theme))return variant==0?"横线账簿":"短条核对";return variant==0?"一页核对":"交易小票";}
}
