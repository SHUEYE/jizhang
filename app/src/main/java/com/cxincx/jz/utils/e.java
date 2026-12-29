package com.cxincx.jz.utils;

import java.util.Calendar;
import java.util.Date;

/* JADX INFO: loaded from: classes3.dex */
public abstract class e {
    public static String a(Date date) {
        Calendar calendar = Calendar.getInstance();
        if (date != null) {
            calendar.setTime(date);
        }
        int i10 = calendar.get(11);
        if (i10 >= 4 && i10 < 10) {
            return "早餐";
        }
        if (i10 < 10 || i10 >= 15) {
            return (i10 < 15 || i10 >= 21) ? "夜宵" : "晚餐";
        }
        return "午餐";
    }

    public static String b(String str) {
        if (str.contains("中国邮政储蓄银行")) {
            str = str.replace("中国邮政储蓄银行", "邮政储蓄");
        }
        if (str.contains("银联")) {
            str = str.replace("银联", "");
        }
        int iIndexOf = str.indexOf(40);
        if (iIndexOf != -1) {
            return str.substring(0, iIndexOf);
        }
        int iIndexOf2 = str.indexOf(91);
        return iIndexOf2 != -1 ? str.substring(0, iIndexOf2) : str;
    }

    public static String c(String str, int i10, boolean z4, Date date) {
        if (i10 == 2) {
            return (str.contains("还") || str.contains("白条") || str.contains("花呗") || str.contains("月付")) ? "信用还款" : "账户互转";
        }
        if (i10 != 0) {
            if (i10 != 1) {
                if (i10 != 3) {
                    return null;
                }
                if (str.contains("备用金取出")) {
                    return "借入";
                }
                if (str.contains("备用金归还")) {
                    return "还款";
                }
                return z4 ? "借入" : "借出";
            }
            if (str.contains("退") || str.contains("返")) {
                return "退款返款";
            }
            if (str.contains("工资") || str.contains("薪")) {
                return "工资薪水";
            }
            if (str.contains("收款") && !str.contains("群收款")) {
                return "营业收入";
            }
            if (str.contains("补偿")) {
                return "福利补贴";
            }
            if (str.contains("收益")) {
                return "利息";
            }
            return null;
        }
        if (str.contains("抽纸")) {
            return "生活用品";
        }
        if (str.contains("服务费")) {
            return "手续费";
        }
        if (str.contains("玩具")) {
            return "文具玩具";
        }
        if (str.contains("大桥") || str.contains("高速公路") || str.contains("ETC")) {
            return "过路过桥";
        }
        if (str.contains("药房") || str.contains("药店") || str.contains("药行")) {
            return "医疗药品";
        }
        if (str.contains("门诊") || str.contains("医院")) {
            return "挂号门诊";
        }
        if (str.contains("骑行") || str.contains("青奇") || str.contains("单车") || str.contains("青桔")) {
            return "自行车";
        }
        if (str.contains("打车") || str.contains("出行") || str.contains("快车") || str.contains("高德") || str.contains("花小猪") || str.contains("出租车")) {
            return "打车";
        }
        if (str.contains("铁路") || str.contains("中铁")) {
            return "火车";
        }
        if (str.contains("供电") || str.contains("燃气") || str.contains("电费") || str.contains("水费") || str.contains("自来水") || str.contains("电力") || str.contains("生活缴费")) {
            return "水电燃气";
        }
        if (str.contains("红包")) {
            return "礼金红包";
        }
        if (str.contains("汽车站") || str.contains("客运") || str.contains("汽车票") || str.contains("汽车运输") || str.contains("途游")) {
            return "长途汽车";
        }
        if (str.contains("茶") || str.contains("饮料") || str.contains("星巴克") || str.contains("咖啡") || str.contains("气泡水") || str.contains("可乐") || str.contains("雪碧") || str.contains("七喜") || str.contains("益禾堂") || str.contains("蜜雪冰城") || str.contains("coffee") || str.contains("烧仙草") || str.contains("友宝")) {
            return "饮料";
        }
        if (str.contains("水果") || str.contains("鲜果")) {
            return "水果";
        }
        if (str.contains("停车") || str.contains("车位")) {
            return "停车费";
        }
        if (str.contains("爱奇艺") || str.contains("音乐") || str.contains("视频") || str.contains("绿钻")) {
            return "影视会员";
        }
        if (str.contains("书") || str.contains("教材")) {
            return "报刊书籍";
        }
        if (str.contains("考试")) {
            return "培训考试";
        }
        if (str.contains("淘票票") || str.contains("猫眼")) {
            return "电影";
        }
        if (str.contains("手机充值") || str.contains("充值面值") || str.contains("话费") || (str.contains("充值") && (str.contains("移动") || str.contains("联通") || str.contains("电信") || str.contains("号码")))) {
            return "话费";
        }
        if (str.contains("游戏") || str.contains("点数") || str.contains("点卡") || str.contains("点券") || str.contains("电竞") || str.contains("网易BUFF") || str.contains("miHoYo")) {
            return "网游电玩";
        }
        if (str.contains("地铁") || str.contains("轨道")) {
            return "地铁";
        }
        if (str.contains("丰巢") || str.contains("快递") || str.contains("取件") || str.contains("速运") || str.contains("顺丰") || str.contains("菜鸟") || str.contains("京邦达")) {
            return "快递邮政";
        }
        if (str.contains("石化") || str.contains("充电桩") || str.contains("石油")) {
            return "加油";
        }
        if (str.contains("美发") || str.contains("造型") || str.contains("快剪") || str.contains("剪吹") || str.contains("理发") || str.contains("发廊")) {
            return "美发美容";
        }
        if (str.contains("航空") || str.contains("航班")) {
            return "飞机";
        }
        if (str.contains("激活")) {
            return "软件会员";
        }
        if (str.contains("充值")) {
            return "虚拟充值";
        }
        if (str.contains("服饰") || str.contains("鞋") || str.contains("帽") || str.contains("衣") || str.contains("裤") || str.contains("袜") || str.contains("男装") || str.contains("女装") || str.contains("童装") || str.equals("HM") || str.contains("UNIQLO")) {
            return "服饰鞋包";
        }
        if (str.contains("餐") || str.contains("早点") || str.contains("辣") || str.contains("饭") || str.contains("饺") || str.contains("煎") || str.contains("面") || str.contains("鸡") || str.contains("鸭") || str.contains("肉") || str.contains("烧") || str.contains("粥") || str.contains("包子") || str.contains("堡") || str.contains("汤") || str.contains("味") || str.contains("炒") || str.contains("烤") || str.contains("排档") || str.contains("粉") || str.contains("小吃") || str.contains("馒") || str.contains("馍") || str.contains("饼") || str.contains("菜") || str.contains("海底捞") || str.contains("馄饨") || str.contains("火锅") || str.contains("周麻婆") || str.contains("醉得意") || str.contains("肯德基") || str.contains("外卖") || str.contains("华莱士") || str.contains("麦当劳") || str.contains("德克士") || str.contains("美团") || str.contains("拉扎斯") || str.contains("食") || str.contains("饿了么") || str.contains("小厨") || str.contains("点心")) {
            return a(date);
        }
        if (str.contains("乘车") || str.contains("公共交通") || str.contains("公交") || str.contains("通卡") || str.contains("交通卡") || str.contains("交通联合") || str.contains("城市通") || str.contains("交通汽运") || str.contains("琴岛通") || str.contains("燕赵通") || str.contains("武汉通") || str.contains("明珠卡") || str.contains("盛京通") || str.contains("长安通") || str.contains("吉林通") || str.contains("潇湘卡") || str.contains("深圳通") || str.contains("赣州通") || str.contains("岭南通") || str.contains("泉城通") || str.contains("绍兴通") || str.contains("绿城通") || str.contains("天府通") || str.contains("甬城通") || str.contains("东莞通")) {
            if (str.contains("充")) {
                return "公交卡充值";
            }
            return ((str.contains("地铁") || str.contains("轨道")) && !str.contains("公交")) ? "地铁" : "公交";
        }
        if (str.contains("便利") || str.contains("超市") || str.contains("京东") || str.contains("拼多多") || str.contains("天猫") || str.contains("淘宝") || str.contains("闲鱼")) {
            return "购物其它";
        }
        return null;
    }

    public static boolean d(String str) {
        return "早餐".equals(str) || "晚餐".equals(str) || "午餐".equals(str) || "夜宵".equals(str);
    }
}
