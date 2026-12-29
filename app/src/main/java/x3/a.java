package x3;

import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes3.dex */
public abstract class a {
    public static class h0 {
        public boolean f862a;
        public Object f863b;
    }

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final HashMap f9419a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final HashMap f9420b;
    public static final String[] c;

    static {
        HashMap map = new HashMap();
        f9419a = map;
        HashMap map2 = new HashMap();
        f9420b = map2;
        c = new String[]{"今天", "明天", "后天", "大后天", "昨天", "前天", "大前天", "本月", "上月", "下月", "今年", "去年", "明年"};
        map.put("零", 0);
        map.put("〇", 0);
        map.put("一", 1);
        map.put("二", 2);
        map.put("两", 2);
        map.put("三", 3);
        map.put("四", 4);
        map.put("五", 5);
        map.put("六", 6);
        map.put("七", 7);
        map.put("八", 8);
        map.put("九", 9);
        map.put("十", 10);
        map2.put("天", 1);
        map2.put("日", 1);
        map2.put("一", 2);
        map2.put("二", 3);
        map2.put("三", 4);
        map2.put("四", 5);
        map2.put("五", 6);
        map2.put("六", 7);
    }

    public static int a(String str) {
        int iA = 0;
        int i10 = 0;
        int iIndexOf;
        if (str != null && !str.isEmpty()) {
            HashMap map = f9419a;
            if (map.containsKey(str)) {
                return ((Integer) map.get(str)).intValue();
            }
            StringBuilder sb = new StringBuilder();
            int i11 = 0;
            while (i11 < str.length()) {
                int i12 = i11 + 1;
                Integer num = (Integer) map.get(str.substring(i11, i12));
                if (num == null) {
                    break;
                }
                sb.append(num);
                i11 = i12;
            }
            if (sb.length() == str.length()) {
                try {
                    return Integer.parseInt(sb.toString());
                } catch (NumberFormatException unused) {
                }
            }
            if (str.startsWith("十")) {
                if (str.length() == 1) {
                    return 10;
                }
                return a(str.substring(1)) + 10;
            }
            if (str.length() == 2 && str.endsWith("十")) {
                Integer num2 = (Integer) map.get(str.substring(0, 1));
                return (num2 != null ? num2.intValue() : 0) * 10;
            }
            if (str.length() > 1 && str.contains("十") && (iIndexOf = str.indexOf("十")) > 0) {
                String strSubstring = str.substring(0, iIndexOf);
                String strSubstring2 = str.substring(iIndexOf + 1);
                int iA2 = a(strSubstring);
                iA = a(strSubstring2);
                i10 = iA2 * 10;
            } else if (str.contains("百")) {
                int iIndexOf2 = str.indexOf("百");
                String strSubstring3 = str.substring(0, iIndexOf2);
                String strSubstring4 = str.substring(iIndexOf2 + 1);
                int iA3 = a(strSubstring3);
                iA = a(strSubstring4);
                i10 = iA3 * 100;
            }
            return i10 + iA;
        }
        return 0;
    }

