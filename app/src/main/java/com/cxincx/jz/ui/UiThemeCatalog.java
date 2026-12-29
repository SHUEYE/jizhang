package com.cxincx.jz.ui;

import android.content.Context;
import java.util.*;

/** One catalog entry per built-in slot; imported examples replace their matching slot. */
public final class UiThemeCatalog {
    private UiThemeCatalog() {}
    public static final class Entry {
        public final String key, slot;
        public final ThemePackage theme;
        Entry(String key, String slot, ThemePackage theme) { this.key=key; this.slot=slot; this.theme=theme; }
        public String name() { return theme==null?UiThemes.name(key):theme.name; }
        public String favoriteKey() { return slot==null?key:slot; }
    }
    public static String slot(String id) {
        for(String slot:UiThemes.IDS) if(("community.ledger-"+slot).equals(id))return slot;
        return null;
    }
    public static List<Entry> entries(Context context, List<ThemePackage> packages, boolean favoritesOnly) {
        Map<String,ThemePackage> replacements=new HashMap<>();
        for(ThemePackage theme:packages){String slot=slot(theme.id);if(slot!=null)replacements.put(slot,theme);}
        List<Entry> result=new ArrayList<>();
        for(String slot:UiThemes.IDS){
            ThemePackage replacement=replacements.get(slot);
            if(UiThemes.prefs(context).getBoolean("hidden_builtin_"+slot,false)&&replacement==null)continue;
            Entry entry=new Entry(replacement==null?slot:replacement.id,slot,replacement);
            if(!favoritesOnly||UiThemes.isFavorite(context,entry.favoriteKey()))result.add(entry);
        }
        for(ThemePackage theme:packages)if(slot(theme.id)==null){
            Entry entry=new Entry(theme.id,null,theme);
            if(!favoritesOnly||UiThemes.isFavorite(context,entry.favoriteKey()))result.add(entry);
        }
        return result;
    }
    private static void removeFavorite(Context context,String key){
        Set<String> favorites=new HashSet<>(UiThemes.prefs(context).getStringSet("favorites",new HashSet<>()));
        favorites.remove(key);UiThemes.prefs(context).edit().putStringSet("favorites",favorites).commit();
    }
    public static void hideBuiltin(Context context,String id){
        if(!Arrays.asList(UiThemes.IDS).contains(id))throw new IllegalArgumentException("不是内置主题");
        UiThemes.prefs(context).edit().putBoolean("hidden_builtin_"+id,true).commit();removeFavorite(context,id);
        if(id.equals(UiThemes.trial()))UiThemes.cancelTrial();
        if(id.equals(UiThemes.selected(context)))UiThemes.apply(context,"plain");
    }
    static void onInstalled(Context context,String id){
        String slot=slot(id);if(slot!=null)UiThemes.prefs(context).edit().remove("hidden_builtin_"+slot).commit();
    }
    static void onRemoved(Context context,String id){
        String slot=slot(id);removeFavorite(context,slot==null?id:slot);
        if(slot!=null)UiThemes.prefs(context).edit().putBoolean("hidden_builtin_"+slot,true).commit();
    }
}