    public static String b(String str, h0 h0Var) {
        Matcher matcher = Pattern.compile("([零一二三四五六七八九十〇]+)年([零一二三四五六七八九十]+)月([零一二三四五六七八九十]+)[日号]").matcher(str);
        if (matcher.find()) {
            try {
                String strGroup = matcher.group(1);
                String strGroup2 = matcher.group(2);
                String strGroup3 = matcher.group(3);
                int iA = a(strGroup);
                int iA2 = a(strGroup2) - 1;
                int iA3 = a(strGroup3);
                if (iA2 >= 0 && iA2 <= 11 && iA3 >= 1 && iA3 <= 31) {
                    if (iA < 100) {
                        int i10 = Calendar.getInstance().get(1);
                        iA += (i10 / 100) * 100;
                        if (iA > i10 + 50) {
                            iA -= 100;
                        } else if (iA < i10 - 50) {
                            iA += 100;
                        }
                    }
                    Calendar calendar = (Calendar) h0Var.f863b;
                    calendar.set(1, iA);
                    calendar.set(2, iA2);
                    calendar.set(5, iA3);
                    h0Var.f862a = true;
                    return str.replace(matcher.group(0), "");
                }
            } catch (Exception unused) {
            }
        }
        Matcher matcher2 = Pattern.compile("([零一二三四五六七八九十]+)月([零一二三四五六七八九十]+)[日号]").matcher(str);
        if (matcher2.find()) {
            try {
                String strGroup4 = matcher2.group(1);
                String strGroup5 = matcher2.group(2);
                int iA4 = a(strGroup4) - 1;
                int iA5 = a(strGroup5);
                if (iA4 >= 0 && iA4 <= 11 && iA5 >= 1 && iA5 <= 31) {
                    ((Calendar) h0Var.f863b).set(2, iA4);
                    ((Calendar) h0Var.f863b).set(5, iA5);
                    h0Var.f862a = true;
                    return str.replace(matcher2.group(0), "");
                }
            } catch (Exception unused2) {
            }
        }
        Matcher matcher3 = Pattern.compile("([零一二三四五六七八九十]+)[日号]").matcher(str);
        if (!matcher3.find()) {
            return str;
        }
        try {
            int iA6 = a(matcher3.group(1));
            if (iA6 < 1 || iA6 > 31) {
                return str;
            }
            ((Calendar) h0Var.f863b).set(5, iA6);
            h0Var.f862a = true;
            return str.replace(matcher3.group(0), "");
        } catch (Exception unused3) {
            return str;
        }
    }

    public static String c(String str, h0 h0Var) {
        for (String str2 : c) {
            if (str.contains(str2)) {
                Calendar calendar = Calendar.getInstance();
                calendar.setTime(((Calendar) h0Var.f863b).getTime());
                str2.getClass();
                switch (str2) {
                    case "上月":
                        calendar.add(2, -1);
                        calendar.set(5, 1);
                        break;
                    case "下月":
                        calendar.add(2, 1);
                        calendar.set(5, 1);
                        break;
                    case "今年":
                        calendar.set(2, 0);
                        calendar.set(5, 1);
                        break;
                    case "前天":
                        calendar.add(5, -2);
                        break;
                    case "去年":
                        calendar.add(1, -1);
                        calendar.set(2, 0);
                        calendar.set(5, 1);
                        break;
                    case "后天":
                        calendar.add(5, 2);
                        break;
                    case "明天":
                        calendar.add(5, 1);
                        break;
                    case "昨天":
                        calendar.add(5, -1);
                        break;
                    case "明年":
                        calendar.add(1, 1);
                        calendar.set(2, 0);
                        calendar.set(5, 1);
                        break;
                    case "本月":
                        calendar.set(5, 1);
                        break;
                    case "大前天":
                        calendar.add(5, -3);
                        break;
                    case "大后天":
                        calendar.add(5, 3);
                        break;
                }
                int i10 = calendar.get(1);
                Calendar calendar2 = (Calendar) h0Var.f863b;
                calendar2.set(1, i10);
                calendar2.set(2, calendar.get(2));
                calendar2.set(5, calendar.get(5));
                h0Var.f862a = true;
                return str.replace(str2, "");
            }
        }
        return str;
    }

    public static void d(String str, h0 h0Var, Date date) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(date);
        int i10 = calendar.get(7) - 1;
        int i11 = i10 != 0 ? i10 : 7;
        String[] strArr = {"星期天", "星期日", "星期一", "星期二", "星期三", "星期四", "星期五", "星期六", "礼拜天", "礼拜日", "礼拜一", "礼拜二", "礼拜三", "礼拜四", "礼拜五", "礼拜六", "周天", "周日", "周一", "周二", "周三", "周四", "周五", "周六"};
        for (int i12 = 0; i12 < 24; i12++) {
            String str2 = strArr[i12];
            if (str.contains(str2)) {
                int iIntValue = ((Integer) f9420b.get(str2.substring(str2.length() - 1))).intValue() - i11;
                if (iIntValue <= 0) {
                    iIntValue += 7;
                }
                calendar.add(5, iIntValue);
                ((Calendar) h0Var.f863b).set(1, calendar.get(1));
                int i13 = calendar.get(2);
                Calendar calendar2 = (Calendar) h0Var.f863b;
                calendar2.set(2, i13);
                calendar2.set(5, calendar.get(5));
                h0Var.f862a = true;
                str.replace(str2, "");
                return;
            }
        }
    }
}
